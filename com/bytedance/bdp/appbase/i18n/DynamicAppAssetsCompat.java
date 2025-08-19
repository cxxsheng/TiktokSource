package com.bytedance.bdp.appbase.i18n;

import X.C473660Ib3;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class DynamicAppAssetsCompat {
    public static final C473660Ib3 LIZ = new C473660Ib3();
    public static final C473660Ib3 LIZIZ = new C473660Ib3();

    public static boolean isAppBundleEnable() {
        if (BdpManager.getInst().getService(BdpInfoService.class) == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("DynamicAppAssetsCompat", "appbundle not ready");
            }
            return true;
        }
        try {
            return ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableAppBundleMode();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.i1.DynamicAppAssetsCompat", "isAppBundleEnable", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("DynamicAppAssetsCompat", "isAppBundleEnable", th);
            return true;
        }
    }

    public static void ensureDynamicFeatureAssets(Context context) {
        if (context == null) {
            return;
        }
        ensureDynamicFeatureAssets(context, context.getAssets());
    }

    public static void ensureDynamicFeatureAssets(Context context, AssetManager assetManager) {
        if (!isAppBundleEnable() || context == null || assetManager == null) {
            return;
        }
        if (context instanceof Activity) {
            LIZ.LIZ(context, assetManager);
        } else {
            LIZIZ.LIZ(context, assetManager);
        }
    }
}
