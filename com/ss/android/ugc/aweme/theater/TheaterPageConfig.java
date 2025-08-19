package com.ss.android.ugc.aweme.theater;

import java.io.Serializable;

/* loaded from: classes45.dex */
public final class TheaterPageConfig implements Serializable {
    public final boolean inBottomTab;
    public final boolean inTopTab;
    public final boolean showBackBtn;
    public final boolean showTitle;

    public final boolean getInBottomTab() {
        return this.inBottomTab;
    }

    public final boolean getInTopTab() {
        return this.inTopTab;
    }

    public final boolean getShowBackBtn() {
        return this.showBackBtn;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public TheaterPageConfig() {
        this(false, false, true, true);
    }

    public TheaterPageConfig(boolean z, boolean z2, boolean z3, boolean z4) {
        this.inBottomTab = z;
        this.inTopTab = z2;
        this.showBackBtn = z3;
        this.showTitle = z4;
    }
}
