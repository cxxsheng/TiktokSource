package com.ss.android.ugc.aweme.tools.infini.mob;

import X.C0GYL;
import X.C0SLO;
import X.C0T4C;
import X.C0T61;
import X.C0T70;
import X.C0TQB;
import X.C0TRM;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C425370GfM;
import X.C711530Roq;
import X.C725700SRx;
import X.InterfaceC744940T3x;
import Y.AConsumerS105S0100000_18;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS29S0500000_17;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEditPageMobKt {
    public static final void LIZIZ(InterfaceC744940T3x model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_voice_modify", new ALambdaS901S0100000_17(model, 496));
    }

    public static final void LIZLLL(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("edit_music", new ALambdaS900S0100000_16(model, 1068));
    }

    public static final void LJ(InterfaceC744940T3x model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_eraser_entrance", new ALambdaS901S0100000_17(model, 497));
    }

    public static final void LJFF(InterfaceC744940T3x model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_modify_entrance", new ALambdaS901S0100000_17(model, 498));
    }

    public static final void LJII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_edit_cancel", new ALambdaS901S0100000_17(creationData, 499));
    }

    public static final void LJIIJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("tool_performance_edit_page_preload_music_list", new ALambdaS901S0100000_17(creationData, LivePhotoEditExperiments.DEFAULT));
    }

    public static final String LIZ(CreationData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (ArraysKt___ArraysKt.contains(new String[]{"comment_album_panel", "comment_publish_card", "comment_picture"}, model.getEditReportModel().getEnterFrom())) {
            return model.getEditReportModel().getEnterFrom();
        }
        if (BaseShortVideoContext.isIsFromStrongGuideBubble()) {
            return "fast_shoot_bubble_show";
        }
        return "video_edit_page";
    }

    public static final void LIZJ(InterfaceC744940T3x model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_quality_improve", new ALambdaS88S0110000_18(model, z, 30));
    }

    public static final void LJIIIIZZ(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_edit_save", new ALambdaS142S1100000_17(creationData, str, 45));
    }

    public static final void LJIIJ(InfiniEditPageScene infiniEditPageScene, CreationData creationData, Intent intent) {
        Intrinsics.checkNotNullParameter(infiniEditPageScene, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Observable.just(creationData).observeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS29S0500000_17(C2268221DjV.LIZ().LJIIZILJ(), infiniEditPageScene, C2268221DjV.LIZ().LJJIIJ(), creationData, intent, 0), 67), new AConsumerS105S0100000_18((Function1) new ALambdaS900S0100000_16(infiniEditPageScene, 1069), 67));
    }

    public static final void LJIIIZ(InterfaceC744940T3x model, String toolType, final EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(toolType, "toolType");
        if (model.ap()) {
            if (eventMapBuilder == null) {
                eventMapBuilder = EventMapBuilder.newBuilder();
            }
            Intrinsics.checkNotNull(eventMapBuilder);
            Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
            if (model.ap()) {
                Map<String, Object> logParams = model.getEditReportModel().getLogParams();
                if (logParams != null) {
                    for (Map.Entry<String, Object> entry : logParams.entrySet()) {
                        eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                eventMapBuilder.appendParam("enter_from", model.getEditReportModel().getEnterFrom());
                eventMapBuilder.appendParam("enter_method", model.getEditReportModel().getEnterMethod());
                eventMapBuilder.appendParam("comment_enter_from", model.getEditReportModel().getCommentEnterFrom());
                eventMapBuilder.appendParam("comment_enter_method", model.getEditReportModel().getCommentEnterMethod());
                MobUtilsKt.LJJIJIL(eventMapBuilder, model.sr());
            }
            eventMapBuilder.appendParam("tool_type", toolType);
            CreativeMonitorExperiment.LJII("edit_tool_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt$mobEditToolClick$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder2) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder2;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(eventMapBuilder.builder());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void LJIIL(CreationData creationData, DraftSaveFrom draftSaveFrom, String str) {
        String strLJIIJJI;
        int i;
        String str2;
        String str3;
        boolean z;
        String str4;
        String imprPosition;
        Object creationMode;
        String str5;
        String str6;
        String str7;
        Map<String, String> map;
        AICreationEditModel aiCreationEditModel;
        String effectExtra;
        String str8;
        FlashMobInfoStruct flashMobInfoStruct;
        Map<String, String> map2;
        Map<String, String> coreTrackParams;
        Set<Map.Entry<String, String>> setEntrySet;
        BizData bizData;
        Map<String, String> coreTrackParams2;
        Set<Map.Entry<String, String>> setEntrySet2;
        CreationModel creationModel;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Integer numValueOf = null;
        InterfaceC744940T3x interfaceC744940T3xLJJJI = C2268221DjV.LIZ().LJJIIJ().LJJJI(null, creationData);
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3xLJJJI.LJJIIJZLJL();
        int iIntValue = tripleLJJIIJZLJL.getFirst().intValue();
        int iIntValue2 = tripleLJJIIJZLJL.getSecond().intValue();
        tripleLJJIIJZLJL.getThird().intValue();
        if (interfaceC744940T3xLJJJI.Mo() || (strLJIIJJI = interfaceC744940T3xLJJJI.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", interfaceC744940T3xLJJJI.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("draft_id", interfaceC744940T3xLJJJI.getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("content_source", interfaceC744940T3xLJJJI.getContentSource());
        eventMapBuilderNewBuilder.appendParam("content_type", interfaceC744940T3xLJJJI.getContentType());
        int i2 = iIntValue + iIntValue2;
        int i3 = 0;
        if (i2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", i);
        eventMapBuilderNewBuilder.appendParam("last_group_id", interfaceC744940T3xLJJJI.getEditContextModel().getLastGroupId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", interfaceC744940T3xLJJJI.getEditReportModel().getShootWay());
        if (draftSaveFrom == DraftSaveFrom.INFINI_CLICK_SAVE_IN_SHARE_PANEL) {
            str2 = "edit_share_btn";
        } else {
            str2 = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("prop_list", strLJIIJJI);
        eventMapBuilderNewBuilder.appendParam("ai_upload_entrance", interfaceC744940T3xLJJJI.Mk());
        Map<String, String> mapXo = interfaceC744940T3xLJJJI.xo();
        if (mapXo == null || (str3 = mapXo.get("mv_request_id")) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_request_id", str3);
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "enter_method", interfaceC744940T3xLJJJI.getEditReportModel().getEnterMethod(), Intrinsics.areEqual(interfaceC744940T3xLJJJI.getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        String canvasBaseColorType = interfaceC744940T3xLJJJI.getEditReportModel().getCanvasBaseColorType();
        if (interfaceC744940T3xLJJJI.getEditReportModel().getCanvasBaseColorType() != null) {
            z = true;
        } else {
            z = false;
        }
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "color_type", canvasBaseColorType, z);
        eventMapBuilderNewBuilder.appendParam("tab_name", interfaceC744940T3xLJJJI.getTabName());
        C0GYL c0gyl = DraftSaveFrom.Companion;
        int uniqueCode = draftSaveFrom.getUniqueCode();
        c0gyl.getClass();
        eventMapBuilderNewBuilder.appendParam("save_draft_method", C0GYL.LIZ(uniqueCode));
        interfaceC744940T3xLJJJI.am(eventMapBuilderNewBuilder);
        if (Intrinsics.areEqual("prop_card", interfaceC744940T3xLJJJI.getEditReportModel().getShootWay())) {
            eventMapBuilderNewBuilder.appendParam("prop_selected_from", "prop_card");
            eventMapBuilderNewBuilder.appendParam("shoot_entrance", "prop_card");
            eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3xLJJJI.getEditReportModel().getPropListId());
        }
        C0T4C.LJ(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        if (interfaceC744940T3xLJJJI.LJJIFFI().isPropPageMusic() && !TextUtils.isEmpty(interfaceC744940T3xLJJJI.Cl())) {
            eventMapBuilderNewBuilder.appendParam("is_prop_page_music", 1);
        }
        eventMapBuilderNewBuilder.appendParam("is_same_music", interfaceC744940T3xLJJJI.jn());
        eventMapBuilderNewBuilder.appendParam("diy_type_list", interfaceC744940T3xLJJJI.uo());
        eventMapBuilderNewBuilder.appendParam("customized_prop_list", interfaceC744940T3xLJJJI.jr());
        eventMapBuilderNewBuilder.appendParam("is_default_prop", interfaceC744940T3xLJJJI.Yq());
        eventMapBuilderNewBuilder.appendParam("from_prop_id", interfaceC744940T3xLJJJI.Kl());
        boolean zAreEqual = Intrinsics.areEqual(interfaceC744940T3xLJJJI.xp(), "music_detail");
        String str9 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_music_template", str4);
        MobUtilsKt.LJIIIIZZ(interfaceC744940T3xLJJJI.Dl(), interfaceC744940T3xLJJJI.getEditReportModel().getShootWay(), eventMapBuilderNewBuilder);
        C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        eventMapBuilderNewBuilder.appendParam("pic_cnt", mediaCount.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("video_cnt", mediaCount.LIZ);
        StickerInfo stickerInfoZi = interfaceC744940T3xLJJJI.zi();
        if (stickerInfoZi == null || (imprPosition = stickerInfoZi.getImprPosition()) == null) {
            imprPosition = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_impr_position", imprPosition);
        String strQk = interfaceC744940T3xLJJJI.qk();
        if (strQk == null) {
            strQk = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_type", strQk);
        if (OpenNewBrush.LIZ()) {
            eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3xLJJJI.Pb() ? 1 : 0);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3xLJJJI.getEditReportModel().isPainted());
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", interfaceC744940T3xLJJJI.getTabName());
        C0T4C.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        MobUtilsKt.LJJIIJZLJL(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        eventMapBuilderNewBuilder.appendParam("music_id", interfaceC744940T3xLJJJI.Nn());
        eventMapBuilderNewBuilder.appendParam("is_minimalism", interfaceC744940T3xLJJJI.Mi() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", interfaceC744940T3xLJJJI.Le());
        eventMapBuilderNewBuilder.appendParam("is_multi_content", interfaceC744940T3xLJJJI.LIZ());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", interfaceC744940T3xLJJJI.getEditReportModel().getShootEnterFrom());
        C0TRM.LJIILL(interfaceC744940T3xLJJJI.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        C0TRM.LJIILJJIL(interfaceC744940T3xLJJJI.getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : interfaceC744940T3xLJJJI.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        SlideImageTemplateModel slideImageTemplateModelCr = interfaceC744940T3xLJJJI.cr();
        if (slideImageTemplateModelCr != null) {
            eventMapBuilderNewBuilder.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
        }
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("panel_type", str);
        EditReportModel editReportModel = interfaceC744940T3xLJJJI.getEditReportModel();
        if (editReportModel == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
        MobUtilsKt.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI.rl());
        MobUtilsKt.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        MobUtilsKt.LJI(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        Creation creationSr = interfaceC744940T3xLJJJI.sr();
        if (creationSr != null && (bizData = creationSr.getBizData()) != null && (coreTrackParams2 = bizData.getCoreTrackParams()) != null && (setEntrySet2 = coreTrackParams2.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        EditReportModel editReportModel2 = interfaceC744940T3xLJJJI.getEditReportModel();
        if (editReportModel2 != null && (coreTrackParams = editReportModel2.getCoreTrackParams()) != null && (setEntrySet = coreTrackParams.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it2.next();
                eventMapBuilderNewBuilder.appendParam((String) entry3.getKey(), (String) entry3.getValue());
            }
        }
        Map<String, Map<String, String>> presetTrackParamsForEvents = interfaceC744940T3xLJJJI.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map2 = presetTrackParamsForEvents.get("save_draft")) != null) {
            for (Map.Entry<String, String> entry4 : map2.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry4.getKey(), entry4.getValue());
            }
        }
        if (!interfaceC744940T3xLJJJI.Ki()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_have_recommend_picture", str5);
        InteractStickerStruct flashMobStruct = interfaceC744940T3xLJJJI.getEditReportModel().getFlashMobStruct();
        if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null) {
            MobUtilsKt.LJIJJLI(eventMapBuilderNewBuilder, flashMobInfoStruct);
        }
        eventMapBuilderNewBuilder.appendParam("lv_previous", interfaceC744940T3xLJJJI.Mn());
        eventMapBuilderNewBuilder.appendParam("prop_type", interfaceC744940T3xLJJJI.pr());
        if (interfaceC744940T3xLJJJI.zr().length() > 0) {
            eventMapBuilderNewBuilder.appendParam("edit_prop_list", interfaceC744940T3xLJJJI.zr());
            if (!interfaceC744940T3xLJJJI.yl(interfaceC744940T3xLJJJI.zr())) {
                str8 = "0";
            } else {
                str8 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_self_sufficient", str8);
        }
        eventMapBuilderNewBuilder.appendParam(ChargeContentModelExtKt.getChargeMobParam(interfaceC744940T3xLJJJI.getPublishModel().getChargeInfo()));
        if (!interfaceC744940T3xLJJJI.getEditReportModel().getRealFromDraft()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_draft", str6);
        interfaceC744940T3xLJJJI.im(eventMapBuilderNewBuilder);
        if (interfaceC744940T3xLJJJI.lm()) {
            eventMapBuilderNewBuilder.appendParam("from_old_image_draft", 1);
        }
        eventMapBuilderNewBuilder.appendParam("music_selected_from", interfaceC744940T3xLJJJI.Mq());
        AVMusic music = interfaceC744940T3xLJJJI.getMusic();
        if (music != null) {
            numValueOf = Integer.valueOf(music.getPresenterDuration());
        }
        eventMapBuilderNewBuilder.appendParam("music_duration", numValueOf);
        eventMapBuilderNewBuilder.appendParam("music_edited_from", interfaceC744940T3xLJJJI.LJJIFFI().getEditMusicFrom());
        if (!interfaceC744940T3xLJJJI.pj()) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_time_set", str7);
        eventMapBuilderNewBuilder.appendParam("time_sticker_cnt", interfaceC744940T3xLJJJI.zo());
        eventMapBuilderNewBuilder.appendParam("time_text_sticker_cnt", interfaceC744940T3xLJJJI.ql());
        EditOriginTextModel editOriginTextModelPn = interfaceC744940T3xLJJJI.Pn();
        if (editOriginTextModelPn == null || !Intrinsics.areEqual(editOriginTextModelPn.isAiText(), Boolean.TRUE)) {
            str9 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_text_to_photo", str9);
        eventMapBuilderNewBuilder.appendParam("is_sticker_aigc", interfaceC744940T3xLJJJI.dj() ? 1 : 0);
        C425370GfM.LIZ(eventMapBuilderNewBuilder, CreativeBizCoreMobEventName.SAVE_DRAFT, interfaceC744940T3xLJJJI);
        if (interfaceC744940T3xLJJJI.isFromNotesWithoutSkip()) {
            NoteMobUtils.LIZJ(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = interfaceC744940T3xLJJJI.rl();
        if (editPageSlideEffectMobModelRl != null && (aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel()) != null && (effectExtra = aiCreationEditModel.getEffectExtra()) != null) {
            eventMapBuilderNewBuilder.appendParam("effect_extra", effectExtra);
        }
        eventMapBuilderNewBuilder.appendParam("is_edit_adjustment", interfaceC744940T3xLJJJI.nm() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_advanced_edit", interfaceC744940T3xLJJJI.Vq().isAdvancedEdit() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam(C0SLO.LIZ(interfaceC744940T3xLJJJI.Vq()));
        C0T4C.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        int iAp = interfaceC744940T3xLJJJI.Ap();
        eventMapBuilderNewBuilder.appendParam("emoji_sticker_cnt", iAp);
        if (iAp > 0) {
            i3 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("is_emoji_sticker", i3);
        String strWl = interfaceC744940T3xLJJJI.wl();
        if (!TextUtils.isEmpty(strWl)) {
            eventMapBuilderNewBuilder.appendParam("eraser_used_type", strWl);
        }
        BeautifySegmentInfo beautifySegmentInfoDr = interfaceC744940T3xLJJJI.Dr();
        if (beautifySegmentInfoDr != null) {
            eventMapBuilderNewBuilder.appendParam(beautifySegmentInfoDr.getBeautyParams());
        }
        EditBeautifySegmentInfo editBeautifySegmentInfoXr = interfaceC744940T3xLJJJI.Xr();
        if (editBeautifySegmentInfoXr != null) {
            eventMapBuilderNewBuilder.appendParam(editBeautifySegmentInfoXr.getBeautyParams());
        }
        Map<String, Map<String, String>> presetTrackParamsForEvents2 = interfaceC744940T3xLJJJI.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents2 != null && (map = presetTrackParamsForEvents2.get("save_draft")) != null) {
            for (Map.Entry<String, String> entry5 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry5.getKey(), entry5.getValue());
            }
        }
        String strMj = interfaceC744940T3xLJJJI.Mj();
        if (strMj != null) {
            eventMapBuilderNewBuilder.appendParam("live_content_status", strMj);
        }
        MobUtilsKt.LJFF(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        MobUtilsKt.LJJ(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        eventMapBuilderNewBuilder.appendParam("sound_effect_cnt", interfaceC744940T3xLJJJI.ms());
        eventMapBuilderNewBuilder.appendParam("audio_cnt", interfaceC744940T3xLJJJI.hq());
        C725700SRx.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3xLJJJI);
        CreativeMonitorExperiment.LJFF("save_draft", C0T61.LJFF(interfaceC744940T3xLJJJI), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt$mobSaveDraft$12
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        if (!interfaceC744940T3xLJJJI.LJIJ() && draftSaveFrom != DraftSaveFrom.AI_CREATION_QUEUE) {
            C0TQB.LIZIZ(interfaceC744940T3xLJJJI, "save_draft");
        }
    }

    public static void LJI(final CreationData creationData, final String modMethod, boolean z, String str, boolean z2, int i) {
        final boolean z3 = z2;
        final String str2 = str;
        final boolean z4 = z;
        if ((i & 4) != 0) {
            z4 = false;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(modMethod, "modMethod");
        CreativeMonitorExperiment.LJII("click_auto_subtitle", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt$mobClickSubtitle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String mid;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
                String strLIZ = str2;
                if (strLIZ == null) {
                    strLIZ = InfiniEditPageMobKt.LIZ(creationData);
                }
                creativeMobEvent.appendParam("enter_from", strLIZ);
                creativeMobEvent.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("enter_method", modMethod);
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
                creativeMobEvent.appendParam("is_multi_content", mediaCount.LIZIZ() ? 1 : 0);
                Music music = creationData.getEditorData().getAudioData().getMusicModel().getMusic();
                if (music != null) {
                    mid = music.getMid();
                } else {
                    mid = null;
                }
                creativeMobEvent.appendParam("music_id", mid);
                creativeMobEvent.appendParam("music_selected_from", creationData.getEditorData().getAudioData().getMusicModel().getMusicSelectedFrom());
                creativeMobEvent.appendParam("is_from_music_entrance", z4 ? 1 : 0);
                creativeMobEvent.appendParam("mix_type", CreationReviewerExtKt.LJJLIIIJJI(creationData));
                creativeMobEvent.appendParam("is_draft", ObjectExtKt.toInt(creationData.fromDraft()));
                creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
                creativeMobEvent.appendParam("is_reedit", z3 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }
}
