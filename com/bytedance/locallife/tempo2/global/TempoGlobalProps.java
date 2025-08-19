package com.bytedance.locallife.tempo2.global;

import X.C1870220yev;
import X.C1870230yew;
import X.C1870770yfo;
import X.C1878520ysJ;
import X.C1878530ysK;
import X.C1891760zDf;
import android.app.Application;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.ss.android.common.applog.TeaAgent;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoGlobalProps {
    public static volatile boolean LIZ;
    public static volatile Map<String, ? extends Object> LIZJ;
    public static final Object LIZIZ = new Object();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(274));

    public static Map LIZ() throws Resources.NotFoundException {
        Resources resources;
        int dimensionPixelSize;
        Resources resources2;
        int dimensionPixelSize2;
        Resources resources3;
        DisplayMetrics displayMetrics;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2;
        C1870220yev.LIZIZ();
        C1870230yew c1870230yew = C1870230yew.LIZ;
        Application applicationLIZ = c1870230yew.LIZ();
        int i = C1878530ysK.LIZIZ;
        if (i <= 0) {
            C1878530ysK.LIZ();
            i = C1878530ysK.LIZIZ;
            if (i <= 0) {
                i = 0;
            }
        }
        int iLIZ = C1870770yfo.LIZ(applicationLIZ, i);
        int i2 = C1878530ysK.LIZ;
        if (i2 <= 0) {
            C1878530ysK.LIZ();
            i2 = C1878530ysK.LIZ;
            if (i2 <= 0) {
                i2 = 0;
            }
        }
        int iLIZ2 = C1870770yfo.LIZ(applicationLIZ, i2);
        C1870220yev.LIZIZ();
        Application applicationLIZ2 = c1870230yew.LIZ();
        Locale locale = null;
        if (applicationLIZ2 != null) {
            resources = applicationLIZ2.getResources();
        } else {
            resources = null;
        }
        if (resources != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android")) > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
        } else {
            dimensionPixelSize = 0;
        }
        int iLIZ3 = C1870770yfo.LIZ(applicationLIZ, dimensionPixelSize);
        C1870220yev.LIZIZ();
        Application applicationLIZ3 = c1870230yew.LIZ();
        if (applicationLIZ3 != null) {
            resources2 = applicationLIZ3.getResources();
        } else {
            resources2 = null;
        }
        if (resources2 != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "navigation_bar_height", "dimen", "android")) > 0) {
            dimensionPixelSize2 = resources2.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize2 = 0;
        }
        int iLIZ4 = C1870770yfo.LIZ(applicationLIZ, dimensionPixelSize2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screenWidth", Integer.valueOf(iLIZ));
        linkedHashMap.put("screenHeight", Integer.valueOf(iLIZ2));
        linkedHashMap.put("os", "android");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        linkedHashMap.put("osVersion", RELEASE);
        C1870220yev.LIZIZ();
        if (c1870230yew.LIZ() != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                C1870220yev.LIZIZ();
                locale = c1870230yew.LIZ().getResources().getConfiguration().getLocales().get(0);
            } else {
                C1870220yev.LIZIZ();
                locale = c1870230yew.LIZ().getResources().getConfiguration().locale;
            }
        }
        linkedHashMap.put("language", String.valueOf(locale));
        linkedHashMap.put("statusBarHeight", Integer.valueOf(iLIZ3));
        linkedHashMap.put("topHeight", Integer.valueOf(iLIZ3));
        linkedHashMap.put("bottomHeight", Integer.valueOf(iLIZ4));
        C1870220yev.LIZ();
        C1891760zDf c1891760zDf = C1891760zDf.LIZ;
        linkedHashMap.put("channel", c1891760zDf.LIZLLL());
        C1870220yev.LIZ();
        linkedHashMap.put("appName", c1891760zDf.LIZIZ());
        C1870220yev.LIZ();
        linkedHashMap.put("appVersion", c1891760zDf.LIZJ());
        C1870220yev.LIZ();
        linkedHashMap.put("updateVersionCode", String.valueOf(c1891760zDf.LJFF()));
        C1870220yev.LIZ();
        linkedHashMap.put("aid", Integer.valueOf(c1891760zDf.LIZ()));
        C1870220yev.LIZLLL().LJ();
        C1878520ysJ c1878520ysJ = C1878520ysJ.LIZ;
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId != null) {
            linkedHashMap.put("deviceId", serverDeviceId);
            synchronized (LIZIZ) {
                LIZ = false;
            }
        } else {
            synchronized (LIZIZ) {
                LIZ = true;
            }
        }
        C1870220yev.LIZ();
        linkedHashMap.put("appTheme", c1891760zDf.LJ());
        C1870220yev.LIZLLL().LJ();
        linkedHashMap.put("font_scale", Float.valueOf(c1878520ysJ.LIZ()));
        linkedHashMap.put("tempoSDKVersion", "2.1.0");
        if (applicationLIZ != null && (resources3 = applicationLIZ.getResources()) != null && (displayMetrics = resources3.getDisplayMetrics()) != null) {
            linkedHashMap.put("density", Float.valueOf(displayMetrics.density));
        }
        C1870220yev.LIZLLL().LJ();
        linkedHashMap.put("isPad", Integer.valueOf(c1878520ysJ.LIZIZ() ? 1 : 0));
        return linkedHashMap;
    }
}
