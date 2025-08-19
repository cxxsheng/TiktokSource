package com.ss.android.ugc.aweme.playable.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class PlayableRenderStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayableRenderStage[] $VALUES;
    public static final PlayableRenderStage CUSTOM_LOAD_MAIN_SCENE;
    public static final PlayableRenderStage CUSTOM_LOAD_MAIN_SCENE_ERROR;
    public static final PlayableRenderStage EMPTY;
    public static final PlayableRenderStage HTML_LOAD_ERROR;
    public static final PlayableRenderStage HTML_LOAD_FINISH;
    public static final PlayableRenderStage HTML_LOAD_START;
    public static final PlayableRenderStage PREDEFINE_PAGEVIEW;
    public final String value;

    public static EnumEntries<PlayableRenderStage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlayableRenderStage[] values() {
        return (PlayableRenderStage[]) $VALUES.clone();
    }

    static {
        PlayableRenderStage playableRenderStage = new PlayableRenderStage("EMPTY", 0, "");
        EMPTY = playableRenderStage;
        PlayableRenderStage playableRenderStage2 = new PlayableRenderStage("HTML_LOAD_START", 1, "sdk_html_load_start");
        HTML_LOAD_START = playableRenderStage2;
        PlayableRenderStage playableRenderStage3 = new PlayableRenderStage("HTML_LOAD_ERROR", 2, "sdk_html_load_error");
        HTML_LOAD_ERROR = playableRenderStage3;
        PlayableRenderStage playableRenderStage4 = new PlayableRenderStage("HTML_LOAD_FINISH", 3, "sdk_html_load_finish");
        HTML_LOAD_FINISH = playableRenderStage4;
        PlayableRenderStage playableRenderStage5 = new PlayableRenderStage("PREDEFINE_PAGEVIEW", 4, "predefine_pageview");
        PREDEFINE_PAGEVIEW = playableRenderStage5;
        PlayableRenderStage playableRenderStage6 = new PlayableRenderStage("CUSTOM_LOAD_MAIN_SCENE", 5, "custom_load_main_scene");
        CUSTOM_LOAD_MAIN_SCENE = playableRenderStage6;
        PlayableRenderStage playableRenderStage7 = new PlayableRenderStage("CUSTOM_LOAD_MAIN_SCENE_ERROR", 6, "custom_load_main_scene_error");
        CUSTOM_LOAD_MAIN_SCENE_ERROR = playableRenderStage7;
        PlayableRenderStage[] playableRenderStageArr = {playableRenderStage, playableRenderStage2, playableRenderStage3, playableRenderStage4, playableRenderStage5, playableRenderStage6, playableRenderStage7};
        $VALUES = playableRenderStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playableRenderStageArr);
    }

    public static PlayableRenderStage valueOf(String str) {
        return (PlayableRenderStage) Enum.valueOf(PlayableRenderStage.class, str);
    }

    public PlayableRenderStage(String str, int i, String str2) {
        this.value = str2;
    }
}
