package com.ss.android.ugc.aweme.ecommerce.im.record.ui.rootui;

import X.C0RZK;
import X.C2269451DlU;
import X.C2274301DtJ;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC681350QhG;
import X.InterfaceC684500QmL;
import X.InterfaceC687550QrG;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECommerceIMRecordRootUIComponent extends UIRootComponent<C0RZK> implements C0RZK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public ObjectContainer a;
    public final InterfaceC687550QrG b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final C680150QfK f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int layoutId() {
        return R.layout.__res_0x7f0d33f0;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int viewId() {
        return R.id.vo4;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceIMRecordRootUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.b.CN().observe(this, new AObjectS286S0100000_16(this, 48));
    }

    @Override // com.bytedance.als.UIRootComponent
    public final void buildUIComponents() {
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(getScene(), AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        c2274301DtJ.LIZIZ = true;
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
        UIRootComponent.data$default(this, this, null, AFLambdaS371S0000000_16.get$arr$(91), 1, null);
        UIRootComponent.attach$default(this, this, null, new ALambdaS900S0100000_16(this, 243), 1, null);
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(getContainerGroupScene()).LJFF();
        Intrinsics.checkNotNull(objectContainerLJFF);
        this.a = objectContainerLJFF;
        if (objectContainerLJFF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            objectContainerLJFF = null;
        }
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) objectContainerLJFF.LJII(null, InterfaceC684500QmL.class);
        interfaceC684500QmL.jw0(this.c);
        interfaceC684500QmL.sh1(TuplesKt.to(Boolean.valueOf(this.d), Boolean.valueOf(this.e)));
        ObjectContainer objectContainer = this.a;
        if (objectContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            objectContainer = null;
        }
        ((InterfaceC681350QhG) objectContainer.LJII(null, InterfaceC681350QhG.class)).Q51(true);
    }

    @Override // X.C0RZK
    public final void setTopMargin(boolean z) {
        InterfaceC684500QmL interfaceC684500QmL;
        this.c = z;
        if (this.a != null && (interfaceC684500QmL = (InterfaceC684500QmL) getDiContainer().LJIILIIL(null, InterfaceC684500QmL.class)) != null) {
            interfaceC684500QmL.jw0(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceIMRecordRootUIComponent(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = (InterfaceC687550QrG) getDiContainer().LJII(null, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZ(getDiContainer(), ShortVideoContext.class);
        new MutableLiveData();
    }

    @Override // X.C0RZK
    public final void relayoutBottomLayout(boolean z, boolean z2) {
        InterfaceC684500QmL interfaceC684500QmL;
        this.d = z;
        this.e = z2;
        ObjectContainer objectContainer = this.a;
        if (objectContainer != null && (interfaceC684500QmL = (InterfaceC684500QmL) objectContainer.LJIILIIL(null, InterfaceC684500QmL.class)) != null) {
            interfaceC684500QmL.sh1(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
        }
    }
}
