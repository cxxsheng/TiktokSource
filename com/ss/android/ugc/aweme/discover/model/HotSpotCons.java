package com.ss.android.ugc.aweme.discover.model;

/* loaded from: classes22.dex */
public final class HotSpotCons {
    public static final int TYPE_NORMAL = 0;
    public static final HotSpotCons INSTANCE = new HotSpotCons();
    public static final int TYPE_LIST = 1;
    public static final int TYPE_RISING = 2;
    public static final int TYPE_TOPIC = 3;
    public static final int TYPE_NEARBY = 9;
    public static final int TYPE_HISTORY = 11;

    public static int LIZ() {
        return TYPE_HISTORY;
    }

    public static int LIZIZ() {
        return TYPE_NEARBY;
    }

    public static int LIZJ() {
        return TYPE_NORMAL;
    }

    public static int LIZLLL() {
        return TYPE_RISING;
    }

    public static int LJ() {
        return TYPE_TOPIC;
    }
}
