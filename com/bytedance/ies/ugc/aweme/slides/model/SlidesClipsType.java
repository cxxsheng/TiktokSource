package com.bytedance.ies.ugc.aweme.slides.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SlidesClipsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlidesClipsType[] $VALUES;
    public static final SlidesClipsType CLIPS_REPO;
    public static final SlidesClipsType DEFAULT;
    public static final SlidesClipsType MULTI_BITRATE_REPO;

    public static EnumEntries<SlidesClipsType> getEntries() {
        return $ENTRIES;
    }

    public static SlidesClipsType[] values() {
        return (SlidesClipsType[]) $VALUES.clone();
    }

    static {
        SlidesClipsType slidesClipsType = new SlidesClipsType("DEFAULT", 0);
        DEFAULT = slidesClipsType;
        SlidesClipsType slidesClipsType2 = new SlidesClipsType("CLIPS_REPO", 1);
        CLIPS_REPO = slidesClipsType2;
        SlidesClipsType slidesClipsType3 = new SlidesClipsType("MULTI_BITRATE_REPO", 2);
        MULTI_BITRATE_REPO = slidesClipsType3;
        SlidesClipsType[] slidesClipsTypeArr = {slidesClipsType, slidesClipsType2, slidesClipsType3};
        $VALUES = slidesClipsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slidesClipsTypeArr);
    }

    public static SlidesClipsType valueOf(String str) {
        return (SlidesClipsType) Enum.valueOf(SlidesClipsType.class, str);
    }

    public SlidesClipsType(String str, int i) {
    }
}
