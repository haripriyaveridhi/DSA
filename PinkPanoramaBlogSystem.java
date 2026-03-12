import java.util.*;

public class PinkPanoramaBlogSystem {

    // Blog class
    static class Blog {
        String title;
        String author;
        String content;
        int likes;
        ArrayList<String> comments = new ArrayList<>();

        Blog(String title, String author, String content) {
            this.title = title;
            this.author = author;
            this.content = content;
            this.likes = 0;
        }

        void likeBlog() {
            likes++;
        }

        void addComment(String comment) {
            comments.add(comment);
        }

        void display() {
            System.out.println("\nTitle: " + title);
            System.out.println("Author: " + author);
            System.out.println("Content: " + content);
            System.out.println("Likes: " + likes);

            if (comments.isEmpty())
                System.out.println("No comments yet");
            else {
                System.out.println("Comments:");
                for (String c : comments)
                    System.out.println("- " + c);
            }

            System.out.println("--------------------------");
        }
    }

    // Queue for sharing blogs
    static Queue<Blog> shareQueue = new LinkedList<>();

    static ArrayList<Blog> blogs = new ArrayList<>();
    static Stack<Blog> undoStack = new Stack<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== PINK PANORAMA BLOG SYSTEM =====");
            System.out.println("1 Add Blog");
            System.out.println("2 Display Blogs");
            System.out.println("3 Like Blog");
            System.out.println("4 Comment on Blog");
            System.out.println("5 Search Blog");
            System.out.println("6 Sort Blogs by Likes");
            System.out.println("7 Delete Blog");
            System.out.println("8 Share Blog");
            System.out.println("9 Undo Delete");
            System.out.println("10 Trending Blogs");
            System.out.println("11 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    System.out.print("Enter blog title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter blog content: ");
                    String content = sc.nextLine();

                    blogs.add(new Blog(title, author, content));
                    System.out.println("Blog added successfully!");
                    break;

                case 2:
                    if(blogs.isEmpty())
                        System.out.println("No blogs available.");
                    else
                        for(Blog b : blogs)
                            b.display();
                    break;

                case 3:
                    System.out.print("Enter blog title to like: ");
                    String likeTitle = sc.nextLine();

                    for(Blog b : blogs){
                        if(b.title.equalsIgnoreCase(likeTitle)){
                            b.likeBlog();
                            System.out.println("Blog liked!");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter blog title to comment: ");
                    String comTitle = sc.nextLine();

                    for(Blog b : blogs){
                        if(b.title.equalsIgnoreCase(comTitle)){
                            System.out.print("Enter comment: ");
                            String comment = sc.nextLine();
                            b.addComment(comment);
                            System.out.println("Comment added!");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter blog title to search: ");
                    String searchTitle = sc.nextLine();

                    for(Blog b : blogs){
                        if(b.title.equalsIgnoreCase(searchTitle))
                            b.display();
                    }
                    break;

                case 6:
                    blogs.sort((a,b) -> b.likes - a.likes);

                    System.out.println("\nBlogs sorted by likes:");

                    for(Blog b : blogs)
                        b.display();
                    break;

                case 7:
                    System.out.print("Enter blog title to delete: ");
                    String delTitle = sc.nextLine();

                    Iterator<Blog> it = blogs.iterator();

                    while(it.hasNext()){
                        Blog b = it.next();

                        if(b.title.equalsIgnoreCase(delTitle)){
                            undoStack.push(b);
                            it.remove();
                            System.out.println("Blog deleted.");
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter blog title to share: ");
                    String shareTitle = sc.nextLine();

                    for(Blog b : blogs){
                        if(b.title.equalsIgnoreCase(shareTitle)){
                            shareQueue.add(b);
                        }
                    }

                    while(!shareQueue.isEmpty()){
                        Blog b = shareQueue.poll();
                        System.out.println("Shared Blog: " + b.title);
                    }

                    break;

                case 9:
                    if(!undoStack.isEmpty()){
                        blogs.add(undoStack.pop());
                        System.out.println("Undo successful.");
                    }
                    else
                        System.out.println("Nothing to undo.");
                    break;

                case 10:
                    PriorityQueue<Blog> pq =
                            new PriorityQueue<>((a,b)->b.likes-a.likes);

                    pq.addAll(blogs);

                    System.out.println("\nTrending Blogs:");

                    int count = 0;

                    while(!pq.isEmpty() && count < 3){

                        Blog b = pq.poll();

                        System.out.println(b.title + " - Likes: " + b.likes);

                        count++;
                    }
                    break;

                case 11:
                    System.out.println("Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 11);

        sc.close();
    }
}