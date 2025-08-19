package com.bytedance.android.livesdk.performance;

import kotlin.jvm.JvmStatic;

/* loaded from: classes52.dex */
public final class LiveRoomNumberCounter {
    public static final Companion Companion = new Companion();
    public static int LIZ = 1;

    public static final int getRoomCount() {
        return Companion.getRoomCount();
    }

    public static final class Companion {
        public final int getRoomCount() {
            return LiveRoomNumberCounter.LIZ;
        }
    }

    @JvmStatic
    public static final void increaseRoomCount() {
        LIZ = Companion.getRoomCount() + 1;
    }

    @JvmStatic
    public static final void resetRoomCount() {
        Companion.getClass();
        LIZ = 1;
    }
}
