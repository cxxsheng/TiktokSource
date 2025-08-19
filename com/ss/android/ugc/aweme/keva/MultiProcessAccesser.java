package com.ss.android.ugc.aweme.keva;

import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class MultiProcessAccesser {
    public final Object cache;
    public final Method getNotNull;
    public final Method isNullValue;

    public boolean isEnable() {
        if (this.cache != null) {
            return true;
        }
        return false;
    }

    public Object getNotNull(Object obj) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.getNotNull, this.cache, new Object[]{obj});
    }

    public boolean isNullValue(Object obj) {
        return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.isNullValue, this.cache, new Object[]{obj})).booleanValue();
    }

    public MultiProcessAccesser(Object obj, Method method, Method method2) {
        this.cache = obj;
        this.getNotNull = method;
        this.isNullValue = method2;
    }
}
