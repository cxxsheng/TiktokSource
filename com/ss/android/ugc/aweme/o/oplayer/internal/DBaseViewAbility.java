package com.ss.android.ugc.aweme.o.oplayer.internal;

import X.AbstractC1685710trK;
import X.C1683850toK;
import X.InterfaceC1684020tob;
import android.view.View;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class DBaseViewAbility<V extends View> extends AbstractC1685710trK implements InterfaceC1684020tob<V> {
    public boolean d;
    public final Lazy e;
    public V f;

    @Override // X.InterfaceC1684020tob
    public final V getView() {
        return this.f;
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public void LJJLJLI() {
        super.LJJLJLI();
        LJJIIZ();
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public void LJJIIZ() {
        super.LJJIIZ();
        ((Queue) this.e.getValue()).clear();
        this.f = null;
        this.d = true;
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public void LLIIJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LLIIJLIL(config);
        this.d = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBaseViewAbility(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(582));
    }

    @Override // X.InterfaceC1684020tob
    public final void LJLJJI(Function1<? super V, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.d) {
            return;
        }
        C1683850toK c1683850toK = this.a.LJIL;
        if (c1683850toK != null && c1683850toK.LIZ) {
            V v = this.f;
            if (v != null) {
                action.invoke(v);
                return;
            } else {
                ((Queue) this.e.getValue()).offer(action);
                return;
            }
        }
        V v2 = this.f;
        if (v2 != null) {
            Intrinsics.checkNotNull(v2);
            action.invoke(v2);
        } else {
            ((Queue) this.e.getValue()).offer(action);
        }
    }

    @Override // X.InterfaceC1684020tob
    public final void LJLLJ(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = false;
        this.f = view;
        Function1 function1 = (Function1) ((Queue) this.e.getValue()).poll();
        while (function1 != null) {
            function1.invoke(view);
            function1 = (Function1) ((Queue) this.e.getValue()).poll();
        }
    }
}
