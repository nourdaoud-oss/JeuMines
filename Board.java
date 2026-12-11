package mines;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Board extends JPanel {
   private static final long serialVersionUID = 6195235521361212179L;
   private final int NUM_IMAGES = 13;
   private final int CELL_SIZE = 15;
   private final int COVER_FOR_CELL = 10;
   private final int MARK_FOR_CELL = 10;
   private final int EMPTY_CELL = 0;
   private final int MINE_CELL = 9;
   private final int COVERED_MINE_CELL = 19;
   private final int MARKED_MINE_CELL = 29;
   private final int DRAW_MINE = 9;
   private final int DRAW_COVER = 10;
   private final int DRAW_MARK = 11;
   private final int DRAW_WRONG_MARK = 12;
   private int[] field;
   private boolean inGame;
   private int mines_left;
   private Image[] img;
   private int mines = 40;
   private int rows = 16;
   private int cols = 16;
   private int all_cells;
   private JLabel statusbar;

   public Board(JLabel statusbar) {
      this.statusbar = statusbar;
      this.img = new Image[13];

      for(int i = 0; i < 13; ++i) {
         this.img[i] = (new ImageIcon(this.getClass().getClassLoader().getResource(i + ".gif"))).getImage();
      }

      this.setDoubleBuffered(true);
      this.addMouseListener(new MinesAdapter());
      this.newGame();
   }

   public void newGame() {
      int i = 0;
      int position = 0;
      int cell = 0;
      Random random = new Random();
      this.inGame = true;
      this.mines_left = this.mines;
      this.all_cells = this.rows * this.cols;
      this.field = new int[this.all_cells];

      for(int var6 = 0; var6 < this.all_cells; ++var6) {
         this.field[var6] = 10;
      }

      this.statusbar.setText(Integer.toString(this.mines_left));
      i = 0;

      while(i < this.mines) {
         position = (int)((double)this.all_cells * random.nextDouble());
         if (position < this.all_cells && this.field[position] != 19) {
            int current_col = position % this.cols;
            this.field[position] = 19;
            ++i;
            if (current_col > 0) {
               cell = position - 1 - this.cols;
               if (cell >= 0 && this.field[cell] != 19) {
                  int var10002 = this.field[cell]++;
               }

               cell = position - 1;
               if (cell >= 0 && this.field[cell] != 19) {
                  int var17 = this.field[cell]++;
               }

               cell = position + this.cols - 1;
               if (cell < this.all_cells && this.field[cell] != 19) {
                  int var18 = this.field[cell]++;
               }
            }

            cell = position - this.cols;
            if (cell >= 0 && this.field[cell] != 19) {
               int var19 = this.field[cell]++;
            }

            cell = position + this.cols;
            if (cell < this.all_cells && this.field[cell] != 19) {
               int var20 = this.field[cell]++;
            }

            if (current_col < this.cols - 1) {
               cell = position - this.cols + 1;
               if (cell >= 0 && this.field[cell] != 19) {
                  int var21 = this.field[cell]++;
               }

               cell = position + this.cols + 1;
               if (cell < this.all_cells && this.field[cell] != 19) {
                  int var22 = this.field[cell]++;
               }

               cell = position + 1;
               if (cell < this.all_cells && this.field[cell] != 19) {
                  int var23 = this.field[cell]++;
               }
            }
         }
      }

   }

   public void find_empty_cells(int j) {
      int current_col = j % this.cols;
      if (current_col > 0) {
         int cell = j - this.cols - 1;
         if (cell >= 0 && this.field[cell] > 9) {
            int[] var10000 = this.field;
            var10000[cell] -= 10;
            if (this.field[cell] == 0) {
               this.find_empty_cells(cell);
            }
         }

         cell = j - 1;
         if (cell >= 0 && this.field[cell] > 9) {
            int[] var11 = this.field;
            var11[cell] -= 10;
            if (this.field[cell] == 0) {
               this.find_empty_cells(cell);
            }
         }

         cell = j + this.cols - 1;
         if (cell < this.all_cells && this.field[cell] > 9) {
            int[] var12 = this.field;
            var12[cell] -= 10;
            if (this.field[cell] == 0) {
               this.find_empty_cells(cell);
            }
         }
      }

      int cell = j - this.cols;
      if (cell >= 0 && this.field[cell] > 9) {
         int[] var13 = this.field;
         var13[cell] -= 10;
         if (this.field[cell] == 0) {
            this.find_empty_cells(cell);
         }
      }

      cell = j + this.cols;
      if (cell < this.all_cells && this.field[cell] > 9) {
         int[] var14 = this.field;
         var14[cell] -= 10;
         if (this.field[cell] == 0) {
            this.find_empty_cells(cell);
         }
      }

      if (current_col < this.cols - 1) {
         cell = j - this.cols + 1;
         if (cell >= 0 && this.field[cell] > 9) {
            int[] var15 = this.field;
            var15[cell] -= 10;
            if (this.field[cell] == 0) {
               this.find_empty_cells(cell);
            }
         }

         cell = j + this.cols + 1;
         if (cell < this.all_cells && this.field[cell] > 9) {
            int[] var16 = this.field;
            var16[cell] -= 10;
            if (this.field[cell] == 0) {
               this.find_empty_cells(cell);
            }
         }

         cell = j + 1;
         if (cell < this.all_cells && this.field[cell] > 9) {
            int[] var17 = this.field;
            var17[cell] -= 10;
            if (this.field[cell] == 0) {
               this.find_empty_cells(cell);
            }
         }
      }

   }

   public void paint(Graphics g) {
      int cell = 0;
      int uncover = 0;

      for(int i = 0; i < this.rows; ++i) {
         for(int j = 0; j < this.cols; ++j) {
            cell = this.field[i * this.cols + j];
            if (this.inGame && cell == 9) {
               this.inGame = false;
            }

            if (!this.inGame) {
               if (cell == 19) {
                  cell = 9;
               } else if (cell == 29) {
                  cell = 11;
               } else if (cell > 19) {
                  cell = 12;
               } else if (cell > 9) {
                  cell = 10;
               }
            } else if (cell > 19) {
               cell = 11;
            } else if (cell > 9) {
               cell = 10;
               ++uncover;
            }

            g.drawImage(this.img[cell], j * 15, i * 15, this);
         }
      }

      if (uncover == 0 && this.inGame) {
         this.inGame = false;
         this.statusbar.setText("Game won");
      } else if (!this.inGame) {
         this.statusbar.setText("Game lost");
      }

   }

   class MinesAdapter extends MouseAdapter {
      public void mousePressed(MouseEvent e) {
         int x = e.getX();
         int y = e.getY();
         int cCol = x / 15;
         int cRow = y / 15;
         boolean rep = false;
         if (!Board.this.inGame) {
            Board.this.newGame();
            Board.this.repaint();
         }

         if (x < Board.this.cols * 15 && y < Board.this.rows * 15) {
            if (e.getButton() == 3) {
               if (Board.this.field[cRow * Board.this.cols + cCol] > 9) {
                  rep = true;
                  if (Board.this.field[cRow * Board.this.cols + cCol] <= 19) {
                     if (Board.this.mines_left > 0) {
                        int[] var10000 = Board.this.field;
                        int var10001 = cRow * Board.this.cols + cCol;
                        var10000[var10001] += 10;
                        Board var7 = Board.this;
                        var7.mines_left = var7.mines_left - 1;
                        Board.this.statusbar.setText(Integer.toString(Board.this.mines_left));
                     } else {
                        Board.this.statusbar.setText("No marks left");
                     }
                  } else {
                     int[] var8 = Board.this.field;
                     int var11 = cRow * Board.this.cols + cCol;
                     var8[var11] -= 10;
                     Board var9 = Board.this;
                     var9.mines_left = var9.mines_left + 1;
                     Board.this.statusbar.setText(Integer.toString(Board.this.mines_left));
                  }
               }
            } else {
               if (Board.this.field[cRow * Board.this.cols + cCol] > 19) {
                  return;
               }

               if (Board.this.field[cRow * Board.this.cols + cCol] > 9 && Board.this.field[cRow * Board.this.cols + cCol] < 29) {
                  int[] var10 = Board.this.field;
                  int var12 = cRow * Board.this.cols + cCol;
                  var10[var12] -= 10;
                  rep = true;
                  if (Board.this.field[cRow * Board.this.cols + cCol] == 9) {
                     Board.this.inGame = false;
                  }

                  if (Board.this.field[cRow * Board.this.cols + cCol] == 0) {
                     Board.this.find_empty_cells(cRow * Board.this.cols + cCol);
                  }
               }
            }

            if (rep) {
               Board.this.repaint();
            }
         }

      }
   }
}
