package com.bytedance.bdp.app.miniapp.pkg.base;

import X.C0IXC;
import X.C472110IWo;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgStreamFactory;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.Flow;
import com.bytedance.bdp.appbase.errorcode.NetErrorUtil;
import com.bytedance.bdp.appbase.meta.impl.errorcode.ErrorCodeUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.network.dns.BdpDnsManager;
import com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.brotli.Brotli;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealResponseBody;
import okio.GzipSource;
import okio.Okio;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PkgStreamFactory {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(119));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(184));

    public static long LIZIZ(String str) {
        JSONObject jSONObject;
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "mgsdk-sign.dailygn.com", false, 2, (Object) null) || (jSONObject = (JSONObject) LIZ.getValue()) == null) {
            return 20000L;
        }
        return jSONObject.optLong("pkg_timeout", 20000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, okhttp3.Response] */
    @JvmStatic
    public static final C472110IWo LIZ(Context context, final String pkgUrl, final RequestType reqType) throws IOException, ReaderException {
        String str;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        int iCode;
        String strMessage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgUrl, "pkgUrl");
        Intrinsics.checkNotNullParameter(reqType, "reqType");
        ResponseBody responseBodyBody = null;
        boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(StringsKt__StringsKt.substringBefore$default(pkgUrl, "?", (String) null, 2, (Object) null), "sttpkg.js", false, 2, null);
        if (zEndsWith$default) {
            str = "identity";
        } else {
            str = "gzip";
        }
        Request.Builder builder = new Request.Builder();
        builder.url(pkgUrl);
        builder.addHeader("Accept-Encoding", str);
        final Request request = builder.build();
        final BdpNetworkMetric bdpNetworkMetric = new BdpNetworkMetric();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Lazy lazy = LIZIZ;
        JSONObject jSONObject = (JSONObject) lazy.getValue();
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("enableHttpDns", false);
        } else {
            zOptBoolean = false;
        }
        JSONObject jSONObject2 = (JSONObject) lazy.getValue();
        if (jSONObject2 != null) {
            zOptBoolean2 = jSONObject2.optBoolean("enableHttp2", true);
        } else {
            zOptBoolean2 = true;
        }
        OkHttpClient.Builder builderNewBuilder = BdpOkClient.getInternalClient().newBuilder();
        long jLIZIZ = LIZIZ(pkgUrl);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(jLIZIZ, timeUnit);
        builderNewBuilder.writeTimeout(LIZIZ(pkgUrl), timeUnit);
        builderNewBuilder.readTimeout(LIZIZ(pkgUrl), timeUnit);
        if (!zEndsWith$default) {
            builderNewBuilder.addInterceptor(new Interceptor() { // from class: X.0jbw
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) throws NumberFormatException {
                    Request request2 = chain.request();
                    Response responseProceed = chain.proceed(request2.newBuilder().build());
                    Response.Builder builderNewBuilder2 = responseProceed.newBuilder();
                    builderNewBuilder2.request(request2);
                    String strHeader = responseProceed.header("Content-Encoding");
                    String strHeader2 = responseProceed.header("Content-Type");
                    String strHeader3 = responseProceed.header("Content-Length");
                    long j = -1;
                    if (strHeader3 != null) {
                        try {
                            j = Long.parseLong(strHeader3);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.int2.pkg7", "int", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            BdpLogger.e("PkgEncodingInterceptor", e);
                        }
                    }
                    if ("br".equalsIgnoreCase(strHeader) && HttpHeaders.hasBody(responseProceed)) {
                        builderNewBuilder2.body(new RealResponseBody(strHeader2, j, Okio.buffer(Okio.source(Brotli.decompress(responseProceed.body().source().inputStream())))));
                    } else if ("gzip".equalsIgnoreCase(strHeader) && HttpHeaders.hasBody(responseProceed)) {
                        builderNewBuilder2.body(new RealResponseBody(strHeader2, j, Okio.buffer(new GzipSource(responseProceed.body().source()))));
                    }
                    return builderNewBuilder2.build();
                }
            });
        }
        if (zOptBoolean) {
            builderNewBuilder.dns(BdpDnsManager.INSTANCE);
        }
        if (zOptBoolean2) {
            builderNewBuilder.protocols(CollectionsKt__CollectionsKt.arrayListOf(Protocol.HTTP_1_1, Protocol.HTTP_2));
        } else {
            builderNewBuilder.protocols(CollectionsKt__CollectionsKt.arrayListOf(Protocol.HTTP_1_1));
        }
        builderNewBuilder.eventListener(new BdpOkMetricListener(pkgUrl, request, reqType, objectRef) { // from class: X.1C4E
            public final /* synthetic */ String LIZIZ;
            public final /* synthetic */ Request LIZJ;
            public final /* synthetic */ RequestType LIZLLL;
            public final /* synthetic */ Ref.ObjectRef<Response> LJ;

            @Override // com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener, okhttp3.EventListener
            public final void callEnd(Call call) {
                super.callEnd(call);
                Lazy lazy2 = PkgStreamFactory.LIZ;
                BdpNetworkMetric bdpNetworkMetric2 = this.LIZ;
                String str2 = this.LIZIZ;
                Request request2 = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(request2, "request");
                PkgStreamFactory.LIZJ(bdpNetworkMetric2, str2, request2, this.LIZLLL, this.LJ.element, null);
            }

            @Override // com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener, okhttp3.EventListener
            public final void callFailed(Call call, IOException iOException) {
                super.callFailed(call, iOException);
                Lazy lazy2 = PkgStreamFactory.LIZ;
                BdpNetworkMetric bdpNetworkMetric2 = this.LIZ;
                String str2 = this.LIZIZ;
                Request request2 = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(request2, "request");
                PkgStreamFactory.LIZJ(bdpNetworkMetric2, str2, request2, this.LIZLLL, this.LJ.element, iOException);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZ);
                this.LIZIZ = pkgUrl;
                this.LIZJ = request;
                this.LIZLLL = reqType;
                this.LJ = objectRef;
            }
        });
        try {
            ?? Execute = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder).newCall(request).execute();
            objectRef.element = Execute;
            if (Execute != 0) {
                responseBodyBody = Execute.body();
            }
            T t2 = objectRef.element;
            if (t2 != 0 && ((Response) t2).isSuccessful() && responseBodyBody != null) {
                return new C472110IWo(responseBodyBody.source().inputStream(), responseBodyBody.contentLength(), bdpNetworkMetric, zEndsWith$default);
            }
            Response response = (Response) objectRef.element;
            if (response != null) {
                iCode = response.code();
            } else {
                iCode = -1;
            }
            T t3 = objectRef.element;
            if (t3 != 0) {
                strMessage = ((Response) t3).message();
            } else {
                strMessage = "";
            }
            String httpCode = NetErrorUtil.getHttpCode(context, iCode, strMessage);
            if (responseBodyBody != null) {
                IOUtils.close(responseBodyBody);
            }
            ErrorCode netCode = ErrorCodeUtil.getNetCode(Flow.Download, httpCode);
            Intrinsics.checkNotNullExpressionValue(netCode, "getNetCode(Flow.Download, errMsg)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("statusCode: ");
            sb.append(iCode);
            sb.append("url: ");
            sb.append(pkgUrl);
            throw new ReaderException(netCode, StringBuilderCache.release(sb));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ba.pkg4", "cokhtstr1", "java/io/IOException", ProfileManager.VERSION);
            Intrinsics.checkNotNullExpressionValue(request, "request");
            LIZJ(bdpNetworkMetric, pkgUrl, request, reqType, null, e);
            throw e;
        }
    }

    public static void LIZJ(BdpNetworkMetric bdpNetworkMetric, String str, Request request, RequestType requestType, Response response, Throwable th) {
        BdpFromSource bdpFromSource;
        int iBuildNativeErrorCode;
        String strMessage;
        String str2;
        String strHeader;
        if (response == null && th == null) {
            return;
        }
        BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
        int i = bdpNetworkMetric.exeDuration;
        int i2 = bdpNetworkMetric.dnsDuration;
        int i3 = bdpNetworkMetric.sslDuration;
        int i4 = bdpNetworkMetric.connectDuration;
        int i5 = bdpNetworkMetric.sendDuration;
        int i6 = bdpNetworkMetric.waitDuration;
        int i7 = bdpNetworkMetric.receiveDuration;
        int i8 = BdpNetworkMetric.DEFAULT_HTTP_CLIENT;
        String strMethod = request.method();
        int i9 = C0IXC.LIZ[requestType.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        bdpFromSource = BdpFromSource.normal_pkg;
                    } else {
                        bdpFromSource = BdpFromSource.silence_pkg;
                    }
                } else {
                    bdpFromSource = BdpFromSource.preload_pkg;
                }
            } else {
                bdpFromSource = BdpFromSource.normal_pkg;
            }
        } else {
            bdpFromSource = BdpFromSource.async_pkg;
        }
        String from = bdpFromSource.getFrom();
        if (response != null) {
            iBuildNativeErrorCode = response.code();
        } else if (th != null) {
            iBuildNativeErrorCode = BdpRequestHelper.INSTANCE.buildNativeErrorCode(th);
        } else {
            iBuildNativeErrorCode = -1;
        }
        if (response != null) {
            strMessage = response.message();
        } else {
            strMessage = null;
        }
        String str3 = "";
        if (strMessage == null) {
            strMessage = "";
        }
        Boolean boolValueOf = Boolean.valueOf(bdpNetworkMetric.socketReused);
        String str4 = bdpNetworkMetric.protocol;
        if (response != null && (strHeader = response.header("Content-Encoding")) != null) {
            str3 = strHeader;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "mgsdk", false, 2, (Object) null)) {
            str2 = "micro_game";
        } else if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "open-ma-pkg", false, 2, (Object) null)) {
            str2 = "micro_app";
        } else {
            str2 = "sonic_game";
        }
        bdpNetworkEventHelper.mpNetMonitor(null, i, i2, i3, i4, i5, i6, i7, 0, i8, str, strMethod, from, "okhttp", iBuildNativeErrorCode, strMessage, th, null, boolValueOf, null, str4, str3, null, null, str2);
    }
}
