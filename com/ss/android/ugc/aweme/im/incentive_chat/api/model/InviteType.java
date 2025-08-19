package com.ss.android.ugc.aweme.im.incentive_chat.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InviteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InviteType[] $VALUES;
    public static final InviteType ON_SITE_BE_INVITED;
    public static final InviteType ON_SITE_INVITED;
    public static final InviteType OUT_SITE_BE_INVITED;
    public static final InviteType OUT_SITE_INVITED;
    public static final InviteType UNKNOWN;
    public final int value;

    public static EnumEntries<InviteType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InviteType[] values() {
        return (InviteType[]) $VALUES.clone();
    }

    static {
        InviteType inviteType = new InviteType("UNKNOWN", 0, 0);
        UNKNOWN = inviteType;
        InviteType inviteType2 = new InviteType("ON_SITE_INVITED", 1, 1);
        ON_SITE_INVITED = inviteType2;
        InviteType inviteType3 = new InviteType("ON_SITE_BE_INVITED", 2, 2);
        ON_SITE_BE_INVITED = inviteType3;
        InviteType inviteType4 = new InviteType("OUT_SITE_INVITED", 3, 3);
        OUT_SITE_INVITED = inviteType4;
        InviteType inviteType5 = new InviteType("OUT_SITE_BE_INVITED", 4, 4);
        OUT_SITE_BE_INVITED = inviteType5;
        InviteType[] inviteTypeArr = {inviteType, inviteType2, inviteType3, inviteType4, inviteType5};
        $VALUES = inviteTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inviteTypeArr);
    }

    public static InviteType valueOf(String str) {
        return (InviteType) Enum.valueOf(InviteType.class, str);
    }

    public InviteType(String str, int i, int i2) {
        this.value = i2;
    }
}
