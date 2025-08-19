package com.bytedance.bdp.app.miniapp.business.apipermission.contextservice;

import X.C0IYM;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.IBackPress;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.exit.AppBrandExitManager;
import com.tt.miniapp.guide.ReenterGuideHelper;
import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ApiPermissionManager extends ContextService<BdpAppContext> implements IBackPress {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public Set<String> getApiBlackList() {
        return C0IYM.LIZ(getAppContext());
    }

    public Set<String> getApiWhiteList() {
        return C0IYM.LIZIZ(getAppContext());
    }

    public Set<String> getHostMethodWhiteList() {
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
        if (metaInfo == null) {
            Set<String> setEmptySet = Collections.emptySet();
            Intrinsics.checkNotNullExpressionValue(setEmptySet, "emptySet()");
            return setEmptySet;
        }
        return metaInfo.hostMethodWhiteList();
    }

    public ApiPermissionManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public boolean canUseHostMethod(String str) {
        return getHostMethodWhiteList().contains(str);
    }

    public boolean isApiInBlockList(String str) {
        if (getApiBlackList().contains(str)) {
            BdpAppContext appContext = getAppContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept event:");
            sb.append(str);
            InnerEventHelper.mpTechnologyMsg(appContext, StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasWhiteListApiPermission(java.lang.String r5) {
        /*
            r4 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L12
            r5.getClass()
            int r0 = r5.hashCode()
            switch(r0) {
                case -1317783337: goto L35;
                case 1548701269: goto L27;
                case 2050035697: goto L1e;
                default: goto L12;
            }
        L12:
            r1 = r5
        L13:
            java.util.Set r0 = r4.getApiWhiteList()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L42
            return r2
        L1e:
            java.lang.String r0 = "cancelDxppAd"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L30
            goto L12
        L27:
            java.lang.String r0 = "createDxppTask"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L30
            goto L12
        L30:
            java.lang.String r1 = LIZ(r5, r2)
            goto L13
        L35:
            java.lang.String r0 = "dxppAd"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L12
            java.lang.String r1 = LIZ(r5, r3)
            goto L13
        L42:
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = r4.getAppContext()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "intercept event:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.tt.miniapp.event.InnerEventHelper.mpTechnologyMsg(r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager.hasWhiteListApiPermission(java.lang.String):boolean");
    }

    public static String LIZ(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "Dxpp";
        } else {
            str2 = "dxpp";
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf < 0) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, iIndexOf + 1));
        sb.append("ownloadA");
        sb.append(str.substring(iIndexOf + 2));
        return StringBuilderCache.release(sb);
    }

    @Override // com.tt.frontendapiinterface.IBackPress
    public boolean onBackPressed(final int i, final ExitReason exitReason, final String str) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
            if (getAppContext() instanceof MiniAppContext) {
                ((AppBrandExitManager) getAppContext().getService(AppBrandExitManager.class)).onBeforeExit(i, new Runnable() { // from class: X.0J0u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!((ReenterGuideHelper) this.d.getAppContext().getService(ReenterGuideHelper.class)).onBackPressed(i, exitReason, str)) {
                            ((LaunchScheduler) this.d.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, exitReason, str);
                        }
                    }
                });
                return true;
            }
            return true;
        }
        return false;
    }
}
