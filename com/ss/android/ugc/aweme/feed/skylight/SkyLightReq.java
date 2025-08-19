package com.ss.android.ugc.aweme.feed.skylight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SkyLightReq {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkyLightReq[] $VALUES;
    public static final SkyLightReq HighValueUnreadApi;
    public static final SkyLightReq InterestApi;
    public static final SkyLightReq LiveFeedApi;
    public static final SkyLightReq UnreadApi;
    public static final SkyLightReq UseOther;
    public final String id;

    public static EnumEntries<SkyLightReq> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static SkyLightReq[] values() {
        return (SkyLightReq[]) $VALUES.clone();
    }

    static {
        SkyLightReq skyLightReq = new SkyLightReq("UseOther", 0, "useOther");
        UseOther = skyLightReq;
        SkyLightReq skyLightReq2 = new SkyLightReq("LiveFeedApi", 1, "live");
        LiveFeedApi = skyLightReq2;
        SkyLightReq skyLightReq3 = new SkyLightReq("UnreadApi", 2, "unread");
        UnreadApi = skyLightReq3;
        SkyLightReq skyLightReq4 = new SkyLightReq("InterestApi", 3, "interest");
        InterestApi = skyLightReq4;
        SkyLightReq skyLightReq5 = new SkyLightReq("HighValueUnreadApi", 4, "highValueUnread");
        HighValueUnreadApi = skyLightReq5;
        SkyLightReq[] skyLightReqArr = {skyLightReq, skyLightReq2, skyLightReq3, skyLightReq4, skyLightReq5};
        $VALUES = skyLightReqArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skyLightReqArr);
    }

    public static SkyLightReq valueOf(String str) {
        return (SkyLightReq) Enum.valueOf(SkyLightReq.class, str);
    }

    public SkyLightReq(String str, int i, String str2) {
        this.id = str2;
    }
}
