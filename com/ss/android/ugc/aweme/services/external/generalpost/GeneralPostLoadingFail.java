package com.ss.android.ugc.aweme.services.external.generalpost;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class GeneralPostLoadingFail {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralPostLoadingFail[] $VALUES;
    public final String reason;
    public static final GeneralPostLoadingFail OPEN_ABILITY = new GeneralPostLoadingFail("OPEN_ABILITY", 0, "parse open ability error");
    public static final GeneralPostLoadingFail InfiniComposerNull = new GeneralPostLoadingFail("InfiniComposerNull", 1, "infiniComposer is null");
    public static final GeneralPostLoadingFail CreationCacheNull = new GeneralPostLoadingFail("CreationCacheNull", 2, "creationCache is null");
    public static final GeneralPostLoadingFail PixelPlasticModelNull = new GeneralPostLoadingFail("PixelPlasticModelNull", 3, "pixelPlasticModel is null");
    public static final GeneralPostLoadingFail ClipsNull = new GeneralPostLoadingFail("ClipsNull", 4, "clips is null");
    public static final GeneralPostLoadingFail NetworkError = new GeneralPostLoadingFail("NetworkError", 5, "network error");
    public static final GeneralPostLoadingFail SchemaFormatError = new GeneralPostLoadingFail("SchemaFormatError", 6, "schema format error");
    public static final GeneralPostLoadingFail ComposerDataError = new GeneralPostLoadingFail("ComposerDataError", 7, "composer data error");
    public static final GeneralPostLoadingFail Other = new GeneralPostLoadingFail("Other", 8, "other");

    public static final /* synthetic */ GeneralPostLoadingFail[] $values() {
        return new GeneralPostLoadingFail[]{OPEN_ABILITY, InfiniComposerNull, CreationCacheNull, PixelPlasticModelNull, ClipsNull, NetworkError, SchemaFormatError, ComposerDataError, Other};
    }

    public static EnumEntries<GeneralPostLoadingFail> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static GeneralPostLoadingFail[] values() {
        return (GeneralPostLoadingFail[]) $VALUES.clone();
    }

    static {
        GeneralPostLoadingFail[] generalPostLoadingFailArr$values = $values();
        $VALUES = generalPostLoadingFailArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(generalPostLoadingFailArr$values);
    }

    public static GeneralPostLoadingFail valueOf(String str) {
        return (GeneralPostLoadingFail) Enum.valueOf(GeneralPostLoadingFail.class, str);
    }

    public GeneralPostLoadingFail(String str, int i, String str2) {
        this.reason = str2;
    }
}
