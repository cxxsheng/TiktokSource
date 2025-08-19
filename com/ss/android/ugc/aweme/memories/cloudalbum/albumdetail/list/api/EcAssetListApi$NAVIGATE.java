package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class EcAssetListApi$NAVIGATE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcAssetListApi$NAVIGATE[] $VALUES;
    public static final EcAssetListApi$NAVIGATE TO_CHOOSE_MEDIA;
    public static final EcAssetListApi$NAVIGATE TO_PREVIEW_MEDIA;

    /* renamed from: goto, reason: not valid java name */
    public final int f50goto;

    public static EnumEntries<EcAssetListApi$NAVIGATE> getEntries() {
        return $ENTRIES;
    }

    public final int getGoto() {
        return this.f50goto;
    }

    public static EcAssetListApi$NAVIGATE[] values() {
        return (EcAssetListApi$NAVIGATE[]) $VALUES.clone();
    }

    static {
        EcAssetListApi$NAVIGATE ecAssetListApi$NAVIGATE = new EcAssetListApi$NAVIGATE("TO_CHOOSE_MEDIA", 0, 1);
        TO_CHOOSE_MEDIA = ecAssetListApi$NAVIGATE;
        EcAssetListApi$NAVIGATE ecAssetListApi$NAVIGATE2 = new EcAssetListApi$NAVIGATE("TO_PREVIEW_MEDIA", 1, 2);
        TO_PREVIEW_MEDIA = ecAssetListApi$NAVIGATE2;
        EcAssetListApi$NAVIGATE[] ecAssetListApi$NAVIGATEArr = {ecAssetListApi$NAVIGATE, ecAssetListApi$NAVIGATE2};
        $VALUES = ecAssetListApi$NAVIGATEArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecAssetListApi$NAVIGATEArr);
    }

    public static EcAssetListApi$NAVIGATE valueOf(String str) {
        return (EcAssetListApi$NAVIGATE) Enum.valueOf(EcAssetListApi$NAVIGATE.class, str);
    }

    public EcAssetListApi$NAVIGATE(String str, int i, int i2) {
        this.f50goto = i2;
    }
}
