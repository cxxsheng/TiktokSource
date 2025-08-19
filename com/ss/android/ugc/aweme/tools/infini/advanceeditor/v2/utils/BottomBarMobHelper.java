package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils;

import X.C0SPZ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS49S1300000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BottomBarMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_add_music_button", new ALambdaS901S0100000_17(creationData, 389));
    }

    public static void LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_sound_effect_button", new ALambdaS901S0100000_17(creationData, 390));
    }

    public static void LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("adjust_range", new ALambdaS901S0100000_17(creationData, 391));
    }

    public static void LJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_edit_button", new ALambdaS901S0100000_17(creationData, 392));
    }

    public static void LJIIIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_filter_button", new ALambdaS901S0100000_17(creationData, 393));
    }

    public static void LJIILIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("scene_reshoot", new ALambdaS901S0100000_17(creationData, 394));
    }

    public static void LJIILL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("sync_mode_cancel", new ALambdaS901S0100000_17(creationData, 395));
    }

    public static void LJIILLIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("sync_mode_confirm", new ALambdaS901S0100000_17(creationData, 396));
    }

    public static String LIZIZ(BottomBarMenu bottomBarMenu) {
        if (bottomBarMenu == null) {
            return "";
        }
        switch (C0SPZ.LIZ[bottomBarMenu.ordinal()]) {
            case 1:
                return "main_menu";
            case 2:
                return "edit_menu";
            case 3:
                return "music_menu";
            case 4:
            case 5:
                return "music_detail_menu";
            case 6:
                return "text_menu";
            case 7:
                return "prop_menu";
            case 8:
                return "text_detail_menu";
            case 9:
                return "subtitle_detail_menu";
            case 10:
                return "prop_detail_menu";
            case 11:
                return "effect_menu";
            case 12:
            case 13:
                return "effect_detail_menu";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static void LJFF(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS87S0110000_17(creationData, z, 10));
    }

    public static void LJII(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_effect_button", new ALambdaS87S0110000_17(creationData, z, 11));
    }

    public static void LJIIIIZZ(CreationData creationData, String tabName) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_effect_tab", new ALambdaS142S1100000_17(creationData, tabName, 42));
    }

    public static void LJIIJJI(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_audio_button", new ALambdaS87S0110000_17(creationData, z, 12));
    }

    public static void LJIIL(CreationData creationData, NLEEditorContext editorContext) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        CreativeMonitorExperiment.LJII("change_for", new ALambdaS490S0200000_17(creationData, editorContext, 132));
    }

    public static void LIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        eventMapBuilder.appendParam("enter_from", "clip_edit_page");
        eventMapBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
        eventMapBuilder.appendParam("mix_type", CreationReviewerExtKt.LJJLIIIJJI(creationData));
        eventMapBuilder.appendParam("is_draft", ObjectExtKt.toInt(creationData.fromDraft()));
        eventMapBuilder.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
    }

    public static void LJIILJJIL(CreationData creationData, String soundEffectId, String soundEffectName) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(soundEffectId, "soundEffectId");
        Intrinsics.checkNotNullParameter(soundEffectName, "soundEffectName");
        CreativeMonitorExperiment.LJII("sound_effect_copy", new ALambdaS38S2100000_17(creationData, soundEffectId, soundEffectName, 8));
    }

    public static void LJIIJ(CreationData creationData, BottomBarMenu bottomBarMenu, BottomBarMenu bottomBarMenu2, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("menu_change", new ALambdaS49S1300000_17(creationData, bottomBarMenu, bottomBarMenu2, str, 3));
    }
}
