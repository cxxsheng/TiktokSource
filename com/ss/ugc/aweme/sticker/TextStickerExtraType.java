package com.ss.ugc.aweme.sticker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TextStickerExtraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextStickerExtraType[] $VALUES;

    @SerializedName("0")
    public static final TextStickerExtraType HashTag;

    @SerializedName(ProfileManager.VERSION)
    public static final TextStickerExtraType Mention;
    public final int value;

    public static EnumEntries<TextStickerExtraType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TextStickerExtraType[] values() {
        return (TextStickerExtraType[]) $VALUES.clone();
    }

    static {
        TextStickerExtraType textStickerExtraType = new TextStickerExtraType("HashTag", 0, 0);
        HashTag = textStickerExtraType;
        TextStickerExtraType textStickerExtraType2 = new TextStickerExtraType("Mention", 1, 1);
        Mention = textStickerExtraType2;
        TextStickerExtraType[] textStickerExtraTypeArr = {textStickerExtraType, textStickerExtraType2};
        $VALUES = textStickerExtraTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textStickerExtraTypeArr);
    }

    public static TextStickerExtraType valueOf(String str) {
        return (TextStickerExtraType) Enum.valueOf(TextStickerExtraType.class, str);
    }

    public TextStickerExtraType(String str, int i, int i2) {
        this.value = i2;
    }
}
