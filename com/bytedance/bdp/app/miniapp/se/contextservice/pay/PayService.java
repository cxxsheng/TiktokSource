package com.bytedance.bdp.app.miniapp.se.contextservice.pay;

import X.C0JTG;
import X.C0JTU;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PayService extends ContextService<BdpAppContext> {

    public enum Channel {
        WEBVIEW,
        INTENT
    }

    public abstract void aliPay(String str, SimpleOperateListener simpleOperateListener);

    public abstract C0JTG createPayNotification();

    public abstract void payOnSchema(Channel channel, String str, String str2, FrameLayout.LayoutParams layoutParams, C0JTU c0jtu);

    public abstract void reportPayInformation();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
