package com.ss.android.ugc.aweme.poi.content.component;

import X.AbstractC2274651Dts;
import X.C1382280lxv;
import X.C433430GsM;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PoiRecordExitComponent extends LogicComponent<InterfaceC683350QkU> implements InterfaceC683350QkU, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final PoiRecordExitComponent c;
    public long d;
    public final C680150QfK e;
    public final InterfaceC687550QrG f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C692300Qyv<Pair<Float, Float>> i;

    @Override // X.InterfaceC683350QkU
    public final void WC0() {
    }

    @Override // X.InterfaceC683350QkU
    public final void gw0(Function2<? super Boolean, ? super Boolean, Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC683350QkU
    public final void is(boolean z) {
    }

    @Override // X.InterfaceC683350QkU
    public final long aU() {
        return this.d;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC683350QkU
    public final void W51() {
        this.d = -1L;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, j[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiRecordExitComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiRecordExitComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiRecordExitComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 396);
        C692300Qyv<Pair<Float, Float>> c692300Qyv = this.i;
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = j;
        abstractC2274651Dts.add(R.id.voj, new C433430GsM(aLambdaS847S0100000_16, c692300Qyv, ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).yH()), "PoiRecordExitScene");
        this.f.Vd1().observe(this, new AObjectS286S0100000_16(this, 122));
        ((InterfaceC684500QmL) this.e.getValue(this, kPropertyArr[0])).RP().observe(this, new AObjectS286S0100000_16(this, 123));
    }

    public final void s0(boolean z, boolean z2) {
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        if (z) {
            C1382280lxv.LJ(abstractC2274651Dts, "PoiRecordExitScene");
        } else {
            C1382280lxv.LIZIZ(abstractC2274651Dts, "PoiRecordExitScene");
        }
    }

    public PoiRecordExitComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = -1L;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = new C692300Qyv<>(null);
    }

    @Override // X.InterfaceC683350QkU
    public final void U20(long j2, View view, boolean z, boolean z2) {
        this.d = j2;
        ((InterfaceC692890Qzs) this.g.getValue(this, j[1])).closeRecording();
        if (!z2) {
            CreativeMonitorExperiment.LJII("close_video_shoot_page", new ALambdaS900S0100000_16(this, 337));
        }
    }
}
