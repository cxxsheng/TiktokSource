package com.bytedance.android.shopping.anchorv3.commentv2.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CommentNpsVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentNpsVersion[] $VALUES;
    public static final CommentNpsVersion DEFAULT;
    public static final CommentNpsVersion NEW_NPS;
    public final int version;

    public static EnumEntries<CommentNpsVersion> getEntries() {
        return $ENTRIES;
    }

    public final int getVersion() {
        return this.version;
    }

    public static CommentNpsVersion[] values() {
        return (CommentNpsVersion[]) $VALUES.clone();
    }

    static {
        CommentNpsVersion commentNpsVersion = new CommentNpsVersion("DEFAULT", 0, 0);
        DEFAULT = commentNpsVersion;
        CommentNpsVersion commentNpsVersion2 = new CommentNpsVersion("NEW_NPS", 1, 1);
        NEW_NPS = commentNpsVersion2;
        CommentNpsVersion[] commentNpsVersionArr = {commentNpsVersion, commentNpsVersion2};
        $VALUES = commentNpsVersionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentNpsVersionArr);
    }

    public static CommentNpsVersion valueOf(String str) {
        return (CommentNpsVersion) Enum.valueOf(CommentNpsVersion.class, str);
    }

    public CommentNpsVersion(String str, int i, int i2) {
        this.version = i2;
    }
}
