(defn calcular-conceito [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota 60) "D"
    :else "F"))

(defn exercicio-integrador []
  (println "Quantos alunos na turma?")
  (let [qtd-alunos (Integer/parseInt (read-line))
        loop-fn (fn loop [i alunos totais aprovados]
                  (if (< i qtd-alunos)
                    (do
                      (println (str "Nome do aluno " (inc i) ":"))
                      (let [nome (read-line)
                            nota (Integer/parseInt (do (println "Nota:") (read-line)))
                            conceito (calcular-conceito nota)]
                        (println (str nome " - Conceito: " conceito))
                        (recur (inc i) (conj alunos {:nome nome :nota nota :conceito conceito})
                               (+ totais nota) (if (>= nota 60) (inc aprovados) aprovados)))
                    (let [media (/ totais qtd-alunos)]
                      (println (str "Média da turma: " media))
                      (println (str "Aprovados: " aprovados))
                      (cond
                        (>= media 80) (println "Desempenho geral: Turma excelente!")
                        (>= media 60) (println "Desempenho geral: Bom desempenho!")
                        :else (println "Desempenho geral: É necessário melhorar!")))))]
    (loop-fn 0 [] 0 0)))

;; Para rodar o programa, basta chamar
(exercicio-integrador)
