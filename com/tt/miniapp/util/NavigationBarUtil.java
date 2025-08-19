package com.tt.miniapp.util;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.page.MiniAppViewService;

/* loaded from: classes4.dex */
public class NavigationBarUtil {
    public static String getNavigationStyle(BdpAppContext bdpAppContext) {
        String currentPageNavigationStyle = getCurrentPageNavigationStyle(bdpAppContext);
        if (!TextUtils.isEmpty(currentPageNavigationStyle)) {
            return currentPageNavigationStyle;
        }
        AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null) {
            Window globalWindow = appConfigCache.getGlobalWindow();
            if (globalWindow.navigationStyle() != null) {
                return globalWindow.navigationStyle();
            }
            return "default";
        }
        return "default";
    }

    public static String getCurrentPageNavigationStyle(BdpAppContext bdpAppContext) {
        PathConfig pathConfig;
        String currentPagePath = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (TextUtils.isEmpty(currentPagePath)) {
            return null;
        }
        int iIndexOf = currentPagePath.indexOf("?");
        AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return null;
        }
        if (iIndexOf >= 0 && iIndexOf <= currentPagePath.length()) {
            currentPagePath = currentPagePath.substring(0, iIndexOf);
        }
        if (TextUtils.isEmpty(currentPagePath) || (pathConfig = appConfigCache.getPathConfig(currentPagePath)) == null) {
            return null;
        }
        return pathConfig.getWindow().navigationStyle();
    }
}
