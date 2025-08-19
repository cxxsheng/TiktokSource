package com.bytedance.android.livesdk.revenue.service.toolbar;

import X.C07VH;
import X.C1634360sWV;
import X.InterfaceC1640520sgR;
import X.InterfaceC1644040sm7;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class RevToolbarManagerProviderImpl implements C07VH, InterfaceC1640520sgR {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final C1634360sWV a = new C1634360sWV(RevToolbarManagerProviderImpl$folded$2.INSTANCE, RevToolbarManagerProviderImpl$folded$3.INSTANCE);
    public final C1634360sWV b = new C1634360sWV(AFLambdaS299S0000000_3.get$arr$(328), RevToolbarManagerProviderImpl$unfolded$3.INSTANCE);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1640520sgR
    public final InterfaceC1644040sm7 ok1() {
        return (InterfaceC1644040sm7) this.a.LIZ(this, c[0]);
    }

    @Override // X.InterfaceC1640520sgR
    public final InterfaceC1644040sm7 zt0() {
        return (InterfaceC1644040sm7) this.b.LIZ(this, c[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RevToolbarManagerProviderImpl.class, "folded", "getFolded()Lcom/bytedance/android/livesdk/revenue/toolbar/IRevToolbarManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RevToolbarManagerProviderImpl.class, "unfolded", "getUnfolded()Lcom/bytedance/android/livesdk/revenue/toolbar/IRevToolbarManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        c = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }
}
