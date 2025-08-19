package com.ss.android.ugc.aweme.c2page.common.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class Constants$MediaTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$MediaTypeEnum[] $VALUES;
    public static final Constants$MediaTypeEnum PHOTO;
    public static final Constants$MediaTypeEnum SLIDES;
    public final String value;

    public static EnumEntries<Constants$MediaTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Constants$MediaTypeEnum[] values() {
        return (Constants$MediaTypeEnum[]) $VALUES.clone();
    }

    static {
        Constants$MediaTypeEnum constants$MediaTypeEnum = new Constants$MediaTypeEnum("PHOTO", 0, "2");
        PHOTO = constants$MediaTypeEnum;
        Constants$MediaTypeEnum constants$MediaTypeEnum2 = new Constants$MediaTypeEnum("SLIDES", 1, "42");
        SLIDES = constants$MediaTypeEnum2;
        Constants$MediaTypeEnum[] constants$MediaTypeEnumArr = {constants$MediaTypeEnum, constants$MediaTypeEnum2};
        $VALUES = constants$MediaTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$MediaTypeEnumArr);
    }

    public static Constants$MediaTypeEnum valueOf(String str) {
        return (Constants$MediaTypeEnum) Enum.valueOf(Constants$MediaTypeEnum.class, str);
    }

    public Constants$MediaTypeEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
