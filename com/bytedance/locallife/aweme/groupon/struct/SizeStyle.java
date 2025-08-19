package com.bytedance.locallife.aweme.groupon.struct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class SizeStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SizeStyle[] $VALUES;
    public static final SizeStyle SIZE_7;
    public static final SizeStyle SIZE_9;
    public final String originName;

    public static EnumEntries<SizeStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getOriginName() {
        return this.originName;
    }

    public static SizeStyle[] values() {
        return (SizeStyle[]) $VALUES.clone();
    }

    static {
        SizeStyle sizeStyle = new SizeStyle("SIZE_7", 0, "size_7");
        SIZE_7 = sizeStyle;
        SizeStyle sizeStyle2 = new SizeStyle("SIZE_9", 1, "size_9");
        SIZE_9 = sizeStyle2;
        SizeStyle[] sizeStyleArr = {sizeStyle, sizeStyle2};
        $VALUES = sizeStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sizeStyleArr);
    }

    public static SizeStyle valueOf(String str) {
        return (SizeStyle) Enum.valueOf(SizeStyle.class, str);
    }

    public SizeStyle(String str, int i, String str2) {
        this.originName = str2;
    }
}
