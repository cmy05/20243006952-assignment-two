package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * One of the nine holes in the 3x3 game grid.
 *
 * <p>A mole owns the {@link ImageView} it is drawn in and remembers whether it
 * is currently showing. Changing {@link #setVisible(boolean)} swaps the image
 * between the empty hole and the mole artwork, so the hole itself never
 * disappears from the grid.</p>
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * @param index     position in the grid, 0 (top-left) to 8 (bottom-right)
     * @param imageView the ImageView that displays this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    /** @return the grid position of this mole */
    public int getIndex() {
        return index;
    }

    /** @return the ImageView used to draw this hole */
    public ImageView getImageView() {
        return imageView;
    }

    /** @return true while the mole is out of its hole */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole by swapping the drawable shown in its ImageView.
     *
     * @param visible true to show the mole, false to show the empty hole
     */
    public void setVisible(boolean visible) {
        if (isVisible == visible) {
            return;
        }
        isVisible = visible;
        imageView.setImageResource(
                visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
    }
}
