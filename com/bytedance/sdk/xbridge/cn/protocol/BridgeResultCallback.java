package com.bytedance.sdk.xbridge.cn.protocol;

import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BridgeResultCallback<DATA> {
    public final BaseBridgeCall<DATA> LIZ;
    public String LIZIZ;

    public abstract void dispatchPlatformInvoke(DATA data);

    public final BaseBridgeCall<DATA> getCall() {
        return this.LIZ;
    }

    public final String getContainerID$anniex_release() {
        return this.LIZIZ;
    }

    public JSONObject convertDataToJSONObject() {
        return new JSONObject();
    }

    public final void setContainerID$anniex_release(String str) {
        this.LIZIZ = str;
    }

    public BridgeResultCallback(BaseBridgeCall<DATA> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.LIZ = call;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(DATA r12) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback.invoke(java.lang.Object):void");
    }
}
