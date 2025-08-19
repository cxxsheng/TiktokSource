package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RedPacketOpenMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketOpenMode[] $VALUES;
    public static final RedPacketOpenMode AUDIO_COMMAND;
    public static final RedPacketOpenMode NORMAL;
    public static final RedPacketOpenMode PHOTO_COMMAND;
    public static final RedPacketOpenMode WORD_COMMAND;
    public final String value;

    public static EnumEntries<RedPacketOpenMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RedPacketOpenMode[] values() {
        return (RedPacketOpenMode[]) $VALUES.clone();
    }

    static {
        RedPacketOpenMode redPacketOpenMode = new RedPacketOpenMode("NORMAL", 0, "0");
        NORMAL = redPacketOpenMode;
        RedPacketOpenMode redPacketOpenMode2 = new RedPacketOpenMode("WORD_COMMAND", 1, ProfileManager.VERSION);
        WORD_COMMAND = redPacketOpenMode2;
        RedPacketOpenMode redPacketOpenMode3 = new RedPacketOpenMode("AUDIO_COMMAND", 2, "2");
        AUDIO_COMMAND = redPacketOpenMode3;
        RedPacketOpenMode redPacketOpenMode4 = new RedPacketOpenMode("PHOTO_COMMAND", 3, "3");
        PHOTO_COMMAND = redPacketOpenMode4;
        RedPacketOpenMode[] redPacketOpenModeArr = {redPacketOpenMode, redPacketOpenMode2, redPacketOpenMode3, redPacketOpenMode4};
        $VALUES = redPacketOpenModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketOpenModeArr);
    }

    public static RedPacketOpenMode valueOf(String str) {
        return (RedPacketOpenMode) Enum.valueOf(RedPacketOpenMode.class, str);
    }

    public RedPacketOpenMode(String str, int i, String str2) {
        this.value = str2;
    }
}
