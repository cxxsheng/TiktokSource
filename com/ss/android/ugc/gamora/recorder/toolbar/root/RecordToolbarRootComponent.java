package com.ss.android.ugc.gamora.recorder.toolbar.root;

import X.C1IH2;
import X.C680150QfK;
import X.C680170QfM;
import X.C686960QqJ;
import X.C689040Qtf;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685340Qnh;
import X.InterfaceC686860Qq9;
import X.InterfaceC690920Qwh;
import X.InterfaceC692730Qzc;
import X.InterfaceC693610R2m;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordToolbarRootComponent extends LogicComponent<InterfaceC686860Qq9> implements InterfaceC686860Qq9, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final RecordToolbarRootComponent b;
    public final C680150QfK c;
    public final Lazy d;
    public final C692300Qyv e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC686860Qq9
    public final C689040Qtf<List<C1IH2>> l7() {
        return this.e;
    }

    @Override // X.InterfaceC686860Qq9
    public final InterfaceC692730Qzc UQ() {
        return (InterfaceC692730Qzc) this.d.getValue();
    }

    @Override // X.InterfaceC686860Qq9
    public final void o9() {
        InterfaceC685340Qnh interfaceC685340Qnh = (InterfaceC685340Qnh) findReadyComponent(this, InterfaceC690920Qwh.class);
        if (interfaceC685340Qnh != null) {
            interfaceC685340Qnh.o9();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordToolbarRootComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC686860Qq9
    public final boolean oC0() {
        if (!C686960QqJ.LIZ((ShortVideoContext) this.c.getValue(this, f[0])) || findReadyComponent(this, InterfaceC693610R2m.class) == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC685340Qnh.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC685340Qnh.class, new ALambdaS900S0100000_16(this, 1373));
        }
    }

    @Override // X.InterfaceC686860Qq9
    public final void L7(boolean z) {
        InterfaceC685340Qnh interfaceC685340Qnh = (InterfaceC685340Qnh) findReadyComponent(this, InterfaceC690920Qwh.class);
        if (interfaceC685340Qnh != null) {
            interfaceC685340Qnh.L7(z);
        }
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        InterfaceC686860Qq9 interfaceC686860Qq9FindReadyComponent = findReadyComponent(this, InterfaceC690920Qwh.class);
        if (interfaceC686860Qq9FindReadyComponent != null) {
            interfaceC686860Qq9FindReadyComponent.provideRotateViews(provider);
        }
    }

    public RecordToolbarRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1291));
        this.e = new C692300Qyv(CollectionsKt__CollectionsKt.emptyList());
    }
}
