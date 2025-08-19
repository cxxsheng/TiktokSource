package com.bytedance.creativex.recorder.filter.api.root;

import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686840Qq7;
import X.InterfaceC687780Qrd;
import X.InterfaceC687790Qre;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.recorder.filter.api.PanelShownState;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class FilterRootComponent extends LogicComponent<InterfaceC686840Qq7> implements InterfaceC686840Qq7, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final FilterRootComponent b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final MutableLiveData<PanelShownState> e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC686840Qq7
    public final LiveData w() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC687780Qrd.class, new ALambdaS900S0100000_16(this, 20));
    }

    public final InterfaceC687790Qre s0() {
        return (InterfaceC687790Qre) this.c.getValue(this, f[0]);
    }

    @Override // X.InterfaceC686840Qq7
    public final boolean Xb0() {
        InterfaceC687780Qrd interfaceC687780Qrd = (InterfaceC687780Qrd) this.d.getValue(this, f[1]);
        if (interfaceC687780Qrd != null) {
            interfaceC687780Qrd.LLIILII(true);
        }
        if (s0() != null) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterRootComponent.class, "filterSwipeApi", "getFilterSwipeApi()Lcom/bytedance/creativex/recorder/filter/api/FilterSwipeApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterRootComponent.class, "filterPanelApi", "getFilterPanelApi()Lcom/bytedance/creativex/recorder/filter/api/FilterPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC686840Qq7
    public final boolean Ya(float f2) {
        InterfaceC687790Qre interfaceC687790QreS0 = s0();
        if (interfaceC687790QreS0 != null) {
            interfaceC687790QreS0.Ya(f2);
        }
        if (s0() != null) {
            return true;
        }
        return false;
    }

    public FilterRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC687790Qre.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687780Qrd.class);
        this.e = new MutableLiveData<>();
    }

    @Override // X.InterfaceC686840Qq7
    public final boolean S0(float f2, float f3) {
        InterfaceC687790Qre interfaceC687790QreS0 = s0();
        if (interfaceC687790QreS0 != null) {
            interfaceC687790QreS0.S0(f2, f3);
        }
        if (s0() != null) {
            return true;
        }
        return false;
    }
}
