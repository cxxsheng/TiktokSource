package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0S03;
import X.C0SJ8;
import X.C0SJC;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniVEApiComponentProxy extends LogicComponent<C0SJC> implements C0SJC, C0SJ8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C0S03 b;
    public final C680150QfK c;
    public final List<C0SJ8> d;
    public final List<C0SJ8> e;
    public final InfiniVEApiComponentProxy f;

    @Override // X.C0SJ8
    public final boolean Rb() {
        return false;
    }

    @Override // X.C0SJ8
    public final boolean Sb(Effect effect) {
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniVEApiComponentProxy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0SJ8
    public final void Jb() {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((C0SJ8) it.next()).Jb();
        }
    }

    @Override // X.C0SJ8
    public final void LIZIZ() {
        Iterator<C0SJ8> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        Iterator<C0SJ8> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LLZLLLL();
        }
    }

    @Override // X.C0SJ8
    public final void Kb(Effect effect) {
        Iterator<C0SJ8> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().Kb(effect);
        }
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        while (true) {
            boolean z = false;
            for (C0SJ8 c0sj8 : this.d) {
                if (c0sj8.Sb(effect)) {
                    if (z || c0sj8.LLZZ(effect)) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    @Override // X.C0SJ8
    public final boolean Yb(Effect effect) {
        while (true) {
            boolean z = false;
            for (C0SJ8 c0sj8 : this.d) {
                if (c0sj8.Sb(effect)) {
                    if (z || c0sj8.Yb(effect)) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    public final void s0(C0SJ8 apiComponent) {
        Intrinsics.checkNotNullParameter(apiComponent, "apiComponent");
        if (!((ArrayList) this.d).contains(apiComponent)) {
            ((ArrayList) this.d).add(apiComponent);
        }
        if (apiComponent.Rb()) {
            if (!((ArrayList) this.e).contains(apiComponent)) {
                ((ArrayList) this.e).add(apiComponent);
            }
        } else {
            if (!((ArrayList) this.e).contains(apiComponent)) {
                return;
            }
            ((ArrayList) this.e).remove(apiComponent);
        }
    }

    public InfiniVEApiComponentProxy(ObjectContainer diContainer, C0S03 infiniAudioEffectDataApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(infiniAudioEffectDataApi, "infiniAudioEffectDataApi");
        this.a = diContainer;
        this.b = infiniAudioEffectDataApi;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = this;
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        for (C0SJ8 c0sj8 : this.d) {
            if (c0sj8.Sb(effectInList)) {
                c0sj8.Zb(effectInList, enterMethod, tabName);
            }
        }
    }

    @Override // X.C0SJ8
    public final void Mb(FragmentActivity context, Effect effect, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> onApplySucceed, Function1<? super Effect, Unit> onApplyFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onApplySucceed, "onApplySucceed");
        Intrinsics.checkNotNullParameter(onApplyFailed, "onApplyFailed");
        ArrayList arrayList = new ArrayList();
        if (!this.e.isEmpty()) {
            arrayList.addAll(new ArrayList(this.e));
        }
        ((ArrayList) this.e).clear();
        for (C0SJ8 c0sj8 : this.d) {
            if (c0sj8.Sb(effect)) {
                ((ArrayList) this.e).add(c0sj8);
            }
        }
        arrayList.removeAll(this.e);
        Iterator<C0SJ8> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().Mb(context, effect, function1, new ALambdaS490S0200000_17((List) arrayList, (List<C0SJ8>) function12, (Function1<? super Effect, Unit>) 140), onApplySucceed, onApplyFailed);
        }
    }
}
