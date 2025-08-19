package com.ss.android.ugc.aweme.closefriends.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CloseFriendRelationStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloseFriendRelationStatus[] $VALUES;
    public static final CloseFriendRelationStatus Mutual;
    public static final CloseFriendRelationStatus None;
    public static final CloseFriendRelationStatus Requested;
    public static final CloseFriendRelationStatus Reverse;
    public static final CloseFriendRelationStatus Single;
    public static final CloseFriendRelationStatus ToApprove;
    public final int value;

    public static EnumEntries<CloseFriendRelationStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CloseFriendRelationStatus[] values() {
        return (CloseFriendRelationStatus[]) $VALUES.clone();
    }

    public final boolean isForwardCf() {
        if (this != Single && this != Requested && this != Mutual) {
            return false;
        }
        return true;
    }

    public final boolean isMyCf() {
        if (this != Single && this != Mutual) {
            return false;
        }
        return true;
    }

    static {
        CloseFriendRelationStatus closeFriendRelationStatus = new CloseFriendRelationStatus("None", 0, 0);
        None = closeFriendRelationStatus;
        CloseFriendRelationStatus closeFriendRelationStatus2 = new CloseFriendRelationStatus("Single", 1, 1);
        Single = closeFriendRelationStatus2;
        CloseFriendRelationStatus closeFriendRelationStatus3 = new CloseFriendRelationStatus("Reverse", 2, 2);
        Reverse = closeFriendRelationStatus3;
        CloseFriendRelationStatus closeFriendRelationStatus4 = new CloseFriendRelationStatus("Requested", 3, 1);
        Requested = closeFriendRelationStatus4;
        CloseFriendRelationStatus closeFriendRelationStatus5 = new CloseFriendRelationStatus("ToApprove", 4, 2);
        ToApprove = closeFriendRelationStatus5;
        CloseFriendRelationStatus closeFriendRelationStatus6 = new CloseFriendRelationStatus("Mutual", 5, 3);
        Mutual = closeFriendRelationStatus6;
        CloseFriendRelationStatus[] closeFriendRelationStatusArr = {closeFriendRelationStatus, closeFriendRelationStatus2, closeFriendRelationStatus3, closeFriendRelationStatus4, closeFriendRelationStatus5, closeFriendRelationStatus6};
        $VALUES = closeFriendRelationStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(closeFriendRelationStatusArr);
    }

    public static CloseFriendRelationStatus valueOf(String str) {
        return (CloseFriendRelationStatus) Enum.valueOf(CloseFriendRelationStatus.class, str);
    }

    public CloseFriendRelationStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
