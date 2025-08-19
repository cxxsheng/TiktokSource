package com.bytedance.android.shopping.orderlist.common.widgets.linkedlist;

import android.content.Context;
import android.view.VelocityTracker;
import android.widget.Scroller;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LinkedScrollFlingHelper {
    public final BaseLinkedScrollView LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Scroller LIZLLL;
    public final VelocityTracker LJ;
    public int LJFF;

    public final void LIZ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("LinkedScrollFlingHelper", AFLambdaS303S0000000_7.get$arr$(512));
        this.LIZLLL.forceFinished(true);
        this.LIZJ.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkedScrollFlingHelper(Context context, BaseLinkedScrollView container, Function1<? super Integer, Unit> scrollYDispatcher, Function0<Unit> stopScrollCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(scrollYDispatcher, "scrollYDispatcher");
        Intrinsics.checkNotNullParameter(stopScrollCallback, "stopScrollCallback");
        this.LIZ = container;
        this.LIZIZ = scrollYDispatcher;
        this.LIZJ = stopScrollCallback;
        this.LIZLLL = new Scroller(context);
        this.LJ = VelocityTracker.obtain();
    }
}
