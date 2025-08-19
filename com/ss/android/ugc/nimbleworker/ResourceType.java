package com.ss.android.ugc.nimbleworker;

/* loaded from: classes21.dex */
public enum ResourceType {
    DIRECT(0),
    MAIN(1),
    MIXED(10),
    LOCAL_IO(20),
    REMOTE_IO(30),
    THREAD_REALTIME(80),
    THREAD_HIGH(90),
    THREAD_NORMAL(100),
    THREAD_LOW(110);

    public final int level;

    public int getLevel() {
        return this.level;
    }

    ResourceType(int i) {
        this.level = i;
    }
}
