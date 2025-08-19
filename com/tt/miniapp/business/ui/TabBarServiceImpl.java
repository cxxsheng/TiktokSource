package com.tt.miniapp.business.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.service.protocol.ui.TabBarService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.thread.ThreadUtil;

/* loaded from: classes4.dex */
public class TabBarServiceImpl extends TabBarService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public TabBarServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TabBarService
    public void setTabBarRedDotVisibility(final int i, final boolean z, final ResultCallback resultCallback) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TabBarServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandHomePageViewWindow appbrandHomePage = ((MiniAppViewService) TabBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
                if (!appbrandHomePage.isTabMode()) {
                    resultCallback.onFailed(2, "The current app does not contain a tabbar");
                    return;
                }
                String tabBarRedDotVisibility = appbrandHomePage.setTabBarRedDotVisibility(i, z);
                if (TextUtils.isEmpty(tabBarRedDotVisibility)) {
                    resultCallback.onSucceed();
                    return;
                }
                if ("tabbar item not found".equals(tabBarRedDotVisibility)) {
                    resultCallback.onFailed(2, "tabbar item not found");
                    return;
                }
                ResultCallback resultCallback2 = resultCallback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't set tab bar item red dot visibility, cause: ");
                sb.append(tabBarRedDotVisibility);
                resultCallback2.onFailed(1, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TabBarService
    public void setTabBarVisibility(final boolean z, final boolean z2, final ResultCallback resultCallback) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TabBarServiceImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                AppbrandHomePageViewWindow appbrandHomePage = ((MiniAppViewService) TabBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
                if (!appbrandHomePage.isTabMode()) {
                    if (((LineUpService) TabBarServiceImpl.this.getAppContext().getService(LineUpService.class)).isLaunchLiningUp()) {
                        appbrandHomePage.setNeedHideTabBarForLineUp();
                    }
                    resultCallback.onFailed(2, "The current app does not contain a tabbar");
                    return;
                }
                String tabBarVisibility = appbrandHomePage.setTabBarVisibility(z, z2);
                if (TextUtils.isEmpty(tabBarVisibility)) {
                    resultCallback.onSucceed();
                    return;
                }
                ResultCallback resultCallback2 = resultCallback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't set tab bar visibility, cause: ");
                sb.append(tabBarVisibility);
                resultCallback2.onFailed(1, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TabBarService
    public void setTabBarBadge(final boolean z, final int i, final String str, final ResultCallback resultCallback) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TabBarServiceImpl.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandHomePageViewWindow appbrandHomePage = ((MiniAppViewService) TabBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
                if (!appbrandHomePage.isTabMode()) {
                    resultCallback.onFailed(2, "The current app does not contain a tabbar");
                    return;
                }
                String tabBadge = appbrandHomePage.setTabBadge(z, i, str);
                if (TextUtils.isEmpty(tabBadge)) {
                    resultCallback.onSucceed();
                    return;
                }
                if ("tabbar item not found".equals(tabBadge)) {
                    resultCallback.onFailed(2, "tabbar item not found");
                    return;
                }
                ResultCallback resultCallback2 = resultCallback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't set tab bar badge, cause: ");
                sb.append(tabBadge);
                resultCallback2.onFailed(1, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TabBarService
    public void setTabBarItem(final int i, final String str, final String str2, final String str3, final ResultCallback resultCallback) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TabBarServiceImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandHomePageViewWindow appbrandHomePage = ((MiniAppViewService) TabBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
                if (!appbrandHomePage.isTabMode()) {
                    resultCallback.onFailed(2, "The current app does not contain a tabbar");
                    return;
                }
                String tabItem = appbrandHomePage.setTabItem(i, str, str2, str3);
                if (TextUtils.isEmpty(tabItem)) {
                    resultCallback.onSucceed();
                } else {
                    resultCallback.onFailed(2, tabItem);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ui.TabBarService
    public void setTabBarStyle(final String str, final String str2, final String str3, final String str4, final ResultCallback resultCallback) {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.ui.TabBarServiceImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandHomePageViewWindow appbrandHomePage = ((MiniAppViewService) TabBarServiceImpl.this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
                if (!appbrandHomePage.isTabMode()) {
                    resultCallback.onFailed(2, "The current app does not contain a tabbar");
                    return;
                }
                String tabBarStyle = appbrandHomePage.setTabBarStyle(str, str2, str3, str4);
                if (TextUtils.isEmpty(tabBarStyle)) {
                    resultCallback.onSucceed();
                    return;
                }
                ResultCallback resultCallback2 = resultCallback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't set tab bar style, cause: ");
                sb.append(tabBarStyle);
                resultCallback2.onFailed(1, StringBuilderCache.release(sb));
            }
        });
    }
}
