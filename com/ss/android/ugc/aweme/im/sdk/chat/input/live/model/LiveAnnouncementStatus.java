package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class LiveAnnouncementStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveAnnouncementStatus[] $VALUES;
    public static final LiveAnnouncementStatus StatusBreak;
    public static final LiveAnnouncementStatus StatusFinish;
    public static final LiveAnnouncementStatus StatusInvalid;
    public static final LiveAnnouncementStatus StatusLiving;
    public static final LiveAnnouncementStatus StatusNormal;
    public final String desc;
    public final int status;

    public static EnumEntries<LiveAnnouncementStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getStatus() {
        return this.status;
    }

    public static LiveAnnouncementStatus[] values() {
        return (LiveAnnouncementStatus[]) $VALUES.clone();
    }

    static {
        LiveAnnouncementStatus liveAnnouncementStatus = new LiveAnnouncementStatus("StatusNormal", 0, 0, null);
        StatusNormal = liveAnnouncementStatus;
        LiveAnnouncementStatus liveAnnouncementStatus2 = new LiveAnnouncementStatus("StatusLiving", 1, 1, null);
        StatusLiving = liveAnnouncementStatus2;
        LiveAnnouncementStatus liveAnnouncementStatus3 = new LiveAnnouncementStatus("StatusFinish", 2, 2, "直播已结束");
        StatusFinish = liveAnnouncementStatus3;
        LiveAnnouncementStatus liveAnnouncementStatus4 = new LiveAnnouncementStatus("StatusBreak", 3, 3, "未准时开播，公告已失效");
        StatusBreak = liveAnnouncementStatus4;
        LiveAnnouncementStatus liveAnnouncementStatus5 = new LiveAnnouncementStatus("StatusInvalid", 4, 4, "公告已失效");
        StatusInvalid = liveAnnouncementStatus5;
        LiveAnnouncementStatus[] liveAnnouncementStatusArr = {liveAnnouncementStatus, liveAnnouncementStatus2, liveAnnouncementStatus3, liveAnnouncementStatus4, liveAnnouncementStatus5};
        $VALUES = liveAnnouncementStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveAnnouncementStatusArr);
    }

    public static LiveAnnouncementStatus valueOf(String str) {
        return (LiveAnnouncementStatus) Enum.valueOf(LiveAnnouncementStatus.class, str);
    }

    public LiveAnnouncementStatus(String str, int i, int i2, String str2) {
        this.status = i2;
        this.desc = str2;
    }
}
