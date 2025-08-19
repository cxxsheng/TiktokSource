package com.bytedance.android.livesdk.revenue.user;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RevVcdAuthorizationSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevVcdAuthorizationSource[] $VALUES;
    public static final RevVcdAuthorizationSource LotteryParticipate;
    public static final RevVcdAuthorizationSource RedPacketRush;
    public static final RevVcdAuthorizationSource RedPacketSend;

    public static EnumEntries<RevVcdAuthorizationSource> getEntries() {
        return $ENTRIES;
    }

    public static RevVcdAuthorizationSource[] values() {
        return (RevVcdAuthorizationSource[]) $VALUES.clone();
    }

    static {
        RevVcdAuthorizationSource revVcdAuthorizationSource = new RevVcdAuthorizationSource("RedPacketSend", 0);
        RedPacketSend = revVcdAuthorizationSource;
        RevVcdAuthorizationSource revVcdAuthorizationSource2 = new RevVcdAuthorizationSource("RedPacketRush", 1);
        RedPacketRush = revVcdAuthorizationSource2;
        RevVcdAuthorizationSource revVcdAuthorizationSource3 = new RevVcdAuthorizationSource("LotteryParticipate", 2);
        LotteryParticipate = revVcdAuthorizationSource3;
        RevVcdAuthorizationSource[] revVcdAuthorizationSourceArr = {revVcdAuthorizationSource, revVcdAuthorizationSource2, revVcdAuthorizationSource3};
        $VALUES = revVcdAuthorizationSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revVcdAuthorizationSourceArr);
    }

    public static RevVcdAuthorizationSource valueOf(String str) {
        return (RevVcdAuthorizationSource) Enum.valueOf(RevVcdAuthorizationSource.class, str);
    }

    public RevVcdAuthorizationSource(String str, int i) {
    }
}
