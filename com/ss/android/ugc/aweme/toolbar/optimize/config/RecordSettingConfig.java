package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686960QqJ;
import X.C691080Qwx;
import X.C691470Qxa;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC419010GOi;
import X.InterfaceC681950QiE;
import X.InterfaceC682780QjZ;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC691100Qwz;
import X.InterfaceC692890Qzs;
import X.InterfaceC693610R2m;
import Y.AObjectS286S0100000_16;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordSettingConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] w;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13057m;
    public final ObjectContainer n;
    public final C691080Qwx o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680150QfK r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13058t;
    public final AObjectS286S0100000_16 u;
    public final AObjectS286S0100000_16 v;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1174a1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08331e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1174a1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.SETTING_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public final ShortVideoContext LJJJJ() {
        return (ShortVideoContext) this.r.getValue(this, w[3]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        boolean zLIZ;
        if (RecordComponentsPerfExperiment.LIZ()) {
            zLIZ = ((Boolean) this.s.getValue()).booleanValue();
        } else {
            zLIZ = C686960QqJ.LIZ(LJJJJ());
        }
        if (zLIZ && !LJJJJ().LJLLLL() && !this.f) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordSettingConfig.class, "recordSettingApiComponent", "getRecordSettingApiComponent()Lcom/ss/android/ugc/gamora/recorder/setting/RecordSettingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordSettingConfig.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordSettingConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordSettingConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C692300Qyv c692300QyvD11;
        C692300Qyv<Integer> c692300QyvTp;
        C694510R5y c694510R5yR0;
        C680160QfL c680160QfL = this.p;
        KProperty<?>[] kPropertyArr = w;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
            c694510R5yR0.observe(this.f13057m, this.f13058t);
        }
        InterfaceC689590QuY interfaceC689590QuY2 = (InterfaceC689590QuY) this.p.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY2 != null && (c692300QyvTp = interfaceC689590QuY2.Tp()) != null) {
            c692300QyvTp.observe(this.f13057m, this.v);
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.q.getValue(this, kPropertyArr[2]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this.f13057m, this.u);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.RecordSettingConfig.LJFF():boolean");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        InterfaceC693610R2m interfaceC693610R2m = (InterfaceC693610R2m) this.o.getValue(this, w[0]);
        if (interfaceC693610R2m != null) {
            interfaceC693610R2m.x91();
        }
        CreativeMonitorExperiment.LJII("click_camera_settings_icon", new ALambdaS900S0100000_16(this, 976));
    }

    public RecordSettingConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13057m = lifecycleOwner;
        this.n = diContainer;
        this.o = new C691080Qwx(diContainer);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.r = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 974));
        this.f13058t = new AObjectS286S0100000_16(this, 550);
        this.u = new AObjectS286S0100000_16(this, 552);
        this.v = new AObjectS286S0100000_16(this, 551);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        C692300Qyv c692300QyvHe0;
        if (smartImageView != null && !LJI().isFinishing() && smartImageView.getWindowToken() != null && LJJJI()) {
            ObjectContainer objectContainer = this.n;
            Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
            if (interfaceC692890Qzs == null || (c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.FALSE)) {
                Object objLJII2 = objectContainer.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC682780QjZ.class);
                if (interfaceC682780QjZ == null || !interfaceC682780QjZ.Ey0()) {
                    Object objLJII3 = objectContainer.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    InterfaceC681950QiE interfaceC681950QiE = (InterfaceC681950QiE) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC681950QiE.class);
                    if ((interfaceC681950QiE == null || !interfaceC681950QiE.mb1()) && LJIIJ().p50(OptimizedRecordToolbarLocalPosition.SETTING_POSITION)) {
                        Object objLJII4 = this.n.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC691100Qwz interfaceC691100Qwz = (InterfaceC691100Qwz) ((InterfaceC419010GOi) objLJII4).B41(InterfaceC691100Qwz.class);
                        if (interfaceC691100Qwz != null) {
                            interfaceC691100Qwz.bj1(true);
                            C691470Qxa.LIZJ.LIZJ(LJI(), smartImageView, null, interfaceC691100Qwz.Jd0().toString());
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }
}
