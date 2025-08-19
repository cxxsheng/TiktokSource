package com.ss.android.ecom.pigeon.base.http;

import X.C1099700ec9;
import X.C1100720edn;
import X.InterfaceC1100100ecn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpResponse;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class BizResponseRequestSender {
    public final InterfaceC1100100ecn LIZ;

    public BizResponseRequestSender(InterfaceC1100100ecn dep) {
        Intrinsics.checkNotNullParameter(dep, "dep");
        this.LIZ = dep;
    }

    public final C1099700ec9 LIZ(PigeonError pigeonError, String str) throws JSONException {
        String strValueOf = String.valueOf(pigeonError.LJIIIIZZ);
        String strValueOf2 = String.valueOf(pigeonError.getErrorCode());
        String errorMsg = pigeonError.getErrorMsg();
        String str2 = "";
        if (errorMsg == null) {
            errorMsg = "";
        }
        String logId = pigeonError.getLogId();
        if (logId != null) {
            str2 = logId;
        }
        LIZJ(str, strValueOf, strValueOf2, errorMsg, str2);
        return new C1099700ec9(null, pigeonError);
    }

    public final C1099700ec9<BizResponse> LIZLLL(String str, PigeonHttpRequest pigeonHttpRequest) throws JSONException {
        PigeonError pigeonErrorLIZIZ;
        PigeonHttpResponse pigeonHttpResponseOnHttpRequestSync;
        Pair pair;
        try {
            pigeonHttpResponseOnHttpRequestSync = this.LIZ.Hi1().onHttpRequestSync(pigeonHttpRequest);
            pigeonErrorLIZIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.ht.BizResponseRequestSender", "sendSyncInternal", "java/lang/Exception", ProfileManager.VERSION);
            PigeonError.Companion.getClass();
            pigeonErrorLIZIZ = PigeonError.Companion.LIZIZ(e);
            pigeonHttpResponseOnHttpRequestSync = null;
        }
        if (pigeonErrorLIZIZ != null) {
            PigeonLogger.ee("BizResponseRequestSender#sendSync", "pigeonHttpResponseError: " + pigeonErrorLIZIZ);
            return LIZ(pigeonErrorLIZIZ, str);
        }
        if (pigeonHttpResponseOnHttpRequestSync == null) {
            PigeonLogger.ee("BizResponseRequestSender#sendSync", "pigeonHttpResponse is Empty!");
            return LIZ(new PigeonError(10500), str);
        }
        BizResponse bizResponse = new BizResponse();
        String logId = pigeonHttpResponseOnHttpRequestSync.getLogId();
        Intrinsics.checkNotNullParameter(logId, "<set-?>");
        bizResponse.LJII = logId;
        try {
            if (pigeonHttpResponseOnHttpRequestSync.getBody() == null) {
                bizResponse.LIZJ = "网络错误，请重试";
                bizResponse.LIZ = 10503;
                bizResponse.LIZIZ = 10503;
            } else {
                byte[] body = pigeonHttpResponseOnHttpRequestSync.getBody();
                if (body == null) {
                    body = new byte[0];
                }
                JSONObject jSONObject = new JSONObject(new String(body, Charsets.UTF_8));
                bizResponse.LIZ = jSONObject.optInt("st");
                bizResponse.LIZIZ = jSONObject.optInt("code");
                String strOptString = jSONObject.optString("msg");
                Intrinsics.checkNotNullExpressionValue(strOptString, "rawData.optString(\"msg\")");
                bizResponse.LIZJ = strOptString;
                bizResponse.LJIIIIZZ = jSONObject;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.ba.ht.BizResponse$Companion", "createResponse", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            sb.append(" 解析数据失败 logId ");
            sb.append(pigeonHttpResponseOnHttpRequestSync.getLogId());
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            bizResponse.LIZJ = strRelease;
            bizResponse.LIZ = 10500;
            bizResponse.LIZIZ = 10500;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" request: ");
        sb2.append(pigeonHttpRequest);
        sb2.append(", resp: ");
        sb2.append(pigeonHttpResponseOnHttpRequestSync);
        PigeonLogger.ii("BizResponseRequestSender#convert", StringBuilderCache.release(sb2));
        if (bizResponse.LIZ == 0) {
            pair = new Pair(bizResponse, null);
        } else {
            PigeonError.Companion.getClass();
            pair = new Pair(null, PigeonError.Companion.LIZ(bizResponse, ""));
        }
        PigeonError pigeonError = (PigeonError) pair.getSecond();
        BizResponse bizResponse2 = (BizResponse) pair.getFirst();
        if (pigeonError != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("convert error! ");
            sb3.append(pigeonError);
            PigeonLogger.ee("BizResponseRequestSender#sendSync", StringBuilderCache.release(sb3));
            return LIZ(pigeonError, str);
        }
        if (bizResponse2 == null) {
            PigeonLogger.ee("BizResponseRequestSender#sendSync", "bizResponse is Empty!");
            return LIZ(new PigeonError(10500), str);
        }
        LIZJ(str, String.valueOf(bizResponse2.LIZ), String.valueOf(bizResponse2.LIZIZ), bizResponse2.LIZJ, bizResponse2.LJII);
        return new C1099700ec9<>(bizResponse2, null);
    }

    public final void LIZIZ(String path, PigeonHttpRequest request, IOperationCallback<? super BizResponse> callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ");
        sb.append(request);
        PigeonLogger.ii("BizResponseRequestSender#sendAsync", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, PigeonDispatchers.INSTANCE.getIo(), null, new BizResponseRequestSender$sendAsync$1(request, this, path, callback, null), 2, null);
    }

    public final void LIZJ(String str, String str2, String str3, String str4, String str5) throws JSONException {
        C1100720edn c1100720edn = new C1100720edn(this.LIZ, "pigeon_monitor_api");
        c1100720edn.LIZ(str, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        c1100720edn.LIZ(str2, "status");
        c1100720edn.LIZIZ(str3, "code");
        c1100720edn.LIZIZ(str4, "msg");
        c1100720edn.LIZIZ(str5, "log_id");
        c1100720edn.LIZJ();
    }
}
