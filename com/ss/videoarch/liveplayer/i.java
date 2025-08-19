package com.ss.videoarch.liveplayer;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class i {
    public static Method LIZJ;
    public static Method LIZLLL;
    public static Method LJ;
    public static Method LJFF;
    public static Method LJI;
    public static Method LJII;
    public static Method LJIIIIZZ;
    public static Method LJIIIZ;
    public static Method LJIIJ;
    public static Method LJIIJJI;
    public static Method LJIIL;
    public static Method LJIILIIL;
    public static boolean LJIILJJIL;
    public final Object LIZ;
    public final a LIZIZ;

    public interface a {
        void onPreloadEvent(int i, Bundle bundle);
    }

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.PreloadManager");
            LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0]);
            LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("init", Context.class, String.class);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("destroy", new Class[0]);
            Class<?> cls = Integer.TYPE;
            LJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("attachPlayer", cls);
            LJFF = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("detachPlayer", cls);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getActivePlayer", new Class[0]);
            LJI = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("addListener", cls, Object.class);
            LJII = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("removeListener", cls);
            LJIIIIZZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("recordResource", String.class);
            LJIIIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("preload", cls, String.class, String.class, Bundle.class);
            LJIIJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("cancel", cls, String.class);
            LJIIJJI = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("cancelAll", new Class[0]);
            LJIIL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getCurrentTaskState", new Class[0]);
            LJIILIIL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getPreloadInfo", String.class, cls);
            LJIILJJIL = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.PreloadProxy", "loadPreload", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static class b implements InvocationHandler {
        public final a a;

        public b(a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            a aVar;
            if (TextUtils.equals("onPreloadEvent", method.getName()) && objArr.length >= 2 && (aVar = this.a) != null) {
                aVar.onPreloadEvent(((Integer) objArr[0]).intValue(), (Bundle) objArr[1]);
                return null;
            }
            return null;
        }
    }

    public i(a aVar) throws SecurityException {
        if (LJIILJJIL) {
            try {
                LIZJ.setAccessible(true);
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, null, new Object[0]);
                this.LIZIZ = aVar;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.PreloadProxy", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final int LIZ(int i, String str, String str2, Bundle bundle) {
        try {
            if (this.LIZ != null) {
                LJIIIZ.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJIIIZ, this.LIZ, new Object[]{Integer.valueOf(i), str, str2, bundle});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                }
                return -5;
            }
            return -5;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.PreloadProxy", "pre", "java/lang/Exception", ProfileManager.VERSION);
            return -5;
        }
    }
}
