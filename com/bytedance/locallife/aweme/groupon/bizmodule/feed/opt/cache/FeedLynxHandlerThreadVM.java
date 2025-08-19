package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;

/* loaded from: classes4.dex */
public final class FeedLynxHandlerThreadVM extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public volatile boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 288));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Looper looper;
        super.onCleared();
        if (this.a) {
            Handler handler = (Handler) this.b.getValue();
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
            Handler handler2 = (Handler) this.b.getValue();
            if (handler2 != null && (looper = handler2.getLooper()) != null) {
                ThreadMethodProxy.quit(looper);
            }
        }
    }
}
