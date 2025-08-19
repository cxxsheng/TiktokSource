package com.ss.android.ugc.aweme.story.shootvideo;

import X.AbstractActivityC706820RhF;
import X.AbstractC707590RiU;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0S1E;
import X.C0S1H;
import X.C0S1J;
import X.C0S24;
import X.C0SEV;
import X.C0SWE;
import X.C0SWH;
import X.C0SXI;
import X.C0SXJ;
import X.C0SXL;
import X.C0SXM;
import X.C0SXT;
import X.C0SXY;
import X.C0SYC;
import X.C0SZM;
import X.C0SZP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1DRD;
import X.C1FEZ;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3167014o;
import X.C693780R3d;
import X.C701330RWe;
import X.C701690RXo;
import X.C702560RaN;
import X.C702680RaZ;
import X.C706770RhA;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C719100S2n;
import X.C719480S3z;
import X.C719670S4s;
import X.C721060SAb;
import X.C727040SXb;
import X.C727060SXd;
import X.C727080SXf;
import X.C727180SXp;
import X.C727190SXq;
import X.C727250SXw;
import X.C727930SaC;
import X.C732580Shh;
import X.C908020Zcz;
import X.GestureDetectorOnGestureListenerC2312791FYc;
import X.InterfaceC1366860lZ3;
import X.InterfaceC1641506Oc;
import X.InterfaceC713140RrR;
import X.InterfaceC720580S8f;
import X.InterfaceC744470T2c;
import Y.ACListenerS544S0100000_17;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS22S0210000_17;
import Y.AObjectS307S0100000_16;
import Y.AObjectS329S0200000_17;
import Y.AObjectS60S1100000_17;
import Y.AObserverS247S0100000_17;
import Y.ARunnableS2S0202000_17;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.filter.view.widget.CompositeFilterIndicator;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.shortvideo.StoryBoomModel;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PhotoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.model.StoryFestivalModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.story.gesture.StoryStickerGestureLayout;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.story.shootvideo.brushsticker.view.IMBrushLayout;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditLayout;
import com.ss.android.ugc.aweme.story.shootvideo.send.view.PublishBottomLayout;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class IMEditActivity extends AbstractActivityC706820RhF implements InterfaceC720580S8f, C0GX3, InterfaceC1366860lZ3 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12877t = 0;
    public ViewGroup j;
    public boolean k;
    public C719100S2n l;

    /* renamed from: m, reason: collision with root package name */
    public VideoPublishEditModel f12878m;
    public C0SXI n;
    public boolean o = true;
    public RelativeLayout p;
    public PublishBottomLayout q;
    public RelativeLayout r;
    public boolean s;

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 c0gr3) {
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 c0gr3) {
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 c0gr3) {
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 c0gr4) {
    }

    @Override // X.C0GX3
    public final void X(C0GR4 c0gr4) {
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        this.k = false;
        super.finish();
    }

    public final C0S1H getEditor() {
        C719480S3z c719480S3z = (C719480S3z) getSupportFragmentManager().findFragmentById(R.id.lpe);
        if (c719480S3z == null) {
            return null;
        }
        return c719480S3z.d.LJIJJ;
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    static {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto2.sho9.IMEditActivity", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C2268221DjV.LIZ().LJIIZILJ().LJJIJIL();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        TextStickerInputLayout textStickerInputLayout;
        C0SXI c0sxi = this.n;
        if (c0sxi != null) {
            IMBrushLayout iMBrushLayout = c0sxi.LJIIJJI.LIZ;
            if (!iMBrushLayout.e) {
                iMBrushLayout.getClass();
                C0SZM.LIZ(null, iMBrushLayout);
                iMBrushLayout.e = true;
                C0SYC c0syc = iMBrushLayout.g;
                if (c0syc != null) {
                    c0syc.dismiss();
                    return;
                }
                return;
            }
            C0SZP c0szp = c0sxi.LJIIJ;
            if (c0szp != null && (textStickerInputLayout = c0szp.r) != null && (!textStickerInputLayout.f9681m)) {
                if (textStickerInputLayout == null) {
                    return;
                }
                textStickerInputLayout.LIZIZ(false);
                return;
            }
        }
        v4();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0SXI c0sxi = this.n;
        if (c0sxi != null && c0sxi.LJFF != null) {
            C2268221DjV.LIZ().LJIIZILJ().ce().LJIILJJIL(c0sxi.LJFF);
        }
        this.k = false;
        if (this.o && EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        C0SEV c0sev;
        C0SEV c0sev2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C0SXI c0sxi = this.n;
        if (c0sxi != null) {
            if (c0sxi.LJIILLIIL.getDeleteView().isShowing()) {
                C0SZP c0szp = c0sxi.LJIIJ;
                if (c0szp != null && (c0sev2 = c0szp.g) != null) {
                    c0sev2.hide();
                }
                C0SWH c0swh = c0sxi.LJI;
                if (c0swh != null && (c0sev = c0swh.F) != null) {
                    c0sev.hide();
                }
                c0sxi.LJIIIZ(true, false);
            }
            c0sxi.LJIILL = false;
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto2.sho9.IMEditActivity", "com_ss_android_ugc_aweme_story_shootvideo_IMEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sto2.sho9.IMEditActivity", "com_ss_android_ugc_aweme_story_shootvideo_IMEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        SurfaceView surfaceView;
        C0S1H c0s1h;
        VESize vESizeLJJ;
        int i;
        int i2;
        if (this.n == null) {
            return;
        }
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        C719480S3z c719480S3z = (C719480S3z) getSupportFragmentManager().findFragmentById(R.id.lpe);
        if (c719480S3z == null) {
            surfaceView = null;
        } else {
            surfaceView = c719480S3z.f;
        }
        aVScreenAdaptPresenter.LIZJ(this.n.LJJII.getCanvasVideoWidth(), this.n.LJJII.getCanvasVideoHeight(), surfaceView);
        C0SXI c0sxi = this.n;
        C0SXY c0sxy = c0sxi.LJIL;
        if (c0sxy != null) {
            c0sxy.LIZJ();
        }
        C0SZP c0szp = c0sxi.LJIIJ;
        if (c0szp != null && (c0s1h = c0szp.n) != null && (i = (vESizeLJJ = c0s1h.LJJ()).width) != 0 && (i2 = vESizeLJJ.height) != 0) {
            int[] iArrLIZ = C0SWE.LIZ(i, i2, c0szp.c);
            c0szp.j = iArrLIZ[0];
            c0szp.k = iArrLIZ[1];
            c0szp.LJIIIZ();
        }
        C0SXL c0sxl = c0sxi.LJIIJJI;
        if (c0sxl != null && c0sxl.LIZ.getBrushView() != null && c0sxl.LIZIZ != null) {
            View brushView = c0sxl.LIZ.getBrushView();
            VESize vESizeLJJ2 = c0sxl.LIZIZ.LJJ();
            aVScreenAdaptPresenter.LIZJ(vESizeLJJ2.width, vESizeLJJ2.height, brushView);
            ViewGroup.LayoutParams layoutParams = c0sxl.LIZ.getBrushView().getLayoutParams();
            c0sxl.LIZJ = layoutParams.width;
            c0sxl.LIZLLL = layoutParams.height;
        }
        if (c0sxi.LJI != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) c0sxi.LJIIIZ.getLayoutParams();
            int[] iArr = {layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin};
            C0SWH c0swh = c0sxi.LJI;
            int i3 = layoutParams2.width;
            int i4 = layoutParams2.height;
            if (c0swh.u != null) {
                TimonTransmit.android_view_View_post(c0swh.G, new ARunnableS2S0202000_17(c0swh, i3, i4, iArr, 0));
            }
        }
    }

    public final boolean v4() {
        C0SZP c0szp;
        TextStickerInputLayout textStickerInputLayout;
        C0SXI c0sxi = this.n;
        if (c0sxi != null && c0sxi.LIZLLL()) {
            String string = getString(R.string.__res_0x7f110585);
            String string2 = getString(R.string.__res_0x7f110ec2);
            if ("im_album".equals(this.f12878m.getEditReportModel().getShootWay())) {
                string = getString(R.string.__res_0x7f118c78);
                string2 = getString(R.string.__res_0x7f113616);
            } else {
                C0SXI c0sxi2 = this.n;
                if (c0sxi2 != null && c0sxi2.LJFF()) {
                    string = getString(R.string.__res_0x7f110545);
                }
            }
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = string;
            c1drd.LIZ(getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0SXc
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    int i2 = IMEditActivity.f12877t;
                }
            });
            c1drd.LIZIZ(string2, new ACListenerS544S0100000_17(this, 17));
            CreativeStyleDialogFactory.LIZ(this, 1218, c1drd).show();
            return false;
        }
        setResult(5);
        C0SXI c0sxi3 = this.n;
        if (c0sxi3 != null && (c0szp = c0sxi3.LJIIJ) != null && (textStickerInputLayout = c0szp.r) != null) {
            textStickerInputLayout.LIZJ();
        }
        finish();
        overridePendingTransition(0, R.anim.slide_out_right);
        return false;
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.k = false;
    }

    @Override // X.InterfaceC1366860lZ3
    public final boolean LJJZ(Effect effect) {
        return C2268221DjV.LIZ().LJIIZILJ().ce().LJJZ(effect);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        int iLJIILIIL;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
        if (z) {
            iLJIILIIL = C706770RhA.LJIILIIL(this);
        } else {
            iLJIILIIL = 0;
        }
        layoutParams.topMargin = iLJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0RrR, X.0S4r] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        float floatExtra;
        int i;
        FilterBean filterBean;
        FilterBean filterBean2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01a2);
        this.j = (ViewGroup) findViewById(R.id.r6y);
        this.q = (PublishBottomLayout) findViewById(R.id.u5x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ohs), new ACListenerS54S0100000_17(this, 57));
        this.k = true;
        C2317371Fga.LJ();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        final C719480S3z c719480S3z = (C719480S3z) supportFragmentManager.findFragmentById(R.id.lpe);
        if (c719480S3z == null) {
            c719480S3z = new C719480S3z();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("params", null);
            c719480S3z.setArguments(bundle2);
            C715310Ruw.LJ("", new AObjectS329S0200000_17(this, c719480S3z, 1));
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.lpe, c719480S3z);
            fragmentTransactionBeginTransaction.commit();
            c719480S3z.e = new C719670S4s(this);
        }
        final C0SXI c0sxi = new C0SXI();
        this.n = c0sxi;
        ViewGroup viewGroup = this.j;
        ?? r2 = new InterfaceC713140RrR() { // from class: X.0S4r
            @Override // X.InterfaceC713140RrR
            public final float LIZ(FilterBean filterBean3) {
                C719480S3z c719480S3z2 = c719480S3z;
                int i2 = IMEditActivity.f12877t;
                return c719480S3z2.d.LJJIIZI.LJIIZILJ(filterBean3.getFilterFolder());
            }
        };
        c0sxi.LJII = this;
        c0sxi.LJJIII = this;
        c0sxi.LJIIIIZZ = viewGroup;
        c0sxi.LIZJ = (C719100S2n) ViewModelProviders.of(this).get(C719100S2n.class);
        c0sxi.LJIJJLI = r2;
        int intExtra = getIntent().getIntExtra("story_mediaType", -1);
        if (intExtra != -1) {
            if ("upload".equals(C702680RaZ.LIZIZ(getIntent()).getContentSource())) {
                c0sxi.LJIJI = true;
            }
            c0sxi.LJJI = intExtra;
            Intent intent = getIntent();
            VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
            videoPublishEditModel.mWorkspace = (Workspace) intent.getParcelableExtra("workspace");
            videoPublishEditModel.storyFestivalModel = (StoryFestivalModel) intent.getParcelableExtra("story_festival_model");
            if (videoPublishEditModel.mWorkspace == null) {
                videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
            }
            videoPublishEditModel.mOutputFile = videoPublishEditModel.mWorkspace.NR().getPath();
            PhotoContext photoContext = (PhotoContext) intent.getSerializableExtra("photo_model");
            videoPublishEditModel.mCurFilterIds = String.valueOf(photoContext.mFilterId);
            videoPublishEditModel.mCurFilterLabels = photoContext.mFilterName;
            videoPublishEditModel.recordFilterEnterMethod = photoContext.mFilterEnterMethod;
            videoPublishEditModel.setChallenges(photoContext.challenges);
            videoPublishEditModel.mStickerID = photoContext.mStickers;
            videoPublishEditModel.getEditContextModel().setVideoType(9);
            videoPublishEditModel.md5 = photoContext.md5;
            videoPublishEditModel.sendToUserHead = (UrlModel) intent.getSerializableExtra("send_to_user_head");
            videoPublishEditModel.conversationName = intent.getStringExtra("conversation_show_name");
            videoPublishEditModel.redPacketMsgId = intent.getStringExtra("red_packet_open_msg_id");
            videoPublishEditModel.conversationId = intent.getStringExtra("conversation_id");
            videoPublishEditModel.imStoryToUserId = intent.getStringExtra("to_user_id");
            videoPublishEditModel.imEntrance = intent.getStringExtra("im_entrance");
            videoPublishEditModel.imFinishActivity = intent.getBooleanExtra("finish_activity", true);
            videoPublishEditModel.shouldSendShareComplete = intent.getBooleanExtra("is_need_share_complete", false);
            videoPublishEditModel.replyAid = intent.getStringExtra("aid");
            videoPublishEditModel.replyUid = intent.getStringExtra("reply_user_uid");
            videoPublishEditModel.replyCid = intent.getStringExtra("reply_comment_id");
            videoPublishEditModel.setPreviewInfo(new C727930SaC(C3167014o.LIZ()).LIZ(new PhotoSegment(photoContext.mPhotoLocalPath, photoContext.mWidth, photoContext.mHeight)));
            videoPublishEditModel.setEditReportModel(C702680RaZ.LIZIZ(intent));
            videoPublishEditModel.mPropSearchParams = intent.getStringExtra("prop_search_params");
            EditContextModel editContextModelLIZIZ = C702560RaN.LIZIZ(intent);
            editContextModelLIZIZ.setVideoType(9);
            editContextModelLIZIZ.setPhotoMvMode(true);
            videoPublishEditModel.setEditContextModel(editContextModelLIZIZ);
            videoPublishEditModel.musicVolume = intent.getFloatExtra("music_volume", 1.0f);
            if (videoPublishEditModel.isMuted) {
                floatExtra = 0.0f;
            } else {
                floatExtra = intent.getFloatExtra("voice_volume", 1.0f);
            }
            videoPublishEditModel.voiceVolume = floatExtra;
            videoPublishEditModel.setEditMusicModel(C702560RaN.LJIIJJI(intent));
            c0sxi.LIZLLL = videoPublishEditModel;
            videoPublishEditModel.setNewVersion(3);
            VideoPublishEditModel videoPublishEditModel2 = c0sxi.LIZLLL;
            c0sxi.LIZLLL = videoPublishEditModel2;
            if (videoPublishEditModel2 != null) {
                videoPublishEditModel2.getEditContextModel().setOriginal(!c0sxi.LJI() ? 1 : 0);
            }
            c0sxi.LJJII = C2268221DjV.LIZ().LJIIZILJ().LJJIIJZLJL(c0sxi.LIZLLL, true);
            VideoPublishEditModel videoPublishEditModel3 = c0sxi.LIZLLL;
            if (videoPublishEditModel3 != null && videoPublishEditModel3.isStoryBoomMode()) {
                c0sxi.LIZLLL.setMusicPath(null);
            }
            C727060SXd c727060SXd = new C727060SXd();
            c0sxi.LJIILIIL = c727060SXd;
            c727060SXd.LIZ = c0sxi.LIZLLL;
            c727060SXd.LIZIZ = this;
            IMEditLayout iMEditLayout = (IMEditLayout) c0sxi.LJII.findViewById(R.id.hgc);
            c0sxi.LIZ = iMEditLayout;
            boolean z = !c0sxi.LJFF();
            TextView textView = iMEditLayout.d;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            c0sxi.LJIILJJIL = (FrameLayout) c0sxi.LJII.findViewById(R.id.obo);
            c0sxi.LJIILLIIL = (StoryStickerGestureLayout) c0sxi.LJII.findViewById(R.id.y38);
            c0sxi.LIZ.setEditMenuListener(new C727080SXf(c0sxi, this));
            C719100S2n c719100S2n = c0sxi.LIZJ;
            c719100S2n.Yk1();
            C0S24 value = c719100S2n.c.getValue();
            if (value != null) {
                filterBean = value.LIZIZ;
            } else {
                filterBean = null;
            }
            ViewGroup viewGroup2 = c0sxi.LJIIIIZZ;
            IMEditActivity iMEditActivity = c0sxi.LJII;
            C727180SXp c727180SXp = new C727180SXp(viewGroup2, iMEditActivity, iMEditActivity, filterBean);
            c0sxi.LJ = c727180SXp;
            GestureDetectorOnGestureListenerC2312791FYc gestureDetectorOnGestureListenerC2312791FYc = new GestureDetectorOnGestureListenerC2312791FYc(c727180SXp.LIZIZ);
            c727180SXp.LIZLLL = gestureDetectorOnGestureListenerC2312791FYc;
            gestureDetectorOnGestureListenerC2312791FYc.setId(R.id._4ie_res_0x7f0ac5fd);
            SceneContextHookUtil.setViewInvokePoint(gestureDetectorOnGestureListenerC2312791FYc, "com.ss.android.ugc.aweme.sticker.story.gesture.StickerGestureModule.addGestureLayout()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c727180SXp.LIZLLL, new FrameLayout.LayoutParams(-1, -1));
            c727180SXp.LIZ.addView(c727180SXp.LIZLLL, 1);
            C727190SXq c727190SXq = c727180SXp.LJIIIIZZ;
            c727190SXq.getClass();
            c727190SXq.LIZJ = new CompositeFilterIndicator(c727190SXq.LIZ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c727190SXq.LIZJ, layoutParams);
            c727190SXq.LIZJ.setVisibility(8);
            c727190SXq.LIZIZ.addView(c727190SXq.LIZJ, 2);
            c727180SXp.LIZJ = new C732580Shh(c727180SXp.LJII, c727180SXp, c727180SXp.LIZLLL);
            C727180SXp c727180SXp2 = c0sxi.LJ;
            c727180SXp2.LJ = c0sxi;
            c0sxi.LJIILLIIL.setGestureModule(c727180SXp2);
            ((ArrayList) c0sxi.LJIILLIIL.d).add(new AbstractC707590RiU() { // from class: X.0SXP
                @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
                public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C0SXI c0sxi2 = c0sxi;
                    if (jCurrentTimeMillis - c0sxi2.LJIJJ > 500) {
                        if (c0sxi2.LJIIZILJ) {
                            C0SZP c0szp = c0sxi2.LJIIJ;
                            if (c0szp != null) {
                                c0szp.LJ();
                                return true;
                            }
                            return true;
                        }
                        c0sxi2.LJIJJ = System.currentTimeMillis();
                        return false;
                    }
                    return false;
                }
            });
            C719100S2n c719100S2n2 = c0sxi.LIZJ;
            c719100S2n2.Yk1();
            C0S24 value2 = c719100S2n2.c.getValue();
            if (value2 != null) {
                filterBean2 = value2.LIZIZ;
            } else {
                filterBean2 = null;
            }
            C727250SXw c727250SXw = new C727250SXw(c0sxi.LJII, c0sxi.LJJIII, c0sxi.LJIILJJIL, filterBean2, c0sxi.LIZLLL);
            c0sxi.LIZIZ = c727250SXw;
            c727250SXw.LJI = true;
            c0sxi.LJ.LJIIIZ = true;
            c727250SXw.LJFF = new C727040SXb(c0sxi, r2);
            c0sxi.LJ();
            C0SXL c0sxl = new C0SXL();
            c0sxi.LJIIJJI = c0sxl;
            IMBrushLayout iMBrushLayout = (IMBrushLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0sxi.LJIIIIZZ, R.id.cbo);
            c0sxl.LIZ = iMBrushLayout;
            iMBrushLayout.setStoryBrushListener(new C0SXM(c0sxl));
            C0SXL c0sxl2 = c0sxi.LJIIJJI;
            String shootWay = c0sxi.LIZLLL.getEditReportModel().getShootWay();
            String creationId = c0sxi.LIZLLL.getEditContextModel().getCreationId();
            boolean zLJI = c0sxi.LJI();
            boolean zLJFF = c0sxi.LJFF();
            String str = c0sxi.LIZLLL.cameraType;
            c0sxl2.LJI = shootWay;
            c0sxl2.LJII = creationId;
            c0sxl2.LJIIIZ = zLJI;
            c0sxl2.LJIIJ = zLJFF;
            c0sxl2.LJIIIIZZ = str;
            C0SXL c0sxl3 = c0sxi.LJIIJJI;
            C0SYC c0syc = new C0SYC() { // from class: X.0SXU
                @Override // X.C0SYC
                public final void LIZ() {
                }

                @Override // X.C0SYC
                public final void show() {
                    c0sxi.LJIIIZ(false, false);
                }

                @Override // X.C0SYC
                public final void dismiss() {
                    c0sxi.LJIIIZ(true, false);
                    C0SXI c0sxi2 = c0sxi;
                    c0sxi2.getClass();
                    CreativeMonitorExperiment.LJII("brush_complete", new AObjectS60S1100000_17(c0sxi2, "brush_complete", 6));
                }
            };
            c0sxl3.getClass();
            c0sxl3.LIZ.setStoryEditViewShowListener(c0syc);
            C0SXT c0sxt = new C0SXT();
            c0sxi.LJIIL = c0sxt;
            ViewGroup viewGroup3 = c0sxi.LJIIIIZZ;
            VideoPublishEditModel videoPublishEditModel4 = c0sxi.LIZLLL;
            C0SXJ c0sxj = new C0SXJ(c0sxi);
            InterfaceC1641506Oc interfaceC1641506Oc = new InterfaceC1641506Oc() { // from class: X.0SXR
                @Override // X.InterfaceC1641506Oc
                public final void LIZ() {
                    C0SXI c0sxi2 = c0sxi;
                    if (c0sxi2.LIZLLL()) {
                        c0sxi2.LIZLLL.isSendToMultiUser = false;
                        c0sxi2.LJIIIIZZ();
                    } else {
                        c0sxi2.LJII.finish();
                    }
                }
            };
            c0sxt.LIZ = (PublishBottomLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.u5x);
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.zau);
            if ("im_album".equals(videoPublishEditModel4.getEditReportModel().getShootWay())) {
                c0sxt.LIZLLL = new C693780R3d(((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.y___res_0x7f0aa4fa)).inflate(), interfaceC1641506Oc);
                c0sxt.LIZ.setVisibility(8);
            } else {
                Lazy lazy = ImVideoPublishExperimentWrapper.LIZ;
                String shootWay2 = videoPublishEditModel4.getEditReportModel().getShootWay();
                if (shootWay2 != null && C701330RWe.LJJIJLIJ(shootWay2)) {
                    View viewInflate = viewStub.inflate();
                    c0sxt.LIZJ = C2268221DjV.LIZ().LJJIIZI().LIZ(viewInflate, videoPublishEditModel4, c0sxj);
                    viewInflate.setVisibility(0);
                    c0sxt.LIZ.setVisibility(8);
                }
            }
            CreativeMonitorExperiment.LJII("enter_edit_post_page", new AObjectS60S1100000_17(c0sxi, "enter_edit_post_page", 6));
            C0SXI c0sxi2 = this.n;
            this.l = c0sxi2.LIZJ;
            VideoPublishEditModel videoPublishEditModel5 = c0sxi2.LIZLLL;
            this.f12878m = videoPublishEditModel5;
            Lazy lazy2 = ImVideoPublishExperimentWrapper.LIZ;
            String shootWay3 = videoPublishEditModel5.getEditReportModel().getShootWay();
            if ((shootWay3 == null || !C701330RWe.LJJIJLIJ(shootWay3)) && TextUtils.equals(this.f12878m.getEditReportModel().getEnterFrom(), "from_chat")) {
                PublishBottomLayout publishBottomLayout = this.q;
                UrlModel sendToUserHead = this.f12878m.getSendToUserHead();
                publishBottomLayout.c.setVisibility(0);
                AVFrescoHelper.bindImage(publishBottomLayout.b, sendToUserHead);
            }
            this.o = getIntent().getBooleanExtra("back_to_main_after_publish", true);
            this.p = (RelativeLayout) findViewById(R.id.e8__res_0x7f0a25f5);
            this.r = (RelativeLayout) findViewById(R.id.e8__res_0x7f0a25f6);
            this.p.setVisibility(0);
            this.r.setVisibility(0);
            c719480S3z.d.LJIJJLI.observe(this, new AObserverS247S0100000_17(this, 22));
            c719480S3z.d.LJJ.observe(this, new AObserverS247S0100000_17(this, 23));
            C0SXI c0sxi3 = this.n;
            VEPreviewParams vEPreviewParamsLJIIIZ = EditPageModelExtension.LJIIIZ(c0sxi3.LIZLLL, -1, -1);
            if (c0sxi3.LIZLLL.isStoryBoomMode()) {
                StoryBoomModel storyBoomModel = c0sxi3.LIZLLL.storyBoomModel;
                vEPreviewParamsLJIIIZ.mAudioPaths = null;
                vEPreviewParamsLJIIIZ.mFps = storyBoomModel.getFps();
                vEPreviewParamsLJIIIZ.mVideoPaths = storyBoomModel.getVideoList();
            } else {
                vEPreviewParamsLJIIIZ.mFps = 30;
            }
            if (c0sxi3.LJJI == 0) {
                int iLIZ = C3167014o.LIZ();
                vEPreviewParamsLJIIIZ.mVTrimIn = new int[]{0};
                vEPreviewParamsLJIIIZ.mVTrimOut = new int[]{iLIZ};
            }
            vEPreviewParamsLJIIIZ.mCanvasWidth = c0sxi3.LJJII.getCanvasVideoWidth();
            vEPreviewParamsLJIIIZ.mCanvasHeight = c0sxi3.LJJII.getCanvasVideoHeight();
            C719100S2n c719100S2n3 = this.l;
            if (c719100S2n3.a == null) {
                c719100S2n3.a = new MutableLiveData<>();
            }
            c719100S2n3.a.setValue(vEPreviewParamsLJIIIZ);
            if (this.f12878m.isMusic() == 1 && (this.f12878m.getEditContextModel().getRecordMode() == 0 || this.f12878m.fromDraft())) {
                VEPreviewMusicParams vEPreviewMusicParams = new VEPreviewMusicParams();
                vEPreviewMusicParams.a = this.f12878m.getMusicPath();
                VideoPublishEditModel videoPublishEditModel6 = this.f12878m;
                vEPreviewMusicParams.b = videoPublishEditModel6.mMusicStart;
                vEPreviewMusicParams.c = C721060SAb.LIZ(C701690RXo.LJ().LIZ, videoPublishEditModel6.getMusicPath());
                VideoPublishEditModel videoPublishEditModel7 = this.f12878m;
                vEPreviewMusicParams.e = videoPublishEditModel7.musicVolume;
                vEPreviewMusicParams.p = videoPublishEditModel7.getRecordBgmDelay();
                this.l.al1().setValue(vEPreviewMusicParams);
            }
            C719100S2n c719100S2n4 = this.l;
            if (c719100S2n4.a == null) {
                c719100S2n4.a = new MutableLiveData<>();
            }
            c719480S3z.d.LJFF = c719100S2n4.a;
            c719480S3z.d.LJI = this.l.al1();
            C719100S2n c719100S2n5 = this.l;
            if (c719100S2n5.k == null) {
                c719100S2n5.k = new MutableLiveData<>();
            }
            c719480S3z.c = c719100S2n5.k;
            C719100S2n c719100S2n6 = this.l;
            c719100S2n6.Yk1();
            c719480S3z.d.LJII = c719100S2n6.c;
            C719100S2n c719100S2n7 = this.l;
            if (c719100S2n7.d == null) {
                c719100S2n7.d = new C908020Zcz<>();
            }
            c719480S3z.d.LJIIIZ = c719100S2n7.d;
            C719100S2n c719100S2n8 = this.l;
            if (c719100S2n8.e == null) {
                c719100S2n8.e = new MutableLiveData<>();
            }
            MutableLiveData<C715290Ruu> mutableLiveData = c719100S2n8.e;
            C0S1E c0s1e = c719480S3z.d;
            c0s1e.LJIIIIZZ = mutableLiveData;
            C719100S2n c719100S2n9 = this.l;
            c0s1e.LJJIIZI.LJFF = c719100S2n9.f2132m;
            if (c719100S2n9.f == null) {
                c719100S2n9.f = new C0S1J<>();
            }
            c719480S3z.d.LJIIJ = c719100S2n9.f;
            C719100S2n c719100S2n10 = this.l;
            if (c719100S2n10.g == null) {
                c719100S2n10.g = new MutableLiveData<>();
            }
            c719480S3z.d.LJIIL = c719100S2n10.g;
            C719100S2n c719100S2n11 = this.l;
            if (c719100S2n11.h == null) {
                c719100S2n11.h = new MutableLiveData<>();
            }
            c719480S3z.d.LJIILIIL = c719100S2n11.h;
            C719100S2n c719100S2n12 = this.l;
            if (c719100S2n12.i == null) {
                c719100S2n12.i = new MutableLiveData<>();
            }
            c719480S3z.d.LJIILJJIL = c719100S2n12.i;
            C719100S2n c719100S2n13 = this.l;
            if (c719100S2n13.j == null) {
                c719100S2n13.j = new MutableLiveData<>();
            }
            c719480S3z.d.LJJIIZI.LIZJ = c719100S2n13.j;
            getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0S8Y
                public boolean a;
                public boolean b;

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentResumed(fragmentManager, fragment);
                    IMEditActivity iMEditActivity2 = this.c;
                    C0SXI c0sxi4 = iMEditActivity2.n;
                    if (c0sxi4 != null) {
                        c0sxi4.LJIJ = iMEditActivity2.getEditor();
                    }
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentStarted(fragmentManager, fragment);
                    if (fragment instanceof C719480S3z) {
                        if (!this.a) {
                            this.a = true;
                        }
                        if (!this.b && this.c.f12878m.fromDraft() && this.c.f12878m.hasInfoStickers()) {
                            this.c.n.LJII();
                            IMEditActivity iMEditActivity2 = this.c;
                            C0SWH c0swh = iMEditActivity2.n.LJI;
                            final InfoStickerModel infoStickerModel = iMEditActivity2.f12878m.infoStickerModel;
                            final InfoStickerEditView infoStickerEditView = c0swh.c;
                            if (infoStickerEditView.c > 0 && infoStickerEditView.d > 0) {
                                C718760S1f c718760S1f = infoStickerEditView.i;
                                C715310Ruw.LIZLLL("infosep#addInfoStickers", c718760S1f.LJ, new AObjectS22S0210000_17(c718760S1f, infoStickerModel, false, 0));
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(infoStickerEditView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0S8X
                                    public boolean a;
                                    public final /* synthetic */ boolean c = false;

                                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                    public final void onGlobalLayout() {
                                        infoStickerEditView.LIZJ();
                                        InfoStickerEditView infoStickerEditView2 = infoStickerEditView;
                                        if (infoStickerEditView2.c > 0 && infoStickerEditView2.d > 0 && !this.a) {
                                            C718760S1f c718760S1f2 = infoStickerEditView2.i;
                                            C715310Ruw.LIZLLL("infosep#addInfoStickers", c718760S1f2.LJ, new AObjectS22S0210000_17(c718760S1f2, infoStickerModel, this.c, 0));
                                            this.a = true;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(infoStickerEditView.getViewTreeObserver(), this);
                                        }
                                    }
                                });
                            }
                            this.b = true;
                        }
                    }
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle3) {
                    super.onFragmentActivityCreated(fragmentManager, fragment, bundle3);
                    if (fragment instanceof C719480S3z) {
                        this.c.yc0();
                    }
                }
            }, false);
            InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
            int iLJFF = BrightnessKt.LJFF(this);
            VideoPublishEditModel videoPublishEditModel8 = this.f12878m;
            interfaceC744470T2cLJIIZILJ.LJIJJLI(iLJFF, videoPublishEditModel8, VEUtils.getVideoFileInfo(videoPublishEditModel8.videoPath()), null, this.n.LJJII);
            return;
        }
        throw new IllegalStateException("please pass mediaType");
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        int iLJIILJJIL = AVScreenAdaptPresenter.LIZ.LJIILJJIL(this);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
        if (!z) {
            iLJIILJJIL = 0;
        }
        layoutParams.bottomMargin = iLJIILJJIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.s && (i == 25 || i == 24)) {
            this.s = true;
            CreativeMonitorExperiment.LJII(MobUtilsKt.LJJL(this.f12878m, "edit_volume"), new AObjectS307S0100000_16(this, 21));
        }
        return super.onKeyUp(i, keyEvent);
    }
}
