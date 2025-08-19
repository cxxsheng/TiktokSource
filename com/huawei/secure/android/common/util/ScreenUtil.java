package com.huawei.secure.android.common.util;

import android.app.Activity;
import android.view.Window;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
public class ScreenUtil {

    public static class a implements PrivilegedAction {
        public Method a;

        @Override // java.security.PrivilegedAction
        public Object run() throws SecurityException {
            Method method = this.a;
            if (method == null) {
                return null;
            }
            method.setAccessible(true);
            return null;
        }

        public a(Method method) {
            this.a = method;
        }
    }

    public static void disableScreenshots(Activity activity) {
        a(activity, 8192);
    }

    public static void enableScreenshots(Activity activity) {
        b(activity, 8192);
    }

    public static void hideOverlayWindows(Activity activity) throws NoSuchMethodException, SecurityException {
        if (activity != null && !activity.isFinishing()) {
            try {
                Window window = activity.getWindow();
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Window").getDeclaredMethod("addPrivateFlags", Integer.TYPE);
                AccessController.doPrivileged(new a(declaredMethod));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, window, new Object[]{524288});
            } catch (ClassNotFoundException unused) {
                LogsUtil.e("ScreenUtil", "hideOverlayWindows ClassNotFoundException");
            } catch (IllegalAccessException unused2) {
                LogsUtil.e("ScreenUtil", "hideOverlayWindows IllegalAccessException");
            } catch (NoSuchMethodException unused3) {
                LogsUtil.e("ScreenUtil", "hideOverlayWindows NoSuchMethodException");
            } catch (InvocationTargetException unused4) {
                LogsUtil.e("ScreenUtil", "hideOverlayWindows InvocationTargetException");
            }
        }
    }

    public static void a(Activity activity, int i) {
        if (activity != null && !activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), i);
        } else {
            LogsUtil.e("", "activity is null");
        }
    }

    public static void b(Activity activity, int i) {
        if (activity != null && !activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), i);
        } else {
            LogsUtil.e("", "activity is null");
        }
    }
}
