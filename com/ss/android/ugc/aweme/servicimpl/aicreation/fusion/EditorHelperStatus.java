package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EditorHelperStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditorHelperStatus[] $VALUES;
    public static final EditorHelperStatus CHANGE;
    public static final EditorHelperStatus GENERATE;
    public static final EditorHelperStatus GENERATE_RUNNING;
    public static final EditorHelperStatus OPT;
    public static final EditorHelperStatus OPT_RUNNING;

    public static EnumEntries<EditorHelperStatus> getEntries() {
        return $ENTRIES;
    }

    public static EditorHelperStatus[] values() {
        return (EditorHelperStatus[]) $VALUES.clone();
    }

    public final boolean isRunning() {
        if (this != GENERATE_RUNNING && this != OPT_RUNNING) {
            return false;
        }
        return true;
    }

    static {
        EditorHelperStatus editorHelperStatus = new EditorHelperStatus("GENERATE", 0);
        GENERATE = editorHelperStatus;
        EditorHelperStatus editorHelperStatus2 = new EditorHelperStatus("GENERATE_RUNNING", 1);
        GENERATE_RUNNING = editorHelperStatus2;
        EditorHelperStatus editorHelperStatus3 = new EditorHelperStatus("OPT", 2);
        OPT = editorHelperStatus3;
        EditorHelperStatus editorHelperStatus4 = new EditorHelperStatus("OPT_RUNNING", 3);
        OPT_RUNNING = editorHelperStatus4;
        EditorHelperStatus editorHelperStatus5 = new EditorHelperStatus("CHANGE", 4);
        CHANGE = editorHelperStatus5;
        EditorHelperStatus[] editorHelperStatusArr = {editorHelperStatus, editorHelperStatus2, editorHelperStatus3, editorHelperStatus4, editorHelperStatus5};
        $VALUES = editorHelperStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editorHelperStatusArr);
    }

    public static EditorHelperStatus valueOf(String str) {
        return (EditorHelperStatus) Enum.valueOf(EditorHelperStatus.class, str);
    }

    public EditorHelperStatus(String str, int i) {
    }
}
