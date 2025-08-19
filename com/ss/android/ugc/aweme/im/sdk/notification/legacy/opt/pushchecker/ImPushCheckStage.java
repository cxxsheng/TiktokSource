package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class ImPushCheckStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImPushCheckStage[] $VALUES;
    public static final ImPushCheckStage ALL;
    public static final ImPushCheckStage EVADE_BEFORE_CACHE;
    public static final ImPushCheckStage EVADE_BEFORE_CACHE_SHOW;
    public static final ImPushCheckStage FILTER_BEFORE_CACHE_SHOW;
    public static final ImPushCheckStage FILTER_INITIAL;
    public static final ImPushCheckStage FINAL_BEFORE_SHOW;

    public static EnumEntries<ImPushCheckStage> getEntries() {
        return $ENTRIES;
    }

    public static ImPushCheckStage[] values() {
        return (ImPushCheckStage[]) $VALUES.clone();
    }

    static {
        ImPushCheckStage imPushCheckStage = new ImPushCheckStage("ALL", 0);
        ALL = imPushCheckStage;
        ImPushCheckStage imPushCheckStage2 = new ImPushCheckStage("FILTER_INITIAL", 1);
        FILTER_INITIAL = imPushCheckStage2;
        ImPushCheckStage imPushCheckStage3 = new ImPushCheckStage("EVADE_BEFORE_CACHE", 2);
        EVADE_BEFORE_CACHE = imPushCheckStage3;
        ImPushCheckStage imPushCheckStage4 = new ImPushCheckStage("EVADE_BEFORE_CACHE_SHOW", 3);
        EVADE_BEFORE_CACHE_SHOW = imPushCheckStage4;
        ImPushCheckStage imPushCheckStage5 = new ImPushCheckStage("FILTER_BEFORE_CACHE_SHOW", 4);
        FILTER_BEFORE_CACHE_SHOW = imPushCheckStage5;
        ImPushCheckStage imPushCheckStage6 = new ImPushCheckStage("FINAL_BEFORE_SHOW", 5);
        FINAL_BEFORE_SHOW = imPushCheckStage6;
        ImPushCheckStage[] imPushCheckStageArr = {imPushCheckStage, imPushCheckStage2, imPushCheckStage3, imPushCheckStage4, imPushCheckStage5, imPushCheckStage6};
        $VALUES = imPushCheckStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imPushCheckStageArr);
    }

    public static ImPushCheckStage valueOf(String str) {
        return (ImPushCheckStage) Enum.valueOf(ImPushCheckStage.class, str);
    }

    public ImPushCheckStage(String str, int i) {
    }
}
