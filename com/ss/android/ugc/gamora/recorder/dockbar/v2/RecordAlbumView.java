package com.ss.android.ugc.gamora.recorder.dockbar.v2;

import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0RQX;
import X.C0XNL;
import X.C1015860cQv;
import X.C681590Qhe;
import X.C681790Qhy;
import X.C682120QiV;
import X.C692300Qyv;
import X.C701330RWe;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC681950QiE;
import X.InterfaceC686860Qq9;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC730710Seg;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.album.settings.EnterMainAlbumWhenSelectEffect;
import com.ss.android.ugc.aweme.experiment.PartialAccessWhenEnterAlbumFromRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraAlbum;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.vesdk.VEListener;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Feature;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordAlbumView extends FrameLayout {
    public static final /* synthetic */ int y = 0;
    public View a;
    public FrameLayout b;
    public UploadButton c;
    public View d;
    public ViewGroup e;
    public InterfaceC1386040m3z f;
    public InterfaceC1386040m3z g;
    public View h;
    public final C681590Qhe i;
    public boolean j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13986m;
    public InjectHelper n;
    public ObjectContainer o;
    public LifecycleOwner p;
    public Activity q;
    public boolean r;
    public C692300Qyv<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f13987t;
    public Function0<Unit> u;
    public Function0<Boolean> v;
    public final Lazy w;
    public boolean x;

    public final InterfaceC1386040m3z getUploadBubble() {
        return this.g;
    }

    private final int getDp10() {
        return ((Number) this.w.getValue()).intValue();
    }

    public final void LIZ() {
        if (this.j) {
            return;
        }
        this.j = true;
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.start("tool_performance_record_album_cover_loaded_time", "activityCreated");
        }
        LIZLLL();
        UploadButton uploadButton = this.c;
        if (uploadButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
            uploadButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(uploadButton, new AbstractViewOnClickListenerC1395280mIt() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumView$initUploadClickEventIfNeeded$1
            {
                super(LivePhotoEditExperiments.DEFAULT, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(final View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Function0<Boolean> function0 = this.f.v;
                if (function0 != null && function0.invoke().booleanValue()) {
                    return;
                }
                InjectHelper injectHelper = this.f.n;
                Activity activity = null;
                if (injectHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                    injectHelper = null;
                }
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) injectHelper.l.getValue(injectHelper, InjectHelper.f13985m[10]);
                if (interfaceC730710Seg != null) {
                    interfaceC730710Seg.OA();
                }
                Activity activity2 = this.f.q;
                if (activity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    activity2 = null;
                }
                if (CreativePermissionManager.LJIJ(activity2) && ((Number) PartialAccessWhenEnterAlbumFromRecord.LIZ.getValue()).intValue() == 1) {
                    String[] strArr = {"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                    Activity activity3 = this.f.q;
                    if (activity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                    } else {
                        activity = activity3;
                    }
                    final RecordAlbumView recordAlbumView = this.f;
                    CreativePermissionManager.LJJI((FragmentActivity) activity, strArr, 2, new PermissionResultListener() { // from class: X.0Qd8
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            C2268221DjV.LIZ().LIZJ().LJIIIIZZ();
                            recordAlbumView.LJ(v);
                        }
                    });
                    return;
                }
                CreativePermissionManager.LJJIIJ();
                Activity activity4 = this.f.q;
                if (activity4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                } else {
                    activity = activity4;
                }
                CreativePermissionManager.LIZIZ(activity, 1, new ALambdaS541S0200000_16(this.f, v, 131), new ALambdaS489S0200000_16(this.f, v, 414));
            }
        });
    }

    public final C682120QiV getDefaultUpdateView() {
        UploadButton uploadButton = this.c;
        FrameLayout frameLayout = null;
        if (uploadButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
            uploadButton = null;
        }
        TextView tvUpload = uploadButton.getTvUpload();
        Intrinsics.checkNotNullExpressionValue(tvUpload, "getTvUpload(...)");
        FrameLayout frameLayout2 = this.b;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButtonContainer");
        } else {
            frameLayout = frameLayout2;
        }
        return new C682120QiV(frameLayout, tvUpload);
    }

    public final void LIZLLL() {
        EnableMode enable;
        CameraComposer camera;
        Feature feature;
        Integer albumSelectState;
        int iIntValue;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature2;
        FeatureCameraAlbum album;
        InjectHelper injectHelper = this.n;
        UploadButton uploadButton = null;
        if (injectHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper = null;
        }
        Creation creation = injectHelper.LIZIZ().U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature2 = pageCamera.getFeature()) != null && (album = feature2.getAlbum()) != null) {
            enable = album.getEnable();
        } else {
            enable = null;
        }
        if (enable == EnableMode.ENABLEMOEE_FORCE_CLOSE) {
            return;
        }
        InjectHelper injectHelper2 = this.n;
        if (injectHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper2 = null;
        }
        if (injectHelper2.LIZIZ().b.k) {
            return;
        }
        InjectHelper injectHelper3 = this.n;
        if (injectHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper3 = null;
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) injectHelper3.k.getValue(injectHelper3, InjectHelper.f13985m[9]);
        boolean z = false;
        if (interfaceC687510QrC != null && !interfaceC687510QrC.lD0()) {
            return;
        }
        if (this.x && ABManager.getInstance().getBooleanValue(true, "remove_useless_load_album_icon", 31744, false)) {
            return;
        }
        InjectHelper injectHelper4 = this.n;
        if (injectHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper4 = null;
        }
        Creation creation2 = injectHelper4.LIZIZ().U6;
        if (creation2 != null && (camera = creation2.getCamera()) != null && (feature = camera.getFeature()) != null && (albumSelectState = feature.getAlbumSelectState()) != null && ((iIntValue = albumSelectState.intValue()) == 3 || iIntValue == 4)) {
            z = true;
        }
        UploadButton uploadButton2 = this.c;
        if (uploadButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
        } else {
            uploadButton = uploadButton2;
        }
        uploadButton.LIZ(z);
        this.x = true;
    }

    public final void setLoadedImage(boolean z) {
        this.x = z;
    }

    public final void setUploadClickInterceptor(Function0<Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.v = interceptor;
    }

    public final void setUploadVisibility(int i) {
        UploadButton uploadButton = this.c;
        if (uploadButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
            uploadButton = null;
        }
        uploadButton.setVisibility(i);
    }

    public final void setUploadTextViewVisibility(int i) {
        UploadButton uploadButton = this.c;
        if (uploadButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
            uploadButton = null;
        }
        uploadButton.getTvUpload().setVisibility(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.doc1.v2.RecordAlbumView", "com_ss_android_ugc_gamora_recorder_dockbar_v2_RecordAlbumView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(View view) {
        ObjectContainer objectContainer = null;
        if (!((Boolean) EnterMainAlbumWhenSelectEffect.LIZ.getValue()).booleanValue()) {
            ObjectContainer objectContainer2 = this.o;
            if (objectContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diContainer");
                objectContainer2 = null;
            }
            Object objLJII = objectContainer2.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 != null) {
                interfaceC688630Qt0.Dd(true);
                if ((C0RQX.LJJIJLIJ(interfaceC688630Qt0.getCurrentEffect()) || C0RQX.LJJIII(interfaceC688630Qt0.getCurrentEffect())) && !this.r) {
                    interfaceC688630Qt0.dH0();
                    Activity activity = this.q;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity = null;
                    }
                    InjectHelper injectHelper = this.n;
                    if (injectHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                        injectHelper = null;
                    }
                    ShortVideoContext shortVideoContextLIZIZ = injectHelper.LIZIZ();
                    ObjectContainer objectContainer3 = this.o;
                    if (objectContainer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diContainer");
                    } else {
                        objectContainer = objectContainer3;
                    }
                    C681790Qhy.LIZ(activity, shortVideoContextLIZIZ, objectContainer, this.r);
                    return;
                }
            }
        }
        IPM ipm = IPM.LIZ;
        ipm.LJFF("tool_perf_record_open_album", "click_cover", null, null, null, new ALambdaS900S0100000_16(this, 1259));
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(546));
        AVPerformance.a.start("tool_performance_open_album_panel", "DockV2#clickUploadBtn");
        this.k = System.currentTimeMillis();
        if (view != null) {
            InjectHelper injectHelper2 = this.n;
            if (injectHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                injectHelper2 = null;
            }
            if (C701330RWe.LJJIJIIJI(injectHelper2.LIZIZ())) {
                InjectHelper injectHelper3 = this.n;
                if (injectHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                    injectHelper3 = null;
                }
                C1015860cQv.LIZ(view, injectHelper3.LIZIZ().I, "a1128.b27683.c9191.d4271", "2");
            }
        }
        InjectHelper injectHelper4 = this.n;
        if (injectHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper4 = null;
        }
        injectHelper4.LIZJ(InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 1260));
        LIZJ(this, null, false, true, 2);
        Activity activity2 = this.q;
        if (activity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity2 = null;
        }
        InjectHelper injectHelper5 = this.n;
        if (injectHelper5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper5 = null;
        }
        ShortVideoContext shortVideoContextLIZIZ2 = injectHelper5.LIZIZ();
        ObjectContainer objectContainer4 = this.o;
        if (objectContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diContainer");
            objectContainer4 = null;
        }
        C681790Qhy.LIZ(activity2, shortVideoContextLIZIZ2, objectContainer4, this.r);
        ipm.LJI("tool_perf_record_open_album", "album_scene_resume_end", null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordAlbumView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new C681590Qhe();
        this.k = -1L;
        this.f13986m = true;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(context, 1214));
    }

    public static void LIZJ(final RecordAlbumView recordAlbumView, final String str, final boolean z, final boolean z2, int i) {
        InjectHelper injectHelper = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        ObjectContainer objectContainer = recordAlbumView.o;
        if (objectContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diContainer");
            objectContainer = null;
        }
        InterfaceC686860Qq9 interfaceC686860Qq9 = (InterfaceC686860Qq9) objectContainer.LJIILIIL(null, InterfaceC686860Qq9.class);
        if (interfaceC686860Qq9 != null) {
            interfaceC686860Qq9.o9();
        }
        InjectHelper injectHelper2 = recordAlbumView.n;
        if (injectHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            injectHelper2 = null;
        }
        IMediaController.DefaultImpls.stopPrePlay$default(injectHelper2.LIZ().l0().getMediaController(), null, 1, null);
        InjectHelper injectHelper3 = recordAlbumView.n;
        if (injectHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
        } else {
            injectHelper = injectHelper3;
        }
        injectHelper.LIZ().DM0(new VEListener.VECallListener(str, z, z2) { // from class: X.0Qi5
            public final /* synthetic */ String LIZIZ;
            public final /* synthetic */ boolean LIZJ;

            {
                this.LIZJ = z2;
            }

            /* JADX WARN: Removed duplicated region for block: B:107:0x01cd  */
            /* JADX WARN: Removed duplicated region for block: B:232:0x03ce  */
            /* JADX WARN: Removed duplicated region for block: B:239:0x03eb  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x048e  */
            /* JADX WARN: Removed duplicated region for block: B:282:0x0498  */
            /* JADX WARN: Removed duplicated region for block: B:299:0x04c2  */
            /* JADX WARN: Removed duplicated region for block: B:300:0x04c5  */
            /* JADX WARN: Removed duplicated region for block: B:302:0x04cb  */
            /* JADX WARN: Removed duplicated region for block: B:303:0x04cf  */
            /* JADX WARN: Removed duplicated region for block: B:304:0x04d6  */
            /* JADX WARN: Removed duplicated region for block: B:308:0x04de A[PHI: r7
              0x04de: PHI (r7v9 int) = (r7v8 int), (r7v19 int) binds: [B:306:0x04da, B:60:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:311:0x04e3 A[PHI: r7 r10
              0x04e3: PHI (r7v10 int) = (r7v9 int), (r7v18 int) binds: [B:309:0x04df, B:63:0x0133] A[DONT_GENERATE, DONT_INLINE]
              0x04e3: PHI (r10v1 int) = (r10v0 int), (r10v8 int) binds: [B:309:0x04df, B:63:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:314:0x04e8 A[PHI: r6 r7 r10
              0x04e8: PHI (r6v5 int) = (r6v4 int), (r6v21 int) binds: [B:312:0x04e4, B:66:0x013d] A[DONT_GENERATE, DONT_INLINE]
              0x04e8: PHI (r7v11 int) = (r7v10 int), (r7v17 int) binds: [B:312:0x04e4, B:66:0x013d] A[DONT_GENERATE, DONT_INLINE]
              0x04e8: PHI (r10v2 int) = (r10v1 int), (r10v7 int) binds: [B:312:0x04e4, B:66:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:317:0x04ed A[PHI: r6 r7 r9 r10
              0x04ed: PHI (r6v6 int) = (r6v5 int), (r6v20 int) binds: [B:315:0x04e9, B:69:0x0147] A[DONT_GENERATE, DONT_INLINE]
              0x04ed: PHI (r7v12 int) = (r7v11 int), (r7v16 int) binds: [B:315:0x04e9, B:69:0x0147] A[DONT_GENERATE, DONT_INLINE]
              0x04ed: PHI (r9v6 int) = (r9v5 int), (r9v9 int) binds: [B:315:0x04e9, B:69:0x0147] A[DONT_GENERATE, DONT_INLINE]
              0x04ed: PHI (r10v3 int) = (r10v2 int), (r10v6 int) binds: [B:315:0x04e9, B:69:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x013f  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0149  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0153  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0166  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x017f  */
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onDone(int r24) {
                /*
                    Method dump skipped, instructions count: 1352
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C681860Qi5.onDone(int):void");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.scene.Scene r15, com.bytedance.objectcontainer.ObjectContainer r16, androidx.lifecycle.LifecycleOwner r17, android.content.Context r18, android.app.Activity r19, boolean r20, X.C692300Qyv<java.lang.Integer> r21, android.view.ViewGroup r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumView.LIZIZ(com.bytedance.scene.Scene, com.bytedance.objectcontainer.ObjectContainer, androidx.lifecycle.LifecycleOwner, android.content.Context, android.app.Activity, boolean, X.0Qyv, android.view.ViewGroup, kotlin.jvm.functions.Function0):void");
    }
}
