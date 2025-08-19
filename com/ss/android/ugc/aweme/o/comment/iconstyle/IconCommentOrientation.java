package com.ss.android.ugc.aweme.o.comment.iconstyle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class IconCommentOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconCommentOrientation[] $VALUES;
    public static final IconCommentOrientation HORIZONTAL;
    public static final IconCommentOrientation VERTICAL;

    public static EnumEntries<IconCommentOrientation> getEntries() {
        return $ENTRIES;
    }

    public static IconCommentOrientation[] values() {
        return (IconCommentOrientation[]) $VALUES.clone();
    }

    static {
        IconCommentOrientation iconCommentOrientation = new IconCommentOrientation("HORIZONTAL", 0);
        HORIZONTAL = iconCommentOrientation;
        IconCommentOrientation iconCommentOrientation2 = new IconCommentOrientation("VERTICAL", 1);
        VERTICAL = iconCommentOrientation2;
        IconCommentOrientation[] iconCommentOrientationArr = {iconCommentOrientation, iconCommentOrientation2};
        $VALUES = iconCommentOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconCommentOrientationArr);
    }

    public static IconCommentOrientation valueOf(String str) {
        return (IconCommentOrientation) Enum.valueOf(IconCommentOrientation.class, str);
    }

    public IconCommentOrientation(String str, int i) {
    }
}
