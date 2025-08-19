package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PvData extends BaseNativeInfo {
    public long invokeTime;

    public final long getInvokeTime() {
        return this.invokeTime;
    }

    public PvData() {
        super("navigationStart");
        this.invokeTime = System.currentTimeMillis();
    }

    public final void setInvokeTime(long j) {
        this.invokeTime = j;
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonUtils.safePut(jsonObject, "invoke_ts", this.invokeTime);
    }
}
