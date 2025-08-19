package com.tt.miniapp.mock;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsMockHandler {
    public final BdpAppContext mAppContext;

    public abstract JSONObject startMock(JSONObject jSONObject);

    public abstract JSONObject stopMock();

    public final BdpAppContext getMAppContext() {
        return this.mAppContext;
    }

    public AbsMockHandler(BdpAppContext mAppContext) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
    }
}
