(ns tutorial.conditinal)

(defn CondIf
  []
  (println "\nCondIf:")
  (if ( = 5 5)
    (println "Equal")
    (println "Not Equal")
    ))
(CondIf)

(defn CondIfDo
  []
  (println "\nCondIfDo:")
  (if (= 5 6)
    (do (println "Equal the statement"))
    (do (println "Not equal first statement")
        (println "Second Statement"))
    ))
(CondIfDo)