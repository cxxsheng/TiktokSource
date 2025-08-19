package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorTextBoldType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorTextBoldType[] $VALUES;
    public static final AnchorTextBoldType Blod;
    public static final AnchorTextBoldType Default;
    public final int value;

    public static EnumEntries<AnchorTextBoldType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorTextBoldType[] values() {
        return (AnchorTextBoldType[]) $VALUES.clone();
    }

    static {
        AnchorTextBoldType anchorTextBoldType = new AnchorTextBoldType("Default", 0, 0);
        Default = anchorTextBoldType;
        AnchorTextBoldType anchorTextBoldType2 = new AnchorTextBoldType("Blod", 1, 1);
        Blod = anchorTextBoldType2;
        AnchorTextBoldType[] anchorTextBoldTypeArr = {anchorTextBoldType, anchorTextBoldType2};
        $VALUES = anchorTextBoldTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorTextBoldTypeArr);
    }

    public static AnchorTextBoldType valueOf(String str) {
        return (AnchorTextBoldType) Enum.valueOf(AnchorTextBoldType.class, str);
    }

    public AnchorTextBoldType(String str, int i, int i2) {
        this.value = i2;
    }
}
