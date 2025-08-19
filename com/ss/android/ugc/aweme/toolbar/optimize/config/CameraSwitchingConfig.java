package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C0RRJ;
import X.C1339120kqJ;
import X.C1473905j4;
import X.C1496380ovx;
import X.C680150QfK;
import X.C680170QfM;
import X.C685110QnK;
import X.C685610Qo8;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.optimize.config.CameraSwitchingConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CameraSwitchingConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13037m;
    public final ObjectContainer n;
    public final boolean o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final Lazy r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13038t;
    public boolean u;
    public final AObjectS286S0100000_16 v;
    public final AObjectS286S0100000_16 w;

    public /* synthetic */ CameraSwitchingConfig() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f082687;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.REVERSE_POSITION;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        return this.f13038t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return !this.f;
    }

    public final InterfaceC690560Qw7 LJJJJ() {
        return (InterfaceC690560Qw7) this.p.getValue(this, x[0]);
    }

    public final ShortVideoContext LJJJJI() {
        return (ShortVideoContext) this.q.getValue(this, x[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CameraSwitchingConfig.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CameraSwitchingConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CameraSwitchingConfig.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJJJJ().sz0().observe(this.f13037m, this.v);
        LJJJJ().FX0().observe(this.f13037m, this.v);
        LJJJJ().F71().observe(this.f13037m, this.w);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        int i;
        T tLIZLLL = LJJJJ().sz0().LIZLLL();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(tLIZLLL, bool) && !Intrinsics.areEqual(LJJJJ().FX0().LIZLLL(), bool)) {
            i = 0;
        } else {
            i = 1;
        }
        return i ^ 1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<FeatureCameraToolbarUIConfig> configUI;
        Object next;
        Integer itemNameRes;
        ShortVideoContext shortVideoContextLJJJJI = LJJJJI();
        if (shortVideoContextLJJJJI != null && (creation = shortVideoContextLJJJJI.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (configUI = toolbar.getConfigUI()) != null) {
            Iterator<T> it = configUI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((FeatureCameraToolbarUIConfig) next).getConfigName(), OptimizedRecordToolbarLocalPosition.REVERSE_POSITION.getConfName())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FeatureCameraToolbarUIConfig featureCameraToolbarUIConfig = (FeatureCameraToolbarUIConfig) next;
            if (featureCameraToolbarUIConfig != null && (itemNameRes = featureCameraToolbarUIConfig.getItemNameRes()) != null && itemNameRes.intValue() > 0) {
                Intrinsics.checkNotNull(itemNameRes);
                return itemNameRes.intValue();
            }
            return R.string.__res_0x7f117696;
        }
        return R.string.__res_0x7f117696;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        if (!this.u && view != null) {
            Object tag = view.getTag(R.id._0tr_res_0x7f0aae92);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = -1.0f;
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = -1.0f;
            if (tag != null && (tag instanceof Pair)) {
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
                Pair pair = (Pair) tag;
                if ((pair.getFirst() instanceof Float) && (pair.getSecond() instanceof Float)) {
                    Object first = pair.getFirst();
                    Intrinsics.checkNotNull(first, "null cannot be cast to non-null type kotlin.Float");
                    floatRef.element = ((Float) first).floatValue();
                    Object second = pair.getSecond();
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Float");
                    floatRef2.element = ((Float) second).floatValue();
                }
            }
            ViewPropertyAnimator duration = view.animate().rotationBy(-180.0f).setDuration(200L);
            final SmartImageView smartImageView = (SmartImageView) view;
            duration.withStartAction(new Runnable() { // from class: X.0Qo7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = smartImageView;
                    float f = floatRef.element;
                    if (f == -1.0f) {
                        f = 0.0f;
                    }
                    view2.setRotation(f);
                    this.u = true;
                }
            }).withEndAction(new Runnable() { // from class: X.0Qo6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = smartImageView;
                    float f = floatRef2.element;
                    if (f == -1.0f) {
                        f = 0.0f;
                    }
                    view2.setRotation(f);
                    CameraSwitchingConfig cameraSwitchingConfig = this;
                    cameraSwitchingConfig.f13038t = false;
                    cameraSwitchingConfig.u = false;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        int i;
        String str;
        AccessibilityManager accessibilityManager;
        int i2;
        super.onClick(view);
        if (C685110QnK.LIZ) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "camera_switch", "BlackCoverTransition block switch");
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            if (Intrinsics.areEqual(LJJJJ().sz0().LIZLLL(), Boolean.FALSE)) {
                CreativeStyleToastFactory.LIZJ(LJI(), LJI().getResources().getString(R.string.__res_0x7f110f7f));
            } else {
                CreativeStyleToastFactory.LIZJ(LJI(), LJI().getResources().getString(R.string.__res_0x7f1173e7));
            }
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "camera_switch", "STATE_DISABLE block switch");
            return;
        }
        LJJJJI().getEditReportModel().setHasUsedCameraSwitch(Boolean.TRUE);
        this.f13038t = true;
        LJIILLIIL(true);
        int cameraFacing = LJJJJ().getCameraFacing();
        boolean z = false;
        LJJJJ().Ah1(false);
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "camera_switch", "onClick before switchCamera");
        InterfaceC690560Qw7 interfaceC690560Qw7LJJJJ = LJJJJ();
        TokenCert tokenCertLIZ = C1496380ovx.LIZ("bpea-camera_tools_record_toolbar_switch");
        if (this.o && !((Boolean) ((InterfaceC692890Qzs) this.r.getValue()).isRecording().getValue()).booleanValue()) {
            z = true;
        }
        interfaceC690560Qw7LJJJJ.RD(false, tokenCertLIZ, "shoot_icon", z);
        C685610Qo8.LIZ = true;
        if (cameraFacing == 1) {
            i = R.string.__res_0x7f1123a4;
        } else {
            i = R.string.__res_0x7f1123a3;
        }
        this.s = i;
        Object systemService = LJI().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled() && view != null) {
            FragmentActivity fragmentActivityLJI = LJI();
            if (cameraFacing == 1) {
                i2 = R.string.__res_0x7f11237b;
            } else {
                i2 = R.string.__res_0x7f11237d;
            }
            C1473905j4.LIZ(view, fragmentActivityLJI.getString(i2));
        }
        ShortVideoContext shortVideoContextLJJJJI = LJJJJI();
        if (LJJJJ().getCameraFacing() == 1) {
            str = "front";
        } else {
            str = "back";
        }
        VideoEditPageMobHelper.LJZ(shortVideoContextLJJJJI, "flip_camera", str, 8);
    }

    public CameraSwitchingConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13037m = lifecycleOwner;
        this.n = diContainer;
        this.o = z;
        this.p = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 964));
        if (LJJJJ().isCameraFacingFront()) {
            i = R.string.__res_0x7f1123a3;
        } else {
            i = R.string.__res_0x7f1123a4;
        }
        this.s = i;
        ShortVideoContext shortVideoContextLJJJJI = LJJJJI();
        C0RRJ c0rrj = new C0RRJ();
        shortVideoContextLJJJJI.getEditReportModel().getShootWay();
        shortVideoContextLJJJJI.P2 = c0rrj.LIZ();
        this.v = new AObjectS286S0100000_16(this, 518);
        this.w = new AObjectS286S0100000_16(this, 517);
    }
}
