package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DetailRenderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailRenderType[] $VALUES;
    public static final DetailRenderType LIVE_RESUME;
    public static final DetailRenderType UNKNOWN;
    public static final DetailRenderType VIDEO_FIRST_FRAME;
    public static final DetailRenderType VIDEO_RESUME;
    public final String msg;

    public static EnumEntries<DetailRenderType> getEntries() {
        return $ENTRIES;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static DetailRenderType[] values() {
        return (DetailRenderType[]) $VALUES.clone();
    }

    static {
        DetailRenderType detailRenderType = new DetailRenderType("UNKNOWN", 0, "unknown");
        UNKNOWN = detailRenderType;
        DetailRenderType detailRenderType2 = new DetailRenderType("VIDEO_FIRST_FRAME", 1, "video_first_frame");
        VIDEO_FIRST_FRAME = detailRenderType2;
        DetailRenderType detailRenderType3 = new DetailRenderType("VIDEO_RESUME", 2, "video_resume");
        VIDEO_RESUME = detailRenderType3;
        DetailRenderType detailRenderType4 = new DetailRenderType("LIVE_RESUME", 3, "live_resume");
        LIVE_RESUME = detailRenderType4;
        DetailRenderType[] detailRenderTypeArr = {detailRenderType, detailRenderType2, detailRenderType3, detailRenderType4};
        $VALUES = detailRenderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailRenderTypeArr);
    }

    public static DetailRenderType valueOf(String str) {
        return (DetailRenderType) Enum.valueOf(DetailRenderType.class, str);
    }

    public DetailRenderType(String str, int i, String str2) {
        this.msg = str2;
    }
}
