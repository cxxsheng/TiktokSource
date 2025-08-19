package com.bytedance.android.livesdk.revenue.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevRedDot {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevRedDot[] $VALUES;
    public static final RevRedDot AnchorMoreGift;
    public static final RevRedDot AudienceRoomGiftEffect;
    public static final RevRedDot AudienceRoomMoreVote;

    public static EnumEntries<RevRedDot> getEntries() {
        return $ENTRIES;
    }

    public static RevRedDot[] values() {
        return (RevRedDot[]) $VALUES.clone();
    }

    static {
        RevRedDot revRedDot = new RevRedDot("AudienceRoomMoreVote", 0);
        AudienceRoomMoreVote = revRedDot;
        RevRedDot revRedDot2 = new RevRedDot("AnchorMoreGift", 1);
        AnchorMoreGift = revRedDot2;
        RevRedDot revRedDot3 = new RevRedDot("AudienceRoomGiftEffect", 2);
        AudienceRoomGiftEffect = revRedDot3;
        RevRedDot[] revRedDotArr = {revRedDot, revRedDot2, revRedDot3};
        $VALUES = revRedDotArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revRedDotArr);
    }

    public static RevRedDot valueOf(String str) {
        return (RevRedDot) Enum.valueOf(RevRedDot.class, str);
    }

    public RevRedDot(String str, int i) {
    }
}
