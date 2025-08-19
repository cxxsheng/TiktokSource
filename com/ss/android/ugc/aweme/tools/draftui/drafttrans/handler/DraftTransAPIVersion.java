package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DraftTransAPIVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftTransAPIVersion[] $VALUES;
    public static final DraftTransAPIVersion ONE;
    public static final DraftTransAPIVersion TWO;
    public final int flag;

    public static EnumEntries<DraftTransAPIVersion> getEntries() {
        return $ENTRIES;
    }

    public final int getFlag() {
        return this.flag;
    }

    public static DraftTransAPIVersion[] values() {
        return (DraftTransAPIVersion[]) $VALUES.clone();
    }

    static {
        DraftTransAPIVersion draftTransAPIVersion = new DraftTransAPIVersion("ONE", 0, 1);
        ONE = draftTransAPIVersion;
        DraftTransAPIVersion draftTransAPIVersion2 = new DraftTransAPIVersion("TWO", 1, 2);
        TWO = draftTransAPIVersion2;
        DraftTransAPIVersion[] draftTransAPIVersionArr = {draftTransAPIVersion, draftTransAPIVersion2};
        $VALUES = draftTransAPIVersionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftTransAPIVersionArr);
    }

    public static DraftTransAPIVersion valueOf(String str) {
        return (DraftTransAPIVersion) Enum.valueOf(DraftTransAPIVersion.class, str);
    }

    public DraftTransAPIVersion(String str, int i, int i2) {
        this.flag = i2;
    }
}
