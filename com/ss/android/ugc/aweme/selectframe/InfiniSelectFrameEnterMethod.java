package com.ss.android.ugc.aweme.selectframe;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InfiniSelectFrameEnterMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniSelectFrameEnterMethod[] $VALUES;
    public static final InfiniSelectFrameEnterMethod ADD_FRAME;
    public static final InfiniSelectFrameEnterMethod CHOOSE_FRAME_BY_BUBBLE;
    public final String mobType;

    public static EnumEntries<InfiniSelectFrameEnterMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getMobType() {
        return this.mobType;
    }

    public static InfiniSelectFrameEnterMethod[] values() {
        return (InfiniSelectFrameEnterMethod[]) $VALUES.clone();
    }

    static {
        InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod = new InfiniSelectFrameEnterMethod("CHOOSE_FRAME_BY_BUBBLE", 0, "pic");
        CHOOSE_FRAME_BY_BUBBLE = infiniSelectFrameEnterMethod;
        InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod2 = new InfiniSelectFrameEnterMethod("ADD_FRAME", 1, UGCMonitor.TYPE_VIDEO);
        ADD_FRAME = infiniSelectFrameEnterMethod2;
        InfiniSelectFrameEnterMethod[] infiniSelectFrameEnterMethodArr = {infiniSelectFrameEnterMethod, infiniSelectFrameEnterMethod2};
        $VALUES = infiniSelectFrameEnterMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniSelectFrameEnterMethodArr);
    }

    public static InfiniSelectFrameEnterMethod valueOf(String str) {
        return (InfiniSelectFrameEnterMethod) Enum.valueOf(InfiniSelectFrameEnterMethod.class, str);
    }

    public InfiniSelectFrameEnterMethod(String str, int i, String str2) {
        this.mobType = str2;
    }
}
