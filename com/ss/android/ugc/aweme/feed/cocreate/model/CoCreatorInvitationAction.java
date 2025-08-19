package com.ss.android.ugc.aweme.feed.cocreate.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CoCreatorInvitationAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoCreatorInvitationAction[] $VALUES;
    public static final CoCreatorInvitationAction Accept;
    public static final CoCreatorInvitationAction Reject;
    public final int value;

    public static EnumEntries<CoCreatorInvitationAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CoCreatorInvitationAction[] values() {
        return (CoCreatorInvitationAction[]) $VALUES.clone();
    }

    static {
        CoCreatorInvitationAction coCreatorInvitationAction = new CoCreatorInvitationAction("Accept", 0, 1);
        Accept = coCreatorInvitationAction;
        CoCreatorInvitationAction coCreatorInvitationAction2 = new CoCreatorInvitationAction("Reject", 1, 2);
        Reject = coCreatorInvitationAction2;
        CoCreatorInvitationAction[] coCreatorInvitationActionArr = {coCreatorInvitationAction, coCreatorInvitationAction2};
        $VALUES = coCreatorInvitationActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coCreatorInvitationActionArr);
    }

    public static CoCreatorInvitationAction valueOf(String str) {
        return (CoCreatorInvitationAction) Enum.valueOf(CoCreatorInvitationAction.class, str);
    }

    public CoCreatorInvitationAction(String str, int i, int i2) {
        this.value = i2;
    }
}
