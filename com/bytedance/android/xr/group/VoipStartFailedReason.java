package com.bytedance.android.xr.group;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class VoipStartFailedReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoipStartFailedReason[] $VALUES;
    public static final VoipStartFailedReason BLOCK_BY_CHECK_FREQUENCY;
    public static final VoipStartFailedReason IN_CALL;
    public static final VoipStartFailedReason IN_CALL_FEED_SHARE;
    public static final VoipStartFailedReason IN_CALL_FLOATING_WINDOW;
    public static final VoipStartFailedReason IN_LIVE_TALKING;
    public static final VoipStartFailedReason IN_LIVE_WATCHING;
    public static final VoipStartFailedReason IN_SYSTEM_PHONE_CALL;
    public static final VoipStartFailedReason NETWORK_UNAVAILABLE;
    public static final VoipStartFailedReason NO_PERMISSION;
    public static final VoipStartFailedReason SUCCESS;
    public static final VoipStartFailedReason SYSTEM_VERSION_NOT_SUPPORT;
    public final int code;
    public final String reason;

    public static EnumEntries<VoipStartFailedReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getReason() {
        return this.reason;
    }

    public static VoipStartFailedReason[] values() {
        return (VoipStartFailedReason[]) $VALUES.clone();
    }

    static {
        VoipStartFailedReason voipStartFailedReason = new VoipStartFailedReason("SUCCESS", 0, 0, "");
        SUCCESS = voipStartFailedReason;
        VoipStartFailedReason voipStartFailedReason2 = new VoipStartFailedReason("NO_PERMISSION", 1, -1, "no_permission");
        NO_PERMISSION = voipStartFailedReason2;
        VoipStartFailedReason voipStartFailedReason3 = new VoipStartFailedReason("IN_CALL_FLOATING_WINDOW", 2, -2, "in_call_floating_window");
        IN_CALL_FLOATING_WINDOW = voipStartFailedReason3;
        VoipStartFailedReason voipStartFailedReason4 = new VoipStartFailedReason("IN_CALL_FEED_SHARE", 3, -3, "in_call_feed_share");
        IN_CALL_FEED_SHARE = voipStartFailedReason4;
        VoipStartFailedReason voipStartFailedReason5 = new VoipStartFailedReason("IN_CALL", 4, -4, "in_call");
        IN_CALL = voipStartFailedReason5;
        VoipStartFailedReason voipStartFailedReason6 = new VoipStartFailedReason("IN_SYSTEM_PHONE_CALL", 5, -5, "in_system_phone_call");
        IN_SYSTEM_PHONE_CALL = voipStartFailedReason6;
        VoipStartFailedReason voipStartFailedReason7 = new VoipStartFailedReason("IN_LIVE_TALKING", 6, -6, "in_live_talking");
        IN_LIVE_TALKING = voipStartFailedReason7;
        VoipStartFailedReason voipStartFailedReason8 = new VoipStartFailedReason("IN_LIVE_WATCHING", 7, -7, "in_live_watching");
        IN_LIVE_WATCHING = voipStartFailedReason8;
        VoipStartFailedReason voipStartFailedReason9 = new VoipStartFailedReason("NETWORK_UNAVAILABLE", 8, -8, "network_unavailable");
        NETWORK_UNAVAILABLE = voipStartFailedReason9;
        VoipStartFailedReason voipStartFailedReason10 = new VoipStartFailedReason("BLOCK_BY_CHECK_FREQUENCY", 9, -9, "block_by_check_frequency");
        BLOCK_BY_CHECK_FREQUENCY = voipStartFailedReason10;
        VoipStartFailedReason voipStartFailedReason11 = new VoipStartFailedReason("SYSTEM_VERSION_NOT_SUPPORT", 10, -10, "system_version_not_support");
        SYSTEM_VERSION_NOT_SUPPORT = voipStartFailedReason11;
        VoipStartFailedReason[] voipStartFailedReasonArr = {voipStartFailedReason, voipStartFailedReason2, voipStartFailedReason3, voipStartFailedReason4, voipStartFailedReason5, voipStartFailedReason6, voipStartFailedReason7, voipStartFailedReason8, voipStartFailedReason9, voipStartFailedReason10, voipStartFailedReason11};
        $VALUES = voipStartFailedReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voipStartFailedReasonArr);
    }

    public static VoipStartFailedReason valueOf(String str) {
        return (VoipStartFailedReason) Enum.valueOf(VoipStartFailedReason.class, str);
    }

    public VoipStartFailedReason(String str, int i, int i2, String str2) {
        this.code = i2;
        this.reason = str2;
    }
}
