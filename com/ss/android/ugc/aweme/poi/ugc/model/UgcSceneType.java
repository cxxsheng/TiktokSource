package com.ss.android.ugc.aweme.poi.ugc.model;

import X.C16FM;

/* loaded from: classes38.dex */
public enum UgcSceneType {
    POI(0),
    POI_UGC_LIST(1),
    SPU_UGC_LIST(2),
    STAFF(4),
    LIFE_VIDEO(3),
    FEED_POI_UGC_LIST(7),
    FEED_SPU_UGC_LIST(8);

    public static final C16FM Companion = new C16FM();
    public final int value;

    public final int getValue() {
        return this.value;
    }

    UgcSceneType(int i) {
        this.value = i;
    }
}
