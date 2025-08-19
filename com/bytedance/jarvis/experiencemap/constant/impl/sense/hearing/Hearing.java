package com.bytedance.jarvis.experiencemap.constant.impl.sense.hearing;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;
import com.bytedance.jarvis.experiencemap.constant.impl.sense.Sense;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class Hearing {
    public static final /* synthetic */ Hearing[] $VALUES;
    public static final Hearing VOLUME;
    public final int mode = 1;

    public int value() {
        return this.mode;
    }

    static {
        Hearing hearing = new Hearing();
        VOLUME = hearing;
        $VALUES = new Hearing[]{hearing};
    }

    public static Hearing[] values() {
        return (Hearing[]) $VALUES.clone();
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.HEARING.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.HEARING.value(), this.mode, 0L);
    }

    public static Hearing valueOf(String str) {
        return (Hearing) Enum.valueOf(Hearing.class, str);
    }
}
