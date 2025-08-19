package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class GroupCreateFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupCreateFrom[] $VALUES;
    public static final GroupCreateFrom F2F;
    public static final GroupCreateFrom INVITE_PSW;
    public static final GroupCreateFrom MAIN_BTN;
    public static final GroupCreateFrom QQ;
    public static final GroupCreateFrom WE_CHAT;
    public final String value;

    public static EnumEntries<GroupCreateFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GroupCreateFrom[] values() {
        return (GroupCreateFrom[]) $VALUES.clone();
    }

    static {
        GroupCreateFrom groupCreateFrom = new GroupCreateFrom("MAIN_BTN", 0, "main_btn");
        MAIN_BTN = groupCreateFrom;
        GroupCreateFrom groupCreateFrom2 = new GroupCreateFrom("WE_CHAT", 1, "we_chat");
        WE_CHAT = groupCreateFrom2;
        GroupCreateFrom groupCreateFrom3 = new GroupCreateFrom("QQ", 2, "qq");
        QQ = groupCreateFrom3;
        GroupCreateFrom groupCreateFrom4 = new GroupCreateFrom("INVITE_PSW", 3, "InvitePsw");
        INVITE_PSW = groupCreateFrom4;
        GroupCreateFrom groupCreateFrom5 = new GroupCreateFrom("F2F", 4, "f2f");
        F2F = groupCreateFrom5;
        GroupCreateFrom[] groupCreateFromArr = {groupCreateFrom, groupCreateFrom2, groupCreateFrom3, groupCreateFrom4, groupCreateFrom5};
        $VALUES = groupCreateFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupCreateFromArr);
    }

    public static GroupCreateFrom valueOf(String str) {
        return (GroupCreateFrom) Enum.valueOf(GroupCreateFrom.class, str);
    }

    public GroupCreateFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
