package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.InterfaceC873960YAd;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

/* loaded from: classes46.dex */
public interface ILynxSearchStackList extends InterfaceC873960YAd {
    public static final Companion Q1 = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<Set<String>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(186));
    }

    /* loaded from: classes15.dex */
    public static final class HorizontalStyle implements Serializable {

        @SerializedName("bounceViewMargin")
        public float bounceViewMargin;

        @SerializedName("itemScale")
        public float itemScale;

        @SerializedName("itemSpace")
        public float itemSpace;

        @SerializedName("leftMargin")
        public float leftMargin;

        @SerializedName("preferItemWidth")
        public float preferItemWidth;

        public final float getBounceViewMargin() {
            return this.bounceViewMargin;
        }

        public final float getItemScale() {
            return this.itemScale;
        }

        public final float getItemSpace() {
            return this.itemSpace;
        }

        public final float getLeftMargin() {
            return this.leftMargin;
        }

        public final float getPreferItemWidth() {
            return this.preferItemWidth;
        }

        public HorizontalStyle() {
            this(0.0f, 0.0f, 0.95f, 0.0f, 0.0f);
        }

        public final void clear() {
            this.leftMargin = 0.0f;
            this.itemSpace = 0.0f;
            this.itemScale = 0.95f;
            this.preferItemWidth = 0.0f;
            this.bounceViewMargin = 0.0f;
        }

        public final void setBounceViewMargin(float f) {
            this.bounceViewMargin = f;
        }

        public final void setItemScale(float f) {
            this.itemScale = f;
        }

        public final void setItemSpace(float f) {
            this.itemSpace = f;
        }

        public final void setLeftMargin(float f) {
            this.leftMargin = f;
        }

        public final void setPreferItemWidth(float f) {
            this.preferItemWidth = f;
        }

        public HorizontalStyle(float f, float f2, float f3, float f4, float f5) {
            this.leftMargin = f;
            this.itemSpace = f2;
            this.itemScale = f3;
            this.preferItemWidth = f4;
            this.bounceViewMargin = f5;
        }
    }

    public static final class ScrollAnchorInfo implements Serializable {

        @SerializedName("index")
        public Integer index;

        public final Integer getIndex() {
            return this.index;
        }

        public ScrollAnchorInfo() {
            this(null);
        }

        public final void setIndex(Integer num) {
            this.index = num;
        }

        public ScrollAnchorInfo(Integer num) {
            this.index = num;
        }
    }
}
