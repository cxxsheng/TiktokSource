package com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic;

import X.C0GHI;
import X.C0QO7;
import X.C0SLO;
import X.C0T4C;
import X.C0T4D;
import X.C0T4E;
import X.C0T4F;
import X.C0T4G;
import X.C0T4K;
import X.C0T4T;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0T5P;
import X.C0T5T;
import X.C0T5V;
import X.C0T5Y;
import X.C0T61;
import X.C0T70;
import X.C0TEN;
import X.C0TL8;
import X.C0TMS;
import X.C0TRE;
import X.C0TRF;
import X.C0TRG;
import X.C0TRM;
import X.C1080060e6T;
import X.C1289670jYY;
import X.C1G59;
import X.C20350814dL;
import X.C20832416Xf;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C425370GfM;
import X.C677710QbO;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C704590Rde;
import X.C718210Rzc;
import X.C748290TGu;
import X.C751140TRt;
import X.C754360Tbj;
import X.C761500TnF;
import X.C761510TnG;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC744920T3v;
import X.InterfaceC744940T3x;
import X.InterfaceC746230T8w;
import X.InterfaceC747030TBy;
import X.InterfaceC748890TJc;
import X.InterfaceC765020Tsv;
import Y.AOSubscribeS367S0200000_18;
import Y.AObjectS288S0100000_18;
import Y.AObjectS309S0100000_18;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropHighLightTime;
import com.ss.android.ugc.aweme.property.ToolsVqMobUpdate;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$5;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.PublishPageStayTimer;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SaveSateScene;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.videoquality.watch.VQReportStage;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.common.BindAwemeModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.TemplateParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S1100100_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class OtherLogicComponent extends LogicComponent<InterfaceC746230T8w> implements InterfaceC746230T8w, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C761510TnG f;
    public final Lazy g;
    public long h;
    public boolean i;
    public final String j;
    public final PublishPageStayTimer k;

    @Override // X.InterfaceC746230T8w
    public final void Jo() {
        this.i = true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC746230T8w
    public final PublishPageStayTimer PU() {
        return this.k;
    }

    @Override // X.InterfaceC746230T8w
    public final boolean RE() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final void z0(final InterfaceC744940T3x interfaceC744940T3x) {
        String str;
        Integer creationMode;
        int i;
        String commentId;
        String userId;
        Object objCreateFailure;
        String aiUploadFromGroupId;
        String aiUploadLastGroupId;
        String aiUploadFromTemplateId;
        String str2;
        String str3;
        String str4;
        TemplateParams templateParams;
        TemplateParams templateParams2;
        TemplateParams templateParams3;
        FragmentActivity fragmentActivity;
        Map<String, String> coreTrackParams;
        int i2;
        FlashMobInfoStruct flashMobInfoStruct;
        Map<String, String> map;
        BizData bizData;
        InfiniCreationDataProvider infiniCreationDataProvider;
        CreationData creationDataLJJIJIIJIL;
        InfiniProjectData editorData;
        String passthoughEffectId;
        CreationModel creationModel;
        String passthoughOriginalEffectId;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str5;
        HashMap<String, String> params;
        ArrayList<AVChallenge> arrayList;
        InfiniCreationDataProvider infiniCreationDataProvider2;
        CreationData creationDataLJJIJIIJIL2;
        PublishModel publishModel;
        CoverImgModel coverImgModel;
        AISearchCoverModel aiSearchCoverModel;
        String awemeId;
        CreationModel creationModel2;
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PublishData publishDataX0 = x0();
        C0T4E businessType = publishDataX0.getBusinessType();
        if (businessType instanceof C0T52) {
            publishDataX0.getBusinessType().getClass();
            str = "publish_container(image_group)";
        } else if (businessType instanceof C0T4G) {
            publishDataX0.getBusinessType().getClass();
            str = "publish_container(single_video)";
        } else {
            if (!(businessType instanceof C0T53)) {
                throw new NoWhenBranchMatchedException();
            }
            publishDataX0.getBusinessType().getClass();
            str = "publish_container(slides)";
        }
        eventMapBuilderNewBuilder.appendParam("real_page", str);
        eventMapBuilderNewBuilder.appendParam("media_type", C0T54.LJ(x0()) ? UGCMonitor.TYPE_VIDEO : "graphics");
        String strYq = "0";
        eventMapBuilderNewBuilder.appendParam("is_reedit", x0().getBusinessType().LIZ() ? ProfileManager.VERSION : "0");
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", interfaceC744940T3x.Le());
        eventMapBuilderNewBuilder.appendParam("creation_id", interfaceC744940T3x.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", interfaceC744940T3x.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", interfaceC744940T3x.getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("filter_list", interfaceC744940T3x.ar());
        eventMapBuilderNewBuilder.appendParam("shoot_filter_enter_method", interfaceC744940T3x.Tk());
        eventMapBuilderNewBuilder.appendParam("filter_id_list", interfaceC744940T3x.np());
        eventMapBuilderNewBuilder.appendParam("is_hardcode", C704590Rde.LIZIZ() ? ProfileManager.VERSION : "0");
        eventMapBuilderNewBuilder.appendParam("bite_rate", String.valueOf(C704590Rde.LJIIIIZZ()));
        eventMapBuilderNewBuilder.appendParam("video_quality", C704590Rde.LJIIIZ());
        eventMapBuilderNewBuilder.appendParam("resolution", interfaceC744940T3x.LJII());
        eventMapBuilderNewBuilder.appendParam("content_type", interfaceC744940T3x.getContentType());
        eventMapBuilderNewBuilder.appendParam("improve_status", interfaceC744940T3x.Un() ? "on" : "off");
        eventMapBuilderNewBuilder.appendParam("improve_method", interfaceC744940T3x.Eq() == 1 ? "light" : "hdr");
        eventMapBuilderNewBuilder.appendParam("is_quality_improve", interfaceC744940T3x.Sn());
        eventMapBuilderNewBuilder.appendParam("content_source", interfaceC744940T3x.getContentSource());
        eventMapBuilderNewBuilder.appendParam("is_subtitled", interfaceC744940T3x.Fp() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("subtitle_template_id", interfaceC744940T3x.Xk());
        eventMapBuilderNewBuilder.appendParam("subtitle_cnt", interfaceC744940T3x.hf());
        eventMapBuilderNewBuilder.appendParam("location_gps_cnt", interfaceC744940T3x.en());
        eventMapBuilderNewBuilder.appendParam("is_note", (interfaceC744940T3x.isFromNotes() || interfaceC744940T3x.isFromNotesWithoutSkip()) ? ProfileManager.VERSION : "0");
        NoteMobUtils.LIZJ(eventMapBuilderNewBuilder, interfaceC744940T3x);
        eventMapBuilderNewBuilder.appendParam("is_edit_adjustment", t0().nm() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_edit_pinch", t0().fn() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("friend_label", u0().LIZJ().LIZIZ());
        eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3x.LJIIJJI());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", interfaceC744940T3x.getEditReportModel().getShootEnterFrom());
        eventMapBuilderNewBuilder.appendParam("is_draft", x0().getFromData().isFromDraft() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("music_id", interfaceC744940T3x.getMusicId());
        eventMapBuilderNewBuilder.appendParam("photo_music_duration", interfaceC744940T3x.LJIIL() - interfaceC744940T3x.Bi());
        C0T70.LIZ(1, eventMapBuilderNewBuilder, "is_infini", C718210Rzc.LIZIZ(x0()));
        C0T70.LIZ(1, eventMapBuilderNewBuilder, "is_restore_crash", interfaceC744940T3x.isFromCrash());
        eventMapBuilderNewBuilder.appendParamIfNotNull("restore_crash_source", interfaceC744940T3x.Gr());
        EditReportModel editReportModel = interfaceC744940T3x.getEditReportModel();
        if (editReportModel == null || (creationModel2 = editReportModel.getCreationModel()) == null || (creationMode = creationModel2.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
        eventMapBuilderNewBuilder.appendParam("group_id", CurPlayVideoRecord.INSTANCE.getVideoId());
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", interfaceC744940T3x.getEditReportModel().getShootEnterFrom());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_detail_method", interfaceC744940T3x.getEditReportModel().getEnterDetailMethod());
        eventMapBuilderNewBuilder.appendParam("last_group_id", interfaceC744940T3x.getEditContextModel().getLastGroupId());
        BindAwemeModel bindAwemeModel = interfaceC744940T3x.getPublishModel().getBindAwemeModel();
        eventMapBuilderNewBuilder.appendParam("is_video_trans_pic", (bindAwemeModel == null || (awemeId = bindAwemeModel.getAwemeId()) == null || !StringExtKt.isNotNullOrEmpty(awemeId)) ? "0" : ProfileManager.VERSION);
        boolean z = interfaceC744940T3x instanceof InfiniCreationDataProvider;
        eventMapBuilderNewBuilder.appendParam("is_ai_cover", (!z || (infiniCreationDataProvider2 = (InfiniCreationDataProvider) interfaceC744940T3x) == null || (creationDataLJJIJIIJIL2 = infiniCreationDataProvider2.LJJIJIIJIL()) == null || (publishModel = creationDataLJJIJIIJIL2.getPublishModel()) == null || (coverImgModel = publishModel.getCoverImgModel()) == null || (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) == null || !Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE)) ? "0" : ProfileManager.VERSION);
        C0TRM.LJIILL(interfaceC744940T3x.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : interfaceC744940T3x.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        NativeTextMobHelper.LIZJ(eventMapBuilderNewBuilder, interfaceC744940T3x);
        if (interfaceC744940T3x.zr().length() > 0) {
            eventMapBuilderNewBuilder.appendParam("edit_prop_list", interfaceC744940T3x.zr());
            eventMapBuilderNewBuilder.appendParam("is_self_sufficient", interfaceC744940T3x.yl(interfaceC744940T3x.zr()) ? ProfileManager.VERSION : "0");
        }
        if (interfaceC744940T3x.nq()) {
            eventMapBuilderNewBuilder.appendParam("tone_list", interfaceC744940T3x.vk());
            eventMapBuilderNewBuilder.appendParam("select_from_tone_tab", interfaceC744940T3x.gj());
        }
        String uploadId = interfaceC744940T3x.getUploadId();
        if (!TextUtils.isEmpty(uploadId)) {
            eventMapBuilderNewBuilder.appendParam("voice_modify_id", uploadId);
            eventMapBuilderNewBuilder.appendParam("select_from_voice_tab", interfaceC744940T3x.aj());
        }
        eventMapBuilderNewBuilder.appendParam(C0SLO.LIZ(t0().Vq()));
        eventMapBuilderNewBuilder.appendParam("is_advanced_edit", t0().Vq().isAdvancedEdit() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("shoot_pic_mode", interfaceC744940T3x.Sp() ? "quality_mode" : "quick_mode");
        eventMapBuilderNewBuilder.appendParam("is_quality_mode_success", interfaceC744940T3x.Mr());
        if (interfaceC744940T3x.xn() && !x0().getBusinessType().LIZ()) {
            eventMapBuilderNewBuilder.appendParam("upload_type", interfaceC744940T3x.Om().getFromMultiCut() ? "multiple_content" : "single_content");
        }
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3x.LJJIIJZLJL();
        int iIntValue = tripleLJJIIJZLJL.getFirst().intValue();
        int iIntValue2 = tripleLJJIIJZLJL.getSecond().intValue();
        StickerInfo stickerInfoZi = interfaceC744940T3x.zi();
        if (stickerInfoZi != null) {
            if (stickerInfoZi.hasTabOrder()) {
                eventMapBuilderNewBuilder.appendParam("prop_tab_order", stickerInfoZi.getTabOrder());
            }
            if (!TextUtils.isEmpty(stickerInfoZi.getEffectIntensity())) {
                eventMapBuilderNewBuilder.appendParam("prop_value", stickerInfoZi.getEffectIntensity());
            }
        }
        String strVo = interfaceC744940T3x.Vo();
        if (strVo != null && !StringsKt__StringsKt.isBlank(strVo)) {
            eventMapBuilderNewBuilder.appendParam("prop_impr_position", strVo);
        }
        if (interfaceC744940T3x.Ol().length() > 0) {
            eventMapBuilderNewBuilder.appendParam("infosticker_from", interfaceC744940T3x.Ol());
        }
        InterfaceC744920T3v interfaceC744920T3vLi = interfaceC744940T3x.Li();
        eventMapBuilderNewBuilder.appendParam("file_bitrate", interfaceC744920T3vLi != null ? interfaceC744920T3vLi.LJJIIZI() : 0);
        interfaceC744940T3x.am(eventMapBuilderNewBuilder);
        C0TRM.LJIILLIIL(interfaceC744940T3x.getAwemeId(), eventMapBuilderNewBuilder);
        String strBp = interfaceC744940T3x.Bp();
        if (strBp != null) {
            eventMapBuilderNewBuilder.appendParam("shoot_previous_page", strBp);
        }
        eventMapBuilderNewBuilder.appendParam("video_cnt", iIntValue);
        eventMapBuilderNewBuilder.appendParam("music_selected_from", interfaceC744940T3x.Mq());
        eventMapBuilderNewBuilder.appendParam("is_template_edit", interfaceC744940T3x.getEditReportModel().getTemplateModelStickerEdited());
        if (interfaceC744940T3x.LJJIFFI().getMMusicRecType() > -1) {
            eventMapBuilderNewBuilder.appendParam("music_rec_type", interfaceC744940T3x.LJJIFFI().getMMusicRecType());
        }
        eventMapBuilderNewBuilder.appendParam("music_rec_type_auto_load", interfaceC744940T3x.LJJIFFI().getMusicRecTypeAutoLoad());
        if (TextUtils.isEmpty(interfaceC744940T3x.LJJIFFI().getSimilarMusicId()) || !Intrinsics.areEqual(interfaceC744940T3x.getMusicId(), interfaceC744940T3x.LJJIFFI().getSimilarMusicId())) {
            i = 1;
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 0);
        } else {
            i = 1;
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 1);
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", iIntValue + iIntValue2 > i ? 1 : 0);
        if (interfaceC744940T3x.Kj()) {
            CommentVideoModel commentVideoModel = interfaceC744940T3x.getCommentVideoModel();
            commentId = commentVideoModel != null ? commentVideoModel.getCommentId() : null;
        } else {
            commentId = "";
        }
        eventMapBuilderNewBuilder.appendParam("reply_comment_id", commentId);
        if (interfaceC744940T3x.Kj()) {
            CommentVideoModel commentVideoModel2 = interfaceC744940T3x.getCommentVideoModel();
            userId = commentVideoModel2 != null ? commentVideoModel2.getUserId() : null;
        } else {
            userId = "";
        }
        eventMapBuilderNewBuilder.appendParam("reply_user_id", userId);
        eventMapBuilderNewBuilder.appendParam("mv_id", interfaceC744940T3x.bo());
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", interfaceC744940T3x.Ii());
        interfaceC744940T3x.rp(eventMapBuilderNewBuilder);
        if (!TextUtils.isEmpty(interfaceC744940T3x.br())) {
            StringBuilder sb = new StringBuilder();
            String[] strArr = (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(interfaceC744940T3x.br(), 0).toArray(new String[0]);
            if (strArr.length != 0) {
                for (String str6 : strArr) {
                    if (str6.length() != 0) {
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(str6);
                    }
                }
            }
            if (!TextUtils.isEmpty(sb)) {
                eventMapBuilderNewBuilder.appendParam("picture_source", sb.toString());
            }
        }
        if (interfaceC744940T3x.Mo()) {
            eventMapBuilderNewBuilder.appendParam("is_greenscreen", 1);
        }
        interfaceC744940T3x.uk(eventMapBuilderNewBuilder);
        if (interfaceC744940T3x.LJJIIZI() != null) {
            InfoStickerModel infoStickerModelLJJIIZI = interfaceC744940T3x.LJJIIZI();
            Intrinsics.checkNotNull(infoStickerModelLJJIIZI);
            boolean[] zArrLIZ = C0TL8.LIZ(infoStickerModelLJJIIZI);
            eventMapBuilderNewBuilder.appendParam("is_diy_prop", zArrLIZ[0] ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("remove_background", zArrLIZ[1] ? 1 : 0);
        }
        eventMapBuilderNewBuilder.appendParam("text_added", interfaceC744940T3x.Ke() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_text_reading", interfaceC744940T3x.nq() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_self_tone", interfaceC744940T3x.isSelfTone() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("tab_name", interfaceC744940T3x.getTabName());
        int iLJFF = BrightnessKt.LJFF(C2274291DtI.LJ(this));
        eventMapBuilderNewBuilder.appendParam("brightness", iLJFF);
        if (!TextUtils.isEmpty(interfaceC744940T3x.getEditReportModel().getSelectedMethod())) {
            eventMapBuilderNewBuilder.appendParam("new_selected_method", interfaceC744940T3x.getEditReportModel().getSelectedMethod());
        }
        if (!x0().getFromData().isFromDraft()) {
            eventMapBuilderNewBuilder.appendParam("at_prop_cnt", C0T5Y.LIZLLL(interfaceC744940T3x.mo15if(), 0));
            eventMapBuilderNewBuilder.appendParam("tag_prop_cnt", C0T5Y.LIZ(interfaceC744940T3x.mo15if(), 0));
        }
        if (interfaceC744940T3x.LJIJI() != null) {
            eventMapBuilderNewBuilder.appendParam("canvas_type", interfaceC744940T3x.Gj());
            eventMapBuilderNewBuilder.appendParam("original_canvas_type", interfaceC744940T3x.Iq());
        }
        if (interfaceC744940T3x.LJJI()) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "text");
            eventMapBuilderNewBuilder.appendParam("content_type", "text");
        }
        if (interfaceC744940T3x.Yi()) {
            eventMapBuilderNewBuilder.appendParam("edit_from", interfaceC744940T3x.Nq());
        }
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL2 = interfaceC744940T3x.LJJIIJZLJL();
        eventMapBuilderNewBuilder.appendParam("mix_type", C677710QbO.LIZ(tripleLJJIIJZLJL2.getFirst().intValue(), tripleLJJIIJZLJL2.getSecond().intValue(), tripleLJJIIJZLJL2.getThird().intValue()));
        eventMapBuilderNewBuilder.appendParam("pic_cnt", iIntValue2);
        eventMapBuilderNewBuilder.appendParam("content_type", interfaceC744940T3x.getContentType());
        eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3x.LJIIJJI());
        eventMapBuilderNewBuilder.appendParam("zoom_value", interfaceC744940T3x.getEditContextModel().getCurrentZoomValue());
        List<String> _segmentsBeautyInfoList = BeautyInfoBuriedPoint.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(_segmentsBeautyInfoList, "_segmentsBeautyInfoList");
        eventMapBuilderNewBuilder.appendParam("beautify_info", _segmentsBeautyInfoList);
        eventMapBuilderNewBuilder.appendParam("beautify_used", BeautyInfoBuriedPoint.LJII());
        eventMapBuilderNewBuilder.appendParam("publish_cnt", AVExternalServiceImpl.LIZ().publishService().getPublishTaskSize());
        if (TextUtils.equals(interfaceC744940T3x.getEditReportModel().getShootWay(), "mutli_photo_challenge")) {
            ChallengeCenter challengeCenterLJJIIZ = interfaceC744940T3x.LJJIIZ();
            if (challengeCenterLJJIIZ == null || (arrayList = challengeCenterLJJIIZ.getNonRedundantChallenges()) == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.isEmpty()) {
                String str7 = ((AVChallenge) CollectionsKt___CollectionsKt.first((List) arrayList)).cid;
                if (str7 == null) {
                    str7 = "";
                }
                eventMapBuilderNewBuilder.appendParam("tag_id", str7);
            }
        }
        eventMapBuilderNewBuilder.appendParam("sticker_cnt", interfaceC744940T3x.jj());
        eventMapBuilderNewBuilder.appendParam("info_sticker_list", interfaceC744940T3x.ds());
        eventMapBuilderNewBuilder.appendParam("infosticker_from", interfaceC744940T3x.hj());
        eventMapBuilderNewBuilder.appendParam("sticker_type", interfaceC744940T3x.getStickerType());
        eventMapBuilderNewBuilder.appendParam("custom_sticker_from", interfaceC744940T3x.fj());
        int iAp = interfaceC744940T3x.Ap();
        eventMapBuilderNewBuilder.appendParam("emoji_sticker_cnt", iAp);
        eventMapBuilderNewBuilder.appendParam("is_emoji_sticker", iAp > 0 ? 1 : 0);
        interfaceC744940T3x.wm(eventMapBuilderNewBuilder);
        if (!TextUtils.isEmpty(interfaceC744940T3x.getEditReportModel().getActivityMobJson())) {
            C0TRM.LJIILJJIL(interfaceC744940T3x.getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
        }
        interfaceC744940T3x.dk(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("material_source", interfaceC744940T3x.getEditReportModel().getMaterialSource());
        interfaceC744940T3x.nk(eventMapBuilderNewBuilder);
        interfaceC744940T3x.Ck(eventMapBuilderNewBuilder);
        interfaceC744940T3x.mn();
        interfaceC744940T3x.ep(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("publish_content_type", interfaceC744940T3x.Tj());
        eventMapBuilderNewBuilder.appendParam("pre_page", u0().LIZJ().LIZJ());
        try {
            int iFr = interfaceC744940T3x.fr();
            eventMapBuilderNewBuilder.appendParam("live_cnt", iFr);
            eventMapBuilderNewBuilder.appendParam("selected_live_num", iFr);
            String strMj = interfaceC744940T3x.Mj();
            eventMapBuilderNewBuilder.appendParam("live_content_status", strMj);
            if (iFr > 0 && !TextUtils.isEmpty(strMj)) {
                eventMapBuilderNewBuilder.appendParam("live_content_type", LivePhotoMode.LIVE.getDesc());
            }
            interfaceC744940T3x.pl(eventMapBuilderNewBuilder);
            C0T4C.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3x);
            eventMapBuilderNewBuilder.appendParam("mix_type", C677710QbO.LIZ(interfaceC744940T3x.Om().getVideoCount(), interfaceC744940T3x.Om().getPhotoCount(), interfaceC744940T3x.fr()));
            objCreateFailure = eventMapBuilderNewBuilder;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.oth2.oth3", "menpagm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1G59.LJIIIZ(C0GHI.LIZIZ, thM1869exceptionOrNullimpl);
        }
        LiveModel liveModelAo = interfaceC744940T3x.Ao();
        if (liveModelAo != null) {
            eventMapBuilderNewBuilder.appendParam("room_id", liveModelAo.getLiveId());
            eventMapBuilderNewBuilder.appendParam("task_id", C748290TGu.LIZ(liveModelAo));
        }
        PublishData publishDataX02 = x0();
        C0T4E businessType2 = publishDataX02.getBusinessType();
        String enterFrom = "personal_homepage";
        if (businessType2 instanceof C0T52) {
            publishDataX02.getBusinessType().getClass();
            eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
            if (x0().getBusinessType().LIZ()) {
                enterFrom = interfaceC744940T3x.getEditReportModel().getEnterFrom();
            } else if (!interfaceC744940T3x.LJIJ()) {
                enterFrom = "video_edit_page";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            if (interfaceC744940T3x.wq()) {
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
            }
            eventMapBuilderNewBuilder.appendParam("is_music_template", "0");
            if (Intrinsics.areEqual(interfaceC744940T3x.getContentSource(), "upload")) {
                eventMapBuilderNewBuilder.appendParam("album_mode", C0QO7.LIZ() ? "multiple" : "single");
            }
        } else if (businessType2 instanceof C0T4G) {
            publishDataX02.getBusinessType().getClass();
            eventMapBuilderNewBuilder.appendParam("language", interfaceC744940T3x.ck().getTranslationLanguage());
            if (interfaceC744940T3x.Fp()) {
                eventMapBuilderNewBuilder.appendParam("is_to_mandarin", Intrinsics.areEqual(interfaceC744940T3x.ck().isMandarinTranslation(), Boolean.TRUE) ? 1 : 0);
            }
            if (interfaceC744940T3x.getEditReportModel().getFlashMobExtraData() != null) {
                if (!TextUtils.isEmpty(interfaceC744940T3x.getEditReportModel().getFromGroupId())) {
                    eventMapBuilderNewBuilder.appendParam("from_group_id", interfaceC744940T3x.getEditReportModel().getFromGroupId());
                }
            } else {
                eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
            }
            if (interfaceC744940T3x.getEditReportModel().getEditPageShareBtn()) {
                eventMapBuilderNewBuilder.appendParam("edit_page_share_btn", 1);
                eventMapBuilderNewBuilder.appendParam("edit_page_share_btn_type", interfaceC744940T3x.getEditReportModel().getEditPageShareBtnType());
            }
            if (interfaceC744940T3x.getPoiModel() != null && !C20832416Xf.LJFF(interfaceC744940T3x.getPoiModel())) {
                POIModel poiModel = interfaceC744940T3x.getPoiModel();
                Intrinsics.checkNotNull(poiModel);
                eventMapBuilderNewBuilder.appendParam("poi_id", poiModel.getSelectPoiId());
            }
            if (interfaceC744940T3x.un().isGame()) {
                if (TextUtils.equals(interfaceC744940T3x.un().getMiniGameLaunchFrom(), "kuaipai")) {
                    eventMapBuilderNewBuilder.appendParam("tab_name", "micro_game");
                }
                if (interfaceC744940T3x.getMicroAppModel() != null) {
                    MicroAppModel microAppModel = interfaceC744940T3x.getMicroAppModel();
                    eventMapBuilderNewBuilder.appendParam("mp_id", microAppModel != null ? microAppModel.getAppId() : null);
                }
            }
            EditReportModel editReportModel2 = interfaceC744940T3x.getEditReportModel();
            if (editReportModel2 == null || (templateParams3 = editReportModel2.getTemplateParams()) == null || (aiUploadFromGroupId = templateParams3.getAiUploadFromGroupId()) == null) {
                aiUploadFromGroupId = "";
            }
            eventMapBuilderNewBuilder.appendParam("ai_upload_from_group_id", aiUploadFromGroupId);
            EditReportModel editReportModel3 = interfaceC744940T3x.getEditReportModel();
            if (editReportModel3 == null || (templateParams2 = editReportModel3.getTemplateParams()) == null || (aiUploadLastGroupId = templateParams2.getAiUploadLastGroupId()) == null) {
                aiUploadLastGroupId = "";
            }
            eventMapBuilderNewBuilder.appendParam("ai_upload_last_group_id", aiUploadLastGroupId);
            EditReportModel editReportModel4 = interfaceC744940T3x.getEditReportModel();
            if (editReportModel4 == null || (templateParams = editReportModel4.getTemplateParams()) == null || (aiUploadFromTemplateId = templateParams.getAiUploadFromTemplateId()) == null) {
                aiUploadFromTemplateId = "";
            }
            eventMapBuilderNewBuilder.appendParam("ai_upload_from_template_id", aiUploadFromTemplateId);
            Integer smartVideoType = interfaceC744940T3x.getSmartVideoType();
            if (smartVideoType != null && smartVideoType.intValue() == 2 && interfaceC744940T3x.xo() != null) {
                Map<String, String> mapXo = interfaceC744940T3x.xo();
                eventMapBuilderNewBuilder.appendParam("mv_request_id", mapXo != null ? mapXo.get("mv_request_id") : null);
                Map<String, String> mapXo2 = interfaceC744940T3x.xo();
                if (mapXo2 == null || (str2 = mapXo2.get("mv_index")) == null) {
                    str2 = "";
                }
                eventMapBuilderNewBuilder.appendParam("mv_index", str2);
                Map<String, String> mapXo3 = interfaceC744940T3x.xo();
                if (mapXo3 == null || (str3 = mapXo3.get("recommend_reason")) == null) {
                    str3 = "";
                }
                eventMapBuilderNewBuilder.appendParam("recommend_reason", str3);
                Map<String, String> mapXo4 = interfaceC744940T3x.xo();
                if (mapXo4 == null || (str4 = mapXo4.get("mv_is_auto_export")) == null) {
                    str4 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("mv_is_auto_export", str4);
            }
            Integer smartVideoType2 = interfaceC744940T3x.getSmartVideoType();
            if (smartVideoType2 != null && smartVideoType2.intValue() == 3 && interfaceC744940T3x.xo() != null) {
                Map<String, String> mapXo5 = interfaceC744940T3x.xo();
                eventMapBuilderNewBuilder.appendParam("single_song_music_id", mapXo5 != null ? mapXo5.get("single_song_music_id") : null);
            }
            if (interfaceC744940T3x.Rk()) {
                if (interfaceC744940T3x.sk()) {
                    eventMapBuilderNewBuilder.appendParam("enter_from", "template_page");
                } else {
                    eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
                }
            } else {
                eventMapBuilderNewBuilder.appendParam("enter_from", interfaceC744940T3x.getEditReportModel().getEnterFrom());
            }
            interfaceC744940T3x.vr(eventMapBuilderNewBuilder);
            MobUtilsKt.LJJJJ(eventMapBuilderNewBuilder, interfaceC744940T3x.kq());
            Map<String, String> musicRecommendStickerMobParams = interfaceC744940T3x.getEditReportModel().getMusicRecommendStickerMobParams();
            if (musicRecommendStickerMobParams != null) {
                eventMapBuilderNewBuilder.appendParam(musicRecommendStickerMobParams);
            }
            MobUtilsKt.LJJIJ("diy_type_list", interfaceC744940T3x.uo(), eventMapBuilderNewBuilder);
            MobUtilsKt.LJJIJ("customized_prop_list", interfaceC744940T3x.jr(), eventMapBuilderNewBuilder);
            C0T5V.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3x);
            eventMapBuilderNewBuilder.appendParam("is_music_template", Intrinsics.areEqual(interfaceC744940T3x.xp(), "music_detail") ? ProfileManager.VERSION : "0");
            if (!BeautyArchitectureTransformation.LIZ()) {
                BeautifySegmentInfo beautifySegmentInfoDr = interfaceC744940T3x.Dr();
                if (beautifySegmentInfoDr != null) {
                    eventMapBuilderNewBuilder.appendParam(beautifySegmentInfoDr.getBeautyParams());
                }
                EditBeautifySegmentInfo editBeautifySegmentInfoXr = interfaceC744940T3x.Xr();
                if (editBeautifySegmentInfoXr != null) {
                    eventMapBuilderNewBuilder.appendParam(editBeautifySegmentInfoXr.getBeautyParams());
                }
            }
            MemoriesMobModel memoriesMobModel = interfaceC744940T3x.getEditReportModel().getMemoriesMobModel();
            if (memoriesMobModel != null) {
                eventMapBuilderNewBuilder.appendParam(C0T5P.LIZ(memoriesMobModel));
            }
            String todayInPast = interfaceC744940T3x.getEditReportModel().getTodayInPast();
            if (todayInPast != null) {
                eventMapBuilderNewBuilder.appendParam("today_in_past", todayInPast);
            }
            C0T4C.LIZJ(eventMapBuilderNewBuilder, interfaceC744940T3x);
            AIGCStickerModel aIGCStickerModelAq = interfaceC744940T3x.Aq();
            eventMapBuilderNewBuilder.appendParam("aigc_enter_method", aIGCStickerModelAq != null ? aIGCStickerModelAq.getFinalGenerator() : null);
            eventMapBuilderNewBuilder.appendParam("is_default_prop", interfaceC744940T3x.Yq());
            if (OpenNewBrush.LIZ()) {
                eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3x.Pb() ? 1 : 0);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3x.getEditReportModel().isPainted());
            }
            eventMapBuilderNewBuilder.appendParam("login_status", CreativeLoginDSLKt.LJI());
            if (Intrinsics.areEqual(interfaceC744940T3x.getContentSource(), "upload")) {
                eventMapBuilderNewBuilder.appendParam("album_mode", C0QO7.LIZ() ? "multiple" : "single");
            }
        } else if (businessType2 instanceof C0T53) {
            publishDataX02.getBusinessType().getClass();
            eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
            if (x0().getBusinessType().LIZ()) {
                enterFrom = interfaceC744940T3x.getEditReportModel().getEnterFrom();
            } else if (!interfaceC744940T3x.LJIJ()) {
                enterFrom = "video_edit_page";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("is_music_template", "0");
            if (Intrinsics.areEqual(interfaceC744940T3x.getContentSource(), "upload")) {
                eventMapBuilderNewBuilder.appendParam("album_mode", C0QO7.LIZ() ? "multiple" : "single");
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        InteractStickerStruct interactStickerStructLJ = interfaceC744940T3x.LJ();
        if (interactStickerStructLJ != null && (flashMobInfoStruct2 = interactStickerStructLJ.flashMobInfo) != null) {
            String str8 = flashMobInfoStruct2.text;
            if (str8 != null) {
                eventMapBuilderNewBuilder.appendParam("flash_mob_title", str8);
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_type", flashMobInfoStruct2.type);
            eventMapBuilderNewBuilder.appendParam("is_initiator", !flashMobInfoStruct2.isJoinMode ? 1 : 0);
            String str9 = flashMobInfoStruct2.id;
            if (str9 != null) {
                eventMapBuilderNewBuilder.appendParam("flash_mob_id", str9);
            }
            List<User> list = flashMobInfoStruct2.selectedFriends;
            eventMapBuilderNewBuilder.appendParam("flash_mob_invite_num", list != null ? Integer.valueOf(list.size()) : null);
            InteractStickerStruct interactStickerStructLJ2 = interfaceC744940T3x.LJ();
            if (interactStickerStructLJ2 == null || (params = interactStickerStructLJ2.getParams()) == null || (str5 = params.get("flash_mob_title_from")) == null) {
                str5 = "auto";
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_title_from", str5);
            eventMapBuilderNewBuilder.appendParam("is_flash_mob_reading", StringExtKt.isNotNullOrEmpty(flashMobInfoStruct2.getSpeakId()) ? 1 : 0);
            if (StringExtKt.isNotNullOrEmpty(flashMobInfoStruct2.getSpeakId())) {
                eventMapBuilderNewBuilder.appendParam("flash_mob_tone_id", flashMobInfoStruct2.getSpeakId());
            }
        }
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(interfaceC744940T3x.mo15if(), 27, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI == null || listLJIIJJI.isEmpty()) {
            eventMapBuilderNewBuilder.appendParam("is_music_sticker", "0");
        } else {
            eventMapBuilderNewBuilder.appendParam("is_music_sticker", ProfileManager.VERSION);
        }
        eventMapBuilderNewBuilder.appendParam("is_minimalism", interfaceC744940T3x.Mi() ? ProfileManager.VERSION : "0");
        int iIntValue3 = interfaceC744940T3x.LJJIIJZLJL().getFirst().intValue();
        eventMapBuilderNewBuilder.appendParam("is_dynamic_content", iIntValue3 > 0 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("dynamic_cnt", iIntValue3);
        eventMapBuilderNewBuilder.appendParam("zoom_cnt", interfaceC744940T3x.mp());
        eventMapBuilderNewBuilder.appendParam("duet_group_id", interfaceC744940T3x.Pq().getDuetGroupId());
        eventMapBuilderNewBuilder.appendParam("duet_original_group_id", interfaceC744940T3x.Pq().getDuetOriginalGroupId());
        C1080060e6T.LJ(interfaceC744940T3x.getSocialData().getSchoolId(), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 103));
        SlideImageTemplateModel slideImageTemplateModelCr = interfaceC744940T3x.cr();
        if (slideImageTemplateModelCr != null) {
            eventMapBuilderNewBuilder.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
        }
        MemoriesMobModel memoriesMobModel2 = interfaceC744940T3x.getEditReportModel().getMemoriesMobModel();
        if (memoriesMobModel2 != null) {
            eventMapBuilderNewBuilder.appendParam(C0T5P.LIZ(memoriesMobModel2));
        }
        String todayInPast2 = interfaceC744940T3x.getEditReportModel().getTodayInPast();
        if (todayInPast2 != null) {
            eventMapBuilderNewBuilder.appendParam("today_in_past", todayInPast2);
        }
        boolean zLIZLLL = CreativePermissionManager.LIZLLL(49, C2317371Fga.LIZ);
        eventMapBuilderNewBuilder.appendParam("sync_mode", interfaceC744940T3x.fp() ? "on" : "off");
        eventMapBuilderNewBuilder.appendParam("mic_permission", String.valueOf(zLIZLLL ? 1 : 0));
        CreationModel creationModel3 = interfaceC744940T3x.getEditReportModel().getCreationModel();
        if (creationModel3 != null && (passthoughEffectId = creationModel3.getPassthoughEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughEffectId) && (creationModel = interfaceC744940T3x.getEditReportModel().getCreationModel()) != null && (passthoughOriginalEffectId = creationModel.getPassthoughOriginalEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughOriginalEffectId)) {
            CreationModel creationModel4 = interfaceC744940T3x.getEditReportModel().getCreationModel();
            String passthoughEffectId2 = creationModel4 != null ? creationModel4.getPassthoughEffectId() : null;
            CreationModel creationModel5 = interfaceC744940T3x.getEditReportModel().getCreationModel();
            if (Intrinsics.areEqual(passthoughEffectId2, creationModel5 != null ? creationModel5.getPassthoughOriginalEffectId() : null)) {
                strYq = ProfileManager.VERSION;
            }
        } else {
            strYq = interfaceC744940T3x.Yq();
        }
        eventMapBuilderNewBuilder.appendParam("is_default_prop", strYq);
        eventMapBuilderNewBuilder.appendParam("from_prop_id", interfaceC744940T3x.Kl());
        eventMapBuilderNewBuilder.appendParam("enter_method", interfaceC744940T3x.getEditReportModel().getEnterMethod());
        C0T4C.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3x);
        MobUtilsKt.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3x.rl());
        MobUtilsKt.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3x);
        MobUtilsKt.LJ(eventMapBuilderNewBuilder, interfaceC744940T3x.Lj());
        MobUtilsKt.LJIILIIL(eventMapBuilderNewBuilder, interfaceC744940T3x);
        if (!TextUtils.isEmpty(interfaceC744940T3x.getEditReportModel().getOriginalFromMusicId())) {
            eventMapBuilderNewBuilder.appendParam("from_music_id", interfaceC744940T3x.getEditReportModel().getOriginalFromMusicId());
            if (!TextUtils.isEmpty(interfaceC744940T3x.getMusicId())) {
                eventMapBuilderNewBuilder.appendParam("is_default_music", Intrinsics.areEqual(interfaceC744940T3x.getMusicId(), interfaceC744940T3x.getEditReportModel().getOriginalFromMusicId()) ? 1 : 0);
            } else if (interfaceC744940T3x.getMusic() != null) {
                AVMusic music = interfaceC744940T3x.getMusic();
                if (!TextUtils.isEmpty(music != null ? music.getMusicId() : null)) {
                    AVMusic music2 = interfaceC744940T3x.getMusic();
                    eventMapBuilderNewBuilder.appendParam("is_default_music", Intrinsics.areEqual(music2 != null ? music2.getMusicId() : null, interfaceC744940T3x.getEditReportModel().getOriginalFromMusicId()) ? 1 : 0);
                }
            }
        }
        C425370GfM.LIZ(eventMapBuilderNewBuilder, CreativeBizCoreMobEventName.ENTER_VIDEO_EDIT_PAGE, interfaceC744940T3x);
        eventMapBuilderNewBuilder.appendParam("prop_selected_from", interfaceC744940T3x.Ll());
        MobUtilsKt.LJI(eventMapBuilderNewBuilder, interfaceC744940T3x);
        eventMapBuilderNewBuilder.appendParam("lv_previous", interfaceC744940T3x.Mn());
        eventMapBuilderNewBuilder.appendParam("prop_type", interfaceC744940T3x.pr());
        if (interfaceC744940T3x.lm()) {
            eventMapBuilderNewBuilder.appendParam("from_old_image_draft", 1);
        }
        long end = 0;
        for (VideoCutInfo videoCutInfo : interfaceC744940T3x.cm()) {
            end += videoCutInfo.getEnd() - videoCutInfo.getStart();
        }
        eventMapBuilderNewBuilder.appendParam("file_duration_ms", end);
        String strQp = interfaceC744940T3x.qp();
        if (strQp == null) {
            strQp = "";
        }
        eventMapBuilderNewBuilder.appendParam("beauty_me_style_id", strQp);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(interfaceC744940T3x.videoWidth());
        sb2.append('*');
        sb2.append(interfaceC744940T3x.videoHeight());
        eventMapBuilderNewBuilder.appendParam("resolution", StringBuilderCache.release(sb2));
        AVMusic music3 = interfaceC744940T3x.getMusic();
        eventMapBuilderNewBuilder.appendParam("music_duration", music3 != null ? Integer.valueOf(music3.getPresenterDuration()) : null);
        eventMapBuilderNewBuilder.appendParam("music_edited_from", interfaceC744940T3x.LJJIFFI().getEditMusicFrom());
        interfaceC744940T3x.im(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("key_single_creation", interfaceC744940T3x.isSingleCreation() ? 1 : 0);
        if (ToolsVqMobUpdate.LIZ()) {
            VideoQualityParams videoQualityParamsVl = interfaceC744940T3x.vl();
            if (videoQualityParamsVl != null) {
                fragmentActivity = null;
                C0T4T c0t4tLIZ = C754360Tbj.LIZ(VQReportStage.ENTER_PUBLISH, C0T5T.LIZIZ(interfaceC744940T3x, null, 6), videoQualityParamsVl, (!z || (infiniCreationDataProvider = (InfiniCreationDataProvider) interfaceC744940T3x) == null || (creationDataLJJIJIIJIL = infiniCreationDataProvider.LJJIJIIJIL()) == null || (editorData = creationDataLJJIJIIJIL.getEditorData()) == null) ? null : editorData.getPackData());
                List<C0TRF> listLIZIZ = c0t4tLIZ.LIZIZ();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                Iterator<T> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C0TRF) it.next()).LIZJ());
                }
                eventMapBuilderNewBuilder.appendParam("material_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRF> listLIZIZ2 = c0t4tLIZ.LIZIZ();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
                Iterator<T> it2 = listLIZIZ2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C0TRF) it2.next()).LIZ());
                }
                eventMapBuilderNewBuilder.appendParam("edit_preview_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRF> listLIZIZ3 = c0t4tLIZ.LIZIZ();
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ3, 10));
                Iterator<T> it3 = listLIZIZ3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((C0TRF) it3.next()).LIZIZ());
                }
                eventMapBuilderNewBuilder.appendParam("edit_surface_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRF> listLIZIZ4 = c0t4tLIZ.LIZIZ();
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ4, 10));
                Iterator<T> it4 = listLIZIZ4.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(Boolean.valueOf(((C0TRF) it4.next()).LIZLLL()));
                }
                eventMapBuilderNewBuilder.appendParam("is_edit", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRE> listLIZLLL = c0t4tLIZ.LIZLLL();
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                Iterator<T> it5 = listLIZLLL.iterator();
                while (it5.hasNext()) {
                    arrayList6.add(((C0TRE) it5.next()).LIZLLL());
                }
                eventMapBuilderNewBuilder.appendParam("original_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRE> listLIZLLL2 = c0t4tLIZ.LIZLLL();
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL2, 10));
                Iterator<T> it6 = listLIZLLL2.iterator();
                while (it6.hasNext()) {
                    arrayList7.add(((C0TRE) it6.next()).LIZ());
                }
                eventMapBuilderNewBuilder.appendParam("original_file_bitrate", CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRE> listLIZLLL3 = c0t4tLIZ.LIZLLL();
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL3, 10));
                Iterator<T> it7 = listLIZLLL3.iterator();
                while (it7.hasNext()) {
                    arrayList8.add(((C0TRE) it7.next()).LIZIZ());
                }
                eventMapBuilderNewBuilder.appendParam("original_file_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRG> listLJ = c0t4tLIZ.LJ();
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
                Iterator<T> it8 = listLJ.iterator();
                while (it8.hasNext()) {
                    arrayList9.add(((C0TRG) it8.next()).LIZJ());
                }
                eventMapBuilderNewBuilder.appendParam("source_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList9, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRG> listLJ2 = c0t4tLIZ.LJ();
                ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ2, 10));
                Iterator<T> it9 = listLJ2.iterator();
                while (it9.hasNext()) {
                    arrayList10.add(((C0TRG) it9.next()).LIZ());
                }
                eventMapBuilderNewBuilder.appendParam("source_file_bitrate", CollectionsKt___CollectionsKt.joinToString$default(arrayList10, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<C0TRG> listLJ3 = c0t4tLIZ.LJ();
                ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ3, 10));
                Iterator<T> it10 = listLJ3.iterator();
                while (it10.hasNext()) {
                    arrayList11.add(((C0TRG) it10.next()).LIZIZ());
                }
                eventMapBuilderNewBuilder.appendParam("source_file_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList11, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            } else {
                fragmentActivity = null;
            }
        } else {
            fragmentActivity = null;
            eventMapBuilderNewBuilder.appendParam("source_resolution", interfaceC744940T3x.LJII());
        }
        Creation creationSr = interfaceC744940T3x.sr();
        if (creationSr == null || (bizData = creationSr.getBizData()) == null || (coreTrackParams = bizData.getCoreTrackParams()) == null) {
            coreTrackParams = interfaceC744940T3x.getEditReportModel().getCoreTrackParams();
        }
        Iterator<T> it11 = coreTrackParams.entrySet().iterator();
        while (it11.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it11.next();
            eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
        }
        Map<String, Map<String, String>> presetTrackParamsForEvents = interfaceC744940T3x.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map = presetTrackParamsForEvents.get("enter_video_post_page")) != null) {
            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry3.getKey(), entry3.getValue());
            }
        }
        if (OpenNewBrush.LIZ()) {
            eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3x.Pb() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_edit_brush", interfaceC744940T3x.Pb() ? 1 : 0);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_painted", interfaceC744940T3x.getEditReportModel().isPainted());
            eventMapBuilderNewBuilder.appendParam("is_edit_brush", Intrinsics.areEqual(interfaceC744940T3x.getEditReportModel().isPainted(), ProfileManager.VERSION) ? 1 : 0);
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            BeautifySegmentInfo beautifySegmentInfoDr2 = interfaceC744940T3x.Dr();
            if (beautifySegmentInfoDr2 != null) {
                eventMapBuilderNewBuilder.appendParam(beautifySegmentInfoDr2.getBeautyParams());
            }
            EditBeautifySegmentInfo editBeautifySegmentInfoXr2 = interfaceC744940T3x.Xr();
            if (editBeautifySegmentInfoXr2 != null) {
                eventMapBuilderNewBuilder.appendParam(editBeautifySegmentInfoXr2.getBeautyParams());
            }
        }
        InteractStickerStruct interactStickerStructLJ3 = interfaceC744940T3x.LJ();
        if (interactStickerStructLJ3 != null && (flashMobInfoStruct = interactStickerStructLJ3.flashMobInfo) != null) {
            MobUtilsKt.LJIJJLI(eventMapBuilderNewBuilder, flashMobInfoStruct);
        }
        if (interfaceC744940T3x.LJIIIIZZ() && StringExtKt.isNotNullOrEmpty(interfaceC744940T3x.getEditReportModel().getShootEnterFrom())) {
            eventMapBuilderNewBuilder.appendParam("shoot_enter_from", interfaceC744940T3x.getEditReportModel().getShootEnterFrom());
        }
        Integer trackerDeviceOrientationType = interfaceC744940T3x.getEditContextModel().getTrackerDeviceOrientationType();
        if (trackerDeviceOrientationType != null && trackerDeviceOrientationType.intValue() != -1) {
            eventMapBuilderNewBuilder.appendParam("lateral_record_type", trackerDeviceOrientationType.intValue());
        }
        Map<String, String> photoCountDownMobParams = interfaceC744940T3x.getEditContextModel().getPhotoCountDownMobParams();
        if (photoCountDownMobParams != null) {
            for (Map.Entry<String, String> entry4 : photoCountDownMobParams.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry4.getKey(), entry4.getValue());
            }
        }
        String strWl = interfaceC744940T3x.wl();
        if (!TextUtils.isEmpty(strWl)) {
            eventMapBuilderNewBuilder.appendParam("eraser_used_type", strWl);
        }
        MobUtilsKt.LJII(eventMapBuilderNewBuilder, interfaceC744940T3x);
        MobUtilsKt.LJFF(eventMapBuilderNewBuilder, interfaceC744940T3x);
        MobUtilsKt.LJJ(eventMapBuilderNewBuilder, interfaceC744940T3x);
        eventMapBuilderNewBuilder.appendParam("audio_cnt", interfaceC744940T3x.hq());
        eventMapBuilderNewBuilder.appendParam("sound_effect_cnt", interfaceC744940T3x.ms());
        if (TemplateFollowSupportCropHighLightTime.LIZ()) {
            VideoEditPageMobHelper.LIZLLL(eventMapBuilderNewBuilder, interfaceC744940T3x);
        }
        BrightnessKt.LIZ(eventMapBuilderNewBuilder, iLJFF, false, fragmentActivity);
        if (!EditorPerfOptSwitch.LIZ().getPublishEnterPageMobOpt() || Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Observable.create(new AOSubscribeS367S0200000_18(eventMapBuilderNewBuilder, interfaceC744940T3x, 3)).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<EventMapBuilder>() { // from class: X.0T43
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(EventMapBuilder t2) {
                    int i3;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    EditDuetModel editDuetModelPq = interfaceC744940T3x.Pq();
                    if (editDuetModelPq.isDuet()) {
                        EventMapBuilder eventMapBuilder = eventMapBuilderNewBuilder;
                        Integer materialMediaType = editDuetModelPq.getMaterialMediaType();
                        if (materialMediaType != null) {
                            eventMapBuilder.appendParam("duet_from_type", materialMediaType.intValue());
                        }
                        Integer duetCreateDuration = editDuetModelPq.getDuetCreateDuration();
                        if (duetCreateDuration != null) {
                            eventMapBuilder.appendParam("duet_create_duration", duetCreateDuration.intValue());
                        }
                        Boolean duetDefaultProp = editDuetModelPq.getDuetDefaultProp();
                        if (duetDefaultProp == null) {
                            i3 = 0;
                        } else if (Intrinsics.areEqual(duetDefaultProp, Boolean.TRUE)) {
                            i3 = 1;
                        } else if (Intrinsics.areEqual(duetDefaultProp, Boolean.FALSE)) {
                            i3 = 2;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        eventMapBuilder.appendParam("duet_default_prop", i3);
                    }
                    TrackExtKt$asTrackingContext$5 trackExtKt$asTrackingContext$5LJFF = C0T61.LJFF(interfaceC744940T3x);
                    final EventMapBuilder eventMapBuilder2 = eventMapBuilderNewBuilder;
                    CreativeMonitorExperiment.LJFF("enter_video_post_page", trackExtKt$asTrackingContext$5LJFF, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent$mobEnterPageMob$25$onNext$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder3) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder3;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam(eventMapBuilder2.builder());
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
            return;
        }
        if (interfaceC744940T3x.isImageEditMode() && interfaceC744940T3x.Jl() > 1) {
            interfaceC744940T3x.jm(eventMapBuilderNewBuilder);
        }
        EditDuetModel editDuetModelPq = interfaceC744940T3x.Pq();
        if (editDuetModelPq.isDuet()) {
            Integer materialMediaType = editDuetModelPq.getMaterialMediaType();
            if (materialMediaType != null) {
                eventMapBuilderNewBuilder.appendParam("duet_from_type", materialMediaType.intValue());
            }
            Integer duetCreateDuration = editDuetModelPq.getDuetCreateDuration();
            if (duetCreateDuration != null) {
                eventMapBuilderNewBuilder.appendParam("duet_create_duration", duetCreateDuration.intValue());
            }
            Boolean duetDefaultProp = editDuetModelPq.getDuetDefaultProp();
            if (duetDefaultProp == null) {
                i2 = 0;
            } else if (Intrinsics.areEqual(duetDefaultProp, Boolean.TRUE)) {
                i2 = 1;
            } else {
                if (!Intrinsics.areEqual(duetDefaultProp, Boolean.FALSE)) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = 2;
            }
            eventMapBuilderNewBuilder.appendParam("duet_default_prop", i2);
        }
        CreativeMonitorExperiment.LJFF("enter_video_post_page", C0T61.LJFF(interfaceC744940T3x), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent$mobEnterPageMob$28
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
    }

    public final PublishData x0() {
        return u0().a;
    }

    public final InterfaceC744940T3x t0() {
        return (InterfaceC744940T3x) this.g.getValue();
    }

    public final PublishPageParams u0() {
        return (PublishPageParams) this.b.getValue(this, l[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().startCacheTask();
        this.f.LIZJ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null) {
            interfaceC765020TsvLIZ.LJJJZ();
            DraftMobService.LIZ.LJ(3, Integer.valueOf(hashCode()), x0().getCreationId());
        }
        pJ0("enter_publish_image");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OtherLogicComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OtherLogicComponent.class, "saveStateManager", "getSaveStateManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/SaveStateManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(OtherLogicComponent.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(OtherLogicComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(OtherLogicComponent.class, "publishPageStateApi", "getPublishPageStateApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/pagestate/PublishPageStateApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void A0() {
        boolean z;
        C20350814dL gameTraceMonitor;
        String str;
        Anchor anchor = x0().getCommerceModel().getAnchor();
        if ((anchor != null || (anchor = x0().getMobData().getEditReportModel().getNonCommerceAnchor()) != null) && anchor.getSource() == 3) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (gameTraceMonitor = iLiveOuterServiceLLLLLLIL.getGameTraceMonitor()) != null) {
            if (z2) {
                str = "active_promote";
            } else {
                str = "passive_promote";
            }
            gameTraceMonitor.reportTraceEvent("video_promote", str, "publish_page_show", x0().getCreationId(), null, null, null, null, null);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Exception {
        boolean z;
        String str;
        C694510R5y c694510R5yT9;
        C694510R5y c694510R5yT92;
        super.onCreate();
        this.f.LIZIZ(new ALambdaS849S0100000_18(this, 204));
        Bundle bundleLIZ = this.f.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.h = jCurrentTimeMillis;
        this.k.LIZLLL(Long.valueOf(jCurrentTimeMillis));
        if (bundleLIZ != null) {
            z = bundleLIZ.getBoolean("key_is_permission_modified");
        } else {
            z = false;
        }
        this.i = z;
        C0T4K c0t4k = C0T4K.LIZIZ;
        PublishData publishDataX0 = x0();
        if (!(publishDataX0 instanceof EditModelPublishData)) {
            if (publishDataX0 instanceof CreationDataPublishData) {
                c0t4k.LIZ(new C0T4F(((CreationDataPublishData) publishDataX0).getCreationData()));
                if (EditorPerfOptSwitch.LIZ().getPublishEnterPageMobOpt()) {
                    ThreadExtensionKt.LIZIZ(new ALambdaS543S0200000_18(this, bundleLIZ, 15));
                } else {
                    s0(bundleLIZ);
                }
                AnchorNoteModel anchorNoteModelLJ = C0TEN.LJ(x0());
                PublishData publishDataX02 = x0();
                AnchorStage anchorStage = AnchorStage.START_PUBLISH;
                if (anchorNoteModelLJ != null && anchorNoteModelLJ.getLastFieldMapIsNullOrEmpty()) {
                    str = "add";
                } else {
                    str = "lose";
                }
                C0TEN.LIZ(publishDataX02, anchorStage, str, null);
                if (C0T4D.LIZ()) {
                    InterfaceC747030TBy interfaceC747030TBy = (InterfaceC747030TBy) this.e.getValue(this, l[4]);
                    if (interfaceC747030TBy != null && (c694510R5yT92 = interfaceC747030TBy.T9()) != null) {
                        c694510R5yT92.observe(this, new AObjectS288S0100000_18(this, 7));
                    }
                } else {
                    DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) this.d.getValue(this, l[3]);
                    if (draftAndPublishApi != null && (c694510R5yT9 = draftAndPublishApi.T9()) != null) {
                        c694510R5yT9.observe(this, new AObjectS288S0100000_18(this, 8));
                    }
                }
                C718210Rzc.LIZ(x0()).getPublishSafeModel().setEnterPublishPageTime(Long.valueOf(this.h));
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataX0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.InterfaceC746230T8w
    public final void wS0(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        CreativeMonitorExperiment.LJFF("leave_post_page", C0T61.LJFF(t0()), new ALambdaS17S1100100_18(this, action, System.currentTimeMillis() - this.h, 2));
    }

    public OtherLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, C761500TnF.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC748890TJc.class);
        this.d = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC747030TBy.class);
        this.f = ((C761500TnF) c680150QfKLIZ.getValue(this, l[1])).LIZ(SaveSateScene.OTHER_LOGIC);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 203));
        this.j = "OtherLogicComponent";
        this.k = new PublishPageStayTimer(0);
    }

    @Override // X.InterfaceC746230T8w
    public final void pJ0(String stepType) {
        Intrinsics.checkNotNullParameter(stepType, "stepType");
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(x0().getCreationId(), x0().getMobData().getEditReportModel().getEnterFrom(), x0().getMobData().getEditReportModel().getShootWay(), x0().getCommerceModel(), x0().getMicroAppData().getMicroAppModel(), x0().getPositionData().getPoiModel(), x0().getMobData().getEditReportModel().getNonCommerceAnchor(), stepType);
    }

    public final void s0(Bundle bundle) throws Exception {
        if (bundle == null) {
            try {
                if (C0T54.LJ(x0())) {
                    int iVideoWidth = t0().videoWidth();
                    int iVideoHeight = t0().videoHeight();
                    float fLJIIIIZZ = C704590Rde.LJIIIIZZ();
                    boolean z = false;
                    if (SettingsManager.getInstance().getIntValue("use_synthetic_hardcode", 0) == 1) {
                        z = true;
                    }
                    CreativeMonitorExperiment.LJIIJ("aweme_video_record_info", new AObjectS309S0100000_18(new C751140TRt(fLJIIIIZZ, iVideoWidth, iVideoHeight, z), 38));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.oth2.oth3", "enpagm", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e, "before_publish_mob_crash");
                if (!EditorPerfOptSwitch.LIZ().getPublishEnterPageMobCrashOpt()) {
                    throw e;
                }
                return;
            }
        }
        if (x0().getFromData().isFromDraft()) {
            CreativeMonitorExperiment.LJII("tool_performance_draft_to_publish", new ALambdaS902S0100000_18(this, 277));
        }
        z0(t0());
        A0();
    }

    @Override // X.InterfaceC746230T8w
    public final boolean VO0(String str, boolean z) {
        if (!z) {
            return false;
        }
        C2268221DjV.LIZ().LJJIIZ();
        boolean zLJIILLIIL = DraftServiceOld.LIZ.LJIILLIIL(x0());
        if (zLJIILLIIL) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().consumeReShootGuideIfAny(str);
        }
        return zLJIILLIIL;
    }
}
