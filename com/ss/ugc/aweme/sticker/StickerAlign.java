package com.ss.ugc.aweme.sticker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class StickerAlign {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerAlign[] $VALUES;

    @SerializedName("2")
    public static final StickerAlign ALIGN_CENTER;

    @SerializedName(ProfileManager.VERSION)
    public static final StickerAlign ALIGN_LEFT;

    @SerializedName("3")
    public static final StickerAlign ALIGN_RIGHT;
    public final int value;

    public static EnumEntries<StickerAlign> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StickerAlign[] values() {
        return (StickerAlign[]) $VALUES.clone();
    }

    static {
        StickerAlign stickerAlign = new StickerAlign("ALIGN_LEFT", 0, 1);
        ALIGN_LEFT = stickerAlign;
        StickerAlign stickerAlign2 = new StickerAlign("ALIGN_CENTER", 1, 2);
        ALIGN_CENTER = stickerAlign2;
        StickerAlign stickerAlign3 = new StickerAlign("ALIGN_RIGHT", 2, 3);
        ALIGN_RIGHT = stickerAlign3;
        StickerAlign[] stickerAlignArr = {stickerAlign, stickerAlign2, stickerAlign3};
        $VALUES = stickerAlignArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerAlignArr);
    }

    public static StickerAlign valueOf(String str) {
        return (StickerAlign) Enum.valueOf(StickerAlign.class, str);
    }

    public StickerAlign(String str, int i, int i2) {
        this.value = i2;
    }
}
