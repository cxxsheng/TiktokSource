package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import com.bytedance.android.annie.monitor.common.timing.jsb.GetPerfTimingMethod;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;

/* loaded from: classes25.dex */
public class webcast_Creator_getPerfTiming_webcast_sdk {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new GetPerfTimingMethod(contextProviderFactory), "getPerfTiming", contextProviderFactory);
    }
}
