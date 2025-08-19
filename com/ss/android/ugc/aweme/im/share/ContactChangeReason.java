package com.ss.android.ugc.aweme.im.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ContactChangeReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContactChangeReason[] $VALUES;
    public static final ContactChangeReason ADD;
    public static final ContactChangeReason NONE;
    public static final ContactChangeReason REMOVE;
    public static final ContactChangeReason REMOVE_ALL;
    public static final ContactChangeReason UPDATE_CONTACT_PICKER;

    public static EnumEntries<ContactChangeReason> getEntries() {
        return $ENTRIES;
    }

    public static ContactChangeReason[] values() {
        return (ContactChangeReason[]) $VALUES.clone();
    }

    static {
        ContactChangeReason contactChangeReason = new ContactChangeReason("NONE", 0);
        NONE = contactChangeReason;
        ContactChangeReason contactChangeReason2 = new ContactChangeReason("ADD", 1);
        ADD = contactChangeReason2;
        ContactChangeReason contactChangeReason3 = new ContactChangeReason("REMOVE", 2);
        REMOVE = contactChangeReason3;
        ContactChangeReason contactChangeReason4 = new ContactChangeReason("REMOVE_ALL", 3);
        REMOVE_ALL = contactChangeReason4;
        ContactChangeReason contactChangeReason5 = new ContactChangeReason("UPDATE_CONTACT_PICKER", 4);
        UPDATE_CONTACT_PICKER = contactChangeReason5;
        ContactChangeReason[] contactChangeReasonArr = {contactChangeReason, contactChangeReason2, contactChangeReason3, contactChangeReason4, contactChangeReason5};
        $VALUES = contactChangeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contactChangeReasonArr);
    }

    public static ContactChangeReason valueOf(String str) {
        return (ContactChangeReason) Enum.valueOf(ContactChangeReason.class, str);
    }

    public ContactChangeReason(String str, int i) {
    }
}
