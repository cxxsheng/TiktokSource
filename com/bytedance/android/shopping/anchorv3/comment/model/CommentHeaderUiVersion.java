package com.bytedance.android.shopping.anchorv3.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommentHeaderUiVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentHeaderUiVersion[] $VALUES;
    public static final CommentHeaderUiVersion VERSION_V1;
    public static final CommentHeaderUiVersion VERSION_V2;
    public final int version;

    public static EnumEntries<CommentHeaderUiVersion> getEntries() {
        return $ENTRIES;
    }

    public final int getVersion() {
        return this.version;
    }

    public static CommentHeaderUiVersion[] values() {
        return (CommentHeaderUiVersion[]) $VALUES.clone();
    }

    static {
        CommentHeaderUiVersion commentHeaderUiVersion = new CommentHeaderUiVersion("VERSION_V1", 0, 1);
        VERSION_V1 = commentHeaderUiVersion;
        CommentHeaderUiVersion commentHeaderUiVersion2 = new CommentHeaderUiVersion("VERSION_V2", 1, 2);
        VERSION_V2 = commentHeaderUiVersion2;
        CommentHeaderUiVersion[] commentHeaderUiVersionArr = {commentHeaderUiVersion, commentHeaderUiVersion2};
        $VALUES = commentHeaderUiVersionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentHeaderUiVersionArr);
    }

    public static CommentHeaderUiVersion valueOf(String str) {
        return (CommentHeaderUiVersion) Enum.valueOf(CommentHeaderUiVersion.class, str);
    }

    public CommentHeaderUiVersion(String str, int i, int i2) {
        this.version = i2;
    }
}
