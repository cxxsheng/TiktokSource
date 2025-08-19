package com.bytedance.hamlet;

import Y.ARunnableS149S0200000_10;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;

/* loaded from: classes3.dex */
public class UnityLogAgent {
    public static Class<?> apkBuildConfigClass;
    public static String apkBuildConfigStr;
    public static ExecutorService singleThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static void appendApkField() throws SecurityException {
        try {
            if (apkBuildConfigClass == null) {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.hamlet.BuildConfig");
                apkBuildConfigClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                Field[] fields = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getFields();
                StringBuilder sb = new StringBuilder();
                for (Field field : fields) {
                    sb.append(field.getName());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(field.get(null));
                    sb.append("\n");
                }
                apkBuildConfigStr = sb.toString();
                Lazy lazy = LogUtil.LIZ;
                LogUtil.LIZLLL("UnityLogAgent", "appendApkField:" + apkBuildConfigStr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ham.UnityLogAgent", "appendApkField", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.LIZJ("UnityLogAgent", "appendApkField error", e);
        }
    }

    public static /* synthetic */ void lambda$logAgentMerge$0(int[] iArr, String[] strArr) {
        for (int i = 0; i < iArr.length; i++) {
            logAgent(iArr[i], strArr[i]);
        }
    }

    public static void logAgentMerge(int[] iArr, String[] strArr) {
        if (iArr != null && strArr != null) {
            singleThreadPool.submit(new ARunnableS149S0200000_10(iArr, strArr, 1));
        }
    }

    public static void logAgent(int i, String str) {
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return;
                            }
                        } else {
                            LogUtil.LJ(3, "UnityLogAgent", str);
                            return;
                        }
                    } else {
                        LogUtil.LJ(5, "UnityLogAgent", str);
                        return;
                    }
                } else {
                    LogUtil.LJ(7, "UnityLogAgent", str);
                    return;
                }
            }
            LogUtil.LJ(6, "UnityLogAgent", str);
        } catch (Error | Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ham.UnityLogAgent", "logAgent", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void reportGameException(String str, String str2, String str3) throws SecurityException {
        appendApkField();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("\n");
        sb.append(apkBuildConfigStr);
        Npth.reportGameException(str, StringBuilderCache.release(sb), str3);
    }
}
