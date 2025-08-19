package com.ss.android.ugc.aweme.port.in.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCServerResultFormat {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCServerResultFormat[] $VALUES;
    public static final AIGCServerResultFormat IMAGES;
    public static final AIGCServerResultFormat LIVEPHOTOS;
    public static final AIGCServerResultFormat MIXED;
    public static final AIGCServerResultFormat VIDEOS;

    public static EnumEntries<AIGCServerResultFormat> getEntries() {
        return $ENTRIES;
    }

    public static AIGCServerResultFormat[] values() {
        return (AIGCServerResultFormat[]) $VALUES.clone();
    }

    static {
        AIGCServerResultFormat aIGCServerResultFormat = new AIGCServerResultFormat("IMAGES", 0);
        IMAGES = aIGCServerResultFormat;
        AIGCServerResultFormat aIGCServerResultFormat2 = new AIGCServerResultFormat("VIDEOS", 1);
        VIDEOS = aIGCServerResultFormat2;
        AIGCServerResultFormat aIGCServerResultFormat3 = new AIGCServerResultFormat("LIVEPHOTOS", 2);
        LIVEPHOTOS = aIGCServerResultFormat3;
        AIGCServerResultFormat aIGCServerResultFormat4 = new AIGCServerResultFormat("MIXED", 3);
        MIXED = aIGCServerResultFormat4;
        AIGCServerResultFormat[] aIGCServerResultFormatArr = {aIGCServerResultFormat, aIGCServerResultFormat2, aIGCServerResultFormat3, aIGCServerResultFormat4};
        $VALUES = aIGCServerResultFormatArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCServerResultFormatArr);
    }

    public static AIGCServerResultFormat valueOf(String str) {
        return (AIGCServerResultFormat) Enum.valueOf(AIGCServerResultFormat.class, str);
    }

    public AIGCServerResultFormat(String str, int i) {
    }
}
