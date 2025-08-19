package com.ss.android.ugc.aweme.search.vision.model.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status Complete;
    public static final Status Failed;
    public static final Status LoadMoreComplete;
    public static final Status LoadMoreFailed;
    public static final Status LoadMoreLoading;
    public static final Status LoadMoreSuccess;
    public static final Status Loading;
    public static final Status LoadingEmpty;
    public static final Status Success;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("Complete", 0);
        Complete = status;
        Status status2 = new Status("Success", 1);
        Success = status2;
        Status status3 = new Status("Failed", 2);
        Failed = status3;
        Status status4 = new Status("Loading", 3);
        Loading = status4;
        Status status5 = new Status("LoadingEmpty", 4);
        LoadingEmpty = status5;
        Status status6 = new Status("LoadMoreLoading", 5);
        LoadMoreLoading = status6;
        Status status7 = new Status("LoadMoreFailed", 6);
        LoadMoreFailed = status7;
        Status status8 = new Status("LoadMoreSuccess", 7);
        LoadMoreSuccess = status8;
        Status status9 = new Status("LoadMoreComplete", 8);
        LoadMoreComplete = status9;
        Status[] statusArr = {status, status2, status3, status4, status5, status6, status7, status8, status9};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i) {
    }
}
