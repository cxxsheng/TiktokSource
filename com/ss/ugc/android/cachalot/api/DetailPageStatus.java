package com.ss.ugc.android.cachalot.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class DetailPageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailPageStatus[] $VALUES;
    public static final DetailPageStatus HIDE;
    public static final DetailPageStatus SHOW;
    public static final DetailPageStatus UN_KNOWN;
    public final String value;

    public static EnumEntries<DetailPageStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DetailPageStatus[] values() {
        return (DetailPageStatus[]) $VALUES.clone();
    }

    static {
        DetailPageStatus detailPageStatus = new DetailPageStatus("SHOW", 0, "SHOW");
        SHOW = detailPageStatus;
        DetailPageStatus detailPageStatus2 = new DetailPageStatus("HIDE", 1, "HIDE");
        HIDE = detailPageStatus2;
        DetailPageStatus detailPageStatus3 = new DetailPageStatus("UN_KNOWN", 2, "UN_KNOWN");
        UN_KNOWN = detailPageStatus3;
        DetailPageStatus[] detailPageStatusArr = {detailPageStatus, detailPageStatus2, detailPageStatus3};
        $VALUES = detailPageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailPageStatusArr);
    }

    public static DetailPageStatus valueOf(String str) {
        return (DetailPageStatus) Enum.valueOf(DetailPageStatus.class, str);
    }

    public DetailPageStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
