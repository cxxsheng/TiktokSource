package com.bytedance.ttcjpaysdk.code.skm.api;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.PluginReadyInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJSkm {
    public static final CJSkm INSTANCE = new CJSkm();
    public static final ALogService LIZ;
    public static final CJHostService LIZIZ;
    public static final PluginReadyInfo LIZJ;

    public final void init() {
    }

    public static CJSkmService LIZ() {
        return (CJSkmService) CJServiceManager.INSTANCE.getServiceNonNull(CJSkmService.class);
    }

    public static boolean LIZIZ() {
        boolean z;
        IHostEnvController envController = LIZIZ.getEnvController();
        if (envController != null && envController.getPluginInfo() != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPluginReady: ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
        return z;
    }

    static {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        ALogService aLogService = (ALogService) cJServiceManager.getServiceNonNull(ALogService.class);
        LIZ = aLogService;
        CJHostService cJHostService = (CJHostService) cJServiceManager.getServiceNonNull(CJHostService.class);
        LIZIZ = cJHostService;
        LIZJ = new PluginReadyInfo();
        aLogService.i("CJSkmApi", "init: ensurePluginReady");
        aLogService.i("CJSkmApi", "ensurePluginReady exec");
        IHostEnvController envController = cJHostService.getEnvController();
        if (envController != null) {
            envController.ensureCJPluginEnvReady("CJSkmAPI", new CJCallback<PluginState>() { // from class: com.bytedance.ttcjpaysdk.code.skm.api.CJSkm$ensurePluginReady$1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    CJSkm cJSkm = CJSkm.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ensurePluginReady: ");
                    sb.append(result);
                    String strRelease = StringBuilderCache.release(sb);
                    cJSkm.getClass();
                    CJSkm.LIZJ(strRelease);
                    if (result.isSuccess()) {
                        CJSkm.LIZ().afterPluginInstalled(CJSkm.LIZJ);
                    }
                }
            });
        }
    }

    public static void LIZJ(String str) {
        LIZ.i("CJSkmApi", str);
    }
}
