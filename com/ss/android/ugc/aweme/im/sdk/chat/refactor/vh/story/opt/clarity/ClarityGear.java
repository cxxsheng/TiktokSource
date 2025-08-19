package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ClarityGear {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClarityGear[] $VALUES;
    public static final ClarityGear LARGE;
    public static final ClarityGear LONG;
    public static final ClarityGear MEDIUM;
    public static final ClarityGear ORIGIN;
    public static final ClarityGear STILL;
    public static final ClarityGear THUMB;
    public final String sizeStr;

    public static EnumEntries<ClarityGear> getEntries() {
        return $ENTRIES;
    }

    public final String getSize() {
        return this.sizeStr;
    }

    public static ClarityGear[] values() {
        return (ClarityGear[]) $VALUES.clone();
    }

    static {
        ClarityGear clarityGear = new ClarityGear("STILL", 0, "still");
        STILL = clarityGear;
        ClarityGear clarityGear2 = new ClarityGear("THUMB", 1, "thumb");
        THUMB = clarityGear2;
        ClarityGear clarityGear3 = new ClarityGear("MEDIUM", 2, "medium");
        MEDIUM = clarityGear3;
        ClarityGear clarityGear4 = new ClarityGear("LARGE", 3, "large");
        LARGE = clarityGear4;
        ClarityGear clarityGear5 = new ClarityGear("ORIGIN", 4, "");
        ORIGIN = clarityGear5;
        ClarityGear clarityGear6 = new ClarityGear("LONG", 5, "long");
        LONG = clarityGear6;
        ClarityGear[] clarityGearArr = {clarityGear, clarityGear2, clarityGear3, clarityGear4, clarityGear5, clarityGear6};
        $VALUES = clarityGearArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clarityGearArr);
    }

    public static ClarityGear valueOf(String str) {
        return (ClarityGear) Enum.valueOf(ClarityGear.class, str);
    }

    public ClarityGear(String str, int i, String str2) {
        this.sizeStr = str2;
    }
}
