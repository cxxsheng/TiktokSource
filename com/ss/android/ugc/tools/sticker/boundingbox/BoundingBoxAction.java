package com.ss.android.ugc.tools.sticker.boundingbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BoundingBoxAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BoundingBoxAction[] $VALUES;
    public static final BoundingBoxAction COPY;
    public static final BoundingBoxAction DELETE;
    public static final BoundingBoxAction EDIT;
    public static final BoundingBoxAction MIRROR;
    public static final BoundingBoxAction NONE;
    public static final BoundingBoxAction REPLACE;
    public static final BoundingBoxAction ROTATE;

    public static EnumEntries<BoundingBoxAction> getEntries() {
        return $ENTRIES;
    }

    public static BoundingBoxAction[] values() {
        return (BoundingBoxAction[]) $VALUES.clone();
    }

    static {
        BoundingBoxAction boundingBoxAction = new BoundingBoxAction("NONE", 0);
        NONE = boundingBoxAction;
        BoundingBoxAction boundingBoxAction2 = new BoundingBoxAction("DELETE", 1);
        DELETE = boundingBoxAction2;
        BoundingBoxAction boundingBoxAction3 = new BoundingBoxAction("MIRROR", 2);
        MIRROR = boundingBoxAction3;
        BoundingBoxAction boundingBoxAction4 = new BoundingBoxAction("ROTATE", 3);
        ROTATE = boundingBoxAction4;
        BoundingBoxAction boundingBoxAction5 = new BoundingBoxAction("COPY", 4);
        COPY = boundingBoxAction5;
        BoundingBoxAction boundingBoxAction6 = new BoundingBoxAction("EDIT", 5);
        EDIT = boundingBoxAction6;
        BoundingBoxAction boundingBoxAction7 = new BoundingBoxAction("REPLACE", 6);
        REPLACE = boundingBoxAction7;
        BoundingBoxAction[] boundingBoxActionArr = {boundingBoxAction, boundingBoxAction2, boundingBoxAction3, boundingBoxAction4, boundingBoxAction5, boundingBoxAction6, boundingBoxAction7};
        $VALUES = boundingBoxActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(boundingBoxActionArr);
    }

    public static BoundingBoxAction valueOf(String str) {
        return (BoundingBoxAction) Enum.valueOf(BoundingBoxAction.class, str);
    }

    public BoundingBoxAction(String str, int i) {
    }
}
