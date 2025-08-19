package com.bytedance.dux.gestureguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class GestureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GestureType[] $VALUES;
    public static final GestureType DoubleTap;
    public static final GestureType Dynamic;
    public static final GestureType LongPress;
    public static final GestureType Pointer;
    public static final GestureType SwipeDown;
    public static final GestureType SwipeLeft;
    public static final GestureType SwipeRight;
    public static final GestureType SwipeUp;
    public static final GestureType Tap;
    public final String animImgFolderName;
    public final String animResName;

    public GestureType() {
        throw null;
    }

    public static EnumEntries<GestureType> getEntries() {
        return $ENTRIES;
    }

    public final String getAnimImgFolderName() {
        return this.animImgFolderName;
    }

    public final String getAnimResName() {
        return this.animResName;
    }

    public static GestureType[] values() {
        return (GestureType[]) $VALUES.clone();
    }

    static {
        GestureType gestureType = new GestureType("DoubleTap", 0, "doubleTap.json", null, 2, null);
        DoubleTap = gestureType;
        GestureType gestureType2 = new GestureType("LongPress", 1, "longPress.json", null, 2, null);
        LongPress = gestureType2;
        GestureType gestureType3 = new GestureType("SwipeDown", 2, "swipeDown.json", null, 2, null);
        SwipeDown = gestureType3;
        GestureType gestureType4 = new GestureType("SwipeLeft", 3, "swipeLeft.json", null, 2, null);
        SwipeLeft = gestureType4;
        GestureType gestureType5 = new GestureType("SwipeRight", 4, "swipeRight.json", null, 2, null);
        SwipeRight = gestureType5;
        GestureType gestureType6 = new GestureType("SwipeUp", 5, "swipeUp.json", null, 2, null);
        SwipeUp = gestureType6;
        GestureType gestureType7 = new GestureType("Tap", 6, "tap.json", null, 2, null);
        Tap = gestureType7;
        GestureType gestureType8 = new GestureType("Pointer", 7, "pointer.json", null, 2, null);
        Pointer = gestureType8;
        GestureType gestureType9 = new GestureType("Dynamic", 8, "", null, 2, null);
        Dynamic = gestureType9;
        GestureType[] gestureTypeArr = {gestureType, gestureType2, gestureType3, gestureType4, gestureType5, gestureType6, gestureType7, gestureType8, gestureType9};
        $VALUES = gestureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gestureTypeArr);
    }

    public static GestureType valueOf(String str) {
        return (GestureType) Enum.valueOf(GestureType.class, str);
    }

    public GestureType(String str, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str3 = (i2 & 2) != 0 ? "gesture/images/" : str3;
        this.animResName = str2;
        this.animImgFolderName = str3;
    }
}
