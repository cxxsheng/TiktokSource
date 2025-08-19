package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import X.C0V9Q;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ForceLoginStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ForceLoginStyle[] $VALUES;
    public static final C0V9Q Companion;
    public static final ForceLoginStyle FULL_NEW_USER;
    public static final ForceLoginStyle FULL_NORMAL;
    public static final ForceLoginStyle FULL_RADICAL;
    public static final ForceLoginStyle HALF_NORMAL;
    public static final ForceLoginStyle NO_FORCE_GUIDE;
    public static final Map<String, ForceLoginStyle> map;
    public final String value;

    public static EnumEntries<ForceLoginStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ForceLoginStyle[] values() {
        return (ForceLoginStyle[]) $VALUES.clone();
    }

    static {
        ForceLoginStyle forceLoginStyle = new ForceLoginStyle("NO_FORCE_GUIDE", 0, "");
        NO_FORCE_GUIDE = forceLoginStyle;
        ForceLoginStyle forceLoginStyle2 = new ForceLoginStyle("FULL_NORMAL", 1, "full_normal");
        FULL_NORMAL = forceLoginStyle2;
        ForceLoginStyle forceLoginStyle3 = new ForceLoginStyle("FULL_RADICAL", 2, "full_radical");
        FULL_RADICAL = forceLoginStyle3;
        ForceLoginStyle forceLoginStyle4 = new ForceLoginStyle("FULL_NEW_USER", 3, "full_new_user");
        FULL_NEW_USER = forceLoginStyle4;
        ForceLoginStyle forceLoginStyle5 = new ForceLoginStyle("HALF_NORMAL", 4, "half_normal");
        HALF_NORMAL = forceLoginStyle5;
        ForceLoginStyle[] forceLoginStyleArr = {forceLoginStyle, forceLoginStyle2, forceLoginStyle3, forceLoginStyle4, forceLoginStyle5};
        $VALUES = forceLoginStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(forceLoginStyleArr);
        Companion = new C0V9Q();
        ForceLoginStyle[] forceLoginStyleArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(forceLoginStyleArrValues.length), 16));
        for (ForceLoginStyle forceLoginStyle6 : forceLoginStyleArrValues) {
            linkedHashMap.put(forceLoginStyle6.value, forceLoginStyle6);
        }
        map = linkedHashMap;
    }

    public static ForceLoginStyle valueOf(String str) {
        return (ForceLoginStyle) Enum.valueOf(ForceLoginStyle.class, str);
    }

    public ForceLoginStyle(String str, int i, String str2) {
        this.value = str2;
    }
}
