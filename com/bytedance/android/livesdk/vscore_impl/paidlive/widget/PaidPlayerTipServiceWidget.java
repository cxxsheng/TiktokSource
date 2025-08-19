package com.bytedance.android.livesdk.vscore_impl.paidlive.widget;

import X.C07NN;
import X.C07U0;
import X.C1666406Xr;
import X.InterfaceC1665506Xi;
import X.InterfaceC1910707Tq;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidPlayerTipServiceWidget extends RoomRecyclableWidget implements InterfaceC1910707Tq {
    public final String a;
    public boolean b;
    public String c;
    public CompositeDisposable d;
    public C07U0 e;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1910707Tq
    public final C07U0 O2() {
        return this.e;
    }

    public final InterfaceC1665506Xi Ig() {
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null) {
            return iVSPlayerService.provideVSPlayerTipService(this.dataCenter);
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.d.dispose();
        Kg(false);
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1910707Tq.class, null);
    }

    public PaidPlayerTipServiceWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidPlayerTipServiceWidget[");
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
        View view;
        InterfaceC1665506Xi interfaceC1665506XiIg;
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
                if (c07u0 != null && (view = c07u0.getView()) != null && (interfaceC1665506XiIg = Ig()) != null) {
                    interfaceC1665506XiIg.showPlayerTipWithCustomView("paid_live_temp_watch", view);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1665506Xi interfaceC1665506XiIg2 = Ig();
        if (interfaceC1665506XiIg2 != null) {
            interfaceC1665506XiIg2.hidePlayerTip("paid_live_temp_watch");
        }
        Kg(false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("skip updatePaidLivePlayerTipState to ");
        sb3.append(z);
        sb3.append(",cuz not paidCamera");
        Jg(StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        this.d.dispose();
        this.d = new CompositeDisposable();
        InterfaceC1665506Xi interfaceC1665506XiIg = Ig();
        if (interfaceC1665506XiIg != null && (c1666406XrProvideVSPlayTipsContext = interfaceC1665506XiIg.provideVSPlayTipsContext()) != null) {
            Disposable disposableSubscribe = c1666406XrProvideVSPlayTipsContext.al1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c1666406XrProvideVSPlayTipsContext, 138), 617));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
            Disposable disposableSubscribe2 = c1666406XrProvideVSPlayTipsContext.Zk1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c1666406XrProvideVSPlayTipsContext, 139), 617));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
            }
        }
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1910707Tq.class, this);
    }
}
