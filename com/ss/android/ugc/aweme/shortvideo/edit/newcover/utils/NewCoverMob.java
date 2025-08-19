package com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils;

import X.AbstractC1371610lgi;
import X.AbstractC714320RtL;
import X.C0T70;
import X.C1371680lgp;
import X.C714210RtA;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NewCoverLayerMobParams;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S3100000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS1S1110200_17;
import kotlin.jvm.internal.ALambdaS24S2000000_17;
import kotlin.jvm.internal.ALambdaS2S1311000_18;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS3S2110000_17;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS5S2100100_18;
import kotlin.jvm.internal.ALambdaS6S2101000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NewCoverMob {
    public static final /* synthetic */ int LJ = 0;
    public final ICoverEditData LIZ;
    public final long LIZIZ;
    public final Map<String, C714210RtA> LIZJ;
    public String LIZLLL;

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public NewCoverMob() {
        this(null);
    }

    public final void LJIIIIZZ() {
        CreativeMonitorExperiment.LJII("cancel_cover_edit", new ALambdaS901S0100000_17(this, 141));
    }

    public final void LJIIIZ() {
        CreativeMonitorExperiment.LJII("click_cover_replace_editor", new ALambdaS901S0100000_17(this, 142));
    }

    public final void LJIIJ() {
        CreativeMonitorExperiment.LJII("click_cover_upload_entrance", new ALambdaS901S0100000_17(this, 143));
    }

    public final void LJIIL() {
        CreativeMonitorExperiment.LJII("cover_click", new ALambdaS901S0100000_17(this, 144));
    }

    public final void LJIIZILJ() {
        CreativeMonitorExperiment.LJII("cover_upload_click", new ALambdaS901S0100000_17(this, 145));
    }

    public final void LJIJJ() {
        CreativeMonitorExperiment.LJII("prf_page_load", new ALambdaS901S0100000_17(this, 146));
    }

    public final void LJJI() {
        CreativeMonitorExperiment.LJII("prf_page_load", new ALambdaS901S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    public final void LJJIFFI() {
        CreativeMonitorExperiment.LJII("cover_preview_click", new ALambdaS901S0100000_17(this, 148));
    }

    public final void LJJIII() {
        CreativeMonitorExperiment.LJII("cover_edit_recall", new ALambdaS901S0100000_17(this, 149));
    }

    public final void LJJIJIIJIL() {
        CreativeMonitorExperiment.LJII("cover_guide_click", new ALambdaS901S0100000_17(this, 150));
    }

    public final void LJJIJIL() {
        CreativeMonitorExperiment.LJII("drag_cover", new ALambdaS901S0100000_17(this, 151));
    }

    public final EventMapBuilder LIZIZ() {
        String creationId;
        String shootWay;
        String contentSource;
        String contentType;
        String photoSource;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        EditContextModel editContextModel;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ICoverEditData iCoverEditData = this.LIZ;
        Integer numValueOf = null;
        if (iCoverEditData != null && (editContextModel = iCoverEditData.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
        ICoverEditData iCoverEditData2 = this.LIZ;
        if (iCoverEditData2 != null && (editReportModel4 = iCoverEditData2.getEditReportModel()) != null) {
            shootWay = editReportModel4.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        ICoverEditData iCoverEditData3 = this.LIZ;
        if (iCoverEditData3 != null && (editReportModel3 = iCoverEditData3.getEditReportModel()) != null) {
            contentSource = editReportModel3.getContentSource();
        } else {
            contentSource = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_source", contentSource);
        ICoverEditData iCoverEditData4 = this.LIZ;
        if (iCoverEditData4 != null && (editReportModel2 = iCoverEditData4.getEditReportModel()) != null) {
            contentType = editReportModel2.getContentType();
        } else {
            contentType = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_type", contentType);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        ICoverEditData iCoverEditData5 = this.LIZ;
        if (iCoverEditData5 == null || (editReportModel = iCoverEditData5.getEditReportModel()) == null || (photoSource = editReportModel.getPhotoSource()) == null) {
            photoSource = "";
        }
        eventMapBuilderNewBuilder.appendParam("photo_source", photoSource);
        ICoverEditData iCoverEditData6 = this.LIZ;
        if (iCoverEditData6 != null) {
            numValueOf = Integer.valueOf(iCoverEditData6.getInMultiContent());
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", numValueOf);
        return eventMapBuilderNewBuilder;
    }

    public final void LJII(boolean z) {
        CreativeMonitorExperiment.LJII("ai_cover_selection_button_click", new ALambdaS87S0110000_17(this, z, 4));
    }

    public final void LJJIJ(String str) {
        CreativeMonitorExperiment.LJII("select_text_template", new ALambdaS142S1100000_17(this, str, 20));
    }

    public NewCoverMob(ICoverEditData iCoverEditData) {
        this.LIZ = iCoverEditData;
        this.LIZIZ = System.currentTimeMillis();
        this.LIZJ = new LinkedHashMap();
    }

    public static void LIZLLL(final String extra) {
        final String str = "old_publish";
        Intrinsics.checkNotNullParameter(extra, "extra");
        CreativeMonitorExperiment.LJII("new_cover_abnormal", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob$mobAbnormalScenario$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
                creativeMobEvent.appendParam(MiPushMessage.KEY_EXTRA, extra);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJ(String coverTemplateID) {
        Intrinsics.checkNotNullParameter(coverTemplateID, "coverTemplateID");
        CreativeMonitorExperiment.LJII("add_cover_sticker", new ALambdaS142S1100000_17(this, coverTemplateID, 18));
    }

    public final void LJI(AbstractC714320RtL layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        CreativeMonitorExperiment.LJII("add_cover_text", new ALambdaS490S0200000_17(this, layer, 74));
    }

    public final void LJIILIIL(String toStatus) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        CreativeMonitorExperiment.LJII("cover_cut_click", new ALambdaS142S1100000_17(this, toStatus, 19));
    }

    /* loaded from: classes11.dex */
    public static final class Companion {
        public static String LIZIZ(int i) {
            String str = String.format("%08x", Arrays.copyOf(new Object[]{Long.valueOf(4294967295L & i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public static void LIZ(long j, ImageTemplateScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            CreativeMonitorExperiment.LJII("img_tmpl_list_request_category", new ALambdaS46S0100100_18(j, scene, 3));
        }

        public static void LIZLLL(long j, ImageTemplateScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            CreativeMonitorExperiment.LJII("img_tmpl_list_request_pannel", new ALambdaS46S0100100_18(j, scene, 4));
        }

        public static void LJ(long j, ImageTemplateScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            CreativeMonitorExperiment.LJII("img_tmpl_list_show", new ALambdaS46S0100100_18(j, scene, 5));
        }

        public static void LIZJ(String imgTemplateId, long j, PreviewApiComponent.ExecuteTemplateResult result) {
            Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
            Intrinsics.checkNotNullParameter(result, "result");
            CreativeMonitorExperiment.LJII("img_tmpl_apply", new ALambdaS5S2100100_18("video_post_page", imgTemplateId, j, result, 1));
        }
    }

    public final void LJIIJJI(AbstractC714320RtL layer) {
        String str;
        Intrinsics.checkNotNullParameter(layer, "layer");
        C714210RtA c714210RtA = (C714210RtA) ((LinkedHashMap) this.LIZJ).get(layer.LIZ);
        if (c714210RtA != null) {
            str = c714210RtA.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, layer.LIZLLL())) {
            return;
        }
        CreativeMonitorExperiment.LJII("complete_cover_text", new ALambdaS490S0200000_17(this, layer, 75));
    }

    public final void LJIJ(AbstractC1371610lgi abstractC1371610lgi) {
        String str;
        if (abstractC1371610lgi == null) {
            return;
        }
        final EventMapBuilder eventMapBuilderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderLIZIZ, "createBaseParams(...)");
        if (abstractC1371610lgi instanceof AbstractC714320RtL) {
            AbstractC714320RtL abstractC714320RtL = (AbstractC714320RtL) abstractC1371610lgi;
            eventMapBuilderLIZIZ.appendParam(MiPushMessage.KEY_TITLE, abstractC714320RtL.LIZLLL());
            LIZ(abstractC714320RtL, eventMapBuilderLIZIZ);
            str = "delete_cover_text";
        } else {
            if (abstractC1371610lgi instanceof C1371680lgp) {
                eventMapBuilderLIZIZ.appendParam("cover_template_id", ((C1371680lgp) abstractC1371610lgi).LJII);
            }
            str = "delete_cover_sticker";
        }
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob$mobDeleteElement$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIJI(AbstractC1371610lgi abstractC1371610lgi) {
        String str;
        final EventMapBuilder eventMapBuilderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderLIZIZ, "createBaseParams(...)");
        if (abstractC1371610lgi instanceof AbstractC714320RtL) {
            AbstractC714320RtL abstractC714320RtL = (AbstractC714320RtL) abstractC1371610lgi;
            eventMapBuilderLIZIZ.appendParam("title_source", abstractC714320RtL.LJII);
            LIZ(abstractC714320RtL, eventMapBuilderLIZIZ);
            str = "edit_cover_text";
        } else {
            if (abstractC1371610lgi instanceof C1371680lgp) {
                eventMapBuilderLIZIZ.appendParam("cover_template_id", ((C1371680lgp) abstractC1371610lgi).LJII);
            }
            str = "edit_cover_sticker";
        }
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob$mobEditElement$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(AbstractC714320RtL abstractC714320RtL, EventMapBuilder eventMapBuilder) {
        C0T70.LIZIZ(eventMapBuilder, "text_template_id", abstractC714320RtL.LJIIIZ, Intrinsics.areEqual(abstractC714320RtL.LJII, "text_template"));
        C0T70.LIZIZ(eventMapBuilder, "cover_template_id", abstractC714320RtL.LJIIIIZZ, Intrinsics.areEqual(abstractC714320RtL.LJII, "cover_template"));
    }

    public static void LJIILL(String clickArea, String textContent) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        CreativeMonitorExperiment.LJII("cover_recommend_text_click", new ALambdaS24S2000000_17(clickArea, textContent, 1));
    }

    public final void LJFF(String title, String coverTemplateID) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverTemplateID, "coverTemplateID");
        CreativeMonitorExperiment.LJII("add_cover_text", new ALambdaS38S2100000_17(this, title, coverTemplateID, 4));
    }

    public final void LJIL(String tabName, String enterTabType) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabType, "enterTabType");
        CreativeMonitorExperiment.LJII("enter_cover_template_tab", new ALambdaS38S2100000_17(this, tabName, enterTabType, 5));
    }

    public final void LJJ(String tabName, String enterTabType) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabType, "enterTabType");
        CreativeMonitorExperiment.LJII("enter_cover_text_template_tab", new ALambdaS38S2100000_17(this, tabName, enterTabType, 6));
    }

    public static void LJJIIJZLJL(final Integer num, final String enterFrom, final boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("save_video_cover_edit_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob$mobSaveVideoCoverEditResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("is_success", Boolean.valueOf(z));
                creativeMobEvent.appendParam("type", num);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIILJJIL(String source, String action, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(action, "action");
        CreativeMonitorExperiment.LJII("drag_or_zoom_cover_picture", new ALambdaS3S2110000_17(action, z, this, source, 4));
    }

    public final void LJIILLIIL(final long j, final String tabName, final String enterTabType) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterTabType, "enterTabType");
        CreativeMonitorExperiment.LJII("cover_template_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob$mobCoverTemplateShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZIZ = this.this$0.LIZIZ();
                eventMapBuilderLIZIZ.appendParam("tab_name", tabName);
                eventMapBuilderLIZIZ.appendParam("enter_tab_type", enterTabType);
                eventMapBuilderLIZIZ.appendParam("template_id", j);
                creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJJII(int i, String recommendOverLapList, String picLocations) {
        Intrinsics.checkNotNullParameter(recommendOverLapList, "recommendOverLapList");
        Intrinsics.checkNotNullParameter(picLocations, "picLocations");
        CreativeMonitorExperiment.LJII("recommend_pic_show", new ALambdaS6S2101000_17(this, i, recommendOverLapList, picLocations, 1));
    }

    public final void LJJIIZ(String templateID, String tabName, boolean z) {
        Intrinsics.checkNotNullParameter(templateID, "templateID");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("select_cover_template", new ALambdaS3S2110000_17(this, templateID, tabName, z, 5));
    }

    public final void LJJIIZI(String effectId, String title, String tabName) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("select_cover_text_template", new ALambdaS11S3100000_17(this, effectId, title, tabName, 1));
    }

    public final void LJJIIJ(NewCoverLayerMobParams newCoverLayerMobParams, boolean z, String enterFrom, CoverEventInfo coverEventInfo) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("save_cover_edit", new ALambdaS2S1311000_18(this, newCoverLayerMobParams, z, Intrinsics.areEqual(enterFrom, "personal_homepage") ? 1 : 0, enterFrom, coverEventInfo, 0));
    }

    public final void LJJIJIIJI(long j, long j2, String effectId, boolean z) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        CreativeMonitorExperiment.LJII("video_cover_sticker_time", new ALambdaS1S1110200_17(this, effectId, j, j2, z, 1));
    }

    public final void LJIJJLI(final String str, final String enterFrom, final String itemId, final int i, final CoverEventInfo coverEventInfo) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        CreativeMonitorExperiment.LJII("enter_cover_edit_tab", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob$mobEnterCoverEditTab$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZIZ = this.this$0.LIZIZ();
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                eventMapBuilderLIZIZ.appendParam("tab_name", str2);
                eventMapBuilderLIZIZ.appendParam("enter_from", enterFrom);
                eventMapBuilderLIZIZ.appendParam("is_from_after_pub_detect", i);
                eventMapBuilderLIZIZ.appendParam("item_id", itemId);
                CoverEventInfo coverEventInfo2 = coverEventInfo;
                if (coverEventInfo2 != null) {
                    eventMapBuilderLIZIZ.appendParam("detect_result", coverEventInfo2.getDetectResult());
                    eventMapBuilderLIZIZ.appendParam("low_quality_num", coverEventInfo2.getLowQualityNum());
                    eventMapBuilderLIZIZ.appendParam("low_quality_detail", coverEventInfo2.getLowQualityDetail());
                }
                creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
