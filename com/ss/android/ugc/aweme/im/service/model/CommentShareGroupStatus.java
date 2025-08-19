package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CommentShareGroupStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentShareGroupStatus[] $VALUES;
    public final int status;
    public static final CommentShareGroupStatus StatusShare = new CommentShareGroupStatus("StatusShare", 0, 1);
    public static final CommentShareGroupStatus StatusCreate = new CommentShareGroupStatus("StatusCreate", 1, 2);
    public static final CommentShareGroupStatus StatusCancel = new CommentShareGroupStatus("StatusCancel", 2, 3);

    public static final /* synthetic */ CommentShareGroupStatus[] $values() {
        return new CommentShareGroupStatus[]{StatusShare, StatusCreate, StatusCancel};
    }

    public static EnumEntries<CommentShareGroupStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static CommentShareGroupStatus[] values() {
        return (CommentShareGroupStatus[]) $VALUES.clone();
    }

    static {
        CommentShareGroupStatus[] commentShareGroupStatusArr$values = $values();
        $VALUES = commentShareGroupStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(commentShareGroupStatusArr$values);
    }

    public static CommentShareGroupStatus valueOf(String str) {
        return (CommentShareGroupStatus) Enum.valueOf(CommentShareGroupStatus.class, str);
    }

    public CommentShareGroupStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
