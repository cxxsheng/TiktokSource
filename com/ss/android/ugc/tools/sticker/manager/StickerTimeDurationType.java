package com.ss.android.ugc.tools.sticker.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class StickerTimeDurationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerTimeDurationType[] $VALUES;
    public static final StickerTimeDurationType FULL;
    public static final StickerTimeDurationType NONE;
    public static final StickerTimeDurationType PACK;
    public static final StickerTimeDurationType THREE_SECONDS;
    public final int type;

    public static EnumEntries<StickerTimeDurationType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static StickerTimeDurationType[] values() {
        return (StickerTimeDurationType[]) $VALUES.clone();
    }

    static {
        StickerTimeDurationType stickerTimeDurationType = new StickerTimeDurationType("FULL", 0, 0);
        FULL = stickerTimeDurationType;
        StickerTimeDurationType stickerTimeDurationType2 = new StickerTimeDurationType("PACK", 1, 1);
        PACK = stickerTimeDurationType2;
        StickerTimeDurationType stickerTimeDurationType3 = new StickerTimeDurationType("THREE_SECONDS", 2, 2);
        THREE_SECONDS = stickerTimeDurationType3;
        StickerTimeDurationType stickerTimeDurationType4 = new StickerTimeDurationType("NONE", 3, 3);
        NONE = stickerTimeDurationType4;
        StickerTimeDurationType[] stickerTimeDurationTypeArr = {stickerTimeDurationType, stickerTimeDurationType2, stickerTimeDurationType3, stickerTimeDurationType4};
        $VALUES = stickerTimeDurationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerTimeDurationTypeArr);
    }

    public static StickerTimeDurationType valueOf(String str) {
        return (StickerTimeDurationType) Enum.valueOf(StickerTimeDurationType.class, str);
    }

    public StickerTimeDurationType(String str, int i, int i2) {
        this.type = i2;
    }
}
