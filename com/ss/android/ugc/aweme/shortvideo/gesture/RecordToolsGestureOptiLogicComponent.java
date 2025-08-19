package com.ss.android.ugc.aweme.shortvideo.gesture;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C0RCI;
import X.C0RCS;
import X.C0RQX;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680650Qg8;
import X.C686940QqH;
import X.C689050Qtg;
import X.C690500Qw1;
import X.C694510R5y;
import X.C698220RKf;
import X.C701330RWe;
import X.C707530RiO;
import X.C707540RiP;
import X.C707550RiQ;
import X.C707560RiR;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688730QtA;
import X.InterfaceC689590QuY;
import X.InterfaceC691210QxA;
import X.InterfaceC692550QzK;
import X.InterfaceC692890Qzs;
import X.InterfaceC696110RCc;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordToolsGestureOptiLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordToolsGestureOptiLogicComponent extends C0RCI {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final AbstractC2274651Dts o;
    public final Lazy p;
    public InterfaceC685810QoS q;
    public final C680150QfK r;
    public final C680650Qg8 s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f12485t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final C690500Qw1 w;
    public final C680150QfK x;
    public final Activity y;
    public final C686940QqH z;

    public final InterfaceC692890Qzs B0() {
        return (InterfaceC692890Qzs) this.r.getValue(this, A[0]);
    }

    public final InterfaceC692550QzK D0() {
        return (InterfaceC692550QzK) this.w.getValue(this, A[5]);
    }

    public final InterfaceC688630Qt0 E0() {
        return (InterfaceC688630Qt0) this.s.getValue(this, A[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f12485t.getValue(this, A[2]);
    }

    @Override // X.C0RCI
    public final C707560RiR s0() {
        return (C707560RiR) this.p.getValue();
    }

    @Override // X.C0RCI, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            C686940QqH interceptor = this.z;
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            t0().Bf(interceptor);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "smartScanApi", "getSmartScanApi()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordToolsGestureOptiLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A0() {
        Effect currentEffect;
        if (((Boolean) B0().isRecording().getValue()).booleanValue() || ((Boolean) B0().nA().getValue()).booleanValue() || getShortVideoContext().LJII() != 0) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null) {
            currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (currentEffect != null || ((C0R1H) this.x.getValue(this, A[6])).Of1().isExposureSeekBarShowing()) {
            return false;
        }
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class);
        if ((interfaceC691210QxA != null && interfaceC691210QxA.aa1()) || getShortVideoContext().LJLLLL()) {
            return false;
        }
        return true;
    }

    @Override // X.C0RCI
    public final C707540RiP x0() {
        if (RecordGestureOptimizeExperiment.LIZ(getShortVideoContext())) {
            return (C707540RiP) RecordGestureOptimizeExperiment.LIZIZ.getValue();
        }
        return new C707540RiP(false, true, true, true, null, null, null, null, null, null, null, null, null, null, new C707530RiO(new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F0() {
        InterfaceC687510QrC interfaceC687510QrC;
        Effect currentEffect;
        C694510R5y c694510R5yU7;
        MutableLiveData<Boolean> mutableLiveDataGy;
        MutableLiveData<Boolean> mutableLiveDataAa1;
        C680160QfL c680160QfL = this.u;
        KProperty<?>[] kPropertyArr = A;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[3]);
        if ((interfaceC689590QuY == null || !interfaceC689590QuY.p70()) && ((interfaceC687510QrC = (InterfaceC687510QrC) this.v.getValue(this, kPropertyArr[4])) == null || !interfaceC687510QrC.lD0())) {
            return false;
        }
        InterfaceC692550QzK interfaceC692550QzKD0 = D0();
        if (interfaceC692550QzKD0 != null && (mutableLiveDataAa1 = interfaceC692550QzKD0.Aa1()) != null && Intrinsics.areEqual(mutableLiveDataAa1.getValue(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC692550QzK interfaceC692550QzKD02 = D0();
        if ((interfaceC692550QzKD02 != null && (mutableLiveDataGy = interfaceC692550QzKD02.Gy()) != null && Intrinsics.areEqual(mutableLiveDataGy.getValue(), Boolean.TRUE)) || ((Boolean) B0().isRecording().getValue()).booleanValue() || C701330RWe.LJJJJI(getShortVideoContext())) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null && (c694510R5yU7 = interfaceC688630Qt0E0.U7()) != null && Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0E02 = E0();
        Effect currentEffect2 = null;
        if (interfaceC688630Qt0E02 != null) {
            currentEffect = interfaceC688630Qt0E02.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (C0RQX.LJJIII(currentEffect)) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0E03 = E0();
        if (interfaceC688630Qt0E03 != null) {
            currentEffect2 = interfaceC688630Qt0E03.getCurrentEffect();
        }
        if (C0RQX.LJJIJLIJ(currentEffect2) || ((C0R1H) this.x.getValue(this, kPropertyArr[6])).Of1().isExposureSeekBarShowing()) {
            return false;
        }
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class);
        if ((interfaceC691210QxA == null || !interfaceC691210QxA.aa1()) && !getShortVideoContext().LJLLLL()) {
            return true;
        }
        return false;
    }

    @Override // X.C0RCI, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "comment_page")) {
            z0(new C689050Qtg(new ALambdaS847S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), new ALambdaS847S0100000_16(this, 515), new C0RCS() { // from class: X.0RCC
            }));
        }
        if (!getShortVideoContext().LJLLLL() && !Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "comment_page")) {
            z0(new C689050Qtg(new ALambdaS847S0100000_16(this, 516), new ALambdaS847S0100000_16(this, 517), new C0RCS() { // from class: X.0RCD
            }));
        }
        if (!Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "comment_page")) {
            z0(new C689050Qtg(new ALambdaS847S0100000_16(this, 518), new ALambdaS847S0100000_16(this, 519), new C0RCS() { // from class: X.0RCE
            }));
            z0(new C689050Qtg(new ALambdaS847S0100000_16(this, 520), new ALambdaS847S0100000_16(this, 521), new C0RCS() { // from class: X.0RCF
            }));
            z0(new C689050Qtg(new ALambdaS847S0100000_16(this, 522), new ALambdaS847S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), new C0RCS() { // from class: X.0RCB
            }));
        }
        this.n.observe(this, new AObjectS286S0100000_16(this, 202));
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            C686940QqH interceptor = this.z;
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            t0().Cf(interceptor);
        }
    }

    public final void z0(C689050Qtg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C707550RiQ c707550RiQ = (C707550RiQ) this.p.getValue();
        c707550RiQ.getClass();
        ((List) c707550RiQ.q.getValue()).add(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0QqH] */
    public RecordToolsGestureOptiLogicComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(diContainer, parentScene, false);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.o = parentScene;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 523));
        this.r = C680170QfM.LIZ(this.b, InterfaceC692890Qzs.class);
        ObjectContainer objectContainer = this.b;
        this.s = new C680650Qg8(objectContainer);
        this.f12485t = C680170QfM.LIZ(objectContainer, ShortVideoContext.class);
        this.u = C680170QfM.LIZIZ(this.b, InterfaceC689590QuY.class);
        this.v = C680170QfM.LIZIZ(this.b, InterfaceC687510QrC.class);
        ObjectContainer objectContainer2 = this.b;
        this.w = new C690500Qw1(objectContainer2);
        this.x = C680170QfM.LIZ(objectContainer2, InterfaceC687550QrG.class);
        this.y = (Activity) this.b.LJIILIIL(null, Activity.class);
        this.z = new InterfaceC696110RCc() { // from class: X.0QqH
            @Override // X.InterfaceC696110RCc
            public final boolean LIZ(float f, float f2) {
                RecordToolsGestureOptiLogicComponent recordToolsGestureOptiLogicComponent = this.LIZ;
                RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) recordToolsGestureOptiLogicComponent.findReadyComponent(recordToolsGestureOptiLogicComponent, RecordRatioApiComponent.class);
                if (recordRatioApiComponent == null || recordRatioApiComponent.Ni0(f2)) {
                    RecordToolsGestureOptiLogicComponent recordToolsGestureOptiLogicComponent2 = this.LIZ;
                    InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) recordToolsGestureOptiLogicComponent2.findReadyComponent(recordToolsGestureOptiLogicComponent2, InterfaceC684770Qmm.class);
                    if (interfaceC684770Qmm != null && !interfaceC684770Qmm.PJ0(f2)) {
                        return false;
                    }
                }
                return true;
            }
        };
    }
}
