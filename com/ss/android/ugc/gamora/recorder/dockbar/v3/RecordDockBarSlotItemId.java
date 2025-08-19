package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordDockBarSlotItemId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordDockBarSlotItemId[] $VALUES;
    public static final RecordDockBarSlotItemId CUSTOM;
    public static final RecordDockBarSlotItemId EFFECT;
    public static final RecordDockBarSlotItemId EFFECT_CANCEL;
    public static final RecordDockBarSlotItemId HANDS_FREE;
    public static final RecordDockBarSlotItemId RECORD_ITEM;
    public static final RecordDockBarSlotItemId UPLOAD;
    public final String confName;

    public static EnumEntries<RecordDockBarSlotItemId> getEntries() {
        return $ENTRIES;
    }

    public String getConfName() {
        return this.confName;
    }

    public static RecordDockBarSlotItemId[] values() {
        return (RecordDockBarSlotItemId[]) $VALUES.clone();
    }

    static {
        RecordDockBarSlotItemId recordDockBarSlotItemId = new RecordDockBarSlotItemId("EFFECT", 0, "effect");
        EFFECT = recordDockBarSlotItemId;
        RecordDockBarSlotItemId recordDockBarSlotItemId2 = new RecordDockBarSlotItemId("UPLOAD", 1, "upload");
        UPLOAD = recordDockBarSlotItemId2;
        RecordDockBarSlotItemId recordDockBarSlotItemId3 = new RecordDockBarSlotItemId("HANDS_FREE", 2, "hands_free");
        HANDS_FREE = recordDockBarSlotItemId3;
        RecordDockBarSlotItemId recordDockBarSlotItemId4 = new RecordDockBarSlotItemId("EFFECT_CANCEL", 3, "effect_cancel");
        EFFECT_CANCEL = recordDockBarSlotItemId4;
        RecordDockBarSlotItemId recordDockBarSlotItemId5 = new RecordDockBarSlotItemId("RECORD_ITEM", 4, "record_item");
        RECORD_ITEM = recordDockBarSlotItemId5;
        RecordDockBarSlotItemId recordDockBarSlotItemId6 = new RecordDockBarSlotItemId("CUSTOM", 5, "custom");
        CUSTOM = recordDockBarSlotItemId6;
        RecordDockBarSlotItemId[] recordDockBarSlotItemIdArr = {recordDockBarSlotItemId, recordDockBarSlotItemId2, recordDockBarSlotItemId3, recordDockBarSlotItemId4, recordDockBarSlotItemId5, recordDockBarSlotItemId6};
        $VALUES = recordDockBarSlotItemIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordDockBarSlotItemIdArr);
    }

    public static RecordDockBarSlotItemId valueOf(String str) {
        return (RecordDockBarSlotItemId) Enum.valueOf(RecordDockBarSlotItemId.class, str);
    }

    public RecordDockBarSlotItemId(String str, int i, String str2) {
        this.confName = str2;
    }
}
