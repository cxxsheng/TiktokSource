package com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept;

import X.C484670Iso;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class BridgeShareContextService extends ContextService<BdpAppContext> {
    public abstract <DATA, T extends BaseBridgeShareContext<DATA>> BridgeShareResult<DATA> interceptBridge(T t2);

    public abstract void nativeCallJs(BridgeType bridgeType, String str, JSONObject jSONObject);

    public abstract <DATA> boolean shouldInterceptBridge(BaseBridgeShareContext<DATA> baseBridgeShareContext);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeShareContextService(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
