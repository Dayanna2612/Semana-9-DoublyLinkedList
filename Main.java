import java.util.Random;
import java.util.Scanner;


class Node {
    int data;       
    String name;    
    Node next;      
    Node prev;     

    public Node(String name, int data) {
        this.name = name;
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}


class DoublyLinkedList {
    private Node head;
    private Node tail;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    
    public void insertAtBeginning(String name, int data) {
        Node newNode = new Node(name, data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    
    public void addAtPosition(String name, int data, int position) {
        if (position < 0) {
            System.out.println("Posicion No Encontrada");
            return;
        }

        if (position == 0) {
            insertAtBeginning(name, data);
            return;
        }

        Node current = head;
        int counter = 0;

        while (current != null && counter < position) {
            current = current.next;
            counter++;
        }

        if (current == null) {
            Node newNode = new Node(name, data);
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        } else {
            Node newNode = new Node(name, data);
            Node previous = current.prev;

            newNode.next = current;
            newNode.prev = previous;
            previous.next = newNode;
            current.prev = newNode;
        }
    }

    
    public Node search(String name) {
        Node current = head;
        while (current != null) {
            if (current.name.equals(name)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    
    public void display() {
        Node current = head;
        System.out.println("\n Top De Jugadores:");
        while (current != null) {
            System.out.println(current.name + " -> " + current.data + " Puntos");
            current = current.next;
        }
        System.out.println();
    }

    
    public void insertOrdered(String name, int data) {
        Node newNode = new Node(name, data);

        if (head == null) { 
            head = tail = newNode;
            return;
        }

        Node current = head;
        while (current != null && current.data > data) {
            current = current.next;
        }

        if (current == head) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else if (current == null) {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        } else {
            Node previous = current.prev;
            newNode.next = current;
            newNode.prev = previous;
            previous.next = newNode;
            current.prev = newNode;
        }

        limitToTopFive(); 
    }

    
    private void limitToTopFive() {
        Node current = head;
        int count = 1;
        while (current != null) {
            if (count == 5 && current.next != null) {
                current.next = null;
                tail = current;
                break;
            }
            current = current.next;
            count++;
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        DoublyLinkedList ranking = new DoublyLinkedList();

        boolean continuar = true;

        while (continuar) {
            System.out.println("SUMAS RAPIDAS");
            System.out.print("Ingresa tu nombre: ");
            String nombre = sc.nextLine();

            int nivel = 1;
            int puntos = 0;
            int tiempo = 10;  
            boolean jugando = true;

            while (jugando) {
                System.out.println("\n--- Nivel " + nivel + " ---");
                System.out.println("(Tienes " + tiempo + " Segundos Para Responder)");

                for (int i = 1; i <= 5; i++) {
                    int a = random.nextInt(50);
                    int b = random.nextInt(50);
                    int correcta = a + b;

                    System.out.print("Suma #" + i + ": ¿Cuanto es " + a + " + " + b + "? ");
                    String respuestaStr = sc.nextLine();
                    int respuesta;

                    try {
                        respuesta = Integer.parseInt(respuestaStr);
                    } catch (Exception e) {
                        System.out.println("Fin del juego.");
                        jugando = false;
                        break;
                    }

                    if (respuesta == correcta) {
                        puntos += 100;
                        System.out.println("Correcto (+100 puntos)");
                    } else {
                        System.out.println("Fallaste Fin del juego.");
                        jugando = false;
                        break;
                    }
                }

                if (jugando) {
                    nivel++;
                    tiempo -= 2;
                    if (tiempo < 2) tiempo = 2;
                    System.out.println("Nivel completado , Tu Puntuaje es: " + puntos);
                }
            }

            System.out.println("\nFin del juego " + nombre + ". Puntaje final: " + puntos);
            ranking.insertOrdered(nombre, puntos);

            ranking.display();

            System.out.print("Quieres jugar de nuevo? (s/n): ");
            String opcion = sc.nextLine();
            if (!opcion.equals("s") && !opcion.equals("S")) {
                continuar = false;
            }
        }

        System.out.println("\nJugaste Sumas Rapidas");
        sc.close();
    }
}
