package com.ss.android.ugc.aweme.search.module;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class OperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType COPY;
    public static final OperationType DEBUG_MD;
    public static final OperationType DEEP_RE_ANSWER;
    public static final OperationType DISLIKE;
    public static final OperationType DOWNLOAD;
    public static final OperationType LIKE;
    public static final OperationType MODIFY;
    public static final OperationType PUBLISH;
    public static final OperationType RE_ANSWER;
    public static final OperationType SEARCH;
    public static final OperationType SHARE;
    public static final OperationType SWITCH_CANVAS;
    public static final OperationType TEXT_SELECTION;
    public static final OperationType VOICE;
    public final String type;

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    static {
        OperationType operationType = new OperationType("LIKE", 0, "like");
        LIKE = operationType;
        OperationType operationType2 = new OperationType("DISLIKE", 1, "dislike");
        DISLIKE = operationType2;
        OperationType operationType3 = new OperationType("COPY", 2, "copy");
        COPY = operationType3;
        OperationType operationType4 = new OperationType("RE_ANSWER", 3, "re_answer");
        RE_ANSWER = operationType4;
        OperationType operationType5 = new OperationType("SHARE", 4, "share");
        SHARE = operationType5;
        OperationType operationType6 = new OperationType("VOICE", 5, "voice");
        VOICE = operationType6;
        OperationType operationType7 = new OperationType("SEARCH", 6, "search");
        SEARCH = operationType7;
        OperationType operationType8 = new OperationType("PUBLISH", 7, "publish");
        PUBLISH = operationType8;
        OperationType operationType9 = new OperationType("TEXT_SELECTION", 8, "text_selection");
        TEXT_SELECTION = operationType9;
        OperationType operationType10 = new OperationType("DEEP_RE_ANSWER", 9, "deepmode_repeat_answer");
        DEEP_RE_ANSWER = operationType10;
        OperationType operationType11 = new OperationType("SWITCH_CANVAS", 10, "switch_canvas");
        SWITCH_CANVAS = operationType11;
        OperationType operationType12 = new OperationType("DOWNLOAD", 11, "download");
        DOWNLOAD = operationType12;
        OperationType operationType13 = new OperationType("DEBUG_MD", 12, "debug_md");
        DEBUG_MD = operationType13;
        OperationType operationType14 = new OperationType("MODIFY", 13, "modify");
        MODIFY = operationType14;
        OperationType[] operationTypeArr = {operationType, operationType2, operationType3, operationType4, operationType5, operationType6, operationType7, operationType8, operationType9, operationType10, operationType11, operationType12, operationType13, operationType14};
        $VALUES = operationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public OperationType(String str, int i, String str2) {
        this.type = str2;
    }
}
