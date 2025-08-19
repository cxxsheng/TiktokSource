package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1017240cT9;
import X.C1868540ycD;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class NotificationsTaskKt {
    public static final void LIZ(C1868540ycD c1868540ycD, EvilView rootView, Card card) {
        boolean z;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c1868540ycD != null) {
            C1017240cT9 c1017240cT9 = new C1017240cT9(c1868540ycD.LJIJ);
            if (card != null) {
                z = card.LIZIZ;
            } else {
                z = false;
            }
            rootView.setLoadFromCache(z);
            final ALambdaS311S0300000_37 aLambdaS311S0300000_37 = new ALambdaS311S0300000_37(c1868540ycD, rootView, c1017240cT9, 9);
            if (c1868540ycD.LJIILL) {
                aLambdaS311S0300000_37.invoke();
            } else {
                TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.07nW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        Intrinsics.checkNotNullExpressionValue(aLambdaS311S0300000_37.invoke(), "invoke(...)");
                    }
                });
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new NotificationsTaskKt$notificationsTask$1(c1868540ycD, rootView, c1017240cT9, null), 2, null);
        }
    }
}
