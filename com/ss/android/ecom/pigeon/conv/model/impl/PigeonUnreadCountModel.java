package com.ss.android.ecom.pigeon.conv.model.impl;

/* loaded from: classes19.dex */
public final class PigeonUnreadCountModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final int getBadgeCount() {
        return this.LIZ;
    }

    public final int getReadBadgeCount() {
        return this.LIZIZ;
    }

    public final int getUnreadCount() {
        return this.LIZJ;
    }

    public PigeonUnreadCountModel(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
