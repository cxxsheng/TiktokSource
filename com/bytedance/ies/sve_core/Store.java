package com.bytedance.ies.sve_core;

import X.C01VY;
import X.C19656811oh;
import X.C19672811rH;
import X.C19673911rS;
import X.C19674411rX;
import X.C19676911rw;
import X.InterfaceC19618211iT;
import X.InterfaceC19618411iV;
import X.InterfaceC19618611iX;
import X.InterfaceC19626311jm;
import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public final class Store extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Map<String, C19673911rS<InterfaceC19626311jm, InterfaceC19618211iT>> a = new LinkedHashMap();
    public final Map<String, InterfaceC19618611iX> b = new LinkedHashMap();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((LinkedHashMap) this.a).clear();
        int i = C01VY.LIZ;
    }

    public Store() {
        int i = C01VY.LIZ;
    }

    public final InterfaceC19626311jm Zk1() {
        InterfaceC19626311jm interfaceC19626311jm;
        C19676911rw<InterfaceC19626311jm> c19676911rw;
        C19673911rS c19673911rS = (C19673911rS) ((LinkedHashMap) this.a).get("game_detail_bottom_bar_state");
        if (c19673911rS != null && (c19676911rw = c19673911rS.LIZJ) != null) {
            interfaceC19626311jm = (InterfaceC19626311jm) c19676911rw.LIZ.getValue();
        } else {
            interfaceC19626311jm = null;
        }
        if (!(interfaceC19626311jm instanceof InterfaceC19626311jm)) {
            return null;
        }
        return interfaceC19626311jm;
    }

    public final void al1(C19674411rX<?> c19674411rX) {
        if (c19674411rX instanceof C19672811rH) {
            this.b.remove(c19674411rX.LIZ);
        } else {
            this.a.remove(c19674411rX.LIZ);
        }
    }

    public final <C extends InterfaceC19618611iX> C bl1(C19672811rH<C> c19672811rH, C c2) {
        String str = c19672811rH.LIZ;
        C c3 = (C) ((LinkedHashMap) this.b).get(str);
        if (c3 == null) {
            if (c2 != null) {
                this.b.put(str, c2);
                return c2;
            }
            throw new RuntimeException("constant has not init");
        }
        return c3;
    }

    public final void Yk1(C19674411rX<?> c19674411rX, InterfaceC19618211iT interfaceC19618211iT) {
        Function2<S, A, S> function2;
        Object objInvoke;
        C19673911rS c19673911rS = (C19673911rS) ((LinkedHashMap) this.a).get(c19674411rX.LIZ);
        if (c19673911rS != null) {
            Object value = c19673911rS.LIZJ.LIZ.getValue();
            if (interfaceC19618211iT instanceof C19656811oh) {
                C19676911rw<InterfaceC19626311jm> c19676911rw = c19673911rS.LIZJ;
                InterfaceC19626311jm interfaceC19626311jm = ((C19656811oh) interfaceC19618211iT).LIZ;
                int i = C01VY.LIZ;
                c19676911rw.LIZ.setValue(interfaceC19626311jm);
                return;
            }
            if (value == null || (function2 = c19673911rS.LIZIZ) == 0 || (objInvoke = function2.invoke(value, interfaceC19618211iT)) == null) {
                return;
            }
            C19676911rw<InterfaceC19626311jm> c19676911rw2 = c19673911rS.LIZJ;
            int i2 = C01VY.LIZ;
            c19676911rw2.LIZ.setValue(objInvoke);
        }
    }

    public final <S extends InterfaceC19626311jm, A extends InterfaceC19618211iT> InterfaceC19618411iV<S> useState(C19674411rX<S> c19674411rX, Function2<? super S, ? super A, ? extends S> function2, S s) {
        String str = c19674411rX.LIZ;
        C19673911rS<InterfaceC19626311jm, InterfaceC19618211iT> c19673911rS = (C19673911rS) ((LinkedHashMap) this.a).get(str);
        if (c19673911rS == null) {
            if (s != null) {
                C19676911rw c19676911rw = new C19676911rw();
                int i = C01VY.LIZ;
                c19676911rw.LIZ.setValue(s);
                c19673911rS = new C19673911rS<>(str, function2, c19676911rw);
                this.a.put(str, c19673911rS);
            } else {
                throw new RuntimeException("state has not init");
            }
        }
        C19676911rw<InterfaceC19626311jm> c19676911rw2 = c19673911rS.LIZJ;
        if (c19676911rw2 != null) {
            return c19676911rw2;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.sve_core.Observable<S>");
    }
}
