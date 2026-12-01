(ns advent-of-clojure.2026.01
  (:require [clojure.string :as str]))

(def input (-> "resources/2026/01.dat" slurp (str/split-lines)))

(defn parse-containers [input]
  (map parse-long input))

(defn most-common-ids [containers takefn]
  (->> containers
       frequencies
       (sort-by second)
       (takefn 3)
       (map first)
       (apply *)))

(def part-1 (-> input parse-containers (most-common-ids take-last)))
(def part-2 (-> input parse-containers (most-common-ids take)))
