package com.facebook.imagepipeline.common;

import X.C1891160zCh;

/* loaded from: classes32.dex */
public enum Priority {
    LOW,
    MEDIUM,
    HIGH,
    IMMEDIATE;

    public static int getIntPriorityValue(Priority priority) {
        int i = C1891160zCh.LIZ[priority.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return 1;
                }
                return 3;
            }
            return 2;
        }
        return 0;
    }

    public static Priority getHigherPriority(Priority priority, Priority priority2) {
        if (priority == null) {
            return priority2;
        }
        if (priority2 == null || priority.ordinal() > priority2.ordinal()) {
            return priority;
        }
        return priority2;
    }

    public static Priority getLowerPriority(Priority priority, Priority priority2) {
        if (priority == null) {
            return priority2;
        }
        if (priority2 == null || priority.ordinal() < priority2.ordinal()) {
            return priority;
        }
        return priority2;
    }
}
