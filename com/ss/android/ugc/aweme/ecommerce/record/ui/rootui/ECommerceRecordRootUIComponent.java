package com.ss.android.ugc.aweme.ecommerce.record.ui.rootui;

import X.C0R03;
import X.C0RZL;
import X.C2269451DlU;
import X.C2274301DtJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C681490QhU;
import X.InterfaceC383470Ety;
import X.InterfaceC681350QhG;
import X.InterfaceC684500QmL;
import X.InterfaceC687550QrG;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECommerceRecordRootUIComponent extends UIRootComponent<C0RZL> implements C0RZL {
    public static final /* synthetic */ KProperty<Object>[] i;
    public ObjectContainer a;
    public final InterfaceC687550QrG b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final C680150QfK f;
    public String g;
    public final C680150QfK h;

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

    public final ECommerceTrackData s0() {
        return (ECommerceTrackData) this.f.getValue(this, i[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.g = s0().a;
        this.b.CN().observe(this, new AObjectS286S0100000_16(this, 86));
        open();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceRecordRootUIComponent.class, "ecommerceTrackData", "getEcommerceTrackData()Lcom/ss/android/ugc/aweme/ecommerce/util/ECommerceTrackData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECommerceRecordRootUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.UIRootComponent
    public final void buildUIComponents() {
        Intent intent;
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(getScene(), AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        c2274301DtJ.LIZIZ = true;
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
        UIRootComponent.data$default(this, this, null, AFLambdaS371S0000000_16.get$arr$(92), 1, null);
        UIRootComponent.attach$default(this, this, null, new ALambdaS900S0100000_16(this, 250), 1, null);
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
        Object objLJII = getDiContainer().LJII(null, C681490QhU.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        if (!((C681490QhU) objLJII).LIZ) {
            ObjectContainer objectContainer2 = this.a;
            if (objectContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                objectContainer2 = null;
            }
            ((C0R03) objectContainer2.LJII(null, C0R03.class)).t5(false);
        }
        AppCompatActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("is_from_comment_scene", false)) {
            ObjectContainer objectContainer3 = this.a;
            if (objectContainer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                objectContainer3 = null;
            }
            ((InterfaceC689590QuY) objectContainer3.LJII(null, InterfaceC689590QuY.class)).R0().observe(this, new AObjectS286S0100000_16(this, 81));
            Object objLJII2 = getDiContainer().LJII(null, InterfaceC692890Qzs.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) objLJII2;
            interfaceC692890Qzs.wH().observe(this, new AObjectS286S0100000_16(this, 82));
            interfaceC692890Qzs.XG().observe(this, new AObjectS286S0100000_16(this, 83));
            this.b.Go().observe(this, new AObjectS286S0100000_16(this, 84));
            this.b.F71().observe(this, new AObjectS286S0100000_16(this, 85));
        }
    }

    @Override // X.C0RZL
    public final void setTopMargin(boolean z) {
        InterfaceC684500QmL interfaceC684500QmL;
        this.c = z;
        if (this.a != null && (interfaceC684500QmL = (InterfaceC684500QmL) getDiContainer().LJIILIIL(null, InterfaceC684500QmL.class)) != null) {
            interfaceC684500QmL.jw0(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceRecordRootUIComponent(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = (InterfaceC687550QrG) getDiContainer().LJII(null, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZ(getDiContainer(), ECommerceTrackData.class);
        this.g = "";
        this.h = C680170QfM.LIZ(getDiContainer(), ShortVideoContext.class);
        new MutableLiveData();
    }

    @Override // X.C0RZL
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
