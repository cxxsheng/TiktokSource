package com.bytedance.jarvis.experiencemap.constant.impl.info;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum Runtime {
    CPU(1),
    MEMORY(2),
    PAGE_FAULT(3),
    GC(4),
    GPU(5),
    IO(6),
    GC_DETAIL(7),
    JIT(8),
    VIEW(9),
    TRAFFIC(10),
    RESOURCE(11),
    PROCESS(12);

    public final int mode;

    public int value() {
        return this.mode;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_INFO.value(), UserInfo.RUNTIME.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_INFO.value(), UserInfo.RUNTIME.value(), this.mode, 0L);
    }

    public long getId(int i) {
        return C1282230jMY.LIZ(All.USER_INFO.value(), UserInfo.RUNTIME.value(), this.mode, i);
    }

    Runtime(int i) {
        this.mode = i;
    }
}
