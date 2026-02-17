(ns tutorial.functions
  (:gen-class))

(defn -main
  "First functions"
  []
  (println "My name is Ujjwal")
  (println "Love Clojure so far")
  (println (+ 2 3)))
#(println "Hello" %)


(def increment (fn [x] (+ x 1)))

(defn increment_set
  []
  (map increment [1 2 3]))


(defn DataTypes []
  (def a 1)
  (def b 1.25)
  (def c 1.25e-12)
  (def d 0xfbfc)

  (println a)
  (println b)
  (println c)
  (println d)

  )
(DataTypes)

