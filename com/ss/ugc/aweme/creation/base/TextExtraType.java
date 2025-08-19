package com.ss.ugc.aweme.creation.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class TextExtraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextExtraType[] $VALUES;

    @SerializedName("2")
    public static final TextExtraType TextExtraTypeAwemeLink;

    @SerializedName(ProfileManager.VERSION)
    public static final TextExtraType TextExtraTypeHashTag;

    @SerializedName("0")
    public static final TextExtraType TextExtraTypeUser;
    public final int value;

    public static EnumEntries<TextExtraType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TextExtraType[] values() {
        return (TextExtraType[]) $VALUES.clone();
    }

    static {
        TextExtraType textExtraType = new TextExtraType("TextExtraTypeUser", 0, 0);
        TextExtraTypeUser = textExtraType;
        TextExtraType textExtraType2 = new TextExtraType("TextExtraTypeHashTag", 1, 1);
        TextExtraTypeHashTag = textExtraType2;
        TextExtraType textExtraType3 = new TextExtraType("TextExtraTypeAwemeLink", 2, 2);
        TextExtraTypeAwemeLink = textExtraType3;
        TextExtraType[] textExtraTypeArr = {textExtraType, textExtraType2, textExtraType3};
        $VALUES = textExtraTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textExtraTypeArr);
    }

    public static TextExtraType valueOf(String str) {
        return (TextExtraType) Enum.valueOf(TextExtraType.class, str);
    }

    public TextExtraType(String str, int i, int i2) {
        this.value = i2;
    }
}
