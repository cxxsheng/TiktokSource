package com.ss.android.ugc.aweme.sticker.panel.extrainfo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class StickerInfoHandlerPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerInfoHandlerPriority[] $VALUES;
    public static final StickerInfoHandlerPriority BlockStickerInfoHandlerPriority;
    public static final StickerInfoHandlerPriority CommerceStickerInfoHandlerPriority;
    public static final StickerInfoHandlerPriority DPlusStickerInfoHandlerPriority;
    public static final StickerInfoHandlerPriority DesignerInfoHandlerPriority;
    public static final StickerInfoHandlerPriority NormalStickerInfoHandlerPriority;

    public static EnumEntries<StickerInfoHandlerPriority> getEntries() {
        return $ENTRIES;
    }

    public static StickerInfoHandlerPriority[] values() {
        return (StickerInfoHandlerPriority[]) $VALUES.clone();
    }

    static {
        StickerInfoHandlerPriority stickerInfoHandlerPriority = new StickerInfoHandlerPriority("BlockStickerInfoHandlerPriority", 0);
        BlockStickerInfoHandlerPriority = stickerInfoHandlerPriority;
        StickerInfoHandlerPriority stickerInfoHandlerPriority2 = new StickerInfoHandlerPriority("DesignerInfoHandlerPriority", 1);
        DesignerInfoHandlerPriority = stickerInfoHandlerPriority2;
        StickerInfoHandlerPriority stickerInfoHandlerPriority3 = new StickerInfoHandlerPriority("CommerceStickerInfoHandlerPriority", 2);
        CommerceStickerInfoHandlerPriority = stickerInfoHandlerPriority3;
        StickerInfoHandlerPriority stickerInfoHandlerPriority4 = new StickerInfoHandlerPriority("DPlusStickerInfoHandlerPriority", 3);
        DPlusStickerInfoHandlerPriority = stickerInfoHandlerPriority4;
        StickerInfoHandlerPriority stickerInfoHandlerPriority5 = new StickerInfoHandlerPriority("NormalStickerInfoHandlerPriority", 4);
        NormalStickerInfoHandlerPriority = stickerInfoHandlerPriority5;
        StickerInfoHandlerPriority[] stickerInfoHandlerPriorityArr = {stickerInfoHandlerPriority, stickerInfoHandlerPriority2, stickerInfoHandlerPriority3, stickerInfoHandlerPriority4, stickerInfoHandlerPriority5};
        $VALUES = stickerInfoHandlerPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerInfoHandlerPriorityArr);
    }

    public static StickerInfoHandlerPriority valueOf(String str) {
        return (StickerInfoHandlerPriority) Enum.valueOf(StickerInfoHandlerPriority.class, str);
    }

    public StickerInfoHandlerPriority(String str, int i) {
    }
}
