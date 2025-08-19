package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.AbstractC2274651Dts;
import X.AbstractC694000R3z;
import X.C0R12;
import X.C0R40;
import X.C0RB5;
import X.C0RBG;
import X.C0RE6;
import X.C0RIB;
import X.C0RIC;
import X.C0RIE;
import X.C0RII;
import X.C0RIJ;
import X.C0RIL;
import X.C0RIM;
import X.C0RIN;
import X.C0RIT;
import X.C0RRW;
import X.C1278880jH9;
import X.C1339120kqJ;
import X.C1496380ovx;
import X.C1FEZ;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C429650GmG;
import X.C677540Qb7;
import X.C677990Qbq;
import X.C679200Qdn;
import X.C685610Qo8;
import X.C687690QrU;
import X.C690140QvR;
import X.C690170QvU;
import X.C690190QvW;
import X.C692320Qyx;
import X.C697600RHv;
import X.C697720RIh;
import X.C700720RTv;
import X.C701330RWe;
import X.C701580RXd;
import X.C701690RXo;
import X.C704300RdB;
import X.C756890Tfo;
import X.C756900Tfp;
import X.C841800WtT;
import X.HandlerC285110Azi;
import X.InterfaceC2274241DtD;
import X.InterfaceC429690GmK;
import X.InterfaceC429730GmO;
import X.InterfaceC429750GmQ;
import X.InterfaceC687550QrG;
import X.InterfaceC689680Quh;
import X.InterfaceC690160QvT;
import X.InterfaceC690560Qw7;
import X.InterfaceC693700R2v;
import X.InterfaceC694490R5w;
import X.InterfaceC697740RIj;
import X.InterfaceC765020Tsv;
import X.RunnableC683090Qk4;
import Y.ACallableS403S0100000_16;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.FixComposerRetakeRecreateRecordActivity;
import com.ss.android.ugc.aweme.property.RecordDelayConfig;
import com.ss.android.ugc.aweme.property.ToolDisableSupportRestore;
import com.ss.android.ugc.aweme.property.ToolPerformanceRecordPowerStatistic;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.property.bytebench.DowngradeForEffectPresetResource;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.config.RecordLegoExecutionStrategy;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraEffectFrameItem;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordStatus;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.util.AVRecordPowerMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.mob.StickerMob;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyManager;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.aweme.utils.RecordCacheType;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.utils.StartRecordProcessCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import com.ss.android.vesdk.runtime.VEMem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes9.dex */
public final class VideoRecordScene extends AbstractC2274651Dts implements InterfaceC429730GmO, C0RIB, InterfaceC429750GmQ, InterfaceC697740RIj, InterfaceC429690GmK, C0RIE, C0RII, InterfaceC693700R2v {
    public final ActivityCallbackRegisterLogicComponent a;
    public final RecordLogicCallbackComponent b;
    public Intent c;
    public final InterfaceC694490R5w d;
    public InterfaceC690560Qw7 e;
    public ObjectContainer f;
    public ShortVideoContext g;
    public final Lazy h;
    public long i;
    public FrameLayout j;
    public FrameLayout k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f12588m;
    public List<String> n;
    public boolean o;
    public RunnableC683090Qk4 p;
    public final C0RIC q;
    public FrameLayout r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f12589t;
    public boolean u;
    public boolean v;
    public final Lazy w;
    public List<StickerWrapper> x;
    public boolean y;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        C690170QvU.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0349  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 2108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene.LLJLIL(android.os.Bundle):void");
    }

    public final IFamiliarToolsServiceProxy LLJJJIL() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IFamiliarToolsServiceProxy) value;
    }

    public final HandlerC285110Azi LLJJL() {
        return (HandlerC285110Azi) this.h.getValue();
    }

    public final void LLJJJ() {
        InterfaceC2274241DtD interfaceC2274241DtDMo975getActivityDelegate = this.d.mo975getActivityDelegate();
        InterfaceC694490R5w interfaceC694490R5w = this.d;
        Intrinsics.checkNotNull(interfaceC694490R5w, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.switchable.api.delegate.IActivityFinishDelegate");
        interfaceC2274241DtDMo975getActivityDelegate.finish((C0R12) interfaceC694490R5w);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public final void LLJJIJIL() {
        if (requireActivity().isFinishing()) {
            return;
        }
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "addFragment PlanC");
        C0RB5.LIZ(this.r);
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.b;
        InterfaceC689680Quh interfaceC689680Quh = new InterfaceC689680Quh() { // from class: X.0RFu
            @Override // X.InterfaceC689680Quh
            public final void onPostStart() {
                AVPerformance.a.step("av_video_record_init", "VideoRecordScene#onPostStartEnd");
            }

            @Override // X.InterfaceC689680Quh
            public final void onPostResume() {
                if (!C699960RQx.LIZIZ) {
                    RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_UI_SHOW);
                }
                AVPerformance.a.step("av_video_record_init", "VideoRecordScene#onPostResumeEnd");
            }

            /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
            @Override // X.InterfaceC689680Quh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    Method dump skipped, instructions count: 319
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C697070RFu.LIZ():void");
            }
        };
        recordLogicCallbackComponent.getClass();
        recordLogicCallbackComponent.s.setValue(interfaceC689680Quh);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void LLJLLIL() {
        if (this.c != null) {
            Bundle bundle = new Bundle();
            bundle.putString("activity_id", this.c.getStringExtra("activity_id"));
            bundle.putString(MiPushMessage.KEY_TOPIC, this.c.getStringExtra(MiPushMessage.KEY_TOPIC));
            bundle.putString("task_token", this.c.getStringExtra("task_token"));
            ShortVideoContext shortVideoContext = this.g;
            if (shortVideoContext != null) {
                bundle.putInt("activity_video_type", shortVideoContext.X4);
            }
            SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().initTask(bundle, null);
        }
    }

    @Override // X.C0RII
    public final void onEnterAnimationComplete() {
        EditReportModel editReportModel;
        long longExtra = this.c.getLongExtra("extra_start_record_time", 0L);
        ShortVideoContext shortVideoContext = this.g;
        String str = null;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
            editReportModel = shortVideoContext.getEditReportModel();
        } else {
            editReportModel = null;
        }
        C690170QvU.LIZLLL("VideoRecordNewActivity_onEnterAnimationComplete", editReportModel, str, longExtra, System.currentTimeMillis());
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZJ(ScheduleType.ACTIVITY_ENTER_ANIMATION_END);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        C697600RHv.LIZ = false;
        this.b.g = false;
        VEMem.getInstance().uploadVirtualMemSize(1);
        InterfaceC690560Qw7 interfaceC690560Qw7 = this.e;
        if (interfaceC690560Qw7 != null) {
            interfaceC690560Qw7.Kt0(false);
        }
        if (ToolPerformanceRecordPowerStatistic.LIZ()) {
            boolean z = AVRecordPowerMonitor.LIZ;
            AVRecordPowerMonitor.LJFF(requireSceneContext(), "record");
        }
        C677990Qbq.LJ(this.g, "tool_record", "on_pause");
        AVPerformanceMonitor.LJIL("tool_record");
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        AVScreenAdaptPresenter.LJI();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        RecordFrameStageModel recordFrameStageModel;
        super.onStart();
        ShortVideoContext shortVideoContext = this.g;
        if (shortVideoContext != null && (recordFrameStageModel = shortVideoContext.getEditReportModel().getRecordFrameStageModel()) != null) {
            recordFrameStageModel.setActivityStartTime(System.currentTimeMillis());
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "VideoRecordScene#onStart");
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        StickerMob.LIZ(this.g);
        if (ToolPerformanceRecordPowerStatistic.LIZ()) {
            boolean z = AVRecordPowerMonitor.LIZ;
            AVRecordPowerMonitor.LJ(this.g);
            AVRecordPowerMonitor.LIZLLL(requireSceneContext(), "record");
        }
        ALSComponentMonitor.LIZIZ("record");
        if (RecordLegoExecutionStrategy.LIZ()) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.ACTIVITY_PAGE_CHANGE);
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "exit record page end degrade");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLLL() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r3.g
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L1b
            java.lang.String r2 = r0.getShootWay()
            if (r2 == 0) goto L1b
            int r0 = r2.hashCode()
            switch(r0) {
                case -2058746915: goto L1c;
                case -1731750228: goto L25;
                case -1707342593: goto L2e;
                case -1098262888: goto L37;
                case -1082966737: goto L40;
                case -728615316: goto L49;
                case -598677061: goto L52;
                case -147529506: goto L5b;
                case 3449699: goto L64;
                case 3524221: goto L6f;
                case 669986889: goto L7a;
                case 1402633315: goto L93;
                case 1599275680: goto L9d;
                default: goto L17;
            }
        L17:
            java.lang.String r1 = com.ss.android.ugc.aweme.sticker.model.FaceStickerBean.sCurPropSource
        L19:
            com.ss.android.ugc.aweme.sticker.model.FaceStickerBean.sCurPropSource = r1
        L1b:
            return
        L1c:
            java.lang.String r1 = "flash_mob_page"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L25:
            java.lang.String r1 = "single_song"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L2e:
            java.lang.String r1 = "flash_mob_topboard"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L37:
            java.lang.String r1 = "prop_reuse"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L40:
            java.lang.String r1 = "flash_mob_sticker"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L49:
            java.lang.String r1 = "prop_card"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L52:
            java.lang.String r1 = "flash_mob_recom_tag"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L5b:
            java.lang.String r1 = "flash_mob_topboard_feed"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L64:
            java.lang.String r0 = "prop"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L17
            java.lang.String r1 = "homepage_prop_maker"
            goto L19
        L6f:
            java.lang.String r0 = "scan"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L17
            java.lang.String r1 = "qr_code"
            goto L19
        L7a:
            java.lang.String r1 = "direct_shoot"
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r3.g
            if (r0 == 0) goto L91
            java.lang.String r0 = r0.d5
        L88:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L19
            java.lang.String r1 = "prop_plus_icon"
            goto L19
        L91:
            r0 = 0
            goto L88
        L93:
            java.lang.String r1 = "challenge"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L9d:
            java.lang.String r1 = "flash_mob_shoot_button"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene.LLJLLL():void");
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostResume() {
        String shootWay;
        int recordUIFirstFrameDelay;
        EditReportModel editReportModel;
        super.onPostResume();
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(301));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(302));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(303));
        ShortVideoContext shortVideoContext = this.g;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (RecordDelayConfig.LIZ().getRecordUIFirstFrameDelay() >= 0 && Intrinsics.areEqual(shootWay, "direct_shoot") && (recordUIFirstFrameDelay = RecordDelayConfig.LIZ().getRecordUIFirstFrameDelay()) > 0) {
            try {
                Thread.sleep(recordUIFirstFrameDelay);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.cam1.VideoRecordScene", "onPostResume", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Lazy lazy = EnableRecordEffectIconOpti.LIZ;
        if (EnableRecordEffectIconOpti.LJIIIZ) {
            new EffectIconPrefetchTask().LIZIZ(1);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        if (!this.y) {
            Disposable disposable = EffectIconLoaderEarlyManager.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            EffectIconLoaderEarlyManager.LIZJ = null;
            EffectIconLoaderEarlyManager.LIZIZ = null;
            EffectIconLoaderEarlyManager.LIZ = null;
            C0RBG.LIZ.clear();
            C0RBG.LIZIZ.clear();
            Activity activity = getActivity();
            int i = 0;
            if (activity != null) {
                VideoRecordPreferences videoRecordPreferences = (VideoRecordPreferences) new C841800WtT(i).LIZ(activity, VideoRecordPreferences.class);
                if (videoRecordPreferences.isFirstEnterRecordPage(true)) {
                    videoRecordPreferences.setFirstEnterRecordPage(false);
                }
            }
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            AVScreenAdaptPresenter.LJI();
            C2268221DjV.LIZ().LJJJJ().LIZ();
            C2317371Fga.LJII.LJJJJJL().LJ();
            C756890Tfo.LIZ().LIZJ();
            EventBus.getDefault().unregister(this);
            RuntimeBehaviorManager.LIZJ = false;
            RuntimeBehaviorManager.LIZLLL = false;
            RuntimeBehaviorManager.LJ = false;
            C701690RXo.LJ().LJI(null, false);
            C701690RXo.LJ().LIZLLL = null;
            C701690RXo.LJ().LJ = null;
            C701690RXo.LJ().LJFF = null;
            RecommendMusicModule.LIZ.getClass();
            RecommendMusicModule.LIZ();
            ((LinkedHashMap) C677540Qb7.LIZIZ).clear();
            ((LinkedHashMap) C677540Qb7.LIZ).clear();
            ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
            if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.cleanCommerceMaterial();
            }
            C2268221DjV.LIZ().getCommerceService().removeStarAtlasInfo();
            C701580RXd.LIZ = null;
            AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
            AVPerformanceMonitor.LJIIJJI("record");
            HashMap<String, Object> map = C697720RIh.LIZ.get(1);
            if (map != null) {
                map.clear();
            }
            C700720RTv.LIZJ();
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Context contextRequireSceneContext = requireSceneContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                largeTransaction.getClass();
                LargeTransaction.LIZ(contextRequireSceneContext);
            }
            C701690RXo.LJ().LIZIZ = false;
            ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().startCacheTask();
            LLJJJIL().getSocialShootSceneUtils().LIZ();
            C685610Qo8.LIZ = false;
            ShortVideoContext shortVideoContext = this.g;
            if (shortVideoContext != null) {
                shortVideoContext.b.j = C1FEZ.LIZ();
            }
            ShortVideoContext shortVideoContext2 = this.g;
            if (shortVideoContext2 != null) {
                shortVideoContext2.LJLLI("");
            }
            C690170QvU.LIZIZ(new C690190QvW("record"));
            if (DowngradeForEffectPresetResource.LIZ()) {
                C2317371Fga.LJIILJJIL.invalidate();
            }
            this.y = true;
            AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
            AsyncAIEffectUtils.LIZLLL = "";
            AsyncAIEffectUtils.LJFF = "";
            AsyncAIEffectUtils.LJI = "";
            AsyncAIEffectUtils.LJ = "";
            AsyncAIEffectUtils asyncAIEffectUtils2 = AsyncAIEffectUtils.LIZ;
            AsyncAIEffectUtils.LJII = null;
            AsyncAIEffectUtils.LJIIIIZZ = 0;
            AsyncAIEffectUtils.LIZIZ = "";
            AsyncAIEffectUtils.LIZJ = "";
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getLoadingActivityService().v7();
            LiveTabMobHelper.LIZIZ();
            Lazy lazy = StartRecordProcessCache.LIZIZ;
            StartRecordProcessCache.LIZ = 0L;
            StartRecordProcessCache.LIZJ = null;
            StartRecordProcessCache.LIZ().clear();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        InterfaceC687550QrG interfaceC687550QrG;
        String enterFrom;
        EditReportModel editReportModel;
        ScanParam scanParamLJJ;
        ShortVideoSegments shortVideoSegmentsLIZLLL;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        IEffectController effectController;
        boolean zLJJJ;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL02;
        IEffectController effectController2;
        RecordFrameStageModel recordFrameStageModel;
        String str;
        super.onResume();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null) {
            interfaceC765020TsvLIZ.LJJJZ();
            DraftMobService draftMobService = DraftMobService.LIZ;
            ShortVideoContext shortVideoContext = this.g;
            if (shortVideoContext != null) {
                str = shortVideoContext.F;
            } else {
                str = null;
            }
            draftMobService.LJ(1, Integer.valueOf(hashCode()), str);
        }
        if (C692320Qyx.LIZ()) {
            LLJJJ();
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        C1G59.LIZLLL(c1339120kqJ, "VideoRecordScene", " => onResume start");
        ShortVideoContext shortVideoContext2 = this.g;
        if (shortVideoContext2 != null && (recordFrameStageModel = shortVideoContext2.getEditReportModel().getRecordFrameStageModel()) != null) {
            recordFrameStageModel.setActivityResumeTime(System.currentTimeMillis());
        }
        C697600RHv.LIZ = true;
        C1G59.LIZLLL(c1339120kqJ, "VideoRecordScene", " => onResume end");
        if (this.g != null) {
            InterfaceC690560Qw7 interfaceC690560Qw7 = this.e;
            if (interfaceC690560Qw7 != null && (iCaptureSessionServiceL02 = interfaceC690560Qw7.l0()) != null && (effectController2 = iCaptureSessionServiceL02.getEffectController()) != null) {
                effectController2.pauseEffectAudio(false);
            }
            InterfaceC690560Qw7 interfaceC690560Qw72 = this.e;
            if (interfaceC690560Qw72 != null && (iCaptureSessionServiceL0 = interfaceC690560Qw72.l0()) != null && (effectController = iCaptureSessionServiceL0.getEffectController()) != null) {
                ShortVideoContext shortVideoContext3 = this.g;
                if (shortVideoContext3 != null) {
                    zLJJJ = shortVideoContext3.LJJJ();
                } else {
                    zLJJJ = false;
                }
                effectController.LJJIJIIJIL(zLJJJ);
            }
            ShortVideoContext shortVideoContext4 = this.g;
            if (shortVideoContext4 != null && (shortVideoSegmentsLIZLLL = shortVideoContext4.LIZLLL()) != null && !shortVideoSegmentsLIZLLL.isEmpty()) {
                BeautyInfoBuriedPoint.LIZIZ.clear();
                BeautyInfoBuriedPoint.LIZJ.clear();
            }
        }
        CreativePermissionManager.LJJIIJ();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "VideoRecordScene#onResumeStart");
            ShortVideoContext shortVideoContext5 = this.g;
            if (shortVideoContext5 != null) {
                C701330RWe.LIZ(shortVideoContext5);
            }
            ShortVideoContext shortVideoContext6 = this.g;
            if (shortVideoContext6 == null || (scanParamLJJ = shortVideoContext6.LJJ()) == null || !scanParamLJJ.a) {
                Lazy lazy = CreativePermissionMob.LIZ;
                Context contextRequireSceneContext = requireSceneContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                ShortVideoContext shortVideoContext7 = this.g;
                if (shortVideoContext7 != null && (editReportModel = shortVideoContext7.getEditReportModel()) != null) {
                    enterFrom = editReportModel.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                CreativePermissionMob.LIZLLL(contextRequireSceneContext, enterFrom);
            }
            C677990Qbq.LJ(this.g, "tool_record", "on_resume");
            C677990Qbq.LJI(this.g, "tool_record");
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().clearUploadFrameResult();
            if (ToolPerformanceRecordPowerStatistic.LIZ()) {
                boolean z = AVRecordPowerMonitor.LIZ;
                AVRecordPowerMonitor.LIZ(requireSceneContext(), "record", null);
            }
        } else {
            this.b.x.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        LLJJL().postDelayed(new Runnable() { // from class: X.0RHw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String selectedMethod;
                EditReportModel editReportModel2;
                ShortVideoContext shortVideoContext8 = this.a.g;
                if (shortVideoContext8 != null && (editReportModel2 = shortVideoContext8.getEditReportModel()) != null) {
                    selectedMethod = editReportModel2.getSelectedMethod();
                } else {
                    selectedMethod = null;
                }
                C428370GkC.LIZ(new C0CVC(selectedMethod));
            }
        }, 300L);
        ShortVideoContext shortVideoContext8 = this.g;
        if (shortVideoContext8 != null && shortVideoContext8.i5) {
            final WeakReference weakReference = new WeakReference(this);
            LLJJL().postDelayed(new Runnable() { // from class: X.0QTt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String shootWay;
                    String str2;
                    EditReportModel editReportModel2;
                    VideoRecordScene videoRecordScene = weakReference.get();
                    if (videoRecordScene != null && !videoRecordScene.requireActivity().isFinishing()) {
                        Activity activityRequireActivity = videoRecordScene.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                        ShortVideoContext shortVideoContext9 = this.g;
                        FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
                        FamiliarRecordPageUtil familiarRecordPageUtil2 = FamiliarRecordPageUtil.LIZJ;
                        Pair<String, String>[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("enter_from", "video_shoot_page");
                        String str3 = "";
                        if (shortVideoContext9 == null || (editReportModel2 = shortVideoContext9.getEditReportModel()) == null || (shootWay = editReportModel2.getShootWay()) == null) {
                            shootWay = "";
                        }
                        pairArr[1] = TuplesKt.to("shoot_way", shootWay);
                        pairArr[2] = TuplesKt.to("enter_method", "click_bubble");
                        if (shortVideoContext9 != null && (str2 = shortVideoContext9.F) != null) {
                            str3 = str2;
                        }
                        pairArr[3] = TuplesKt.to("creation_id", str3);
                        familiarRecordPageUtil2.LIZLLL(activityRequireActivity, pairArr);
                    }
                }
            }, 1000L);
            ShortVideoContext shortVideoContext9 = this.g;
            if (shortVideoContext9 != null) {
                shortVideoContext9.i5 = false;
            }
        }
        VEMem.getInstance().uploadVirtualMemSize(0);
        RunnableC683090Qk4 runnableC683090Qk4 = this.p;
        if (runnableC683090Qk4 != null) {
            runnableC683090Qk4.run();
        }
        this.p = null;
        InterfaceC690560Qw7 interfaceC690560Qw73 = this.e;
        if (interfaceC690560Qw73 != null) {
            interfaceC690560Qw73.Kt0(false);
        }
        if (this.v && this.g != null) {
            ObjectContainer objectContainer = this.f;
            if (objectContainer != null && (interfaceC687550QrG = (InterfaceC687550QrG) objectContainer.LJIILIIL(null, InterfaceC690560Qw7.class)) != null) {
                interfaceC687550QrG.CO0(C1496380ovx.LIZ("bpea-camera_tools_record_im_onresume_open"), true);
            }
            this.v = false;
        }
        ShortVideoContext shortVideoContext10 = this.g;
        if (shortVideoContext10 != null) {
            Intrinsics.checkNotNull(shortVideoContext10);
            if (shortVideoContext10.u1) {
                ShortVideoContext shortVideoContext11 = this.g;
                Intrinsics.checkNotNull(shortVideoContext11);
                DraftMonitorLog.LJIILL(shortVideoContext11.F, "S");
            }
        }
        this.b.g = true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClearMicroAppModelEvent(C0RIL c0ril) {
        ShortVideoContext shortVideoContext = this.g;
        if (shortVideoContext != null) {
            Intrinsics.checkNotNull(shortVideoContext);
            shortVideoContext.k4 = null;
        }
    }

    @Override // X.InterfaceC697740RIj
    public final void onTrimMemory(int i) {
        if (C679200Qdn.LIZIZ) {
            C2317371Fga.LIZJ.getClass();
            C1278880jH9.LIZ();
        }
    }

    @Subscribe
    public final void refreshRecordEvent(C0RIM c0rim) {
        this.b.o.LJI(new JediUnitEvent());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onQuitEvent(C0RIJ c0rij) {
        if (FixComposerRetakeRecreateRecordActivity.LIZ() && c0rij != null && c0rij.LIZ) {
            C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(getActivity());
        }
        LLJJJ();
    }

    public static void LLJJIJIIJIL(ShortVideoContext shortVideoContext) {
        ExtractFramesModel extractFramesModel;
        ExtraEffectFrameItem firstFrameWithEffect;
        String path = null;
        if (shortVideoContext != null && shortVideoContext.b.B != null && (extractFramesModel = shortVideoContext.b.B) != null && extractFramesModel.getFirstFrameWithEffect() != null) {
            ExtractFramesModel extractFramesModel2 = shortVideoContext.b.B;
            if (extractFramesModel2 != null && (firstFrameWithEffect = extractFramesModel2.getFirstFrameWithEffect()) != null) {
                path = firstFrameWithEffect.getPath();
            }
            if (!TextUtils.isEmpty(path)) {
                Task.callInBackground(new ACallableS403S0100000_16(shortVideoContext, 13));
            }
        }
    }

    @Override // X.C0RIE
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.b.H.setValue(Long.valueOf(System.currentTimeMillis()));
            this.b.E.setValue(new JediUnitEvent());
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = this.f12589t;
        int i2 = newConfig.screenWidthDp;
        if (i != i2) {
            this.f12589t = i2;
            AVScreenAdaptPresenter.LIZ.LIZJ(576, 1024, this.l);
        }
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordScene", "updateDeviceRotation: onConfigurationChanged");
        InterfaceC690560Qw7 interfaceC690560Qw7 = this.e;
        if (interfaceC690560Qw7 != null) {
            interfaceC690560Qw7.z3();
        }
        StartRecordProcessCache.LIZ = 0L;
        StartRecordProcessCache.LIZJ = null;
        for (RecordCacheType recordCacheType : RecordCacheType.values()) {
            StartRecordProcessCache.LIZ().remove(recordCacheType);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.remove("android:fragments");
        Bundle bundle = outState.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            outState.putParcelable("save_state_short_video_context", this.g);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            largeTransaction.getClass();
            LargeTransaction.LJIIL(contextRequireSceneContext, outState);
        }
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onEvent(C0RIN event) {
        EditReportModel editReportModel;
        Workspace workspace;
        ShortVideoContext shortVideoContext;
        Intrinsics.checkNotNullParameter(event, "event");
        CommerceModel commerceModel = event.LIZ;
        if (commerceModel != null && (shortVideoContext = this.g) != null) {
            shortVideoContext.L0 = commerceModel;
        }
        if (event.LIZIZ) {
            C701690RXo.LJ().LJI(null, false);
            ShortVideoContext shortVideoContext2 = this.g;
            if (shortVideoContext2 != null && (workspace = shortVideoContext2.b.j) != null) {
                workspace.V3();
            }
            ShortVideoContext shortVideoContext3 = this.g;
            if (shortVideoContext3 != null) {
                shortVideoContext3.LJLLI(null);
            }
        }
        CommentVideoModel commentVideoModel = event.LIZJ;
        if (commentVideoModel != null) {
            ShortVideoContext shortVideoContext4 = this.g;
            if (shortVideoContext4 != null) {
                shortVideoContext4.s = commentVideoModel;
            }
            this.b.A.setValue(new JediUnitEvent());
        }
        ShortVideoContext shortVideoContext5 = this.g;
        if (shortVideoContext5 != null) {
            shortVideoContext5.V0 = event.LIZLLL;
            shortVideoContext5.b1 = event.LJ;
            shortVideoContext5.p1 = event.LJFF;
        }
        NearbyModel nearbyModel = event.LJII;
        if (nearbyModel != null) {
            Intrinsics.checkNotNull(nearbyModel);
            if (TextUtils.isEmpty(nearbyModel.getDefaultCircleId())) {
                NearbyModel nearbyModel2 = event.LJII;
                Intrinsics.checkNotNull(nearbyModel2);
                nearbyModel2.setDouyinCircleId("");
                NearbyModel nearbyModel3 = event.LJII;
                Intrinsics.checkNotNull(nearbyModel3);
                nearbyModel3.setDouyinCircleName("");
            }
        }
        ShortVideoContext shortVideoContext6 = this.g;
        if (shortVideoContext6 != null && (editReportModel = shortVideoContext6.getEditReportModel()) != null) {
            editReportModel.setQuickSaveLocal(event.LJI);
        }
        ShortVideoContext shortVideoContext7 = this.g;
        if (shortVideoContext7 != null) {
            shortVideoContext7.k5 = event.LJII;
            shortVideoContext7.W = event.LJIIIIZZ;
        }
        this.b.D.setValue(new JediUnitEvent());
    }

    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        C0RIT c0ritLJJZZI;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        C1G59.LIZLLL(c1339120kqJ, "VideoRecordScene", "onNewIntent");
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(activity, intent, null);
        }
        if (intent.getBooleanExtra("extra_recreate_record_activity", false)) {
            if (intent.getBooleanExtra("is_duet_sing", false)) {
                C700720RTv.LIZJ();
                C700720RTv.LJIIIZ = false;
            }
            LLJJJ();
            intent.putExtra("extra_recreate_record_activity", false);
            C756900Tfp.LIZ().LJIIJJI(activity, intent);
            return;
        }
        if (intent.getBooleanExtra("extra_recreate_record_activity_for_lightning", false)) {
            LLJJJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        if (intent.getBooleanExtra("recreate_record_and_clear", false)) {
            C1G59.LJIILIIL(c1339120kqJ, "VideoRecordNewActivity isClear");
            if (!ToolVideoRecordFragment.LIZ()) {
                activity.setIntent(intent);
            }
            this.c = intent;
            Bundle extras = intent.getExtras();
            if (extras != null) {
                setArguments(extras);
            }
            int intExtra = intent.getIntExtra("translation_type", 0);
            if (intExtra != 3) {
                if (intExtra != 9) {
                    if (intExtra != 5) {
                        if (intExtra != 6) {
                            if (intExtra == 7) {
                                C0RRW.LIZIZ(7, requireActivity());
                            }
                        } else {
                            C0RRW.LIZIZ(6, requireActivity());
                        }
                    } else {
                        C0RRW.LIZIZ(5, requireActivity());
                    }
                } else {
                    C0RRW.LIZIZ(9, requireActivity());
                }
            } else {
                C0RRW.LIZIZ(3, requireActivity());
            }
            InterfaceC690560Qw7 interfaceC690560Qw7 = this.e;
            if (interfaceC690560Qw7 != null) {
                interfaceC690560Qw7.nw(RecordingSpeed.NORMAL);
            }
            this.b.q.setValue(new JediUnitEvent());
            ShortVideoContext shortVideoContext = this.g;
            if (shortVideoContext == null || (c0ritLJJZZI = C0RE6.LIZ(shortVideoContext)) == null) {
                c0ritLJJZZI = C2317371Fga.LJJIII.LJJZZI();
            }
            c0ritLJJZZI.LJFF().LIZJ(-1);
            LLJLIL(null);
            LLJJIJIL();
            this.b.r.setValue(new JediUnitEvent());
            return;
        }
        if (this.g != null) {
            return;
        }
        LLJLIL(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x05d9  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 1819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene.onActivityCreated(android.os.Bundle):void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.C0RIB
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            Map<String, String> map = CreativePermissionManager.LIZ;
            CreativeSecurityMonitorUtils.LIZJ(1, "request_permission_result", "");
            C2268221DjV.LIZ().LIZIZ().onRequestPermissionsResult(fragmentActivity, i, permissions, grantResults);
        }
        LLJJL().postDelayed(new Runnable() { // from class: X.0RIQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String shootWay;
                EditReportModel editReportModel;
                Activity activity2 = this.a.getActivity();
                if (activity2 != null && activity2.isFinishing()) {
                    return;
                }
                Activity activity3 = this.a.getActivity();
                if (activity3 != null && activity3.isDestroyed()) {
                    return;
                }
                ShortVideoContext shortVideoContext = this.a.g;
                if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                    shootWay = editReportModel.getShootWay();
                } else {
                    shootWay = null;
                }
                if (!"direct_shoot".equals(shootWay) || Build.VERSION.SDK_INT < 26) {
                    return;
                }
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService().openAddCameraWidgetPop(this.a.getActivity(), "video_shoot_page", "camera", "direct_shoot");
            }
        }, 300L);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Application application;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            C704300RdB.LIZIZ = application;
        }
        int i = 0;
        if (ToolsPreloadConfig.LIZIZ(true, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C687690QrU.LIZIZ(R.layout.__res_0x7f0d01a1, activityRequireActivity);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d01a1, container, false);
        }
        if (getResources().getConfiguration() != null) {
            i = getResources().getConfiguration().screenWidthDp;
        }
        this.f12589t = i;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root);
        this.j = frameLayout;
        this.b.e = frameLayout;
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oio);
        this.r = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oct);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public VideoRecordScene(ActivityCallbackRegisterLogicComponent activityCallbackRegisterApi, RecordLogicCallbackComponent recordLogic, Intent intent, InterfaceC694490R5w activityDelegate) {
        Intrinsics.checkNotNullParameter(activityCallbackRegisterApi, "activityCallbackRegisterApi");
        Intrinsics.checkNotNullParameter(recordLogic, "recordLogic");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activityDelegate, "activityDelegate");
        this.a = activityCallbackRegisterApi;
        this.b = recordLogic;
        this.c = intent;
        this.d = activityDelegate;
        if (ToolDisableSupportRestore.LIZ()) {
            disableSupportRestore();
            disableSceneRestore();
        }
        activityCallbackRegisterApi.xo().LIZIZ(this);
        ((C429650GmG) activityCallbackRegisterApi.i.getValue()).LIZIZ(this);
        activityCallbackRegisterApi.O4().LIZIZ(this);
        activityCallbackRegisterApi.sy0().LIZIZ(this);
        ((C429650GmG) activityCallbackRegisterApi.j.getValue()).LIZIZ(this);
        ((C429650GmG) activityCallbackRegisterApi.g.getValue()).LIZIZ(this);
        activityCallbackRegisterApi.DC().LIZIZ(this);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 310));
        this.i = -1L;
        this.n = new ArrayList();
        this.q = new C0RIC();
        this.s = true;
        this.u = true;
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(437));
        new ArrayList();
    }
}
