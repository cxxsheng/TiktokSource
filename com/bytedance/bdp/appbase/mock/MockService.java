package com.bytedance.bdp.appbase.mock;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class MockService extends ContextService<BdpAppContext> {
    public abstract JSONObject startMock(String str, JSONObject jSONObject);

    public abstract JSONObject stopMock(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MockService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
