package com.ss.android.ugc.aweme.homepage.cta;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class BuildReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuildReason[] $VALUES;
    public static final BuildReason INITIALIZE;
    public static final BuildReason REBUILD;

    public static EnumEntries<BuildReason> getEntries() {
        return $ENTRIES;
    }

    public static BuildReason[] values() {
        return (BuildReason[]) $VALUES.clone();
    }

    static {
        BuildReason buildReason = new BuildReason("INITIALIZE", 0);
        INITIALIZE = buildReason;
        BuildReason buildReason2 = new BuildReason("REBUILD", 1);
        REBUILD = buildReason2;
        BuildReason[] buildReasonArr = {buildReason, buildReason2};
        $VALUES = buildReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buildReasonArr);
    }

    public static BuildReason valueOf(String str) {
        return (BuildReason) Enum.valueOf(BuildReason.class, str);
    }

    public BuildReason(String str, int i) {
    }
}
