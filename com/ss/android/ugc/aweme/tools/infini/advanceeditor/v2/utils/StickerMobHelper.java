package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils;

import X.AbstractC725200SPz;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.ALambdaS12S1210000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS99S1200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(BaseSticker baseSticker) {
        if (ADVEditorExtKt.LJFF(baseSticker)) {
            return "subtitle";
        }
        if (ADVEditorExtKt.LIZLLL(baseSticker)) {
            return "prop";
        }
        return "text";
    }

    public static void LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("apply_section", new ALambdaS901S0100000_17(creationData, 397));
    }

    public static void LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("apply_video", new ALambdaS901S0100000_17(creationData, 398));
    }

    public static void LJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_text_button", new ALambdaS901S0100000_17(creationData, 399));
    }

    public static void LJII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_style_entrance", new ALambdaS901S0100000_17(creationData, 400));
    }

    public static void LJFF(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_prop_button", new ALambdaS87S0110000_17(creationData, z, 13));
    }

    public static void LJIIIIZZ(CreationData creationData, BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        CreativeMonitorExperiment.LJII("drag_canvas", new ALambdaS490S0200000_17(creationData, sticker, 133));
    }

    public static void LJIIIZ(CreationData creationData, BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        CreativeMonitorExperiment.LJII("rotate_materials", new ALambdaS490S0200000_17(creationData, sticker, 134));
    }

    public static void LJIIJ(CreationData creationData, BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("apply_video", new ALambdaS490S0200000_17(creationData, baseSticker, 135));
    }

    public static void LJIIJJI(CreationData creationData, BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("apply_section", new ALambdaS490S0200000_17(creationData, baseSticker, 136));
    }

    public static void LJIILL(CreationData creationData, BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("change_for", new ALambdaS490S0200000_17(creationData, baseSticker, 137));
    }

    public static void LJIILLIIL(CreationData creationData, AbstractC725200SPz enterMethod) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_batch_edit", new ALambdaS490S0200000_17(creationData, enterMethod, 138));
    }

    public static void LIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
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

    public static void LJIIL(CreationData creationData, String enterMethod, BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_copy", new ALambdaS99S1200000_17(creationData, enterMethod, baseSticker, 3));
    }

    public static void LJIILIIL(CreationData creationData, String enterMethod, BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_delete", new ALambdaS99S1200000_17(creationData, enterMethod, baseSticker, 4));
    }

    public static void LJIILJJIL(CreationData creationData, String enterMethod, BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_flip", new ALambdaS99S1200000_17(creationData, enterMethod, baseSticker, 5));
    }

    public static void LIZJ(CreationData creationData, BaseSticker sticker, String scaleType, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        CreativeMonitorExperiment.LJII("adjust_canvas", new ALambdaS12S1210000_17(creationData, sticker, scaleType, z, 3));
    }
}
