package com.bytedance.minigame.nativegame.pipeline;

import X.C472300IXh;
import android.content.Context;
import android.content.pm.FeatureInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.nativegame.download.StarkDownloadProxy;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsStarkPipeline {
    public final String TAG;
    public final C472300IXh gameEngineInfo;
    public final String loadType;
    public StarkPipelineResult schedulerCallback;
    public StarkDownloadProxy starkDownloadProxy;

    private final boolean checkAboveAndroid21() {
        return true;
    }

    public abstract void onDestroy();

    public final C472300IXh getGameEngineInfo() {
        return this.gameEngineInfo;
    }

    public final String getLoadType() {
        return this.loadType;
    }

    public final StarkPipelineResult getSchedulerCallback() {
        return this.schedulerCallback;
    }

    public final StarkDownloadProxy getStarkDownloadProxy() {
        return this.starkDownloadProxy;
    }

    public void startDownloadInService() {
        StarkDownloadProxy starkDownloadProxy = this.starkDownloadProxy;
        if (starkDownloadProxy != null) {
            starkDownloadProxy.startServiceDownload(this.loadType);
        }
    }

    public final void setSchedulerCallback(StarkPipelineResult starkPipelineResult) {
        this.schedulerCallback = starkPipelineResult;
    }

    public final void setStarkDownloadProxy(StarkDownloadProxy starkDownloadProxy) {
        this.starkDownloadProxy = starkDownloadProxy;
    }

    public final boolean checkDeviceReady(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!checkAboveAndroid21()) {
            StarkPipelineResult starkPipelineResult = this.schedulerCallback;
            if (starkPipelineResult != null) {
                starkPipelineResult.dispatchPrepareStartUpAssetsError("Android below 21", LaunchSchedulerListener.UCResult.AndroidOSBelow21);
            }
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        if (!checkOpenGLValid(applicationContext, this.gameEngineInfo)) {
            StarkPipelineResult starkPipelineResult2 = this.schedulerCallback;
            if (starkPipelineResult2 != null) {
                starkPipelineResult2.dispatchPrepareStartUpAssetsError("OpenGL version invalid", LaunchSchedulerListener.UCResult.HardwareNotSupport);
            }
            return false;
        }
        return true;
    }

    public void startPipeline(MiniAppFileDao fileDao, StarkPipelineResult callback) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.schedulerCallback = callback;
    }

    public AbsStarkPipeline(C472300IXh gameEngineInfo, String loadType) {
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.gameEngineInfo = gameEngineInfo;
        this.loadType = loadType;
        this.TAG = "IStarkPipeline";
    }

    private final boolean checkOpenGLValid(Context context, C472300IXh c472300IXh) {
        int i;
        int i2;
        int i3;
        if (c472300IXh.LIZIZ == GameEngine.Unreal4) {
            FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
            if (systemAvailableFeatures != null && systemAvailableFeatures.length > 0) {
                for (FeatureInfo featureInfo : systemAvailableFeatures) {
                    if (featureInfo.name == null) {
                        i = featureInfo.reqGlEsVersion;
                        break;
                    }
                }
                i = 1;
                i2 = ((-65536) & i) >> 16;
                i3 = i & 65535;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Check OpenGL ES=");
                sb.append(i2);
                sb.append('.');
                sb.append(i3);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                if (i2 >= 3) {
                }
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OpenGL ES  ");
                sb2.append(i2);
                sb2.append('.');
                sb2.append(i3);
                sb2.append(" < 3.1, failed to open");
                BdpLogger.e(str2, StringBuilderCache.release(sb2));
                return false;
            }
            i = 1;
            i2 = ((-65536) & i) >> 16;
            i3 = i & 65535;
            String str3 = this.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Check OpenGL ES=");
            sb3.append(i2);
            sb3.append('.');
            sb3.append(i3);
            BdpLogger.i(str3, StringBuilderCache.release(sb3));
            if (i2 >= 3 || (i2 == 3 && i3 == 0)) {
                String str22 = this.TAG;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("OpenGL ES  ");
                sb22.append(i2);
                sb22.append('.');
                sb22.append(i3);
                sb22.append(" < 3.1, failed to open");
                BdpLogger.e(str22, StringBuilderCache.release(sb22));
                return false;
            }
        }
        return true;
    }
}
