package com.heytap.mcssdk.utils;

import android.os.Binder;
import android.os.UserHandle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class g {
    public static final String a = "PushService";

    public static int a() throws NoSuchMethodException, SecurityException {
        int iIntValue = 0;
        try {
            UserHandle callingUserHandle = Binder.getCallingUserHandle();
            Method declaredMethod = callingUserHandle.getClass().getDeclaredMethod("getIdentifier", new Class[0]);
            declaredMethod.setAccessible(true);
            iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, callingUserHandle, new Object[0])).intValue();
            return iIntValue;
        } catch (Exception e) {
            String str = a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get userId exception,");
            sb.append(e);
            d.b(str, StringBuilderCache.release(sb));
            return iIntValue;
        }
    }

    public static int a(int i, int i2) {
        return (i2 * 100000) + (i % 100000);
    }
}
