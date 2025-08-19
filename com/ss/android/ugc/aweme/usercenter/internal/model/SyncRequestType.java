package com.ss.android.ugc.aweme.usercenter.internal.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SyncRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncRequestType[] $VALUES;
    public static final SyncRequestType Multiple;
    public static final SyncRequestType Single;
    public final int type;

    public static EnumEntries<SyncRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SyncRequestType[] values() {
        return (SyncRequestType[]) $VALUES.clone();
    }

    static {
        SyncRequestType syncRequestType = new SyncRequestType("Single", 0, 0);
        Single = syncRequestType;
        SyncRequestType syncRequestType2 = new SyncRequestType("Multiple", 1, 1);
        Multiple = syncRequestType2;
        SyncRequestType[] syncRequestTypeArr = {syncRequestType, syncRequestType2};
        $VALUES = syncRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncRequestTypeArr);
    }

    public static SyncRequestType valueOf(String str) {
        return (SyncRequestType) Enum.valueOf(SyncRequestType.class, str);
    }

    public SyncRequestType(String str, int i, int i2) {
        this.type = i2;
    }
}
