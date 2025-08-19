package com.bytedance.bdp.service.plug.liveplayer.ttlive.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.INetworkClient;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class LivePlayerNetworkClient implements INetworkClient {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(49));

    @Override // com.ss.videoarch.liveplayer.INetworkClient
    public final INetworkClient.Result doPost(String str, String str2) {
        return null;
    }

    public final OkHttpClient LIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mHttpClient>(...)");
        return (OkHttpClient) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.videoarch.liveplayer.INetworkClient$Result$Builder] */
    /* JADX WARN: Type inference failed for: r0v17, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // com.ss.videoarch.liveplayer.INetworkClient
    public final INetworkClient.Result doRequest(String str, String str2) {
        String str3;
        String strString;
        String str4 = null;
        String jSONObject = null;
        ?? r7 = 0;
        try {
            try {
                Request.Builder builder = new Request.Builder();
                Intrinsics.checkNotNull(str);
                builder.url(str);
                Intrinsics.checkNotNull(str2);
                builder.addHeader("host", str2);
                Response responseExecute = LIZ().newCall(builder.build()).execute();
                if (responseExecute.isSuccessful()) {
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody != null) {
                        strString = responseBodyBody.string();
                    } else {
                        strString = null;
                    }
                    try {
                        responseExecute.headers().toString();
                        jSONObject = new JSONObject(strString);
                        r7 = jSONObject;
                    } catch (JSONException e) {
                        e = e;
                        str3 = jSONObject;
                        str4 = strString;
                        CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.liv16.ttl3.n.liv201", "dore", "org/json/JSONException", ProfileManager.VERSION);
                        INetworkClient.Result.Builder builderNewBuilder = INetworkClient.Result.newBuilder();
                        builderNewBuilder.setBody(str4);
                        builderNewBuilder.setHeader(str3);
                        builderNewBuilder.setException(e);
                        INetworkClient.Result resultBuild = builderNewBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(resultBuild, "newBuilder().setBody(bod…).setException(e).build()");
                        return resultBuild;
                    }
                } else {
                    strString = null;
                }
                ?? NewBuilder = INetworkClient.Result.newBuilder();
                NewBuilder.setResponse(r7);
                NewBuilder.setBody(strString);
                INetworkClient.Result resultBuild2 = NewBuilder.build();
                Intrinsics.checkNotNullExpressionValue(resultBuild2, "newBuilder().setResponse…se).setBody(body).build()");
                return resultBuild2;
            } catch (JSONException e2) {
                e = e2;
                str3 = null;
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.se.plu1.liv16.ttl3.n.liv201", "dore", "java/io/IOException", ProfileManager.VERSION);
            INetworkClient.Result.Builder builderNewBuilder2 = INetworkClient.Result.newBuilder();
            builderNewBuilder2.setException(e3);
            INetworkClient.Result resultBuild3 = builderNewBuilder2.build();
            Intrinsics.checkNotNullExpressionValue(resultBuild3, "newBuilder().setException(e).build()");
            return resultBuild3;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.se.plu1.liv16.ttl3.n.liv201", "dore", "java/lang/Exception", ProfileManager.VERSION);
            INetworkClient.Result.Builder builderNewBuilder3 = INetworkClient.Result.newBuilder();
            builderNewBuilder3.setException(e4);
            INetworkClient.Result resultBuild4 = builderNewBuilder3.build();
            Intrinsics.checkNotNullExpressionValue(resultBuild4, "newBuilder().setException(e).build()");
            return resultBuild4;
        }
    }
}
