package com.bytedance.ies.mediaprocessors.delegates_jni;

import X.C713380Rrp;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum GroupTaskType {
    SINGLE,
    COMPUTATION,
    IO,
    TRAMPOLINE,
    NEW_THREAD;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static GroupTaskType swigToEnum(int i) {
        GroupTaskType[] groupTaskTypeArr = (GroupTaskType[]) GroupTaskType.class.getEnumConstants();
        if (i < groupTaskTypeArr.length && i >= 0) {
            GroupTaskType groupTaskType = groupTaskTypeArr[i];
            if (groupTaskType.swigValue == i) {
                return groupTaskType;
            }
        }
        for (GroupTaskType groupTaskType2 : groupTaskTypeArr) {
            if (groupTaskType2.swigValue == i) {
                return groupTaskType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(GroupTaskType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    GroupTaskType() {
        int i = C713380Rrp.LIZ;
        C713380Rrp.LIZ = i + 1;
        this.swigValue = i;
    }

    GroupTaskType(GroupTaskType groupTaskType) {
        int i = groupTaskType.swigValue;
        this.swigValue = i;
        C713380Rrp.LIZ = i + 1;
    }

    GroupTaskType(int i) {
        this.swigValue = i;
        C713380Rrp.LIZ = i + 1;
    }
}
