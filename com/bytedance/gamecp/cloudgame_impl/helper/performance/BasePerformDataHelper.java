package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.AnonymousClass1297;
import X.C124W;
import X.C129R;
import X.C197349123c;
import X.C197415125q;
import X.C197470127t;
import X.InterfaceC197421125w;
import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.utils.FixSizeStack;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BasePerformDataHelper extends AbstractC197420125v {
    public final Lazy c;
    public int d;
    public boolean e;
    public int f;
    public long g;
    public Disposable h;
    public final C129R i;
    public final Lazy j;
    public final FixSizeStack<Long> k;
    public final FixSizeStack<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public double f7540m;
    public int n;

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        this.d = LJIIJ().LJFF();
    }

    public final C197470127t LJIIJ() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C197470127t) value;
    }

    @Override // X.AbstractC197420125v
    public final void LIZJ() {
        this.e = true;
        this.g = 0L;
        QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.i);
    }

    @Override // X.AbstractC197420125v
    public final void LIZLLL() {
        this.g = System.currentTimeMillis();
        ThreadUtils.LIZ().postDelayed(this.i, 5000L);
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        Disposable disposable;
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        Object obj;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        super.LJIIIIZZ();
        C124W c124wLIZ = C197349123c.LIZ(this.a.LJJII);
        if (c124wLIZ != null) {
            obj = ((ConcurrentHashMap) c124wLIZ.LJJJJZI()).get("action_id");
        } else {
            obj = null;
        }
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            iXPlayApiForLiveLJFF.addMonitorCommonParams("action_id", String.valueOf(obj));
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.129R] */
    public BasePerformDataHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(243));
        this.d = AnonymousClass1297.LIZ.getValue().LJFF();
        this.e = true;
        this.i = new Runnable() { // from class: X.129R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e = false;
            }
        };
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(middleWire, 249));
        this.k = new FixSizeStack<>(100);
        this.l = new FixSizeStack<>(100);
    }

    @Override // X.AbstractC197420125v
    public final void LIZIZ(boolean z) {
        Disposable disposable;
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        this.h = Flowable.LJIJJLI(0L, Long.MAX_VALUE, 1L, TimeUnit.MINUTES).map(new AFunctionS471S0100000_39((Function1) new ALambdaS923S0100000_39(this, 411), 15)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(172), 111), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(173), 111));
    }

    @Override // X.AbstractC197420125v
    public void onPerformanceEvent(C197415125q c197415125q) {
        Flowable.LJIL("").map(new AFunctionS471S0100000_39((Function1) new ALambdaS512S0200000_39(this, c197415125q, 144), 15)).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(174), 111), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(175), 111));
    }
}
