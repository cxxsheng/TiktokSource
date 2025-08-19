package com.bytedance.android.shopping.new_cart.yata.abilities;

import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartYataLogImpl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(455));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(456));

    public final void LIZ(final int i, final String tag, final Function0<String> message) {
        final IHybridHostALogService iHybridHostALogService;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue() || (iHybridHostALogService = (IHybridHostALogService) this.LIZ.getValue()) == null) {
            return;
        }
        AsyncKt.safeAsync(new Runnable() { // from class: X.0E2i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iHybridHostALogService.log(i, tag, message.invoke());
            }
        });
    }
}
