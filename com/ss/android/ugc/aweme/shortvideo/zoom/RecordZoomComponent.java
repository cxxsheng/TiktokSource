package com.ss.android.ugc.aweme.shortvideo.zoom;

import X.AbstractC2274651Dts;
import X.C1339120kqJ;
import X.C1382280lxv;
import X.C2252381Cz3;
import X.C512240JwB;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682580QjF;
import X.C684930Qn2;
import X.C684940Qn3;
import X.C692300Qyv;
import X.C701330RWe;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685010QnA;
import X.InterfaceC685240QnX;
import X.InterfaceC685630QoA;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC704500RdV;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.CameraTypeUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraZoom;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VECameraSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordZoomComponent extends LogicComponent<InterfaceC685630QoA> implements InterfaceC685630QoA, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Lazy A;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final RecordZoomComponent f;
    public final C692300Qyv<Boolean> g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12650m;
    public final C692300Qyv<Float> n;
    public final DistinctMutableLiveState<Float> o;
    public final C692300Qyv<Ratio> p;
    public final List<Float> q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f12651t;
    public List<Integer> u;
    public float v;
    public boolean w;
    public volatile boolean x;
    public volatile float y;
    public final RecordZoomComponent$cameraOpenListener$1 z;

    @Override // X.InterfaceC685630QoA
    public final float Ut0() {
        return this.v;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.l.getValue(this, B[4]);
    }

    public final InterfaceC690560Qw7 s0() {
        return (InterfaceC690560Qw7) this.h.getValue(this, B[0]);
    }

    public final RecordZoomScene u0() {
        return (RecordZoomScene) this.A.getValue();
    }

    public final InterfaceC687510QrC x0() {
        return (InterfaceC687510QrC) this.j.getValue(this, B[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        s0().l0().getCameraController().LLJZIJLIL(this.z);
    }

    public final boolean A0() {
        String strP1;
        InterfaceC687510QrC interfaceC687510QrCX0;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.i.getValue(this, B[1]);
        if (interfaceC689590QuY != null) {
            strP1 = interfaceC689590QuY.P1();
        } else {
            strP1 = null;
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        if ((Intrinsics.areEqual(strP1, FamiliarRecordPageUtil.LJIIZILJ) || ((interfaceC687510QrCX0 = x0()) != null && interfaceC687510QrCX0.ex0())) && this.d) {
            return true;
        }
        return false;
    }

    public final boolean B0() {
        EnableMode enable;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraZoom zoom;
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (zoom = feature.getZoom()) != null) {
            enable = zoom.getEnable();
        } else {
            enable = null;
        }
        if (enable == EnableMode.ENABLEMOEE_FORCE_OPEN) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if ((A0() || B0()) && !this.w) {
            if (!s0().isCameraFacingFront()) {
                zA0(t0());
            } else {
                zA0(1.0f);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordZoomComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordZoomComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordZoomComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordZoomComponent.class, "planCApiComponent", "getPlanCApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordZoomComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordZoomComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final float t0() {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraZoom zoom;
        Float defaultZoom;
        if (s0().isCameraFacingFront()) {
            return 1.0f;
        }
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (zoom = feature.getZoom()) != null && (defaultZoom = zoom.getDefaultZoom()) != null) {
            if (!this.q.contains(defaultZoom)) {
                return 1.0f;
            }
            return defaultZoom.floatValue();
        }
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) findReadyComponent(this, RecordRatioApiComponent.class);
        if (recordRatioApiComponent == null) {
            return 1.0f;
        }
        int i = C684940Qn3.LIZ[recordRatioApiComponent.M40().ordinal()];
        if (i == 1 || i != 2) {
            return 1.0f;
        }
        return 2.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D0() {
        boolean z;
        boolean zAreEqual;
        CameraShootMode cameraShootModeD2;
        boolean z2;
        CameraShootMode cameraShootModeD22;
        InterfaceC685010QnA interfaceC685010QnACl0;
        C692300Qyv<Boolean> c692300QyvTb;
        C692300Qyv c692300QyvRu0;
        Integer num;
        boolean zIsCameraFacingFront = s0().isCameraFacingFront();
        boolean zLJIIIIZZ = s0().l0().getCameraController().LLILLL().LJIIIIZZ();
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = B;
        boolean z3 = ((C682580QjF) ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[3])).RP().getValue()).LIZ;
        InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) findReadyComponent(this, InterfaceC685240QnX.class);
        if (interfaceC685240QnX != null && (c692300QyvRu0 = interfaceC685240QnX.ru0()) != null && (num = (Integer) c692300QyvRu0.getValue()) != null && num.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.f12650m.getValue(this, kPropertyArr[5]);
        if (interfaceC690730QwO != null && (interfaceC685010QnACl0 = interfaceC690730QwO.Cl0()) != null && (c692300QyvTb = interfaceC685010QnACl0.Tb()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvTb.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        InterfaceC687510QrC interfaceC687510QrCX0 = x0();
        CameraShootMode cameraShootModeD23 = null;
        if (interfaceC687510QrCX0 != null) {
            cameraShootModeD2 = interfaceC687510QrCX0.d2();
        } else {
            cameraShootModeD2 = null;
        }
        if (cameraShootModeD2 != CameraShootMode.SHOOT_MODE_PHOTO_M) {
            if (B0()) {
                InterfaceC687510QrC interfaceC687510QrCX02 = x0();
                if (interfaceC687510QrCX02 != null) {
                    cameraShootModeD22 = interfaceC687510QrCX02.d2();
                } else {
                    cameraShootModeD22 = null;
                }
                if (cameraShootModeD22 != CameraShootMode.SHOOT_MODE_PHOTO) {
                    InterfaceC687510QrC interfaceC687510QrCX03 = x0();
                    if (interfaceC687510QrCX03 != null) {
                        cameraShootModeD23 = interfaceC687510QrCX03.d2();
                    }
                    if (cameraShootModeD23 != CameraShootMode.SHOOT_MODE_QUICK) {
                    }
                }
                z2 = false;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = !CameraTypeUtils.isNotCamera1(this.r);
        if (A0()) {
            if (!zIsCameraFacingFront && !zLJIIIIZZ && !z && !z3 && !z2 && !zAreEqual) {
                return false;
            }
        } else {
            if (zIsCameraFacingFront || zLJIIIIZZ || !z3 || z || !this.e || zAreEqual || z4) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        ?? EmptyList;
        ?? EmptyList2;
        String uiTag;
        CameraShootMode cameraShootModeD2;
        super.onCreate();
        C1382280lxv.LIZ(this.a, this.c, u0(), "RecordZoomScene");
        s0().l0().getCameraController().LLLIIIL(this.z);
        s0().t60().observe(this, new C512240JwB(new ALambdaS900S0100000_16(this, 763)));
        String strLJJJLIIL = C701330RWe.LJJJLIIL(getShortVideoContext());
        if (strLJJJLIIL == null) {
            strLJJJLIIL = "";
        }
        C684930Qn2 c684930Qn2LJ = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName = RecordZoomComponent.class.getSimpleName();
        List<String> listLIZJ = c684930Qn2LJ.LIZJ();
        if (listLIZJ != null) {
            EmptyList = new ArrayList();
            for (Object obj : listLIZJ) {
                if (obj != null) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZ = c684930Qn2LJ.LIZ();
        if (listLIZ != null) {
            EmptyList2 = new ArrayList();
            for (Object obj2 : listLIZ) {
                if (obj2 != null) {
                    EmptyList2.add(obj2);
                }
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = false;
        if (c684930Qn2LJ.LIZIZ() && ((EmptyList.isEmpty() || EmptyList.contains(strLJJJLIIL)) && (EmptyList2.isEmpty() || !EmptyList2.contains(simpleName)))) {
            if (s0().t60().getValue() != null) {
                z = true;
            }
            this.x = z;
        }
        C680160QfL c680160QfL = this.i;
        KProperty<?>[] kPropertyArr = B;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.R0().observe(this, new AObjectS286S0100000_16(this, 321));
        }
        InterfaceC687510QrC interfaceC687510QrCX0 = x0();
        if (interfaceC687510QrCX0 != null) {
            interfaceC687510QrCX0.D11().observe(this, new AObjectS286S0100000_16(this, 322));
        }
        s0().ty0().observe(this, new AObjectS286S0100000_16(this, 323));
        s0().i41().observe(this, new AObjectS286S0100000_16(this, 324));
        s0().HY().observe(this, new AObjectS286S0100000_16(this, 325));
        s0().F71().observe(this, new AObjectS286S0100000_16(this, 326));
        s0().Nl0().observe(this, new AObjectS286S0100000_16(this, 315));
        s0().jX0().observe(this, new AObjectS286S0100000_16(this, 316));
        ((InterfaceC684500QmL) this.k.getValue(this, kPropertyArr[3])).RP().observe(this, new AObjectS286S0100000_16(this, 317));
        if (this.b.LIZLLL(InterfaceC685240QnX.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(this, 757));
        }
        if (this.b.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 758));
        }
        if (this.b.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 759));
        }
        if (this.b.LIZLLL(RecordRatioApiComponent.class)) {
            whenReadyOrThrowInternal(this.b, RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 760));
        }
        if (this.b.LIZLLL(InterfaceC690730QwO.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC690730QwO.class, new ALambdaS900S0100000_16(this, 761));
        }
        if (C2252381Cz3.LIZIZ.LIZIZ().LJI() && this.b.LIZLLL(InterfaceC688720Qt9.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC688720Qt9.class, new ALambdaS900S0100000_16(this, 762));
        }
        if (B0()) {
            InterfaceC687510QrC interfaceC687510QrCX02 = x0();
            if (interfaceC687510QrCX02 != null && (cameraShootModeD2 = interfaceC687510QrCX02.d2()) != null) {
                uiTag = cameraShootModeD2.getUiTag();
            } else {
                uiTag = null;
            }
            Qc1(uiTag);
        }
    }

    public final void E0(boolean z) {
        Float fValueOf;
        DistinctMutableLiveState<Float> distinctMutableLiveState = this.o;
        if (z) {
            fValueOf = Float.valueOf(-UIUtils.dip2Px(30.0f));
        } else {
            fValueOf = Float.valueOf(0.0f);
        }
        distinctMutableLiveState.LJFF(fValueOf);
    }

    @Override // X.InterfaceC685630QoA
    public final void vr(float f) {
        if (this.g.getValue().booleanValue()) {
            F0(f);
        }
    }

    @Override // X.InterfaceC685630QoA
    public final void Qc1(Object obj) throws Resources.NotFoundException {
        if (!z0(obj) || this.a.isShowing(u0())) {
            return;
        }
        if (this.a.isAdded(u0())) {
            this.a.show(u0(), R.anim.fade_in);
        } else {
            this.a.add(this.c, u0(), "RecordZoomScene");
        }
    }

    @Override // X.InterfaceC685630QoA
    public final void wW0(Object obj) {
        if (z0(obj)) {
            return;
        }
        if (this.a.isAdded(u0())) {
            this.a.hide(u0());
        }
        if (A0()) {
            this.p.LJFF(Ratio.RATIO_9_TO_16);
        }
    }

    public final boolean z0(Object obj) {
        CharSequence charSequence;
        if (obj instanceof CharSequence) {
            charSequence = (CharSequence) obj;
        } else {
            charSequence = null;
        }
        if (this.d) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (TextUtils.equals(charSequence, FamiliarRecordPageUtil.LJIIZILJ)) {
                return true;
            }
        }
        if (B0()) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (TextUtils.equals(charSequence, FamiliarRecordPageUtil.LIZLLL) || TextUtils.equals(charSequence, FamiliarRecordPageUtil.LJFF)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC685630QoA
    public final void zA0(float f) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateZoom last zoom ");
        sb.append(f);
        ToolsLogUtil.i(c1339120kqJ, "RecordZoomComponent", StringBuilderCache.release(sb));
        this.v = f;
        this.n.LJFF(Float.valueOf(f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f0, code lost:
    
        if (r10 < 1.0f) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f2, code lost:
    
        r6 = r9.s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f4, code lost:
    
        if (r6 > 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f6, code lost:
    
        r6 = r9.u.size() - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F0(float r10) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent.F0(float):void");
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent$cameraOpenListener$1] */
    public RecordZoomComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.voj;
        this.d = false;
        this.e = z;
        this.f = this;
        this.g = new C692300Qyv<>(Boolean.FALSE);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.l = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f12650m = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        Float fValueOf = Float.valueOf(1.0f);
        this.n = new C692300Qyv<>(fValueOf);
        this.o = new DistinctMutableLiveState<>(Float.valueOf(0.0f));
        this.p = new C692300Qyv<>(Ratio.RATIO_9_TO_16);
        this.q = CollectionsKt__CollectionsKt.mutableListOf(fValueOf, Float.valueOf(2.0f), Float.valueOf(3.0f));
        this.r = VECameraSettings.CAMERA_TYPE.TYPE1.ordinal();
        this.u = CollectionsKt__CollectionsKt.emptyList();
        this.v = 1.0f;
        this.w = true;
        this.y = -1.0f;
        this.z = new InterfaceC704500RdV() { // from class: com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent$cameraOpenListener$1
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                this.LIZ.x = false;
                C620802Nn.LIZ(new ALambdaS847S0100000_16(this.LIZ, 756));
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                this.LIZ.x = false;
            }
        };
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 757));
    }
}
