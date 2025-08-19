package com.ss.android.ugc.gamora.recorder.scan;

import X.AbstractC682460Qj3;
import X.AbstractC707570RiS;
import X.C08VT;
import X.C0R03;
import X.C1097980eZN;
import X.C513660JyT;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680700QgD;
import X.C689300Qu5;
import X.C690460Qvx;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC682130QiW;
import X.InterfaceC684770Qmm;
import X.InterfaceC686450QpU;
import X.InterfaceC687510QrC;
import X.InterfaceC688380Qsb;
import X.InterfaceC688720Qt9;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanLongPressEntranceComponent extends LogicComponent<InterfaceC686450QpU> implements InterfaceC686450QpU, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final ScanLongPressEntranceComponent b;
    public final C689300Qu5 c;
    public final C680700QgD d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final ShortVideoContext i;
    public final C680160QfL j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14032m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        s0(false);
    }

    public final InterfaceC689590QuY t0() {
        return (InterfaceC689590QuY) this.g.getValue(this, s[4]);
    }

    public final InterfaceC692890Qzs u0() {
        return (InterfaceC692890Qzs) this.f.getValue(this, s[3]);
    }

    public final InterfaceC687510QrC x0() {
        return (InterfaceC687510QrC) this.h.getValue(this, s[5]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onDestroy();
        u0().isRecording().LIZ((C08VT) this.n.getValue());
        u0().nA().LIZ((C08VT) this.o.getValue());
        InterfaceC689590QuY interfaceC689590QuYT0 = t0();
        if (interfaceC689590QuYT0 != null && (c694510R5yR0 = interfaceC689590QuYT0.R0()) != null) {
            c694510R5yR0.LIZ((C08VT) this.p.getValue());
        }
        InterfaceC687510QrC interfaceC687510QrCX0 = x0();
        if (interfaceC687510QrCX0 != null && (c692300QyvD11 = interfaceC687510QrCX0.D11()) != null) {
            c692300QyvD11.LIZ((C08VT) this.q.getValue());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        String strP1;
        String strT8;
        String uiTag;
        CameraShootMode cameraShootModeD2;
        super.onStart();
        if (!this.l && !this.f14032m) {
            InterfaceC689590QuY interfaceC689590QuYT0 = t0();
            if (interfaceC689590QuYT0 != null) {
                strP1 = interfaceC689590QuYT0.P1();
            } else {
                strP1 = null;
            }
            InterfaceC689590QuY interfaceC689590QuYT02 = t0();
            if (interfaceC689590QuYT02 != null) {
                strT8 = interfaceC689590QuYT02.t8();
            } else {
                strT8 = null;
            }
            if (!C690460Qvx.LIZ(strP1, strT8)) {
                InterfaceC687510QrC interfaceC687510QrCX0 = x0();
                if (interfaceC687510QrCX0 != null && (cameraShootModeD2 = interfaceC687510QrCX0.d2()) != null) {
                    uiTag = cameraShootModeD2.getUiTag();
                } else {
                    uiTag = null;
                }
                if (!C690460Qvx.LIZ(uiTag, null)) {
                    return;
                }
            }
            s0(true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "switchApi", "getSwitchApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ScanLongPressEntranceComponent.class, "dockBarApi", "getDockBarApi()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onCreate();
        u0().isRecording().LIZIZ((C08VT) this.n.getValue());
        u0().nA().LIZIZ((C08VT) this.o.getValue());
        InterfaceC689590QuY interfaceC689590QuYT0 = t0();
        if (interfaceC689590QuYT0 != null && (c694510R5yR0 = interfaceC689590QuYT0.R0()) != null) {
            c694510R5yR0.LJ((C08VT) this.p.getValue());
        }
        InterfaceC687510QrC interfaceC687510QrCX0 = x0();
        if (interfaceC687510QrCX0 != null && (c692300QyvD11 = interfaceC687510QrCX0.D11()) != null) {
            c692300QyvD11.LIZIZ((C08VT) this.q.getValue());
        }
        ThreadExtensionKt.LIZLLL(2000L, AFLambdaS326S0000000_28.get$arr$(711));
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = s;
        ((InterfaceC688720Qt9) c680150QfK.getValue(this, kPropertyArr[2])).Tl().observe(this, new C513660JyT(new ALambdaS900S0100000_16(this, 1348)));
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) ((InterfaceC419010GOi) objLJII).B41(InterfaceC684770Qmm.class);
        if (interfaceC684770Qmm != null) {
            interfaceC684770Qmm.TM0(new AbstractC682460Qj3<RecordDockBarSlotItemId>() { // from class: X.0Qvp
                @Override // X.AbstractC682460Qj3
                public final boolean LIZ(RecordDockBarSlotItemId params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (this.LIZIZ.k) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "Scan", "NewScanConfig intercept albumPage");
                    }
                    return this.LIZIZ.k;
                }
            });
        }
        InterfaceC688380Qsb interfaceC688380Qsb = (InterfaceC688380Qsb) this.j.getValue(this, kPropertyArr[7]);
        if (interfaceC688380Qsb != null) {
            interfaceC688380Qsb.Ds0(new InterfaceC682130QiW() { // from class: X.0Qvr
                @Override // X.InterfaceC682130QiW
                public final boolean intercept() {
                    if (this.LIZ.k) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "Scan", "ScanLongPress intercept albumPage");
                    }
                    return this.LIZ.k;
                }
            });
        }
    }

    public final void s0(boolean z) {
        if (z) {
            C0R03 c0r03 = (C0R03) this.c.getValue(this, s[0]);
            if (c0r03 != null) {
                c0r03.Nv0(7, (AbstractC707570RiS) this.r.getValue());
                return;
            }
            return;
        }
        C0R03 c0r032 = (C0R03) this.c.getValue(this, s[0]);
        if (c0r032 == null) {
            return;
        }
        c0r032.Im0(7);
    }

    public ScanLongPressEntranceComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new C689300Qu5(diContainer);
        this.d = new C680700QgD(diContainer);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.i = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC688380Qsb.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1275));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1274));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1273));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1278));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1277));
    }

    public final void z0(boolean z, boolean z2) {
        String strP1;
        String strT8;
        String uiTag;
        CameraShootMode cameraShootModeD2;
        int i = C1097980eZN.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processRecordStatus recordStatus: ");
        sb.append(z);
        sb.append(", hasRecordSegment = ");
        sb.append(z2);
        StringBuilderCache.release(sb);
        if (!z && !z2) {
            InterfaceC689590QuY interfaceC689590QuYT0 = t0();
            if (interfaceC689590QuYT0 != null) {
                strP1 = interfaceC689590QuYT0.P1();
            } else {
                strP1 = null;
            }
            InterfaceC689590QuY interfaceC689590QuYT02 = t0();
            if (interfaceC689590QuYT02 != null) {
                strT8 = interfaceC689590QuYT02.t8();
            } else {
                strT8 = null;
            }
            if (!C690460Qvx.LIZ(strP1, strT8)) {
                InterfaceC687510QrC interfaceC687510QrCX0 = x0();
                if (interfaceC687510QrCX0 != null && (cameraShootModeD2 = interfaceC687510QrCX0.d2()) != null) {
                    uiTag = cameraShootModeD2.getUiTag();
                } else {
                    uiTag = null;
                }
                if (!C690460Qvx.LIZ(uiTag, null)) {
                    return;
                }
            }
            s0(true);
            return;
        }
        s0(false);
    }
}
