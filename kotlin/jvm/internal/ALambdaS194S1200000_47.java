package kotlin.jvm.internal;

import X.C2228661C4n;
import android.text.TextUtils;
import com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonLoaderServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonUnityGameLoaderService;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLoaderService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS194S1200000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS194S1200000_47 aLambdaS194S1200000_47, Object obj, Object obj2) throws IOException {
        InputStream realStream;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpNetResponse bdpNetResponse = BdpNetworkManager.Companion.with(((LynxKryptonLoaderServiceImpl) aLambdaS194S1200000_47.l2).appContext.getApplicationContext()).get(((LynxKryptonLoaderServiceImpl) aLambdaS194S1200000_47.l2).appContext, aLambdaS194S1200000_47.s0, BdpFromSource.krypton);
        long jContentLength = bdpNetResponse.contentLength();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithStreamDelegate response, length=");
        sb.append(jContentLength);
        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
        ((KryptonLoaderService.StreamDelegate) aLambdaS194S1200000_47.l1).onStart((int) jContentLength);
        BdpResponseBody body = bdpNetResponse.getBody();
        if (body != null) {
            realStream = body.getRealStream();
        } else {
            realStream = null;
        }
        byte[] bArr = new byte[8192];
        if (realStream != null) {
            while (true) {
                int i = realStream.read(bArr);
                if (i == -1) {
                    break;
                }
                ((KryptonLoaderService.StreamDelegate) aLambdaS194S1200000_47.l1).onData(bArr, 0, i);
            }
        }
        ((KryptonLoaderService.StreamDelegate) aLambdaS194S1200000_47.l1).onEnd();
        BdpLogger.i("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate finished");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS194S1200000_47 aLambdaS194S1200000_47, Object obj, Object obj2) throws IOException {
        InputStream realStream;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpNetResponse bdpNetResponse = BdpNetworkManager.Companion.with(((LynxKryptonUnityGameLoaderService) aLambdaS194S1200000_47.l2).getAppContext().getApplicationContext()).get(((LynxKryptonUnityGameLoaderService) aLambdaS194S1200000_47.l2).getAppContext(), aLambdaS194S1200000_47.s0, BdpFromSource.krypton);
        long jContentLength = bdpNetResponse.contentLength();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithStreamDelegate response, length=");
        sb.append(jContentLength);
        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
        ((KryptonLoaderService.StreamDelegate) aLambdaS194S1200000_47.l1).onStart((int) jContentLength);
        BdpResponseBody body = bdpNetResponse.getBody();
        if (body != null) {
            realStream = body.getRealStream();
        } else {
            realStream = null;
        }
        byte[] bArr = new byte[8192];
        if (realStream != null) {
            while (true) {
                int i = realStream.read(bArr);
                if (i == -1) {
                    break;
                }
                ((KryptonLoaderService.StreamDelegate) aLambdaS194S1200000_47.l1).onData(bArr, 0, i);
            }
        }
        ((KryptonLoaderService.StreamDelegate) aLambdaS194S1200000_47.l1).onEnd();
        BdpLogger.i("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate finished");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS194S1200000_47 aLambdaS194S1200000_47, Object obj, Object obj2) throws JSONException {
        JSONObject json;
        String str;
        JSONObject json2;
        String str2;
        RequestData requestData;
        byte[] bArr;
        Flow map = (Flow) obj;
        HttpRequestResult requestResult = (HttpRequestResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
        CreateRequestTaskApiHandler createRequestTaskApiHandler = (CreateRequestTaskApiHandler) aLambdaS194S1200000_47.l2;
        ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS194S1200000_47.l1;
        String str3 = aLambdaS194S1200000_47.s0;
        createRequestTaskApiHandler.getClass();
        JSONArray jSONArrayFillDataInArrayBuffer = null;
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tt.request success ");
            sb.append(apiInvokeInfo.getApiName());
            sb.append(" from:");
            sb.append(apiInvokeInfo.getApiRuntime().getType());
            sb.append(" url=");
            sb.append(str3);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        if (TextUtils.equals(requestResult.responseType, "arraybuffer") && (requestData = requestResult.data) != null && (bArr = requestData.bufferData) != null) {
            jSONArrayFillDataInArrayBuffer = ArrayBufferUtil.fillDataInArrayBuffer(bArr);
        }
        String str4 = "onInnerRequestTaskStateChange";
        boolean z = false;
        if (requestResult.success) {
            IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = createRequestTaskApiHandler.getCurrentApiRuntime();
            if (!createRequestTaskApiHandler.isInnerRequest()) {
                str4 = "onRequestTaskStateChange";
            }
            C2228661C4n c2228661C4n = new C2228661C4n();
            c2228661C4n.LIZ.put("requestTaskId", Integer.valueOf(requestResult.requestId));
            c2228661C4n.LIZ.put("state", "success");
            RequestHeaders requestHeaders = requestResult.headers;
            if (requestHeaders != null) {
                json2 = requestHeaders.toJson();
            } else {
                json2 = null;
            }
            c2228661C4n.LIZ.put("header", json2);
            c2228661C4n.LIZ.put("statusCode", Integer.valueOf(requestResult.statusCode));
            if (requestResult.getExtraParam().prefetchStatus == 1) {
                z = true;
            }
            c2228661C4n.LIZ.put("isPrefetch", Boolean.valueOf(z));
            c2228661C4n.LIZ.put("prefetchDetail", Integer.valueOf(requestResult.getExtraParam().prefetchDetail));
            JSONObject jSONObject = requestResult.getExtraParam().prefetchInfo;
            if (jSONObject != null) {
                c2228661C4n.LIZ.put("prefetchInfo", jSONObject);
            }
            RequestData requestData2 = requestResult.data;
            if (requestData2 != null) {
                str2 = requestData2.stringData;
            } else {
                str2 = null;
            }
            c2228661C4n.LIZ.put("data", str2);
            c2228661C4n.LIZ.put("__nativeBuffers__", jSONArrayFillDataInArrayBuffer);
            c2228661C4n.LIZ.put("profile", requestResult.getProfile());
            c2228661C4n.LIZ.put("networkInfo", requestResult.getNetworkInfo());
            return apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, str4, new BdpCpApiInvokeParam(c2228661C4n.LIZ)).build());
        }
        int i = requestResult.statusCode;
        int i2 = requestResult.errCode;
        String str5 = requestResult.errType;
        IApiRuntimeBase apiRuntime2 = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime2 = createRequestTaskApiHandler.getCurrentApiRuntime();
        if (!createRequestTaskApiHandler.isInnerRequest()) {
            str4 = "onRequestTaskStateChange";
        }
        C2228661C4n c2228661C4n2 = new C2228661C4n();
        c2228661C4n2.LIZ.put("requestTaskId", Integer.valueOf(requestResult.requestId));
        c2228661C4n2.LIZ.put("state", "fail");
        RequestHeaders requestHeaders2 = requestResult.headers;
        if (requestHeaders2 != null) {
            json = requestHeaders2.toJson();
        } else {
            json = null;
        }
        c2228661C4n2.LIZ.put("header", json);
        c2228661C4n2.LIZ.put("statusCode", Integer.valueOf(requestResult.statusCode));
        if (requestResult.getExtraParam().prefetchStatus == 1) {
            z = true;
        }
        c2228661C4n2.LIZ.put("isPrefetch", Boolean.valueOf(z));
        c2228661C4n2.LIZ.put("prefetchDetail", Integer.valueOf(requestResult.getExtraParam().prefetchDetail));
        JSONObject jSONObject2 = requestResult.getExtraParam().prefetchInfo;
        if (jSONObject2 != null) {
            c2228661C4n2.LIZ.put("prefetchInfo", jSONObject2);
        }
        RequestData requestData3 = requestResult.data;
        if (requestData3 != null) {
            str = requestData3.stringData;
        } else {
            str = null;
        }
        c2228661C4n2.LIZ.put("data", str);
        c2228661C4n2.LIZ.put("__nativeBuffers__", jSONArrayFillDataInArrayBuffer);
        c2228661C4n2.LIZ.put("profile", requestResult.getProfile());
        c2228661C4n2.LIZ.put("errNo", Integer.valueOf(i));
        c2228661C4n2.LIZ.put("errorCode", Integer.valueOf(i2));
        c2228661C4n2.LIZ.put("errorType", str5);
        c2228661C4n2.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, requestResult.message);
        c2228661C4n2.LIZ.put("networkInfo", requestResult.getNetworkInfo());
        return apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, str4, new BdpCpApiInvokeParam(c2228661C4n2.LIZ)).build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1200000_47(LynxKryptonUnityGameLoaderService lynxKryptonUnityGameLoaderService, String str, KryptonLoaderService.StreamDelegate streamDelegate, int i) {
        super(2);
        this.$t = i;
        this.l2 = lynxKryptonUnityGameLoaderService;
        this.s0 = str;
        this.l1 = streamDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1200000_47(CreateRequestTaskApiHandler createRequestTaskApiHandler, ApiInvokeInfo apiInvokeInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = createRequestTaskApiHandler;
        this.l1 = apiInvokeInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1200000_47(LynxKryptonLoaderServiceImpl lynxKryptonLoaderServiceImpl, String str, KryptonLoaderService.StreamDelegate streamDelegate, int i) {
        super(2);
        this.$t = i;
        this.l2 = lynxKryptonLoaderServiceImpl;
        this.s0 = str;
        this.l1 = streamDelegate;
    }
}
