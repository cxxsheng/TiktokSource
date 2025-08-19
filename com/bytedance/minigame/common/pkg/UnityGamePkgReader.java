package com.bytedance.minigame.common.pkg;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGlRealLauncher;
import com.tt.miniapp.container.LaunchData;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGamePkgReader {
    public static final UnityGamePkgReader INSTANCE = new UnityGamePkgReader();
    public static WeakReference<UnityNativeAssertManager> assertManager;
    public static WeakReference<UnityGameWebGlRealLauncher> webGLLauncher;

    public final WeakReference<UnityNativeAssertManager> getAssertManager() {
        return assertManager;
    }

    public final WeakReference<UnityGameWebGlRealLauncher> getWebGLLauncher() {
        return webGLLauncher;
    }

    public final void setAssertManager(WeakReference<UnityNativeAssertManager> weakReference) {
        assertManager = weakReference;
    }

    public final void setWebGLLauncher(WeakReference<UnityGameWebGlRealLauncher> weakReference) {
        webGLLauncher = weakReference;
    }

    public final void loadPackage(BdpAppContext appContext, LaunchData launchData, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Chain.Companion.create().map(new ALambdaS948S0100000_11(fileDao, 239)).map(new ALambdaS331S0300000_11(appContext, fileDao, launchData, 97)).start();
    }
}
