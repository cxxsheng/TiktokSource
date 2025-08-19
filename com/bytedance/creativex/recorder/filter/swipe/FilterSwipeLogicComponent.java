package com.bytedance.creativex.recorder.filter.swipe;

import X.AbstractC2274651Dts;
import X.C0R23;
import X.C0R26;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC687790Qre;
import X.InterfaceC689130Qto;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class FilterSwipeLogicComponent extends LogicComponent<InterfaceC687790Qre> implements InterfaceC687790Qre, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final Integer c;
    public final boolean d;
    public final Function0<Boolean> e;
    public final FilterSwipeLogicComponent f;
    public final FragmentActivity g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7488m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC689130Qto) this.j.getValue()).destroy();
    }

    public final C0R23 s0() {
        return (C0R23) this.i.getValue(this, n[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterSwipeLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterSwipeLogicComponent.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        if (abstractC2274651Dts != null) {
            Integer num = this.c;
            if (num != null) {
                abstractC2274651Dts.add(num.intValue(), (Scene) this.k.getValue(), "FilterSwipeIndicatorScene");
            }
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII).IE0(C0R23.class, new ALambdaS489S0200000_16(abstractC2274651Dts, this, 6));
        }
        ((InterfaceC689130Qto) this.j.getValue()).LIZ((C0R26) this.l.getValue());
    }

    @Override // X.InterfaceC687790Qre
    public final void Ya(float f) {
        ((InterfaceC689130Qto) this.j.getValue()).LIZIZ(f);
    }

    @Override // X.InterfaceC687790Qre
    public final void S0(float f, float f2) {
        ((InterfaceC689130Qto) this.j.getValue()).LIZJ(f, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.g.getWindow()).getWidth());
    }

    public /* synthetic */ FilterSwipeLogicComponent(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer, Integer num, int i) {
        this((i & 1) != 0 ? null : abstractC2274651Dts, objectContainer, (i & 4) != 0 ? null : num, false, null);
    }

    public FilterSwipeLogicComponent(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer diContainer, Integer num, boolean z, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = abstractC2274651Dts;
        this.b = diContainer;
        this.c = num;
        this.d = z;
        this.e = function0;
        this.f = this;
        this.g = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0R23.class);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS314S0000000_16.get$arr$(26));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, 50));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 49));
        this.f7488m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 51));
    }
}
