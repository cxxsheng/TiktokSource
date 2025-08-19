package com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy;

import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OftenBuyListBindDataFixHelper {
    public final Function0<OrderListFragment> LIZ;
    public final Lazy LIZIZ;
    public RecyclerView LIZJ;
    public final ArrayDeque<Function0<Unit>> LIZLLL;
    public boolean LJ;

    public final void LIZ() {
        OrderListFragment orderListFragmentInvoke = this.LIZ.invoke();
        if (orderListFragmentInvoke != null && !orderListFragmentInvoke.isDetached() && !orderListFragmentInvoke.isRemoving()) {
            this.LJ = true;
            ((Handler) this.LIZIZ.getValue()).post(new Runnable() { // from class: com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy.OftenBuyListBindDataFixHelper$knockTask$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LIZLLL.isEmpty()) {
                        Lazy lazy = OrderCommonLog.LIZ;
                        OrderCommonLog.LIZ("OftenBuyListBindDataFixHelper", AFLambdaS303S0000000_7.get$arr$(563));
                        this.a.LJ = false;
                        return;
                    }
                    RecyclerView recyclerView = this.a.LIZJ;
                    if (recyclerView != null && recyclerView.isComputingLayout()) {
                        Lazy lazy2 = OrderCommonLog.LIZ;
                        OrderCommonLog.LIZ("OftenBuyListBindDataFixHelper", AFLambdaS303S0000000_7.get$arr$(564));
                        this.a.LIZ();
                        return;
                    }
                    Lazy lazy3 = OrderCommonLog.LIZ;
                    OrderCommonLog.LIZ("OftenBuyListBindDataFixHelper", AFLambdaS303S0000000_7.get$arr$(565));
                    while (!this.a.LIZLLL.isEmpty()) {
                        Function0<Unit> function0Poll = this.a.LIZLLL.poll();
                        if (function0Poll != null) {
                            function0Poll.invoke();
                        }
                    }
                    this.a.LIZ();
                }
            });
        }
    }

    public OftenBuyListBindDataFixHelper(Function0<OrderListFragment> fragmentProvider) {
        Intrinsics.checkNotNullParameter(fragmentProvider, "fragmentProvider");
        this.LIZ = fragmentProvider;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((OftenBuyListBindDataFixHelper$mainDispatcher$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy.OftenBuyListBindDataFixHelper$mainDispatcher$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "OftenBuyListBindDataFixHelper$mainDispatcher$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZLLL = new ArrayDeque<>();
    }
}
