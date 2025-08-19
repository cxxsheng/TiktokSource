package com.bytedance.minigame.merge.appbase.i18n;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;

/* loaded from: classes4.dex */
public class DynamicAppAssetsCompat {
    public static DynamicsAssetCompat sDynamicActivityAssetsCompat = new DynamicsAssetCompat();
    public static DynamicsAssetCompat sDynamicAppAssetsCompat = new DynamicsAssetCompat();

    public static class DynamicsAssetCompat {
        public LinkedHashSet<Integer> injectedAssetHashcodeSet = new LinkedHashSet<>();
        public volatile WeakReference<AssetManager> lastInjectedAssetsRef;

        public void invalidCaches() {
            synchronized (this) {
                this.lastInjectedAssetsRef = null;
                this.injectedAssetHashcodeSet.clear();
            }
        }

        public void ensureAssets(Context context, AssetManager assetManager) {
            if (this.lastInjectedAssetsRef != null && this.lastInjectedAssetsRef.get() == assetManager) {
                return;
            }
            synchronized (this) {
                if (this.lastInjectedAssetsRef != null && this.lastInjectedAssetsRef.get() == assetManager) {
                    return;
                }
                this.lastInjectedAssetsRef = new WeakReference<>(assetManager);
                int iIdentityHashCode = System.identityHashCode(assetManager);
                if (!this.injectedAssetHashcodeSet.contains(Integer.valueOf(iIdentityHashCode))) {
                    try {
                        ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).doAppBundleSplitInstallAction(context);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.mi.me.app.i1.dyn38", "ensass", "java/lang/Throwable", ProfileManager.VERSION);
                        AppBrandLogger.e("DynamicAppAssetsCompat", th);
                    }
                    this.injectedAssetHashcodeSet.add(Integer.valueOf(iIdentityHashCode));
                }
            }
        }
    }

    public static boolean isAppBundleEnable() {
        if (BdpManager.getInst().getService(IMglHostAppService.class) == null) {
            AppBrandLogger.d("DynamicAppAssetsCompat", "appbundle not ready");
            return true;
        }
        try {
            return ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableAppBundleMode();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.i1.DynamicAppAssetsCompat", "isAppBundleEnable", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("DynamicAppAssetsCompat", "isAppBundleEnable", th);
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
            sDynamicActivityAssetsCompat.ensureAssets(context, assetManager);
        } else {
            sDynamicAppAssetsCompat.ensureAssets(context, assetManager);
        }
    }
}
