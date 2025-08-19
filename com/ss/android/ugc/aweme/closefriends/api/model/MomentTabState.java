package com.ss.android.ugc.aweme.closefriends.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class MomentTabState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentTabState[] $VALUES;
    public static final MomentTabState NEW_MOMENT;
    public static final MomentTabState NOTES_MOMENT;
    public final String tag;

    public static EnumEntries<MomentTabState> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static MomentTabState[] values() {
        return (MomentTabState[]) $VALUES.clone();
    }

    static {
        MomentTabState momentTabState = new MomentTabState("NEW_MOMENT", 0, "moment");
        NEW_MOMENT = momentTabState;
        MomentTabState momentTabState2 = new MomentTabState("NOTES_MOMENT", 1, "notes");
        NOTES_MOMENT = momentTabState2;
        MomentTabState[] momentTabStateArr = {momentTabState, momentTabState2};
        $VALUES = momentTabStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentTabStateArr);
    }

    public static MomentTabState valueOf(String str) {
        return (MomentTabState) Enum.valueOf(MomentTabState.class, str);
    }

    public MomentTabState(String str, int i, String str2) {
        this.tag = str2;
    }
}
