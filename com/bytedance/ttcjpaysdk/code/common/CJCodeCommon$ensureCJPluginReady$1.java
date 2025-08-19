package com.bytedance.ttcjpaysdk.code.common;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJCodeCommon$ensureCJPluginReady$1 implements CJCallback<PluginState> {
    public final /* synthetic */ Function0<Unit> LIZ;

    public CJCodeCommon$ensureCJPluginReady$1(Function0<Unit> function0) {
        this.LIZ = function0;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
    public final void onResult(CJResult<PluginState> result) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(result, "result");
        CJCodeCommon.INSTANCE.getClass();
        ALogService aLogService = (ALogService) CJCodeCommon.a.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJPlugin: ");
        sb.append(result);
        aLogService.d("CJCodeCommon", StringBuilderCache.release(sb));
        if (result.isSuccess() && (function0 = this.LIZ) != null) {
            function0.invoke();
        }
    }
}
