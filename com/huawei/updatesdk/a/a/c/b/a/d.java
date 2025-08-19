package com.huawei.updatesdk.a.a.c.b.a;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class d implements a {
    public static final Object a = new Object();
    public static d b;

    public static d b() {
        d dVar;
        synchronized (a) {
            if (b == null) {
                b = new d();
            }
            dVar = b;
        }
        return dVar;
    }

    public static Object c() {
        StringBuilder sb;
        String string;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.mediatek.telephony.TelephonyManagerEx");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getDefault", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
        } catch (ClassNotFoundException e) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        } catch (IllegalAccessException e2) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e2.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        } catch (IllegalArgumentException e3) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e3.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        } catch (NoSuchMethodException e4) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e4.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        } catch (SecurityException e5) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e5.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        } catch (InvocationTargetException e6) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e6.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        } catch (Exception e7) {
            sb = StringBuilderCache.get();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            string = e7.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.huawei.updatesdk.a.a.c.b.a.a
    public int a() {
        StringBuilder sb;
        String string;
        Object objC = c();
        if (objC != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objC.getClass().getMethod("getPreferredDataSubscription", new Class[0]), objC, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                    return ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                }
            } catch (IllegalAccessException e) {
                sb = StringBuilderCache.get();
                sb.append(" getPreferredDataSubscription wrong ");
                string = e.toString();
                sb.append(string);
                com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
                return -1;
            } catch (NoSuchMethodException e2) {
                sb = StringBuilderCache.get();
                sb.append(" getPreferredDataSubscription wrong ");
                string = e2.toString();
                sb.append(string);
                com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
                return -1;
            } catch (InvocationTargetException e3) {
                sb = StringBuilderCache.get();
                sb.append(" getPreferredDataSubscription wrong ");
                string = e3.toString();
                sb.append(string);
                com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardMTKImpl", StringBuilderCache.release(sb));
                return -1;
            }
        }
        return 0;
    }
}
