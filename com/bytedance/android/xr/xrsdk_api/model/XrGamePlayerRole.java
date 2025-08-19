package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrGamePlayerRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrGamePlayerRole[] $VALUES;
    public static final XrGamePlayerRole GUSETER;
    public static final XrGamePlayerRole LOADING;
    public static final XrGamePlayerRole MASTER;
    public static final XrGamePlayerRole PLAYER;
    public final long value;

    public static EnumEntries<XrGamePlayerRole> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static XrGamePlayerRole[] values() {
        return (XrGamePlayerRole[]) $VALUES.clone();
    }

    static {
        XrGamePlayerRole xrGamePlayerRole = new XrGamePlayerRole("LOADING", 0, 1L);
        LOADING = xrGamePlayerRole;
        XrGamePlayerRole xrGamePlayerRole2 = new XrGamePlayerRole("GUSETER", 1, 2L);
        GUSETER = xrGamePlayerRole2;
        XrGamePlayerRole xrGamePlayerRole3 = new XrGamePlayerRole("PLAYER", 2, 3L);
        PLAYER = xrGamePlayerRole3;
        XrGamePlayerRole xrGamePlayerRole4 = new XrGamePlayerRole("MASTER", 3, 4L);
        MASTER = xrGamePlayerRole4;
        XrGamePlayerRole[] xrGamePlayerRoleArr = {xrGamePlayerRole, xrGamePlayerRole2, xrGamePlayerRole3, xrGamePlayerRole4};
        $VALUES = xrGamePlayerRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrGamePlayerRoleArr);
    }

    public static XrGamePlayerRole valueOf(String str) {
        return (XrGamePlayerRole) Enum.valueOf(XrGamePlayerRole.class, str);
    }

    public XrGamePlayerRole(String str, int i, long j) {
        this.value = j;
    }
}
