package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component;

import X.C0RHL;
import X.C1496380ovx;
import X.C680150QfK;
import X.C680170QfM;
import X.C680950Qgc;
import X.C683110Qk6;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC680880QgV;
import X.InterfaceC681110Qgs;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import bytekn.foundation.logger.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AIGCShootModeLogicComponent extends LogicComponent<InterfaceC680880QgV> implements InterfaceC680880QgV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final AIGCShootModeLogicComponent b;
    public final C694510R5y<String> c;
    public final C694510R5y<CameraState> d;
    public final AIGCCameraManager e;
    public final C694510R5y<Pair<Integer, Integer>> f;
    public final C694510R5y g;
    public final C694510R5y h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12231m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final List<String> p;
    public final Lazy q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f12232t;

    @Override // X.InterfaceC680880QgV
    public final C694510R5y HB0() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC680880QgV
    public final C694510R5y s6() {
        return this.g;
    }

    @Override // X.InterfaceC680880QgV
    public final C694510R5y ud1() {
        return this.h;
    }

    @Override // X.InterfaceC680880QgV
    public final CameraState KQ() {
        return this.e.LIZJ;
    }

    @Override // X.InterfaceC680880QgV
    public final List<String> Nv() {
        return CollectionsKt___CollectionsKt.toList(this.p);
    }

    @Override // X.InterfaceC680880QgV
    public final int SJ0() {
        return this.e.LJFF;
    }

    @Override // X.InterfaceC680880QgV
    public final int rd1() {
        return ((Number) this.e.LIZ.getValue()).intValue();
    }

    public final InterfaceC681110Qgs s0() {
        return (InterfaceC681110Qgs) this.f12231m.getValue(this, u[4]);
    }

    public final InterfaceC690560Qw7 t0() {
        return (InterfaceC690560Qw7) this.i.getValue(this, u[0]);
    }

    @Override // X.InterfaceC680880QgV
    public final boolean exit() {
        if (this.e.LIZJ == CameraState.RETAKE) {
            s0().i31(this.p);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        AIGCCameraManager aIGCCameraManager = this.e;
        aIGCCameraManager.LIZLLL = 0;
        aIGCCameraManager.LJ = aIGCCameraManager.LJFF;
        aIGCCameraManager.LJFF = -1;
        aIGCCameraManager.LIZJ = CameraState.RESET;
    }

    @Override // X.InterfaceC680880QgV
    public final void Dl() {
        ((ArrayList) this.p).clear();
        AIGCCameraManager aIGCCameraManager = this.e;
        aIGCCameraManager.LIZLLL = 0;
        aIGCCameraManager.LJ = aIGCCameraManager.LJFF;
        aIGCCameraManager.LJFF = -1;
        CameraState cameraState = CameraState.RESET;
        aIGCCameraManager.LIZJ = cameraState;
        this.d.LJI(cameraState);
        x0(this.e.LIZJ);
    }

    public final void u0() {
        if (!this.r) {
            return;
        }
        Log.INSTANCE.d("aigc_record", "reopen camera");
        t0().CO0(C1496380ovx.LIZ("bpea-camera_tools_aigc_record_captured_done"), true);
        ((C683110Qk6) this.q.getValue()).d = false;
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) findReadyComponent(this, RecordRatioApiComponent.class);
        if (recordRatioApiComponent != null) {
            recordRatioApiComponent.ia0();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "recordRatioApi", "getRecordRatioApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "aigcPhotoPreviewApi", "getAigcPhotoPreviewApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/preview/AIGCPhotoPreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AIGCShootModeLogicComponent.class, "mobParams", "getMobParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraMobParams;", 0);
        Reflection.property1(propertyReference1Impl7);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC690730QwO.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC690730QwO.class, new ALambdaS370S0000000_16(5));
        }
        if (this.a.LIZLLL(RecordRatioApiComponent.class)) {
            whenReadyOrThrowInternal(this.a, RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 376));
        }
        t0().i41().observe(this, new AObjectS286S0100000_16(this, 134));
        ((InterfaceC692890Qzs) this.j.getValue(this, u[1])).wH().observe(this, new AObjectS286S0100000_16(this, 135));
        if (this.a.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.a, C0RHL.class, new ALambdaS900S0100000_16(this, 377));
        }
        t0().O21().observe(this, new AObjectS286S0100000_16(this, 136));
        t0().cY0().observe(this, new AObjectS286S0100000_16(this, 137));
        s0().h50().observe(this, new AObjectS286S0100000_16(this, 138));
        s0().HR().observe(this, new AObjectS286S0100000_16(this, 139));
        s0().J11().observe(this, new AObjectS286S0100000_16(this, 133));
    }

    @Override // X.InterfaceC680880QgV
    public final void TY0(CameraState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        AIGCCameraManager aIGCCameraManager = this.e;
        aIGCCameraManager.getClass();
        aIGCCameraManager.LIZIZ = state;
    }

    public AIGCShootModeLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        C694510R5y<String> c694510R5y = new C694510R5y<>();
        this.c = c694510R5y;
        C694510R5y<CameraState> c694510R5y2 = new C694510R5y<>();
        this.d = c694510R5y2;
        this.e = new AIGCCameraManager();
        this.f = new C694510R5y<>();
        this.g = c694510R5y;
        this.h = c694510R5y2;
        this.i = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.k = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.l = C680170QfM.LIZ(diContainer, RecordRatioApiComponent.class);
        this.f12231m = C680170QfM.LIZ(diContainer, InterfaceC681110Qgs.class);
        this.n = C680170QfM.LIZ(diContainer, AICreationLoraBusinessParams.class);
        this.o = C680170QfM.LIZ(diContainer, AICreationLoraMobParams.class);
        this.p = new ArrayList();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 413));
        this.r = true;
        this.s = true;
    }

    public final void x0(CameraState cameraState) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateByCameraState ");
        sb.append(cameraState);
        log.d("aigc_record", StringBuilderCache.release(sb));
        int i = C680950Qgc.LIZ[cameraState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        u0();
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                u0();
                return;
            }
            u0();
            return;
        }
        if (this.r) {
            return;
        }
        log.d("aigc_record", "close camera");
        t0().Kf1(C1496380ovx.LIZ("bpea-camera_tools_aigc_record_captured_done"), true, false);
        ((C683110Qk6) this.q.getValue()).d = false;
    }
}
