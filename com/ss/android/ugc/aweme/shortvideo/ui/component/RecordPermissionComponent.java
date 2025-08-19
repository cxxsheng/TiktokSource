package com.ss.android.ugc.aweme.shortvideo.ui.component;

import X.AbstractC2274651Dts;
import X.C0RE6;
import X.C1295040jhD;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682710QjS;
import X.C683700Ql3;
import X.C683710Ql4;
import X.C683720Ql5;
import X.C683750Ql8;
import X.C690140QvR;
import X.C692300Qyv;
import X.C692310Qyw;
import X.C694510R5y;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC683730Ql6;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC686860Qq9;
import X.InterfaceC687120QqZ;
import X.InterfaceC687510QrC;
import X.InterfaceC688380Qsb;
import X.InterfaceC688630Qt0;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC691090Qwy;
import X.InterfaceC730710Seg;
import Y.ACListenerS543S0100000_16;
import Y.ACListenerS71S1100000_16;
import Y.AObjectS286S0100000_16;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.permission.RecordPermissionConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordPermissionComponent extends LogicComponent<InterfaceC682730QjU> implements InterfaceC682730QjU, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Lazy A;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final RecordPermissionComponent d;
    public final FragmentActivity e;
    public final Lazy f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C683710Ql4 i;
    public final C680160QfL j;
    public final DistinctMutableLiveState k;
    public final DistinctMutableLiveState l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<C683720Ql5> f12618m;
    public final C692300Qyv<Integer> n;
    public final C692300Qyv<Boolean> o;
    public RecordPermissionScene p;
    public InterfaceC428000Gjb q;
    public InterfaceC428000Gjb r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12619t;
    public boolean u;
    public Boolean v;
    public boolean w;
    public boolean x;
    public final Lazy y;
    public boolean z;

    @Override // X.InterfaceC682730QjU
    public final DistinctMutableLiveState Bx0() {
        return this.l;
    }

    @Override // X.InterfaceC682730QjU
    public final C692300Qyv am() {
        return this.n;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC682730QjU
    public final C692300Qyv sR0() {
        return this.o;
    }

    @Override // X.InterfaceC682780QjZ
    public final boolean ol0() {
        if (this.p != null) {
            return true;
        }
        return false;
    }

    public final RecordPermissionViewModel A0() {
        return (RecordPermissionViewModel) this.f.getValue();
    }

    public final InterfaceC687510QrC B0() {
        return (InterfaceC687510QrC) this.j.getValue(this, B[3]);
    }

    @Override // X.InterfaceC682780QjZ
    public final boolean Ey0() {
        RecordPermissionScene recordPermissionScene = this.p;
        if (recordPermissionScene != null) {
            return recordPermissionScene.isVisible();
        }
        return false;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.g.getValue(this, B[0]);
    }

    public final InterfaceC689590QuY x0() {
        return (InterfaceC689590QuY) this.h.getValue(this, B[1]);
    }

    public final void F0() {
        if (!this.z && this.a.LIZLLL(InterfaceC691090Qwy.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC691090Qwy.class, new ALambdaS370S0000000_16(12));
        }
    }

    public final boolean u0() {
        if (C692310Qyw.LIZ(getShortVideoContext()) && CreativePermissionManager.LJ(30, this.e)) {
            return true;
        }
        return false;
    }

    public final String z0() {
        String strLIZIZ = C0RE6.LIZIZ(getShortVideoContext());
        if (getShortVideoContext().LJJIZ()) {
            strLIZIZ = "lite_redpacket_theme";
        }
        if (TextUtils.equals(strLIZIZ, "click")) {
            return "fast_shoot";
        }
        return strLIZIZ;
    }

    public final void O0() {
        RecordPresetResource recordPresetResource;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && (recordPresetResource = shortVideoContext.L1) != null && !recordPresetResource.isEmpty() && !this.u && this.a.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 738));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LIZJ(this.e, getShortVideoContext().getEditReportModel().getEnterFrom(), ProfileManager.VERSION, z0());
        if (this.s) {
            CreativeMonitorExperiment.LJII("tools_performance_permission", new ALambdaS86S0110000_16(false, this, 27));
        }
        this.s = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordPermissionComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordPermissionComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordPermissionComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordPermissionComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void t0() {
        Object objCreateFailure;
        Object objCreateFailure2;
        InterfaceC428000Gjb interfaceC428000Gjb = this.q;
        if (interfaceC428000Gjb != null) {
            try {
                if (interfaceC428000Gjb.isShowing()) {
                    interfaceC428000Gjb.dismiss();
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com3.rec62", "dissho5di", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        InterfaceC428000Gjb interfaceC428000Gjb2 = this.r;
        if (interfaceC428000Gjb2 != null) {
            try {
                if (interfaceC428000Gjb2.isShowing()) {
                    interfaceC428000Gjb2.dismiss();
                }
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.com3.rec62", "dissho5di", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1865boximpl(objCreateFailure2);
        }
    }

    public final void uf() {
        RecordPermissionScene recordPermissionScene = this.p;
        if (recordPermissionScene != null) {
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            Intrinsics.checkNotNull(recordPermissionScene);
            abstractC2274651Dts.hide(recordPermissionScene);
            I0(true);
            whenReady(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(314));
            whenReady(this, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(315));
            whenReady(this, InterfaceC683730Ql6.class, AFLambdaS371S0000000_16.get$arr$(316));
        }
        t0();
        this.k.LJFF(Boolean.FALSE);
    }

    public final boolean E0() {
        Integer numValueOf;
        String strP1;
        CameraShootMode cameraShootModeD2;
        InterfaceC687510QrC interfaceC687510QrCB0;
        List<InterfaceC687120QqZ> listBH0;
        Integer numValueOf2;
        InterfaceC689590QuY interfaceC689590QuYX0 = x0();
        String uiTag = null;
        if (interfaceC689590QuYX0 != null) {
            numValueOf = Integer.valueOf(interfaceC689590QuYX0.xg());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            InterfaceC689590QuY interfaceC689590QuYX02 = x0();
            if (interfaceC689590QuYX02 != null) {
                numValueOf2 = Integer.valueOf(interfaceC689590QuYX02.xg());
            } else {
                numValueOf2 = null;
            }
            Intrinsics.checkNotNull(numValueOf2);
            if (numValueOf2.intValue() < 2) {
                return true;
            }
        }
        if ((B0() == null || ((interfaceC687510QrCB0 = B0()) != null && (listBH0 = interfaceC687510QrCB0.BH0()) != null && listBH0.size() >= 2)) && !getShortVideoContext().n4) {
            InterfaceC689590QuY interfaceC689590QuYX03 = x0();
            if (interfaceC689590QuYX03 != null) {
                strP1 = interfaceC689590QuYX03.P1();
            } else {
                strP1 = null;
            }
            FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
            familiarRecordPageUtil.getClass();
            String str = FamiliarRecordPageUtil.LJIILL;
            if (!TextUtils.equals(strP1, str)) {
                InterfaceC687510QrC interfaceC687510QrCB02 = B0();
                if (interfaceC687510QrCB02 != null && (cameraShootModeD2 = interfaceC687510QrCB02.d2()) != null) {
                    uiTag = cameraShootModeD2.getUiTag();
                }
                familiarRecordPageUtil.getClass();
                if (Intrinsics.areEqual(uiTag, str) || getShortVideoContext().LJLLLL() || C2268221DjV.LIZ().LJLIIIL().LJFF(getShortVideoContext()) || getShortVideoContext().LJJIIJ() || getShortVideoContext().LJJIZ()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onCreate();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "PermissionComponentV2#onCreateStart");
        }
        C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 737));
        if (PermissionUtils.LIZ(this.e).LIZIZ) {
            A0().dl1(true);
            A0().cl1(true);
            A0().el1(CreativePermissionManager.LJIIJJI(1, this.e));
            this.s = false;
            return;
        }
        this.u = false;
        InterfaceC689590QuY interfaceC689590QuYX0 = x0();
        if (interfaceC689590QuYX0 != null && (c694510R5yR0 = interfaceC689590QuYX0.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 292));
        }
        InterfaceC687510QrC interfaceC687510QrCB0 = B0();
        if (interfaceC687510QrCB0 != null && (c692300QyvD11 = interfaceC687510QrCB0.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 293));
        }
        this.f12618m.observe(this, new AObjectS286S0100000_16(this, 294));
        whenReady(this, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 735));
        this.o.observe(this, new AObjectS286S0100000_16(this, 295));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        boolean zS0;
        boolean zLIZLLL;
        boolean zLJIIJJI;
        View view;
        super.onResume();
        RecordPermissionConfig recordPermissionConfigLIZJ = C683750Ql8.LIZJ(this.e);
        if (RecordComponentsPerfExperiment.LIZ()) {
            Boolean bool = recordPermissionConfigLIZJ.a;
            if (bool != null) {
                zS0 = bool.booleanValue();
            } else {
                zS0 = s0(null);
            }
            Boolean bool2 = recordPermissionConfigLIZJ.b;
            if (bool2 != null) {
                zLIZLLL = bool2.booleanValue();
            } else {
                zLIZLLL = CreativePermissionManager.LIZLLL(1, this.e);
            }
            Boolean bool3 = recordPermissionConfigLIZJ.c;
            if (bool3 != null) {
                zLJIIJJI = bool3.booleanValue();
            } else {
                zLJIIJJI = CreativePermissionManager.LJIIJJI(1, this.e);
            }
            if (zS0) {
                if (zLIZLLL) {
                    Boolean bool4 = Boolean.TRUE;
                    Yn0(bool4, bool4, Boolean.valueOf(zLJIIJJI));
                    F0();
                    return;
                } else {
                    RecordPermissionScene recordPermissionScene = this.p;
                    if (recordPermissionScene != null && ((view = recordPermissionScene.i) == null || view.getVisibility() != 0)) {
                        Yn0(Boolean.TRUE, Boolean.FALSE, Boolean.valueOf(zLJIIJJI));
                        F0();
                        return;
                    }
                }
            }
            A0().dl1(zS0);
            A0().cl1(zLIZLLL);
            A0().el1(zLJIIJJI);
        } else {
            if (Intrinsics.areEqual(C0RE6.LIZIZ(getShortVideoContext()), UGCMonitor.TYPE_PHOTO)) {
                if (s0(null)) {
                    Yn0(Boolean.TRUE, Boolean.FALSE, Boolean.valueOf(CreativePermissionManager.LJIIJJI(1, this.e)));
                    F0();
                    return;
                }
            } else if (PermissionUtils.LIZ(this.e).LIZIZ) {
                Yn0(null, null, null);
                F0();
                return;
            }
            A0().dl1(s0(null));
            A0().cl1(CreativePermissionManager.LIZLLL(1, this.e));
            A0().el1(CreativePermissionManager.LJIIJJI(1, this.e));
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 738));
    }

    @Override // X.InterfaceC682730QjU
    public final void cp(boolean z) {
        this.v = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC682730QjU
    public final void Kq(boolean z) {
        this.o.LJFF(Boolean.valueOf(z));
    }

    public final boolean s0(Boolean bool) {
        if (RecordComponentsPerfExperiment.LIZ() && bool != null) {
            return bool.booleanValue();
        }
        return CreativePermissionManager.LJ(1, this.e);
    }

    public final void I0(boolean z) {
        if (z == this.f12619t) {
            return;
        }
        this.f12619t = z;
        if (this.a.LIZLLL(InterfaceC690730QwO.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC690730QwO.class, new ALambdaS26S0010000_16(z, 50));
        }
        if (this.a.LIZLLL(InterfaceC686860Qq9.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC686860Qq9.class, new ALambdaS26S0010000_16(z, 51));
        }
        if (this.a.LIZLLL(InterfaceC685810QoS.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC685810QoS.class, new ALambdaS26S0010000_16(z, 52));
        }
        if (this.a.LIZLLL(InterfaceC688380Qsb.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688380Qsb.class, new ALambdaS26S0010000_16(z, 53));
        }
        if (this.a.LIZLLL(InterfaceC689590QuY.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC689590QuY.class, new ALambdaS26S0010000_16(z, 54));
        }
        if (this.a.LIZLLL(InterfaceC685800QoR.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC685800QoR.class, new ALambdaS26S0010000_16(z, 55));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N0(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent.N0(java.lang.String):void");
    }

    public RecordPermissionComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.von;
        this.d = this;
        this.e = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS541S0200000_16(diContainer, this, 79));
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.i = new C683710Ql4(diContainer);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        DistinctMutableLiveState distinctMutableLiveState = new DistinctMutableLiveState(null);
        this.k = distinctMutableLiveState;
        this.l = distinctMutableLiveState;
        this.f12618m = new C694510R5y<>();
        this.n = new C692300Qyv<>(8);
        this.o = new C692300Qyv<>(null);
        this.s = true;
        this.f12619t = true;
        this.u = true;
        this.v = Boolean.FALSE;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 739));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 736));
    }

    @Override // X.InterfaceC682780QjZ
    public final void ib(String str, List forbiddenPermissions) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(forbiddenPermissions, "forbiddenPermissions");
        boolean zLJIL = CreativePermissionManager.LJIL(CollectionsKt___CollectionsKt.toSet(forbiddenPermissions));
        int size = forbiddenPermissions.size();
        int i = R.string.__res_0x7f117464;
        if (size > 1 && !zLJIL) {
            string = this.e.getString(R.string.__res_0x7f11745f, this.e.getString(R.string.__res_0x7f117461));
            Intrinsics.checkNotNull(string);
        } else {
            FragmentActivity fragmentActivity = this.e;
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            if (zLJIL) {
                sb.append(this.e.getString(R.string.__res_0x7f11746e));
            } else {
                Iterator it = forbiddenPermissions.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (TextUtils.equals(str2, "android.permission.CAMERA")) {
                        sb.append(this.e.getString(R.string.__res_0x7f117461));
                    } else if (TextUtils.equals(str2, "android.permission.RECORD_AUDIO")) {
                        sb.append(this.e.getString(i));
                    } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str2))) {
                        sb.append(this.e.getString(R.string.__res_0x7f11746d));
                    }
                    i = R.string.__res_0x7f117464;
                }
            }
            objArr[0] = sb.toString();
            string = fragmentActivity.getString(R.string.__res_0x7f11745f, objArr);
            Intrinsics.checkNotNull(string);
        }
        if (forbiddenPermissions.size() > 1 && !zLJIL) {
            string3 = this.e.getString(R.string.__res_0x7f117466);
            Intrinsics.checkNotNull(string3);
        } else {
            FragmentActivity fragmentActivity2 = this.e;
            Object[] objArr2 = new Object[2];
            StringBuilder sb2 = new StringBuilder();
            if (zLJIL) {
                sb2.append(this.e.getString(R.string.__res_0x7f11746e));
            } else {
                Iterator it2 = forbiddenPermissions.iterator();
                while (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    if (TextUtils.equals(str3, "android.permission.CAMERA")) {
                        sb2.append(this.e.getString(R.string.__res_0x7f117461));
                    } else if (TextUtils.equals(str3, "android.permission.RECORD_AUDIO")) {
                        sb2.append(this.e.getString(R.string.__res_0x7f117464));
                    } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str3))) {
                        sb2.append(this.e.getString(R.string.__res_0x7f11746d));
                    }
                }
            }
            objArr2[0] = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            if (zLJIL) {
                sb3.append(this.e.getString(R.string.__res_0x7f11746c));
            } else {
                Iterator it3 = forbiddenPermissions.iterator();
                while (it3.hasNext()) {
                    String str4 = (String) it3.next();
                    if (TextUtils.equals(str4, "android.permission.CAMERA")) {
                        sb3.append(this.e.getString(R.string.__res_0x7f117465));
                    } else if (TextUtils.equals(str4, "android.permission.RECORD_AUDIO")) {
                        if (C692310Qyw.LIZ(getShortVideoContext()) && CreativePermissionManager.LJ(1, this.e)) {
                            string2 = this.e.getString(R.string.__res_0x7f117464);
                        } else {
                            string2 = this.e.getString(R.string.__res_0x7f117465);
                        }
                        sb3.append(string2);
                    } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str4))) {
                        sb3.append(this.e.getString(R.string.__res_0x7f11746b));
                    }
                }
            }
            objArr2[1] = sb3.toString();
            string3 = fragmentActivity2.getString(R.string.__res_0x7f117469, objArr2);
            Intrinsics.checkNotNull(string3);
        }
        FragmentActivity fragmentActivity3 = this.e;
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string;
        c2260271DSc.LIZ = string3;
        c1drd.LIZ(this.e.getString(R.string.__res_0x7f11745b), new ACListenerS71S1100000_16(this, str, 2));
        c1drd.LIZIZ(this.e.getString(R.string.__res_0x7f11745e), new ACListenerS71S1100000_16(this, str, 3));
        c1drd.LIZ.LJIILL = false;
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(fragmentActivity3, 1406, c1drd);
        Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
        if (buttonLIZLLL != null) {
            buttonLIZLLL.setContentDescription(this.e.getString(R.string.__res_0x7f11745d));
        }
        interfaceC428000GjbLIZ.show();
        InterfaceC428000Gjb interfaceC428000Gjb = this.q;
        if (interfaceC428000Gjb != null && interfaceC428000Gjb.isShowing()) {
            this.r = this.q;
        }
        this.q = interfaceC428000GjbLIZ;
    }

    @Override // X.InterfaceC682780QjZ
    public final void Yn0(Boolean bool, Boolean bool2, Boolean bool3) {
        boolean zLJ;
        boolean zLIZLLL;
        boolean zLJIIJJI;
        uf();
        RecordPermissionViewModel recordPermissionViewModelA0 = A0();
        if (bool != null) {
            zLJ = bool.booleanValue();
        } else {
            zLJ = CreativePermissionManager.LJ(1, this.e);
        }
        recordPermissionViewModelA0.dl1(zLJ);
        RecordPermissionViewModel recordPermissionViewModelA02 = A0();
        if (bool2 != null) {
            zLIZLLL = bool2.booleanValue();
        } else {
            zLIZLLL = CreativePermissionManager.LIZLLL(1, this.e);
        }
        recordPermissionViewModelA02.cl1(zLIZLLL);
        RecordPermissionViewModel recordPermissionViewModelA03 = A0();
        if (bool3 != null) {
            zLJIIJJI = bool3.booleanValue();
        } else {
            zLJIIJJI = CreativePermissionManager.LJIIJJI(1, this.e);
        }
        recordPermissionViewModelA03.el1(zLJIIJJI);
        if (this.s) {
            CreativeMonitorExperiment.LJII("tools_performance_permission", new ALambdaS86S0110000_16(true, this, 27));
        }
        this.s = false;
        O0();
        if (getShortVideoContext().I6 && !this.x) {
            ((Handler) this.y.getValue()).postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent$showEffectPanel$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecordPermissionComponent recordPermissionComponent = this.a;
                    if (recordPermissionComponent.a.LIZLLL(InterfaceC688630Qt0.class)) {
                        recordPermissionComponent.whenReadyOrThrowInternal(recordPermissionComponent.a, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(recordPermissionComponent, 736));
                    }
                }
            }, 2000L);
        }
        t0();
    }

    public final void D0(String str, String str2, boolean z) {
        boolean z2;
        RecordPresetResource recordPresetResource;
        RecordPresetResource recordPresetResource2;
        ServiceManager serviceManager;
        String string;
        String string2;
        ILiveOuterService iLiveOuterService;
        C1295040jhD c1295040jhDLLJJJJ;
        String str3 = str2;
        if (str3 == null) {
            str3 = "";
        }
        String[] strArr = C683700Ql3.LIZ;
        List listLIZJ = C683700Ql3.LIZJ(this.e, str3);
        String[] strArr2 = C683700Ql3.LJ;
        int length = strArr2.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (TextUtils.equals(str3, strArr2[i])) {
                    break;
                } else {
                    i++;
                }
            } else {
                for (String str4 : C683700Ql3.LIZJ) {
                    if (!TextUtils.equals(str3, str4)) {
                    }
                }
                z2 = false;
            }
        }
        z2 = true;
        C683720Ql5 c683720Ql5 = new C683720Ql5(str3, listLIZJ, z2);
        if (!z && (Intrinsics.areEqual(this.v, Boolean.TRUE) || B0() != null)) {
            CreativePermissionManager.LJJIIJ();
            c683720Ql5.LIZLLL = 0;
            this.f12618m.LJI(c683720Ql5);
        }
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (C682710QjS.LIZ) {
            str3.toString();
            if (C683700Ql3.LIZLLL(shortVideoContext, str3) && (((serviceManager = ServiceManager.get()) == null || (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) == null || (c1295040jhDLLJJJJ = iLiveOuterService.LLJJJJ()) == null || (!Intrinsics.areEqual(c1295040jhDLLJJJJ.LIZ("live_preview_permission_dialog_from_tools", Boolean.FALSE), Boolean.TRUE))) && ((z && str == null && !this.w) || (C683700Ql3.LIZLLL(getShortVideoContext(), str3) && (!((ArrayList) listLIZJ).isEmpty()))))) {
                FragmentActivity fragmentActivity = this.e;
                ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 734);
                ALambdaS847S0100000_16 aLambdaS847S0100000_162 = new ALambdaS847S0100000_16(this, 735);
                boolean z3 = !E0();
                Boolean boolValueOf = Boolean.valueOf(C683700Ql3.LIZLLL(getShortVideoContext(), str3));
                this.w = true;
                boolean zLJIL = CreativePermissionManager.LJIL(CollectionsKt___CollectionsKt.toSet(listLIZJ));
                ArrayList arrayList = (ArrayList) listLIZJ;
                int size = arrayList.size();
                int i2 = R.string.__res_0x7f117461;
                if (size > 1 && !zLJIL) {
                    string = fragmentActivity.getString(R.string.__res_0x7f11745f, fragmentActivity.getString(R.string.__res_0x7f117461));
                    Intrinsics.checkNotNull(string);
                } else {
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    if (zLJIL) {
                        sb.append(fragmentActivity.getString(R.string.__res_0x7f11746e));
                    } else {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (TextUtils.equals(str5, "android.permission.CAMERA")) {
                                sb.append(fragmentActivity.getString(i2));
                            } else if (TextUtils.equals(str5, "android.permission.RECORD_AUDIO")) {
                                sb.append(fragmentActivity.getString(R.string.__res_0x7f117464));
                            } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str5))) {
                                sb.append(fragmentActivity.getString(R.string.__res_0x7f11746d));
                            }
                            i2 = R.string.__res_0x7f117461;
                        }
                    }
                    objArr[0] = sb.toString();
                    string = fragmentActivity.getString(R.string.__res_0x7f11745f, objArr);
                    Intrinsics.checkNotNull(string);
                }
                if (arrayList.size() > 1 && !zLJIL) {
                    string2 = fragmentActivity.getString(R.string.__res_0x7f117466);
                    Intrinsics.checkNotNull(string2);
                } else {
                    Object[] objArr2 = new Object[2];
                    StringBuilder sb2 = new StringBuilder();
                    if (zLJIL) {
                        sb2.append(fragmentActivity.getString(R.string.__res_0x7f11746e));
                    } else {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            String str6 = (String) it2.next();
                            if (TextUtils.equals(str6, "android.permission.CAMERA")) {
                                sb2.append(fragmentActivity.getString(R.string.__res_0x7f117461));
                            } else if (TextUtils.equals(str6, "android.permission.RECORD_AUDIO")) {
                                sb2.append(fragmentActivity.getString(R.string.__res_0x7f117464));
                            } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str6))) {
                                sb2.append(fragmentActivity.getString(R.string.__res_0x7f11746d));
                            }
                        }
                    }
                    objArr2[0] = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    if (zLJIL) {
                        sb3.append(fragmentActivity.getString(R.string.__res_0x7f11746c));
                    } else {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            String str7 = (String) it3.next();
                            if (TextUtils.equals(str7, "android.permission.CAMERA")) {
                                sb3.append(fragmentActivity.getString(R.string.__res_0x7f117465));
                            } else if (TextUtils.equals(str7, "android.permission.RECORD_AUDIO")) {
                                sb3.append(fragmentActivity.getString(R.string.__res_0x7f117465));
                            } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str7))) {
                                sb3.append(fragmentActivity.getString(R.string.__res_0x7f11746b));
                            }
                        }
                    }
                    objArr2[1] = sb3.toString();
                    string2 = fragmentActivity.getString(R.string.__res_0x7f117469, objArr2);
                    Intrinsics.checkNotNull(string2);
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    string2 = fragmentActivity.getString(R.string.__res_0x7f117468);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                C1DRD c1drd = new C1DRD();
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LIZIZ = string;
                c2260271DSc.LIZ = string2;
                c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f1166ba), new ACListenerS543S0100000_16(aLambdaS847S0100000_162, 10));
                c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f1166bb), new ACListenerS543S0100000_16(aLambdaS847S0100000_16, 11));
                c1drd.LIZ.LJIILL = z3;
                InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(fragmentActivity, 1601, c1drd);
                Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
                if (buttonLIZLLL != null) {
                    buttonLIZLLL.setContentDescription(fragmentActivity.getString(R.string.__res_0x7f11745d));
                }
                interfaceC428000GjbLIZ.show();
                InterfaceC428000Gjb interfaceC428000Gjb = this.q;
                if (interfaceC428000Gjb != null && interfaceC428000Gjb.isShowing()) {
                    this.r = this.q;
                }
                this.q = interfaceC428000GjbLIZ;
            }
        }
        if (TextUtils.equals(C739390Ssg.LIZJ(R.string.__res_0x7f11744f), str3) && (recordPresetResource = getShortVideoContext().L1) != null && recordPresetResource.containsMusic() && (recordPresetResource2 = getShortVideoContext().L1) != null && !recordPresetResource2.containsEffect()) {
            O0();
        }
    }
}
