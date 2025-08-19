package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.bdpservice.livecast.BdpMiniAppLiveCastService;
import com.ss.android.ugc.aweme.miniapp.livecast.FlavorLiveCasterFactory;
import com.ss.android.ugc.aweme.miniapp.livecast.LiveCastHostHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpMiniAppLiveCastServiceImpl implements BdpMiniAppLiveCastService {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.app.miniapp.bdpservice.livecast.BdpMiniAppLiveCastService
    public final MiniAppLiveCastWrapper obtainScreenCaster(Context context, int i, String appId, String techType, JSONObject jSONObject) {
        IFrameReader producerProcessFrameReader;
        T miniAppLiveCastWrapper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(techType, "techType");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            FlavorLiveCasterFactory.LIZ.getClass();
            if (ProcessUtils.isMainProcess(context)) {
                producerProcessFrameReader = new CustomerProcessFrameReader(appId);
            } else {
                producerProcessFrameReader = new ProducerProcessFrameReader(appId);
            }
            AbsMiniAppLiveCaster.Companion companion = AbsMiniAppLiveCaster.Companion;
            int i2 = 1;
            if (i != 1) {
                i2 = 4;
            }
            AbsMiniAppLiveCaster absMiniAppLiveCasterCreateLiveCasterByType = companion.createLiveCasterByType(i, context, appId, i2, producerProcessFrameReader);
            if (absMiniAppLiveCasterCreateLiveCasterByType == null) {
                miniAppLiveCastWrapper = 0;
            } else {
                miniAppLiveCastWrapper = new MiniAppLiveCastWrapper(appId, absMiniAppLiveCasterCreateLiveCasterByType, new LiveCastHostHandler(appId));
            }
            callResult.value = miniAppLiveCastWrapper;
        }
        return (MiniAppLiveCastWrapper) callScope.getCallResult().value;
    }
}
