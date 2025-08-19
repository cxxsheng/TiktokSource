package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;

/* loaded from: classes35.dex */
public class ResourceUtils {
    public static int getStringId(String str) {
        return getStringId(DownloadComponentManager.getAppContext(), str);
    }

    public static int getDrawableId(String str) {
        try {
            return getDrawableId(str, DownloadComponentManager.getAppContext().getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getDrawableId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getArrayId(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "array", DownloadComponentManager.getAppContext().getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getArrayId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getColorId(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "color", DownloadComponentManager.getAppContext().getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getColorId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getId(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "id", DownloadComponentManager.getAppContext().getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "gid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getLayoutId(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "layout", DownloadComponentManager.getAppContext().getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getLayoutId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getStyleId(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "style", DownloadComponentManager.getAppContext().getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getStyleId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getAttrId(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "attr", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getAttrId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getStringId(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), str, "string", context.getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getStringId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getAttrId(Context context, String str) {
        try {
            getAttrId(str, context.getPackageName());
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getAttrId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static int getDrawableId(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(DownloadComponentManager.getAppContext().getResources(), str, "drawable", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.ResourceUtils", "getDrawableId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }
}
