package com.ss.android.ugc.aweme.tools.infini.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class InfiniScenario {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniScenario[] $VALUES;
    public static final InfiniScenario CAMERA_POSITION_EDIT_PAGE;
    public static final InfiniScenario COVER_CHANGE;
    public static final InfiniScenario COVER_EDIT;
    public static final InfiniScenario EDIT_CHANGE_MUSIC;
    public static final InfiniScenario EDIT_COMMON;
    public static final InfiniScenario EDIT_MOMENT;
    public static final InfiniScenario GENERAL_POST_LOADING;
    public static final InfiniScenario MEMORIES_PLAYER;
    public static final InfiniScenario NONE;
    public static final InfiniScenario PUBLISH_PREVIEW;
    public final int tag;
    public final String tagName;

    public static EnumEntries<InfiniScenario> getEntries() {
        return $ENTRIES;
    }

    public final int getTag() {
        return this.tag;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public static InfiniScenario[] values() {
        return (InfiniScenario[]) $VALUES.clone();
    }

    static {
        InfiniScenario infiniScenario = new InfiniScenario("NONE", 0, 0, "none");
        NONE = infiniScenario;
        InfiniScenario infiniScenario2 = new InfiniScenario("EDIT_COMMON", 1, 1, "edit_common");
        EDIT_COMMON = infiniScenario2;
        InfiniScenario infiniScenario3 = new InfiniScenario("PUBLISH_PREVIEW", 2, 2, "publish_preview");
        PUBLISH_PREVIEW = infiniScenario3;
        InfiniScenario infiniScenario4 = new InfiniScenario("EDIT_CHANGE_MUSIC", 3, 3, "edit_change_music");
        EDIT_CHANGE_MUSIC = infiniScenario4;
        InfiniScenario infiniScenario5 = new InfiniScenario("EDIT_MOMENT", 4, 4, "edit_moment");
        EDIT_MOMENT = infiniScenario5;
        InfiniScenario infiniScenario6 = new InfiniScenario("COVER_EDIT", 5, 5, "cover_edit");
        COVER_EDIT = infiniScenario6;
        InfiniScenario infiniScenario7 = new InfiniScenario("COVER_CHANGE", 6, 6, "cover_change");
        COVER_CHANGE = infiniScenario7;
        InfiniScenario infiniScenario8 = new InfiniScenario("GENERAL_POST_LOADING", 7, 7, "cover_change");
        GENERAL_POST_LOADING = infiniScenario8;
        InfiniScenario infiniScenario9 = new InfiniScenario("CAMERA_POSITION_EDIT_PAGE", 8, 8, "camera_position_edit_page");
        CAMERA_POSITION_EDIT_PAGE = infiniScenario9;
        InfiniScenario infiniScenario10 = new InfiniScenario("MEMORIES_PLAYER", 9, 9, "memories_player");
        MEMORIES_PLAYER = infiniScenario10;
        InfiniScenario[] infiniScenarioArr = {infiniScenario, infiniScenario2, infiniScenario3, infiniScenario4, infiniScenario5, infiniScenario6, infiniScenario7, infiniScenario8, infiniScenario9, infiniScenario10};
        $VALUES = infiniScenarioArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniScenarioArr);
    }

    public static InfiniScenario valueOf(String str) {
        return (InfiniScenario) Enum.valueOf(InfiniScenario.class, str);
    }

    public InfiniScenario(String str, int i, int i2, String str2) {
        this.tag = i2;
        this.tagName = str2;
    }
}
