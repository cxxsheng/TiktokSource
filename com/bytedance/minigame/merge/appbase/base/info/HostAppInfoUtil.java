package com.bytedance.minigame.merge.appbase.base.info;

import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.hostapp.BdpHostAppInfoService;
import com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;

/* loaded from: classes4.dex */
public final class HostAppInfoUtil {
    public static HostAppInfoUtil sInstance;

    public String getAppId() {
        return getHostInfo().getAppId();
    }

    public String getAppName() {
        return getHostInfo().getAppName();
    }

    public String getBdpSDKVersion() {
        return BdpManager.getInst().getSDKInfo().getBdpSDKVersion();
    }

    public int getBdpSDKVersionCode() {
        return BdpManager.getInst().getSDKInfo().getBdpSDKVersionCode();
    }

    public String getChannel() {
        return getHostInfo().getChannel();
    }

    public String getDevicePlatform() {
        return getHostInfo().getDevicePlatform();
    }

    public String getFeedbackKey() {
        return getHostInfo().getFeedbackKey();
    }

    public String getFileProvider() {
        return getHostInfo().getFileProvider();
    }

    public String getHostAbi() {
        return getHostInfo().getHostAbi();
    }

    public String getOsVersion() {
        return getHostInfo().getOsVersion();
    }

    public String getPluginVersion() {
        return getHostInfo().getPluginVersion();
    }

    public String getShortcutClassName() {
        return getHostInfo().getShortcutClassName();
    }

    public String getUaName() {
        return getHostInfo().getUaName();
    }

    public String getUpdateVersionCode() {
        return getHostInfo().getUpdateVersionCode();
    }

    public String getVersionCode() {
        return getHostInfo().getVersionCode();
    }

    public String getVersionName() {
        return getHostInfo().getVersionName();
    }

    public boolean isToutiao() {
        return "13".equals(getAppId());
    }

    public boolean isToutiaoLite() {
        return "35".equals(getAppId());
    }

    public static Context getHostActivity() {
        return ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostActivity();
    }

    public static Application getHostApplication() {
        return ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
    }

    public static BdpHostInfo getHostInfo() {
        return ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo();
    }

    public static HostAppInfoUtil getInstance() {
        if (sInstance == null) {
            synchronized (HostAppInfoUtil.class) {
                if (sInstance == null) {
                    sInstance = new HostAppInfoUtil();
                }
            }
        }
        return sInstance;
    }

    public String getDeviceId() {
        return ((AMglInvCallerService) BdpManager.getInst().getService(AMglInvCallerService.class)).getDeviceId();
    }

    public String getInstallId() {
        return ((AMglInvCallerService) BdpManager.getInst().getService(AMglInvCallerService.class)).getInstallId();
    }

    public boolean isDyBasedApp() {
        return ((BdpHostAppInfoService) BdpManager.getInst().getService(BdpHostAppInfoService.class)).isDyBasedApp();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getHostAbiBit() {
        /*
            r3 = this;
            java.lang.String r0 = r3.getHostAbi()
            r2 = 32
            if (r0 != 0) goto L9
            return r2
        L9:
            java.lang.String r1 = r0.trim()
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toLowerCase(r0)
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1073971299: goto L4d;
                case -806050265: goto L43;
                case 117110: goto L30;
                case 3351711: goto L27;
                case 145444210: goto L1e;
                case 1431565292: goto L3a;
                default: goto L1d;
            }
        L1d:
            return r2
        L1e:
            java.lang.String r0 = "armeabi-v7a"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1d
            return r2
        L27:
            java.lang.String r0 = "mips"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1d
            return r2
        L30:
            java.lang.String r0 = "x86"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1d
            return r2
        L3a:
            java.lang.String r0 = "arm64-v8a"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L56
            return r2
        L43:
            java.lang.String r0 = "x86_64"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L56
            return r2
        L4d:
            java.lang.String r0 = "mips64"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L56
            return r2
        L56:
            r2 = 64
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil.getHostAbiBit():int");
    }

    public boolean getHostBoolean(int i, boolean z) {
        String hostString = getHostString(i, null);
        if ("true".equals(hostString)) {
            return true;
        }
        if ("false".equals(hostString)) {
            return false;
        }
        return z;
    }

    public String getHostString(int i, String str) {
        SparseArray<String> sparseArrayExtraInfo = getHostInfo().extraInfo();
        if (sparseArrayExtraInfo != null) {
            return sparseArrayExtraInfo.get(i, str);
        }
        return str;
    }
}
