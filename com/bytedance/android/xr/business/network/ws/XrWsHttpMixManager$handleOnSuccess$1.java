package com.bytedance.android.xr.business.network.ws;

import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrWsHttpMixManager$handleOnSuccess$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ INetworkCallBack<ResultData<Object>> $callback;
    public final /* synthetic */ ResultData<Object> $data;
    public final /* synthetic */ List<XQNameValuePair> $responseHeaders;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XrWsHttpMixManager$handleOnSuccess$1(INetworkCallBack<ResultData<Object>> iNetworkCallBack, ResultData<Object> resultData, List<? extends XQNameValuePair> list) {
        super(0);
        this.$callback = iNetworkCallBack;
        this.$data = resultData;
        this.$responseHeaders = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        INetworkCallBack<ResultData<Object>> iNetworkCallBack = this.$callback;
        if (iNetworkCallBack != null) {
            iNetworkCallBack.onSuccess(this.$data, this.$responseHeaders);
        }
        return Unit.INSTANCE;
    }
}
