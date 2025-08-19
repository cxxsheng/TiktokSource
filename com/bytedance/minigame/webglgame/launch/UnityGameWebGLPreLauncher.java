package com.bytedance.minigame.webglgame.launch;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGameWebGLPreLauncher extends UnityGameWebGLLauncher {
    public static final Companion Companion = new Companion();
    public final Function0<Unit> onUpdateFailed;
    public final Function0<Unit> onUpdateSuccess;

    @JvmStatic
    public static final Chain<Unit> preload(Context context, MiniAppFileDao miniAppFileDao, Function0<Unit> function0, Function0<Unit> function02) {
        return Companion.preload(context, miniAppFileDao, function0, function02);
    }

    public final Function0<Unit> getOnUpdateFailed() {
        return this.onUpdateFailed;
    }

    public final Function0<Unit> getOnUpdateSuccess() {
        return this.onUpdateSuccess;
    }

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher
    public Chain<ErrorCodeEvent> launchWebGL(MiniGameLaunchViewService miniGameLaunchViewService, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return super.launchWebGL(miniGameLaunchViewService, result).map(new ALambdaS948S0100000_11(this, 318));
    }

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher
    public void onError(String errMsg, LaunchSchedulerListener.UCResult errCode) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Function0<Unit> function0 = this.onUpdateFailed;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final class Companion {
        @JvmStatic
        public final Chain<Unit> preload(Context context, MiniAppFileDao miniAppFileDao, Function0<Unit> function0, Function0<Unit> function02) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(miniAppFileDao, "miniAppFileDao");
            return new UnityGameWebGLPreLauncher(context, miniAppFileDao, function0, function02).getLaunchChain();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameWebGLPreLauncher(Context context, MiniAppFileDao miniAppFileDao, Function0<Unit> function0, Function0<Unit> function02) {
        super(context, miniAppFileDao, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniAppFileDao, "miniAppFileDao");
        this.onUpdateSuccess = function0;
        this.onUpdateFailed = function02;
        setPreloadPkg(true);
    }
}
