package com.bytedance.caijing.sdk.infra.base.impl.okhttp;

import com.GlobalProxyLancet;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* loaded from: classes35.dex */
public class CJPayHSHttpProvider {
    public final OkHttpClient LIZ;
    public final CJPayHSEmptyCallBack LIZIZ;

    /* loaded from: classes43.dex */
    public static class SingleTonHolder {
        public static final CJPayHSHttpProvider LIZ = new CJPayHSHttpProvider(0);
    }

    public CJPayHSHttpProvider() {
        this.LIZIZ = new CJPayHSEmptyCallBack();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.connectTimeout(10L, TimeUnit.SECONDS);
        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }

    public /* synthetic */ CJPayHSHttpProvider(int i) {
        this();
    }
}
