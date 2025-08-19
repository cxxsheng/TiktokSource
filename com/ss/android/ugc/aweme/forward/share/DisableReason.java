package com.ss.android.ugc.aweme.forward.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class DisableReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisableReason[] $VALUES;
    public static final DisableReason DEFAULT;
    public static final DisableReason INVALID_COMMENT;
    public static final DisableReason INVALID_MUSIC;
    public static final DisableReason NETWORK_ERROR;
    public static final DisableReason WATCH_TOGETHER;
    public final String reason;

    public static EnumEntries<DisableReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static DisableReason[] values() {
        return (DisableReason[]) $VALUES.clone();
    }

    static {
        DisableReason disableReason = new DisableReason("DEFAULT", 0, "该作品不支持转发");
        DEFAULT = disableReason;
        DisableReason disableReason2 = new DisableReason("WATCH_TOGETHER", 1, "一起看期间，无法操作");
        WATCH_TOGETHER = disableReason2;
        DisableReason disableReason3 = new DisableReason("INVALID_MUSIC", 2, "该作品音频暂不支持转发");
        INVALID_MUSIC = disableReason3;
        DisableReason disableReason4 = new DisableReason("INVALID_COMMENT", 3, "该评论不支持转发");
        INVALID_COMMENT = disableReason4;
        DisableReason disableReason5 = new DisableReason("NETWORK_ERROR", 4, "当前网络不可用");
        NETWORK_ERROR = disableReason5;
        DisableReason[] disableReasonArr = {disableReason, disableReason2, disableReason3, disableReason4, disableReason5};
        $VALUES = disableReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(disableReasonArr);
    }

    public static DisableReason valueOf(String str) {
        return (DisableReason) Enum.valueOf(DisableReason.class, str);
    }

    public DisableReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
