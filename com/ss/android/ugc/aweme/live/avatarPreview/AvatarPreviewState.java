package com.ss.android.ugc.aweme.live.avatarPreview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class AvatarPreviewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarPreviewState[] $VALUES;
    public static final AvatarPreviewState BLOCKED;
    public static final AvatarPreviewState COMPLETE;
    public static final AvatarPreviewState END;
    public static final AvatarPreviewState ERORR;
    public static final AvatarPreviewState PAUSE;
    public static final AvatarPreviewState SUCCESS;
    public static final AvatarPreviewState TYPE_CHANGE;

    public static EnumEntries<AvatarPreviewState> getEntries() {
        return $ENTRIES;
    }

    public static AvatarPreviewState[] values() {
        return (AvatarPreviewState[]) $VALUES.clone();
    }

    static {
        AvatarPreviewState avatarPreviewState = new AvatarPreviewState("SUCCESS", 0);
        SUCCESS = avatarPreviewState;
        AvatarPreviewState avatarPreviewState2 = new AvatarPreviewState("ERORR", 1);
        ERORR = avatarPreviewState2;
        AvatarPreviewState avatarPreviewState3 = new AvatarPreviewState("COMPLETE", 2);
        COMPLETE = avatarPreviewState3;
        AvatarPreviewState avatarPreviewState4 = new AvatarPreviewState("END", 3);
        END = avatarPreviewState4;
        AvatarPreviewState avatarPreviewState5 = new AvatarPreviewState("BLOCKED", 4);
        BLOCKED = avatarPreviewState5;
        AvatarPreviewState avatarPreviewState6 = new AvatarPreviewState("TYPE_CHANGE", 5);
        TYPE_CHANGE = avatarPreviewState6;
        AvatarPreviewState avatarPreviewState7 = new AvatarPreviewState("PAUSE", 6);
        PAUSE = avatarPreviewState7;
        AvatarPreviewState[] avatarPreviewStateArr = {avatarPreviewState, avatarPreviewState2, avatarPreviewState3, avatarPreviewState4, avatarPreviewState5, avatarPreviewState6, avatarPreviewState7};
        $VALUES = avatarPreviewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarPreviewStateArr);
    }

    public static AvatarPreviewState valueOf(String str) {
        return (AvatarPreviewState) Enum.valueOf(AvatarPreviewState.class, str);
    }

    public AvatarPreviewState(String str, int i) {
    }
}
