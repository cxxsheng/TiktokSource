package com.ss.android.ugc.aweme.services.composer.feature.camera.basic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class BasicCameraPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BasicCameraPosition[] $VALUES;
    public final int value;
    public static final BasicCameraPosition BasicCameraPositionDefault = new BasicCameraPosition("BasicCameraPositionDefault", 0, 1);
    public static final BasicCameraPosition BasicCameraBack = new BasicCameraPosition("BasicCameraBack", 1, 2);
    public static final BasicCameraPosition BasicCameraPositionFront = new BasicCameraPosition("BasicCameraPositionFront", 2, 3);

    public static final /* synthetic */ BasicCameraPosition[] $values() {
        return new BasicCameraPosition[]{BasicCameraPositionDefault, BasicCameraBack, BasicCameraPositionFront};
    }

    public static EnumEntries<BasicCameraPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BasicCameraPosition[] values() {
        return (BasicCameraPosition[]) $VALUES.clone();
    }

    static {
        BasicCameraPosition[] basicCameraPositionArr$values = $values();
        $VALUES = basicCameraPositionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(basicCameraPositionArr$values);
    }

    public static BasicCameraPosition valueOf(String str) {
        return (BasicCameraPosition) Enum.valueOf(BasicCameraPosition.class, str);
    }

    public BasicCameraPosition(String str, int i, int i2) {
        this.value = i2;
    }
}
