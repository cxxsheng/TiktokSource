package com.ss.android.ugc.gamora.recorder.volumekeyrecord;

import X.AbstractC694000R3z;
import X.C0R40;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686960QqJ;
import X.C690170QvU;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701330RWe;
import X.InterfaceC383470Ety;
import X.InterfaceC429700GmL;
import X.InterfaceC429710GmM;
import X.InterfaceC429720GmN;
import X.InterfaceC680210QfQ;
import X.InterfaceC682780QjZ;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC688480Qsl;
import X.InterfaceC688490Qsm;
import X.InterfaceC688550Qss;
import X.InterfaceC689590QuY;
import X.InterfaceC690700QwL;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class VolumeKeyRecordLogicComponent extends LogicComponent<InterfaceC690700QwL> implements InterfaceC690700QwL, InterfaceC429700GmL, InterfaceC429720GmN, InterfaceC429710GmM, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final VolumeKeyRecordLogicComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public boolean i;
    public final Set<InterfaceC688490Qsm> j;
    public final C692300Qyv<Boolean> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14039m;
    public boolean n;
    public final AObjectS286S0100000_16 o;
    public final AObjectS286S0100000_16 p;
    public boolean q;
    public boolean r;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // X.InterfaceC690700QwL
    public final void j8() {
        this.k.LJFF(Boolean.TRUE);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, s[2]);
    }

    public final Activity s0() {
        return (Activity) this.f.getValue(this, s[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        Intent intent = s0().getIntent();
        long longExtra = 0;
        if (intent != null) {
            longExtra = intent.getLongExtra("extra_start_record_time", 0L);
        }
        C690170QvU.LIZLLL("VolumeKeyRecordLogicComponent_onResume", getShortVideoContext().getEditReportModel(), getShortVideoContext().F, longExtra, System.currentTimeMillis());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VolumeKeyRecordLogicComponent.class, "activityApi", "getActivityApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VolumeKeyRecordLogicComponent.class, "activityCallbackRegisterApi", "getActivityCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VolumeKeyRecordLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VolumeKeyRecordLogicComponent.class, "context", "getContext()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(VolumeKeyRecordLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(VolumeKeyRecordLogicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = s;
        ((InterfaceC688480Qsl) c680150QfK.getValue(this, kPropertyArr[0])).fX().LIZIZ(this);
        ((InterfaceC688480Qsl) this.c.getValue(this, kPropertyArr[0])).mt().LIZIZ(this);
        ((InterfaceC688480Qsl) this.c.getValue(this, kPropertyArr[0])).D20().LIZIZ(this);
        this.k.observe(this, new AObjectS286S0100000_16(this, 870));
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1376));
        }
        if (this.a.LIZLLL(InterfaceC685810QoS.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 1377));
        }
    }

    public final boolean u0() {
        boolean z;
        boolean zEy0;
        InterfaceC682780QjZ interfaceC682780QjZ;
        Iterator it = ((HashSet) this.j).iterator();
        while (true) {
            if (it.hasNext()) {
                if (!((InterfaceC688490Qsm) it.next()).LIZJ()) {
                    z = false;
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        CreativePermissionManager.LJJIIJ();
        try {
            interfaceC682780QjZ = (InterfaceC682780QjZ) findReadyComponent(this, InterfaceC682780QjZ.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.vol7.vol8", "isvalvoke", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (interfaceC682780QjZ != null) {
            zEy0 = interfaceC682780QjZ.Ey0();
        } else {
            zEy0 = false;
        }
        if (!z || zEy0) {
            return false;
        }
        return true;
    }

    public VolumeKeyRecordLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC688550Qss.class);
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, Activity.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.j = new HashSet();
        this.k = new C692300Qyv<>(Boolean.FALSE);
        this.f14039m = true;
        this.o = new AObjectS286S0100000_16(this, 869);
        this.p = new AObjectS286S0100000_16(this, 872);
    }

    @Override // X.InterfaceC692800Qzj
    public final void LLJJJ(InterfaceC688490Qsm listener) {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((HashSet) this.j).remove(listener);
        if (((HashSet) this.j).isEmpty()) {
            C680160QfL c680160QfL = this.g;
            KProperty<?>[] kPropertyArr = s;
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[4]);
            if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
                c694510R5yR0.LIZ(this.o);
            }
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[5]);
            if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
                c692300QyvD11.LIZ(this.p);
            }
        }
    }

    @Override // X.InterfaceC692800Qzj
    public final void R(InterfaceC688490Qsm listener) {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((HashSet) this.j).isEmpty()) {
            C680160QfL c680160QfL = this.g;
            KProperty<?>[] kPropertyArr = s;
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[4]);
            if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
                c694510R5yR0.observe(this, this.o);
            }
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[5]);
            if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
                c692300QyvD11.observe(this, this.p);
            }
        }
        ((HashSet) this.j).add(listener);
    }

    public final boolean t0(int i) {
        if ((this.r || getShortVideoContext().L1 == null || (!getShortVideoContext().L1.containsEffect() && !getShortVideoContext().L1.containsMusic())) && !TextUtils.equals(getShortVideoContext().getEditReportModel().getShootWay(), "duet") && !TextUtils.equals(getShortVideoContext().getEditReportModel().getShootWay(), "duet_page")) {
            if (!this.q || getShortVideoContext().x2 == 2 || getShortVideoContext().x2 == 26) {
                if ((i == 25 || i == 24) && !((HashSet) this.j).isEmpty()) {
                    Lazy lazy = ImVideoPublishExperimentWrapper.LIZ;
                    String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
                    if ((shootWay != null && C701330RWe.LJJIJLIJ(shootWay)) || this.f14039m) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC429700GmL
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (t0(i)) {
            if (this.i) {
                return true;
            }
            if (!u0()) {
                return false;
            }
            Intrinsics.checkNotNull(keyEvent);
            if (keyEvent.getAction() == 0) {
                keyEvent.startTracking();
                if (keyEvent.getRepeatCount() == 0) {
                    this.l = true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC429710GmM
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (!t0(i)) {
            return false;
        }
        if (this.i) {
            return true;
        }
        if (!u0()) {
            return false;
        }
        this.l = false;
        Iterator it = ((HashSet) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC688490Qsm) it.next()).LIZLLL();
        }
        return true;
    }

    @Override // X.InterfaceC429720GmN
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.n && ((i == 25 || i == 24) && !C686960QqJ.LIZ(getShortVideoContext()))) {
            this.n = true;
            CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLL(getShortVideoContext(), "edit_volume"), new ALambdaS900S0100000_16(this, 1374));
        }
        if (!C686960QqJ.LIZ(getShortVideoContext()) || ((i != 25 && i != 24) || !t0(i))) {
            return false;
        }
        if (this.i) {
            return true;
        }
        if (!u0()) {
            return false;
        }
        Iterator it = ((HashSet) this.j).iterator();
        while (it.hasNext()) {
            InterfaceC688490Qsm interfaceC688490Qsm = (InterfaceC688490Qsm) it.next();
            if (this.l) {
                interfaceC688490Qsm.LIZ();
            } else {
                interfaceC688490Qsm.LIZIZ();
            }
        }
        this.l = false;
        return true;
    }
}
