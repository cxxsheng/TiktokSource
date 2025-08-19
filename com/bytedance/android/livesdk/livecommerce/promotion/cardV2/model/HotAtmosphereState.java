package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class HotAtmosphereState implements Serializable {
    public boolean hasShown;
    public boolean isFold;
    public int lastNum;
    public int lastType;

    public final boolean getHasShown() {
        return this.hasShown;
    }

    public final int getLastNum() {
        return this.lastNum;
    }

    public final int getLastType() {
        return this.lastType;
    }

    public final boolean isFold() {
        return this.isFold;
    }

    public final void reset() {
        this.hasShown = false;
        this.lastNum = 0;
        this.isFold = false;
        this.lastType = 0;
    }

    public final void setFold(boolean z) {
        this.isFold = z;
    }

    public final void setHasShown(boolean z) {
        this.hasShown = z;
    }

    public final void setLastNum(int i) {
        this.lastNum = i;
    }

    public final void setLastType(int i) {
        this.lastType = i;
    }
}
