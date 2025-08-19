package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayletGuidanceBottomActionDelegateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletGuidanceBottomActionDelegateStatus[] $VALUES;
    public static final PlayletGuidanceBottomActionDelegateStatus AUTO_ENTER;
    public static final PlayletGuidanceBottomActionDelegateStatus MANUAL_ENTER;
    public static final PlayletGuidanceBottomActionDelegateStatus MANUAL_ENTER_EMPHASIZE;
    public static final PlayletGuidanceBottomActionDelegateStatus NONE;

    public static EnumEntries<PlayletGuidanceBottomActionDelegateStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlayletGuidanceBottomActionDelegateStatus[] values() {
        return (PlayletGuidanceBottomActionDelegateStatus[]) $VALUES.clone();
    }

    static {
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus = new PlayletGuidanceBottomActionDelegateStatus("NONE", 0);
        NONE = playletGuidanceBottomActionDelegateStatus;
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus2 = new PlayletGuidanceBottomActionDelegateStatus("MANUAL_ENTER", 1);
        MANUAL_ENTER = playletGuidanceBottomActionDelegateStatus2;
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus3 = new PlayletGuidanceBottomActionDelegateStatus("MANUAL_ENTER_EMPHASIZE", 2);
        MANUAL_ENTER_EMPHASIZE = playletGuidanceBottomActionDelegateStatus3;
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus4 = new PlayletGuidanceBottomActionDelegateStatus("AUTO_ENTER", 3);
        AUTO_ENTER = playletGuidanceBottomActionDelegateStatus4;
        PlayletGuidanceBottomActionDelegateStatus[] playletGuidanceBottomActionDelegateStatusArr = {playletGuidanceBottomActionDelegateStatus, playletGuidanceBottomActionDelegateStatus2, playletGuidanceBottomActionDelegateStatus3, playletGuidanceBottomActionDelegateStatus4};
        $VALUES = playletGuidanceBottomActionDelegateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletGuidanceBottomActionDelegateStatusArr);
    }

    public static PlayletGuidanceBottomActionDelegateStatus valueOf(String str) {
        return (PlayletGuidanceBottomActionDelegateStatus) Enum.valueOf(PlayletGuidanceBottomActionDelegateStatus.class, str);
    }

    public PlayletGuidanceBottomActionDelegateStatus(String str, int i) {
    }
}
