package com.bytedance.bdp.appbase.service.protocol.request;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface IWebSocketInterceptor {

    public static final class DefaultImpls {
        public static JSONObject interceptHeader(IWebSocketInterceptor iWebSocketInterceptor, BdpAppContext appContext, JSONObject jSONObject, JSONObject requestExtra) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
            return null;
        }

        public static String interceptUrl(IWebSocketInterceptor iWebSocketInterceptor, BdpAppContext appContext, String url, JSONObject requestExtra) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
            return null;
        }
    }

    JSONObject interceptHeader(BdpAppContext bdpAppContext, JSONObject jSONObject, JSONObject jSONObject2);

    String interceptUrl(BdpAppContext bdpAppContext, String str, JSONObject jSONObject);
}
