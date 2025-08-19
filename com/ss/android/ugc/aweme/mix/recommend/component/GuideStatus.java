package com.ss.android.ugc.aweme.mix.recommend.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class GuideStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideStatus[] $VALUES;
    public static final GuideStatus DEFAULT;
    public static final GuideStatus HIDE;
    public static final GuideStatus SHOW;

    public static EnumEntries<GuideStatus> getEntries() {
        return $ENTRIES;
    }

    public static GuideStatus[] values() {
        return (GuideStatus[]) $VALUES.clone();
    }

    static {
        GuideStatus guideStatus = new GuideStatus("DEFAULT", 0);
        DEFAULT = guideStatus;
        GuideStatus guideStatus2 = new GuideStatus("SHOW", 1);
        SHOW = guideStatus2;
        GuideStatus guideStatus3 = new GuideStatus("HIDE", 2);
        HIDE = guideStatus3;
        GuideStatus[] guideStatusArr = {guideStatus, guideStatus2, guideStatus3};
        $VALUES = guideStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideStatusArr);
    }

    public static GuideStatus valueOf(String str) {
        return (GuideStatus) Enum.valueOf(GuideStatus.class, str);
    }

    public GuideStatus(String str, int i) {
    }
}
