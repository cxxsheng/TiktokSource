package com.bytedance.android.shopping.api.anchorv3;

import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ECProductDetailPageShowStyle implements Serializable {
    public final boolean asyncInflate;
    public boolean fullMode;
    public final int showSkuPanel;
    public final boolean wrappedWithActivity;

    public final boolean getAsyncInflate() {
        return this.asyncInflate;
    }

    public final boolean getFullMode() {
        return this.fullMode;
    }

    public final int getShowSkuPanel() {
        return this.showSkuPanel;
    }

    public final boolean getWrappedWithActivity() {
        return this.wrappedWithActivity;
    }

    public ECProductDetailPageShowStyle() {
        this(false, false, 0, true);
    }

    public final void setFullMode(boolean z) {
        this.fullMode = z;
    }

    public ECProductDetailPageShowStyle(boolean z, boolean z2, int i, boolean z3) {
        this.fullMode = z;
        this.wrappedWithActivity = z2;
        this.showSkuPanel = i;
        this.asyncInflate = z3;
    }
}
