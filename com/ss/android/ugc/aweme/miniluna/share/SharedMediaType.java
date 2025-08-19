package com.ss.android.ugc.aweme.miniluna.share;

import X.C2197921AtP;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class SharedMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharedMediaType[] $VALUES;
    public static final C2197921AtP Companion;
    public static final SharedMediaType TRACK;
    public static final SharedMediaType UGC_CLIP;
    public static final SharedMediaType UGC_VIDEO;
    public final String value;

    public static EnumEntries<SharedMediaType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SharedMediaType[] values() {
        return (SharedMediaType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1AtP] */
    static {
        SharedMediaType sharedMediaType = new SharedMediaType("TRACK", 0, "track");
        TRACK = sharedMediaType;
        SharedMediaType sharedMediaType2 = new SharedMediaType("UGC_CLIP", 1, "ugc_clip");
        UGC_CLIP = sharedMediaType2;
        SharedMediaType sharedMediaType3 = new SharedMediaType("UGC_VIDEO", 2, "ugc_video");
        UGC_VIDEO = sharedMediaType3;
        SharedMediaType[] sharedMediaTypeArr = {sharedMediaType, sharedMediaType2, sharedMediaType3};
        $VALUES = sharedMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharedMediaTypeArr);
        Companion = new Object() { // from class: X.1AtP
        };
    }

    public static SharedMediaType valueOf(String str) {
        return (SharedMediaType) Enum.valueOf(SharedMediaType.class, str);
    }

    public SharedMediaType(String str, int i, String str2) {
        this.value = str2;
    }
}
