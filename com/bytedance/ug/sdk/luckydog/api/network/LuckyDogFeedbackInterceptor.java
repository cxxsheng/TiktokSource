package com.bytedance.ug.sdk.luckydog.api.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogFeedbackInterceptor implements Interceptor {
    public static CopyOnWriteArrayList<String> c;
    public JSONObject a;
    public String b;

    public final boolean LIZIZ(SsResponse<Object> ssResponse) {
        if (ssResponse != null && ssResponse.isSuccessful() && ssResponse.body() != null) {
            if (ssResponse.body() instanceof String) {
                this.a = new JSONObject(ssResponse.body().toString());
            } else {
                this.a = new JSONObject(GsonProtectorUtils.toJson(new Gson(), ssResponse.body()));
            }
            JSONObject jSONObject = this.a;
            int iOptInt = -1;
            if (jSONObject != null && (iOptInt = jSONObject.optInt("status_code", -1)) == 0) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request not success status code = ");
            sb.append(iOptInt);
            LuckyDogLogger.i("LuckyDogFeedbackInterceptor", StringBuilderCache.release(sb));
            return false;
        }
        LuckyDogLogger.i("LuckyDogFeedbackInterceptor", "request is not success");
        return false;
    }

    public static String LIZ(Request request) {
        String string;
        try {
            String strLIZJ = LuckyDogCookieInterceptor.LIZJ(request.getHeaders());
            TypedOutput body = request.getBody();
            if (body instanceof TypedByteArray) {
                byte[] bytes = ((TypedByteArray) body).getBytes();
                Intrinsics.checkExpressionValueIsNotNull(bytes, "bodyData.bytes");
                string = new String(bytes, Charsets.UTF_8);
            } else if (StringsKt__StringsJVMKt.equals("gzip", strLIZJ, true)) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (body == null) {
                    Intrinsics.throwNpe();
                }
                body.writeTo(byteArrayOutputStream);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = gZIPInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i);
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArrayOutputStream.toByteArray()");
                string = new String(byteArray, Charsets.UTF_8);
            } else {
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                if (body != null) {
                    body.writeTo(byteArrayOutputStream3);
                }
                string = byteArrayOutputStream3.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "outputStream.toString()");
            }
            LuckyDogLogger.d("LuckyDogFeedbackInterceptor", "originBody = " + string);
            String strOptString = new JSONObject(string).optString("token", "");
            if (strOptString == null) {
                return "";
            }
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.LuckyDogFeedbackInterceptor", "getRequestToken", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogFeedbackInterceptor", "error e = " + e);
            return "";
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        JSONObject jSONObjectOptJSONObject = null;
        if (chain == null) {
            return null;
        }
        Request request = chain.request();
        if (request != null) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList2 = c;
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() == 0) {
                CopyOnWriteArrayList<String> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
                c = copyOnWriteArrayList3;
                copyOnWriteArrayList3.add("/polaris/task/do_action");
                int appId = LuckyDogApiConfigManager.INSTANCE.getAppId();
                if ((appId == 1128 || appId == 8663 || appId == 2329) && (copyOnWriteArrayList = c) != null) {
                    copyOnWriteArrayList.add("/aweme/ug/task/do_action");
                }
            }
            CopyOnWriteArrayList<String> copyOnWriteArrayList4 = c;
            if (copyOnWriteArrayList4 != null && !copyOnWriteArrayList4.contains(request.getPath())) {
                LuckyDogLogger.d("LuckyDogFeedbackInterceptor", "path = " + request.getPath() + " , pathList = " + c);
                return chain.proceed(request);
            }
            this.b = LIZ(request);
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.LuckyDogFeedbackInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogFeedbackInterceptor", "header parse error + " + e);
            }
            if (!LIZIZ(ssResponseProceed)) {
                return ssResponseProceed;
            }
            LuckyDogLogger.i("LuckyDogFeedbackInterceptor", "data = " + this.a);
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            luckyDogSDKApiManager.getClass();
            if (!LuckyDogSDKApiManager.LIZ()) {
                LuckyDogLogger.i("LuckyDogFeedbackInterceptor", "plugin is not ready");
                return ssResponseProceed;
            }
            String str = this.b;
            if (str != null && !str.equals(LIZ(request))) {
                LuckyDogLogger.i("LuckyDogFeedbackInterceptor", "token changed");
                return ssResponseProceed;
            }
            ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
            if (luckyDogSDKImpl != null) {
                JSONObject jSONObject = this.a;
                if (jSONObject != null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                }
                luckyDogSDKImpl.handleFeedbackData(jSONObjectOptJSONObject);
                return ssResponseProceed;
            }
            return ssResponseProceed;
        }
        return chain.proceed(null);
    }
}
