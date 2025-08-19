package com.bytedance.xbridge.cn.gen;

import X.AbstractC1415150mow;
import X.AbstractC1429360nBr;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.live.jsb.IsGlobalMuteResultModel;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_isGlobalMute_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new AbstractC1415150mow<JsonObject, IsGlobalMuteResultModel>() { // from class: X.0mte
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object params, CallContext context) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                boolean zLIZIZ = MuteModeService.LIZIZ.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isMute=");
                sb.append(zLIZIZ);
                C1EWF.LIZIZ(4, "IsGlobalMuteMethod", StringBuilderCache.release(sb));
                IsGlobalMuteResultModel isGlobalMuteResultModel = new IsGlobalMuteResultModel();
                isGlobalMuteResultModel.LIZ(IsGlobalMuteResultModel.Code.SUCCESS);
                isGlobalMuteResultModel.LIZIZ(Boolean.valueOf(zLIZIZ));
                finishWithResult(isGlobalMuteResultModel);
            }
        }, "isGlobalMute", contextProviderFactory);
    }
}
