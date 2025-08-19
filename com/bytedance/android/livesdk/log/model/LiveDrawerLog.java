package com.bytedance.android.livesdk.log.model;

/* loaded from: classes52.dex */
public final class LiveDrawerLog {
    public static final Companion Companion = new Companion();
    public static final String[] LIZIZ = {"drawer_page", "is_hot"};
    public long LIZ = -1;

    public static final class Companion {
        public final String[] getLIVE_DRAWER_LOG_KEYS() {
            return LiveDrawerLog.LIZIZ;
        }
    }

    public final long getRoomId() {
        return this.LIZ;
    }

    public final LiveDrawerLog setRoomId(long j) {
        this.LIZ = j;
        return this;
    }
}
