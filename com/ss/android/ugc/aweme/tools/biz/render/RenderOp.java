package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RenderOp {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderOp[] $VALUES;
    public static final RenderOp ADD;
    public static final RenderOp APPLY;
    public static final RenderOp CANCEL;
    public static final RenderOp REMOVE;
    public static final RenderOp REPLACE_MATERIAL;
    public static final RenderOp REPLACE_TRACK;
    public static final RenderOp RESTORE;
    public static final RenderOp SEPARATE;
    public static final RenderOp SWAP;
    public static final RenderOp SWITCH;
    public static final RenderOp UNKNOWN;
    public static final RenderOp UPDATE;

    public static EnumEntries<RenderOp> getEntries() {
        return $ENTRIES;
    }

    public static RenderOp[] values() {
        return (RenderOp[]) $VALUES.clone();
    }

    static {
        RenderOp renderOp = new RenderOp("ADD", 0);
        ADD = renderOp;
        RenderOp renderOp2 = new RenderOp("REMOVE", 1);
        REMOVE = renderOp2;
        RenderOp renderOp3 = new RenderOp("REPLACE_TRACK", 2);
        REPLACE_TRACK = renderOp3;
        RenderOp renderOp4 = new RenderOp("REPLACE_MATERIAL", 3);
        REPLACE_MATERIAL = renderOp4;
        RenderOp renderOp5 = new RenderOp("SWAP", 4);
        SWAP = renderOp5;
        RenderOp renderOp6 = new RenderOp("SEPARATE", 5);
        SEPARATE = renderOp6;
        RenderOp renderOp7 = new RenderOp("APPLY", 6);
        APPLY = renderOp7;
        RenderOp renderOp8 = new RenderOp("UPDATE", 7);
        UPDATE = renderOp8;
        RenderOp renderOp9 = new RenderOp("CANCEL", 8);
        CANCEL = renderOp9;
        RenderOp renderOp10 = new RenderOp("SWITCH", 9);
        SWITCH = renderOp10;
        RenderOp renderOp11 = new RenderOp("RESTORE", 10);
        RESTORE = renderOp11;
        RenderOp renderOp12 = new RenderOp("UNKNOWN", 11);
        UNKNOWN = renderOp12;
        RenderOp[] renderOpArr = {renderOp, renderOp2, renderOp3, renderOp4, renderOp5, renderOp6, renderOp7, renderOp8, renderOp9, renderOp10, renderOp11, renderOp12};
        $VALUES = renderOpArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderOpArr);
    }

    public static RenderOp valueOf(String str) {
        return (RenderOp) Enum.valueOf(RenderOp.class, str);
    }

    public RenderOp(String str, int i) {
    }
}
