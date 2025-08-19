package com.ss.android.ugc.aweme.sticker.presenter.handler;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class StickerHandlerPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerHandlerPriority[] $VALUES;
    public static final StickerHandlerPriority DEFAULT_STICKER_PRIORITY;
    public static final StickerHandlerPriority HIGH_INTERCEPT_STICKER_PRIORITY;
    public static final StickerHandlerPriority LOAD_STICKER_PRIORITY;
    public static final StickerHandlerPriority LOOP_CHAIN_STICKER_PRIORITY;
    public static final StickerHandlerPriority NOTICE_STICKER_PRIORITY;
    public final int priority;

    public static EnumEntries<StickerHandlerPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static StickerHandlerPriority[] values() {
        return (StickerHandlerPriority[]) $VALUES.clone();
    }

    static {
        StickerHandlerPriority stickerHandlerPriority = new StickerHandlerPriority("LOAD_STICKER_PRIORITY", 0, -100);
        LOAD_STICKER_PRIORITY = stickerHandlerPriority;
        StickerHandlerPriority stickerHandlerPriority2 = new StickerHandlerPriority("DEFAULT_STICKER_PRIORITY", 1, 0);
        DEFAULT_STICKER_PRIORITY = stickerHandlerPriority2;
        StickerHandlerPriority stickerHandlerPriority3 = new StickerHandlerPriority("LOOP_CHAIN_STICKER_PRIORITY", 2, 100);
        LOOP_CHAIN_STICKER_PRIORITY = stickerHandlerPriority3;
        StickerHandlerPriority stickerHandlerPriority4 = new StickerHandlerPriority("NOTICE_STICKER_PRIORITY", 3, CameraPositionSearchWaitTime.DEFAULT);
        NOTICE_STICKER_PRIORITY = stickerHandlerPriority4;
        StickerHandlerPriority stickerHandlerPriority5 = new StickerHandlerPriority("HIGH_INTERCEPT_STICKER_PRIORITY", 4, 1000);
        HIGH_INTERCEPT_STICKER_PRIORITY = stickerHandlerPriority5;
        StickerHandlerPriority[] stickerHandlerPriorityArr = {stickerHandlerPriority, stickerHandlerPriority2, stickerHandlerPriority3, stickerHandlerPriority4, stickerHandlerPriority5};
        $VALUES = stickerHandlerPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerHandlerPriorityArr);
    }

    public static StickerHandlerPriority valueOf(String str) {
        return (StickerHandlerPriority) Enum.valueOf(StickerHandlerPriority.class, str);
    }

    public StickerHandlerPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
