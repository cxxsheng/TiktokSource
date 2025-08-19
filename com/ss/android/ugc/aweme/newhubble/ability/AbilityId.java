package com.ss.android.ugc.aweme.newhubble.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AbilityId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AbilityId[] $VALUES;
    public static final AbilityId AI_ADAPTER_ABILITY;
    public static final AbilityId AUTO_PLAY_STATE;
    public static final AbilityId DRAWER_LAYOUT;
    public static final AbilityId HUBBLE_SEARCH_SESSION;
    public static final AbilityId INPUT_BAR;
    public static final AbilityId MEMORY_MONITOR;
    public static final AbilityId PAD_AND_FOLD;
    public static final AbilityId REBUILD_CONTAINER;
    public static final AbilityId SEARCH_ABILITY;
    public static final AbilityId SEARCH_SESSION_EVENT_MOB;
    public static final AbilityId TITLE_BAR;
    public static final AbilityId VIEW_CONTROLLER;
    public static final AbilityId VISUAL_AUDIO_INPUT_ASSIST;
    public static final AbilityId VISUAL_FEEL_GOOD;
    public static final AbilityId VISUAL_MEMORY_MONITOR;
    public static final AbilityId VISUAL_SEARCH_ABILITY;
    public static final AbilityId VISUAL_VIEW_CONTROLLER;
    public final String id;

    public static EnumEntries<AbilityId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static AbilityId[] values() {
        return (AbilityId[]) $VALUES.clone();
    }

    static {
        AbilityId abilityId = new AbilityId("DRAWER_LAYOUT", 0, "drawer_layout");
        DRAWER_LAYOUT = abilityId;
        AbilityId abilityId2 = new AbilityId("SEARCH_ABILITY", 1, "search_ability");
        SEARCH_ABILITY = abilityId2;
        AbilityId abilityId3 = new AbilityId("VISUAL_SEARCH_ABILITY", 2, "visual_search_ability");
        VISUAL_SEARCH_ABILITY = abilityId3;
        AbilityId abilityId4 = new AbilityId("AI_ADAPTER_ABILITY", 3, "ai_adapter");
        AI_ADAPTER_ABILITY = abilityId4;
        AbilityId abilityId5 = new AbilityId("INPUT_BAR", 4, "input_bar");
        INPUT_BAR = abilityId5;
        AbilityId abilityId6 = new AbilityId("TITLE_BAR", 5, "title_bar");
        TITLE_BAR = abilityId6;
        AbilityId abilityId7 = new AbilityId("PAD_AND_FOLD", 6, "pad_and_fold");
        PAD_AND_FOLD = abilityId7;
        AbilityId abilityId8 = new AbilityId("SEARCH_SESSION_EVENT_MOB", 7, "search_session_event_mob");
        SEARCH_SESSION_EVENT_MOB = abilityId8;
        AbilityId abilityId9 = new AbilityId("VIEW_CONTROLLER", 8, "view_controller");
        VIEW_CONTROLLER = abilityId9;
        AbilityId abilityId10 = new AbilityId("VISUAL_VIEW_CONTROLLER", 9, "visual_view_controller");
        VISUAL_VIEW_CONTROLLER = abilityId10;
        AbilityId abilityId11 = new AbilityId("AUTO_PLAY_STATE", 10, "auto_play_state");
        AUTO_PLAY_STATE = abilityId11;
        AbilityId abilityId12 = new AbilityId("REBUILD_CONTAINER", 11, "rebuild_container");
        REBUILD_CONTAINER = abilityId12;
        AbilityId abilityId13 = new AbilityId("MEMORY_MONITOR", 12, "memory_monitor");
        MEMORY_MONITOR = abilityId13;
        AbilityId abilityId14 = new AbilityId("VISUAL_MEMORY_MONITOR", 13, "visual_memory_monitor");
        VISUAL_MEMORY_MONITOR = abilityId14;
        AbilityId abilityId15 = new AbilityId("HUBBLE_SEARCH_SESSION", 14, "hubble_search_session");
        HUBBLE_SEARCH_SESSION = abilityId15;
        AbilityId abilityId16 = new AbilityId("VISUAL_FEEL_GOOD", 15, "visual_feel_good");
        VISUAL_FEEL_GOOD = abilityId16;
        AbilityId abilityId17 = new AbilityId("VISUAL_AUDIO_INPUT_ASSIST", 16, "visual_audio_input_assist");
        VISUAL_AUDIO_INPUT_ASSIST = abilityId17;
        AbilityId[] abilityIdArr = {abilityId, abilityId2, abilityId3, abilityId4, abilityId5, abilityId6, abilityId7, abilityId8, abilityId9, abilityId10, abilityId11, abilityId12, abilityId13, abilityId14, abilityId15, abilityId16, abilityId17};
        $VALUES = abilityIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(abilityIdArr);
    }

    public static AbilityId valueOf(String str) {
        return (AbilityId) Enum.valueOf(AbilityId.class, str);
    }

    public AbilityId(String str, int i, String str2) {
        this.id = str2;
    }
}
