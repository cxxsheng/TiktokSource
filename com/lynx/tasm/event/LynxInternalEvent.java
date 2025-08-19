package com.lynx.tasm.event;

import java.util.Map;

/* loaded from: classes32.dex */
public class LynxInternalEvent {
    public int mInternalEventId;
    public int mTag;

    public Map<String, Object> getParams() {
        return null;
    }

    public int getEventId() {
        return this.mInternalEventId;
    }

    public int getTag() {
        return this.mTag;
    }

    public LynxInternalEvent(int i, int i2) {
        this.mTag = i;
        this.mInternalEventId = i2;
    }
}
