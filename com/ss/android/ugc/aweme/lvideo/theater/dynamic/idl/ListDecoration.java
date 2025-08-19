package com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes45.dex */
public final class ListDecoration {

    @SerializedName("bottom")
    public int bottomGap;

    @SerializedName("left")
    public int leftGap;

    @SerializedName("right")
    public int rightGap;

    @SerializedName("span_size")
    public int spanSize = 1;

    @SerializedName("top")
    public int topGap;

    public final int getBottomGap() {
        return this.bottomGap;
    }

    public final int getLeftGap() {
        return this.leftGap;
    }

    public final int getRightGap() {
        return this.rightGap;
    }

    public final int getSpanSize() {
        return this.spanSize;
    }

    public final int getTopGap() {
        return this.topGap;
    }

    public final void setBottomGap(int i) {
        this.bottomGap = i;
    }

    public final void setLeftGap(int i) {
        this.leftGap = i;
    }

    public final void setRightGap(int i) {
        this.rightGap = i;
    }

    public final void setSpanSize(int i) {
        this.spanSize = i;
    }

    public final void setTopGap(int i) {
        this.topGap = i;
    }
}
