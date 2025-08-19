package com.bytedance.caijing.sdk.biz.ccm;

import android.app.Activity;
import android.content.Context;
import com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService;
import com.bytedance.caijing.sdk.biz.ccm.api.CcmEntryInfo;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS0S2000300_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJCcm implements CJCcmApiService {
    public static final CJCcm INSTANCE;

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public final CcmEntryInfo getEntryInfo(String bizScene) {
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        return null;
    }

    public final void init() {
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public final void initInMainProcess() {
        LIZ(AFLambdaS337S0000000_39.get$arr$(209));
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public final void preloadBeforeRouter() {
        LIZ(AFLambdaS337S0000000_39.get$arr$(210));
    }

    static {
        CJCcm cJCcm = new CJCcm();
        INSTANCE = cJCcm;
        cJCcm.LIZ(AFLambdaS337S0000000_39.get$arr$(208));
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public final ICJSideBarListener getSideBarListener() {
        Boolean boolValueOf;
        CJCcmApiService cJCcmApiService;
        IHostEnvController envController;
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        CJHostService cJHostService = (CJHostService) cJServiceManager.getService(CJHostService.class);
        if (cJHostService != null && (envController = cJHostService.getEnvController()) != null) {
            boolValueOf = Boolean.valueOf(envController.isCJPluginReady());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || (cJCcmApiService = (CJCcmApiService) cJServiceManager.getService(CJCcmApiService.class)) == null) {
            return null;
        }
        return cJCcmApiService.getSideBarListener();
    }

    public final void LIZ(final Function0<Unit> function0) {
        IHostEnvController envController;
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null && (envController = cJHostService.getEnvController()) != null) {
            envController.ensureCJPluginEnvReady("CJCcm", new CJCallback<PluginState>() { // from class: com.bytedance.caijing.sdk.biz.ccm.CJCcm$ensureCJPluginReady$1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                    if (aLogService != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CJPlugin: ");
                        sb.append(result);
                        aLogService.d("CJCcm", StringBuilderCache.release(sb));
                    }
                    if (result.isSuccess()) {
                        function0.invoke();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public final void openCcmWidgetInstallGuide(Context context, Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public final void startCcmHomeActivity(Activity activity, String source) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(source, "source");
        LIZ(new ALambdaS215S1100000_39(activity, source, 20));
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService
    public void onReceiveByteSyncEvent(String str, long j, long j2, long j3, String str2) {
        LIZ(new ALambdaS0S2000300_39(str, j, j2, j3, str2, 0));
    }
}
