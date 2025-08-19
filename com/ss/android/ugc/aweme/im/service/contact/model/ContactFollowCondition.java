package com.ss.android.ugc.aweme.im.service.contact.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class ContactFollowCondition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContactFollowCondition[] $VALUES;
    public static final ContactFollowCondition MutualFollow;
    public static final ContactFollowCondition Requested;
    public static final ContactFollowCondition SingleFollow;
    public final int followStatus;

    public static EnumEntries<ContactFollowCondition> getEntries() {
        return $ENTRIES;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public static ContactFollowCondition[] values() {
        return (ContactFollowCondition[]) $VALUES.clone();
    }

    static {
        ContactFollowCondition contactFollowCondition = new ContactFollowCondition("SingleFollow", 0, 1);
        SingleFollow = contactFollowCondition;
        ContactFollowCondition contactFollowCondition2 = new ContactFollowCondition("MutualFollow", 1, 2);
        MutualFollow = contactFollowCondition2;
        ContactFollowCondition contactFollowCondition3 = new ContactFollowCondition("Requested", 2, 4);
        Requested = contactFollowCondition3;
        ContactFollowCondition[] contactFollowConditionArr = {contactFollowCondition, contactFollowCondition2, contactFollowCondition3};
        $VALUES = contactFollowConditionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contactFollowConditionArr);
    }

    public static ContactFollowCondition valueOf(String str) {
        return (ContactFollowCondition) Enum.valueOf(ContactFollowCondition.class, str);
    }

    public ContactFollowCondition(String str, int i, int i2) {
        this.followStatus = i2;
    }
}
