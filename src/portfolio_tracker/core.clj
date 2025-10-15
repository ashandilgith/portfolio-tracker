(ns portfolio-tracker.core)

(defn value-of
  "Computes current value = quantity * price."
  [{:keys [quantity]} price]
  (* quantity price))

(defn profit-of
  "Computes profit = (price - avg-price) * quantity."
  [{:keys [quantity avg-price]} price]
  (- (* quantity price)
     (* quantity avg-price)))

(defn portfolio-summary
  "Combines holdings and live prices."
  [holdings prices]
  (map (fn [{:keys [symbol] :as h}]
         (let [price (get prices symbol 0)
               current (value-of h price)
               profit  (profit-of h price)]
           (assoc h
                  :current-price price
                  :current-value current
                  :profit profit)))
       holdings))

(defn totals
  "Aggregates portfolio totals."
  [summary]
  {:total-value (reduce + (map :current-value summary))
   :total-profit (reduce + (map :profit summary))})
