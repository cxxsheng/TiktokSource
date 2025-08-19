package com.bytedance.open.common.cpapi.innerability;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class InnerLoadOfflineScriptService extends ContextService<BdpAppContext> {
    public abstract void loadOfflineScript(String str, JSONArray jSONArray, LoadOfflineScriptResultCallback loadOfflineScriptResultCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerLoadOfflineScriptService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
