package com.tt.miniapp.window.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.tt.miniapp.window.BdpWindowSizeUpdateAdaptManager;
import com.tt.miniapp.window.utils.BdpLargeScreenConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BdpWindowSizeUpdateServiceImpl implements BdpWindowSizeUpdateService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService
    public JSONObject getBdpPadConfig() {
        return BdpLargeScreenConfig.INSTANCE.getLargeScreenConfig();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService
    public void removeWindowSizeChangeListener(Observer<BdpWindowSizeUpdate> observer) {
        BdpWindowSizeUpdateAdaptManager.INSTANCE.removeWindowSizeChangeListener(observer);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService
    public String getMpId(Object appContext) {
        String str;
        BdpAppContext appContextByUniqueId;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!(appContext instanceof BdpAppContext) || (appContextByUniqueId = (BdpAppContext) appContext) == null) {
            if (appContext instanceof String) {
                str = (String) appContext;
            } else {
                str = null;
            }
            appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str);
            if (appContextByUniqueId == null) {
                return null;
            }
        }
        IAppInfo appInfo = appContextByUniqueId.getAppInfo();
        if (appInfo == null) {
            return null;
        }
        return appInfo.getAppId();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService
    public int getScreenAvailableWidth(Object appContext) {
        BdpAppContext bdpAppContext;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Context hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if ((appContext instanceof BdpAppContext) && (bdpAppContext = (BdpAppContext) appContext) != null) {
            Context currentActivity = bdpAppContext.getCurrentActivity();
            if (currentActivity != null) {
                hostApplication = currentActivity;
            }
            Boolean boolIsResizeable = isResizeable(bdpAppContext);
            if (boolIsResizeable != null) {
                zBooleanValue = boolIsResizeable.booleanValue();
            } else {
                zBooleanValue = false;
            }
            return WindowAdapterUtil.getScreenAvailableWidthByResizeable(hostApplication, zBooleanValue);
        }
        return DevicesUtil.getScreenWidth(hostApplication);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r2
      0x001b: PHI (r2v1 com.bytedance.bdp.appbase.context.BdpAppContext) = (r2v0 com.bytedance.bdp.appbase.context.BdpAppContext), (r2v3 com.bytedance.bdp.appbase.context.BdpAppContext) binds: [B:10:0x0019, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean isResizeable(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6 instanceof com.bytedance.bdp.appbase.context.BdpAppContext
            r3 = 0
            if (r0 == 0) goto Lf
            r2 = r6
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = (com.bytedance.bdp.appbase.context.BdpAppContext) r2
            if (r2 != 0) goto L1b
        Lf:
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L7f
            java.lang.String r6 = (java.lang.String) r6
        L15:
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = com.bytedance.bdp.app.miniapp.core.AppContextManager.getAppContextByUniqueId(r6)
            if (r2 == 0) goto L3b
        L1b:
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r2.getAppInfo()
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r1 = r0.getMetaInfo()
            boolean r0 = r1 instanceof com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo
            if (r0 == 0) goto L7d
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r1 = (com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo) r1
        L29:
            r4 = 0
            if (r1 == 0) goto L3c
            kotlin.Lazy r0 = r1.LJIJI
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L3c
        L3b:
            return r3
        L3c:
            java.lang.Class<com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService> r0 = com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r2.getService(r0)
            com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService r0 = (com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService) r0
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r0.getMiniAppLaunchConfig()
            boolean r0 = r0.isFloatStyleAndSecondPageJumpFullScreen()
            if (r0 != 0) goto L3b
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r2.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r1 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r1
            java.lang.String r0 = ""
            com.bytedance.bdp.appbase.chain.Chain r3 = r1.loadAppConfig(r0)
            com.tt.miniapp.window.utils.BdpLargeScreenConfig r0 = com.tt.miniapp.window.utils.BdpLargeScreenConfig.INSTANCE
            long r1 = r0.getLargeScreenResizableTimeOut()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.Object r0 = r3.getOrNull(r1, r0)
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r0 = (com.bytedance.bdp.app.miniapp.pkg.config.AppConfig) r0
            if (r0 == 0) goto L78
            kotlin.Lazy r0 = r0.LJIJJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
        L78:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            return r3
        L7d:
            r1 = r3
            goto L29
        L7f:
            r6 = r3
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.window.service.BdpWindowSizeUpdateServiceImpl.isResizeable(java.lang.Object):java.lang.Boolean");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService
    public Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(View view, Activity activity, int i, boolean z, final OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return BdpWindowSizeUpdateAdaptManager.INSTANCE.addWindowSizeChangeListener(view, activity, i, z, new OnWindowSizeChangeListener() { // from class: com.tt.miniapp.window.service.BdpWindowSizeUpdateServiceImpl.addWindowSizeChangeListener.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener
            public void onChange(BdpWindowSizeUpdate windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                listener.onChange(windowSizeUpdate);
            }
        });
    }
}
