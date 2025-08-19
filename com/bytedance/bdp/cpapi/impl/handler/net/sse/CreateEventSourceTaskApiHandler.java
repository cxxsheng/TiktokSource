package com.bytedance.bdp.cpapi.impl.handler.net.sse;

import X.AbstractC2228411C3o;
import X.C1C7L;
import X.C2228401C3n;
import X.C2228421C3p;
import X.C2228431C3q;
import X.C2228751C4w;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS622S0200000_47;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CreateEventSourceTaskApiHandler extends AbstractC2228411C3o {
    public static final ConcurrentHashMap<Integer, HttpRequestTask> LJ = new ConcurrentHashMap<>();
    public final String LIZIZ;
    public int LIZJ;
    public C2228401C3n LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateEventSourceTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CreateEventSourceTaskApiHandler";
    }

    @Override // X.AbstractC2228411C3o
    public final ApiCallbackData LIZ(C2228431C3q paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        BdpFromSource bdpFromSource;
        int i;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!Intrinsics.areEqual(paramParser.LJFF, Boolean.TRUE)) {
            PermissionService permissionService = (PermissionService) this.LIZ.getService(PermissionService.class);
            String str = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
            ExtendOperateResult extendOperateResultCheckUrlPermission$default = PermissionService.checkUrlPermission$default(permissionService, "request", str, null, 4, null);
            if (!extendOperateResultCheckUrlPermission$default.isSuccess()) {
                UrlPermissionError urlPermissionError = (UrlPermissionError) extendOperateResultCheckUrlPermission$default.getFailType();
                if (urlPermissionError == null) {
                    i = -1;
                } else {
                    i = C1C7L.LIZ[urlPermissionError.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return AbsApiHandler.buildUnknownError$default(this, getApiName(), null, 2, null);
                        }
                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("url use invalid protocol, url == %s, url support protocol is %s", paramParser.LIZIZ, extendOperateResultCheckUrlPermission$default.getErrMsg()), 21100, 99, "D").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidProtocol(par…issionCheckResult.errMsg)");
                        return apiCallbackDataBuild;
                    }
                    ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("url is invalid, url == %s", paramParser.LIZIZ), 21100, 99, "D").build();
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildInvalidUrl(paramParser.url)");
                    return apiCallbackDataBuild2;
                }
                ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("url not in domain list, url == %s", paramParser.LIZIZ), 21100, 1, "D").build();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildInvalidDomain(paramParser.url)");
                return apiCallbackDataBuild3;
            }
        }
        if (TextUtils.equals(getApiName(), "createInnerEventSourceTaskSync")) {
            Boolean bool = paramParser.LJII;
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.useTTNetWithHostParams");
            zBooleanValue = bool.booleanValue();
            Boolean bool2 = paramParser.LJI;
            Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.appendHostCookie");
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue = false;
            zBooleanValue2 = false;
        }
        this.LIZJ = ((IdentifierService) this.LIZ.getService(IdentifierService.class)).getRequestIdentifyId();
        JSONObject jSONObject = paramParser.LIZJ;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("Connection", "keep-alive");
            jSONObject.put("Accept", "text/event-stream");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.ne.sse.cre14", "hapi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LIZIZ, e);
        }
        boolean zAreEqual = Intrinsics.areEqual(paramParser.LJFF, Boolean.TRUE);
        HttpRequestTask.Builder builderCreate = HttpRequestTask.Builder.create(paramParser.LIZIZ, paramParser.LIZLLL);
        builderCreate.taskId(this.LIZJ);
        builderCreate.headers(new RequestHeaders(paramParser.LIZJ));
        builderCreate.data(new RequestData(paramParser.LJ));
        builderCreate.responseType("stream");
        builderCreate.reqRuntimeType(apiInvokeInfo.getApiRuntime().getType());
        HttpRequestTask.ExtraParam.Builder builderCreate2 = HttpRequestTask.ExtraParam.Builder.create();
        builderCreate2.isDeveloperRequest(!zAreEqual);
        builderCreate2.timeout(0L);
        if (zAreEqual) {
            bdpFromSource = BdpFromSource.inner_bundle;
        } else {
            bdpFromSource = BdpFromSource.cp;
        }
        builderCreate2.fromSource(bdpFromSource);
        builderCreate2.useTTNetWithHostParams(zBooleanValue);
        builderCreate2.appendHostCookie(zBooleanValue2);
        builderCreate.extraParam(builderCreate2.build());
        HttpRequestTask httpRequestTaskBuild = builderCreate.build();
        Intrinsics.checkNotNullExpressionValue(httpRequestTaskBuild, "create(paramParser.url, …   )\n            .build()");
        httpRequestTaskBuild.clientStart = apiInvokeInfo.getStartTs();
        httpRequestTaskBuild.taskCreate = System.currentTimeMillis();
        LJ.put(Integer.valueOf(this.LIZJ), httpRequestTaskBuild);
        ((CpRequestService) this.LIZ.getService(CpRequestService.class)).asyncRequest(httpRequestTaskBuild).catchCancel(new ALambdaS983S0100000_47(this, 3)).map(new ALambdaS622S0200000_47(this, apiInvokeInfo, 1)).start();
        C2228421C3p c2228421C3p = new C2228421C3p();
        c2228421C3p.LIZ.put("eventSourceTaskId", Integer.valueOf(this.LIZJ));
        return buildOkResult(c2228421C3p.LIZ);
    }

    public static void LIZIZ(CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler, ApiInvokeInfo apiInvokeInfo, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, String str7, int i) {
        String str8 = str2;
        String str9 = str4;
        String str10 = str3;
        Integer num3 = num;
        String str11 = str5;
        String str12 = str6;
        Integer num4 = num2;
        String str13 = null;
        if ((i & 4) != 0) {
            str8 = null;
        }
        if ((i & 8) != 0) {
            str10 = null;
        }
        if ((i & 16) != 0) {
            str9 = null;
        }
        if ((i & 32) != 0) {
            str11 = null;
        }
        if ((i & 64) != 0) {
            num3 = null;
        }
        if ((i & 128) != 0) {
            num4 = null;
        }
        if ((i & 256) != 0) {
            str12 = null;
        }
        if ((i & 512) == 0) {
            str13 = str7;
        }
        String str14 = createEventSourceTaskApiHandler.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChange taskId=");
        sb.append(createEventSourceTaskApiHandler.LIZJ);
        sb.append(" state=");
        sb.append(str);
        sb.append(" id=");
        sb.append(str8);
        sb.append(" event=");
        sb.append(str9);
        sb.append(" retry=");
        sb.append(str10);
        sb.append(" data=");
        sb.append(str11);
        BdpLogger.d(str14, StringBuilderCache.release(sb));
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = createEventSourceTaskApiHandler.getCurrentApiRuntime();
        C2228751C4w c2228751C4w = new C2228751C4w();
        c2228751C4w.LIZ.put("eventSourceTaskId", Integer.valueOf(createEventSourceTaskApiHandler.LIZJ));
        c2228751C4w.LIZ.put("state", str);
        c2228751C4w.LIZ.put("id", str8);
        c2228751C4w.LIZ.put("retry", str10);
        c2228751C4w.LIZ.put("event", str9);
        c2228751C4w.LIZ.put("data", str11);
        c2228751C4w.LIZ.put("errNo", num3);
        c2228751C4w.LIZ.put("errorCode", num4);
        c2228751C4w.LIZ.put("errorType", str12);
        c2228751C4w.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str13);
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onEventSourceTaskStateChange", new BdpCpApiInvokeParam(c2228751C4w.LIZ)).build());
        if (Intrinsics.areEqual(str, "error") || Intrinsics.areEqual(str, "close")) {
            LJ.remove(Integer.valueOf(createEventSourceTaskApiHandler.LIZJ));
            String str15 = createEventSourceTaskApiHandler.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove taskId=");
            sb2.append(createEventSourceTaskApiHandler.LIZJ);
            BdpLogger.d(str15, StringBuilderCache.release(sb2));
            C2228401C3n c2228401C3n = createEventSourceTaskApiHandler.LIZLLL;
            if (c2228401C3n != null) {
                ((ForeBackgroundService) createEventSourceTaskApiHandler.LIZ.getService(ForeBackgroundService.class)).unregisterForeBackgroundListener(c2228401C3n);
            }
        }
    }
}
