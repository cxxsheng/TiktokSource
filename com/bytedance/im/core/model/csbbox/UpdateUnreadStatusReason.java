package com.bytedance.im.core.model.csbbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class UpdateUnreadStatusReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateUnreadStatusReason[] $VALUES;
    public static final UpdateUnreadStatusReason RECEIVE_MSG;

    public static EnumEntries<UpdateUnreadStatusReason> getEntries() {
        return $ENTRIES;
    }

    public static UpdateUnreadStatusReason[] values() {
        return (UpdateUnreadStatusReason[]) $VALUES.clone();
    }

    static {
        UpdateUnreadStatusReason updateUnreadStatusReason = new UpdateUnreadStatusReason("RECEIVE_MSG", 0);
        RECEIVE_MSG = updateUnreadStatusReason;
        UpdateUnreadStatusReason[] updateUnreadStatusReasonArr = {updateUnreadStatusReason};
        $VALUES = updateUnreadStatusReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateUnreadStatusReasonArr);
    }

    public static UpdateUnreadStatusReason valueOf(String str) {
        return (UpdateUnreadStatusReason) Enum.valueOf(UpdateUnreadStatusReason.class, str);
    }

    public UpdateUnreadStatusReason(String str, int i) {
    }
}
