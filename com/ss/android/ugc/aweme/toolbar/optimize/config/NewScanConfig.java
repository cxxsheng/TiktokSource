package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.AbstractC682460Qj3;
import X.C0RDW;
import X.C0RE3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C690170QvU;
import X.C690430Qvu;
import X.InterfaceC419010GOi;
import X.InterfaceC682130QiW;
import X.InterfaceC684770Qmm;
import X.InterfaceC687510QrC;
import X.InterfaceC688380Qsb;
import X.InterfaceC688720Qt9;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.effectmanager.common.utils.NetworkUtils;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class NewScanConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] z;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13055m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13056t;
    public final C680160QfL u;
    public boolean v;
    public final Lazy w;
    public final AObjectS286S0100000_16 x;
    public final AObjectS286S0100000_16 y;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f117796;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f117796;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.SMART_SCAN;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (((Boolean) this.w.getValue()).booleanValue()) {
            return R.drawable.__res_0x7f0832a1;
        }
        return R.drawable.__res_0x7f0832a0;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataTl;
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 975));
        InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) this.u.getValue(this, z[6]);
        if (interfaceC688720Qt9 != null && (mutableLiveDataTl = interfaceC688720Qt9.Tl()) != null) {
            mutableLiveDataTl.observe(this.f13055m, this.y);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewScanConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewScanConfig.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewScanConfig.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewScanConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewScanConfig.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NewScanConfig.class, "dockBarApi", "getDockBarApi()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(NewScanConfig.class, "switchRootComponent", "getSwitchRootComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJ() {
        if (this.s) {
            this.s = false;
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) ((InterfaceC419010GOi) objLJII).B41(InterfaceC684770Qmm.class);
            if (interfaceC684770Qmm != null) {
                interfaceC684770Qmm.TM0(new AbstractC682460Qj3<RecordDockBarSlotItemId>() { // from class: X.0Qvq
                    @Override // X.AbstractC682460Qj3
                    public final boolean LIZ(RecordDockBarSlotItemId params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (this.LIZIZ.f13056t) {
                            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "Scan", "NewScanConfig intercept albumPage");
                        }
                        return this.LIZIZ.f13056t;
                    }
                });
            }
            InterfaceC688380Qsb interfaceC688380Qsb = (InterfaceC688380Qsb) this.r.getValue(this, z[5]);
            if (interfaceC688380Qsb != null) {
                interfaceC688380Qsb.Ds0(new InterfaceC682130QiW() { // from class: X.0Qvs
                    @Override // X.InterfaceC682130QiW
                    public final boolean intercept() {
                        if (this.LIZ.f13056t) {
                            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "Scan", "NewScanConfig intercept albumPage");
                        }
                        return this.LIZ.f13056t;
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        Object objCreateFailure;
        ShortVideoContext shortVideoContext = (ShortVideoContext) this.o.getValue(this, z[0]);
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(C690430Qvu.LIZ(shortVideoContext));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.sma34.sma35", "supnescatoobarent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue() || this.v || this.f) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        FragmentActivity fragmentActivityLJI = LJI();
        Intrinsics.checkNotNullParameter(fragmentActivityLJI, "<this>");
        if (!NetworkUtils.isNetworkAvailable(fragmentActivityLJI)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(fragmentActivityLJI, fragmentActivityLJI.getString(R.string.__res_0x7f112c36), 0));
            return;
        }
        this.f13056t = true;
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 973);
        Object shortVideoContext = this.o.getValue(this, z[0]);
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        aLambdaS847S0100000_16.invoke();
    }

    public NewScanConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, C0RE3 componentConf) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        this.f13055m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC688380Qsb.class);
        this.s = true;
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC688720Qt9.class);
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(582));
        this.x = new AObjectS286S0100000_16(this, 548);
        this.y = new AObjectS286S0100000_16(this, 549);
    }
}
