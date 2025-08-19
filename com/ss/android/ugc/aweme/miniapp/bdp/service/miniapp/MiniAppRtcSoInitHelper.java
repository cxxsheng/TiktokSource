package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes.dex */
public final class MiniAppRtcSoInitHelper {
    public static final MiniAppRtcSoInitHelper INSTANCE = new MiniAppRtcSoInitHelper();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public final boolean tryInitRtcSo() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            BdpLogger.d("MiniAppLiteRtcSoInitHelper", "not douyin lite flavor,not need init rtc so");
            callResult.value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
