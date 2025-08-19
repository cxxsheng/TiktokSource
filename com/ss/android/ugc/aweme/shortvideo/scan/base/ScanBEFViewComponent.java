package com.ss.android.ugc.aweme.shortvideo.scan.base;

import X.AbstractC2274651Dts;
import X.C0R17;
import X.C0RMA;
import X.C680150QfK;
import X.C680170QfM;
import X.C693320R1j;
import X.InterfaceC680210QfQ;
import X.InterfaceC684260Qlx;
import X.InterfaceC693330R1k;
import X.InterfaceC698430RLa;
import X.InterfaceC698440RLb;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanEffectMsgHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanBEFViewComponent extends UiComponent<ScanBEFViewViewModel> implements InterfaceC680210QfQ, InterfaceC698440RLb, C0RMA {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final AbstractC2274651Dts g;
    public final ObjectContainer h;
    public final int i;
    public final InterfaceC693330R1k j;
    public final LiveData<JediUnitEvent> k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12519m;
    public final C680150QfK n;
    public final Lazy o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, ScanBEFViewViewModel> x0() {
        return new ALambdaS900S0100000_16(this, 551);
    }

    public final ScanBEFViewScene D0() {
        return (ScanBEFViewScene) this.o.getValue();
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC693330R1k interfaceC693330R1k = this.j;
        if (interfaceC693330R1k != null) {
            interfaceC693330R1k.LIZIZ();
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        D0().LLJJIJIIJIL(false);
        if (this.g.isAdded(D0())) {
            this.g.hide(D0());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        D0().LLJJIJIIJIL(false);
        super.onPause();
        InterfaceC693330R1k interfaceC693330R1k = this.j;
        if (interfaceC693330R1k != null) {
            interfaceC693330R1k.LIZIZ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanBEFViewComponent.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanBEFViewComponent.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanBEFViewComponent.class, "scanDarkDetectApi", "getScanDarkDetectApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanDarkDetectApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.g.isAdded(D0())) {
            this.g.add(this.i, D0(), "ScanBEFViewComponent");
        }
        this.g.show(D0());
        ((InterfaceC684260Qlx) this.n.getValue(this, p[2])).Wg0(this);
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        B0();
        C680150QfK c680150QfK = this.f12519m;
        KProperty<?>[] kPropertyArr = p;
        ((C0R17) c680150QfK.getValue(this, kPropertyArr[1])).M91().observe(this, new AObjectS286S0100000_16(this, 230));
        ((C0R17) this.f12519m.getValue(this, kPropertyArr[1])).T21(this);
    }

    @Override // X.C0RMA
    public final void LLLIIII(boolean z) {
        String str;
        ScanBEFViewScene scanBEFViewSceneD0 = D0();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        scanBEFViewSceneD0.LLJJIJIL(50005, str);
    }

    @Override // X.InterfaceC698440RLb
    public final boolean LLLLLLZZ(ScanResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        ScanBEFViewScene scanBEFViewSceneD0 = D0();
        ((InterfaceC698430RLa) this.l.getValue(this, p[0])).LIZ();
        scanBEFViewSceneD0.LLJJIJIL(50002, C693320R1j.LIZ.LIZ(resultModel));
        return false;
    }

    public ScanBEFViewComponent(ScanRecordRootScene parentScene, ObjectContainer diContainer, ScanEffectMsgHandler scanEffectMsgHandler, LiveData liveData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.g = parentScene;
        this.h = diContainer;
        this.i = R.id.vo8;
        this.j = scanEffectMsgHandler;
        this.k = liveData;
        this.l = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.f12519m = C680170QfM.LIZ(diContainer, C0R17.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC684260Qlx.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 580));
    }
}
