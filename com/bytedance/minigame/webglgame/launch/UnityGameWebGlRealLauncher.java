package com.bytedance.minigame.webglgame.launch;

import X.C489900J2z;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.webglgame.debug.StarkDebugUtil;
import com.bytedance.minigame.webglgame.event.StarkWebGLEvent;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.container.LaunchData;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGameWebGlRealLauncher extends UnityGameWebGLLauncher {
    public final BdpAppContext appContext;
    public final AbsentValue<Boolean> bindAbility;
    public final MiniAppFileDao fileDao;
    public final LaunchData launchData;
    public UnityGameWebGLLauncher.StarkWebGLLauncherListener launchListener;
    public final String tag;

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher
    public void onPkgLoadBegin() {
        ((GameTimeline) this.appContext.getService(GameTimeline.class)).pkgLoadBeginForUnity();
    }

    public final void setLaunchListener(UnityGameWebGLLauncher.StarkWebGLLauncherListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.launchListener = listener;
        this.bindAbility.setValueIfAbsent(Boolean.TRUE);
    }

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher
    public Chain<ErrorCodeEvent> launchWebGL(MiniGameLaunchViewService miniGameLaunchViewService, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Chain<ErrorCodeEvent> chainLaunchWebGL = super.launchWebGL(miniGameLaunchViewService, result);
        chainLaunchWebGL.trace("launchWebGLReal...");
        chainLaunchWebGL.runOnMain();
        return chainLaunchWebGL.map(new ALambdaS587S0200000_11(this, (UnityGameWebGlRealLauncher) result, (Map<String, Object>) 149)).waitIfAbsent(this.bindAbility).map(new ALambdaS587S0200000_11(this, (UnityGameWebGlRealLauncher) result, (Map<String, Object>) 150));
    }

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher
    public void onError(String errMsg, LaunchSchedulerListener.UCResult errCode) {
        String str;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        super.onError(errMsg, errCode);
        UnityWebGLErrorEvent.Companion companion = UnityWebGLErrorEvent.Companion;
        String str2 = "";
        setErrorMessage(companion.getErrorMsg(errCode), "");
        StarkWebGLEvent.INSTANCE.reportLoadFailedEvent(this.appContext, "", errMsg);
        LaunchData launchData = this.launchData;
        if (launchData != null && (str = launchData.routeId) != null) {
            str2 = str;
        }
        ((GameTimeline) this.appContext.getService(GameTimeline.class)).loadFailed(str2, LoadFailedType.MiniGameInitError.INSTANCE, errMsg, companion.getErrorMsg(errCode).getValue());
        C489900J2z.LIZ().LJIJ();
        if (StarkDebugUtil.INSTANCE.isDebugMode(getWebGLModel())) {
            BdpPool.runOnMain(new ALambdaS187S1100000_11(this, errMsg, 8));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameWebGlRealLauncher(BdpAppContext appContext, MiniAppFileDao fileDao, LaunchData launchData) {
        super(appContext.getApplicationContext(), fileDao, false);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.appContext = appContext;
        this.fileDao = fileDao;
        this.launchData = launchData;
        this.bindAbility = new AbsentValue<>();
        this.tag = "UnityGameWebGlRealLauncher";
    }
}
