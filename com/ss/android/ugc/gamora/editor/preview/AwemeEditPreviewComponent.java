package com.ss.android.ugc.gamora.editor.preview;

import O.O;
import X.C0R3M;
import X.C0S1H;
import X.C0S1W;
import X.C0S22;
import X.C0S23;
import X.C0S24;
import X.C0S2C;
import X.C0S2L;
import X.C0S2Q;
import X.C0S6L;
import X.C0S6O;
import X.C0SFV;
import X.C1102804Cx;
import X.C1369560ldP;
import X.C1776250wDM;
import X.C1G59;
import X.C2200071Aws;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C513480JyB;
import X.C519800KJz;
import X.C530360KkJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C694790R7a;
import X.C701690RXo;
import X.C715310Ruw;
import X.C717060Rxl;
import X.C717610Rye;
import X.C718700S0z;
import X.C718930S1w;
import X.C719460S3x;
import X.C721530SBw;
import X.C757550Tgs;
import X.C759830TkY;
import X.HandlerC285110Azi;
import X.InterfaceC713140RrR;
import X.InterfaceC716300RwX;
import X.InterfaceC718980S2b;
import X.InterfaceC730870Sew;
import Y.AObjectS155S0100000_17;
import Y.AObjectS74S0200000_17;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import com.ss.android.ugc.aweme.shortvideo.preview.PreviewComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.CompileProbe;
import com.ss.android.ugc.gamora.editor.filter.EditFilterDataMigrationHelper;
import com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.ugc.clientai.core.api.SmartService;
import com.tt.miniapphost.AppbrandHostConstants;
import dmt.av.video.CompileProbeViewModel;
import dmt.av.video.SingleImageCoverBitmapData;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorCanvasImpl;
import dmt.av.video.editorfactory.VEVideoEditorCutVideoImpl;
import dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS0S1100001_17;
import kotlin.jvm.internal.ALambdaS12S0410000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class AwemeEditPreviewComponent extends EditPreviewComponent<InterfaceC716300RwX> implements InterfaceC716300RwX {
    public static final /* synthetic */ KProperty<Object>[] G4;
    public final MutableLiveData<Boolean> A4;
    public final C694510R5y<ShareMsgParam> B4;
    public final Lazy C2;
    public long C3;
    public final MutableLiveData<Unit> C4;
    public final MutableLiveData<Unit> D4;
    public final Lazy E4;
    public final Lazy F4;
    public final C680150QfK G2;
    public C0S2C G3;
    public final Lazy H2;
    public final HandlerC285110Azi H3;
    public FilterBean P2;
    public GradientDrawable P3;
    public final HashMap<String, Integer> T2;
    public C718930S1w V2;
    public IStoryService V3;
    public boolean b4;
    public final VEPreviewParams g2;
    public ImageView k4;
    public FrameLayout l4;
    public final MutableLiveData m4;
    public final MutableLiveData n4;
    public boolean o3;
    public final C680150QfK o4;
    public final Lazy p2;
    public final Lazy p4;
    public final boolean q4;
    public final MutableLiveData<C721530SBw> r4;
    public final MutableLiveData<Boolean> s4;
    public final MutableLiveData<Unit> t4;
    public final C680150QfK u2;
    public final MutableLiveData<Unit> u4;
    public final Lazy v2;
    public final MutableLiveData<Unit> v4;
    public final MutableLiveData<Unit> w4;
    public final Lazy x2;
    public final MutableLiveData<C717610Rye> x4;
    public final Lazy y2;
    public final MutableLiveData<Unit> y4;
    public final MutableLiveData<Pair<Boolean, Boolean>> z4;

    @Override // X.InterfaceC716300RwX
    public final void TE() {
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData Cl() {
        return this.m4;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final boolean D0() {
        return this.q4;
    }

    @Override // X.InterfaceC716300RwX
    public final C694510R5y F10() {
        return this.B4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData LLIILZL() {
        return this.n4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData NE() {
        return this.x4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData QQ() {
        return this.v4;
    }

    @Override // X.InterfaceC716300RwX
    public final long Si0() {
        return this.C3;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData T71() {
        return this.r4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData W41() {
        return this.y4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData cH0() {
        return this.A4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData oA() {
        return this.z4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData si0() {
        return this.w4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData uo() {
        return this.C4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData yO0() {
        return this.D4;
    }

    @Override // X.InterfaceC716300RwX
    public final void EA0() {
        this.t4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void G0() {
        this.D4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void LQ() {
        this.v4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void Oj1() {
        this.u4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void Vt0() {
        this.w4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void quitPage() {
        this.y4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void vW() {
        this.C4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void xU0() {
        this.s4.setValue(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final MutableLiveData<Boolean> Sh() {
        return (MutableLiveData) this.E4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final MutableLiveData<Bitmap> getFirstFrameBitmap() {
        return (MutableLiveData) this.F4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void F81() {
        C0S2L c0s2l = (C0S2L) this.p2.getValue();
        C0S1H c0s1h = c0s2l.LIZIZ;
        if (c0s1h != null) {
            c0s1h.LJLLJ(c0s2l.LJFF, c0s2l.LJI, c0s2l.LJII, c0s2l.LJIIIIZZ);
        }
    }

    public final VideoPublishEditModel W0() {
        Object objLJII = this.a.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        return (VideoPublishEditModel) objLJII;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        VQEvaluationScreenShot vQEvaluationScreenShot = (VQEvaluationScreenShot) this.p4.getValue();
        if (vQEvaluationScreenShot != null) {
            vQEvaluationScreenShot.LIZLLL();
        }
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.LJII("tools_ve_pause", "VEVideoPublishEditActivity", "");
        super.onPause();
        aVPerformance.end("tools_ve_pause", "VEVideoPublishEditActivity", "");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AwemeEditPreviewComponent.class, "videoSizeProvider", "getVideoSizeProvider()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoSizeProvider;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AwemeEditPreviewComponent.class, "editActivityEventApiComponent", "getEditActivityEventApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/interfaces/EditActivityEventApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AwemeEditPreviewComponent.class, "perfMobHelper", "getPerfMobHelper()Lcom/ss/android/ugc/aweme/shortvideo/edit/EditPerfMobHelper;", 0);
        Reflection.property1(propertyReference1Impl3);
        G4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final void V0() {
        Bitmap bitmapLIZJ;
        if ((sA() instanceof VEVideoEditorCanvasImpl) && VideoPublishEditModelExt.LJIL(W0()) && (bitmapLIZJ = C757550Tgs.LIZJ(W0())) != null) {
            C519800KJz.LIZ("prepareVideoEditor", "singleImageCoverBitmapData exist, start setPreviewSurfaceBitmap");
            VEVideoEditor vEVideoEditorSA = sA();
            if (vEVideoEditorSA != null) {
                vEVideoEditorSA.LJJ().LJLJL(bitmapLIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onResume() {
        C0S2L c0s2l;
        C0S1H c0s1h;
        super.onResume();
        if (W0().isCutSamePage() && (c0s1h = (c0s2l = (C0S2L) this.p2.getValue()).LIZIZ) != null) {
            c0s1h.LJLLJ(c0s2l.LJFF, c0s2l.LJI, c0s2l.LJII, c0s2l.LJIIIIZZ);
        }
        VQEvaluationScreenShot vQEvaluationScreenShot = (VQEvaluationScreenShot) this.p4.getValue();
        if (vQEvaluationScreenShot != null) {
            vQEvaluationScreenShot.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final VEVideoEditor x0() {
        final VEVideoEditor vEVideoEditorLIZ = C717060Rxl.LIZ(W0().getVideoEditorType(), this.e.LJFF);
        vEVideoEditorLIZ.LJIJI = new InterfaceC730870Sew() { // from class: X.0S1q
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                MvCreateVideoData mvCreateVideoData;
                FragmentActivity activity;
                FragmentActivity activity2;
                IStoryService iStoryService = this.LIZ.V3;
                if (iStoryService != null) {
                    iStoryService.avPerformanceLog(2, "stream-edit", "end");
                }
                if (((Boolean) StoryOptimizeSwitch.LIZJ.getValue()).booleanValue()) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final AwemeEditPreviewComponent awemeEditPreviewComponent = this.LIZ;
                    if (awemeEditPreviewComponent.b4 && (activity2 = awemeEditPreviewComponent.getActivity()) != null) {
                        TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0Rzm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                awemeEditPreviewComponent.A0().setVisibility(8);
                                FrameLayout frameLayout = awemeEditPreviewComponent.l4;
                                if (frameLayout != null) {
                                    frameLayout.setVisibility(8);
                                }
                                ImageView imageView = awemeEditPreviewComponent.k4;
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                            }
                        });
                    }
                    Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
                    AVEditOptUtil$Companion$avEditOptimizer$2$1 aVEditOptUtil$Companion$avEditOptimizer$2$1LIZ = C0L9S.LIZ();
                    final AwemeEditPreviewComponent awemeEditPreviewComponent2 = this.LIZ;
                    final VEVideoEditor vEVideoEditor = vEVideoEditorLIZ;
                    aVEditOptUtil$Companion$avEditOptimizer$2$1LIZ.LIZLLL(new Runnable() { // from class: X.0S1r
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MvCreateVideoData mvCreateVideoData2;
                            ToolsLogUtil.d(C530360KkJ.LIZIZ, "firstFrameCallback");
                            AwemeEditPreviewComponent awemeEditPreviewComponent3 = awemeEditPreviewComponent2;
                            VEVideoEditor vEVideoEditorSA = awemeEditPreviewComponent3.sA();
                            if (vEVideoEditorSA != null) {
                                C715310Ruw.LIZLLL("EPreComp#initVideoEditor#music", vEVideoEditorSA.LJJ(), new ALambdaS901S0100000_17(awemeEditPreviewComponent3, 842));
                            }
                            AwemeEditPreviewComponent awemeEditPreviewComponent4 = awemeEditPreviewComponent2;
                            VEVideoEditor vEVideoEditorSA2 = awemeEditPreviewComponent4.sA();
                            if (vEVideoEditorSA2 != null) {
                                C715310Ruw.LIZLLL("setNLEDataAfterFirstFrame", vEVideoEditorSA2.LJJ(), new ALambdaS901S0100000_17(awemeEditPreviewComponent4, 838));
                            }
                            awemeEditPreviewComponent2.W0();
                            AwemeEditPreviewComponent awemeEditPreviewComponent5 = awemeEditPreviewComponent2;
                            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                            if (awemeEditPreviewComponent5.W0().isMvThemeVideoType() && (mvCreateVideoData2 = awemeEditPreviewComponent5.W0().mvCreateVideoData) != null) {
                                C535750Kt0.LIZ(lValueOf, mvCreateVideoData2.isUseRGBAMode);
                            }
                            awemeEditPreviewComponent2.X0(Long.valueOf(jCurrentTimeMillis));
                            UploadSpeedProbe.LIZJ();
                            awemeEditPreviewComponent2.c1(vEVideoEditor.LJJ());
                            awemeEditPreviewComponent2.getClass();
                            SmartCompileModelSetting.LIZIZ();
                            C2268221DjV.LIZ().getPublishService().LJIIZILJ();
                            AwemeEditPreviewComponent awemeEditPreviewComponent6 = awemeEditPreviewComponent2;
                            awemeEditPreviewComponent6.getClass();
                            C2268221DjV.LIZ().getPublishService().LJIIIIZZ(awemeEditPreviewComponent6.getActivity());
                            MutableLiveData<Unit> mutableLiveData = awemeEditPreviewComponent2.S;
                            Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Unit>");
                            mutableLiveData.postValue(Unit.INSTANCE);
                        }
                    });
                } else {
                    final AwemeEditPreviewComponent awemeEditPreviewComponent3 = this.LIZ;
                    if (awemeEditPreviewComponent3.b4 && (activity = awemeEditPreviewComponent3.getActivity()) != null) {
                        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0Rzm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                awemeEditPreviewComponent3.A0().setVisibility(8);
                                FrameLayout frameLayout = awemeEditPreviewComponent3.l4;
                                if (frameLayout != null) {
                                    frameLayout.setVisibility(8);
                                }
                                ImageView imageView = awemeEditPreviewComponent3.k4;
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                            }
                        });
                    }
                    AwemeEditPreviewComponent awemeEditPreviewComponent4 = this.LIZ;
                    VEVideoEditor vEVideoEditorSA = awemeEditPreviewComponent4.sA();
                    if (vEVideoEditorSA != null) {
                        C715310Ruw.LIZLLL("EPreComp#initVideoEditor#music", vEVideoEditorSA.LJJ(), new ALambdaS901S0100000_17(awemeEditPreviewComponent4, 842));
                    }
                    AwemeEditPreviewComponent awemeEditPreviewComponent5 = this.LIZ;
                    VEVideoEditor vEVideoEditorSA2 = awemeEditPreviewComponent5.sA();
                    if (vEVideoEditorSA2 != null) {
                        C715310Ruw.LIZLLL("setNLEDataAfterFirstFrame", vEVideoEditorSA2.LJJ(), new ALambdaS901S0100000_17(awemeEditPreviewComponent5, 838));
                    }
                    this.LIZ.W0();
                    AwemeEditPreviewComponent awemeEditPreviewComponent6 = this.LIZ;
                    if (awemeEditPreviewComponent6.W0().isMvThemeVideoType() && (mvCreateVideoData = awemeEditPreviewComponent6.W0().mvCreateVideoData) != null) {
                        C535750Kt0.LIZ(null, mvCreateVideoData.isUseRGBAMode);
                    }
                    this.LIZ.X0(null);
                    UploadSpeedProbe.LIZJ();
                    this.LIZ.c1(vEVideoEditorLIZ.LJJ());
                    this.LIZ.getClass();
                    SmartCompileModelSetting.LIZIZ();
                    C2268221DjV.LIZ().getPublishService().LJIIZILJ();
                    AwemeEditPreviewComponent awemeEditPreviewComponent7 = this.LIZ;
                    awemeEditPreviewComponent7.getClass();
                    C2268221DjV.LIZ().getPublishService().LJIIIIZZ(awemeEditPreviewComponent7.getActivity());
                    MutableLiveData<Unit> mutableLiveData = this.LIZ.S;
                    Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Unit>");
                    mutableLiveData.postValue(Unit.INSTANCE);
                }
                TimonTransmit.android_app_Activity_runOnUiThread(this.LIZ.getActivity(), new Runnable() { // from class: X.0Jd4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getLoadingActivityService().removeScene();
                    }
                });
                VQEvaluationScreenShot vQEvaluationScreenShot = (VQEvaluationScreenShot) this.LIZ.p4.getValue();
                if (vQEvaluationScreenShot != null) {
                    vQEvaluationScreenShot.LIZJ(vEVideoEditorLIZ.LJJ(), this.LIZ.getSurfaceView());
                }
            }
        };
        VEEditor.setEnableRefaComposer(this.e.LJFF.LIZJ);
        return vEVideoEditorLIZ;
    }

    @Override // X.InterfaceC716300RwX
    public final void Lm() {
        if (!W0().isMvThemeVideoType()) {
            return;
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        MvCreateVideoData mvCreateVideoData = W0().mvCreateVideoData;
        int imageCount = mvCreateVideoData.getImageCount();
        ArrayList arrayList = new ArrayList(imageCount);
        for (int i = 0; i < imageCount; i++) {
            arrayList.add("img");
        }
        VEVideoEditor vEVideoEditorSA = sA();
        Intrinsics.checkNotNull(vEVideoEditorSA);
        C715310Ruw.LIZLLL("EPreComp#updateMvResource", vEVideoEditorSA.LJJ(), new ALambdaS12S0410000_17(this, (AwemeEditPreviewComponent) mvCreateVideoData, (MvCreateVideoData) true, (boolean) aVMusic, (AVMusic) arrayList, (List<String>) 1));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        CompileProbe compileProbe;
        SmartService smartService;
        if (N0().getValue() == null) {
            return;
        }
        if (SettingsManager.getInstance().getBooleanValue("enable_close_smart_compile_engine_after_init_outer", false) && (smartService = (SmartService) SmartCompileModelSetting.LIZ.getValue()) != null) {
            smartService.LIZLLL("close", null);
        }
        VQEvaluationScreenShot vQEvaluationScreenShot = (VQEvaluationScreenShot) this.p4.getValue();
        if (vQEvaluationScreenShot != null) {
            vQEvaluationScreenShot.LIZLLL();
        }
        CompileProbeViewModel compileProbeViewModel = (CompileProbeViewModel) this.H2.getValue();
        if (compileProbeViewModel != null && (compileProbe = (CompileProbe) compileProbeViewModel.a.getValue()) != null) {
            compileProbe.LIZ();
        }
        if (sA() instanceof VEVideoEditorLivePhotoImpl) {
            VEVideoEditor vEVideoEditorSA = sA();
            Intrinsics.checkNotNull(vEVideoEditorSA, "null cannot be cast to non-null type dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl");
            ThreadUtils.LIZ((Runnable) ((VEVideoEditorLivePhotoImpl) vEVideoEditorSA).LJJIZ.getValue());
        }
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onStart() {
        C0S1H c0s1hE0;
        C0S1H c0s1hE02;
        C0S2C c0s2c = this.G3;
        if (c0s2c != null && c0s2c.LIZIZ() && (c0s1hE0 = E0()) != null) {
            VEEditor.VEState state = c0s1hE0.getState();
            if (state == null) {
                state = VEEditor.VEState.ERROR;
            }
            if (state.getValue() < VEEditor.VEState.PREPARED.getValue()) {
                C0S1H c0s1hE03 = E0();
                if (c0s1hE03 != null) {
                    c0s1hE03.LJIIZILJ();
                }
                C0S2C c0s2c2 = this.G3;
                if (c0s2c2 != null && !c0s2c2.LIZ() && (c0s1hE02 = E0()) != null) {
                    c0s1hE02.LJFF();
                }
            }
        }
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final void U0() {
        boolean z;
        SingleImageCoverBitmapData singleImageCoverBitmapData;
        super.U0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fakeFrameData exist?: ");
        if (this.g2.singleImageCoverBitmapData == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C519800KJz.LIZ("prepareVideoEditor", StringBuilderCache.release(sb));
        if (sA() instanceof VEVideoEditorCanvasImpl) {
            if (VideoPublishEditModelExt.LJIL(W0()) && W0().isRealDraft()) {
                Bitmap bitmapLIZJ = C757550Tgs.LIZJ(W0());
                if (bitmapLIZJ != null) {
                    C519800KJz.LIZ("prepareVideoEditor", "singleImageCoverBitmapData exist, start setPreviewSurfaceBitmap");
                    VEVideoEditor vEVideoEditorSA = sA();
                    Intrinsics.checkNotNull(vEVideoEditorSA);
                    vEVideoEditorSA.LJJ().LJLJL(bitmapLIZJ);
                    return;
                }
                return;
            }
            SingleImageCoverBitmapData singleImageCoverBitmapData2 = this.g2.singleImageCoverBitmapData;
            if (singleImageCoverBitmapData2 != null && true == singleImageCoverBitmapData2.fromGLCache()) {
                VEVideoEditor vEVideoEditorSA2 = sA();
                Intrinsics.checkNotNull(vEVideoEditorSA2);
                C715310Ruw.LIZLLL("setPreviewSurfaceTexDesc", vEVideoEditorSA2.LJJ(), new ALambdaS901S0100000_17(this, 839));
            }
            SingleImageCoverBitmapData singleImageCoverBitmapData3 = this.g2.singleImageCoverBitmapData;
            if (singleImageCoverBitmapData3 == null || singleImageCoverBitmapData3.getPreviewBitmapUri() == null) {
                VEVideoEditor vEVideoEditorSA3 = sA();
                Intrinsics.checkNotNull(vEVideoEditorSA3);
                C759830TkY.LIZIZ(vEVideoEditorSA3.LJJ(), this.g2.singleImageCoverBitmapData);
                C519800KJz.LIZ("prepareVideoEditor", "singleImageCoverBitmapData exist, start setPreviewSurfaceBitmap");
            }
            C715310Ruw.LJ("", new ALambdaS848S0100000_17(this, 1002));
        } else if ((sA() instanceof VEVideoEditorCutVideoImpl) && !W0().isDuet() && (singleImageCoverBitmapData = this.g2.singleImageCoverBitmapData) != null) {
            C519800KJz.LIZ("prepareVideoEditor", "singleImageCoverBitmapData exist, start setPreviewSurfaceBitmap");
            VEVideoEditor vEVideoEditorSA4 = sA();
            Intrinsics.checkNotNull(vEVideoEditorSA4);
            C759830TkY.LIZIZ(vEVideoEditorSA4.LJJ(), singleImageCoverBitmapData);
        }
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", AFLambdaS371S0000000_16.get$arr$(512));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01c2  */
    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int P0() {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent.P0():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x034c  */
    @Override // X.InterfaceC716300RwX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yz0() {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent.Yz0():void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        PhotoCanvasBackground background;
        ImageView imageView;
        CanvasVideoData canvasVideoData;
        CanvasExtra extra;
        String filePath;
        String customLayout;
        Bitmap firstFrameBitmap;
        String customLayout2;
        JSONObject jSONObjectOptJSONObject;
        CanvasExtra extra2;
        CanvasExtra extra3;
        String filePath2;
        PhotoCanvasBackground background2;
        PhotoCanvasBackground background3;
        if (StoryOptimizeSwitch.LIZJ() && W0().isSocialExpressStory()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(getActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            B0().addView(frameLayout);
            this.l4 = frameLayout;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.gravity = 17;
            ImageView imageView2 = new ImageView(getActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            FrameLayout frameLayout2 = this.l4;
            if (frameLayout2 != null) {
                frameLayout2.addView(imageView2);
            }
            this.k4 = imageView2;
        }
        VEEditor.setLensOneKeyHdrMaxCacheSize(2);
        super.onCreate();
        String strOptString = null;
        this.V3 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
        if (StoryOptimizeSwitch.LIZJ()) {
            if (W0().isSocialExpressStory()) {
                this.b4 = true;
                FrameLayout frameLayout3 = this.l4;
                if (frameLayout3 != null && (imageView = this.k4) != null && (canvasVideoData = W0().canvasVideoData) != null && (extra = canvasVideoData.getExtra()) != null) {
                    CanvasVideoData canvasVideoData2 = W0().canvasVideoData;
                    if (canvasVideoData2 != null && (background3 = canvasVideoData2.getBackground()) != null) {
                        filePath = background3.getFilePath();
                    } else {
                        filePath = null;
                    }
                    if (FileUtils.LJFF(C2268221DjV.LIZIZ(), filePath)) {
                        CanvasVideoData canvasVideoData3 = W0().canvasVideoData;
                        if (canvasVideoData3 != null && (background2 = canvasVideoData3.getBackground()) != null) {
                            filePath2 = background2.getFilePath();
                        } else {
                            filePath2 = null;
                        }
                        frameLayout3.setBackground(Drawable.createFromPath(filePath2));
                    } else {
                        GradientDrawable gradientDrawable = this.P3;
                        if (gradientDrawable != null) {
                            frameLayout3.setBackground(gradientDrawable);
                            ToolsLogUtil.d(C530360KkJ.LIZIZ, "firstFrameSE setPlaceHolder background");
                        }
                    }
                    IStoryService iStoryService = this.V3;
                    if (iStoryService != null) {
                        iStoryService.avPerformanceLog(1, "stream-edit", "firstFrameView#setImageDrawable");
                    }
                    CanvasVideoData canvasVideoData4 = W0().canvasVideoData;
                    if (canvasVideoData4 != null && (extra3 = canvasVideoData4.getExtra()) != null) {
                        customLayout = extra3.getCustomLayout();
                    } else {
                        customLayout = null;
                    }
                    if (!TextUtils.isEmpty(customLayout)) {
                        VideoPublishEditModel videoPublishEditModelW0 = W0();
                        List<String> list = VideoPublishEditModelExtKt.LIZ;
                        Intrinsics.checkNotNullParameter(videoPublishEditModelW0, "<this>");
                        if (VideoPublishEditModelExtKt.LJJLIIIJJI(videoPublishEditModelW0)) {
                            CanvasVideoData canvasVideoData5 = videoPublishEditModelW0.canvasVideoData;
                            if (canvasVideoData5 != null && (extra2 = canvasVideoData5.getExtra()) != null) {
                                customLayout2 = extra2.getCustomLayout();
                            } else {
                                customLayout2 = null;
                            }
                            try {
                                JSONObject jSONObjectOptJSONObject2 = new JSONArray(customLayout2).optJSONObject(0).optJSONObject("component");
                                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("cover")) != null) {
                                    strOptString = jSONObjectOptJSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "gcuslaycovpat", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (FileUtils.LJFF(C2274291DtI.LJFF(this), strOptString)) {
                            try {
                                Pair<Float, Float> pairLJJIII = VideoPublishEditModelExtKt.LJJIII(W0());
                                float fFloatValue = pairLJJIII.getFirst().floatValue();
                                float fFloatValue2 = pairLJJIII.getSecond().floatValue();
                                if (fFloatValue != 0.0f && fFloatValue2 != 0.0f) {
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                                    layoutParams4.width = (int) (fFloatValue * extra.getVideoFrameWidth());
                                    layoutParams4.height = (int) (((fFloatValue2 * 16) / 9) * extra.getVideoFrameWidth());
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams4);
                                    Resources resources = C2274291DtI.LJFF(this).getResources();
                                    Intrinsics.checkNotNull(strOptString);
                                    RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(resources, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strOptString));
                                    roundedBitmapDrawableCreate.setCornerRadius(C1102804Cx.LIZIZ(C2274291DtI.LJFF(this), 14));
                                    imageView.setImageDrawable(roundedBitmapDrawableCreate);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.pre2.awe44", "scuslaycov", "java/lang/Exception", ProfileManager.VERSION);
                                ToolsLogUtil.e(C1776250wDM.LIZIZ, O.C("showCustomLayoutCover failed , reason : ", e2.getMessage()));
                            }
                        }
                        this.v4.observe(this, new AObjectS74S0200000_17(frameLayout3, this, 7));
                    } else {
                        IStoryService iStoryService2 = this.V3;
                        if (iStoryService2 != null && (firstFrameBitmap = iStoryService2.getFirstFrameBitmap()) != null && extra.getVideoFrameWidth() > 0 && extra.getVideoFrameHeight() > 0) {
                            ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                            layoutParams6.width = extra.getVideoFrameWidth();
                            layoutParams6.height = extra.getVideoFrameHeight();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams6);
                            imageView.setImageBitmap(firstFrameBitmap);
                            ToolsLogUtil.d(C530360KkJ.LIZIZ, "firstFrameSE setPlaceHolder video Bitmap");
                            this.v4.observe(this, new AObjectS74S0200000_17(frameLayout3, this, 8));
                        }
                    }
                    IStoryService iStoryService3 = this.V3;
                    if (iStoryService3 != null) {
                        iStoryService3.clearFirstFrameBitmap();
                    }
                }
            }
        } else if (W0().shareToDailySupportStreamEdit()) {
            this.b4 = true;
            CanvasVideoData canvasVideoData6 = W0().canvasVideoData;
            if (canvasVideoData6 != null && (background = canvasVideoData6.getBackground()) != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setColors(new int[]{background.getStartColor(), background.getEndColor()});
                gradientDrawable2.setGradientType(0);
                gradientDrawable2.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawable2.setSize(50, 50);
                A0().setImageDrawable(gradientDrawable2);
                IStoryService iStoryService4 = this.V3;
                if (iStoryService4 != null) {
                    iStoryService4.avPerformanceLog(1, "stream-edit", "firstFrameView#setImageDrawable");
                }
                this.v4.observe(this, new AObjectS155S0100000_17(this, 113));
            }
            this.Q.observe(this, new C513480JyB(new ALambdaS901S0100000_17(this, 836)));
        }
        if (StoryOptimizeSwitch.LIZ()) {
            pN().observe(this, new AObjectS74S0200000_17(this, this.g2, 10));
        } else {
            C0S1W autoEnhanceParams = this.g2.getAutoEnhanceParams();
            Intrinsics.checkNotNullExpressionValue(autoEnhanceParams, "getAutoEnhanceParams(...)");
            pN().observe(this, new AObjectS74S0200000_17(this, autoEnhanceParams, 9));
        }
        C0S2Q c0s2qLIZ = C0S23.LIZ(this.e.LIZLLL.invoke());
        InterfaceC718980S2b value = F0().getValue();
        InterfaceC713140RrR interfaceC713140RrR = (InterfaceC713140RrR) ((LiveData) this.n.getValue()).getValue();
        if (value != null && !Intrinsics.areEqual(value.getClass(), C0S2Q.class) && interfaceC713140RrR != null) {
            new EditFilterDataMigrationHelper(C694790R7a.LIZ(c0s2qLIZ, new InterfaceC713140RrR() { // from class: X.0S21
                @Override // X.InterfaceC713140RrR
                public final float LIZ(FilterBean filterBean) {
                    Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                    return 0.8f;
                }
            }), C694790R7a.LIZ(value, interfaceC713140RrR)).LIZ(new ALambdaS848S0100000_17(this, 1000));
        }
        this.f12499m.observe(this, new AObjectS155S0100000_17(this, 114));
        FilterBean filterBeanLJIIJJI = VideoPublishEditModelExtKt.LJIIJJI(W0(), C2268221DjV.LIZ().LJJZZI().LJI());
        Float filterIntensity = W0().getFilterModel().getFilterIntensity();
        Intrinsics.checkNotNull(filterIntensity);
        int iLJ = C0S6L.LJ(filterBeanLJIIJJI, filterIntensity.floatValue(), new InterfaceC713140RrR() { // from class: X.0Rup
            @Override // X.InterfaceC713140RrR
            public final float LIZ(FilterBean filterBean) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                return C1369560ldP.LIZLLL(filterBean);
            }
        });
        InterfaceC718980S2b value2 = F0().getValue();
        if (value2 != null) {
            value2.LIZ(filterBeanLJIIJJI, iLJ);
        }
        this.f12499m.postValue(new C0S24(true, filterBeanLJIIJJI, false, (String) null, 24));
        MutableLiveData<C719460S3x> mutableLiveData = this.x1;
        mutableLiveData.observe(this, new AObjectS155S0100000_17(this, 115));
        mutableLiveData.observe(this, new C718700S0z());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(B0().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0S1t
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                this.a.C3 = System.currentTimeMillis();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.B0().getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        C2200071Aws c2200071AwsZ0 = z0();
        if (c2200071AwsZ0 != null) {
            c2200071AwsZ0.i = true;
        }
    }

    @Override // X.InterfaceC716300RwX
    public final void tA0(C0S6O callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.G3 = callback;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void e9(boolean z) {
        super.e9(z);
        this.T2.clear();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final boolean fG0(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.e = params.e;
        return super.fG0(params);
    }

    @Override // X.InterfaceC716300RwX
    public final void iK0(ShareMsgParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.B4.LJI(param);
    }

    @Override // X.InterfaceC716300RwX
    public final void sE(C721530SBw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.r4.setValue(model);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final InterfaceC718980S2b u0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return C0S22.LIZ(tag);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void XL0(VEVolumeChangeOp volumeChangeOp) {
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        int i = volumeChangeOp.mType;
        if (i != 0) {
            if (i == 1) {
                volumeChangeOp = VEVolumeChangeOp.ofMusic(volumeChangeOp.mVolume);
            }
        } else {
            volumeChangeOp = VEVolumeChangeOp.ofVoice(volumeChangeOp.mVolume);
        }
        Intrinsics.checkNotNull(volumeChangeOp);
        super.XL0(volumeChangeOp);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0S1w] */
    public final void b1(C0S1W c0s1w) {
        if (c0s1w.LIZ) {
            this.V2 = new VECommonCallback() { // from class: X.0S1w
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str) {
                    boolean z;
                    if (i == 4119 && !this.LIZ.T1) {
                        AwemeEditPreviewComponent awemeEditPreviewComponent = this.LIZ;
                        if (i2 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        awemeEditPreviewComponent.a1(z, true);
                    }
                }
            };
            VEVideoEditor vEVideoEditorSA = sA();
            if (vEVideoEditorSA != null) {
                C0S1H c0s1hLJJ = vEVideoEditorSA.LJJ();
                C718930S1w c718930S1w = this.V2;
                Intrinsics.checkNotNull(c718930S1w);
                c0s1hLJJ.LJJJI(c718930S1w);
            }
            VEVideoEditor vEVideoEditorSA2 = sA();
            if (vEVideoEditorSA2 != null) {
                vEVideoEditorSA2.LJJ().LJJJLIIL(c0s1w.LIZIZ);
            }
            VEVideoEditor vEVideoEditorSA3 = sA();
            if (vEVideoEditorSA3 != null) {
                vEVideoEditorSA3.LJJ().LJJZZI();
            }
            this.H3.postDelayed(new Runnable() { // from class: X.0S1y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.T1 = true;
                    this.a.a1(false, false);
                }
            }, TimeUnit.SECONDS.toMillis(2L));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(X.C0S1H r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.W0()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult r0 = r0.compileProbeResult
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.W0()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult r0 = r0.compileProbeResult
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$ResultStatus r0 = r0.getStatus()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$State r1 = r0.getState()
        L1a:
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$State r0 = com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult.State.CANCEL
            if (r1 != r0) goto L35
        L1e:
            kotlin.Lazy r0 = r3.H2
            java.lang.Object r0 = r0.getValue()
            dmt.av.video.CompileProbeViewModel r0 = (dmt.av.video.CompileProbeViewModel) r0
            kotlin.Lazy r0 = r0.a
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.gamora.editor.CompileProbe r1 = (com.ss.android.ugc.gamora.editor.CompileProbe) r1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.W0()
            r1.LIZIZ(r0)
        L35:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0S2O r2 = r0.getPublishService()
            androidx.fragment.app.FragmentActivity r1 = r3.getActivity()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.W0()
            r2.LJIJJ(r1, r0, r4)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0S2O r0 = r0.getPublishService()
            r0.LIZLLL()
            return
        L54:
            r1 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent.c1(X.0S1H):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(java.lang.Long r22) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent.X0(java.lang.Long):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final void s0(C0S24 c0s24) {
        boolean z;
        VEVideoEditor vEVideoEditorSA;
        FilterBean filterBean;
        String filterFolder;
        C0S1H value;
        if (c0s24 == null) {
            return;
        }
        if (!c0s24.LIZJ) {
            FilterBean filterBean2 = c0s24.LIZIZ;
            if (filterBean2 != null && C1369560ldP.LJ(filterBean2)) {
                z = true;
                VEVideoEditor vEVideoEditorSA2 = sA();
                if (vEVideoEditorSA2 != null) {
                    int iLJIILLIIL = vEVideoEditorSA2.LJIILLIIL();
                    VEVideoEditor vEVideoEditorSA3 = sA();
                    Intrinsics.checkNotNull(vEVideoEditorSA3);
                    FilterBean filterBean3 = vEVideoEditorSA3.LJJIII;
                    if (filterBean3 != null) {
                        this.T2.remove(filterBean3.getFilterFolder());
                        String filterFolder2 = filterBean3.getFilterFolder();
                        FilterBean filterBean4 = c0s24.LIZIZ;
                        if (filterBean4 != null && (filterFolder = filterBean4.getFilterFolder()) != null) {
                            Integer num = this.T2.get(filterFolder);
                            if (num != null) {
                                int iIntValue = num.intValue();
                                if (iIntValue != 1) {
                                    if (iIntValue == 2 && (value = N0().getValue()) != null) {
                                        Intrinsics.checkNotNull(filterFolder2);
                                        d1(value, filterFolder2, filterFolder, 0.0f, iLJIILLIIL);
                                    }
                                } else {
                                    C0S1H value2 = N0().getValue();
                                    if (value2 != null) {
                                        Intrinsics.checkNotNull(filterFolder2);
                                        d1(value2, filterFolder, filterFolder2, 1.0f, iLJIILLIIL);
                                    }
                                }
                            }
                            this.T2.remove(filterFolder);
                        } else {
                            return;
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(this.T2.keySet(), "<get-keys>(...)");
                    if (!r2.isEmpty()) {
                        VEVideoEditor vEVideoEditorSA4 = sA();
                        Intrinsics.checkNotNull(vEVideoEditorSA4);
                        C715310Ruw.LIZLLL("EPreComp#changeFilter", vEVideoEditorSA4.LJJ(), new ALambdaS901S0100000_17(this, 837));
                        this.T2.clear();
                    }
                    VEVideoEditor vEVideoEditorSA5 = sA();
                    if (vEVideoEditorSA5 != null) {
                        vEVideoEditorSA5.LJIIIZ(c0s24.LIZIZ, this.e.LIZ.invoke().booleanValue());
                    }
                }
            } else {
                z = false;
            }
            FilterBean filterBean5 = c0s24.LIZIZ;
            if (filterBean5 != null && filterBean5.getId() != 0) {
                W0().getFilterModel().setSelectedFilterResId(filterBean5.getResId());
                W0().getFilterModel().setEditFilterId(String.valueOf(filterBean5.getId()));
                W0().getFilterModel().setEditFilterLabel(filterBean5.getEnName());
            } else {
                W0().getFilterModel().setSelectedFilterResId(null);
            }
            if (z && (vEVideoEditorSA = sA()) != null && (filterBean = vEVideoEditorSA.LJJIII) != null) {
                this.T2.put(filterBean.getFilterFolder(), 3);
                return;
            }
            return;
        }
        FilterBean filterBean6 = c0s24.LIZIZ;
        if (filterBean6 == null) {
            return;
        }
        String str = c0s24.LIZLLL;
        VEVideoEditor vEVideoEditorSA6 = sA();
        if (vEVideoEditorSA6 == null) {
            return;
        }
        vEVideoEditorSA6.LJII(filterBean6, str);
    }

    @Override // X.InterfaceC716300RwX
    public final void Ci(boolean z, boolean z2) {
        this.z4.setValue(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    public final void a1(boolean z, boolean z2) {
        String str;
        VEVideoEditor vEVideoEditorSA;
        if (!this.o3) {
            this.o3 = true;
            this.T.postValue(Boolean.valueOf(z));
            C718930S1w c718930S1w = this.V2;
            if (c718930S1w != null && (vEVideoEditorSA = sA()) != null) {
                vEVideoEditorSA.LJJ().LLIIIZ(c718930S1w);
            }
            if (z2) {
                str = "receive dld done event";
            } else {
                str = "not receive dld done event";
            }
            C1G59.LIZJ(C1776250wDM.LIZIZ, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void sV0(FilterBean filterBean, FilterBean filterBean2, float f) {
        final C0S1H value;
        if (filterBean != null && filterBean2 != null && (value = N0().getValue()) != null) {
            if (this.e.LIZ.invoke().booleanValue()) {
                InterfaceC713140RrR interfaceC713140RrR = new InterfaceC713140RrR() { // from class: X.0Run
                    @Override // X.InterfaceC713140RrR
                    public final float LIZ(FilterBean filterBean3) {
                        Intrinsics.checkNotNullParameter(filterBean3, "filterBean");
                        float fLIZLLL = C1369560ldP.LIZLLL(filterBean3);
                        if (fLIZLLL == 0.0f) {
                            C0S1H c0s1h = value;
                            String filterFolder = filterBean3.getFilterFolder();
                            Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
                            return c0s1h.LIZ(filterFolder);
                        }
                        return fLIZLLL;
                    }
                };
                InterfaceC718980S2b value2 = F0().getValue();
                Intrinsics.checkNotNull(value2);
                float fLIZLLL = C0S6L.LIZLLL(filterBean, value2, interfaceC713140RrR);
                InterfaceC718980S2b value3 = F0().getValue();
                Intrinsics.checkNotNull(value3);
                Z0(value, filterBean, filterBean2, f, fLIZLLL, C0S6L.LIZLLL(filterBean2, value3, interfaceC713140RrR));
                return;
            }
            Z0(value, filterBean, filterBean2, f, 0.0f, 0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeEditPreviewComponent(ObjectContainer diContainer, VEPreviewParams params, Function1<? super PreviewComponentConfigure, Unit> function1) {
        boolean z;
        super(diContainer, params, function1, 8);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g2 = params;
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1003));
        this.u2 = C680170QfM.LIZ(this.a, C0SFV.class);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.v2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS542S0200000_17(diContainer, this, 114));
        this.x2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS542S0200000_17(diContainer, this, 115));
        this.y2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 1004));
        this.C2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 1005));
        this.G2 = C680170QfM.LIZ(this.a, C0R3M.class);
        this.H2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 999));
        boolean z2 = true;
        if (W0().getVideoEditorType() == 6) {
            z = true;
        } else {
            z = false;
        }
        this.T2 = new HashMap<>();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "AwemeEditPreviewComponent_<init>_safeHandler");
        this.H3 = handlerC285110Azi;
        this.m4 = new MutableLiveData();
        this.n4 = new MutableLiveData();
        this.o4 = C680170QfM.LIZ(this.a, EditPerfMobHelper.class);
        this.p4 = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(753));
        if (z && params.getRecordData().isMultiEditRetake()) {
            z2 = false;
        }
        this.q4 = z2;
        this.r4 = new MutableLiveData<>();
        this.s4 = new MutableLiveData<>();
        this.t4 = new MutableLiveData<>();
        this.u4 = new MutableLiveData<>();
        this.v4 = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        new C692300Qyv(bool);
        this.w4 = new MutableLiveData<>();
        this.x4 = new MutableLiveData<>();
        this.y4 = new MutableLiveData<>();
        this.z4 = new MutableLiveData<>(TuplesKt.to(bool, bool));
        this.A4 = new MutableLiveData<>(bool);
        this.B4 = new C694510R5y<>();
        this.C4 = new MutableLiveData<>();
        this.D4 = new MutableLiveData<>();
        this.E4 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1010));
        this.F4 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(548));
    }

    public final void d1(C0S1H c0s1h, String str, String str2, float f, int i) {
        C715310Ruw.LIZLLL("EPreComp#updateFilterNodes", c0s1h, new ALambdaS240S0300000_17(CollectionsKt__CollectionsKt.arrayListOf(str, str2), (ArrayList<String>) CollectionsKt__CollectionsKt.arrayListOf("leftSlidePosition", "rightSlidePosition"), (ArrayList<String>) CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(f), Float.valueOf(f)), (ArrayList<Float>) 229));
    }

    public final void Z0(C0S1H c0s1h, FilterBean filterBean, FilterBean filterBean2, float f, float f2, float f3) {
        float fAbs;
        if (filterBean == null || filterBean2 == null) {
            return;
        }
        boolean zLJ = C1369560ldP.LJ(filterBean);
        boolean zLJ2 = C1369560ldP.LJ(filterBean2);
        if (zLJ && zLJ2) {
            String filterFolder = filterBean.getFilterFolder();
            String filterFolder2 = filterBean2.getFilterFolder();
            if (f < 0.0f) {
                fAbs = Math.abs(f);
            } else {
                fAbs = 1 - f;
            }
            if (Math.abs(f) < 0.05f) {
                if (f <= 0.0f) {
                    fAbs = 0.0f;
                } else {
                    fAbs = 1.0f;
                }
            }
            VEVideoEditor vEVideoEditorSA = sA();
            if (vEVideoEditorSA != null) {
                int iLJIILLIIL = vEVideoEditorSA.LJIILLIIL();
                if (fAbs == 0.0f) {
                    if (this.T2.containsKey(filterFolder)) {
                        Intrinsics.checkNotNull(filterFolder);
                        Intrinsics.checkNotNull(filterFolder2);
                        d1(c0s1h, filterFolder, filterFolder2, 0.0f, iLJIILLIIL);
                        C715310Ruw.LIZLLL("EPreComp#setFilterScroll0", c0s1h, new ALambdaS901S0100000_17(filterBean, 840));
                        this.T2.remove(filterFolder);
                        return;
                    }
                    return;
                }
                if (fAbs == 1.0f) {
                    if (!this.T2.containsKey(filterFolder2)) {
                        return;
                    }
                    Intrinsics.checkNotNull(filterFolder);
                    Intrinsics.checkNotNull(filterFolder2);
                    d1(c0s1h, filterFolder, filterFolder2, 1.0f, iLJIILLIIL);
                    C715310Ruw.LIZLLL("EPreComp#setFilterScroll1", c0s1h, new ALambdaS901S0100000_17(filterBean2, 841));
                    this.T2.remove(filterFolder2);
                    return;
                }
                if (!this.T2.containsKey(filterFolder)) {
                    C715310Ruw.LIZLLL("EPreComp#setFilterScrollelse", c0s1h, new ALambdaS0S1100001_17(filterFolder, filterBean, f2, 0));
                    this.T2.put(filterFolder, 1);
                }
                if (!this.T2.containsKey(filterFolder2)) {
                    C715310Ruw.LIZLLL("EPreComp#setFilterScroll!r", c0s1h, new ALambdaS0S1100001_17(filterFolder2, filterBean2, f3, 1));
                    this.T2.put(filterFolder2, 2);
                }
                Intrinsics.checkNotNull(filterFolder);
                Intrinsics.checkNotNull(filterFolder2);
                d1(c0s1h, filterFolder, filterFolder2, fAbs, iLJIILLIIL);
            }
        }
    }
}
