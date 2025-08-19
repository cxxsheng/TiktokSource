package kotlin.jvm.internal;

import X.C497060JUn;
import X.C497070JUo;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.BdpUnityGameSdkServiceImpl;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.unisus.uniservice.settings.UnisusSettings;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.settings.unisus.UnisusSettingsProviderImpl;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS187S0400000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS187S0400000_11 aLambdaS187S0400000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th == null) {
            ((TMGRuntime) aLambdaS187S0400000_11.l2).LJJIIJZLJL = true;
            ((BdpUnityGameSdkServiceImpl) aLambdaS187S0400000_11.l3).mUnityPreloadedJsRuntime = (JsRuntime) aLambdaS187S0400000_11.l1;
            BdpLogger.d(BdpUnityGameSdkServiceImpl.TAG, "mgl--- game.js end");
            ((Function0) aLambdaS187S0400000_11.l0).invoke();
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS187S0400000_11 aLambdaS187S0400000_11, Object obj, Object obj2, Object obj3) throws IOException {
        File toFile = (File) obj;
        Bitmap bitmap = (Bitmap) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(toFile, "toFile");
        C497070JUo c497070JUo = (C497070JUo) aLambdaS187S0400000_11.l1;
        PathService pathService = (PathService) aLambdaS187S0400000_11.l2;
        String canonicalPath = toFile.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "toFile.canonicalPath");
        c497070JUo.LIZ.put("tempFilePath", pathService.toSchemePath(canonicalPath));
        c497070JUo.LIZ.put("size", Long.valueOf(toFile.length()));
        if (bitmap != null) {
            C497070JUo c497070JUo2 = (C497070JUo) aLambdaS187S0400000_11.l1;
            c497070JUo2.LIZ.put("width", Integer.valueOf(bitmap.getWidth()));
            c497070JUo2.LIZ.put("height", Integer.valueOf(bitmap.getHeight()));
        }
        C497070JUo c497070JUo3 = (C497070JUo) aLambdaS187S0400000_11.l1;
        c497070JUo3.LIZ.put("duration", Integer.valueOf(iIntValue));
        if (iIntValue > ((C497060JUn) aLambdaS187S0400000_11.l3).LIZIZ) {
            ((Ref.BooleanRef) aLambdaS187S0400000_11.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS187S0400000_11 aLambdaS187S0400000_11, Object obj, Object obj2, Object obj3) {
        UnisusSettings unisusSettings;
        Flow certain = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        boolean zBooleanValue = false;
        BdpLogger.i(((UnisusSettingsProviderImpl) aLambdaS187S0400000_11.l3).TAG, "updateSettings result:", bool, " tr:", (Throwable) obj3);
        Function2<? super String, ? super String, Unit> function2 = (Function2) ((Ref.ObjectRef) aLambdaS187S0400000_11.l1).element;
        if (function2 != null && (unisusSettings = (UnisusSettings) ((Ref.ObjectRef) aLambdaS187S0400000_11.l2).element) != null) {
            unisusSettings.unregisterListener(function2);
        }
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS187S0400000_11.l0;
        if (ipcBaseCallback == null) {
            return null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        ipcBaseCallback.onResponse(100, null, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS187S0400000_11 aLambdaS187S0400000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            Function2 function2 = (Function2) aLambdaS187S0400000_11.l1;
            if (th2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load failed ");
                sb.append(th.getMessage());
                th2 = new Throwable(StringBuilderCache.release(sb));
            }
            TimeMeter cpJsEvalTime = (TimeMeter) aLambdaS187S0400000_11.l0;
            Intrinsics.checkNotNullExpressionValue(cpJsEvalTime, "cpJsEvalTime");
            function2.invoke(th2, cpJsEvalTime);
            ((UnityJsEngine) aLambdaS187S0400000_11.l3).showErrorMessage((UnityJsModel) aLambdaS187S0400000_11.l2, th.getMessage(), "load failed");
        } else {
            String appId = ((UnityJsEngine) aLambdaS187S0400000_11.l3).appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(appId);
            if (launchInfoLJIIIIZZ != null) {
                launchInfoLJIIIIZZ.envReady(((UnityJsEngine) aLambdaS187S0400000_11.l3).fileDao.metaInfo.versionCode);
            }
        }
        ((UnityJsEngine) aLambdaS187S0400000_11.l3).loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_BUNDLES_SUCCESS.getProgress());
        return th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS187S0400000_11(Function2 function2, Function2<? super Throwable, ? super TimeMeter, Unit> function22, TimeMeter timeMeter, UnityJsEngine unityJsEngine, UnityJsModel unityJsModel) {
        super(3);
        this.$t = unityJsModel;
        this.l1 = function2;
        this.l0 = function22;
        this.l3 = timeMeter;
        this.l2 = unityJsEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS187S0400000_11(TMGRuntime tMGRuntime, TMGRuntime tMGRuntime2, BdpUnityGameSdkServiceImpl bdpUnityGameSdkServiceImpl, JsRuntime jsRuntime, Function0<Unit> function0) {
        super(3);
        this.$t = function0;
        this.l2 = tMGRuntime;
        this.l3 = tMGRuntime2;
        this.l1 = bdpUnityGameSdkServiceImpl;
        this.l0 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0400000_11(C497070JUo c497070JUo, PathService pathService, C497060JUn c497060JUn, Ref.BooleanRef booleanRef, int i) {
        super(3);
        this.$t = i;
        this.l1 = c497070JUo;
        this.l2 = pathService;
        this.l3 = c497060JUn;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS187S0400000_11(UnisusSettingsProviderImpl unisusSettingsProviderImpl, UnisusSettingsProviderImpl unisusSettingsProviderImpl2, Ref.ObjectRef<Function2<String, String, Unit>> objectRef, IpcBaseCallback<Boolean> ipcBaseCallback, Ref.ObjectRef<UnisusSettings> objectRef2) {
        super(3);
        this.$t = objectRef2;
        this.l3 = unisusSettingsProviderImpl;
        this.l1 = unisusSettingsProviderImpl2;
        this.l0 = objectRef;
        this.l2 = ipcBaseCallback;
    }
}
