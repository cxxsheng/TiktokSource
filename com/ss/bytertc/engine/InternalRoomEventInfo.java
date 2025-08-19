package com.ss.bytertc.engine;

/* loaded from: classes8.dex */
public class InternalRoomEventInfo {
    public long forbiddenTime;

    public InternalRoomEventInfo(long j) {
        this.forbiddenTime = j;
    }

    public static InternalRoomEventInfo create(long j) {
        return new InternalRoomEventInfo(j);
    }
}
