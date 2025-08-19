package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C205069156a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class GeneralNoticeUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralNoticeUpdateType[] $VALUES;
    public static final C205069156a Companion;
    public static final GeneralNoticeUpdateType DELETE;
    public static final GeneralNoticeUpdateType NON_UPDATE;
    public static final GeneralNoticeUpdateType UPDATE;
    public final int value;

    public static EnumEntries<GeneralNoticeUpdateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GeneralNoticeUpdateType[] values() {
        return (GeneralNoticeUpdateType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.156a] */
    static {
        GeneralNoticeUpdateType generalNoticeUpdateType = new GeneralNoticeUpdateType("NON_UPDATE", 0, 0);
        NON_UPDATE = generalNoticeUpdateType;
        GeneralNoticeUpdateType generalNoticeUpdateType2 = new GeneralNoticeUpdateType("UPDATE", 1, 1);
        UPDATE = generalNoticeUpdateType2;
        GeneralNoticeUpdateType generalNoticeUpdateType3 = new GeneralNoticeUpdateType("DELETE", 2, 2);
        DELETE = generalNoticeUpdateType3;
        GeneralNoticeUpdateType[] generalNoticeUpdateTypeArr = {generalNoticeUpdateType, generalNoticeUpdateType2, generalNoticeUpdateType3};
        $VALUES = generalNoticeUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalNoticeUpdateTypeArr);
        Companion = new Object() { // from class: X.156a
        };
    }

    public static GeneralNoticeUpdateType valueOf(String str) {
        return (GeneralNoticeUpdateType) Enum.valueOf(GeneralNoticeUpdateType.class, str);
    }

    public GeneralNoticeUpdateType(String str, int i, int i2) {
        this.value = i2;
    }
}
