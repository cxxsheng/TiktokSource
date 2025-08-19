package com.ss.android.ugc.aweme.xsearch.mixbullet;

import X.C0YN2;
import X.InterfaceC889200Ynj;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchBulletViewHolderScrollObserver extends ScrollStateObserver {
    public final View j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC889200Ynj f13726m;
    public Function0<Integer> n;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final boolean LJIIZILJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        return C0YN2.LIZ(this.j);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC889200Ynj interfaceC889200Ynj = this.f13726m;
        if (interfaceC889200Ynj != null) {
            interfaceC889200Ynj.onActiveEvent(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        Function0<Integer> function0 = this.n;
        if (function0 != null) {
            return function0.invoke().intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Integer numInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletViewHolderScrollObserver ");
        Function0<Integer> function0 = this.n;
        if (function0 != null) {
            numInvoke = function0.invoke();
        } else {
            numInvoke = null;
        }
        sb.append(numInvoke);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.j, (int[]) this.k.getValue());
        ((Rect) this.l.getValue()).set(((int[]) this.k.getValue())[0], ((int[]) this.k.getValue())[1], ((int[]) this.k.getValue())[0] + this.j.getWidth(), ((int[]) this.k.getValue())[1] + this.j.getHeight());
        return (Rect) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        this.c = true;
        InterfaceC889200Ynj interfaceC889200Ynj = this.f13726m;
        if (interfaceC889200Ynj != null) {
            interfaceC889200Ynj.onActiveEvent(0);
        }
    }

    public SearchBulletViewHolderScrollObserver(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = itemView;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(618));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(619));
    }
}
