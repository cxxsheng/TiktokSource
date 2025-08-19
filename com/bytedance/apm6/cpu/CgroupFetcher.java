package com.bytedance.apm6.cpu;

import android.os.Process;

/* loaded from: classes21.dex */
public final class CgroupFetcher {
    public static final int LIZ = Process.myPid();

    public enum CGROUP_LEVEL {
        UNKNOWN(-1),
        TOP_APP(0),
        FOREGROUND(1),
        BACKGROUND(2);

        public final int value;

        public static CGROUP_LEVEL valueOf(int i) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return UNKNOWN;
                        }
                        return BACKGROUND;
                    }
                    return FOREGROUND;
                }
                return TOP_APP;
            }
            return UNKNOWN;
        }

        CGROUP_LEVEL(int i) {
            this.value = i;
        }
    }
}
