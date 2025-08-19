package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C431470GpC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C685110QnK;
import X.C685310Qne;
import X.C690170QvU;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701330RWe;
import X.C739390Ssg;
import X.C841800WtT;
import X.InterfaceC419010GOi;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC692550QzK;
import X.InterfaceC692690QzY;
import Y.AObjectS286S0100000_16;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CountDownConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] z;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13040m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C685310Qne p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final VideoRecordPreferences s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13041t;
    public boolean u;
    public final AObjectS286S0100000_16 v;
    public final AObjectS286S0100000_16 w;
    public final AObjectS286S0100000_16 x;
    public final AObjectS286S0100000_16 y;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f111f4b;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f111f4b;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.COUNT_DOWN_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public final ShortVideoContext LJJJJ() {
        return (ShortVideoContext) this.o.getValue(this, z[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (this.s.getCountDownMode(3) == 3) {
            return R.drawable.__res_0x7f0832b8;
        }
        return R.drawable.__res_0x7f0832b5;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CountDownConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CountDownConfig.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CountDownConfig.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CountDownConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CountDownConfig.class, "stickerRootApiComponent", "getStickerRootApiComponent()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        C680160QfL c680160QfL = this.q;
        KProperty<?>[] kPropertyArr = z;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
            c694510R5yR0.observe(this.f13040m, this.v);
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.r.getValue(this, kPropertyArr[3]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this.f13040m, this.w);
        }
        C690170QvU.LJ(this, InterfaceC692690QzY.class, new ALambdaS900S0100000_16(this, 947));
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 946));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        C431470GpC<Boolean> c431470GpCSB;
        if (LJJJJ().W4 && LJJJJ().u1) {
            return false;
        }
        if (this.f13041t) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC692550QzK interfaceC692550QzK = (InterfaceC692550QzK) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692550QzK.class);
            if ((interfaceC692550QzK != null && (c431470GpCSB = interfaceC692550QzK.SB()) != null && Intrinsics.areEqual(c431470GpCSB.LIZLLL(), Boolean.TRUE)) || !C701330RWe.LJJLI(LJJJJ())) {
                return false;
            }
        }
        if (!this.u && !this.f) {
            return true;
        }
        return false;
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
            if (LJJJJ().LJJIJIIJIL()) {
                CreativeStyleToastFactory.LIZJ(LJI(), C739390Ssg.LIZJ(R.string.__res_0x7f118bb9));
            }
        } else {
            CreativeMonitorExperiment.LJII("count_down", new ALambdaS900S0100000_16(this, 948));
            InterfaceC692690QzY interfaceC692690QzY = (InterfaceC692690QzY) this.p.getValue(this, z[1]);
            if (interfaceC692690QzY != null) {
                interfaceC692690QzY.cy(true, false);
            }
        }
    }

    public CountDownConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13040m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = new C685310Qne(diContainer);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.s = (VideoRecordPreferences) new C841800WtT(0).LIZ(LJI(), VideoRecordPreferences.class);
        this.v = new AObjectS286S0100000_16(this, 519);
        this.w = new AObjectS286S0100000_16(this, 522);
        this.x = new AObjectS286S0100000_16(this, 520);
        this.y = new AObjectS286S0100000_16(this, 521);
    }
}
