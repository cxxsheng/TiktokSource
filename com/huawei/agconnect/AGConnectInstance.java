package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.core.a.b;
import com.ss.android.ugc.aweme.lancet.AwarenessInitLancet;

/* loaded from: classes3.dex */
public abstract class AGConnectInstance {
    public static AGConnectInstance buildInstance(AGConnectOptions aGConnectOptions) {
        return b.a(aGConnectOptions);
    }

    public static AGConnectInstance getInstance() {
        return com_huawei_agconnect_AGConnectInstance_com_ss_android_ugc_aweme_lancet_AwarenessInitLancet_getInstance();
    }

    public static AGConnectInstance getInstance(String str) {
        return b.a(str);
    }

    public static void initialize(Context context) {
        b.a(context);
    }

    public static void initialize(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) {
        b.a(context, aGConnectOptionsBuilder);
    }

    public abstract Context getContext();

    public abstract String getIdentifier();

    public abstract AGConnectOptions getOptions();

    public abstract <T> T getService(Class<? super T> cls);

    public static AGConnectInstance com_huawei_agconnect_AGConnectInstance_com_ss_android_ugc_aweme_lancet_AwarenessInitLancet_getInstance() {
        AwarenessInitLancet.initHuaweiConfig();
        return b.a();
    }
}
