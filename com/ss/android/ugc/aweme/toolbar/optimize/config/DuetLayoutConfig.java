package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C0RE3;
import X.C2226908hE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C681660Qhl;
import X.C685110QnK;
import X.C685550Qo2;
import X.C685960Qoh;
import X.C690170QvU;
import X.C691480Qxb;
import X.C691560Qxj;
import X.C691570Qxk;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC682730QjU;
import X.InterfaceC682780QjZ;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC691090Qwy;
import X.InterfaceC691590Qxm;
import X.InterfaceC692890Qzs;
import X.InterfaceC700400RSp;
import X.RunnableC691580Qxl;
import Y.AObjectS286S0100000_16;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.optimize.config.DuetLayoutConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
public final class DuetLayoutConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] A;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13042m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C681660Qhl p;
    public final C680160QfL q;
    public C2226908hE r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13043t;
    public final Lazy u;
    public final C691560Qxj v;
    public final C691570Qxk w;
    public final AObjectS286S0100000_16 x;
    public final AObjectS286S0100000_16 y;
    public final RunnableC691580Qxl z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C2226908hE LJJIJIIJIL() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.DUET_LAYOUT_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return !this.s ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        if (LJJJJ()) {
            return R.string.__res_0x7f11564e;
        }
        return R.string.__res_0x7f1126c3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (this.r != null) {
            return -1;
        }
        return R.drawable.__res_0x7f0817e3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        if (LJJJJ()) {
            return R.string.__res_0x7f11564e;
        }
        return R.string.__res_0x7f1126c3;
    }

    public final boolean LJJJJ() {
        return !LJJJJI().LJLLLL();
    }

    public final ShortVideoContext LJJJJI() {
        return (ShortVideoContext) this.o.getValue(this, A[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C690170QvU.LJ(this, InterfaceC700400RSp.class, new ALambdaS900S0100000_16(this, 949));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 950));
        C690170QvU.LJ(this, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 951));
        C690170QvU.LJ(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 952));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!this.f) {
            if (!C685550Qo2.LIZ(LJJJJI())) {
                if (C685960Qoh.LIZ(LJJJJI()) && LJJJJ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuetLayoutConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DuetLayoutConfig.class, "recordDuetApiComponent", "getRecordDuetApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/duet/RecordDuetApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DuetLayoutConfig.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DuetLayoutConfig.class, "duetSwitchMainApiComponent", "getDuetSwitchMainApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/duet/switchmain/DuetSwitchMainApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        if (this.f13043t) {
            if (LJJJI() && LJJJJ() && C691480Qxb.LIZJ.LIZLLL()) {
                Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC682730QjU.class);
                if (interfaceC682780QjZ == null || !interfaceC682780QjZ.Ey0()) {
                    Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    InterfaceC691090Qwy interfaceC691090Qwy = (InterfaceC691090Qwy) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC691090Qwy.class);
                    if (interfaceC691090Qwy != null && interfaceC691090Qwy.IO()) {
                        return false;
                    }
                    Object objLJII3 = this.n.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    InterfaceC691090Qwy interfaceC691090Qwy2 = (InterfaceC691090Qwy) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC691090Qwy.class);
                    if (interfaceC691090Qwy2 != null && interfaceC691090Qwy2.Ik1()) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }
        QmiHandler.removeCallbacks2((Handler) this.u.getValue(), this.z);
        ((Handler) this.u.getValue()).postDelayed(this.z, PageSessionHandleDelay.DEFAULT);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        C691480Qxb.LIZJ.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        if (C685110QnK.LIZ) {
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        if (LJJJJ()) {
            InterfaceC691590Qxm interfaceC691590Qxm = (InterfaceC691590Qxm) this.q.getValue(this, A[3]);
            if (interfaceC691590Qxm != null) {
                interfaceC691590Qxm.rb1(false);
            }
            CreativeMonitorExperiment.LJII("click_layout_entrance", new ALambdaS900S0100000_16(this, 955));
            return;
        }
        InterfaceC700400RSp interfaceC700400RSp = (InterfaceC700400RSp) this.p.getValue(this, A[1]);
        if (interfaceC700400RSp != null) {
            interfaceC700400RSp.LIZ(true);
        }
        CreativeMonitorExperiment.LJII("click_layout_entrance", new ALambdaS900S0100000_16(this, 954));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (smartImageView == null) {
            return false;
        }
        C691480Qxb c691480Qxb = C691480Qxb.LIZJ;
        InterfaceC1386040m3z interfaceC1386040m3z = c691480Qxb.LIZ;
        if (interfaceC1386040m3z == null || !interfaceC1386040m3z.isShowing()) {
            FragmentActivity fragmentActivityLJI = LJI();
            String string = LJI().getString(R.string.__res_0x7f11714f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c691480Qxb.LIZJ(fragmentActivityLJI, smartImageView, view, string);
            CreativeMonitorExperiment.LJII("duet_toast_show", new ALambdaS900S0100000_16(this, 953));
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Qxl] */
    public DuetLayoutConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, C0RE3 componentConf) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        this.f13042m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = new C681660Qhl(diContainer);
        C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC691590Qxm.class);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 966));
        this.v = C691560Qxj.a;
        this.w = C691570Qxk.a;
        this.x = new AObjectS286S0100000_16(this, 524);
        this.y = new AObjectS286S0100000_16(this, 523);
        this.z = new Runnable() { // from class: X.0Qxl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuetLayoutConfig duetLayoutConfig = this.a;
                if (!duetLayoutConfig.f13043t) {
                    duetLayoutConfig.f13043t = true;
                    duetLayoutConfig.LJIILLIIL(true);
                }
            }
        };
    }
}
