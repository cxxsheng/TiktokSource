package com.bytedance.ttcjpaysdk.code.common.securitylock;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockScene;
import com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockService;
import com.bytedance.ttcjpaysdk.code.common.securitylock.api.ICJSecurityLockCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS325S0300000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CJSecurityLock implements CJSecurityLockService {
    public static final CJSecurityLock INSTANCE;
    public static final CJHostService a;
    public static final CJSecurityLockService b;

    @Override // com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockService
    public boolean isSLVerificationRequired() {
        IHostEnvController envController = a.getEnvController();
        if (envController != null && envController.getPluginInfo() != null) {
            return b.isSLVerificationRequired();
        }
        return false;
    }

    static {
        CJSecurityLock cJSecurityLock = new CJSecurityLock();
        INSTANCE = cJSecurityLock;
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        a = (CJHostService) cJServiceManager.getServiceNonNull(CJHostService.class);
        b = (CJSecurityLockService) cJServiceManager.getServiceNonNull(CJSecurityLockService.class);
        cJSecurityLock.LIZ(AFLambdaS350S0000000_52.get$arr$(195));
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockService
    public final void startSecurityLockActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(new ALambdaS883S0100000_52(context, 51));
    }

    public final void LIZ(final Function0<Unit> function0) {
        IHostEnvController envController = a.getEnvController();
        if (envController != null) {
            envController.ensureCJPluginEnvReady("CJSecurityLock", new CJCallback<PluginState>() { // from class: com.bytedance.ttcjpaysdk.code.common.securitylock.CJSecurityLock$ensureCJPluginReady$1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                    if (aLogService != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CJPlugin: ");
                        sb.append(result);
                        aLogService.d("CJSecurityLock", StringBuilderCache.release(sb));
                    }
                    if (result.isSuccess()) {
                        function0.invoke();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockService
    public void ensureSecurityLockPassed(Context context, CJSecurityLockScene cjSecurityLockScene, ICJSecurityLockCallback slCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cjSecurityLockScene, "cjSecurityLockScene");
        Intrinsics.checkNotNullParameter(slCallback, "slCallback");
        LIZ(new ALambdaS325S0300000_52(context, cjSecurityLockScene, slCallback, 4));
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockService
    public void onReceiveByteSyncEvent(final String str, final long j, final long j2, final long j3, final String str2) {
        LIZ(new Function0<Unit>() { // from class: com.bytedance.ttcjpaysdk.code.common.securitylock.CJSecurityLock.onReceiveByteSyncEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CJSecurityLock.b.onReceiveByteSyncEvent(str, j, j2, j3, str2);
                return Unit.INSTANCE;
            }
        });
    }
}
