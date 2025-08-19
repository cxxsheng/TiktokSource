package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.AnonymousClass1164;
import X.C017S;
import X.C0GEE;
import X.C0GHA;
import X.C0GHI;
import X.C0QZ9;
import X.C0R66;
import X.C0SAL;
import X.C0SJ5;
import X.C0SLO;
import X.C0T4C;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0T61;
import X.C0T70;
import X.C0TCX;
import X.C0TEN;
import X.C0TEW;
import X.C0TH2;
import X.C0TIK;
import X.C0TKF;
import X.C0TL4;
import X.C0TLT;
import X.C0TMB;
import X.C0TQ4;
import X.C0TRM;
import X.C1080060e6T;
import X.C1289670jYY;
import X.C1339120kqJ;
import X.C1FTD;
import X.C20786516Fo;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C425370GfM;
import X.C427770GjE;
import X.C428370GkC;
import X.C535410KsS;
import X.C682360Qit;
import X.C701580RXd;
import X.C701690RXo;
import X.C701730RXs;
import X.C702490RaG;
import X.C715360Rv1;
import X.C718210Rzc;
import X.C746190T8s;
import X.C746210T8u;
import X.C749400TLb;
import X.C755570Tdg;
import X.C758310Ti6;
import X.InterfaceC744940T3x;
import X.InterfaceC746230T8w;
import X.InterfaceC746870TBi;
import X.InterfaceC748370THc;
import X.InterfaceC748890TJc;
import X.InterfaceC762820TpN;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommercePostStage;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.DealStaticToLiveTaskWhenPublish;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$PublishPageFinishingForbidPublishSwitch;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.publish.GoodsPublishModel;
import com.ss.android.ugc.aweme.services.publish.HotSpotTagPublishModel;
import com.ss.android.ugc.aweme.services.publish.LiveRecordChannelPublishModel;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.settings.SyncToTTXGWaringContentSettings;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsPermissionCheckExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.shortvideo.payment.model.CheckResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackExtension;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishFlashStickerHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishTaskError;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import com.ss.ugc.aweme.live.LiveModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS53S0500000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class PublishHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ToolsLogUtil.i(C0GHI.LIZIZ, "PublishHelper", msg);
    }

    public static Single LJI(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createServicePrePostCheckSingle$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                PublishHelper.LJIIJ("run-createServicePrePostCheckSingle");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C0TEW.LIZ(context, new ALambdaS849S0100000_18(emitter, (SingleEmitter<Unit>) 292), new ALambdaS543S0200000_18(objectRef, (Ref.ObjectRef<Dialog>) context, (Context) 23), new ALambdaS840S0100000_9(objectRef, (Ref.ObjectRef<Dialog>) ReportExperiment.MASK_REPORT), new ALambdaS849S0100000_18(emitter, (SingleEmitter<Unit>) 293));
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static Single LJII(final ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createShouldShowRedPacketPoiNoticeSingle$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PublishHelper.LJIIJ("run-createShouldShowRedPacketPoiNoticeSingle");
                Object objLJII = diContainer.LJII(null, PublishPageParams.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) diContainer.LJIILIIL(null, InterfaceC746870TBi.class);
                PublishData publishData = ((PublishPageParams) objLJII).a;
                if (!C0T54.LJ(publishData)) {
                    C0GEE.LIZIZ(it, Unit.INSTANCE);
                    return;
                }
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (interfaceC746870TBi != null) {
                    interfaceC746870TBi.hG0(PoiPublishModel.class, new ALambdaS902S0100000_18(booleanRef, 374));
                }
                if (C017S.LIZ(publishData.getMobData().getEditReportModel().getShootWay()) && !booleanRef.element) {
                    if (C682360Qit.LIZIZ(Keva.getRepo("activity").getLong("last_show_time_festival_poi", -1L))) {
                        C0GEE.LIZIZ(it, Unit.INSTANCE);
                        return;
                    } else {
                        Keva.getRepo("activity").storeLong("last_show_time_festival_poi", System.currentTimeMillis());
                        C0GEE.LIZ(it, PublishTaskError.ShouldShowRedPacketPoiNoticeError.INSTANCE);
                        return;
                    }
                }
                C0GEE.LIZIZ(it, Unit.INSTANCE);
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static Single LJIIIZ(final PublishData publishData) throws UnsupportedBranchException {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                final CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0T99
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Pair<PublishData, Boolean>> it) {
                        String capCutAfterCutCoverPath;
                        Intrinsics.checkNotNullParameter(it, "it");
                        PublishHelper.LJIIJ("run-createTransformPublishDataSingle");
                        if (CreationReviewerExtKt.LLZZZIL(creationData) && C2268221DjV.LIZ().LJIIZILJ().LJJII(creationData)) {
                            C2268221DjV.LIZ().LJIIZILJ().LJJIIZ(creationData);
                            C0GEE.LIZIZ(it, TuplesKt.to(C722060SDx.LIZIZ(creationData, null, null, 3), Boolean.TRUE));
                        } else if (CoverAutoCutFrameExp.LIZ() && C0TJ2.LJ(creationData) && (capCutAfterCutCoverPath = creationData.getEditorData().getCapCutAfterCutCoverPath()) != null && capCutAfterCutCoverPath.length() != 0) {
                            publishData.getPublishModel().setCoverImagePath(creationData.getEditorData().getCapCutAfterCutCoverPath());
                            C0GEE.LIZIZ(it, TuplesKt.to(publishData, Boolean.TRUE));
                        } else {
                            C0GEE.LIZIZ(it, TuplesKt.to(publishData, Boolean.FALSE));
                        }
                    }
                }).subscribeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNull(singleSubscribeOn);
                return singleSubscribeOn;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static Single LIZJ(Activity activity, PublishData publishData) throws UnsupportedBranchException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData).getCreationData();
                Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0GD6
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Unit> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PublishHelper.LJIIJ("run-createBindPhoneSingle");
                        C0GEE.LIZIZ(it, Unit.INSTANCE);
                    }
                }).subscribeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNull(singleSubscribeOn);
                return singleSubscribeOn;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static Single LIZLLL(final Activity activity, final PublishData publishData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createCheckAndUseExamineSingle$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                PublishHelper.LJIIJ("run-createCheckAndUseExamineSingle");
                PublicationExamineController.LIZIZ(activity, C718210Rzc.LIZ(publishData), true, new ALambdaS849S0100000_18(emitter, (SingleEmitter<Unit>) 291), AFLambdaS316S0000000_18.get$arr$(474));
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static Single LJIIIIZZ(final Context context, final ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createTitleSensitivityCheckSingle$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> emitter) {
                Integer numValueOf;
                LiveData<Pair<PermissionWrapper, C1FTD>> liveDataLq0;
                Pair<PermissionWrapper, C1FTD> value;
                PermissionWrapper first;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                PublishHelper.LJIIJ("run-createTitleSensitivityCheckSingle");
                String contentText = null;
                Object objLJII = diContainer.LJII(null, PublishPageParams.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                Object objLJII2 = diContainer.LJII(null, LoginManager.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
                LoginManager loginManager = (LoginManager) objLJII2;
                C0TMB c0tmb = (C0TMB) diContainer.LJIILIIL(null, C0TMB.class);
                InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) diContainer.LJIILIIL(null, InterfaceC746870TBi.class);
                PublishData publishData = ((PublishPageParams) objLJII).a;
                if (interfaceC746870TBi != null && (liveDataLq0 = interfaceC746870TBi.Lq0()) != null && (value = liveDataLq0.getValue()) != null && (first = value.getFirst()) != null) {
                    numValueOf = Integer.valueOf(first.getPermission());
                } else {
                    numValueOf = null;
                }
                C0TKF.LIZIZ = null;
                if (c0tmb != null) {
                    contentText = c0tmb.getContentText();
                }
                C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
                if (currentUser == null || !currentUser.isSecret()) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if (!privacyPermissionService.LJIIIZ(numValueOf) && !privacyPermissionService.LJJIII(numValueOf) && contentText != null && contentText.length() != 0 && SettingsManager.getInstance().getBooleanValue("allowed_post_prompts", false)) {
                        TitleSensitivityChecker titleSensitivityChecker = new TitleSensitivityChecker();
                        titleSensitivityChecker.LIZJ(contentText);
                        titleSensitivityChecker.LIZIZ();
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        titleSensitivityChecker.LIZLLL(new ALambdaS543S0200000_18(objectRef, (Ref.ObjectRef<Dialog>) context, (Context) 24), new ALambdaS840S0100000_9(objectRef, (Ref.ObjectRef<Dialog>) 241), new ALambdaS53S0500000_18(titleSensitivityChecker, (TitleSensitivityChecker) context, (Context) emitter, (SingleEmitter<Unit>) publishData, (PublishData) loginManager, (LoginManager) 1));
                        return;
                    }
                }
                C0GEE.LIZIZ(emitter, Unit.INSTANCE);
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0082 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0012, B:5:0x0059, B:6:0x0063, B:8:0x006c, B:11:0x0078, B:13:0x0082, B:19:0x00a7, B:20:0x00ab, B:22:0x00ba, B:24:0x00c4, B:25:0x00c7, B:15:0x008f, B:17:0x0093, B:27:0x00d6, B:28:0x00db), top: B:34:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008f A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0012, B:5:0x0059, B:6:0x0063, B:8:0x006c, B:11:0x0078, B:13:0x0082, B:19:0x00a7, B:20:0x00ab, B:22:0x00ba, B:24:0x00c4, B:25:0x00c7, B:15:0x008f, B:17:0x0093, B:27:0x00d6, B:28:0x00db), top: B:34:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0012, B:5:0x0059, B:6:0x0063, B:8:0x006c, B:11:0x0078, B:13:0x0082, B:19:0x00a7, B:20:0x00ab, B:22:0x00ba, B:24:0x00c4, B:25:0x00c7, B:15:0x008f, B:17:0x0093, B:27:0x00d6, B:28:0x00db), top: B:34:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.objectcontainer.ObjectContainer r14, final com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi.PublishFrom r15) {
        /*
            java.lang.String r2 = "get(...)"
            java.lang.String r0 = "diContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "from"
            r9 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "run-beforePublishMob"
            LJIIJ(r0)
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams> r0 = com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams.class
            r1 = 0
            java.lang.Object r12 = r14.LJII(r1, r0)     // Catch: java.lang.Exception -> Ldc
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams r12 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams) r12     // Catch: java.lang.Exception -> Ldc
            java.lang.Class<X.0Tj7> r0 = X.C758940Tj7.class
            java.lang.Object r13 = r14.LJII(r1, r0)     // Catch: java.lang.Exception -> Ldc
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)     // Catch: java.lang.Exception -> Ldc
            X.0Tj7 r13 = (X.C758940Tj7) r13     // Catch: java.lang.Exception -> Ldc
            java.lang.Class<X.0TMB> r0 = X.C0TMB.class
            java.lang.Object r11 = r14.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> Ldc
            X.0TMB r11 = (X.C0TMB) r11     // Catch: java.lang.Exception -> Ldc
            java.lang.Class<X.0TBi> r0 = X.InterfaceC746870TBi.class
            java.lang.Object r8 = r14.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> Ldc
            X.0TBi r8 = (X.InterfaceC746870TBi) r8     // Catch: java.lang.Exception -> Ldc
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi> r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi.class
            java.lang.Object r6 = r14.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi r6 = (com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi) r6     // Catch: java.lang.Exception -> Ldc
            java.lang.Class<X.0T8w> r0 = X.InterfaceC746230T8w.class
            java.lang.Object r2 = r14.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> Ldc
            X.0T8w r2 = (X.InterfaceC746230T8w) r2     // Catch: java.lang.Exception -> Ldc
            java.lang.Class<X.0T8o> r0 = X.InterfaceC746150T8o.class
            java.lang.Object r10 = r14.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> Ldc
            X.0T8o r10 = (X.InterfaceC746150T8o) r10     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r7 = r12.a     // Catch: java.lang.Exception -> Ldc
            X.0T3x r14 = X.C0TEN.LIZJ(r7)     // Catch: java.lang.Exception -> Ldc
            if (r2 == 0) goto L63
            java.lang.String r0 = "click_publish"
            r2.pJ0(r0)     // Catch: java.lang.Exception -> Ldc
            java.lang.String r0 = "publish"
            r2.wS0(r0)     // Catch: java.lang.Exception -> Ldc
        L63:
            com.bytedance.ies.ugc.appcontext.AppContextManager r5 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> Ldc
            android.content.Context r4 = r5.getApplicationContext()     // Catch: java.lang.Exception -> Ldc
            r2 = 0
            if (r6 == 0) goto L8d
            int r3 = r6.a10()     // Catch: java.lang.Exception -> Ldc
            java.lang.String r0 = r6.y50()     // Catch: java.lang.Exception -> Ldc
            if (r0 != 0) goto L78
        L76:
            java.lang.String r0 = ""
        L78:
            LJIIJJI(r14, r7, r4, r3, r0)     // Catch: java.lang.Exception -> Ldc
            LJIIL(r7, r14)     // Catch: java.lang.Exception -> Ldc
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData     // Catch: java.lang.Exception -> Ldc
            if (r0 == 0) goto L8f
            r0 = r7
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r0     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.getEditModel()     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJIJJ(r0)     // Catch: java.lang.Exception -> Ldc
            goto La5
        L8d:
            r3 = 0
            goto L76
        L8f:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData     // Catch: java.lang.Exception -> Ldc
            if (r0 == 0) goto Ld6
            r0 = r7
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r0     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJIJJLI(r0)     // Catch: java.lang.Exception -> Ldc
        La5:
            if (r11 == 0) goto Lab
            java.util.List r1 = r11.St0()     // Catch: java.lang.Exception -> Ldc
        Lab:
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJJII(r1, r14)     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJJI(r14)     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJJIIJ(r14)     // Catch: java.lang.Exception -> Ldc
            boolean r0 = X.C0T54.LJ(r7)     // Catch: java.lang.Exception -> Ldc
            if (r0 == 0) goto Lc7
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = X.C718210Rzc.LIZ(r7)     // Catch: java.lang.Exception -> Ldc
            boolean r0 = r0.isDynamicRecorder()     // Catch: java.lang.Exception -> Ldc
            if (r0 == 0) goto Lc7
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJJIIJZLJL(r14)     // Catch: java.lang.Exception -> Ldc
        Lc7:
            android.content.Context r1 = r5.getApplicationContext()     // Catch: java.lang.Exception -> Ldc
            java.lang.String r0 = "video_post_page"
            com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$beforePublishMob$2$3 r6 = new com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$beforePublishMob$2$3     // Catch: java.lang.Exception -> Ldc
            r6.<init>()     // Catch: java.lang.Exception -> Ldc
            com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJJIJ(r1, r14, r0, r2, r6)     // Catch: java.lang.Exception -> Ldc
            return
        Ld6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Ldc
            r0.<init>()     // Catch: java.lang.Exception -> Ldc
            throw r0     // Catch: java.lang.Exception -> Ldc
        Ldc:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.ui.com.ut.pub11"
            java.lang.String r2 = "bepubm"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "before_publish_mob_crash"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
            com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch$Config r0 = com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch.LIZ()
            boolean r0 = r0.getPublishTaskPublishMobCrashOpt()
            if (r0 != 0) goto Lfa
            throw r4
        Lfa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper.LIZ(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi$PublishFrom):void");
    }

    public static void LIZIZ(Activity activity, ObjectContainer diContainer) {
        BizData bizData;
        String callbackBusinessId;
        PublishCallback publishCallback;
        PublishCallbackExtension publishCallbackExtension;
        Callback callback;
        PublishCallbackExtension publishCallbackExtension2;
        BizDataCompat bizDataCompat;
        AigcInfoModel aigcInfoModel;
        AigcLivePhotoInfo aigcLivePhotoInfo;
        String taskId;
        int aiType;
        AigcLivePhotoInfo aigcLivePhotoInfo2;
        AigcLivePhotoInfo aigcLivePhotoInfo3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        LJIIJ("run-beforeQuickPublishOtherActions");
        PublishCallback publishCallback2 = null;
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        PublishPageParams publishPageParams = (PublishPageParams) objLJII;
        PublishData publishData = publishPageParams.a;
        C0TH2.LIZJ(publishData);
        ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ((FragmentActivity) activity, C0TEN.LJIILIIL(publishData));
        if (AVExternalServiceImpl.LIZ().infoService().shareContextInfo(C718210Rzc.LIZ(publishData)) != null) {
            C428370GkC.LIZ(new C0QZ9());
        }
        ((LinkedHashMap) C755570Tdg.LIZ).clear();
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (AILivePhotoEditToolbarExperiment.LIZIZ() && (aigcInfoModel = publishData.getAigcInfoModel()) != null && (aigcLivePhotoInfo = aigcInfoModel.getAigcLivePhotoInfo()) != null && aigcLivePhotoInfo.taskIsRunning()) {
            C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            AigcInfoModel aigcInfoModel2 = publishData.getAigcInfoModel();
            if (aigcInfoModel2 != null && (aigcLivePhotoInfo3 = aigcInfoModel2.getAigcLivePhotoInfo()) != null) {
                taskId = aigcLivePhotoInfo3.getTaskId();
            } else {
                taskId = null;
            }
            boolean z = !DealStaticToLiveTaskWhenPublish.LIZ();
            AigcInfoModel aigcInfoModel3 = publishData.getAigcInfoModel();
            if (aigcInfoModel3 != null && (aigcLivePhotoInfo2 = aigcInfoModel3.getAigcLivePhotoInfo()) != null) {
                aiType = aigcLivePhotoInfo2.getAiType();
            } else {
                aiType = 6;
            }
            c0ghaLIZIZ.LJIILJJIL(aiType, "publish", taskId, z, false);
        }
        C2317371Fga.LJJIII.LJJJJJ().clearCheckPoint();
        ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
        Creation composerData = publishPageParams.a.getComposerData();
        if (composerData != null) {
            bizData = composerData.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            callbackBusinessId = bizDataCompat.getCallbackBusinessId();
        } else {
            callbackBusinessId = null;
        }
        Callback callback2 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
        if (callback2 != null) {
            publishCallback = callback2.getPublishCallback();
        } else {
            publishCallback = null;
        }
        if ((publishCallback instanceof PublishCallbackExtension) && (publishCallbackExtension2 = (PublishCallbackExtension) publishCallback) != null) {
            publishCallbackExtension2.onStart(publishPageParams.a.getCreationId());
        }
        Creation composerData2 = publishPageParams.a.getComposerData();
        if (composerData2 != null && (callback = composerData2.getCallback()) != null) {
            publishCallback2 = callback.getPublishCallback();
        }
        if ((publishCallback2 instanceof PublishCallbackExtension) && (publishCallbackExtension = (PublishCallbackExtension) publishCallback2) != null) {
            publishCallbackExtension.onStart(publishPageParams.a.getCreationId());
        }
    }

    public static void LJIILJJIL(ObjectContainer diContainer, FragmentActivity activity) {
        String id;
        InterfaceC762820TpN interfaceC762820TpNLIZ;
        Mission mission;
        String type;
        Mission mission2;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        LJIIJ("run-publishPreActions");
        String taskId = null;
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) diContainer.LJIILIIL(null, InterfaceC748890TJc.class);
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) diContainer.LJIILIIL(null, DraftAndPublishApi.class);
        InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) diContainer.LJIILIIL(null, InterfaceC748370THc.class);
        PublishData publishData = ((PublishPageParams) objLJII).a;
        if (interfaceC748370THc != null) {
            C0T4E businessType = publishData.getBusinessType();
            if (businessType instanceof C0T52) {
                publishData.getBusinessType().getClass();
                str = "image_publish";
            } else if (businessType instanceof C0T4G) {
                publishData.getBusinessType().getClass();
                str = "video_publish";
            } else if (businessType instanceof C0T53) {
                publishData.getBusinessType().getClass();
                str = "slides_publish";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC748370THc.sk(str);
        }
        CreativeMonitorExperiment.LJII("performance_publish_click", new ALambdaS241S0300000_18(publishData, draftAndPublishApi, interfaceC748890TJc, 52));
        if (publishData.getLiveModel() != null) {
            LiveModel liveModel = publishData.getLiveModel();
            Intrinsics.checkNotNull(liveModel);
            if (Intrinsics.areEqual(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, liveModel.getLiveType())) {
                C2268221DjV.LIZ().LJJLL();
                C0TQ4 c0tq4 = C0TQ4.LIZ;
                LiveModel liveModel2 = publishData.getLiveModel();
                Intrinsics.checkNotNull(liveModel2);
                c0tq4.LIZLLL(liveModel2.getTrackExtras());
            }
        }
        if (C0T54.LJ(publishData)) {
            C0R66.LJIIIIZZ(diContainer, activity).getLifecycle().addObserver(C0TLT.c);
        }
        EventBus.getDefault().post(new VideoPublishEvent(true));
        C718210Rzc.LIZ(publishData).userClickPublishTime = System.currentTimeMillis();
        if (C0T54.LJ(publishData)) {
            if (publishData instanceof EditModelPublishData) {
                interfaceC762820TpNLIZ = C746190T8s.LIZ(((EditModelPublishData) publishData).getEditModel(), CommercePostStage.PUBLISH_START);
            } else if (publishData instanceof CreationDataPublishData) {
                final CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                CommercePostStage stage = CommercePostStage.PUBLISH_START;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(stage, "stage");
                HashMap<String, String> map = new HashMap<>();
                CommerceModel commerceModel = creationData.getCommerceModel();
                if (commerceModel != null) {
                    taskId = commerceModel.getTaskId();
                }
                CommerceModel commerceModel2 = creationData.getCommerceModel();
                String str2 = "";
                if (commerceModel2 == null || (mission2 = commerceModel2.getMission()) == null || (id = mission2.getId()) == null) {
                    id = "";
                }
                CommerceModel commerceModel3 = creationData.getCommerceModel();
                if (commerceModel3 != null && (mission = commerceModel3.getMission()) != null && (type = mission.getType()) != null) {
                    str2 = type;
                }
                if (!TextUtils.isEmpty(taskId)) {
                    map.put("mission_id", id);
                    map.put("mission_type", str2);
                    ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
                    if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                        iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.checkCommercePostParams(map);
                    }
                }
                interfaceC762820TpNLIZ = new InterfaceC762820TpN() { // from class: X.0TpJ
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0124 A[PHI: r1
                      0x0124: PHI (r1v8 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>) = 
                      (r1v7 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>)
                      (r1v7 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>)
                      (r1v10 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>)
                     binds: [B:44:0x00fc, B:49:0x0112, B:52:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x0126  */
                    @Override // X.InterfaceC762820TpN
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.util.List<X.C199G> LIZ() {
                        /*
                            Method dump skipped, instructions count: 565
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C762780TpJ.LIZ():java.util.List");
                    }
                };
            } else {
                throw new IllegalStateException();
            }
            ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
            if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 != null) {
                iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2.onPageReady(CommercePostStage.PUBLISH_START, interfaceC762820TpNLIZ);
            }
        }
        C718210Rzc.LIZ(publishData).getPublishSafeModel().setClickPublishBtnTime(Long.valueOf(System.currentTimeMillis()));
    }

    public static void LJIIL(PublishData publishData, InterfaceC744940T3x interfaceC744940T3x) {
        String strLJIIJJI;
        int i;
        boolean z;
        String imprPosition;
        Object creationMode;
        boolean z2;
        String strYq;
        String str;
        int i2;
        AICreationEditModel aiCreationEditModel;
        String effectExtra;
        Map<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        CreationModel creationModel;
        String passthoughOriginalEffectId;
        String passthoughEffectId;
        String passthoughEffectId2;
        if (!C0T54.LJ(publishData)) {
            return;
        }
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3x.LJJIIJZLJL();
        int iIntValue = tripleLJJIIJZLJL.getFirst().intValue();
        int iIntValue2 = tripleLJJIIJZLJL.getSecond().intValue();
        if (interfaceC744940T3x.Mo()) {
            strLJIIJJI = "";
        } else {
            strLJIIJJI = interfaceC744940T3x.LJIIJJI();
        }
        final EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("scene_id", 1004);
        eventMapBuilder.appendParam("creation_id", interfaceC744940T3x.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("group_id", "");
        eventMapBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilder.appendParam("music_selected_from", interfaceC744940T3x.Mq());
        eventMapBuilder.appendParam("content_type", interfaceC744940T3x.getContentType());
        eventMapBuilder.appendParam("download_type", "self");
        eventMapBuilder.appendParam("download_method", "download_with_publish");
        eventMapBuilder.appendParam("is_watermarked_self", !C715360Rv1.LIZ() ? 1 : 0);
        if (iIntValue + iIntValue2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilder.appendParam("is_multi_content", i);
        eventMapBuilder.appendParam("category_da", interfaceC744940T3x.Ej());
        eventMapBuilder.appendParam("shoot_way", interfaceC744940T3x.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilder.appendParam("music_id", interfaceC744940T3x.Nn());
        String str2 = "0";
        eventMapBuilder.appendParam("prop_rec_id", "0");
        String strQk = interfaceC744940T3x.qk();
        if (strQk == null) {
            strQk = "";
        }
        eventMapBuilder.appendParam("tab_type", strQk);
        eventMapBuilder.appendParam("prop_list", strLJIIJJI);
        C0T70.LIZIZ(eventMapBuilder, "enter_method", interfaceC744940T3x.getEditReportModel().getEnterMethod(), Intrinsics.areEqual(interfaceC744940T3x.getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        String canvasBaseColorType = interfaceC744940T3x.getEditReportModel().getCanvasBaseColorType();
        if (interfaceC744940T3x.getEditReportModel().getCanvasBaseColorType() != null) {
            z = true;
        } else {
            z = false;
        }
        C0T70.LIZIZ(eventMapBuilder, "color_type", canvasBaseColorType, z);
        eventMapBuilder.appendParam("last_group_id", interfaceC744940T3x.getEditContextModel().getLastGroupId());
        if (Intrinsics.areEqual("prop_card", interfaceC744940T3x.getEditReportModel().getShootWay())) {
            eventMapBuilder.appendParam("shoot_entrance", "prop_card");
            eventMapBuilder.appendParam("prop_list", interfaceC744940T3x.getEditReportModel().getPropListId());
        }
        if (!TextUtils.isEmpty(interfaceC744940T3x.Cn())) {
            eventMapBuilder.appendParam("prop_source", interfaceC744940T3x.Cn());
        }
        MobUtilsKt.LJJIIJZLJL(eventMapBuilder, interfaceC744940T3x);
        StickerInfo stickerInfoZi = interfaceC744940T3x.zi();
        if (stickerInfoZi == null || (imprPosition = stickerInfoZi.getImprPosition()) == null) {
            imprPosition = "";
        }
        eventMapBuilder.appendParam("prop_impr_position", imprPosition);
        eventMapBuilder.appendParam("shoot_entrance", C427770GjE.LIZ(C718210Rzc.LIZ(publishData), "shoot_entrance"));
        eventMapBuilder.appendParam("login_status", CreativeLoginDSLKt.LJI());
        C0TRM.LJIILJJIL(interfaceC744940T3x.getEditReportModel().getActivityMobJson(), eventMapBuilder);
        C0TRM.LJIILL(interfaceC744940T3x.getEditReportModel().getMusicPublishFrom(), eventMapBuilder);
        for (Map.Entry<String, String> entry : interfaceC744940T3x.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        SlideImageTemplateModel slideImageTemplateModelCr = interfaceC744940T3x.cr();
        if (slideImageTemplateModelCr != null) {
            eventMapBuilder.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
        }
        eventMapBuilder.appendParam("prop_selected_from", interfaceC744940T3x.Ll());
        CreationModel creationModel2 = interfaceC744940T3x.getEditReportModel().getCreationModel();
        if (creationModel2 == null || (creationMode = creationModel2.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilder.appendParam("creation_mode", creationMode);
        CreationModel creationModel3 = interfaceC744940T3x.getEditReportModel().getCreationModel();
        String passthoughOriginalEffectId2 = null;
        if (creationModel3 != null && (passthoughEffectId2 = creationModel3.getPassthoughEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughEffectId2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && (creationModel = interfaceC744940T3x.getEditReportModel().getCreationModel()) != null && (passthoughOriginalEffectId = creationModel.getPassthoughOriginalEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughOriginalEffectId)) {
            CreationModel creationModel4 = interfaceC744940T3x.getEditReportModel().getCreationModel();
            if (creationModel4 != null) {
                passthoughEffectId = creationModel4.getPassthoughEffectId();
            } else {
                passthoughEffectId = null;
            }
            CreationModel creationModel5 = interfaceC744940T3x.getEditReportModel().getCreationModel();
            if (creationModel5 != null) {
                passthoughOriginalEffectId2 = creationModel5.getPassthoughOriginalEffectId();
            }
            if (!Intrinsics.areEqual(passthoughEffectId, passthoughOriginalEffectId2)) {
                strYq = "0";
            } else {
                strYq = ProfileManager.VERSION;
            }
        } else {
            strYq = interfaceC744940T3x.Yq();
        }
        eventMapBuilder.appendParam("is_default_prop", strYq);
        MobUtilsKt.LIZ(eventMapBuilder, interfaceC744940T3x.rl());
        MobUtilsKt.LIZLLL(eventMapBuilder, interfaceC744940T3x);
        C0T4C.LIZLLL(eventMapBuilder, interfaceC744940T3x);
        C0T4C.LJ(eventMapBuilder, interfaceC744940T3x);
        MobUtilsKt.LJI(eventMapBuilder, interfaceC744940T3x);
        eventMapBuilder.appendParam("prop_type", interfaceC744940T3x.pr());
        if (!interfaceC744940T3x.isFromNotes() && !interfaceC744940T3x.isFromNotesWithoutSkip()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_note", str);
        if (interfaceC744940T3x.isFromNotesWithoutSkip()) {
            NoteMobUtils.LIZJ(eventMapBuilder, interfaceC744940T3x);
        }
        eventMapBuilder.appendParam("is_edit_adjustment", interfaceC744940T3x.nm() ? 1 : 0);
        eventMapBuilder.appendParam("is_edit_pinch", interfaceC744940T3x.fn() ? 1 : 0);
        int iAp = interfaceC744940T3x.Ap();
        eventMapBuilder.appendParam("emoji_sticker_cnt", iAp);
        if (iAp > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilder.appendParam("is_emoji_sticker", i2);
        Set<Map.Entry<String, String>> setEntrySet2 = interfaceC744940T3x.getEditReportModel().getCoreTrackParams().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet2) {
            Map.Entry entry2 = (Map.Entry) obj;
            if (!Intrinsics.areEqual(entry2.getKey(), "group_id") && !Intrinsics.areEqual(entry2.getKey(), "from_group_id")) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it.next();
            eventMapBuilder.appendParam((String) entry3.getKey(), (String) entry3.getValue());
        }
        if (interfaceC744940T3x.Ki()) {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_have_recommend_picture", str2);
        Map<String, Map<String, String>> presetTrackParamsForEvents = interfaceC744940T3x.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map = presetTrackParamsForEvents.get("download")) != null && (setEntrySet = map.entrySet()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : setEntrySet) {
                Map.Entry entry4 = (Map.Entry) obj2;
                if (!Intrinsics.areEqual(entry4.getKey(), "group_id") && !Intrinsics.areEqual(entry4.getKey(), "from_group_id")) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry5 = (Map.Entry) it2.next();
                eventMapBuilder.appendParam((String) entry5.getKey(), (String) entry5.getValue());
            }
        }
        C425370GfM.LIZ(eventMapBuilder, CreativeBizCoreMobEventName.DOWNLOAD, interfaceC744940T3x);
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = interfaceC744940T3x.rl();
        if (editPageSlideEffectMobModelRl != null && (aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel()) != null && (effectExtra = aiCreationEditModel.getEffectExtra()) != null) {
            eventMapBuilder.appendParam("effect_extra", effectExtra);
        }
        if (eventMapBuilder.containsKey("group_id")) {
            eventMapBuilder.appendParam("group_id", "");
        }
        eventMapBuilder.appendParam("is_advanced_edit", interfaceC744940T3x.Vq().isAdvancedEdit() ? 1 : 0);
        eventMapBuilder.appendParam(C0SLO.LIZ(interfaceC744940T3x.Vq()));
        C0T4C.LIZ(eventMapBuilder, interfaceC744940T3x);
        MobUtilsKt.LJFF(eventMapBuilder, interfaceC744940T3x);
        MobUtilsKt.LJJ(eventMapBuilder, interfaceC744940T3x);
        eventMapBuilder.appendParam("sound_effect_cnt", interfaceC744940T3x.ms());
        eventMapBuilder.appendParam("audio_cnt", interfaceC744940T3x.hq());
        CreativeMonitorExperiment.LJFF("download", C0T61.LJFF(interfaceC744940T3x), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$mobSaveLocal$8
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(com.bytedance.objectcontainer.ObjectContainer r16, com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi.PublishFrom r17) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper.LJIILLIIL(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi$PublishFrom):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v78, types: [T, java.lang.Boolean] */
    public static void LJIILL(Context context, ObjectContainer diContainer, DraftAndPublishApi.PublishFrom from) {
        boolean z;
        String contentText;
        TextExtraStruct textExtraStruct;
        String city;
        boolean zLIZJ;
        boolean zLIZJ2;
        VideoSyncStruct videoSyncStruct;
        boolean zLIZJ3;
        Pair<PermissionWrapper, C1FTD> value;
        C1FTD c1ftd;
        LiveModel liveModel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(from, "from");
        LJIIJ("run-savePublishData");
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        Intrinsics.checkNotNullExpressionValue(diContainer.LJII(null, LoginManager.class), "get(...)");
        C0TMB c0tmb = (C0TMB) diContainer.LJIILIIL(null, C0TMB.class);
        InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) diContainer.LJIILIIL(null, InterfaceC746870TBi.class);
        InterfaceC746230T8w interfaceC746230T8w = (InterfaceC746230T8w) diContainer.LJIILIIL(null, InterfaceC746230T8w.class);
        PublishData publishData = ((PublishPageParams) objLJII).a;
        if (AnchorsPermissionCheckExperiment.LIZ() && interfaceC746870TBi != null) {
            interfaceC746870TBi.AZ0();
        }
        C1080060e6T c1080060e6TLJJZ = C2268221DjV.LIZ().LJJZ();
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(publishData);
        if (from == DraftAndPublishApi.PublishFrom.BOTTOM_BAR_SCHOOL_CIRCLE) {
            z = true;
        } else {
            z = false;
        }
        c1080060e6TLJJZ.LIZ(baseShortVideoContextLIZ, z);
        C0TEN.LJIJ(publishData, MainBusinessContext.updateSDKShareContextWhenSaveOrPost(publishData.getFromData().isFromDraft(), C0TEN.LJIIJJI(publishData)));
        if (c0tmb != null) {
            c0tmb.xx(publishData.getPublishModel(), new ALambdaS955S0100000_18(publishData, 17));
        }
        AVChallenge aVChallenge = C701580RXd.LIZ;
        if (aVChallenge != null) {
            Intrinsics.checkNotNull(aVChallenge);
            ((C20844016ah) C2317371Fga.LJIILLIIL).LIZLLL(aVChallenge.cid, aVChallenge.challengeName);
        } else if (c0tmb != null && (contentText = c0tmb.getContentText()) != null && contentText.length() > 0 && (textExtraStruct = (TextExtraStruct) CollectionsKt___CollectionsKt.firstOrNull((List) c0tmb.St0())) != null) {
            ((C20844016ah) C2317371Fga.LJIILLIIL).LIZLLL(textExtraStruct.getCid(), textExtraStruct.getHashTagName());
        }
        if (C0T54.LJ(publishData) && interfaceC746870TBi != null) {
            interfaceC746870TBi.hG0(LiveRecordChannelPublishModel.class, new ALambdaS902S0100000_18(publishData, 375));
        }
        if (!publishData.getFromData().isFromDraft() && (liveModel = publishData.getLiveModel()) != null && liveModel.getPublishChannel() == 2) {
            if (publishData instanceof EditModelPublishData) {
                C2268221DjV.LIZ().LJIIZILJ().LJJJJZI(((EditModelPublishData) publishData).getEditModel());
            } else if (publishData instanceof CreationDataPublishData) {
                C2268221DjV.LIZ().LJIIZILJ().LJJJJJ(((CreationDataPublishData) publishData).getCreationData());
            } else {
                throw new IllegalStateException();
            }
        }
        if (C0T54.LJ(publishData)) {
            if (interfaceC746870TBi != null) {
                interfaceC746870TBi.hG0(GoodsPublishModel.class, new ALambdaS902S0100000_18(publishData, 376));
                interfaceC746870TBi.hG0(PoiPublishModel.class, new ALambdaS902S0100000_18(publishData, 377));
            }
        } else if (interfaceC746870TBi != null) {
            interfaceC746870TBi.hG0(PoiPublishModel.class, new ALambdaS902S0100000_18(publishData, 377));
        }
        PositionData positionData = publishData.getPositionData();
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null) {
            city = currentUser.getCity();
        } else {
            city = null;
        }
        positionData.setCity(city);
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.hG0(HotSpotTagPublishModel.class, new ALambdaS902S0100000_18(publishData, 378));
            LiveData<Pair<PermissionWrapper, C1FTD>> liveDataLq0 = interfaceC746870TBi.Lq0();
            if (liveDataLq0 != null && (value = liveDataLq0.getValue()) != null) {
                if (Intrinsics.areEqual(publishData.getQuickStoryModel().is24Story(), Boolean.TRUE)) {
                    c1ftd = new C1FTD(AwemePermissionModifierTag.BOTTOM_BAR_SAVE_DATA_BEFORE_STORY_PUBLISH, publishData.getCreationId(), C535410KsS.LIZIZ());
                } else {
                    c1ftd = new C1FTD(AwemePermissionModifierTag.BOTTOM_BAR_ACTION_TO_PUBLISH, publishData.getCreationId(), null);
                }
                if (value.getFirst().getPermission() != publishData.getEditPermissionModel().getPrivateType()) {
                    AnonymousClass1164.LIZIZ.LJIIL(c1ftd, Integer.valueOf(value.getFirst().getPermission()), Integer.valueOf(publishData.getEditPermissionModel().getPrivateType()), publishData.getQuickStoryModel().getStoryPermission(), publishData.getMobData().getEditReportModel().getShootWay());
                }
                publishData.getEditPermissionModel().update(value.getFirst(), c1ftd);
            }
        }
        C0T4E businessType = publishData.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData.getBusinessType().getClass();
            PublishModel publishModel = publishData.getPublishModel();
            UploadSaveModel saveModel = publishData.getPublishModel().getSaveModel();
            if (saveModel == null) {
                saveModel = new UploadSaveModel(false, false, null, null, 0, false, false, false, 0);
            }
            if (C746210T8u.LIZ()) {
                if (publishData instanceof EditModelPublishData) {
                    zLIZJ3 = C0TCX.LIZIZ(context, ((EditModelPublishData) publishData).getEditModel());
                } else if (publishData instanceof CreationDataPublishData) {
                    zLIZJ3 = C0TCX.LIZJ(((CreationDataPublishData) publishData).getCreationData(), context);
                } else {
                    throw new IllegalStateException();
                }
                saveModel.setSaveToAlbum(zLIZJ3);
                saveModel.setSaveLocal(zLIZJ3);
            } else {
                saveModel.setSaveLocal(false);
            }
            saveModel.setSaveType(1);
            publishModel.setSaveModel(saveModel);
        } else if (businessType instanceof C0T4G) {
            publishData.getBusinessType().getClass();
            publishData.getPublishModel().setSaveModel(C749400TLb.LIZ(publishData.getPublishModel().getSaveModel(), 0, false));
            UploadSaveModel saveModel2 = publishData.getPublishModel().getSaveModel();
            Intrinsics.checkNotNull(saveModel2);
            if (publishData instanceof EditModelPublishData) {
                zLIZJ2 = C0TCX.LIZIZ(context, ((EditModelPublishData) publishData).getEditModel());
            } else if (publishData instanceof CreationDataPublishData) {
                zLIZJ2 = C0TCX.LIZJ(((CreationDataPublishData) publishData).getCreationData(), context);
            } else {
                throw new IllegalStateException();
            }
            saveModel2.setSaveToAlbum(zLIZJ2);
            saveModel2.setSaveLocal(zLIZJ2);
        } else if (businessType instanceof C0T53) {
            publishData.getBusinessType().getClass();
            PublishModel publishModel2 = publishData.getPublishModel();
            UploadSaveModel saveModel3 = publishData.getPublishModel().getSaveModel();
            if (saveModel3 == null) {
                saveModel3 = new UploadSaveModel(false, false, null, null, 0, false, false, false, 0);
            }
            if (C746210T8u.LIZ()) {
                if (publishData instanceof EditModelPublishData) {
                    zLIZJ = C0TCX.LIZIZ(context, ((EditModelPublishData) publishData).getEditModel());
                } else if (publishData instanceof CreationDataPublishData) {
                    zLIZJ = C0TCX.LIZJ(((CreationDataPublishData) publishData).getCreationData(), context);
                } else {
                    throw new IllegalStateException();
                }
                saveModel3.setSaveToAlbum(zLIZJ);
                saveModel3.setSaveLocal(zLIZJ);
            } else {
                saveModel3.setSaveLocal(false);
            }
            saveModel3.setSaveType(1);
            publishModel2.setSaveModel(saveModel3);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        C0T4E businessType2 = publishData.getBusinessType();
        if (businessType2 instanceof C0T52) {
            publishData.getBusinessType().getClass();
            XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
            BaseShortVideoContext baseShortVideoContextLIZ2 = C718210Rzc.LIZ(publishData);
            xiguaVideoSyncHelper.getClass();
            if (!XiguaVideoSyncHelper.LJIIL(baseShortVideoContextLIZ2)) {
                publishData.getShareModel().setSyncPlatForms(null);
                XiguaVideoSyncHelper xiguaVideoSyncHelper2 = XiguaVideoSyncHelper.LIZ;
                BaseShortVideoContext baseShortVideoContextLIZ3 = C718210Rzc.LIZ(publishData);
                xiguaVideoSyncHelper2.getClass();
                XiguaVideoSyncHelper.LJIIIZ(baseShortVideoContextLIZ3);
            }
        } else {
            if (businessType2 instanceof C0T4G) {
                publishData.getBusinessType().getClass();
                XiguaVideoSyncHelper xiguaVideoSyncHelper3 = XiguaVideoSyncHelper.LIZ;
                BaseShortVideoContext baseShortVideoContextLIZ4 = C718210Rzc.LIZ(publishData);
                xiguaVideoSyncHelper3.getClass();
                if (XiguaVideoSyncHelper.LJI(baseShortVideoContextLIZ4) || zBooleanValue || C718210Rzc.LIZ(publishData).isDynamicRecorder() || (videoSyncStruct = publishData.getVideoSyncStruct()) == null || videoSyncStruct.getVideoSyncPermissionStruct() == null) {
                }
            } else if (businessType2 instanceof C0T53) {
                publishData.getBusinessType().getClass();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            publishData.getShareModel().setSyncPlatForms(null);
            XiguaVideoSyncHelper xiguaVideoSyncHelper22 = XiguaVideoSyncHelper.LIZ;
            BaseShortVideoContext baseShortVideoContextLIZ32 = C718210Rzc.LIZ(publishData);
            xiguaVideoSyncHelper22.getClass();
            XiguaVideoSyncHelper.LJIIIZ(baseShortVideoContextLIZ32);
        }
        if (interfaceC746870TBi == null || !interfaceC746870TBi.j3()) {
            PublishModel publishModel3 = publishData.getPublishModel();
            Intrinsics.checkNotNullParameter(publishModel3, "publishModel");
        }
        boolean z2 = publishData instanceof EditModelPublishData;
        if (z2) {
            ((EditModelPublishData) publishData).getEditModel();
        } else if (publishData instanceof CreationDataPublishData) {
            CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
            if (C0T54.LJ(publishData)) {
                PublishFlashStickerHelper.LIZ.getClass();
                InteractStickerStruct interactStickerStructLJ = PublishFlashStickerHelper.LJ(creationData);
                if (interactStickerStructLJ != null) {
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    InteractStickerData interactStickerData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getStickerData().getInteractStickerData();
                    if (interactStickerData == null) {
                        interactStickerData = new InteractStickerData(new CopyOnWriteArrayList());
                    }
                    ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getStickerData().setInteractStickerData(interactStickerData);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(interactStickerData.getPluginStickerStructs());
                    copyOnWriteArrayList.add(interactStickerStructLJ);
                    interactStickerData.setPluginStickerStructs(copyOnWriteArrayList);
                    publishData.getMobData().getEditReportModel().setFlashMobStruct(interactStickerStructLJ);
                }
                PublishFlashStickerHelper.LIZ();
            }
            C0SJ5.LIZIZ(creationData, C0SJ5.LIZ(creationData));
        } else {
            throw new IllegalStateException();
        }
        if (C0T54.LJ(publishData)) {
            C701690RXo.LJ().LJIIJ = false;
        }
        publishData.getMobData().getEditReportModel().setShootPreviousTab(C2317371Fga.LJJIII.getShootMobService().getShootPreviousTab());
        if (from != DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "QuickStory", "Story reset from real publish PublishHelper");
            publishData.getPublishModel().setFromShortCutPublish(false);
            publishData.getQuickStoryModel().set24Story(Boolean.FALSE);
            publishData.getQuickStoryModel().setFriendPanel(0);
        }
        if (interfaceC746230T8w != null) {
            EditReportModel editReportModel = publishData.getMobData().getEditReportModel();
            editReportModel.setPublishPageStayTimeFromCreate(interfaceC746230T8w.PU().LIZIZ());
            editReportModel.setPublishPageStayTimeFromPrePublish(interfaceC746230T8w.PU().LIZJ());
        }
        if (z2) {
            VideoPublishEditModel editModel = ((EditModelPublishData) publishData).getEditModel();
            C702490RaG.LIZJ(C701730RXs.LIZJ(editModel), new C0TL4(editModel), Scene.PUBLISH, Scene.SEND_REQUEST);
        } else if (publishData instanceof CreationDataPublishData) {
            CreationData creationData2 = ((CreationDataPublishData) publishData).getCreationData();
            C702490RaG.LIZJ(C701730RXs.LIZJ(creationData2), new C0TL4(creationData2), Scene.PUBLISH, Scene.SEND_REQUEST);
        } else {
            throw new IllegalStateException();
        }
        C0TEN.LIZ(publishData, AnchorStage.EXIT_PUBLISH, "mix", null);
        int iLJFF = BrightnessKt.LJFF(context);
        if (z2) {
            ((EditModelPublishData) publishData).getEditModel().screenBrightness = iLJFF;
        } else {
            if (publishData instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData).getCreationData().getPublishMobData().setScreenBrightness(iLJFF);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static void LJIILIIL(final boolean z, final String failedReason, final PublishData publishData, final long j) {
        Intrinsics.checkNotNullParameter(failedReason, "failedReason");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("publish_page_start_publish_action", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$mobStartPublishAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("success", str);
                creativeMobEvent.appendParam("failed_reason", failedReason);
                creativeMobEvent.appendParam("business_type", publishData.getBusinessType().LIZ);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("shoot_way", publishData.getMobData().getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("enter_from", publishData.getMobData().getEditReportModel().getEnterFrom());
                creativeMobEvent.appendParam("content_type", publishData.getMobData().getEditReportModel().getContentType());
                return Unit.INSTANCE;
            }
        });
    }

    public static Single LJ(final Activity activity, final ObjectContainer diContainer, final DraftAndPublishApi.PublishFrom from, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(from, "from");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0TC9
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                long jLongValue;
                long jCurrentTimeMillis;
                AbstractC428100Gjl abstractC428100GjlTn0;
                Intrinsics.checkNotNullParameter(it, "it");
                PublishHelper.LJIIJ("run-createPreCheckSingle");
                String musicCheckResult = null;
                Object objLJII = diContainer.LJII(null, PublishPageParams.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                final DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) diContainer.LJIILIIL(null, DraftAndPublishApi.class);
                InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) diContainer.LJIILIIL(null, InterfaceC748890TJc.class);
                Intrinsics.checkNotNullExpressionValue(diContainer.LJII(null, LoginManager.class), "get(...)");
                diContainer.LJIILIIL(null, C0TMB.class);
                InterfaceC428120Gjn interfaceC428120Gjn = (InterfaceC428120Gjn) diContainer.LJIILIIL(null, InterfaceC428120Gjn.class);
                PublishData publishData = ((PublishPageParams) objLJII).a;
                if (((Boolean) InfiniPublishExpOptExperiments$PublishPageFinishingForbidPublishSwitch.LIZ.getValue()).booleanValue() && (activity.isFinishing() || activity.isDestroyed())) {
                    C0GEE.LIZ(it, PublishTaskError.ActivityFinishError.INSTANCE);
                    return;
                }
                if (InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch.LIZ()) {
                    C0GEE.LIZ(it, PublishTaskError.NoNetworkError.INSTANCE);
                    return;
                }
                Long publicTime = publishData.getPublishModel().getPublicTime();
                if (publicTime != null) {
                    jLongValue = publicTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue > 0 && from == DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY) {
                    C0GEE.LIZ(it, PublishTaskError.ScheduledPublishFriendsDailyError.INSTANCE);
                    return;
                }
                TimeManager timeManager = TimeManager.INSTANCE;
                timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                Long lValueOf = Long.valueOf(timeManager.getCurrentTime());
                if (lValueOf.longValue() > 0) {
                    jCurrentTimeMillis = lValueOf.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                if (jLongValue > 0 && jLongValue < jCurrentTimeMillis + 1800000 && !z && !C0T54.LJFF(publishData)) {
                    C0GEE.LIZ(it, PublishTaskError.PublishTimeError.INSTANCE);
                    return;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = (T) Unit.INSTANCE;
                }
                callScope.getCallResult();
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = (T) Unit.INSTANCE;
                }
                callScope2.getCallResult();
                CallScope callScope3 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope3.getHasMatched()) {
                    callScope3.getCallResult().value = (T) Unit.INSTANCE;
                }
                callScope3.getCallResult();
                if (interfaceC748890TJc != null && !interfaceC748890TJc.GY0()) {
                    C0GEE.LIZ(it, PublishTaskError.CoverProducingError.INSTANCE);
                    return;
                }
                if (interfaceC428120Gjn != null && (abstractC428100GjlTn0 = interfaceC428120Gjn.tn0()) != null) {
                    if (abstractC428100GjlTn0 instanceof C428130Gjo) {
                        C0GEE.LIZ(it, PublishTaskError.MaterialsCheckingError.INSTANCE);
                        return;
                    } else if (abstractC428100GjlTn0 instanceof C428080Gjj) {
                        C0GEE.LIZ(it, new PublishTaskError.MaterialsCheckError(((C428080Gjj) abstractC428100GjlTn0).LIZ));
                        return;
                    }
                }
                if (HashTagCountLimitLevelExperiment.LIZIZ()) {
                    C0GEE.LIZ(it, PublishTaskError.HashTagCountError.INSTANCE);
                    return;
                }
                if (!CreativeLoginDSLKt.LJFF()) {
                    C0GEE.LIZ(it, PublishTaskError.NoLoginError.INSTANCE);
                    return;
                }
                if (C2317371Fga.LJIJI.isTeenModeOn()) {
                    C0GEE.LIZ(it, PublishTaskError.TeenModeForbidError.INSTANCE);
                    return;
                }
                ChargeContentModel chargeInfo = publishData.getPublishModel().getChargeInfo();
                if (chargeInfo != null && ChargeContentModelExtKt.isPaidToWatchEnabled(chargeInfo)) {
                    ChargeContentModel chargeInfo2 = publishData.getPublishModel().getChargeInfo();
                    if (chargeInfo2 != null) {
                        musicCheckResult = chargeInfo2.getMusicCheckResult();
                    }
                    if (Intrinsics.areEqual(musicCheckResult, CheckResult.NO_PASS.getValue())) {
                        C0GEE.LIZ(it, PublishTaskError.PaymentVideoMusicCheckError.INSTANCE);
                        return;
                    }
                }
                if (!C0T54.LJFF(publishData) && from != DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY) {
                    int iLIZ = SyncToTTXGWaringContentSettings.LIZ();
                    Activity activity2 = activity;
                    BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(publishData);
                    final DraftAndPublishApi.PublishFrom publishFrom = from;
                    if (C746300T9d.LIZ(iLIZ, activity2, baseShortVideoContextLIZ, new Runnable() { // from class: X.0TCE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DraftAndPublishApi draftAndPublishApi2 = draftAndPublishApi;
                            if (draftAndPublishApi2 != null) {
                                draftAndPublishApi2.zI(publishFrom);
                            }
                        }
                    })) {
                        C0GEE.LIZ(it, PublishTaskError.ShouldShowSyncWaringError.INSTANCE);
                        return;
                    }
                }
                C0GEE.LIZIZ(it, Unit.INSTANCE);
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1 A[PHI: r5
      0x00d1: PHI (r5v1 int) = (r5v0 int), (r5v4 int) binds: [B:37:0x00cd, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LJFF(android.app.Activity r9, com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r10, com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData r11, com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse r12) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "publishData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = X.C718210Rzc.LIZ(r10)
            X.0T8t r3 = com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt.LIZ(r0)
            r7 = 0
            if (r11 == 0) goto Lcc
            java.lang.Integer r0 = r11.h
            if (r0 == 0) goto Lcc
            int r5 = r0.intValue()
        L1d:
            java.lang.Boolean r0 = r11.f
            if (r0 == 0) goto Ld1
            boolean r4 = r0.booleanValue()
        L25:
            boolean r0 = X.C0T54.LJ(r10)
            if (r0 == 0) goto Lc9
            if (r11 == 0) goto Lc9
            java.lang.Boolean r1 = r11.i
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc9
            r6 = 1
        L38:
            r8 = r7
            r3.LIZJ(r4, r5, r6, r7, r8)
            boolean r0 = X.C0T54.LJ(r10)
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData r0 = r10.getMicroAppData()
            com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel r4 = r0.getMicroAppModel()
            int r5 = r9.getTaskId()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData r0 = r10.getMicroAppData()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r6 = r0.getMiniAppShareBgm()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData r0 = r10.getMicroAppData()
            int r7 = r0.getMiniAppShareBgmStatusCode()
            boolean r1 = r10 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData
            if (r1 == 0) goto Lb9
            r0 = r10
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.getEditModel()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel r8 = r0.getEditGameModel()
            java.lang.String r0 = "getEditGameModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
        L72:
            r3.LIZLLL(r4, r5, r6, r7, r8)
            if (r1 == 0) goto La5
            r0 = r10
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.getEditModel()
            boolean r1 = r0.isFromCreatorWeekly
        L80:
            java.lang.String r0 = "publish_directly_finish"
            r3.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r2 = r10.getEditPermissionModel()
            X.0T5o r1 = new X.0T5o
            java.lang.String r0 = r10.getCreationId()
            r1.<init>(r0)
            boolean r1 = X.C0TDB.LJI(r2, r1)
            java.lang.String r0 = "extra_privateType"
            r3.LIZIZ(r0, r1)
        L9b:
            if (r12 == 0) goto La0
            r3.LIZ(r12)
        La0:
            android.os.Bundle r0 = r3.build()
            return r0
        La5:
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto Ld4
            r0 = r10
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniTodoData r0 = r0.getTodoData()
            boolean r1 = r0.isFromCreatorWeekly()
            goto L80
        Lb9:
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto Lda
            r0 = r10
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel r8 = r0.getEditGameModel()
            goto L72
        Lc9:
            r6 = 0
            goto L38
        Lcc:
            r5 = 0
            if (r11 == 0) goto Ld1
            goto L1d
        Ld1:
            r4 = 0
            goto L25
        Ld4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        Lda:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper.LJFF(android.app.Activity, com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData, com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData, com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse):android.os.Bundle");
    }

    public static void LJIIJJI(final InterfaceC744940T3x interfaceC744940T3x, final PublishData publishData, final Context context, final int i, final String str) {
        CreativeMonitorExperiment.LJII("performance_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$mobPerformancePublish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String contentType;
                int i2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                eventMapBuilder2.appendParam("creation_id", interfaceC744940T3x.getEditContextModel().getCreationId());
                eventMapBuilder2.appendParam("shoot_way", interfaceC744940T3x.getEditReportModel().getShootWay());
                if (C0T54.LIZLLL(publishData)) {
                    contentType = "multi_photo";
                } else {
                    contentType = publishData.getMobData().getContentType();
                }
                eventMapBuilder2.appendParam("content_type", contentType);
                PublishData publishData2 = publishData;
                C0T4E businessType = publishData2.getBusinessType();
                int i3 = 0;
                if (businessType instanceof C0T52) {
                    publishData2.getBusinessType().getClass();
                    i2 = 10;
                } else if (businessType instanceof C0T4G) {
                    publishData2.getBusinessType().getClass();
                    i2 = 0;
                } else if (businessType instanceof C0T53) {
                    publishData2.getBusinessType().getClass();
                    i2 = CameraPositionSearchWaitTime.DEFAULT;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                eventMapBuilder2.appendParam("video_type", i2);
                C0T70.LIZIZ(eventMapBuilder2, com.bytedance.scene.Scene.SCENE_SERVICE, "video_publish_page", C0T54.LJ(publishData));
                long j = 1024;
                eventMapBuilder2.appendParam("memory_total_size_mb", (int) ((C0SAL.LIZ(context) / j) / j));
                eventMapBuilder2.appendParam("retry_publish", 0);
                C0T70.LIZIZ(eventMapBuilder2, "cover_time", String.valueOf(interfaceC744940T3x.getVideoCoverStartTimeInSeconds()), C0T54.LJ(publishData));
                eventMapBuilder2.appendParam("pre_publish_type", i);
                eventMapBuilder2.appendParam("publish_action_trace_id", str);
                eventMapBuilder2.appendParam("is_hd_video", interfaceC744940T3x.ks());
                eventMapBuilder2.appendParam("video_upload_type", 0);
                C0T70.LIZ(1, eventMapBuilder2, "is_infini", C718210Rzc.LIZIZ(publishData));
                NleCoverEditDraftModel nleCoverEditDraftModel = interfaceC744940T3x.getPublishModel().getNleCoverEditDraftModel();
                if (nleCoverEditDraftModel != null && C758310Ti6.LIZ(nleCoverEditDraftModel)) {
                    i3 = 1;
                }
                eventMapBuilder2.appendParam("is_legal_draft", i3);
                creativeMobEvent.appendParam(eventMapBuilder2.builder());
                return Unit.INSTANCE;
            }
        });
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("video_type", 10);
            jSONObject.put("retry_publish", 0);
            jSONObject.put("video_upload_type", C0T54.LJ(publishData) ? 1 : 0);
            TerminalMonitor.monitorStatusRate("user_publish_success_rate_parallel", -1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.pub11", "mperpub", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
