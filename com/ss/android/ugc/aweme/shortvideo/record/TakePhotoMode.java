package com.ss.android.ugc.aweme.shortvideo.record;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class TakePhotoMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TakePhotoMode[] $VALUES;
    public static final TakePhotoMode TAKE_PHOTO_FAST;
    public static final TakePhotoMode TAKE_PHOTO_HD;

    public static EnumEntries<TakePhotoMode> getEntries() {
        return $ENTRIES;
    }

    public static TakePhotoMode[] values() {
        return (TakePhotoMode[]) $VALUES.clone();
    }

    static {
        TakePhotoMode takePhotoMode = new TakePhotoMode("TAKE_PHOTO_HD", 0);
        TAKE_PHOTO_HD = takePhotoMode;
        TakePhotoMode takePhotoMode2 = new TakePhotoMode("TAKE_PHOTO_FAST", 1);
        TAKE_PHOTO_FAST = takePhotoMode2;
        TakePhotoMode[] takePhotoModeArr = {takePhotoMode, takePhotoMode2};
        $VALUES = takePhotoModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(takePhotoModeArr);
    }

    public static TakePhotoMode valueOf(String str) {
        return (TakePhotoMode) Enum.valueOf(TakePhotoMode.class, str);
    }

    public TakePhotoMode(String str, int i) {
    }
}
