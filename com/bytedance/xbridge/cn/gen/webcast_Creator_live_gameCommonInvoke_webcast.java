package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C0Q09;
import X.C645620PDx;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.browser.jsbridge.base.LiveGameCommonInvokeResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_live_gameCommonInvoke_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C0Q09<C645620PDx, LiveGameCommonInvokeResultModel>() { // from class: X.0PDw
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object obj, CallContext context) {
                JsonObject jsonObjectLIZIZ;
                String asString;
                String asString2;
                C645620PDx params = (C645620PDx) obj;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("param ");
                sb.append(params);
                ALogger.i("LiveGameCommonInvokeMethod", StringBuilderCache.release(sb));
                String strLIZ = params.LIZ();
                if ((strLIZ == null || strLIZ.length() == 0) && ((jsonObjectLIZIZ = params.LIZIZ()) == null || (asString = jsonObjectLIZIZ.getAsString()) == null || asString.length() == 0)) {
                    finishWithFailure(new Throwable("params invalid"));
                    return;
                }
                JsonObject jsonObjectLIZIZ2 = params.LIZIZ();
                Intrinsics.checkNotNull(jsonObjectLIZIZ2);
                JsonElement jsonElement = jsonObjectLIZIZ2.get("from");
                if (jsonElement != null && (asString2 = jsonElement.getAsString()) != null && !Intrinsics.areEqual(asString2, "mg")) {
                    IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
                    if (iInteractGameService == null) {
                        return;
                    }
                    String strLIZ2 = params.LIZ();
                    Intrinsics.checkNotNull(strLIZ2);
                    JsonObject jsonObjectLIZIZ3 = params.LIZIZ();
                    Intrinsics.checkNotNull(jsonObjectLIZIZ3);
                    iInteractGameService.handleAnchorPanelJSBInvoke(strLIZ2, jsonObjectLIZIZ3, new ALambdaS899S0100000_15(this, 80));
                    return;
                }
                IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
                if (iOpenPlatformMgAnchorService == null) {
                    return;
                }
                String strLIZ3 = params.LIZ();
                Intrinsics.checkNotNull(strLIZ3);
                JsonObject jsonObjectLIZIZ4 = params.LIZIZ();
                Intrinsics.checkNotNull(jsonObjectLIZIZ4);
                iOpenPlatformMgAnchorService.handleCommonJSBInvoke(strLIZ3, jsonObjectLIZIZ4, new ALambdaS899S0100000_15(this, 79));
            }
        }, "live.gameCommonInvoke", contextProviderFactory);
    }
}
