package com.bytedance.bdp.appbase.base.info;

import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpAppInfoUtil {
    public static BdpAppInfoUtil LIZ;
    public static int LIZIZ;

    public String getBdpSDKVersion() {
        return BdpManager.getInst().getSDKInfo().getBdpSDKVersion();
    }

    public int getBdpSDKVersionCode() {
        return BdpManager.getInst().getSDKInfo().getBdpSDKVersionCode();
    }

    public static BdpAppInfoUtil getInstance() {
        if (LIZ == null) {
            synchronized (BdpAppKVUtil.class) {
                if (LIZ == null) {
                    LIZ = new BdpAppInfoUtil();
                }
            }
        }
        return LIZ;
    }

    public static boolean is32Bits() {
        if (LIZIZ == 0) {
            LIZIZ = getInstance().getHostAbiBit();
        }
        if (LIZIZ == 32) {
            return true;
        }
        return false;
    }

    public String getAppId() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
    }

    public String getAppName() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppName();
    }

    public String getChannel() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getChannel();
    }

    public String getDevicePlatform() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDevicePlatform();
    }

    public String getFeedbackKey() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getFeedbackKey();
    }

    public String getFileProvider() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getFileProvider();
    }

    public String getHostAbi() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getHostAbi();
    }

    public String getInstallId() {
        return ((BdpAppInfoService) BdpManager.getInst().getService(BdpAppInfoService.class)).getInstallId();
    }

    public String getOsVersion() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getOsVersion();
    }

    public String getPluginVersion() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion();
    }

    public String getShortcutClassName() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getShortcutClassName();
    }

    public String getUaName() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getUaName();
    }

    public String getUpdateVersionCode() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getUpdateVersionCode();
    }

    public String getVersionCode() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getVersionCode();
    }

    public String getVersionName() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getVersionName();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[RETURN] */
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
            java.lang.String r0 = r0.trim()
            java.lang.String r1 = r0.toLowerCase()
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1073971299: goto L4b;
                case -806050265: goto L41;
                case 117110: goto L2e;
                case 3351711: goto L25;
                case 145444210: goto L1c;
                case 1431565292: goto L38;
                default: goto L1b;
            }
        L1b:
            return r2
        L1c:
            java.lang.String r0 = "armeabi-v7a"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1b
            return r2
        L25:
            java.lang.String r0 = "mips"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1b
            return r2
        L2e:
            java.lang.String r0 = "x86"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1b
            return r2
        L38:
            java.lang.String r0 = "arm64-v8a"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L54
            return r2
        L41:
            java.lang.String r0 = "x86_64"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L54
            return r2
        L4b:
            java.lang.String r0 = "mips64"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L54
            return r2
        L54:
            r2 = 64
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil.getHostAbiBit():int");
    }

    public String getDeviceId(String str) {
        BdpAppInfoService bdpAppInfoService = (BdpAppInfoService) BdpManager.getInst().getService(BdpAppInfoService.class);
        String deviceId = bdpAppInfoService.getDeviceId(str);
        if (deviceId == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpAppInfoService impl: ");
            sb.append(bdpAppInfoService.getClass().getSimpleName());
            BdpLogger.w("BdpAppInfoUtil", StringBuilderCache.release(sb));
        }
        return deviceId;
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
        SparseArray<String> sparseArrayExtraInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().extraInfo();
        if (sparseArrayExtraInfo != null) {
            return sparseArrayExtraInfo.get(i, str);
        }
        return str;
    }
}
