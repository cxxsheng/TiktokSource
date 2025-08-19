package com.bytedance.android.window.shop.innerflow.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ControllerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ControllerType[] $VALUES;
    public static final ControllerType BARRAGE;
    public static final ControllerType VOLUME;

    public static EnumEntries<ControllerType> getEntries() {
        return $ENTRIES;
    }

    public static ControllerType[] values() {
        return (ControllerType[]) $VALUES.clone();
    }

    static {
        ControllerType controllerType = new ControllerType("VOLUME", 0);
        VOLUME = controllerType;
        ControllerType controllerType2 = new ControllerType("BARRAGE", 1);
        BARRAGE = controllerType2;
        ControllerType[] controllerTypeArr = {controllerType, controllerType2};
        $VALUES = controllerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(controllerTypeArr);
    }

    public static ControllerType valueOf(String str) {
        return (ControllerType) Enum.valueOf(ControllerType.class, str);
    }

    public ControllerType(String str, int i) {
    }
}
