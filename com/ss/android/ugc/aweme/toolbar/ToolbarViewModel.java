package com.ss.android.ugc.aweme.toolbar;

import X.AbstractC1394950mIM;
import X.C0R30;
import X.C0RDW;
import X.C0RE3;
import X.C0UCM;
import X.C1395010mIS;
import X.InterfaceC1394960mIN;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ToolbarViewModel extends JediViewModel<ToolbarState> implements C0UCM, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final int b;
    public final C0RE3 c;
    public final Lifecycle d;
    public final Function0<AbstractC1394950mIM> e;
    public final MutableLiveData f;
    public final MutableLiveData g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public final MutableLiveData<Boolean> j;
    public final Lazy k;
    public final Map<C0RDW, MutableLiveData<Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<C0RDW, MutableLiveData<Boolean>> f13032m;
    public final Map<C0RDW, MutableLiveData<Float>> n;
    public final Map<C0RDW, MutableLiveData<Float>> o;
    public final Map<C0RDW, MutableLiveData<Integer>> p;

    @Override // X.C0UCM
    public final void vR0(SmartImageView view, AbsToolbarItemConfiguration config, List configs) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(configs, "configs");
    }

    @Override // X.C0UCM
    public final MutableLiveData K40() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.d;
    }

    @Override // X.C0UCM
    public final int getPageType() {
        return this.b;
    }

    @Override // X.C0UCM
    public final MutableLiveData gq0() {
        return this.h;
    }

    @Override // X.C0UCM
    public final LiveData<Boolean> no() {
        return this.g;
    }

    @Override // X.C0UCM
    public final boolean hasMore() {
        return Intrinsics.areEqual(this.c.LIZ.getValue(), Boolean.TRUE);
    }

    @Override // X.C0UCM
    public final boolean u6() {
        return this.c.LJIILL.invoke().booleanValue();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ToolbarState(new C0R30(), this.f, this.g, this.h, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCM
    public final int Pj1() {
        List<C1395010mIS> listLJIIIIZZ;
        InterfaceC1394960mIN interfaceC1394960mIN = this.c.LJFF.LIZ;
        int i = 0;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null && (!(listLJIIIIZZ instanceof Collection) || !listLJIIIIZZ.isEmpty())) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            i = 0;
            while (it.hasNext()) {
                Float f = (Float) in0(((C1395010mIS) it.next()).a).getValue();
                if (f != null && f.floatValue() > 0.0f && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // X.C0UCM
    public final void vx0(boolean z) {
        Zk1(z);
    }

    @Override // X.C0UCM
    public final C0RDW B4(int i) {
        return this.c.LJIIIIZZ.B4(i);
    }

    @Override // X.C0UCM
    public final MutableLiveData Bf1(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return Yk1(this.l, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData SK0(OptimizeEditToolbarLocalPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return Yk1(this.p, position, null);
    }

    public final void Zk1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 66));
    }

    @Override // X.C0UCM
    public final MutableLiveData bd1(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return Yk1(this.f13032m, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData in0(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return Yk1(this.n, position, Float.valueOf(0.0f));
    }

    @Override // X.C0UCM
    public final void of1(OptimizedRecordToolbarLocalPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        Map<C0RDW, MutableLiveData<Float>> map = this.o;
        Float fValueOf = Float.valueOf(1.0f);
        Yk1(map, position, fValueOf).setValue(fValueOf);
    }

    @Override // X.C0UCM
    public final MutableLiveData x00(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return Yk1(this.o, position, Float.valueOf(1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCM
    public final boolean p50(C0RDW position) {
        int iLJIIIZ;
        Integer num;
        Intrinsics.checkNotNullParameter(position, "position");
        if (!Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE)) {
            InterfaceC1394960mIN interfaceC1394960mIN = this.c.LJFF.LIZ;
            if (interfaceC1394960mIN != null) {
                iLJIIIZ = interfaceC1394960mIN.LJIIIZ(position);
            } else {
                iLJIIIZ = -1;
            }
            if (iLJIIIZ < 0 || (num = (Integer) this.i.getValue()) == null || iLJIIIZ >= num.intValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C0UCM
    public final void J71(C0RDW position, float f) {
        Intrinsics.checkNotNullParameter(position, "position");
        Yk1(this.n, position, Float.valueOf(0.0f)).setValue(Float.valueOf(f));
    }

    @Override // X.C0UCM
    public final void WA(OptimizeEditToolbarLocalPosition position, int i) {
        Intrinsics.checkNotNullParameter(position, "position");
        Yk1(this.p, position, null).setValue(Integer.valueOf(i));
    }

    @Override // X.C0UCM
    public final void cl(C0RDW position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        Yk1(this.l, position, null).setValue(Boolean.valueOf(z));
    }

    @Override // X.C0UCM
    public final void jI(C0RDW position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        Yk1(this.f13032m, position, null).setValue(Boolean.valueOf(z));
    }

    @Override // X.C0UCM
    public final void Cd0(Integer num, boolean z) {
        if (Intrinsics.areEqual(this.c.LIZJ.getValue(), Boolean.valueOf(z))) {
            return;
        }
        if (z && !Intrinsics.areEqual(this.c.LIZ.getValue(), Boolean.TRUE)) {
            return;
        }
        this.c.LIZJ.setValue(Boolean.valueOf(z));
        ((AbstractC1394950mIM) this.k.getValue()).LLJJJIL(z);
    }

    @Override // X.C0UCM
    public final void WF0(boolean z, C0RDW c0rdw, Long l) {
        AbstractC1394950mIM.LLJJL((AbstractC1394950mIM) this.k.getValue(), z, c0rdw, l, 8);
    }

    public final MutableLiveData Yk1(Map map, Object obj, Object obj2) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2 = (MutableLiveData) map.get(obj);
        if (mutableLiveData2 == null) {
            if (obj2 == null) {
                mutableLiveData = new MutableLiveData();
            } else {
                mutableLiveData = new MutableLiveData(obj2);
            }
            map.put(obj, mutableLiveData);
            return mutableLiveData;
        }
        return mutableLiveData2;
    }

    public ToolbarViewModel(ObjectContainer diContainer, C0RE3 componentConf, Lifecycle lifecycle, Function0 toolbarSceneProvider) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(toolbarSceneProvider, "toolbarSceneProvider");
        this.a = diContainer;
        this.b = 2;
        this.c = componentConf;
        this.d = lifecycle;
        this.e = toolbarSceneProvider;
        this.f = componentConf.LIZJ;
        this.g = componentConf.LIZ;
        this.h = componentConf.LIZIZ;
        this.i = componentConf.LIZLLL;
        this.j = new MutableLiveData<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 960));
        this.l = new LinkedHashMap();
        this.f13032m = new LinkedHashMap();
        new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
    }
}
