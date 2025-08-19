package com.ss.android.ugc.aweme.feed.param;

import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchDragSwipeParam implements Serializable {
    public boolean enable;
    public int enterPosition;
    public boolean isPhoto;
    public boolean isTwoColumn;
    public boolean lazyScroll;
    public boolean preScroll;
    public boolean preScrolled;

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getEnterPosition() {
        return this.enterPosition;
    }

    public final boolean getLazyScroll() {
        return this.lazyScroll;
    }

    public final boolean getPreScroll() {
        return this.preScroll;
    }

    public final boolean getPreScrolled() {
        return this.preScrolled;
    }

    public final boolean isPhoto() {
        return this.isPhoto;
    }

    public final boolean isTwoColumn() {
        return this.isTwoColumn;
    }

    public SearchDragSwipeParam() {
        this(false, -1, false, false, false, false);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnterPosition(int i) {
        this.enterPosition = i;
    }

    public final void setLazyScroll(boolean z) {
        this.lazyScroll = z;
    }

    public final void setPhoto(boolean z) {
        this.isPhoto = z;
    }

    public final void setPreScroll(boolean z) {
        this.preScroll = z;
    }

    public final void setPreScrolled(boolean z) {
        this.preScrolled = z;
    }

    public final void setTwoColumn(boolean z) {
        this.isTwoColumn = z;
    }

    public SearchDragSwipeParam(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.enable = z;
        this.enterPosition = i;
        this.isTwoColumn = z2;
        this.isPhoto = z3;
        this.preScroll = z4;
        this.lazyScroll = z5;
    }
}
