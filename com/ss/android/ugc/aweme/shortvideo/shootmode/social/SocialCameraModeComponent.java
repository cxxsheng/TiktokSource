package com.ss.android.ugc.aweme.shortvideo.shootmode.social;

import X.AbstractC2274651Dts;
import X.C0K3D;
import X.C1339120kqJ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684060Qld;
import X.C687530QrE;
import X.C688800QtH;
import X.C691750Qy2;
import X.InterfaceC383470Ety;
import X.InterfaceC685630QoA;
import X.InterfaceC685990Qok;
import X.InterfaceC687120QqZ;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688720Qt9;
import X.InterfaceC688730QtA;
import X.InterfaceC688740QtB;
import X.InterfaceC688790QtG;
import X.InterfaceC690560Qw7;
import X.InterfaceC691210QxA;
import androidx.lifecycle.Observer;
import com.bytedance.android.ug.Log;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SocialCameraModeComponent extends BaseShootModeComponent<InterfaceC685990Qok> implements InterfaceC685990Qok {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer c;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final SocialCameraModeComponent j;
    public AVMusic k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12543m;
    public final Lazy n;
    public final Lazy o;
    public final SocialCameraModeComponent$frameVECommonCallback$1 p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.d;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.g.getValue(this, q[2]);
    }

    public final InterfaceC690560Qw7 u0() {
        return (InterfaceC690560Qw7) this.i.getValue(this, q[4]);
    }

    public final InterfaceC688720Qt9 x0() {
        return (InterfaceC688720Qt9) this.e.getValue(this, q[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        InterfaceC688740QtB interfaceC688740QtB = (InterfaceC688740QtB) this.h.getValue(this, q[3]);
        if (interfaceC688740QtB != null) {
            interfaceC688740QtB.vP();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Log.d("SocialCameraModeComponent", "onCreate call");
        x0().Fo().observeForever((Observer) this.o.getValue());
        x0().Tl().observe(this, new C0K3D(new ALambdaS900S0100000_16(this, 650)));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        IRecorder iRecorder;
        IRecorderCallbackRegistry recorderCallbackRegistry;
        super.onDestroy();
        x0().Fo().removeObserver((Observer) this.o.getValue());
        InterfaceC690560Qw7 interfaceC690560Qw7U0 = u0();
        if (interfaceC690560Qw7U0 != null && (iCaptureSessionServiceL0 = interfaceC690560Qw7U0.l0()) != null && (iRecorder = iCaptureSessionServiceL0.getIRecorder()) != null && (recorderCallbackRegistry = iRecorder.getRecorderCallbackRegistry()) != null) {
            recorderCallbackRegistry.LJII(this.p);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialCameraModeComponent.class, "switchRootApi", "getSwitchRootApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialCameraModeComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialCameraModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SocialCameraModeComponent.class, "storyHintApi", "getStoryHintApi()Lcom/ss/android/ugc/aweme/social/camera/tab/SocialCameraTabHintApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SocialCameraModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        IRecorder iRecorder;
        IRecorderCallbackRegistry recorderCallbackRegistry;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        this.f12543m = false;
        InterfaceC690560Qw7 interfaceC690560Qw7U0 = u0();
        if (interfaceC690560Qw7U0 != null && (iCaptureSessionServiceL0 = interfaceC690560Qw7U0.l0()) != null && (iRecorder = iCaptureSessionServiceL0.getIRecorder()) != null && (recorderCallbackRegistry = iRecorder.getRecorderCallbackRegistry()) != null) {
            recorderCallbackRegistry.LJII(this.p);
        }
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) {
        CameraShootMode cameraShootModeFindCameraShootModeByLabel;
        Object next;
        CameraShootMode cameraShootModeLIZLLL;
        Float fValueOf;
        Boolean boolValueOf;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraTab tab;
        String strFindSubLandingModeId;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        IRecorder iRecorder;
        IRecorderCallbackRegistry recorderCallbackRegistry;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        this.l = System.currentTimeMillis();
        InterfaceC690560Qw7 interfaceC690560Qw7U0 = u0();
        if (interfaceC690560Qw7U0 != null && (iCaptureSessionServiceL0 = interfaceC690560Qw7U0.l0()) != null && (iRecorder = iCaptureSessionServiceL0.getIRecorder()) != null && (recorderCallbackRegistry = iRecorder.getRecorderCallbackRegistry()) != null) {
            recorderCallbackRegistry.LJIIIIZZ(this.p);
        }
        InterfaceC688720Qt9 interfaceC688720Qt9X0 = x0();
        Creation creation = (Creation) this.n.getValue();
        FeatureConfig featureConfig = ((Creation) this.n.getValue()).getFeatureConfig();
        String label = null;
        if (featureConfig != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (tab = feature.getTab()) != null && (strFindSubLandingModeId = tab.findSubLandingModeId()) != null) {
            cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(strFindSubLandingModeId);
        } else {
            cameraShootModeFindCameraShootModeByLabel = null;
        }
        interfaceC688720Qt9X0.GM0(new C691750Qy2(creation, cameraShootModeFindCameraShootModeByLabel, null, null, null, null, null, null, null, null, new ArrayList()));
        Iterator<T> it = t0().BH0().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC687120QqZ) next).LIZIZ() == switchEvent.LIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC687120QqZ interfaceC687120QqZ = (InterfaceC687120QqZ) next;
        if (interfaceC687120QqZ != null) {
            cameraShootModeLIZLLL = interfaceC687120QqZ.LIZLLL();
        } else {
            cameraShootModeLIZLLL = null;
        }
        InterfaceC688720Qt9 interfaceC688720Qt9X02 = x0();
        CameraShootMode cameraShootMode = switchEvent.LIZIZ;
        CameraShootMode cameraShootMode2 = switchEvent.LIZ;
        InterfaceC685630QoA interfaceC685630QoA = (InterfaceC685630QoA) findReadyComponent(this, InterfaceC685630QoA.class);
        if (interfaceC685630QoA != null) {
            fValueOf = Float.valueOf(interfaceC685630QoA.Ut0());
        } else {
            fValueOf = null;
        }
        int i = switchEvent.LIZLLL;
        AVMusic aVMusic = this.k;
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class);
        if (interfaceC691210QxA != null) {
            boolValueOf = Boolean.valueOf(interfaceC691210QxA.sF());
        } else {
            boolValueOf = null;
        }
        interfaceC688720Qt9X02.lj1(new C688800QtH(cameraShootMode, cameraShootMode2, fValueOf, i, cameraShootModeLIZLLL, aVMusic, boolValueOf));
        x0().Ly0(C684060Qld.LIZ);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch to social: toMode: ");
        sb.append(switchEvent.LIZIZ.getLabel());
        sb.append(", fromMode：");
        CameraShootMode cameraShootMode3 = switchEvent.LIZ;
        if (cameraShootMode3 != null) {
            label = cameraShootMode3.getLabel();
        }
        sb.append(label);
        sb.append(", changeType: ");
        sb.append(switchEvent.LIZLLL);
        ToolsLogUtil.i(c1339120kqJ, "SocialCameraModeComponent", StringBuilderCache.release(sb));
        InterfaceC688740QtB interfaceC688740QtB = (InterfaceC688740QtB) this.h.getValue(this, q[3]);
        if (interfaceC688740QtB != null) {
            interfaceC688740QtB.QC();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.ss.android.ugc.aweme.shortvideo.shootmode.social.SocialCameraModeComponent$frameVECommonCallback$1] */
    public SocialCameraModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = registerShootMode;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC688740QtB.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC690560Qw7.class);
        this.j = this;
        this.f12543m = true;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 308));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 688));
        this.p = new InterfaceC688790QtG() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.social.SocialCameraModeComponent$frameVECommonCallback$1
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
                    ThreadExtensionKt.postOnUIThread(0L, new ALambdaS541S0200000_16(this.LIZ, this, 73));
                }
            }
        };
    }
}
