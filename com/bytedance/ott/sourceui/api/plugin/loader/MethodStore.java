package com.bytedance.ott.sourceui.api.plugin.loader;

import com.GlobalProxyLancet;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes44.dex */
public final class MethodStore {
    public final Object[] args;
    public final Method method;
    public final Object proxy;

    public final void call(ICastSourceUIController iCastSourceUIController) {
        Method method = this.method;
        if (method != null) {
            Object[] objArr = this.args;
            if (objArr == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, iCastSourceUIController, new Object[0]);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, iCastSourceUIController, Arrays.copyOf(objArr, objArr.length));
            }
        }
    }

    public MethodStore(Object obj, Method method, Object[] objArr) {
        this.proxy = obj;
        this.method = method;
        this.args = objArr;
    }
}
