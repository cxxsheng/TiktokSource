package com.ss.android.ugc.aweme.entertainment.basement.apm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class ApmOpState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApmOpState[] $VALUES;
    public static final ApmOpState OPEN_LYNX_VIEW;
    public static final ApmOpState PLAY_VIDEO;
    public static final ApmOpState SLIDE;
    public static final ApmOpState VIEW_HOLDER_CREATE;

    public static EnumEntries<ApmOpState> getEntries() {
        return $ENTRIES;
    }

    public static ApmOpState[] values() {
        return (ApmOpState[]) $VALUES.clone();
    }

    static {
        ApmOpState apmOpState = new ApmOpState("VIEW_HOLDER_CREATE", 0);
        VIEW_HOLDER_CREATE = apmOpState;
        ApmOpState apmOpState2 = new ApmOpState("PLAY_VIDEO", 1);
        PLAY_VIDEO = apmOpState2;
        ApmOpState apmOpState3 = new ApmOpState("OPEN_LYNX_VIEW", 2);
        OPEN_LYNX_VIEW = apmOpState3;
        ApmOpState apmOpState4 = new ApmOpState("SLIDE", 3);
        SLIDE = apmOpState4;
        ApmOpState[] apmOpStateArr = {apmOpState, apmOpState2, apmOpState3, apmOpState4};
        $VALUES = apmOpStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(apmOpStateArr);
    }

    public static ApmOpState valueOf(String str) {
        return (ApmOpState) Enum.valueOf(ApmOpState.class, str);
    }

    public ApmOpState(String str, int i) {
    }
}
