package com.bytedance.android.livesdkapi.depend.model;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class StickerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerType[] $VALUES;
    public static final StickerType Aigc;
    public static final StickerType Interact;
    public static final StickerType Normal;
    public final String typeName;

    public static EnumEntries<StickerType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static StickerType[] values() {
        return (StickerType[]) $VALUES.clone();
    }

    static {
        StickerType stickerType = new StickerType("Normal", 0, LiveAudienceAvatarConfig.DEFAULT);
        Normal = stickerType;
        StickerType stickerType2 = new StickerType("Aigc", 1, "ai");
        Aigc = stickerType2;
        StickerType stickerType3 = new StickerType("Interact", 2, "interact_sticker");
        Interact = stickerType3;
        StickerType[] stickerTypeArr = {stickerType, stickerType2, stickerType3};
        $VALUES = stickerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerTypeArr);
    }

    public static StickerType valueOf(String str) {
        return (StickerType) Enum.valueOf(StickerType.class, str);
    }

    public StickerType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
