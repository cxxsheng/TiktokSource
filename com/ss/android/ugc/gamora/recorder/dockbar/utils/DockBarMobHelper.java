package com.ss.android.ugc.gamora.recorder.dockbar.utils;

import X.C0R23;
import X.C0RHL;
import X.C0RJ1;
import X.C0RJ2;
import X.C0RJG;
import X.C0TM6;
import X.C0TRM;
import X.C1080060e6T;
import X.C1289670jYY;
import X.C20844016ah;
import X.C2268221DjV;
import X.C422170GaC;
import X.C425370GfM;
import X.C687760Qrb;
import X.C692300Qyv;
import X.InterfaceC1393240mFb;
import X.InterfaceC419010GOi;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688860QtN;
import X.InterfaceC690860Qwb;
import X.InterfaceC690900Qwf;
import X.InterfaceC690940Qwj;
import android.content.Context;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreationModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DockBarMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        CreativeMonitorExperiment.LJII("lite_popup_show", new ALambdaS67S1000000_16("prop_redpacket", 45));
    }

    public static void LIZIZ(final int i, final String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.utils.DockBarMobHelper$mobShowTaskActivityWarnToast$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("toast_type", "2");
                creativeMobEvent.appendParam("task_id", taskId);
                creativeMobEvent.appendParam("business_type", i);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(ObjectContainer objectContainer, Context context, Boolean bool) {
        String commentId;
        String str;
        boolean z;
        String str2;
        String challengeTaskKey;
        String commentId2;
        String userId;
        Object objValueOf;
        Object objValueOf2;
        String relationToReply;
        Integer numValueOf;
        String enterMethod;
        String str3;
        String activityMobJson;
        int i;
        BizData bizData;
        BizDataSchemaCompat bizDataSchemaCompat;
        C0TM6 c0tm6Ri;
        InterfaceC690900Qwf function;
        Integer numValueOf2;
        C692300Qyv c692300QyvLu;
        FilterBean filterBean;
        C0TM6 c0tm6Ri2;
        InterfaceC690900Qwf function2;
        Effect currentEffect;
        String strLJJJJJ;
        VECameraFrameTime cameraFrameTime;
        InterfaceC1393240mFb interfaceC1393240mFbZ5;
        Integer numValueOf3;
        C692300Qyv c692300QyvLu2;
        FilterBean filterBean2;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        FlashMobInfoStruct flashMobInfoStruct;
        InteractStickerStruct flashMobStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str4;
        InteractStickerStruct flashMobStruct2;
        FlashMobInfoStruct flashMobInfoStruct3;
        String str5;
        InteractStickerStruct flashMobStruct3;
        FlashMobInfoStruct flashMobInfoStruct4;
        String str6;
        CreationModel creationModel;
        Integer creationMode;
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        String str7 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        linkedHashMap.put("enter_from", shootWay);
        CreativeMonitorExperiment.LJII("upload_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.utils.DockBarMobHelper$mobUpload$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(linkedHashMap);
                return Unit.INSTANCE;
            }
        });
        CommentVideoModel commentVideoModel = shortVideoContext.s;
        String strLIZIZ = ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ();
        QuestionInfoModel questionInfoModel = shortVideoContext.f12359t;
        if (questionInfoModel == null || (commentId = questionInfoModel.getQuestionId()) == null) {
            commentId = "";
        }
        if (commentVideoModel != null && commentVideoModel.getType() == 0) {
            str = UGCMonitor.EVENT_COMMENT;
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        if (commentVideoModel != null && commentVideoModel.getDeleted()) {
            z = true;
        } else {
            z = false;
        }
        String str8 = "0";
        if (z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        PublishExternalModel publishExternalModel = shortVideoContext.j5;
        if (publishExternalModel == null || (challengeTaskKey = publishExternalModel.getChallengeTaskKey()) == null) {
            challengeTaskKey = "";
        }
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilderNewBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", shortVideoContext.getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("publish_reason", shortVideoContext.getEditReportModel().getPublishReason());
        eventMapBuilderNewBuilder.appendParam("publish_task_key", challengeTaskKey);
        eventMapBuilderNewBuilder.appendParam("last_group_id", strLIZIZ);
        if (!CommentUtils.LIZJ(shortVideoContext)) {
            commentId2 = "";
        } else if (commentVideoModel != null) {
            commentId2 = commentVideoModel.getCommentId();
        } else {
            commentId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("reply_comment_id", commentId2);
        if (!CommentUtils.LIZJ(shortVideoContext)) {
            userId = "";
        } else if (commentVideoModel != null) {
            userId = commentVideoModel.getUserId();
        } else {
            userId = null;
        }
        eventMapBuilderNewBuilder.appendParam("reply_user_id", userId);
        if (!CommentUtils.LIZJ(shortVideoContext)) {
            objValueOf = "";
        } else if (commentVideoModel != null) {
            objValueOf = Integer.valueOf(commentVideoModel.getCommentRelationTag());
        } else {
            objValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
        if (!CommentUtils.LIZJ(shortVideoContext)) {
            objValueOf2 = "";
        } else if (commentVideoModel != null) {
            objValueOf2 = Integer.valueOf(commentVideoModel.getCommentSelf());
        } else {
            objValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", objValueOf2);
        if (!CommentUtils.LIZJ(shortVideoContext)) {
            relationToReply = "";
        } else if (commentVideoModel != null) {
            relationToReply = commentVideoModel.getRelationToReply();
        } else {
            relationToReply = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag_reply", relationToReply);
        if (!CommentUtils.LIZJ(shortVideoContext)) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("reply_object", str);
        if (CommentUtils.LIZJ(shortVideoContext)) {
            str7 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("is_retain_sticker", str7);
        if (CommentUtils.LIZJ(shortVideoContext)) {
            if (commentVideoModel != null) {
                commentId = commentVideoModel.getCommentId();
            } else {
                commentId = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("wenda_id", commentId);
        QuestionInfoModel questionInfoModel2 = shortVideoContext.f12359t;
        if (questionInfoModel2 != null) {
            numValueOf = Integer.valueOf(questionInfoModel2.getQuestionType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("wenda_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("content_type", shortVideoContext.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
        eventMapBuilderNewBuilder.appendParam("shoot_entrance", shortVideoContext.getEditReportModel().getShootEnterFrom());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", shortVideoContext.getEditReportModel().getShootEnterFrom());
        if (CommentUtils.LIZJ(shortVideoContext)) {
            if (commentVideoModel != null) {
                enterMethod = commentVideoModel.getEnterMethod();
            } else {
                enterMethod = null;
            }
        } else {
            enterMethod = "shoot_icon";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        if (!shortVideoContext.R6) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_slide_bar_show", str3);
        MobUtilsKt.LJIILL(eventMapBuilderNewBuilder, shortVideoContext);
        eventMapBuilderNewBuilder.appendParam("ai_upload_from_template_id", C1289670jYY.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("ai_upload_from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("ai_upload_last_group_id", C0RJG.LIZ);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str8 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_permission_layer", str8);
        eventMapBuilderNewBuilder.appendParam("prop_id", shortVideoContext.getEditReportModel().getCurrentEffect());
        String str9 = C687760Qrb.LIZ;
        eventMapBuilderNewBuilder.appendParam("tab_name", C687760Qrb.LIZIZ(shortVideoContext.x2));
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", shortVideoContext.d5);
        eventMapBuilderNewBuilder.appendParam(shortVideoContext.getEditReportModel().getCoreTrackParams());
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0TRM.LJIILL(shortVideoContext.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : shortVideoContext.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        C0TRM.LJIILLIIL(null, eventMapBuilderNewBuilder);
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null) {
            activityMobJson = editReportModel.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        C0TRM.LJIILJJIL(activityMobJson, eventMapBuilderNewBuilder);
        String enterFrom = shortVideoContext.getEditReportModel().getEnterFrom();
        if (Intrinsics.areEqual(enterFrom, "2023_618_fission")) {
            eventMapBuilderNewBuilder.appendParam("activity_name", "assist_publish_23618");
        } else if (Intrinsics.areEqual(enterFrom, "product_detail_fission")) {
            eventMapBuilderNewBuilder.appendParam("activity_name", "assist_publish_normal");
        }
        C1080060e6T.LJ(shortVideoContext.getSocialData().getSchoolId(), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 111));
        ShootPlaylistAnchorConfig shootPlaylistAnchorConfig = shortVideoContext.getEditReportModel().getShootPlaylistAnchorConfig();
        if (shootPlaylistAnchorConfig != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) shootPlaylistAnchorConfig.getPlaylistExtraLogMap());
        }
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (editReportModel2 != null && (creationModel = editReportModel2.getCreationModel()) != null && (creationMode = creationModel.getCreationMode()) != null) {
            eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode.intValue());
        }
        String str10 = shortVideoContext.m5;
        if (str10 != null && str10.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("from_prop_id", shortVideoContext.m5);
        }
        EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
        if (editReportModel3 != null && (flashMobStruct3 = editReportModel3.getFlashMobStruct()) != null && (flashMobInfoStruct4 = flashMobStruct3.flashMobInfo) != null && (str6 = flashMobInfoStruct4.inspirationId) != null) {
            eventMapBuilderNewBuilder.appendParam("inspire_id", str6);
        }
        EditReportModel editReportModel4 = shortVideoContext.getEditReportModel();
        if (editReportModel4 != null && (flashMobStruct2 = editReportModel4.getFlashMobStruct()) != null && (flashMobInfoStruct3 = flashMobStruct2.flashMobInfo) != null && (str5 = flashMobInfoStruct3.inspirationChannel) != null) {
            eventMapBuilderNewBuilder.appendParam("inspire_channel", str5);
        }
        EditReportModel editReportModel5 = shortVideoContext.getEditReportModel();
        if (editReportModel5 != null && (flashMobStruct = editReportModel5.getFlashMobStruct()) != null && (flashMobInfoStruct2 = flashMobStruct.flashMobInfo) != null && (str4 = flashMobInfoStruct2.inspirationType) != null) {
            eventMapBuilderNewBuilder.appendParam("inspire_type", str4);
        }
        InteractStickerStruct flashMobStruct4 = shortVideoContext.getEditReportModel().getFlashMobStruct();
        if (flashMobStruct4 != null && (flashMobInfoStruct = flashMobStruct4.flashMobInfo) != null) {
            MobUtilsKt.LJIJJLI(eventMapBuilderNewBuilder, flashMobInfoStruct);
        }
        C425370GfM.LIZ(eventMapBuilderNewBuilder, CreativeBizCoreMobEventName.CLICK_ALBUM_UPLOAD, shortVideoContext);
        Integer num = shortVideoContext.b.s.z;
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("duet_from_type", num.intValue());
        }
        Boolean bool2 = shortVideoContext.b.s.D;
        if (bool2 == null) {
            i = 0;
        } else if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            i = 1;
        } else if (Intrinsics.areEqual(bool2, Boolean.FALSE)) {
            i = 2;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        eventMapBuilderNewBuilder.appendParam("duet_default_prop", i);
        Creation creation = shortVideoContext.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (bizData instanceof BizDataCompat) {
            bizDataSchemaCompat = (BizDataSchemaCompat) bizData;
        } else {
            bizDataSchemaCompat = null;
        }
        if (bizDataSchemaCompat != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("click_upload_entrance")) != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLL(shortVideoContext, "click_upload_entrance"), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.utils.DockBarMobHelper$mobUpload$1$13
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
        Intrinsics.checkNotNull(shortVideoContext);
        C422170GaC.LIZ(shortVideoContext, "custom_click_upload_entrance");
        Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RHL c0rhl = (C0RHL) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
        Object objLJII2 = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R23 c0r23 = (C0R23) ((InterfaceC419010GOi) objLJII2).B41(C0R23.class);
        Object objLJII3 = objectContainer.LJII(null, InterfaceC687550QrG.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "get(...)");
        InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) objLJII3;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = interfaceC687550QrG.l0();
        Object objLJII4 = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) ((InterfaceC419010GOi) objLJII4).B41(InterfaceC690940Qwj.class);
        if (interfaceC690940Qwj != null) {
            Object objLJII5 = objectContainer.LJII(null, ShortVideoContext.class);
            Intrinsics.checkNotNullExpressionValue(objLJII5, "get(...)");
            ShortVideoContext shortVideoContext2 = (ShortVideoContext) objLJII5;
            if (c0r23 != null && (c692300QyvLu2 = c0r23.Lu()) != null && (filterBean2 = (FilterBean) c692300QyvLu2.getValue()) != null) {
                numValueOf3 = Integer.valueOf(filterBean2.getId());
            } else {
                numValueOf3 = null;
            }
            C0RJ1.LIZJ(shortVideoContext2, interfaceC687550QrG, c0rhl, numValueOf3, C0RJ2.LIZJ(interfaceC690940Qwj.z5().LJJ()), C0RJ2.LIZLLL(interfaceC690940Qwj.z5().LJIJJLI()), "click_upload", null, iCaptureSessionProtoServiceL0.getEffectController().LJJIJIIJI(), -1L);
        } else {
            Object objLJII6 = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII6, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC690860Qwb interfaceC690860Qwb = (InterfaceC690860Qwb) ((InterfaceC419010GOi) objLJII6).B41(InterfaceC690860Qwb.class);
            if (interfaceC690860Qwb == null || (c0tm6Ri = interfaceC690860Qwb.ri()) == null) {
                InterfaceC688860QtN interfaceC688860QtN = (InterfaceC688860QtN) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC688860QtN.class);
                if (interfaceC688860QtN != null && (function = interfaceC688860QtN.getFunction()) != null) {
                    c0tm6Ri = function.ri();
                } else {
                    c0tm6Ri = null;
                }
            }
            Object objLJII7 = objectContainer.LJII(null, ShortVideoContext.class);
            Intrinsics.checkNotNullExpressionValue(objLJII7, "get(...)");
            ShortVideoContext shortVideoContext3 = (ShortVideoContext) objLJII7;
            Object objLJII8 = objectContainer.LJII(null, InterfaceC687550QrG.class);
            Intrinsics.checkNotNullExpressionValue(objLJII8, "get(...)");
            InterfaceC687550QrG interfaceC687550QrG2 = (InterfaceC687550QrG) objLJII8;
            if (c0r23 != null && (c692300QyvLu = c0r23.Lu()) != null && (filterBean = (FilterBean) c692300QyvLu.getValue()) != null) {
                numValueOf2 = Integer.valueOf(filterBean.getId());
            } else {
                numValueOf2 = null;
            }
            C0RJ1.LIZJ(shortVideoContext3, interfaceC687550QrG2, c0rhl, numValueOf2, null, null, "click_upload", c0tm6Ri, iCaptureSessionProtoServiceL0.getEffectController().LJJIJIIJI(), -1L);
        }
        Object objLJII9 = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII9, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690940Qwj interfaceC690940Qwj2 = (InterfaceC690940Qwj) ((InterfaceC419010GOi) objLJII9).B41(InterfaceC690940Qwj.class);
        if (interfaceC690940Qwj2 == null || (interfaceC1393240mFbZ5 = interfaceC690940Qwj2.z5()) == null || (c0tm6Ri2 = interfaceC1393240mFbZ5.LJIILLIIL(false, false, false, null)) == null) {
            Object objLJII10 = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII10, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC690860Qwb interfaceC690860Qwb2 = (InterfaceC690860Qwb) ((InterfaceC419010GOi) objLJII10).B41(InterfaceC690860Qwb.class);
            if (interfaceC690860Qwb2 != null) {
                c0tm6Ri2 = interfaceC690860Qwb2.ri();
            } else {
                InterfaceC688860QtN interfaceC688860QtN2 = (InterfaceC688860QtN) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC688860QtN.class);
                if (interfaceC688860QtN2 != null && (function2 = interfaceC688860QtN2.getFunction()) != null) {
                    c0tm6Ri2 = function2.ri();
                } else {
                    c0tm6Ri2 = null;
                }
            }
        }
        Long lValueOf = null;
        Object objLJII11 = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII11, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII11).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null) {
            currentEffect = interfaceC688630Qt0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        IEffectController effectController = iCaptureSessionProtoServiceL0.getEffectController();
        if (effectController != null) {
            strLJJJJJ = effectController.LJJJJJ(0);
        } else {
            strLJJJJJ = null;
        }
        ICameraController cameraController = iCaptureSessionProtoServiceL0.getCameraController();
        if (cameraController != null) {
            cameraFrameTime = cameraController.getCameraFrameTime();
        } else {
            cameraFrameTime = null;
        }
        ICameraController cameraController2 = iCaptureSessionProtoServiceL0.getCameraController();
        if (cameraController2 != null) {
            lValueOf = Long.valueOf(cameraController2.getAvgExpTime(true));
        }
        ICameraController cameraController3 = iCaptureSessionProtoServiceL0.getCameraController();
        if (cameraController3 != null) {
            cameraController3.resetCameraFrameTime();
        }
        C0RJ1.LIZ(objectContainer, "exit_page", currentEffect, c0tm6Ri2, strLJJJJJ, cameraFrameTime, lValueOf);
    }
}
