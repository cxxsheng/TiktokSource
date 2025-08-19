package com.ss.android.ugc.aweme.search.relatedword;

import X.C884750YgY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class AwemeVideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeVideoType[] $VALUES;
    public static final AwemeVideoType AWEME_VIDEO;
    public static final AwemeVideoType AWEME_VIDEO_AD;
    public static final C884750YgY Companion;
    public static final AwemeVideoType XIGUA_VIDEO;
    public final String value;

    public static EnumEntries<AwemeVideoType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AwemeVideoType[] values() {
        return (AwemeVideoType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0YgY] */
    static {
        AwemeVideoType awemeVideoType = new AwemeVideoType("AWEME_VIDEO", 0, "aweme_video");
        AWEME_VIDEO = awemeVideoType;
        AwemeVideoType awemeVideoType2 = new AwemeVideoType("XIGUA_VIDEO", 1, "xigua_video");
        XIGUA_VIDEO = awemeVideoType2;
        AwemeVideoType awemeVideoType3 = new AwemeVideoType("AWEME_VIDEO_AD", 2, "aweme_video_ad");
        AWEME_VIDEO_AD = awemeVideoType3;
        AwemeVideoType[] awemeVideoTypeArr = {awemeVideoType, awemeVideoType2, awemeVideoType3};
        $VALUES = awemeVideoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeVideoTypeArr);
        Companion = new Object() { // from class: X.0YgY
        };
    }

    public static AwemeVideoType valueOf(String str) {
        return (AwemeVideoType) Enum.valueOf(AwemeVideoType.class, str);
    }

    public AwemeVideoType(String str, int i, String str2) {
        this.value = str2;
    }
}
