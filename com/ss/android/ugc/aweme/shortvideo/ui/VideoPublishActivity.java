package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0GHI;
import X.C0QLV;
import X.C0QNU;
import X.C0QZ9;
import X.C0S9H;
import X.C0TDB;
import X.C0TH7;
import X.C0TIJ;
import X.C0TIX;
import X.C0TJT;
import X.C0TQ4;
import X.C1180380giH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1473905j4;
import X.C1774640wAl;
import X.C1900810zSG;
import X.C19781212Kx;
import X.C1G59;
import X.C2268221DjV;
import X.C2274461DtZ;
import X.C2311141FRt;
import X.C2317371Fga;
import X.C428370GkC;
import X.C433820Gsz;
import X.C676810QZw;
import X.C679850Qeq;
import X.C701690RXo;
import X.C714340RtN;
import X.C745360T5n;
import X.C748930TJg;
import X.C749010TJo;
import X.C749040TJr;
import X.C756630TfO;
import X.C756890Tfo;
import X.C756900Tfp;
import X.InterfaceC1017790cU2;
import X.InterfaceC1901150zSo;
import X.InterfaceC679930Qey;
import X.InterfaceC701680RXn;
import X.InterfaceC720580S8f;
import Y.ACListenerS55S0100000_18;
import Y.AObjectS110S0000000_16;
import Y.AObjectS112S0000000_18;
import Y.AObjectS25S0000000_16;
import Y.AObjectS27S0000000_18;
import Y.AObjectS307S0100000_16;
import Y.AObjectS309S0100000_18;
import Y.AObjectS330S0200000_18;
import Y.AObjectS496S0100000_16;
import Y.AObjectS498S0100000_18;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.session.log.SessionEvent;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.event.CoverInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishEnterMobKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPageCurrentType;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.utils.InterceptEnterOldEditPage;
import com.ss.android.vesdk.runtime.VEMem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes11.dex */
public class VideoPublishActivity extends AppCompatActivity implements InterfaceC720580S8f, C0TIX, C0QLV {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12579t = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public C0TH7 e;
    public VideoPublishEditModel f;
    public boolean g;
    public int h;
    public boolean i;
    public boolean j;
    public ShareContext k;
    public List<AVMusic> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12580m;
    public PublishPageCurrentType n = PublishPageCurrentType.FROM_NORMAL;
    public long o;
    public final Intent p;
    public PublishPageAnimation q;
    public InterfaceC679930Qey r;
    public C1180380giH s;

    @Override // X.C0TIX
    public final View LLLLLLJ() {
        return this.d;
    }

    @Override // X.C0TIX
    public final View getBackView() {
        return this.a;
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.i;
    }

    @Override // X.C0TIX
    public final View LLLLIIIILLL() {
        if (this.f12580m) {
            return this.b;
        }
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        this.i = false;
        super.finish();
        PublishPageAnimation publishPageAnimation = this.q;
        if (publishPageAnimation != null) {
            publishPageAnimation.LIZJ(this);
        }
    }

    @Override // X.C0TIX
    public final void q1() {
        C0TH7 c0th7 = this.e;
        if (c0th7 != null) {
            c0th7.C2 = true;
            c0th7.wV();
        }
    }

    static {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.vid159", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public VideoPublishActivity() {
        new Object() { // from class: X.0TJs
            {
                Intrinsics.checkNotNullExpressionValue(Keva.getRepo("av_new_draft_keva"), "getRepo(...)");
            }
        };
        this.p = new Intent();
        this.r = null;
    }

    public static void a4() {
        PublishEnterMobKt.LIZ();
        SmartCompileModelSetting.LIZIZ();
        C2268221DjV.LIZ().getPublishService().LJIIZILJ();
    }

    public final boolean W3() {
        C0TH7 c0th7 = this.e;
        if (c0th7 != null && c0th7.L1) {
            Application application = C2317371Fga.LIZ;
            CreativeStyleToastFactory.LIZJ(application, application.getString(R.string.__res_0x7f116cb8));
            return true;
        }
        return false;
    }

    public final Intent Z3() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.p.getExtras() != null) {
            return this.p;
        }
        return getIntent();
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        if (this.s == null) {
            C2274461DtZ.LIZ(this, new AObjectS496S0100000_16(this, 29));
        }
        return this.s;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        VEMem.getInstance().uploadVirtualMemSize(5);
        C2311141FRt.LJ(this.f, "tool_video_publish", "on_pause");
        AVPerformanceMonitor.LJIL("tool_video_publish");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.i = false;
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("video_publish");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.o = System.currentTimeMillis();
        DraftMonitorLog.LIZIZ("VideoPublishActivity [onBackPressed]: finishAndCancelSynthetise");
        if (W3()) {
            return;
        }
        int intExtra = Z3().getIntExtra("fromDraft", 0);
        VideoPublishEditModel videoPublishEditModel = this.f;
        if (videoPublishEditModel != null && videoPublishEditModel.isDynamicRecorder()) {
            if (intExtra == 0) {
                c4();
            }
            finish();
            return;
        }
        if (intExtra == 0) {
            c4();
            finish();
            VideoPublishEditModel videoPublishEditModel2 = this.f;
            if (videoPublishEditModel2 != null && videoPublishEditModel2.isFromShareLink && this.k != null) {
                if (((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(this.k) && this.k.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH) {
                    ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(this, this.k);
                    return;
                }
                return;
            }
            return;
        }
        d4();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.o != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
            if (jCurrentTimeMillis < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                C679850Qeq.LIZ(jCurrentTimeMillis, "click_back_in_publish");
            }
            this.o = -1L;
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.vid159", "com_ss_android_ugc_aweme_shortvideo_ui_VideoPublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.vid159", "com_ss_android_ugc_aweme_shortvideo_ui_VideoPublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void d4() {
        if (NetworkUtils.isNetworkAvailable(getApplicationContext()) && this.f.canReStickDraft()) {
            String str = C1900810zSG.LIZ;
            ArrayList arrayList = new ArrayList();
            if (this.f.isMultiVideoEdit() && this.f.getCurMultiEditVideoRecordData() != null) {
                Iterator<MultiEditVideoSegmentRecordData> it = this.f.getCurMultiEditVideoRecordData().segmentDataList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().convertModel());
                }
            }
            if (!isFinishing()) {
                InterfaceC679930Qey interfaceC679930Qey = this.r;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.show();
                } else {
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder.LIZ.LIZJ = getString(R.string.__res_0x7f112123);
                    this.r = CreativeStyleProgressFactory.LIZ(this, 1013, creativeStyleProgressBuilder);
                }
            }
            final C749040TJr c749040TJr = new C749040TJr(this);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append(((MediaModel) arrayList.get(i)).getDuration());
                if (i < arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            C756890Tfo.LIZ().LIZLLL(getApplicationContext(), arrayList.size(), sb.toString(), arrayList, this.f.getEditContextModel().getCreationId(), new InterfaceC1901150zSo() { // from class: X.0TJq
                @Override // X.InterfaceC1901150zSo
                public final void LJ() {
                }

                @Override // X.InterfaceC1901150zSo
                public final void LJFF() {
                }

                @Override // X.InterfaceC1901150zSo
                public final void LIZ() {
                    ((C749040TJr) c749040TJr).LIZ();
                }

                @Override // X.InterfaceC1901150zSo
                public final void LIZIZ() {
                    ((C749040TJr) c749040TJr).LIZ();
                }

                @Override // X.InterfaceC1901150zSo
                public final void LIZLLL() {
                    ((C749040TJr) c749040TJr).LIZ();
                }

                @Override // X.InterfaceC1901150zSo
                public final void LJI() {
                    ((C749040TJr) c749040TJr).LIZ();
                }

                @Override // X.InterfaceC1901150zSo
                public final void LJII() {
                    ((C749040TJr) c749040TJr).LIZ();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1901150zSo
                public final void LIZJ(List<? extends AVMusic> list) {
                    this.LIZIZ.l = list;
                }
            }, 0);
            return;
        }
        Y3(null);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        VideoPublishEditModel videoPublishEditModel;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", new AObjectS110S0000000_16(9));
        super.onResume();
        AVPerformance.a.step("av_video_publish_first_frame", "VideoPublishActivity#onResumeStart");
        C2311141FRt.LJ(this.f, "tool_video_publish", "on_resume");
        C2311141FRt.LJII(this.f, "tool_video_publish");
        VideoPublishEditModel videoPublishEditModel2 = this.f;
        if (videoPublishEditModel2 != null && videoPublishEditModel2.getEditReportModel() != null && (this.f.getEditReportModel().getDraftId() > 0 || this.f.realFromDraft())) {
            DraftMonitorLog.LJIILL(this.f.getEditContextModel().getCreationId(), "P");
        }
        C0TH7 c0th7 = this.e;
        if (c0th7 != null && (videoPublishEditModel = c0th7.F) != null && videoPublishEditModel.isPoiOrderRate()) {
            this.c.setText(R.string.__res_0x7f116a79);
        }
        if (this.f != null) {
            InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2317371Fga.LJJIII.LJJJJJ();
            VideoPublishEditModel videoPublishEditModel3 = this.f;
            interfaceC701680RXnLJJJJJ.saveCheckPoint(videoPublishEditModel3, videoPublishEditModel3.getEditContextModel().getCreationId(), 1, false);
        }
        VEMem.getInstance().uploadVirtualMemSize(4);
        CameraVBoost.LIZIZ();
    }

    public final void c4() {
        C0TH7 c0th7 = (C0TH7) getSupportFragmentManager().findFragmentById(R.id.hkp);
        if (c0th7 == null) {
            return;
        }
        c0th7.PV("enter_video_edit_page");
        c0th7.fW();
        c0th7.onBackPressed();
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        PublishModel publishModel = videoPublishEditModel.getPublishModel();
        int iIsPrivate = videoPublishEditModel.isPrivate();
        POIModel pOIModel = videoPublishEditModel.getPOIModel();
        List<AVChallenge> challenges = videoPublishEditModel.getChallenges();
        DefaultSelectStickerPoi defaultSelectStickerPoi = videoPublishEditModel.defaultSelectStickerPoi;
        CoverInfo coverInfoResolveInfo = CoverInfo.resolveInfo(videoPublishEditModel);
        videoPublishEditModel.getStickerChallenge();
        C0TJT c0tjt = new C0TJT(publishModel, iIsPrivate, pOIModel, challenges, defaultSelectStickerPoi, coverInfoResolveInfo, videoPublishEditModel.compileProbeResult, videoPublishEditModel.publishExternalModel, videoPublishEditModel.nearbyModel, videoPublishEditModel.importInfoList, videoPublishEditModel.getShareModel(), videoPublishEditModel.microAppExtraInfo);
        int allowDownloadSetting = 0;
        if (videoPublishEditModel.commentVideoModel != null) {
            c0tjt.LJIJJLI = videoPublishEditModel.getEditPermissionModel().getShouldHideInMyWorks();
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("model.getEditPermissionModel().getShouldHideInMyWorks() = ");
            sb.append(videoPublishEditModel.getEditPermissionModel().getShouldHideInMyWorks());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        } else {
            c0tjt.LJIJJLI = false;
        }
        c0tjt.LJIL = videoPublishEditModel.getHasUserSelectCover().booleanValue();
        c0tjt.LJFF = videoPublishEditModel.getEditPermissionModel().getCommentSetting();
        c0tjt.LJIIIIZZ = videoPublishEditModel.getCommerceModel();
        if (videoPublishEditModel.getEditPermissionModel().getDownloadType() == null) {
            allowDownloadSetting = videoPublishEditModel.getEditPermissionModel().getAllowDownloadSetting();
        } else if (!"0".equals(videoPublishEditModel.getEditPermissionModel().getDownloadType())) {
            allowDownloadSetting = 3;
        }
        c0tjt.LJIIIZ = allowDownloadSetting;
        c0tjt.LJIILIIL = videoPublishEditModel.getEditPermissionModel().getShareToDailyType();
        c0tjt.LJIIJ = videoPublishEditModel.getEditPermissionModel().getDuetType();
        c0tjt.LJIIJJI = videoPublishEditModel.getEditPermissionModel().getCommentPermissionStatus();
        c0tjt.LJIIL = videoPublishEditModel.getEditPermissionModel().getDanType();
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.OLD_VIDEO_PUBLISH_ACTIVITY;
        c0tjt.LJIILJJIL = C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), editPermissionModel);
        c0tjt.LJIILL = C748930TJg.LIZLLL(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), videoPublishEditModel.getEditPermissionModel());
        c0tjt.LJIILLIIL = videoPublishEditModel.getEditPermissionModel().getAllowRecommend();
        c0tjt.LJJI = videoPublishEditModel.appletXiguaPublishSaveInfo;
        c0tjt.LJJIFFI = videoPublishEditModel.getAnchorNoteModel();
        c0tjt.LJJIIJZLJL = videoPublishEditModel.getSlideImageTemplateModel();
        c0tjt.LJJIIZ = videoPublishEditModel.getSlideGenericTemplateModel();
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(videoPublishEditModel.getEditContextModel().getCreationId(), videoPublishEditModel.getEditReportModel().getEnterFrom(), videoPublishEditModel.getEditReportModel().getShootWay(), videoPublishEditModel.getCommerceModel(), videoPublishEditModel.microAppModel, videoPublishEditModel.getPOIModel(), videoPublishEditModel.getEditReportModel().getNonCommerceAnchor(), "back_edit");
        EventBus.getDefault().post(c0tjt);
        C2268221DjV.LIZ().LJIIZILJ().LJIJJLI(BrightnessKt.LJFF(this), videoPublishEditModel, null, "video_publish", null);
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.i = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Z3();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, bundle);
        }
    }

    public final void X3(PublishPageCurrentType publishPageCurrentType) {
        int i = C749010TJo.LIZ[publishPageCurrentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                finish();
                return;
            }
            C2268221DjV.LIZ().LJJLL();
            C0TQ4.LIZIZ = true;
            C2268221DjV.LIZ().LJJLL();
            if (C19781212Kx.LIZ == 3) {
                C428370GkC.LIZ(new C0QZ9());
                finish();
                return;
            } else {
                Intent intent = new Intent();
                intent.setFlags(536870912);
                C756900Tfp.LIZ().LJIIJ(this, intent);
                return;
            }
        }
        C2268221DjV.LIZ().LJJLL();
        C0TQ4.LIZIZ = true;
        finish();
        CreativeMonitorExperiment.LJII("video_post_page_cancel", new AObjectS307S0100000_16(this, 13));
    }

    public final void Y3(List<AVMusic> list) {
        if (isFinishing()) {
            return;
        }
        C0TH7 c0th7 = (C0TH7) getSupportFragmentManager().findFragmentById(R.id.hkp);
        c0th7.PV("enter_video_edit_page");
        c0th7.fW();
        c0th7.onBackPressed();
        if (this.h != 9) {
            return;
        }
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        videoPublishEditModel.getEditImportModel().setEnableMusicSyncMode(!C676810QZw.LIZ(list));
        videoPublishEditModel.musicSyncMusicList = list;
        Intent intentLIZ = EditDraftIntentKtxKt.LIZ(this, videoPublishEditModel, this.h, null, "VideoPublishActivity.editDraft");
        String[] strArr = InterceptEnterOldEditPage.LIZ;
        new AObjectS27S0000000_18(7);
        AObjectS330S0200000_18 aObjectS330S0200000_18 = new AObjectS330S0200000_18(this, intentLIZ, 3);
        if (InterceptEnterOldEditPage.LIZ("VideoPublishActivity.editDraft")) {
            aObjectS330S0200000_18.invoke();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", new AObjectS110S0000000_16(20));
        C0QNU.LIZ("old_publish_page");
        if (!IExternalService.Companion.isInjected()) {
            super.onCreate(bundle);
            finish();
            return;
        }
        CreativeLoginDSLKt.LIZ(new AObjectS309S0100000_18(this, 24));
        AVPerformance.a.step("av_video_publish_first_frame", "VideoPublishActivity#onCreateStart");
        AVPerformanceMonitor.a.LJFF("video_publish");
        BrightnessKt.LIZLLL(this);
        super.onCreate(bundle);
        this.i = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d019d);
        this.a = (TextView) findViewById(R.id.anp);
        this.b = (TextView) findViewById(R.id.b5b);
        this.c = (TextView) findViewById(R.id.title);
        this.d = (TextView) findViewById(R.id.f_8_res_0x7f0a2d07);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.p;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        this.f = (VideoPublishEditModel) Z3().getSerializableExtra("args");
        this.g = Z3().getBooleanExtra("enter_record_from_other_platform", false);
        this.j = Z3().getBooleanExtra("extra_enter_from_live", false);
        this.h = Z3().getIntExtra("draft_to_edit_from", 0);
        this.k = (ShareContext) Z3().getSerializableExtra("extra_share_context");
        this.q = C714340RtN.LIZIZ(Z3(), C0S9H.LIZIZ());
        SessionEvent.LIZ(Z3(), "tools_intent_enter_publish");
        VideoPublishEditModel videoPublishEditModel = this.f;
        if (videoPublishEditModel == null) {
            new AObjectS27S0000000_18(5);
            C1G59.LJI(C0GHI.LIZIZ, "VideoPublishActivity onCreate error, model == null");
        } else {
            if (!CreativeRouterBlockManager.LIZ("VideoPublishActivity", videoPublishEditModel.getEditReportModel().getShootWay())) {
                finish();
                return;
            }
            Creation composerCreationData = IntentExtKt.getComposerCreationData(Z3());
            if (composerCreationData != null) {
                PublishComposer publish = composerCreationData.getPublish();
                if (publish != null) {
                    ComposerExt.LJIIL(publish, this.f);
                }
                BizData bizData = composerCreationData.getBizData();
                if (bizData != null) {
                    ComposerExt.LJIIIZ(bizData, this.f);
                }
            }
            VideoPublishEditModel videoPublishEditModel2 = this.f;
            if (!videoPublishEditModel2.isChangeMultiEditData() && !this.f.isChangeMultiTimeEditData()) {
                z = false;
            } else {
                z = true;
            }
            videoPublishEditModel2.isCropVideo = z;
            C0TIJ.LIZIZ(this.f.getEditContextModel().getActivityVideoType());
            VideoPublishEditModel videoPublishEditModel3 = this.f;
            Intrinsics.checkNotNullParameter(videoPublishEditModel3, "<this>");
            CommentVideoModel commentVideoModel = videoPublishEditModel3.commentVideoModel;
            if (commentVideoModel != null && commentVideoModel.getType() == 0) {
                this.c.setText(R.string.__res_0x7f11723e);
            }
            if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS112S0000000_18(3))).booleanValue()) {
                C2268221DjV.LIZ().LJJJJLL().initVESDK();
            }
            this.f.setRecommendStickerID(Z3().getStringExtra("recommend_sticker_according_to_music_id"));
            this.f.music = C701690RXo.LJ().LIZ;
            if (C433820Gsz.LIZ()) {
                this.c.setVisibility(8);
                findViewById(R.id.line).setVisibility(8);
            }
            int intExtra = Z3().getIntExtra("fromDraft", 0);
            if (intExtra == 0) {
                if (this.f.fromDraft()) {
                    this.n = PublishPageCurrentType.FROM_DRAFT_OTHER;
                    this.f12580m = true;
                }
                C05U6.LIZ(this.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJn
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View view) {
                        VideoPublishEditModel videoPublishEditModel4 = this.d.f;
                        if (videoPublishEditModel4 != null && videoPublishEditModel4.isDynamicRecorder()) {
                            this.d.c4();
                            this.d.finish();
                            return;
                        }
                        this.d.o = System.currentTimeMillis();
                        if (this.d.W3()) {
                            return;
                        }
                        CreativeMonitorExperiment.LJ("back_to_edit");
                        C2268221DjV.LIZ().getPoiService().LIZIZ();
                        this.d.c4();
                        this.d.finish();
                    }
                });
                if (this.f.fromDraft()) {
                    this.a.setText(R.string.__res_0x7f110bd5);
                }
                this.f.nationalTaskId = Z3().getStringExtra("task_id");
                this.f.tagId = Z3().getStringExtra("tag_id");
            } else {
                this.n = PublishPageCurrentType.FROM_DRAFT;
                this.a.setText(R.string.__res_0x7f110bd5);
                C1473905j4.LIZIZ(this.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJp
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View view) {
                        VideoPublishEditModel videoPublishEditModel4 = this.d.f;
                        if (videoPublishEditModel4 != null && videoPublishEditModel4.isDynamicRecorder()) {
                            this.d.finish();
                            return;
                        }
                        if (this.d.W3()) {
                            return;
                        }
                        final VideoPublishActivity videoPublishActivity = this.d;
                        if (videoPublishActivity.f12580m) {
                            C749060TJt c749060TJt = new C749060TJt(0);
                            c749060TJt.LIZ = new AObjectS498S0100000_18(videoPublishActivity, 20);
                            c749060TJt.LIZIZ = new AObjectS498S0100000_18(videoPublishActivity, 21);
                            final VideoPublishEditModel videoPublishEditModel5 = videoPublishActivity.f;
                            if (((InterfaceC749070TJu) ViewModelProviders.of(videoPublishActivity, new ViewModelProvider.Factory(videoPublishActivity, videoPublishEditModel5) { // from class: X.0X04
                                public final /* synthetic */ FragmentActivity a;

                                @Override // androidx.lifecycle.ViewModelProvider.Factory
                                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                                }

                                @Override // androidx.lifecycle.ViewModelProvider.Factory
                                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                                }

                                @Override // androidx.lifecycle.ViewModelProvider.Factory
                                public final <T extends ViewModel> T create(Class<T> modelClass) {
                                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                                    return new C757640Th1(this.a);
                                }
                            }).get(C757640Th1.class)).xF(c749060TJt)) {
                                return;
                            }
                        }
                        C2268221DjV.LIZ().getPoiService().LIZIZ();
                        this.d.d4();
                    }
                });
                this.f12580m = true;
                this.f.setFromDraft(true);
                CreativeMonitorExperiment.LJII("tool_performance_draft_to_publish", new AObjectS309S0100000_18(this, 19));
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Filter Intensity] VideoPublishActivity FromDraftBox mSelectedFilterIntensity:");
                sb.append(this.f.getFilterModel().getFilterIntensity());
                sb.append(" mSelectedId:");
                sb.append(this.f.getFilterModel().getFilter());
                sb.append(" mUseFilter:");
                sb.append(this.f.getIsUseFilter());
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            }
            VideoPublishEditModel model = this.f;
            int i = this.h;
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.isFromCrash() || i == 5 || i == 9 || i == 10) {
                this.f12580m = false;
            }
            if (this.f.fromImageEditingActivity()) {
                VideoPublishEditModel videoPublishEditModel4 = this.f;
                if (videoPublishEditModel4.publishExternalModel == null) {
                    videoPublishEditModel4.publishExternalModel = new PublishExternalModel();
                }
                VideoPublishEditModel videoPublishEditModel5 = this.f;
                if (videoPublishEditModel5.nearbyModel == null) {
                    videoPublishEditModel5.nearbyModel = new NearbyModel();
                }
            }
            if (this.f.isFromShareLink) {
                this.n = PublishPageCurrentType.FROM_SHARE_LINK;
                this.a.setVisibility(8);
            }
            if (this.f.isFromCreatorWeekly) {
                this.n = PublishPageCurrentType.FROM_CREATOR_WEEKLY;
                this.f12580m = true;
            }
            TextView textView = this.b;
            if (textView != null) {
                if (this.f12580m) {
                    textView.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS55S0100000_18(this, 25));
                } else {
                    textView.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, null);
                }
                this.b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                this.b.setCompoundDrawablePadding(0);
                this.b.setText(getString(R.string.__res_0x7f110cca));
                this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
            }
            VideoPublishEditModel videoPublishEditModel6 = this.f;
            if (videoPublishEditModel6 != null && videoPublishEditModel6.isDynamicRecorder()) {
                this.a.setVisibility(0);
                this.a.setText(R.string.__res_0x7f1108d8);
            }
            if (this.f.fromDraft() && C2317371Fga.LJJIII.LJLJLLL().LJJJLL()) {
                C2317371Fga.LJJIII.LJLJLLL().LJIJ(false);
                if (VideoPublishEditModelExtKt.LJLLJ(this.f)) {
                    C1G59.LJIILJJIL(C0GHI.LIZIZ, "music-invalid", "checkDraftMusicValid: invalid!");
                    C2317371Fga.LJJIII.LJLJLLL().LJJIIZ(this, VideoPublishEditModelExtKt.LJII(this.f), new AObjectS498S0100000_18(this, 22));
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("args", this.f);
            bundle2.putInt("extra_stick_point_type", this.f.getEditImportModel().getClipSourceType());
            bundle2.putBoolean("enter_record_from_other_platform", this.g);
            bundle2.putBoolean("publish_directly_finish", this.f.isFromCreatorWeekly);
            bundle2.putBoolean("extra_enter_from_live", this.j);
            bundle2.putBoolean("edit_publish_session_end_together", Z3().getBooleanExtra("edit_publish_session_end_together", false));
            bundle2.putInt("friend_label", Z3().getIntExtra("friend_label", 0));
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            C0TH7 c0th7 = (C0TH7) supportFragmentManager.findFragmentById(R.id.hkp);
            this.e = c0th7;
            if (c0th7 == null) {
                C0TH7 c0th72 = new C0TH7();
                this.e = c0th72;
                c0th72.setArguments(bundle2);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.hkp, this.e);
                fragmentTransactionBeginTransaction.commit();
            }
            if (this.f.fromDraft()) {
                this.f.getEditReportModel().setEnterFrom("personal_homepage");
            } else if ("vicut_export_popup".equals(this.f.getEditReportModel().getShootWay()) && !TextUtils.isEmpty(this.f.getEditReportModel().getEnterFrom())) {
                this.f.getEditReportModel().setEnterFrom(this.f.getEditReportModel().getEnterFrom());
            } else {
                this.f.getEditReportModel().setEnterFrom("video_edit_page");
            }
            PublishMobHelper.LJIIJJI(this, this.f, intExtra, Z3().getIntExtra("friend_label", 0), Z3().getStringExtra("extra_perf_pre_page"));
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
            NearbyModel nearbyModel = this.f.nearbyModel;
            if (nearbyModel != null && nearbyModel.getDouyinNearbyPublishMode() != null) {
                CreativeMonitorExperiment.LJII("show_original_local_preference", new AObjectS309S0100000_18(this, 10));
            }
        }
        try {
            String creationId = this.f.getEditContextModel().getCreationId();
            if (!TextUtils.isEmpty(creationId)) {
                Lazy lazy = CreationDataTemporarySaver.LIZ;
                Intrinsics.checkNotNullParameter(creationId, "<set-?>");
                CreationDataTemporarySaver.LIZIZ = creationId;
                CreationDataTemporarySaver.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid159", "com_ss_android_ugc_aweme_shortvideo_ui_VideoPublishActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1774640wAl.LIZ(this.a, new AObjectS25S0000000_16(10));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        C0TH7 c0th7 = this.e;
        if (c0th7 != null && c0th7.isAdded()) {
            this.e.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(-323882822);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "androidx/appcompat/app/AppCompatActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
