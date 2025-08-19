package com.ss.android.ugc.aweme.comment.statistics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PasteEditMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PasteEditMethod[] $VALUES;
    public static final PasteEditMethod EDIT_WITH_PASTE;
    public static final PasteEditMethod NON_PASTE;
    public static final PasteEditMethod PURE_PASTE;
    public static final PasteEditMethod UNKNOWN;
    public final String value;

    public static EnumEntries<PasteEditMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PasteEditMethod[] values() {
        return (PasteEditMethod[]) $VALUES.clone();
    }

    static {
        PasteEditMethod pasteEditMethod = new PasteEditMethod("PURE_PASTE", 0, "pure_paste");
        PURE_PASTE = pasteEditMethod;
        PasteEditMethod pasteEditMethod2 = new PasteEditMethod("EDIT_WITH_PASTE", 1, "edit_with_paste");
        EDIT_WITH_PASTE = pasteEditMethod2;
        PasteEditMethod pasteEditMethod3 = new PasteEditMethod("NON_PASTE", 2, "non_paste");
        NON_PASTE = pasteEditMethod3;
        PasteEditMethod pasteEditMethod4 = new PasteEditMethod("UNKNOWN", 3, "unknown");
        UNKNOWN = pasteEditMethod4;
        PasteEditMethod[] pasteEditMethodArr = {pasteEditMethod, pasteEditMethod2, pasteEditMethod3, pasteEditMethod4};
        $VALUES = pasteEditMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pasteEditMethodArr);
    }

    public static PasteEditMethod valueOf(String str) {
        return (PasteEditMethod) Enum.valueOf(PasteEditMethod.class, str);
    }

    public PasteEditMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
