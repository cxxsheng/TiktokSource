package com.bytedance.ies.security.lancet.lynx;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes14.dex */
public final class LynxBridgeHook$hookParams$1$3 implements Runnable {
    public final /* synthetic */ BridgeCallContext $bridgeCallContext;
    public final /* synthetic */ Context $context;
    public CallbackRunnable _d_p;

    public LynxBridgeHook$hookParams$1$3(Context context, BridgeCallContext bridgeCallContext) {
        this.$context = context;
        this.$bridgeCallContext = bridgeCallContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.$context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("调用");
        sb.append(this.$bridgeCallContext.LIZ);
        sb.append("被拦截了");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, StringBuilderCache.release(sb), 0));
    }
}
