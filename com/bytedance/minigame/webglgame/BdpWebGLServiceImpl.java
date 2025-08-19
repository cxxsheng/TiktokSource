package com.bytedance.minigame.webglgame;

import X.C472260IXd;
import X.C473470Iak;
import X.C480980Imr;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpWebGLServiceImpl implements IBdpWebGLService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getLibraryDir() {
        StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
        Context applicationContext = HostAppInfoUtil.getHostApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getHostApplication().applicationContext");
        starkWebGLPaths.init(applicationContext);
        return starkWebGLPaths.getLibraryDir();
    }

    private final String getLatestVersionCode(String str, String str2) {
        return C472260IXd.LIZIZ(str, str2);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getCacheDir(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        initWebGLPath(appId, versionType, getLatestVersionCode(appId, versionType));
        return StarkWebGLPaths.INSTANCE.getCacheRootDir(appId);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getExternalFileDir(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        initWebGLPath(appId, versionType, getLatestVersionCode(appId, versionType));
        return StarkWebGLPaths.INSTANCE.getExeternalFilesDir(appId);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getFilesDir(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        initWebGLPath(appId, versionType, getLatestVersionCode(appId, versionType));
        return StarkWebGLPaths.INSTANCE.getDataRootDir(appId);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getTempDir(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        initWebGLPath(appId, versionType, getLatestVersionCode(appId, versionType));
        return StarkWebGLPaths.INSTANCE.getTempDir(appId);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getUserDir(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        initWebGLPath(appId, versionType, getLatestVersionCode(appId, versionType));
        return StarkWebGLPaths.INSTANCE.getUserDir(appId);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getWebGLAppIdDir(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return StarkWebGLPaths.INSTANCE.getAppIdRoot(appId, versionType);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public String getPackageDir(String appId, String versionType, String version) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        initWebGLPath(appId, versionType, version);
        return StarkWebGLPaths.INSTANCE.getPackageDir(appId, versionType, version);
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService
    public void initWebGLPath(String appId, String versionType, String version) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C473470Iak.LIZ()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getApplicationContext().filesDir.absolutePath");
        String strLIZIZ = C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL", appId, versionType);
        StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
        if (starkWebGLPaths.getDataRootDir(appId).length() == 0 && new File(strLIZIZ).exists()) {
            Context applicationContext = HostAppInfoUtil.getHostApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getHostApplication().applicationContext");
            starkWebGLPaths.init(applicationContext, appId, versionType, version, null, false);
        }
    }
}
