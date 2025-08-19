package com.ss.android.ugc.aweme.editpageprepublish;

import X.C0IJ9;
import X.C0S1H;
import X.C0TEQ;
import X.C0TL4;
import X.C0TQJ;
import X.C207100kE;
import X.C207200kF;
import X.C2268221DjV;
import X.C3154014b;
import X.C351801Ib;
import X.C416000GCt;
import X.C426320Ggt;
import X.C545560LLb;
import X.C701730RXs;
import X.C702490RaG;
import X.C715310Ruw;
import X.C715360Rv1;
import X.C719710S4w;
import X.C748350THa;
import X.C749200TKh;
import X.C749400TLb;
import X.C756580TfJ;
import X.InterfaceC746200T8t;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import dmt.av.video.SynthesisSettingsResolverKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS3S0311000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class EditPagePrePublishController {
    public static final boolean LIZ;
    public static final long LIZIZ;
    public static volatile boolean LIZJ;
    public static String LIZLLL;
    public static String LJ;

    static {
        boolean zLJFF = LJFF();
        boolean z = !zLJFF;
        C0IJ9.LIZ("is_publish_busy_time", String.valueOf(z));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update ByteBench feature, is_publish_busy_time: ");
        sb.append(z);
        LJI(StringBuilderCache.release(sb));
        if (C3154014b.LIZ()) {
            zLJFF = true;
        }
        LIZ = zLJFF;
        LIZIZ = SettingsManager.getInstance().getIntValue("edit_page_pre_publish_start_delay", 1500);
    }

    @JvmStatic
    public static final synchronized boolean LJ() {
        if (!LIZ) {
            return false;
        }
        PublishTask prestartPublishTask = PublishScheduler.getPrestartPublishTask();
        if (prestartPublishTask == null || !prestartPublishTask.a.isEditPrePublish()) {
            return false;
        }
        PublishTask prestartPublishTask2 = PublishScheduler.getPrestartPublishTask();
        if (prestartPublishTask2 != null) {
            C351801Ib c351801Ib = new C351801Ib(SystemClock.uptimeMillis());
            C0TQJ c0tqj = prestartPublishTask2.f;
            if (c0tqj != null) {
                c0tqj.LIZIZ(c351801Ib);
            }
        }
        return true;
    }

    @JvmStatic
    public static final synchronized boolean LJFF() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        if (C207200kF.LIZ() < 0) {
            return true;
        }
        if (C207200kF.LIZ() < i && i < C207100kE.LIZ()) {
            return false;
        }
        if (C207200kF.LIZ() == i && ABManager.getInstance().getIntValue(true, "enable_pre_publish_start_m", 31744, 0) < i2) {
            return false;
        }
        if (i == C207100kE.LIZ()) {
            if (i2 < ABManager.getInstance().getIntValue(true, "enable_pre_publish_end_m", 31744, 0)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C748350THa c748350THa = C748350THa.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("editPage: ");
        sb.append(msg);
        c748350THa.LJIIJ(StringBuilderCache.release(sb));
    }

    public static void LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditContentMD5Change from:");
        sb.append(LIZLLL);
        sb.append(" to:");
        sb.append(str);
        LJI(StringBuilderCache.release(sb));
        LIZLLL = str;
    }

    public static void LJIILIIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needStartPrePublish from:");
        sb.append(LIZJ);
        sb.append(" to:");
        sb.append(z);
        LJI(StringBuilderCache.release(sb));
        LIZJ = z;
    }

    public static String LIZJ(C0S1H c0s1h) {
        String strLJJLIIIJJI;
        try {
            strLJJLIIIJJI = c0s1h.LJJLIIIJJI();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi18.edi19", "gcon2md5", "java/lang/Throwable", ProfileManager.VERSION);
            strLJJLIIIJJI = null;
        }
        if (strLJJLIIIJJI == null || StringsKt__StringsKt.isBlank(StringsKt__StringsKt.trim((CharSequence) strLJJLIIIJJI).toString())) {
            return null;
        }
        return strLJJLIIIJJI;
    }

    public static void LJII(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TryStart Failed, Reason:");
        sb.append(str);
        LJI(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mobTryStartEditPagePrePublishFailed Reason:");
        sb2.append(str);
        PublishPitayaHelper.LIZ(StringBuilderCache.release(sb2));
        LJIILIIL(false);
        CreativeMonitorExperiment.LJII("try_start_edit_page_pre_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$mobTryStartEditPagePrePublishFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", "failed");
                creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, str);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(String str, Function0 function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" start");
        LJI(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        function0.invoke();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" end dur:");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        LJI(StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final synchronized void LIZIZ(VideoPublishEditModel videoPublishEditModel, String str) {
        if (!LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelEditPagePrePublish detail:  ");
        sb.append(str);
        LJI(StringBuilderCache.release(sb));
        LJIILIIL(false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cancelEditPagePrePublish_");
        sb2.append(str);
        LIZ(StringBuilderCache.release(sb2), new ALambdaS194S1100000_18(videoPublishEditModel, str, 1));
    }

    public static final void LJIIJJI(C0S1H c0s1h, PublishModel publishModel) {
        if (!LIZJ) {
            LJII("cancel_before_start");
            return;
        }
        LJIIL(LIZJ(c0s1h));
        if (LIZLLL == null) {
            LJII("get_md5_failed");
            return;
        }
        LJI("TryStart Success");
        PublishPitayaHelper.LIZ("mobTryStartEditPagePrePublishSuccess");
        LJIILIIL(false);
        CreativeMonitorExperiment.LJII("try_start_edit_page_pre_publish", AFLambdaS367S0000000_13.get$arr$(62));
        PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.EDIT_PAGE, publishModel, "editPage");
    }

    public static String LIZLLL(VideoPublishEditModel videoPublishEditModel, C0S1H c0s1h) {
        List<ScanResultCrop> scanCrops;
        boolean z = true;
        if (VideoPublishEditModelExtKt.LJLIL(videoPublishEditModel)) {
            if (videoPublishEditModel.getFlashMobStruct() != null) {
                return "hasFlashMob";
            }
            EditScanModel editScanModel = videoPublishEditModel.getEditScanModel();
            if (editScanModel == null || (scanCrops = editScanModel.getScanCrops()) == null || !(!scanCrops.isEmpty())) {
                z = false;
            }
            if (z) {
                return "hasScanSticker";
            }
            if (!videoPublishEditModel.hasTextSticker() && VideoPublishEditModelExtKt.LJJJ(videoPublishEditModel) == 0) {
                return null;
            }
            return "hasSticker";
        }
        if (C719710S4w.LJIIIZ(new C0TEQ(videoPublishEditModel).LIZ()) == 0) {
            z = false;
        }
        if (z) {
            return "should_recode";
        }
        if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(videoPublishEditModel, false)) {
            return "need_transfer_canvas_to_image";
        }
        if (!videoPublishEditModel.isImageEditMode() && !VideoPublishEditModelExtKt.LJJZZI(videoPublishEditModel)) {
            if (videoPublishEditModel.getAdvanceEditorModel().isAdvancedEditDraft()) {
                return "advanced_edit";
            }
            if (c0s1h == null) {
                return "veEditor is null";
            }
            try {
                c0s1h.LJJIII();
                VEVideoEncodeSettings vEVideoEncodeSettingsLIZLLL = SynthesisSettingsResolverKt.LIZLLL(videoPublishEditModel, new SynthetiseResult(), null, c0s1h, null, null, false, false);
                int iLJJJJJ = c0s1h.LJJJJJ(vEVideoEncodeSettingsLIZLLL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ve_judge remuxErrorCode:");
                sb.append(iLJJJJJ);
                sb.append(" settings:");
                sb.append(vEVideoEncodeSettingsLIZLLL);
                LJI(StringBuilderCache.release(sb));
                LJI("EnableEditRecodeByteBench is disable");
                if (iLJJJJJ == 0) {
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ve_judge_");
                sb2.append(Math.abs(iLJJJJJ));
                return StringBuilderCache.release(sb2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi18.edi19", "isallsk", "java/lang/Throwable", ProfileManager.VERSION);
                return "ve_init_failed";
            }
        }
        return "image_publish";
    }

    @JvmStatic
    public static final synchronized void LJIIIIZZ(Activity activity, VideoPublishEditModel editModel, C0S1H c0s1h) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (!LIZ) {
            return;
        }
        Observable.timer(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18(editModel, activity, c0s1h, 6), 4));
    }

    @JvmStatic
    public static final synchronized void LJIILJJIL(Activity activity, VideoPublishEditModel editModel, C0S1H c0s1h) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (!LIZ) {
            LJI("ab close");
            return;
        }
        LJIILIIL(true);
        LJIIL(null);
        Observable.timer(LIZIZ, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18(activity, editModel, c0s1h, 7), 4));
    }

    public static void LJIIIZ(Activity activity, VideoPublishEditModel videoPublishEditModel, C0S1H c0s1h, boolean z) {
        if (!LIZJ) {
            LJII("cancel_before_start");
            return;
        }
        if (!LIZ) {
            LJII("edit pre_publish is disable");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJI("TryStart Start");
        CreativeMonitorExperiment.LJII("try_start_edit_page_pre_publish", AFLambdaS367S0000000_13.get$arr$(61));
        if (c0s1h == null) {
            LJII("null_start_veeditor");
            return;
        }
        int intValue = SettingsManager.getInstance().getIntValue("edit_page_pre_publish_min_file_dur", 16000);
        if (!VideoPublishEditModelExtKt.LJLIL(videoPublishEditModel) && intValue > 0 && c0s1h.getDuration() < intValue) {
            LJII("short_file_dur");
            return;
        }
        if (activity != null && !activity.isFinishing()) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if ((!privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled() || !privacyPermissionService.isWaterMarkChecked(null)) && C715360Rv1.LIZ()) {
                if (VideoPublishEditModelExtKt.LLD(videoPublishEditModel)) {
                    LJI("support vid publish ,do not pre publish");
                    LJII("vid publish,do not pre publish");
                    return;
                }
                if (VideoPublishEditModelExt.LJJIL(videoPublishEditModel)) {
                    LJII("im");
                    return;
                }
                if (videoPublishEditModel.isFromAppletPublish.booleanValue()) {
                    LJII("xi_gua");
                    return;
                }
                if (PublishScheduler.getPublishTaskListSize() != 0) {
                    LJII("in_publish");
                    return;
                }
                if (AutoRetryController.LIZLLL()) {
                    LJII("has_wait_retry");
                    return;
                }
                int iLIZ = C749200TKh.LIZ(activity, videoPublishEditModel);
                if (iLIZ != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not_pre_publish_and_type_is_");
                    sb.append(iLIZ);
                    LJII(StringBuilderCache.release(sb));
                    return;
                }
                if (LJ()) {
                    LIZIZ(videoPublishEditModel, "double_start_edit_pre");
                    LJII("double_start_edit_pre");
                    return;
                }
                if (!LIZJ) {
                    LJII("cancel_before_start");
                    return;
                }
                C715310Ruw.LIZLLL("edit_pre_publish_start", c0s1h, new ALambdaS901S0100000_17(videoPublishEditModel, 65));
                videoPublishEditModel.getPublishModel().setEditPageSaveLocal(false);
                String strLIZLLL = LIZLLL(videoPublishEditModel, c0s1h);
                if (strLIZLLL != null) {
                    LJII(strLIZLLL);
                    return;
                }
                LJIIL(null);
                boolean zLJFF = LJFF();
                boolean zLIZ = C3154014b.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("canUsePitaya isBusinessTime: ");
                sb2.append(!zLJFF);
                sb2.append(" pitayaEnable: ");
                sb2.append(zLIZ);
                PublishPitayaHelper.LIZ(StringBuilderCache.release(sb2));
                if (!zLJFF && zLIZ) {
                    PublishPitayaHelper.LIZ("edit realTry publish");
                    PublishPitayaHelper.LIZIZ(new C0TEQ(videoPublishEditModel).LIZ(), "editPage", new ALambdaS3S0311000_18(activity, iLIZ, videoPublishEditModel, c0s1h, z, 1));
                } else {
                    LJIIJ(activity, iLIZ, videoPublishEditModel, c0s1h, z);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryStartPrePublish end dur:");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                LJI(StringBuilderCache.release(sb3));
                return;
            }
            LJII("other_ab_close");
            return;
        }
        LJII("null_start_activity");
    }

    public static final void LJIIJ(final Activity activity, int i, final VideoPublishEditModel videoPublishEditModel, final C0S1H c0s1h, final boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        LJI("realStartPrePublish");
        boolean z5 = true;
        videoPublishEditModel.getPublishModel().setSaveModel(C749400TLb.LIZ(videoPublishEditModel.getPublishModel().getSaveModel(), 0, true));
        C702490RaG.LIZJ(C701730RXs.LIZJ(videoPublishEditModel), new C0TL4(videoPublishEditModel), Scene.PUBLISH, Scene.SEND_REQUEST);
        Bundle extras = activity.getIntent().getExtras();
        if (extras != null) {
            z2 = extras.getBoolean("extra_enter_from_live", false);
            z3 = extras.getBoolean("enter_record_from_other_platform", false);
            i2 = extras.getInt("extra_stick_point_type", 0);
            z4 = extras.getBoolean("silent_publish", false);
        } else {
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
        }
        int taskId = activity.getTaskId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createBundleParams mFromLive:");
        sb.append(z2);
        sb.append(" mFromOtherPlatform:");
        sb.append(z3);
        sb.append(" mStickPointType:");
        sb.append(i2);
        sb.append(" mSilentPublish:");
        sb.append(z4);
        LJI(StringBuilderCache.release(sb));
        InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(videoPublishEditModel);
        interfaceC746200T8tLIZ.LIZJ(z3, i2, z2, z4, videoPublishEditModel.isImageEditMode());
        MicroAppModel microAppModel = videoPublishEditModel.microAppModel;
        AVMusic aVMusic = videoPublishEditModel.miniAppShareBgm;
        int i3 = videoPublishEditModel.miniAppShareBgmStatusCode;
        EditGameModel editGameModel = videoPublishEditModel.getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        interfaceC746200T8tLIZ.LIZLLL(microAppModel, taskId, aVMusic, i3, editGameModel);
        interfaceC746200T8tLIZ.LIZIZ("publish_directly_finish", videoPublishEditModel.isFromCreatorWeekly);
        if (videoPublishEditModel.getPrivateType() != 1) {
            z5 = false;
        }
        interfaceC746200T8tLIZ.LIZIZ("extra_privateType", z5);
        final Bundle bundleBuild = interfaceC746200T8tLIZ.build();
        bundleBuild.putInt("pre_publish_type", i);
        if (videoPublishEditModel.fromDraft()) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0Gjw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String draftPrimaryKey = videoPublishEditModel.getDraftPrimaryKey();
                    Intrinsics.checkNotNullExpressionValue(draftPrimaryKey, "getDraftPrimaryKey(...)");
                    AwemeDraft awemeDraftQueryDraft = AVExternalServiceImpl.LIZ().draftService().queryDraft(1, draftPrimaryKey);
                    if (awemeDraftQueryDraft != null) {
                        if (z) {
                            AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(videoPublishEditModel, "to_publish");
                            awemeDraftLIZIZ.LLLLLLZ(awemeDraftQueryDraft.LJLJLLL());
                            awemeDraftQueryDraft = awemeDraftLIZIZ;
                        }
                        PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundleBuild);
                        publishModelLIZIZ.setDraft(awemeDraftQueryDraft);
                        publishModelLIZIZ.setEditPrePublish(true);
                        if (!activity.isFinishing()) {
                            EditPagePrePublishController.LJIIJJI(c0s1h, publishModelLIZIZ);
                            return;
                        } else {
                            EditPagePrePublishController.LJII("edit_page_finish");
                            return;
                        }
                    }
                    EditPagePrePublishController.LJII("can_not_find_draft_to_publish");
                }
            });
        } else {
            if (!C416000GCt.LIZ()) {
                C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft");
                final AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(videoPublishEditModel, "to_publish");
                PublishExtKt.LJIIIZ(awemeDraftLIZIZ, videoPublishEditModel);
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.LJIJJLI(false, new C426320Ggt<>(DraftSaveFrom.PRE_PUBLISH, awemeDraftLIZIZ, videoPublishEditModel, null), new IDraftSaveCallback() { // from class: X.0Gjv
                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveSuccess() {
                        C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft success");
                        PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundleBuild);
                        VideoPublishEditModel videoPublishEditModelLIZLLL = PublishExtKt.LIZLLL(awemeDraftLIZIZ, videoPublishEditModel, "VideoEditFragment");
                        if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(videoPublishEditModel, false)) {
                            videoPublishEditModelLIZLLL = C428310Gk6.LIZ(videoPublishEditModelLIZLLL);
                            C2268221DjV.LIZ().LJIIZILJ().LJJJJI(activity, videoPublishEditModelLIZLLL);
                        }
                        publishModelLIZIZ.setEditModel(videoPublishEditModelLIZLLL);
                        publishModelLIZIZ.setDraft(awemeDraftLIZIZ);
                        publishModelLIZIZ.setEditPrePublish(true);
                        if (!activity.isFinishing()) {
                            EditPagePrePublishController.LJIIJJI(c0s1h, publishModelLIZIZ);
                        } else {
                            EditPagePrePublishController.LJII("edit_page_finish");
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveFailed(String str) {
                        C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft failed");
                        EditPagePrePublishController.LJII("can_save_draft_to_publish");
                    }
                });
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1(videoPublishEditModel, bundleBuild, activity, c0s1h, null), 2, null);
        }
    }
}
