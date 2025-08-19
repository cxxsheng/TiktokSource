package com.bytedance.jarvis.experiencemap.constant.impl.sense;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum Sense {
    VISION(0),
    HEARING(1),
    INTERACTION(2),
    SHAKE(3);

    public final int type;

    public int value() {
        return this.type;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), this.type, 255L, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), this.type, 0L, 0L);
    }

    Sense(int i) {
        this.type = i;
    }
}
