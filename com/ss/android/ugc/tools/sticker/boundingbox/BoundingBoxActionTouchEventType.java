package com.ss.android.ugc.tools.sticker.boundingbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BoundingBoxActionTouchEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BoundingBoxActionTouchEventType[] $VALUES;
    public static final BoundingBoxActionTouchEventType DOWN;
    public static final BoundingBoxActionTouchEventType NONE;
    public static final BoundingBoxActionTouchEventType ROTATE;

    public static EnumEntries<BoundingBoxActionTouchEventType> getEntries() {
        return $ENTRIES;
    }

    public static BoundingBoxActionTouchEventType[] values() {
        return (BoundingBoxActionTouchEventType[]) $VALUES.clone();
    }

    static {
        BoundingBoxActionTouchEventType boundingBoxActionTouchEventType = new BoundingBoxActionTouchEventType("NONE", 0);
        NONE = boundingBoxActionTouchEventType;
        BoundingBoxActionTouchEventType boundingBoxActionTouchEventType2 = new BoundingBoxActionTouchEventType("DOWN", 1);
        DOWN = boundingBoxActionTouchEventType2;
        BoundingBoxActionTouchEventType boundingBoxActionTouchEventType3 = new BoundingBoxActionTouchEventType("ROTATE", 2);
        ROTATE = boundingBoxActionTouchEventType3;
        BoundingBoxActionTouchEventType[] boundingBoxActionTouchEventTypeArr = {boundingBoxActionTouchEventType, boundingBoxActionTouchEventType2, boundingBoxActionTouchEventType3};
        $VALUES = boundingBoxActionTouchEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(boundingBoxActionTouchEventTypeArr);
    }

    public static BoundingBoxActionTouchEventType valueOf(String str) {
        return (BoundingBoxActionTouchEventType) Enum.valueOf(BoundingBoxActionTouchEventType.class, str);
    }

    public BoundingBoxActionTouchEventType(String str, int i) {
    }
}
