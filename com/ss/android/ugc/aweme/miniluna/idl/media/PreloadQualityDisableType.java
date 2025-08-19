package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C101A;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PreloadQualityDisableType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadQualityDisableType[] $VALUES;
    public static final C101A Companion;
    public static final PreloadQualityDisableType ENTITLEMENT;
    public static final PreloadQualityDisableType INSUFFICIENT_CACHE_SIZE;
    public static final PreloadQualityDisableType NOT_USER_SELECTED_QUALITY;
    public static final PreloadQualityDisableType NO_PRELOAD_QUALITY;
    public final String value;

    public static EnumEntries<PreloadQualityDisableType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PreloadQualityDisableType[] values() {
        return (PreloadQualityDisableType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.101A] */
    static {
        PreloadQualityDisableType preloadQualityDisableType = new PreloadQualityDisableType("ENTITLEMENT", 0, "entitlement");
        ENTITLEMENT = preloadQualityDisableType;
        PreloadQualityDisableType preloadQualityDisableType2 = new PreloadQualityDisableType("INSUFFICIENT_CACHE_SIZE", 1, "insufficient_cache_size");
        INSUFFICIENT_CACHE_SIZE = preloadQualityDisableType2;
        PreloadQualityDisableType preloadQualityDisableType3 = new PreloadQualityDisableType("NOT_USER_SELECTED_QUALITY", 2, "not_user_selected_quality");
        NOT_USER_SELECTED_QUALITY = preloadQualityDisableType3;
        PreloadQualityDisableType preloadQualityDisableType4 = new PreloadQualityDisableType("NO_PRELOAD_QUALITY", 3, "no_preload_quality");
        NO_PRELOAD_QUALITY = preloadQualityDisableType4;
        PreloadQualityDisableType[] preloadQualityDisableTypeArr = {preloadQualityDisableType, preloadQualityDisableType2, preloadQualityDisableType3, preloadQualityDisableType4};
        $VALUES = preloadQualityDisableTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadQualityDisableTypeArr);
        Companion = new Object() { // from class: X.101A
        };
    }

    public static PreloadQualityDisableType valueOf(String str) {
        return (PreloadQualityDisableType) Enum.valueOf(PreloadQualityDisableType.class, str);
    }

    public PreloadQualityDisableType(String str, int i, String str2) {
        this.value = str2;
    }
}
