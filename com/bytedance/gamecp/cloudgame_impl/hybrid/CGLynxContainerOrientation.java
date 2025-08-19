package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.C197355123i;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGLynxContainerOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxContainerOrientation[] $VALUES;
    public static final C197355123i Companion;
    public static final CGLynxContainerOrientation LANDSCAPE;
    public static final CGLynxContainerOrientation PORTRAIT;
    public final int value;

    public static EnumEntries<CGLynxContainerOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxContainerOrientation[] values() {
        return (CGLynxContainerOrientation[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.123i] */
    static {
        CGLynxContainerOrientation cGLynxContainerOrientation = new CGLynxContainerOrientation("PORTRAIT", 0, 0);
        PORTRAIT = cGLynxContainerOrientation;
        CGLynxContainerOrientation cGLynxContainerOrientation2 = new CGLynxContainerOrientation("LANDSCAPE", 1, 1);
        LANDSCAPE = cGLynxContainerOrientation2;
        CGLynxContainerOrientation[] cGLynxContainerOrientationArr = {cGLynxContainerOrientation, cGLynxContainerOrientation2};
        $VALUES = cGLynxContainerOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxContainerOrientationArr);
        Companion = new Object() { // from class: X.123i
        };
    }

    public static CGLynxContainerOrientation valueOf(String str) {
        return (CGLynxContainerOrientation) Enum.valueOf(CGLynxContainerOrientation.class, str);
    }

    public CGLynxContainerOrientation(String str, int i, int i2) {
        this.value = i2;
    }
}
