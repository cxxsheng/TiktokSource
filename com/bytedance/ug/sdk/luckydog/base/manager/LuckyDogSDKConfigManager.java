package com.bytedance.ug.sdk.luckydog.base.manager;

import X.C1146870fqE;
import android.app.Application;
import android.content.Context;
import com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogContainerConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogSecConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeSensorConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyADConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyAuthConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyCatAppDownloadConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogAppendSchemaParamsConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogLynxInjectDataConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyPermissionConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyQrScanConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyUIConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi;
import com.bytedance.ug.sdk.luckydog.debug.api.manager.DependManager;

/* loaded from: classes19.dex */
public class LuckyDogSDKConfigManager {
    public ILuckyDogDialogConfig LIZ;
    public ILuckyDogShakeConfig LIZIZ;
    public ILuckyDogShakeSensorConfig LIZJ;
    public ILuckyDogAdapterCatConfig LIZLLL;
    public ILuckyADConfig LJ;
    public ILuckyAuthConfig LJFF;
    public ILuckyPermissionConfig LJI;
    public ILuckyUIConfig LJII;
    public ILuckyDogContainerConfig LJIIIIZZ;
    public ILuckyCatAppDownloadConfig LJIIIZ;
    public ILuckyDogLynxInjectDataConfig LJIIJ;
    public ILuckyDogAppendSchemaParamsConfig LJIIJJI;
    public ILuckyQrScanConfig LJIIL;
    public ILuckyDogSecConfig LJIILIIL;
    public ILuckyDogDebugConfig LJIILJJIL;

    public LuckyDogSDKConfigManager() {
    }

    public static Context LIZIZ() {
        return LuckyDogApiConfigManager.INSTANCE.getAppContext();
    }

    public /* synthetic */ LuckyDogSDKConfigManager(int i) {
        this();
    }

    public static void LIZ(Runnable runnable) {
        LuckyDogApiConfigManager.INSTANCE.execute(runnable);
    }

    public final void LIZJ(Application application, LuckyDogConfig luckyDogConfig) {
        ILuckyDogSDKDebugApi luckyDogDebugImpl;
        if (luckyDogConfig != null) {
            this.LIZ = luckyDogConfig.getDialogConfig();
            this.LIZIZ = luckyDogConfig.getShakeConfig();
            this.LIZJ = luckyDogConfig.getShakeSensorConfig();
            this.LIZLLL = luckyDogConfig.getAdapterCatConfig();
            this.LJIIIIZZ = luckyDogConfig.getContainerConfig();
            this.LJIIIZ = luckyDogConfig.getLuckyCatAppDownloadConfig();
            this.LJ = luckyDogConfig.getADConfig();
            this.LJFF = luckyDogConfig.getAuthConfig();
            this.LJI = luckyDogConfig.getPermissionConfig();
            this.LJII = luckyDogConfig.getUIConfig();
            this.LJIIJ = luckyDogConfig.getLuckyDogLynxInjectDataConfig();
            this.LJIIL = luckyDogConfig.getLuckyQrScanConfig();
            this.LJIILJJIL = luckyDogConfig.getDebugConfig();
            this.LJIILIIL = luckyDogConfig.getILuckyDogSecConfig();
            this.LJIIJJI = luckyDogConfig.getLuckyDogAppendSchemaParamsConfig();
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            if (luckyDogApiConfigManager.isDebug()) {
                C1146870fqE.LIZ.getClass();
                if (luckyDogApiConfigManager.isDebug() && (luckyDogDebugImpl = DependManager.getLuckyDogDebugImpl()) != null) {
                    luckyDogDebugImpl.init(application);
                }
            }
        }
    }
}
