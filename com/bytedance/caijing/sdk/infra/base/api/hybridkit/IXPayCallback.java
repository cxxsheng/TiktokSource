package com.bytedance.caijing.sdk.infra.base.api.hybridkit;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface IXPayCallback {

    public static final class DefaultImpls {
        public static void fail(IXPayCallback iXPayCallback, JSONObject failRet) {
            Intrinsics.checkNotNullParameter(failRet, "failRet");
        }

        public static void success(IXPayCallback iXPayCallback, JSONObject successRet) {
            Intrinsics.checkNotNullParameter(successRet, "successRet");
        }
    }

    void fail(JSONObject jSONObject);

    void success(JSONObject jSONObject);
}
