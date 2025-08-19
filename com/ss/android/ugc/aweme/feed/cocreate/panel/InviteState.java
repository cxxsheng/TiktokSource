package com.ss.android.ugc.aweme.feed.cocreate.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class InviteState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InviteState[] $VALUES;
    public static final InviteState Accepted;
    public static final InviteState Inviting;
    public static final InviteState Rejected;
    public final int value;

    public static EnumEntries<InviteState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InviteState[] values() {
        return (InviteState[]) $VALUES.clone();
    }

    static {
        InviteState inviteState = new InviteState("Inviting", 0, 0);
        Inviting = inviteState;
        InviteState inviteState2 = new InviteState("Accepted", 1, 1);
        Accepted = inviteState2;
        InviteState inviteState3 = new InviteState("Rejected", 2, 2);
        Rejected = inviteState3;
        InviteState[] inviteStateArr = {inviteState, inviteState2, inviteState3};
        $VALUES = inviteStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inviteStateArr);
    }

    public static InviteState valueOf(String str) {
        return (InviteState) Enum.valueOf(InviteState.class, str);
    }

    public InviteState(String str, int i, int i2) {
        this.value = i2;
    }
}
