package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.C843590WwM;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class OrientationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrientationType[] $VALUES;
    public static final C843590WwM Companion;
    public static final OrientationType HALF_SCREEN;
    public static final OrientationType LANDSCAPE_FULL_SCREEN;
    public static final OrientationType PORTRAIT_FULL_SCREEN;
    public final boolean inFullScreen;
    public final boolean inPortrait;
    public final int value;

    public static EnumEntries<OrientationType> getEntries() {
        return $ENTRIES;
    }

    public final boolean getInFullScreen() {
        return this.inFullScreen;
    }

    public final boolean getInPortrait() {
        return this.inPortrait;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrientationType[] values() {
        return (OrientationType[]) $VALUES.clone();
    }

    static {
        OrientationType orientationType = new OrientationType(0, 1, "HALF_SCREEN", false, true);
        HALF_SCREEN = orientationType;
        OrientationType orientationType2 = new OrientationType(1, 2, "PORTRAIT_FULL_SCREEN", true, true);
        PORTRAIT_FULL_SCREEN = orientationType2;
        OrientationType orientationType3 = new OrientationType(2, 3, "LANDSCAPE_FULL_SCREEN", true, false);
        LANDSCAPE_FULL_SCREEN = orientationType3;
        OrientationType[] orientationTypeArr = {orientationType, orientationType2, orientationType3};
        $VALUES = orientationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orientationTypeArr);
        Companion = new C843590WwM();
    }

    public static OrientationType valueOf(String str) {
        return (OrientationType) Enum.valueOf(OrientationType.class, str);
    }

    public OrientationType(int i, int i2, String str, boolean z, boolean z2) {
        this.value = i2;
        this.inFullScreen = z;
        this.inPortrait = z2;
    }
}
