package com.ss.android.ugc.aweme.closefriends.runtime.textsticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class MomentTextStickerEditorStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentTextStickerEditorStatus[] $VALUES;
    public static final MomentTextStickerEditorStatus HAS_HIDDEN;
    public static final MomentTextStickerEditorStatus HAS_SHOWN;
    public static final MomentTextStickerEditorStatus NEED_BLOCK;
    public static final MomentTextStickerEditorStatus WILL_SHOWN;

    public static EnumEntries<MomentTextStickerEditorStatus> getEntries() {
        return $ENTRIES;
    }

    public static MomentTextStickerEditorStatus[] values() {
        return (MomentTextStickerEditorStatus[]) $VALUES.clone();
    }

    static {
        MomentTextStickerEditorStatus momentTextStickerEditorStatus = new MomentTextStickerEditorStatus("WILL_SHOWN", 0);
        WILL_SHOWN = momentTextStickerEditorStatus;
        MomentTextStickerEditorStatus momentTextStickerEditorStatus2 = new MomentTextStickerEditorStatus("HAS_SHOWN", 1);
        HAS_SHOWN = momentTextStickerEditorStatus2;
        MomentTextStickerEditorStatus momentTextStickerEditorStatus3 = new MomentTextStickerEditorStatus("HAS_HIDDEN", 2);
        HAS_HIDDEN = momentTextStickerEditorStatus3;
        MomentTextStickerEditorStatus momentTextStickerEditorStatus4 = new MomentTextStickerEditorStatus("NEED_BLOCK", 3);
        NEED_BLOCK = momentTextStickerEditorStatus4;
        MomentTextStickerEditorStatus[] momentTextStickerEditorStatusArr = {momentTextStickerEditorStatus, momentTextStickerEditorStatus2, momentTextStickerEditorStatus3, momentTextStickerEditorStatus4};
        $VALUES = momentTextStickerEditorStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentTextStickerEditorStatusArr);
    }

    public static MomentTextStickerEditorStatus valueOf(String str) {
        return (MomentTextStickerEditorStatus) Enum.valueOf(MomentTextStickerEditorStatus.class, str);
    }

    public MomentTextStickerEditorStatus(String str, int i) {
    }
}
