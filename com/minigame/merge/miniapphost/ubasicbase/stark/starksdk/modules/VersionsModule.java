package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C481240InH;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;

/* loaded from: classes4.dex */
public class VersionsModule implements IBridgeModule {
    public final Context LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public int LJ;
    public int LJFF;
    public final BdpAppContext LJI;

    @UNBridgeMethod(sync = true)
    public String getAndroidSDKVersion() {
        return "6.12.0";
    }

    public String getUnitySDKVersion() {
        return this.LIZJ;
    }

    public int getUnitySDKVersionMajor() {
        return this.LJ;
    }

    public int getUnitySDKVersionMinor() {
        return this.LJFF;
    }

    public String getUnityVersion() {
        return this.LIZLLL;
    }

    @UNBridgeMethod(sync = true)
    public String getGamePublishVersion() {
        String version = this.LJI.getAppInfo().getVersion();
        if (!TextUtils.equals(version, "")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGamePublishVersion ");
            sb.append(version);
            BdpLogger.d("VersionsModule", StringBuilderCache.release(sb));
            return version;
        }
        BdpLogger.e("VersionsModule", "getGameVersion failed");
        return "UnPublished";
    }

    @UNBridgeMethod(sync = true)
    public String getGameVersion() {
        if (this.LIZ != null) {
            if (!this.LIZIZ.isEmpty()) {
                return this.LIZIZ;
            }
            PackageInfo packageInfoLIZ = C481240InH.LIZ(this.LIZ.getPackageCodePath());
            if (packageInfoLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGameVersion ");
                sb.append(packageInfoLIZ.versionName);
                BdpLogger.d("VersionsModule", StringBuilderCache.release(sb));
                String str = packageInfoLIZ.versionName;
                this.LIZIZ = str;
                return str;
            }
        }
        BdpLogger.e("VersionsModule", "getGameVersion failed");
        return "";
    }

    public VersionsModule(Context context, BdpAppContext bdpAppContext) {
        this.LJI = bdpAppContext;
        this.LIZ = context;
    }

    public void setUnityVersions(@UNBridgeParam("unitySDKVersion") String str, @UNBridgeParam("unityVersion") String str2) throws NumberFormatException {
        this.LIZJ = str;
        this.LIZLLL = str2;
        if (str != null) {
            try {
                String[] strArrSplit = str.split("\\.");
                if (strArrSplit.length < 2) {
                    BdpLogger.e("VersionsModule", "invalid unitySDKVersion");
                    return;
                }
                int i = Integer.parseInt(strArrSplit[0]);
                int i2 = Integer.parseInt(strArrSplit[1]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnitySDKVersion major: ");
                sb.append(i);
                sb.append(", minor: ");
                sb.append(i2);
                BdpLogger.i("VersionsModule", StringBuilderCache.release(sb));
                this.LJ = i;
                this.LJFF = i2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.ver11", "pauni1sdkve", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("VersionsModule", e);
            }
        }
    }
}
