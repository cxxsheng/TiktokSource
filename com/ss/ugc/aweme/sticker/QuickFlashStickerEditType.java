package com.ss.ugc.aweme.sticker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class QuickFlashStickerEditType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuickFlashStickerEditType[] $VALUES;

    @SerializedName("0")
    public static final QuickFlashStickerEditType QUICKFLASHSTICKEREDITTYPE_DEFAULT;

    @SerializedName(ProfileManager.VERSION)
    public static final QuickFlashStickerEditType QUICKFLASHSTICKEREDITTYPE_NO_EDIT;
    public final int value;

    public static EnumEntries<QuickFlashStickerEditType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static QuickFlashStickerEditType[] values() {
        return (QuickFlashStickerEditType[]) $VALUES.clone();
    }

    static {
        QuickFlashStickerEditType quickFlashStickerEditType = new QuickFlashStickerEditType("QUICKFLASHSTICKEREDITTYPE_DEFAULT", 0, 0);
        QUICKFLASHSTICKEREDITTYPE_DEFAULT = quickFlashStickerEditType;
        QuickFlashStickerEditType quickFlashStickerEditType2 = new QuickFlashStickerEditType("QUICKFLASHSTICKEREDITTYPE_NO_EDIT", 1, 1);
        QUICKFLASHSTICKEREDITTYPE_NO_EDIT = quickFlashStickerEditType2;
        QuickFlashStickerEditType[] quickFlashStickerEditTypeArr = {quickFlashStickerEditType, quickFlashStickerEditType2};
        $VALUES = quickFlashStickerEditTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quickFlashStickerEditTypeArr);
    }

    public static QuickFlashStickerEditType valueOf(String str) {
        return (QuickFlashStickerEditType) Enum.valueOf(QuickFlashStickerEditType.class, str);
    }

    public QuickFlashStickerEditType(String str, int i, int i2) {
        this.value = i2;
    }
}
