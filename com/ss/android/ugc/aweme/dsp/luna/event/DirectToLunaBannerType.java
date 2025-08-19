package com.ss.android.ugc.aweme.dsp.luna.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DirectToLunaBannerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectToLunaBannerType[] $VALUES;
    public static final DirectToLunaBannerType DOWNLOAD;
    public static final DirectToLunaBannerType GUIDE_LUNA;
    public final String value;

    public static EnumEntries<DirectToLunaBannerType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DirectToLunaBannerType[] values() {
        return (DirectToLunaBannerType[]) $VALUES.clone();
    }

    static {
        DirectToLunaBannerType directToLunaBannerType = new DirectToLunaBannerType("GUIDE_LUNA", 0, "full_version");
        GUIDE_LUNA = directToLunaBannerType;
        DirectToLunaBannerType directToLunaBannerType2 = new DirectToLunaBannerType("DOWNLOAD", 1, "download");
        DOWNLOAD = directToLunaBannerType2;
        DirectToLunaBannerType[] directToLunaBannerTypeArr = {directToLunaBannerType, directToLunaBannerType2};
        $VALUES = directToLunaBannerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directToLunaBannerTypeArr);
    }

    public static DirectToLunaBannerType valueOf(String str) {
        return (DirectToLunaBannerType) Enum.valueOf(DirectToLunaBannerType.class, str);
    }

    public DirectToLunaBannerType(String str, int i, String str2) {
        this.value = str2;
    }
}
