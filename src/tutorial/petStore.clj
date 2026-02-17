(ns tutorial.petStore)

(defn petToHumanAge
  "This function returns the age of pet in human years"
  [x]
  (def petStore {'dog 7,'cat 5, 'goldfish 10 })
  (get petStore x ))

(defn age
  "This function the age of a pet"
  [petName petType petAge]
  (def ratio (petToHumanAge petType))
  (println petName "is" (* ratio petAge) "years old in human years"))


(age "Tiger" 'dog 10)
(age "Meow" 'cat 3)
(age "Shark" 'goldfish 10)