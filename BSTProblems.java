
package problems;

import adt.bst.BSTImpl;
import adt.bst.BSTNode;

public class BSTProblems extends BSTImpl<Integer> {

    /**
     * Retorna a quantidade de folhas da BST.
     *
     * Uma folha é um nó que não possui filhos não NIL.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *    / \
     *   2   7
     *
     * Resultado: 3
     *
     * Complexidade esperada: O(n).
     */
    public int countLeaves() {
        return countLeaves(root);
    }

    private int countLeaves(BSTNode<Integer> node){
        int count = 0;

        if(!node.isEmpty()){
            if(node.getRight().isEmpty() && node.getLeft().isEmpty()){
                count++;
            }
        }
        count += countLeaves((BSTNode<Integer>) node.getRight());
        count += countLeaves((BSTNode<Integer>) node.getLeft());

        return count;
    }

    /**
     * Retorna a quantidade de nós que possuem exatamente
     * um filho não NIL.
     *
     * Exemplo:
     *       10
     *      /
     *     5
     *      \
     *       7
     *
     * Resultado: 2
     *
     * Complexidade esperada: O(n).
     */
    public int countOneChild() {
        return countOneChild(this.root);
    }

    private int countOneChild(BSTNode<Integer> node){
        int count = 0;

        if(!node.isEmpty()){
            if((!node.getRight().isEmpty() && node.getLeft().isEmpty()) || (node.getRight().isEmpty() && !node.getLeft().isEmpty())){
                count++;        
            }
            count += countOneChild((BSTNode<Integer>) node.getLeft());
            count += countOneChild((BSTNode<Integer>) node.getRight());
        }

        return count;
    }

    /**
     * Retorna a soma de todos os elementos da BST.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *
     * Resultado: 30
     *
     * Complexidade esperada: O(n).
     */
    public int sum() {
        return sum(this.root);
    }

    private int sum(BSTNode<Integer> node){
        int sum = 0;
        
        if(!node.isEmpty()){
            sum += node.getData();
            sum += sum((BSTNode<Integer>) node.getRight());
            sum += sum((BSTNode<Integer>) node.getLeft());
        }
        
        return sum;
    }

    /**
     * Retorna true se a BST contém o elemento informado
     * e false caso contrário.
     *
     * Não utilize o método search() da classe pai.
     *
     * Complexidade esperada: O(h).
     */
    public boolean contains(Integer element) {
        return contains(root, element);
    }

    private boolean contains(BSTNode<Integer> node, Integer element) {
        boolean contains = false;

        if (node != null && !node.isEmpty() && element != null) {
            if (node.getData().equals(element)) {
                contains = true;
            } else if (element.compareTo(node.getData()) < 0) {
                contains = contains((BSTNode<Integer>) node.getLeft(), element);
            } else {
                contains = contains((BSTNode<Integer>) node.getRight(), element);
            }
        }

        return contains;
    }

    /**
     * Retorna o segundo maior elemento da BST.
     *
     * Caso a árvore tenha menos de dois elementos,
     * retorna null.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    20
     *         /
     *        15
     *
     * Resultado: 15
     *
     * Complexidade esperada: O(h).
     */
    public Integer secondMaximum() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna o segundo menor elemento da BST.
     *
     * Caso a árvore tenha menos de dois elementos,
     * retorna null.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    20
     *      \
     *       7
     *
     * Resultado: 7
     *
     * Complexidade esperada: O(h).
     */
    public Integer secondMinimum() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna a quantidade de elementos que estão
     * em um determinado nível da BST.
     *
     * A raiz está no nível 0.
     *
     * Exemplo:
     *       10          nível 0
     *      /  \
     *     5    15       nível 1
     *    /
     *   2               nível 2
     *
     * level = 1
     * Resultado: 2
     *
     * Se o nível não existir, retorna 0.
     *
     * Complexidade esperada: O(n).
     */
    public int countLevel(int level) {
        return countLevel(root, level, 0);
    }

    private int countLevel(BSTNode<Integer> node, int level, int currentLevel) {
        int count = 0;

        if (node != null && !node.isEmpty()) {
            if (currentLevel == level) {
                count = 1;
            } else {
                count += countLevel((BSTNode<Integer>) node.getLeft(), level, currentLevel + 1);
                count += countLevel((BSTNode<Integer>) node.getRight(), level, currentLevel + 1);
            }
        }

        return count;
    }

    /**
     * Retorna true se a BST possui a mesma quantidade
     * de elementos nas subárvores esquerda e direita
     * da raiz.
     *
     * Uma árvore vazia é considerada balanceada
     * em quantidade de nós.
     *
     * Complexidade esperada: O(n).
     */
    public boolean hasSameNumberOfNodes() {
        boolean res = true;

        if (!root.isEmpty()) {
            res = countNodes((BSTNode<Integer>) root.getLeft()) == countNodes((BSTNode<Integer>) root.getRight());
        }

        return res;
    }

    private int countNodes(BSTNode<Integer> node) {
        int count = 0;

        if (node != null && !node.isEmpty()) {
            count = 1 + countNodes((BSTNode<Integer>) node.getLeft()) 
                    + countNodes((BSTNode<Integer>) node.getRight());
        }

        return count;
    }

    /**
     * Retorna a quantidade de elementos da BST que são
     * maiores que min e menores que max.
     *
     * Os limites não devem ser incluídos.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *    / \   / \
     *   2  7  12  20
     *
     * min = 5
     * max = 15
     *
     * Resultado: 2 (7 e 12)
     *
     * Complexidade esperada: O(n).
     */
    public int countBetween(Integer min, Integer max) {
        return countBetween(root, min, max);
    }

    private int countBetween(BSTNode<Integer> node, Integer min, Integer max) {
        int count = 0;

        if (node != null && !node.isEmpty()) {
            if (node.getData().compareTo(min) > 0 && 
                node.getData().compareTo(max) < 0) {
                count = 1;
            }

            count += countBetween((BSTNode<Integer>)node.getLeft(), min, max);
            count += countBetween((BSTNode<Integer>)node.getRight(), min, max);
        }

        return count;
    }

    /**
     * Retorna true se a árvore é uma BST válida.
     *
     * Deve verificar se todos os elementos da subárvore
     * esquerda são menores que o nó e todos os elementos
     * da subárvore direita são maiores que o nó.
     *
     * Não basta comparar apenas os filhos imediatos.
     *
     * Complexidade esperada: O(n).
     */
    public boolean isValidBST() {
        return isValidBST(root, null, null);
    }

    private boolean isValidBST(BSTNode<Integer> node, Integer min, Integer max) {
        boolean isValid = true;

        if (node != null && !node.isEmpty()) {
            Integer value = node.getData();

            if ((min != null && value.compareTo(min) <= 0) ||
                (max != null && value.compareTo(max) >= 0)) {
                isValid = false;
            }

            if (isValid) {
                isValid = isValidBST((BSTNode<Integer>) node.getLeft(), min, value)
                    && isValidBST((BSTNode<Integer>) node.getRight(), value, max);
            }
        }

        return isValid;
    }

    /**
     * Retorna o ancestral comum mais próximo (Lowest Common
     * Ancestor - LCA) de dois elementos existentes na BST.
     *
     * Caso algum elemento não exista, retorna null.
     *
     * Exemplo:
     *          20
     *         /  \
     *       10    30
     *      /  \
     *     5   15
     *
     * LCA(5, 15) = 10
     * LCA(5, 30) = 20
     *
     * Complexidade esperada: O(h).
     */
    
    public Integer lowestCommonAncestor(Integer a, Integer b) {
        Integer result = null;

        if (!this.search(a).isEmpty() && !this.search(b).isEmpty()) {
            result = lowestCommonAncestor(this.root, a, b);
        }

        return result;
    }

    private Integer lowestCommonAncestor(BSTNode<Integer> node, Integer a, Integer b) {
        Integer result;

        if (a < node.getData() && b < node.getData()) {
            result = lowestCommonAncestor((BSTNode<Integer>) node.getLeft(), a, b);
        } 
        else if (a > node.getData() && b > node.getData()) {
            result = lowestCommonAncestor((BSTNode<Integer>) node.getRight(), a, b);
        } 
        else {
            result = node.getData();
        }

        return result;
    }


    /**
     * Remove todos os elementos da BST que são menores
     * que o valor informado.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *    / \
     *   2   7
     *
     * removeLessThan(7)
     *
     * Resultado: {7, 10, 15}
     *
     * Não utilize estruturas auxiliares.
     *
     * Complexidade esperada: O(n).
     */
    public void removeLessThan(Integer value) {
        throw new UnsupportedOperationException();
    }

}
