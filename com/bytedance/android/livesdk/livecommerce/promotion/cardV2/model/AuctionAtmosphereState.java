package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AuctionAtmosphereState implements Serializable {
    public boolean isFold;
    public String lastInfo = "";
    public int lastType;

    public final String getLastInfo() {
        return this.lastInfo;
    }

    public final int getLastType() {
        return this.lastType;
    }

    public final boolean isFold() {
        return this.isFold;
    }

    public final void reset() {
        this.lastInfo = "";
        this.lastType = 0;
    }

    public final void setFold(boolean z) {
        this.isFold = z;
    }

    public final void setLastType(int i) {
        this.lastType = i;
    }

    public final void setLastInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastInfo = str;
    }
}
