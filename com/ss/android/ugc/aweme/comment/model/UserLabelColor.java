package com.ss.android.ugc.aweme.comment.model;

import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UserLabelColor implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserLabelColor[] $VALUES;
    public static final UserLabelColor GRAY;
    public static final UserLabelColor RED;
    public final String color;

    public static EnumEntries<UserLabelColor> getEntries() {
        return $ENTRIES;
    }

    public final String getColor() {
        return this.color;
    }

    public static UserLabelColor[] values() {
        return (UserLabelColor[]) $VALUES.clone();
    }

    static {
        UserLabelColor userLabelColor = new UserLabelColor("GRAY", 0, "gray");
        GRAY = userLabelColor;
        UserLabelColor userLabelColor2 = new UserLabelColor("RED", 1, "red");
        RED = userLabelColor2;
        UserLabelColor[] userLabelColorArr = {userLabelColor, userLabelColor2};
        $VALUES = userLabelColorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userLabelColorArr);
    }

    public static UserLabelColor valueOf(String str) {
        return (UserLabelColor) Enum.valueOf(UserLabelColor.class, str);
    }

    public UserLabelColor(String str, int i, String str2) {
        this.color = str2;
    }
}
