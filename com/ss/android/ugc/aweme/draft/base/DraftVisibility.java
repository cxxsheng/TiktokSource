package com.ss.android.ugc.aweme.draft.base;

import X.C415980GCr;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DraftVisibility {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftVisibility[] $VALUES;
    public static final C415980GCr Companion;
    public static final DraftVisibility INVISIBLE;
    public static final DraftVisibility VISIBLE;
    public final int visibility;

    public static EnumEntries<DraftVisibility> getEntries() {
        return $ENTRIES;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public static DraftVisibility[] values() {
        return (DraftVisibility[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0GCr] */
    static {
        DraftVisibility draftVisibility = new DraftVisibility("VISIBLE", 0, 0);
        VISIBLE = draftVisibility;
        DraftVisibility draftVisibility2 = new DraftVisibility("INVISIBLE", 1, -1);
        INVISIBLE = draftVisibility2;
        DraftVisibility[] draftVisibilityArr = {draftVisibility, draftVisibility2};
        $VALUES = draftVisibilityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftVisibilityArr);
        Companion = new Object() { // from class: X.0GCr
        };
    }

    public static DraftVisibility valueOf(String str) {
        return (DraftVisibility) Enum.valueOf(DraftVisibility.class, str);
    }

    public DraftVisibility(String str, int i, int i2) {
        this.visibility = i2;
    }
}
