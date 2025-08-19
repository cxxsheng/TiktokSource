package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0LOG;
import X.C0ME3;
import X.C1230110i0U;
import X.C1230310i0o;
import X.C1686070tru;
import X.C1686120trz;
import X.C1B8J;
import X.C2203281B4x;
import X.C618680O8h;
import X.InterfaceC1231840i3H;
import X.InterfaceC2287851Ea4;
import X.InterfaceC534800KrT;
import X.InterfaceC618670O8g;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class MonitorComponent extends C1B8J implements InterfaceC1231840i3H {
    public boolean b;
    public final C2203281B4x c = new InterfaceC618670O8g() { // from class: X.1B4x
        @Override // X.InterfaceC618670O8g
        public final void LIZ(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
            Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
            Intrinsics.checkNotNullParameter(oldState, "oldState");
            Intrinsics.checkNotNullParameter(newState, "newState");
            if (newState == RefreshState.Refreshing) {
                C789390Ur8.LIZJ.LJFF();
            }
        }
    };

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void LJJ() {
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIJJI(this.b);
        PageMonitor.LJJLJ = false;
    }

    @Override // X.C1B8J
    public final void onResume() {
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIIZ(this.b);
        PageMonitor.LJJLJ = true;
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        InterfaceC2287851Ea4 refreshFooter = null;
        if (smartRefreshLayout != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIJI(this.c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
    @Override // X.C1B8J
    public final void LJIJ() {
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LIZIZ = System.currentTimeMillis();
        PageMonitor.LIZJ = SystemClock.uptimeMillis();
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1230110i0U.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(225));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1686070tru.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(226));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C1686120trz.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(227));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C0LOG.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(228));
        C0ME3 c0me3LJIILIIL5 = LJIILIIL();
        c0me3LJIILIIL5.WE0(Reflection.getOrCreateKotlinClass(C1230310i0o.class), c0me3LJIILIIL5.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(229));
        LJIILIIL().y31().LJIIIZ(AFLambdaS405S0000000_46.get$arr$(230));
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIJJI(this.b);
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIIZ(this.b);
    }

    @Override // X.C1B8J
    public final void setUserVisibleHint(boolean z) {
        this.b = z;
        if (z) {
            PageMonitor.LJIIIZ(z);
            LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.1B4z
            }, IDispatcher.EventType.NONE);
        } else {
            PageMonitor.LJIIJJI(z);
            LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.1B4y
            }, IDispatcher.EventType.NONE);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C618680O8h c618680O8h;
        Intrinsics.checkNotNullParameter(view, "view");
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LIZLLL = System.currentTimeMillis();
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        InterfaceC2287851Ea4 refreshFooter = null;
        if (smartRefreshLayout != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIIZILJ(this.c);
        }
    }
}
