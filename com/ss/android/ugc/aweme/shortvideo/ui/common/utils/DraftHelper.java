package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GYL;
import X.C0SLO;
import X.C0T4C;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0T5Y;
import X.C0T61;
import X.C0T70;
import X.C0TEN;
import X.C0TH7;
import X.C0TQB;
import X.C0TRM;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C416000GCt;
import X.C425370GfM;
import X.C426320Ggt;
import X.C718210Rzc;
import X.C725700SRx;
import X.InterfaceC744940T3x;
import X.InterfaceC746230T8w;
import X.InterfaceC748370THc;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.core.DraftScope;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.VideoTransNoteModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class DraftHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ObjectContainer diContainer, DraftAndPublishApi.SaveDraftFrom from) {
        int i;
        int i2;
        String imprPosition;
        String content;
        JSONArray jSONArrayNames;
        int i3;
        Object creationMode;
        String strBn;
        Map<String, String> map;
        AICreationEditModel aiCreationEditModel;
        String effectExtra;
        Map<String, String> map2;
        Map<String, String> coreTrackParams;
        Set<Map.Entry<String, String>> setEntrySet;
        BizData bizData;
        Map<String, String> coreTrackParams2;
        Set<Map.Entry<String, String>> setEntrySet2;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(from, "from");
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        InterfaceC746230T8w interfaceC746230T8w = (InterfaceC746230T8w) diContainer.LJIILIIL(null, InterfaceC746230T8w.class);
        InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) diContainer.LJIILIIL(null, InterfaceC748370THc.class);
        PublishData publishData = ((PublishPageParams) objLJII).a;
        InterfaceC744940T3x interfaceC744940T3xLIZJ = C0TEN.LIZJ(publishData);
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3xLIZJ.LJJIIJZLJL();
        int iIntValue = tripleLJJIIJZLJL.getFirst().intValue();
        int iIntValue2 = tripleLJJIIJZLJL.getSecond().intValue();
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", interfaceC744940T3xLIZJ.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", interfaceC744940T3xLIZJ.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", interfaceC744940T3xLIZJ.getEditReportModel().getDraftId());
        boolean zFp = interfaceC744940T3xLIZJ.Fp();
        String str = ProfileManager.VERSION;
        eventMapBuilderNewBuilder.appendParam("is_subtitle", zFp ? ProfileManager.VERSION : "0");
        eventMapBuilderNewBuilder.appendParam("task_id", PublishMob.LJJIJIIJIL(C718210Rzc.LIZ(publishData)));
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("is_multi_content", interfaceC744940T3xLIZJ.LIZ());
        eventMapBuilderNewBuilder.appendParam("content_source", C0TH7.GV(C718210Rzc.LIZ(publishData)));
        eventMapBuilderNewBuilder.appendParam("content_type", C0T54.LIZLLL(publishData) ? "multi_photo" : publishData.getMobData().getContentType());
        eventMapBuilderNewBuilder.appendParam("last_group_id", C718210Rzc.LIZ(publishData).getEditContextModel().getLastGroupId());
        MainBusinessContext mainBusinessContextMo15if = interfaceC744940T3xLIZJ.mo15if();
        List<TextExtraStruct> listQq = interfaceC744940T3xLIZJ.Qq();
        if (listQq != null && (!(listQq instanceof Collection) || !listQq.isEmpty())) {
            Iterator<T> it = listQq.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((TextExtraStruct) it.next()).getType() == 0 && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("at_prop_cnt", C0T5Y.LIZLLL(mainBusinessContextMo15if, i));
        MainBusinessContext mainBusinessContextMo15if2 = interfaceC744940T3xLIZJ.mo15if();
        List<TextExtraStruct> listQq2 = interfaceC744940T3xLIZJ.Qq();
        if (listQq2 != null && (!(listQq2 instanceof Collection) || !listQq2.isEmpty())) {
            Iterator<T> it2 = listQq2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((TextExtraStruct) it2.next()).getType() == 1 && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("tag_prop_cnt", C0T5Y.LIZ(mainBusinessContextMo15if2, i2));
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("shoot_way", interfaceC744940T3xLIZJ.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3xLIZJ.Mo() ? "" : interfaceC744940T3xLIZJ.LJIIJJI());
        C0T4C.LJ(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "save_draft_method", "video_post_page_button", from == DraftAndPublishApi.SaveDraftFrom.USER);
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "enter_method", interfaceC744940T3xLIZJ.getEditReportModel().getEnterMethod(), Intrinsics.areEqual(interfaceC744940T3xLIZJ.getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        eventMapBuilderNewBuilder.appendParam("dynamic_cnt", iIntValue);
        eventMapBuilderNewBuilder.appendParam("is_dynamic_content", iIntValue > 0 ? 1 : 0);
        C0T70.LIZ(1, eventMapBuilderNewBuilder, "is_infini", interfaceC744940T3xLIZJ.tk());
        eventMapBuilderNewBuilder.appendParam("publish_cnt", AVExternalServiceImpl.LIZ().publishService().getPublishTaskSize());
        StickerInfo stickerInfoZi = interfaceC744940T3xLIZJ.zi();
        if (stickerInfoZi == null || (imprPosition = stickerInfoZi.getImprPosition()) == null) {
            imprPosition = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_impr_position", imprPosition);
        String strQk = interfaceC744940T3xLIZJ.qk();
        if (strQk == null) {
            strQk = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_type", strQk);
        eventMapBuilderNewBuilder.appendParam("pic_cnt", iIntValue2);
        eventMapBuilderNewBuilder.appendParam("video_cnt", iIntValue);
        eventMapBuilderNewBuilder.appendParam("music_selected_from", interfaceC744940T3xLIZJ.Mq());
        C0GYL c0gyl = DraftSaveFrom.Companion;
        int uniqueCode = from.toDraftSaveFrom().getUniqueCode();
        c0gyl.getClass();
        eventMapBuilderNewBuilder.appendParam("save_draft_method", C0GYL.LIZ(uniqueCode));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        interfaceC744940T3xLIZJ.am(eventMapBuilderNewBuilder);
        MobUtilsKt.LJIIIIZZ(interfaceC744940T3xLIZJ.Dl(), interfaceC744940T3xLIZJ.getEditReportModel().getShootWay(), eventMapBuilderNewBuilder);
        interfaceC744940T3xLIZJ.uk(eventMapBuilderNewBuilder);
        if (interfaceC744940T3xLIZJ.zr().length() > 0) {
            eventMapBuilderNewBuilder.appendParam("edit_prop_list", interfaceC744940T3xLIZJ.zr());
            eventMapBuilderNewBuilder.appendParam("is_self_sufficient", interfaceC744940T3xLIZJ.yl(interfaceC744940T3xLIZJ.zr()) ? ProfileManager.VERSION : "0");
        }
        interfaceC744940T3xLIZJ.Gj();
        if (interfaceC744940T3xLIZJ.LJIJI() != null) {
            eventMapBuilderNewBuilder.appendParam("canvas_type", interfaceC744940T3xLIZJ.Gj());
            eventMapBuilderNewBuilder.appendParam("original_canvas_type", interfaceC744940T3xLIZJ.Iq());
        }
        if (!TextUtils.isEmpty(interfaceC744940T3xLIZJ.LJJIFFI().getSimilarMusicId()) && Intrinsics.areEqual(interfaceC744940T3xLIZJ.getMusicId(), interfaceC744940T3xLIZJ.LJJIFFI().getSimilarMusicId())) {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 0);
        }
        eventMapBuilderNewBuilder.appendParam("is_same_music", interfaceC744940T3xLIZJ.jn());
        Object searchParams = interfaceC744940T3xLIZJ.getEditReportModel().getSearchParams();
        if (searchParams != null) {
            eventMapBuilderNewBuilder.appendParam("search_params", searchParams);
        }
        if (interfaceC744940T3xLIZJ.LJJIFFI().isPropPageMusic() && !TextUtils.isEmpty(interfaceC744940T3xLIZJ.Cl())) {
            eventMapBuilderNewBuilder.appendParam("is_prop_page_music", 1);
        }
        C0TRM.LJIILLIIL(null, eventMapBuilderNewBuilder);
        C0TRM.LJIILJJIL(interfaceC744940T3xLIZJ.getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
        C0T4E businessType = publishData.getBusinessType();
        if (!(businessType instanceof C0T52)) {
            if (!(businessType instanceof C0T4G)) {
                if (businessType instanceof C0T53) {
                    publishData.getBusinessType().getClass();
                    eventMapBuilderNewBuilder.appendParam("photo_source", interfaceC744940T3xLIZJ.getEditReportModel().getPhotoSource());
                    eventMapBuilderNewBuilder.appendParam("is_multi_content", interfaceC744940T3xLIZJ.LIZ());
                    eventMapBuilderNewBuilder.appendParam("is_empty", Boolean.valueOf(interfaceC744940T3xLIZJ.Jl() <= 0));
                    eventMapBuilderNewBuilder.appendParam("is_music_template", "0");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                publishData.getBusinessType().getClass();
                if (interfaceC744940T3xLIZJ.Sm()) {
                    Map<String, String> mapXo = interfaceC744940T3xLIZJ.xo();
                    eventMapBuilderNewBuilder.appendParam("mv_request_id", mapXo != null ? mapXo.get("mv_request_id") : null);
                }
                if ((interfaceC744940T3xLIZJ.isMvThemeVideoType() || interfaceC744940T3xLIZJ.kf()) && interfaceC744940T3xLIZJ.dm() != null) {
                    MvMobData mvMobDataDm = interfaceC744940T3xLIZJ.dm();
                    if (!TextUtils.isEmpty(mvMobDataDm != null ? mvMobDataDm.getMvRequestId() : null)) {
                        MvMobData mvMobDataDm2 = interfaceC744940T3xLIZJ.dm();
                        eventMapBuilderNewBuilder.appendParam("mv_request_id", mvMobDataDm2 != null ? mvMobDataDm2.getMvRequestId() : null);
                    }
                }
                eventMapBuilderNewBuilder.appendParam("ai_upload_entrance", interfaceC744940T3xLIZJ.Mk());
                eventMapBuilderNewBuilder.appendParam("mv_id", interfaceC744940T3xLIZJ.bo());
                MvMobData mvMobDataDm3 = interfaceC744940T3xLIZJ.dm();
                if (mvMobDataDm3 != null) {
                    String mvSource = mvMobDataDm3.getMvSource();
                    if (mvSource == null) {
                        mvSource = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("mv_source", mvSource);
                    String videocutGroupId = mvMobDataDm3.getVideocutGroupId();
                    if (videocutGroupId == null) {
                        videocutGroupId = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("videocut_group_id", videocutGroupId);
                }
                if (interfaceC744940T3xLIZJ.El()) {
                    eventMapBuilderNewBuilder.appendParam("enter_from", interfaceC744940T3xLIZJ.getEditReportModel().getEnterFrom());
                    eventMapBuilderNewBuilder.appendParam("is_multi_content", interfaceC744940T3xLIZJ.Om().getMobMultiContent());
                }
                Anchor anchor = interfaceC744940T3xLIZJ.getCommerceModel().getAnchor();
                if (anchor != null && anchor.getType() == 13017 && (content = anchor.getContent()) != null) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(content).optJSONObject(MiPushMessage.KEY_CONTENT);
                        if (jSONObjectOptJSONObject != null && (jSONArrayNames = jSONObjectOptJSONObject.names()) != null && jSONArrayNames.length() > 0) {
                            int length = jSONArrayNames.length();
                            for (int i4 = 0; i4 < length; i4++) {
                                String string = JSONArrayProtectorUtils.getString(jSONArrayNames, i4);
                                eventMapBuilderNewBuilder.appendParam(string, jSONObjectOptJSONObject.get(string == null ? "" : string).toString());
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("business_type", "13017");
                        eventMapBuilderNewBuilder.appendParam("author_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
                        Result.m1866constructorimpl(eventMapBuilderNewBuilder);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.dra44", "apsinvisadrm", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                eventMapBuilderNewBuilder.appendParam("original_resolution", interfaceC744940T3xLIZJ.getOriginalResolution());
                if ("prop_card".equals(interfaceC744940T3xLIZJ.getEditReportModel().getShootWay())) {
                    eventMapBuilderNewBuilder.appendParam("shoot_entrance", "prop_card");
                    eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3xLIZJ.getEditReportModel().getPropListId());
                }
                eventMapBuilderNewBuilder.appendParam("diy_type_list", interfaceC744940T3xLIZJ.uo());
                eventMapBuilderNewBuilder.appendParam("customized_prop_list", interfaceC744940T3xLIZJ.jr());
                eventMapBuilderNewBuilder.appendParam("is_default_prop", interfaceC744940T3xLIZJ.Yq());
                if (!TextUtils.isEmpty(interfaceC744940T3xLIZJ.Cn())) {
                    eventMapBuilderNewBuilder.appendParam("prop_selected_from", interfaceC744940T3xLIZJ.Cn());
                }
                interfaceC744940T3xLIZJ.To(eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("is_music_template", Intrinsics.areEqual("music_detail", interfaceC744940T3xLIZJ.xp()) ? ProfileManager.VERSION : "0");
                C0T70.LIZIZ(eventMapBuilderNewBuilder, "color_type", interfaceC744940T3xLIZJ.getEditReportModel().getCanvasBaseColorType(), interfaceC744940T3xLIZJ.getEditReportModel().getCanvasBaseColorType() != null);
                if (OpenNewBrush.LIZ()) {
                    eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3xLIZJ.Pb() ? 1 : 0);
                } else {
                    eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3xLIZJ.getEditReportModel().isPainted());
                }
                interfaceC744940T3xLIZJ.im(eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("tab_name", interfaceC744940T3xLIZJ.getTabName());
                eventMapBuilderNewBuilder.appendParam(ChargeContentModelExtKt.getChargeMobParam(interfaceC744940T3xLIZJ.getPublishModel().getChargeInfo()));
                eventMapBuilderNewBuilder.appendParam("is_draft", interfaceC744940T3xLIZJ.getEditReportModel().getRealFromDraft() ? ProfileManager.VERSION : "0");
            }
        } else {
            publishData.getBusinessType().getClass();
            eventMapBuilderNewBuilder.appendParam("photo_source", interfaceC744940T3xLIZJ.getEditReportModel().getPhotoSource());
            eventMapBuilderNewBuilder.appendParam("is_multi_content", interfaceC744940T3xLIZJ.LIZ());
            eventMapBuilderNewBuilder.appendParam("is_empty", Boolean.valueOf(interfaceC744940T3xLIZJ.Jl() <= 0));
            eventMapBuilderNewBuilder.appendParam("is_music_template", "0");
        }
        C0T4C.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        MobUtilsKt.LJJIIJZLJL(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        eventMapBuilderNewBuilder.appendParam("music_id", interfaceC744940T3xLIZJ.Nn());
        SlideImageTemplateModel slideImageTemplateModelCr = interfaceC744940T3xLIZJ.cr();
        if (slideImageTemplateModelCr != null) {
            eventMapBuilderNewBuilder.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
        }
        MobUtilsKt.LJI(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        eventMapBuilderNewBuilder.appendParam("prop_type", interfaceC744940T3xLIZJ.pr());
        if (interfaceC744940T3xLIZJ.lm()) {
            i3 = 1;
            eventMapBuilderNewBuilder.appendParam("from_old_image_draft", 1);
        } else {
            i3 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("from_prop_id", interfaceC744940T3xLIZJ.Kl());
        eventMapBuilderNewBuilder.appendParam("prop_selected_from", interfaceC744940T3xLIZJ.Ll());
        eventMapBuilderNewBuilder.appendParam("is_default_prop", interfaceC744940T3xLIZJ.Yq());
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", interfaceC744940T3xLIZJ.Le());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", interfaceC744940T3xLIZJ.getEditReportModel().getShootEnterFrom());
        CreationModel creationModel = interfaceC744940T3xLIZJ.getEditReportModel().getCreationModel();
        if (creationModel == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
        MobUtilsKt.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ.rl());
        MobUtilsKt.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        eventMapBuilderNewBuilder.appendParam("lv_previous", interfaceC744940T3xLIZJ.Mn());
        C0TRM.LJIILL(interfaceC744940T3xLIZJ.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : interfaceC744940T3xLIZJ.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam(ChargeContentModelExtKt.getChargeMobParam(publishData.getPublishModel().getChargeInfo()));
        eventMapBuilderNewBuilder.appendParam("is_draft", interfaceC744940T3xLIZJ.getEditReportModel().getRealFromDraft() ? ProfileManager.VERSION : "0");
        AVMusic music = interfaceC744940T3xLIZJ.getMusic();
        eventMapBuilderNewBuilder.appendParam("music_duration", music != null ? Integer.valueOf(music.getPresenterDuration()) : null);
        eventMapBuilderNewBuilder.appendParam("music_edited_from", interfaceC744940T3xLIZJ.LJJIFFI().getEditMusicFrom());
        eventMapBuilderNewBuilder.appendParam("is_time_set", interfaceC744940T3xLIZJ.pj() ? ProfileManager.VERSION : "0");
        eventMapBuilderNewBuilder.appendParam("time_sticker_cnt", interfaceC744940T3xLIZJ.zo());
        eventMapBuilderNewBuilder.appendParam("time_text_sticker_cnt", interfaceC744940T3xLIZJ.ql());
        eventMapBuilderNewBuilder.appendParam(C0SLO.LIZ(interfaceC744940T3xLIZJ.Vq()));
        eventMapBuilderNewBuilder.appendParam("is_advanced_edit", interfaceC744940T3xLIZJ.Vq().isAdvancedEdit() ? 1 : 0);
        EditOriginTextModel editOriginTextModelPn = interfaceC744940T3xLIZJ.Pn();
        eventMapBuilderNewBuilder.appendParam("is_text_to_photo", (editOriginTextModelPn == null || !Intrinsics.areEqual(editOriginTextModelPn.isAiText(), Boolean.TRUE)) ? "0" : ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_sticker_aigc", interfaceC744940T3xLIZJ.dj() ? 1 : 0);
        VideoTransNoteModel videoTransNoteModel = interfaceC744940T3xLIZJ.getPublishModel().getVideoTransNoteModel();
        eventMapBuilderNewBuilder.appendParam("trans_pic_status", (videoTransNoteModel == null || !Intrinsics.areEqual(videoTransNoteModel.getPublishVideoTransNote(), Boolean.TRUE)) ? "off" : "on");
        if (interfaceC744940T3xLIZJ.isFromNotesWithoutSkip()) {
            NoteMobUtils.LIZJ(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        }
        eventMapBuilderNewBuilder.appendParam("is_edit_adjustment", interfaceC744940T3xLIZJ.nm() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_edit_pinch", interfaceC744940T3xLIZJ.fn() ? 1 : 0);
        int iAp = interfaceC744940T3xLIZJ.Ap();
        eventMapBuilderNewBuilder.appendParam("emoji_sticker_cnt", iAp);
        if (iAp <= 0) {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_emoji_sticker", i3);
        Creation creationSr = interfaceC744940T3xLIZJ.sr();
        if (creationSr != null && (bizData = creationSr.getBizData()) != null && (coreTrackParams2 = bizData.getCoreTrackParams()) != null && (setEntrySet2 = coreTrackParams2.entrySet()) != null) {
            Iterator<T> it3 = setEntrySet2.iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        C425370GfM.LIZ(eventMapBuilderNewBuilder, CreativeBizCoreMobEventName.SAVE_DRAFT, interfaceC744940T3xLIZJ);
        EditReportModel editReportModel = interfaceC744940T3xLIZJ.getEditReportModel();
        if (editReportModel != null && (coreTrackParams = editReportModel.getCoreTrackParams()) != null && (setEntrySet = coreTrackParams.entrySet()) != null) {
            Iterator<T> it4 = setEntrySet.iterator();
            while (it4.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it4.next();
                eventMapBuilderNewBuilder.appendParam((String) entry3.getKey(), (String) entry3.getValue());
            }
        }
        Map<String, Map<String, String>> presetTrackParamsForEvents = interfaceC744940T3xLIZJ.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map2 = presetTrackParamsForEvents.get("save_draft")) != null) {
            for (Map.Entry<String, String> entry4 : map2.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry4.getKey(), entry4.getValue());
            }
        }
        if (!interfaceC744940T3xLIZJ.Ki()) {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_have_recommend_picture", str);
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = interfaceC744940T3xLIZJ.rl();
        if (editPageSlideEffectMobModelRl != null && (aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel()) != null && (effectExtra = aiCreationEditModel.getEffectExtra()) != null) {
            eventMapBuilderNewBuilder.appendParam("effect_extra", effectExtra);
        }
        BeautifySegmentInfo beautifySegmentInfoDr = interfaceC744940T3xLIZJ.Dr();
        if (beautifySegmentInfoDr != null) {
            eventMapBuilderNewBuilder.appendParam(beautifySegmentInfoDr.getBeautyParams());
        }
        EditBeautifySegmentInfo editBeautifySegmentInfoXr = interfaceC744940T3xLIZJ.Xr();
        if (editBeautifySegmentInfoXr != null) {
            eventMapBuilderNewBuilder.appendParam(editBeautifySegmentInfoXr.getBeautyParams());
        }
        eventMapBuilderNewBuilder.appendParam("is_template_edit", interfaceC744940T3xLIZJ.getEditReportModel().getTemplateModelStickerEdited());
        Map<String, Map<String, String>> presetTrackParamsForEvents2 = interfaceC744940T3xLIZJ.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents2 != null && (map = presetTrackParamsForEvents2.get("save_draft")) != null) {
            for (Map.Entry<String, String> entry5 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry5.getKey(), entry5.getValue());
            }
        }
        C0T4C.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        String strMj = interfaceC744940T3xLIZJ.Mj();
        if (strMj != null) {
            eventMapBuilderNewBuilder.appendParam("live_content_status", strMj);
        }
        MobUtilsKt.LJFF(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        MobUtilsKt.LJJ(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        eventMapBuilderNewBuilder.appendParam("sound_effect_cnt", interfaceC744940T3xLIZJ.ms());
        eventMapBuilderNewBuilder.appendParam("audio_cnt", interfaceC744940T3xLIZJ.hq());
        String strWl = interfaceC744940T3xLIZJ.wl();
        if (!TextUtils.isEmpty(strWl)) {
            eventMapBuilderNewBuilder.appendParam("eraser_used_type", strWl);
        }
        C725700SRx.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3xLIZJ);
        CreativeMonitorExperiment.LJFF("save_draft", C0T61.LJFF(interfaceC744940T3xLIZJ), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraftPreActions$15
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
        if (C0T54.LJ(publishData) && (strBn = interfaceC744940T3xLIZJ.bn()) != null) {
            CreativeMonitorExperiment.LJII("prop_save_draft", new ALambdaS143S1100000_18(interfaceC744940T3xLIZJ, strBn, 32));
        }
        if (interfaceC746230T8w != null) {
            interfaceC746230T8w.pJ0("save_draft");
            interfaceC746230T8w.wS0("save_draft");
        }
        if (interfaceC748370THc != null) {
            interfaceC748370THc.sk("save_draft");
        }
        C2268221DjV.LIZ().getPoiService().LIZ();
        C718210Rzc.LIZ(publishData).getPublishSafeModel().setClickSaveDraftBtnTime(Long.valueOf(System.currentTimeMillis()));
        if (interfaceC744940T3xLIZJ.LJIJ()) {
            return;
        }
        C0TQB.LIZIZ(interfaceC744940T3xLIZJ, "save_draft");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0134  */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.objectcontainer.ObjectContainer r10, com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag r11) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper.LIZIZ(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag):void");
    }

    public static void LIZ(DraftAndPublishApi.SaveDraftFrom from, PublishData publishData, Function1 preSaveProcessor, Function1 onSuccess, Function2 onFailed) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(preSaveProcessor, "preSaveProcessor");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                if (!C416000GCt.LIZ()) {
                    C2268221DjV.LIZ().LJIJI().LIZ(null, new C426320Ggt<>(from.toDraftSaveFrom(), null, creationData, DraftVisibility.VISIBLE), true, preSaveProcessor, onSuccess, onFailed);
                    return;
                } else {
                    BuildersKt__Builders_commonKt.launch$default(DraftScope.INSTANCE, null, null, new DraftHelper$saveDraft$1$1(creationData, from, preSaveProcessor, onSuccess, onFailed, null), 3, null);
                    return;
                }
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }
}
