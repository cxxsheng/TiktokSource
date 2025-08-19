package com.ss.android.ugc.aweme.images;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class AsyncTask {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AsyncTask[] $VALUES;
    public static final AsyncTask PREVIEW_TO_BITMAP;
    public static final AsyncTask PREVIEW_TO_FILE;
    public static final AsyncTask TEMP_BITMAP_TO_FILE;

    public static EnumEntries<AsyncTask> getEntries() {
        return $ENTRIES;
    }

    public static AsyncTask[] values() {
        return (AsyncTask[]) $VALUES.clone();
    }

    static {
        AsyncTask asyncTask = new AsyncTask("TEMP_BITMAP_TO_FILE", 0);
        TEMP_BITMAP_TO_FILE = asyncTask;
        AsyncTask asyncTask2 = new AsyncTask("PREVIEW_TO_FILE", 1);
        PREVIEW_TO_FILE = asyncTask2;
        AsyncTask asyncTask3 = new AsyncTask("PREVIEW_TO_BITMAP", 2);
        PREVIEW_TO_BITMAP = asyncTask3;
        AsyncTask[] asyncTaskArr = {asyncTask, asyncTask2, asyncTask3};
        $VALUES = asyncTaskArr;
        $ENTRIES = EnumEntriesKt.enumEntries(asyncTaskArr);
    }

    public static AsyncTask valueOf(String str) {
        return (AsyncTask) Enum.valueOf(AsyncTask.class, str);
    }

    public AsyncTask(String str, int i) {
    }
}
