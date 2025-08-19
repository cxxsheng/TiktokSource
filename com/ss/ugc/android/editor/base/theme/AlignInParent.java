package com.ss.ugc.android.editor.base.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class AlignInParent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlignInParent[] $VALUES;
    public static final AlignInParent CENTER;
    public static final AlignInParent LEFT;
    public static final AlignInParent RIGHT;

    public static EnumEntries<AlignInParent> getEntries() {
        return $ENTRIES;
    }

    public static AlignInParent[] values() {
        return (AlignInParent[]) $VALUES.clone();
    }

    static {
        AlignInParent alignInParent = new AlignInParent("LEFT", 0);
        LEFT = alignInParent;
        AlignInParent alignInParent2 = new AlignInParent("CENTER", 1);
        CENTER = alignInParent2;
        AlignInParent alignInParent3 = new AlignInParent("RIGHT", 2);
        RIGHT = alignInParent3;
        AlignInParent[] alignInParentArr = {alignInParent, alignInParent2, alignInParent3};
        $VALUES = alignInParentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alignInParentArr);
    }

    public static AlignInParent valueOf(String str) {
        return (AlignInParent) Enum.valueOf(AlignInParent.class, str);
    }

    public AlignInParent(String str, int i) {
    }
}
