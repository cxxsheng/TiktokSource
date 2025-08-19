package com.bytedance.android.livesdk.vscore_impl.paidlive.widget.replay;

import X.C07NN;
import X.C07U0;
import X.C1665706Xk;
import X.C1666406Xr;
import X.C1756906nc;
import X.InterfaceC1616790s4A;
import X.InterfaceC1910707Tq;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidReplayPlayerTipServiceWidget extends LiveRecyclableWidget implements InterfaceC1910707Tq {
    public final String a;
    public boolean b;
    public String c;
    public CompositeDisposable d;
    public C07U0 e;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1910707Tq
    public final C07U0 O2() {
        return this.e;
    }

    public final C1666406Xr Ig() {
        Object objProvideVSPlayTipsContext;
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ();
        if (iReplayExternalVideoServiceLJIIIZ != null) {
            objProvideVSPlayTipsContext = iReplayExternalVideoServiceLJIIIZ.provideVSPlayTipsContext(this.dataCenter);
        } else {
            objProvideVSPlayTipsContext = null;
        }
        if (!(objProvideVSPlayTipsContext instanceof C1666406Xr)) {
            return null;
        }
        return (C1666406Xr) objProvideVSPlayTipsContext;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.d.dispose();
        Kg(false);
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1910707Tq.class, null);
    }

    public PaidReplayPlayerTipServiceWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayPlayerTipServiceWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.c = "";
        this.d = new CompositeDisposable();
    }

    @Override // X.InterfaceC1910707Tq
    public final void Xb(C07U0 tipView) {
        Intrinsics.checkNotNullParameter(tipView, "tipView");
        this.e = tipView;
    }

    public final void Jg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append('[');
        sb.append(hashCode());
        sb.append(']');
        ALogger.i(StringBuilderCache.release(sb), str);
    }

    public final void Kg(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(hashCode());
        sb.append("] playerTipShowing change from ");
        sb.append(this.b);
        sb.append(" to ");
        sb.append(z);
        Jg(StringBuilderCache.release(sb));
        this.b = z;
    }

    @Override // X.InterfaceC1910707Tq
    public final void S5(boolean z) {
        InterfaceC1616790s4A<String> interfaceC1616790s4AZk1;
        View view;
        InterfaceC1616790s4A<C1665706Xk> interfaceC1616790s4AAl1;
        if (z) {
            if (this.e == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skip updatePaidLivePlayerTipState to ");
                sb.append(z);
                sb.append(",cuz null view info");
                Jg(StringBuilderCache.release(sb));
                return;
            }
            if (!this.b) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(hashCode());
                sb2.append("] playerTipShowing false, start showPlayerTipWithCustomView");
                Jg(StringBuilderCache.release(sb2));
                C07U0 c07u0 = this.e;
                if (c07u0 != null && (view = c07u0.getView()) != null) {
                    C1665706Xk c1665706Xk = new C1665706Xk("PaidReplayPlayerTipServiceWidget", view);
                    Jg("start post show custom tip for PaidReplayPlayerTipServiceWidget");
                    C1666406Xr c1666406XrIg = Ig();
                    if (c1666406XrIg != null && (interfaceC1616790s4AAl1 = c1666406XrIg.al1()) != null) {
                        interfaceC1616790s4AAl1.LIZ(c1665706Xk);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Jg("start post hide event for PaidReplayPlayerTipServiceWidget");
        C1666406Xr c1666406XrIg2 = Ig();
        if (c1666406XrIg2 != null && (interfaceC1616790s4AZk1 = c1666406XrIg2.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ("PaidReplayPlayerTipServiceWidget");
        }
        Kg(false);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.d.dispose();
        this.d = new CompositeDisposable();
        C1666406Xr c1666406XrIg = Ig();
        if (c1666406XrIg != null) {
            Disposable disposableSubscribe = c1666406XrIg.al1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c1666406XrIg, 140), 620));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
            Disposable disposableSubscribe2 = c1666406XrIg.Zk1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c1666406XrIg, 141), 620));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
            }
        }
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1910707Tq.class, this);
        C07NN.LIZLLL(this.dataCenter).Eg();
    }
}
