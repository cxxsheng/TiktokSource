package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class StyleConfig implements Serializable {

    @SerializedName("word_bold")
    public final int wordBold;

    @SerializedName("title_text_size")
    public final float titleTextSize = 14.0f;

    @SerializedName("title_text_color")
    public final ColorConfig titleTextColor = new ColorConfig("#99161823", "#80FFFFFF");

    @SerializedName("title_text_bold")
    public final int titleTextBold = 1;

    @SerializedName("title_words_margin")
    public final int titleWordsMargin = 8;

    @SerializedName("cell_text_size")
    public final float wordSize = 15.0f;

    @SerializedName("word_color")
    public final ColorConfig wordColor = new ColorConfig("#FF161823", "#E6FFFFFF");

    @SerializedName("word_margin")
    public final DistanceConfig wordMargin = new DistanceConfig(12, 0, 12, 0);

    @SerializedName("cell_height")
    public final float cellHeight = 36.0f;

    @SerializedName("cell_height_115")
    public final float cellHeight115 = 39.0f;

    @SerializedName("cell_height_130")
    public final float cellHeight130 = 42.0f;

    @SerializedName("icon_height_130")
    public final int iconHeight130 = 18;

    @SerializedName("icon_width_130")
    public final int iconWidth130 = 18;

    @SerializedName("cell_space")
    public final float cellSpace = 12.0f;

    @SerializedName("cell_radius")
    public final float cellRadius = 6.0f;

    @SerializedName("card_margin")
    public final DistanceConfig cardMargin = new DistanceConfig(16, 20, 16, 20);

    @SerializedName("line_space")
    public final float lineSpace = 8.0f;

    public final DistanceConfig getCardMargin() {
        return this.cardMargin;
    }

    public final float getCellHeight() {
        return this.cellHeight;
    }

    public final float getCellHeight115() {
        return this.cellHeight115;
    }

    public final float getCellHeight130() {
        return this.cellHeight130;
    }

    public final float getCellRadius() {
        return this.cellRadius;
    }

    public final float getCellSpace() {
        return this.cellSpace;
    }

    public final int getIconHeight130() {
        return this.iconHeight130;
    }

    public final int getIconWidth130() {
        return this.iconWidth130;
    }

    public final float getLineSpace() {
        return this.lineSpace;
    }

    public final int getTitleTextBold() {
        return this.titleTextBold;
    }

    public final ColorConfig getTitleTextColor() {
        return this.titleTextColor;
    }

    public final float getTitleTextSize() {
        return this.titleTextSize;
    }

    public final int getTitleWordsMargin() {
        return this.titleWordsMargin;
    }

    public final int getWordBold() {
        return this.wordBold;
    }

    public final ColorConfig getWordColor() {
        return this.wordColor;
    }

    public final DistanceConfig getWordMargin() {
        return this.wordMargin;
    }

    public final float getWordSize() {
        return this.wordSize;
    }
}
