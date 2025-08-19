package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.InterfaceC873960YAd;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes46.dex */
public interface ILynxSearchList extends InterfaceC873960YAd {
    public static final Companion O1 = Companion.LIZ;

    /* loaded from: classes15.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<Set<String>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(621));
    }

    public static final class ActiveArea implements Serializable {

        @SerializedName("height")
        public float height;

        @SerializedName("width")
        public float width;

        @SerializedName("x")
        public float x;

        @SerializedName("y")
        public float y;

        public final float getHeight() {
            return this.height;
        }

        public final float getWidth() {
            return this.width;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public ActiveArea() {
            this(0.0f, 0.0f, 0.0f, 0.0f);
        }

        public final void clear() {
            this.x = 0.0f;
            this.y = 0.0f;
            this.width = 0.0f;
            this.height = 0.0f;
        }

        public final void setHeight(float f) {
            this.height = f;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public ActiveArea(float f, float f2, float f3, float f4) {
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
        }
    }

    public static final class CardData implements Serializable {

        @SerializedName("aweme_index")
        public Integer awemeIndex;

        public final Integer getAwemeIndex() {
            return this.awemeIndex;
        }

        public CardData() {
            this(null);
        }

        public final void setAwemeIndex(Integer num) {
            this.awemeIndex = num;
        }

        public CardData(Integer num) {
            this.awemeIndex = num;
        }
    }

    /* loaded from: classes15.dex */
    public static final class HorizontalStyle implements Serializable {

        @SerializedName("itemSpace")
        public float itemSpace;

        @SerializedName("leftMargin")
        public float leftMargin;

        @SerializedName("preferitemwidth")
        public Float preferItemWidth;

        @SerializedName("rightMargin")
        public float rightMargin;

        public final float getItemSpace() {
            return this.itemSpace;
        }

        public final float getLeftMargin() {
            return this.leftMargin;
        }

        public final Float getPreferItemWidth() {
            return this.preferItemWidth;
        }

        public final float getRightMargin() {
            return this.rightMargin;
        }

        public HorizontalStyle() {
            this(0.0f, 0.0f, 0.0f, null);
        }

        public final void clear() {
            this.leftMargin = 0.0f;
            this.rightMargin = 0.0f;
            this.itemSpace = 0.0f;
            this.preferItemWidth = null;
        }

        public final void setItemSpace(float f) {
            this.itemSpace = f;
        }

        public final void setLeftMargin(float f) {
            this.leftMargin = f;
        }

        public final void setPreferItemWidth(Float f) {
            this.preferItemWidth = f;
        }

        public final void setRightMargin(float f) {
            this.rightMargin = f;
        }

        public HorizontalStyle(float f, float f2, float f3, Float f4) {
            this.leftMargin = f;
            this.rightMargin = f2;
            this.itemSpace = f3;
            this.preferItemWidth = f4;
        }
    }

    public static final class ScrollAnchorInfo implements Serializable {

        @SerializedName("anchormargin")
        public int anchorMargin;

        @SerializedName("anchortype")
        public String anchorType;

        @SerializedName("index")
        public Integer index;

        public final int getAnchorMargin() {
            return this.anchorMargin;
        }

        public final String getAnchorType() {
            return this.anchorType;
        }

        public final Integer getIndex() {
            return this.index;
        }

        public ScrollAnchorInfo() {
            this(null, "left", 0);
        }

        public final void setAnchorMargin(int i) {
            this.anchorMargin = i;
        }

        public final void setAnchorType(String str) {
            this.anchorType = str;
        }

        public final void setIndex(Integer num) {
            this.index = num;
        }

        public ScrollAnchorInfo(Integer num, String str, int i) {
            this.index = num;
            this.anchorType = str;
            this.anchorMargin = i;
        }
    }
}
