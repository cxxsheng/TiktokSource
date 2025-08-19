package com.bytedance.android.shopping.anchorv3.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommentMeaninglessUiVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentMeaninglessUiVersion[] $VALUES;
    public static final CommentMeaninglessUiVersion VERSION_V1;
    public static final CommentMeaninglessUiVersion VERSION_V2;
    public final int version;

    public static EnumEntries<CommentMeaninglessUiVersion> getEntries() {
        return $ENTRIES;
    }

    public final int getVersion() {
        return this.version;
    }

    public static CommentMeaninglessUiVersion[] values() {
        return (CommentMeaninglessUiVersion[]) $VALUES.clone();
    }

    static {
        CommentMeaninglessUiVersion commentMeaninglessUiVersion = new CommentMeaninglessUiVersion("VERSION_V1", 0, 1);
        VERSION_V1 = commentMeaninglessUiVersion;
        CommentMeaninglessUiVersion commentMeaninglessUiVersion2 = new CommentMeaninglessUiVersion("VERSION_V2", 1, 2);
        VERSION_V2 = commentMeaninglessUiVersion2;
        CommentMeaninglessUiVersion[] commentMeaninglessUiVersionArr = {commentMeaninglessUiVersion, commentMeaninglessUiVersion2};
        $VALUES = commentMeaninglessUiVersionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentMeaninglessUiVersionArr);
    }

    public static CommentMeaninglessUiVersion valueOf(String str) {
        return (CommentMeaninglessUiVersion) Enum.valueOf(CommentMeaninglessUiVersion.class, str);
    }

    public CommentMeaninglessUiVersion(String str, int i, int i2) {
        this.version = i2;
    }
}
