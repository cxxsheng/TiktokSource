package com.ss.android.ugc.aweme.tools.infini.core.container;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AreaPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AreaPriority[] $VALUES;
    public static final AreaPriority DEFAULT;
    public static final AreaPriority HIGHT;
    public static final AreaPriority LOW;
    public final int value;

    public static EnumEntries<AreaPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AreaPriority[] values() {
        return (AreaPriority[]) $VALUES.clone();
    }

    static {
        AreaPriority areaPriority = new AreaPriority("HIGHT", 0, 100);
        HIGHT = areaPriority;
        AreaPriority areaPriority2 = new AreaPriority("DEFAULT", 1, CameraPositionSearchWaitTime.DEFAULT);
        DEFAULT = areaPriority2;
        AreaPriority areaPriority3 = new AreaPriority("LOW", 2, 300);
        LOW = areaPriority3;
        AreaPriority[] areaPriorityArr = {areaPriority, areaPriority2, areaPriority3};
        $VALUES = areaPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(areaPriorityArr);
    }

    public static AreaPriority valueOf(String str) {
        return (AreaPriority) Enum.valueOf(AreaPriority.class, str);
    }

    public AreaPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
