package com.bytedance.android.xr.business.network.ws;

import X.C1824690xTU;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrWsHttpMixManager$handleOnError$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ INetworkCallBack<?> $callback;
    public final /* synthetic */ C1824690xTU $errorData;
    public final /* synthetic */ List<XQNameValuePair> $responseHeaders;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XrWsHttpMixManager$handleOnError$1(INetworkCallBack<?> iNetworkCallBack, C1824690xTU c1824690xTU, List<? extends XQNameValuePair> list) {
        super(0);
        this.$callback = iNetworkCallBack;
        this.$errorData = c1824690xTU;
        this.$responseHeaders = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        INetworkCallBack<?> iNetworkCallBack = this.$callback;
        if (iNetworkCallBack != null) {
            iNetworkCallBack.onError(this.$errorData, this.$responseHeaders);
        }
        return Unit.INSTANCE;
    }
}
