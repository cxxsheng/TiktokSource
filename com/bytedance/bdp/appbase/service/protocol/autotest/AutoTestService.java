package com.bytedance.bdp.appbase.service.protocol.autotest;

import X.C0JWX;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AutoTestService extends ContextService<BdpAppContext> {
    public abstract void asyncGetScreenshot(C0JWX<String> c0jwx);

    public abstract void reportReplayResult(JSONObject jSONObject);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTestService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
