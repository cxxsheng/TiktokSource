package com.ss.android.ugc.aweme.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class LiveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveType[] $VALUES;
    public static final LiveType AD_LIVE;
    public static final LiveType AUDIO_LIVE;
    public static final LiveType INVALID;
    public static final LiveType MEDIA_LIVE;
    public static final LiveType PAID_LIVE;
    public static final LiveType VS_LIVE;
    public final String tag;

    public static EnumEntries<LiveType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static LiveType[] values() {
        return (LiveType[]) $VALUES.clone();
    }

    static {
        LiveType liveType = new LiveType("AUDIO_LIVE", 0, "audio_live");
        AUDIO_LIVE = liveType;
        LiveType liveType2 = new LiveType("PAID_LIVE", 1, "paid_live");
        PAID_LIVE = liveType2;
        LiveType liveType3 = new LiveType("VS_LIVE", 2, "vs_live");
        VS_LIVE = liveType3;
        LiveType liveType4 = new LiveType("MEDIA_LIVE", 3, "media_live");
        MEDIA_LIVE = liveType4;
        LiveType liveType5 = new LiveType("AD_LIVE", 4, "ad_live");
        AD_LIVE = liveType5;
        LiveType liveType6 = new LiveType("INVALID", 5, "invalid");
        INVALID = liveType6;
        LiveType[] liveTypeArr = {liveType, liveType2, liveType3, liveType4, liveType5, liveType6};
        $VALUES = liveTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTypeArr);
    }

    public static LiveType valueOf(String str) {
        return (LiveType) Enum.valueOf(LiveType.class, str);
    }

    public LiveType(String str, int i, String str2) {
        this.tag = str2;
    }
}
