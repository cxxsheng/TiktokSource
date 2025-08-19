package com.ss.android.ugc.aweme.newhubble.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AbilityFragmentId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AbilityFragmentId[] $VALUES;
    public static final AbilityFragmentId HUBBLE_SEARCH_RESULT;
    public static final AbilityFragmentId VISUAL_SEARCH_RESULT_PANEL;
    public final String id;

    public static EnumEntries<AbilityFragmentId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static AbilityFragmentId[] values() {
        return (AbilityFragmentId[]) $VALUES.clone();
    }

    static {
        AbilityFragmentId abilityFragmentId = new AbilityFragmentId("VISUAL_SEARCH_RESULT_PANEL", 0, "visual_search_result_panel");
        VISUAL_SEARCH_RESULT_PANEL = abilityFragmentId;
        AbilityFragmentId abilityFragmentId2 = new AbilityFragmentId("HUBBLE_SEARCH_RESULT", 1, "hubble_search_result");
        HUBBLE_SEARCH_RESULT = abilityFragmentId2;
        AbilityFragmentId[] abilityFragmentIdArr = {abilityFragmentId, abilityFragmentId2};
        $VALUES = abilityFragmentIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(abilityFragmentIdArr);
    }

    public static AbilityFragmentId valueOf(String str) {
        return (AbilityFragmentId) Enum.valueOf(AbilityFragmentId.class, str);
    }

    public AbilityFragmentId(String str, int i, String str2) {
        this.id = str2;
    }
}
