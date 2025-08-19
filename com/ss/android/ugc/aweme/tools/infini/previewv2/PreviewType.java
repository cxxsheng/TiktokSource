package com.ss.android.ugc.aweme.tools.infini.previewv2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PreviewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewType[] $VALUES;
    public static final PreviewType DOUBLE;
    public static final PreviewType SINGLE;
    public final String type;

    public static EnumEntries<PreviewType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PreviewType[] values() {
        return (PreviewType[]) $VALUES.clone();
    }

    static {
        PreviewType previewType = new PreviewType("SINGLE", 0, "single");
        SINGLE = previewType;
        PreviewType previewType2 = new PreviewType("DOUBLE", 1, "double");
        DOUBLE = previewType2;
        PreviewType[] previewTypeArr = {previewType, previewType2};
        $VALUES = previewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewTypeArr);
    }

    public static PreviewType valueOf(String str) {
        return (PreviewType) Enum.valueOf(PreviewType.class, str);
    }

    public PreviewType(String str, int i, String str2) {
        this.type = str2;
    }
}
