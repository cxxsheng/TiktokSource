package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@ABKey("search_rs_ui_config")
/* loaded from: classes15.dex */
public final class SearchRSStyleExperiment {
    public static final Config LIZ = (Config) ABManager.getInstance().getValueSafely(true, "search_rs_ui_config", 31744, Config.class, new Config());

    public static final class Config implements Serializable {

        @SerializedName("word_bold")
        public final int wordBold;

        @SerializedName("title_text_size")
        public final float titleTextSize = 17.0f;

        @SerializedName("title_text_color")
        public final ColorConfig titleTextColor = new ColorConfig("#FF161823", "#E6FFFFFF");

        @SerializedName("title_text_bold")
        public final int titleTextBold = 1;

        @SerializedName("title_words_margin")
        public final int titleWordsMargin = 12;

        @SerializedName("cell_radius")
        public final int cellRadius = 8;

        @SerializedName("cell_height")
        public final int cellHeight = 36;

        @SerializedName("cell_height_115")
        public final int cellHeight115 = 39;

        @SerializedName("cell_height_130")
        public final int cellHeight130 = 42;

        @SerializedName("double_column_rs_cell_height")
        public final int DulRSCellHeight = 44;

        @SerializedName("icon_height_130")
        public final int iconHeight130 = 18;

        @SerializedName("icon_width_130")
        public final int iconWidth130 = 18;

        @SerializedName("cell_column_space")
        public final int cellColumSpace = 12;

        @SerializedName("cell_row_space")
        public final int cellRowSpace = 12;

        @SerializedName("cell_bg_color")
        public final ColorConfig cellBgColor = new ColorConfig("#0D161823", "#26FFFFFF");

        @SerializedName("word_size")
        public final float wordSize = 15.0f;

        @SerializedName("word_color")
        public final ColorConfig wordColor = new ColorConfig("#FF161823", "#E6FFFFFF");

        @SerializedName("word_margin")
        public final DistanceConfig wordMargin = new DistanceConfig(10, 0, 10, 0);

        @SerializedName("card_margin")
        public final DistanceConfig cardMargin = new DistanceConfig(16, 16, 16, 16);

        public final DistanceConfig getCardMargin() {
            return this.cardMargin;
        }

        public final ColorConfig getCellBgColor() {
            return this.cellBgColor;
        }

        public final int getCellColumSpace() {
            return this.cellColumSpace;
        }

        public final int getCellHeight() {
            return this.cellHeight;
        }

        public final int getCellHeight115() {
            return this.cellHeight115;
        }

        public final int getCellHeight130() {
            return this.cellHeight130;
        }

        public final int getCellRadius() {
            return this.cellRadius;
        }

        public final int getCellRowSpace() {
            return this.cellRowSpace;
        }

        public final int getDulRSCellHeight() {
            return this.DulRSCellHeight;
        }

        public final int getIconHeight130() {
            return this.iconHeight130;
        }

        public final int getIconWidth130() {
            return this.iconWidth130;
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
}
