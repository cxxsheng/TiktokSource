package com.bytedance.timon.network.hook.okhttp;

import X.InterfaceC1248930iUq;
import X.InterfaceC1255900ig5;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.TimonNetworkDropException;
import com.bytedance.timon.network.hook.api.model.CostTimeline;
import com.bytedance.timon.network.hook.okhttp.OkHttpRequestHookImpl;
import com.bytedance.timonbase.v2.kit.Stage;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes21.dex */
public final class OkHttpHookServiceImpl implements InterfaceC1248930iUq {
    @Override // X.InterfaceC1248930iUq
    public Object addInterceptor(Object obj, final InterfaceC1255900ig5 interfaceC1255900ig5) {
        if (obj instanceof OkHttpClient.Builder) {
            OkHttpClient.Builder builder = (OkHttpClient.Builder) obj;
            builder.addInterceptor(new Interceptor(interfaceC1255900ig5) { // from class: X.0ig2
                public final InterfaceC1255900ig5 LIZ;

                {
                    this.LIZ = interfaceC1255900ig5;
                }

                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) throws IOException {
                    Object objCreateFailure;
                    Object objCreateFailure2;
                    C1255910ig6 c1255910ig6 = null;
                    if (C1242820iKz.LIZIZ) {
                        Request request = chain.request();
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(request, "request");
                            C1255920ig7 c1255920ig7 = new C1255920ig7(request, null);
                            C1242600iKd c1242600iKd = C1242600iKd.LIZIZ;
                            C1242550iKY c1242550iKYLIZIZ = c1242600iKd.LIZIZ(c1255920ig7);
                            c1242600iKd.LIZ(Stage.NETWORK_BL_REQUEST, c1242550iKYLIZIZ);
                            c1242600iKd.LIZJ(c1242550iKYLIZIZ);
                            C1255890ig4 c1255890ig4 = (C1255890ig4) c1255920ig7.LJIIIZ;
                            if (c1255890ig4.LIZJ) {
                                request = c1255890ig4.LJII(request);
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ok.TMOkHttpHookInterceptor", "interceptByV2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            if (!(thM1869exceptionOrNullimpl instanceof TimonNetworkDropException)) {
                                request = chain.request();
                            } else {
                                try {
                                    Intrinsics.checkExpressionValueIsNotNull(request, "request");
                                    C1255920ig7 c1255920ig72 = new C1255920ig7(request, null);
                                    C1242600iKd c1242600iKd2 = C1242600iKd.LIZIZ;
                                    C1242550iKY c1242550iKYLIZIZ2 = c1242600iKd2.LIZIZ(c1255920ig72);
                                    c1242600iKd2.LIZ(Stage.NETWORK_BL_RESPONSE, c1242550iKYLIZIZ2);
                                    c1242600iKd2.LIZJ(c1242550iKYLIZIZ2);
                                    Result.m1866constructorimpl(c1255920ig72);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.tim.n.hoo.ok.TMOkHttpHookInterceptor", "interceptByV2", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                                throw new IOException("Timon network module drop this request.");
                            }
                        }
                        Response response = chain.proceed(request);
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(request, "request");
                            C1255920ig7 c1255920ig73 = new C1255920ig7(request, response);
                            C1242600iKd c1242600iKd3 = C1242600iKd.LIZIZ;
                            C1242550iKY c1242550iKYLIZIZ3 = c1242600iKd3.LIZIZ(c1255920ig73);
                            c1242600iKd3.LIZ(Stage.NETWORK_BL_RESPONSE, c1242550iKYLIZIZ3);
                            c1242600iKd3.LIZJ(c1242550iKYLIZIZ3);
                            C1255890ig4 c1255890ig42 = (C1255890ig4) c1255920ig73.LJIIIZ;
                            if (c1255890ig42.LIZJ) {
                                Intrinsics.checkExpressionValueIsNotNull(response, "response");
                                response = c1255890ig42.LJIIIIZZ(response);
                            }
                            objCreateFailure2 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.tim.n.hoo.ok.TMOkHttpHookInterceptor", "interceptByV2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                            response = chain.proceed(request);
                        }
                        Intrinsics.checkExpressionValueIsNotNull(response, "response");
                        return response;
                    }
                    Request request2 = chain.request();
                    CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "okhttp_");
                    Request request3 = chain.request();
                    Intrinsics.checkExpressionValueIsNotNull(request3, "chain.request()");
                    OkHttpRequestHookImpl okHttpRequestHookImpl = new OkHttpRequestHookImpl(request3, AbsNetworkHookApi.Stage.REQUEST_FUSE);
                    try {
                        this.LIZ.LIZ(okHttpRequestHookImpl);
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        costTimeline.logCostTime("after_handleFusePipelines", null, SystemClock.elapsedRealtimeNanos());
                        if (okHttpRequestHookImpl.isModify()) {
                            costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                            request2 = okHttpRequestHookImpl.LJI();
                            costTimeline.logCostTime("after_getModifiedRequest", null, SystemClock.elapsedRealtimeNanos());
                        }
                        costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                        this.LIZ.LIZIZ(okHttpRequestHookImpl);
                        costTimeline.logCostTime("after_handleGuardPipelines", null, SystemClock.elapsedRealtimeNanos());
                        this.LIZ.LJ(costTimeline);
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.tim.n.hoo.ok.TMOkHttpHookInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
                        if (!(e instanceof TimonNetworkDropException)) {
                            this.LIZ.LIZLLL("TMOkHttpHookInterceptor_intercept", e);
                            request2 = chain.request();
                            Response it = chain.proceed(request2);
                            CostTimeline costTimeline2 = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "okhttp_");
                            Intrinsics.checkExpressionValueIsNotNull(request2, "request");
                            AbsNetworkHookApi.Stage stage = AbsNetworkHookApi.Stage.TRAFFIC_GUARD;
                            OkHttpRequestHookImpl okHttpRequestHookImpl2 = new OkHttpRequestHookImpl(request2, stage);
                            InterfaceC1255900ig5 interfaceC1255900ig52 = this.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(it, "it");
                            interfaceC1255900ig52.LIZJ(new AbstractC1242960iLD(okHttpRequestHookImpl2, new C1255910ig6(it, stage), stage) { // from class: X.0iLK
                                public final OkHttpRequestHookImpl LIZ;
                                public final C1255910ig6 LIZIZ;

                                @Override // X.AbstractC1242960iLD
                                public final String LJI() {
                                    return null;
                                }

                                @Override // X.InterfaceC1242990iLG
                                public final String getTTNetLog() {
                                    return null;
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final String name() {
                                    return "okhttp";
                                }

                                @Override // X.InterfaceC1095720eVj
                                public final String LIZ() {
                                    return this.LIZ.LIZ();
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final String getBody() {
                                    return this.LIZ.getBody();
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final Map<String, List<String>> getHeaders() {
                                    return this.LIZ.getHeaders();
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final String getHost() {
                                    return this.LIZ.getHost();
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final String getPath() {
                                    return this.LIZ.getPath();
                                }

                                @Override // X.InterfaceC1095720eVj
                                public final Map<String, List<String>> getQueries() {
                                    return this.LIZ.getQueries();
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final String getSchema() {
                                    return this.LIZ.getSchema();
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final String getUrl() {
                                    return this.LIZ.getUrl();
                                }

                                @Override // X.AbstractC1242960iLD
                                public final Map<String, List<String>> LJII() {
                                    C1255910ig6 c1255910ig62 = this.LIZIZ;
                                    if (c1255910ig62 != null) {
                                        return c1255910ig62.getHeaders();
                                    }
                                    return null;
                                }

                                @Override // X.InterfaceC1242990iLG
                                public final int getStatusCode() {
                                    C1255910ig6 c1255910ig62 = this.LIZIZ;
                                    if (c1255910ig62 != null) {
                                        return c1255910ig62.getStatusCode();
                                    }
                                    return 0;
                                }

                                @Override // X.InterfaceC1242990iLG
                                public final String getStatusMessage() {
                                    String statusMessage;
                                    C1255910ig6 c1255910ig62 = this.LIZIZ;
                                    if (c1255910ig62 != null && (statusMessage = c1255910ig62.getStatusMessage()) != null) {
                                        return statusMessage;
                                    }
                                    return "";
                                }

                                @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                                public final boolean isModify() {
                                    C1255910ig6 c1255910ig62;
                                    if (!this.LIZ.isModify() && ((c1255910ig62 = this.LIZIZ) == null || !c1255910ig62.isModify())) {
                                        return false;
                                    }
                                    return true;
                                }

                                {
                                    super(stage);
                                    this.LIZ = okHttpRequestHookImpl2;
                                    this.LIZIZ = c1255910ig6;
                                }
                            });
                            costTimeline2.logCostTime("after_guardTrafficPipelines", null, SystemClock.elapsedRealtimeNanos());
                            this.LIZ.LJ(costTimeline2);
                            return it;
                        }
                        InterfaceC1255900ig5 interfaceC1255900ig53 = this.LIZ;
                        Request request4 = chain.request();
                        Intrinsics.checkExpressionValueIsNotNull(request4, "chain.request()");
                        AbsNetworkHookApi.Stage stage2 = AbsNetworkHookApi.Stage.TRAFFIC_GUARD;
                        interfaceC1255900ig53.LIZJ(new AbstractC1242960iLD(new OkHttpRequestHookImpl(request4, stage2), c1255910ig6, stage2) { // from class: X.0iLK
                            public final OkHttpRequestHookImpl LIZ;
                            public final C1255910ig6 LIZIZ;

                            @Override // X.AbstractC1242960iLD
                            public final String LJI() {
                                return null;
                            }

                            @Override // X.InterfaceC1242990iLG
                            public final String getTTNetLog() {
                                return null;
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final String name() {
                                return "okhttp";
                            }

                            @Override // X.InterfaceC1095720eVj
                            public final String LIZ() {
                                return this.LIZ.LIZ();
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final String getBody() {
                                return this.LIZ.getBody();
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final Map<String, List<String>> getHeaders() {
                                return this.LIZ.getHeaders();
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final String getHost() {
                                return this.LIZ.getHost();
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final String getPath() {
                                return this.LIZ.getPath();
                            }

                            @Override // X.InterfaceC1095720eVj
                            public final Map<String, List<String>> getQueries() {
                                return this.LIZ.getQueries();
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final String getSchema() {
                                return this.LIZ.getSchema();
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final String getUrl() {
                                return this.LIZ.getUrl();
                            }

                            @Override // X.AbstractC1242960iLD
                            public final Map<String, List<String>> LJII() {
                                C1255910ig6 c1255910ig62 = this.LIZIZ;
                                if (c1255910ig62 != null) {
                                    return c1255910ig62.getHeaders();
                                }
                                return null;
                            }

                            @Override // X.InterfaceC1242990iLG
                            public final int getStatusCode() {
                                C1255910ig6 c1255910ig62 = this.LIZIZ;
                                if (c1255910ig62 != null) {
                                    return c1255910ig62.getStatusCode();
                                }
                                return 0;
                            }

                            @Override // X.InterfaceC1242990iLG
                            public final String getStatusMessage() {
                                String statusMessage;
                                C1255910ig6 c1255910ig62 = this.LIZIZ;
                                if (c1255910ig62 != null && (statusMessage = c1255910ig62.getStatusMessage()) != null) {
                                    return statusMessage;
                                }
                                return "";
                            }

                            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                            public final boolean isModify() {
                                C1255910ig6 c1255910ig62;
                                if (!this.LIZ.isModify() && ((c1255910ig62 = this.LIZIZ) == null || !c1255910ig62.isModify())) {
                                    return false;
                                }
                                return true;
                            }

                            {
                                super(stage2);
                                this.LIZ = okHttpRequestHookImpl2;
                                this.LIZIZ = c1255910ig6;
                            }
                        });
                        throw new IOException("Timon network module drop this request.");
                    }
                    Response it2 = chain.proceed(request2);
                    CostTimeline costTimeline22 = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "okhttp_");
                    Intrinsics.checkExpressionValueIsNotNull(request2, "request");
                    AbsNetworkHookApi.Stage stage3 = AbsNetworkHookApi.Stage.TRAFFIC_GUARD;
                    OkHttpRequestHookImpl okHttpRequestHookImpl22 = new OkHttpRequestHookImpl(request2, stage3);
                    InterfaceC1255900ig5 interfaceC1255900ig522 = this.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    interfaceC1255900ig522.LIZJ(new AbstractC1242960iLD(okHttpRequestHookImpl22, new C1255910ig6(it2, stage3), stage3) { // from class: X.0iLK
                        public final OkHttpRequestHookImpl LIZ;
                        public final C1255910ig6 LIZIZ;

                        @Override // X.AbstractC1242960iLD
                        public final String LJI() {
                            return null;
                        }

                        @Override // X.InterfaceC1242990iLG
                        public final String getTTNetLog() {
                            return null;
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final String name() {
                            return "okhttp";
                        }

                        @Override // X.InterfaceC1095720eVj
                        public final String LIZ() {
                            return this.LIZ.LIZ();
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final String getBody() {
                            return this.LIZ.getBody();
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final Map<String, List<String>> getHeaders() {
                            return this.LIZ.getHeaders();
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final String getHost() {
                            return this.LIZ.getHost();
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final String getPath() {
                            return this.LIZ.getPath();
                        }

                        @Override // X.InterfaceC1095720eVj
                        public final Map<String, List<String>> getQueries() {
                            return this.LIZ.getQueries();
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final String getSchema() {
                            return this.LIZ.getSchema();
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final String getUrl() {
                            return this.LIZ.getUrl();
                        }

                        @Override // X.AbstractC1242960iLD
                        public final Map<String, List<String>> LJII() {
                            C1255910ig6 c1255910ig62 = this.LIZIZ;
                            if (c1255910ig62 != null) {
                                return c1255910ig62.getHeaders();
                            }
                            return null;
                        }

                        @Override // X.InterfaceC1242990iLG
                        public final int getStatusCode() {
                            C1255910ig6 c1255910ig62 = this.LIZIZ;
                            if (c1255910ig62 != null) {
                                return c1255910ig62.getStatusCode();
                            }
                            return 0;
                        }

                        @Override // X.InterfaceC1242990iLG
                        public final String getStatusMessage() {
                            String statusMessage;
                            C1255910ig6 c1255910ig62 = this.LIZIZ;
                            if (c1255910ig62 != null && (statusMessage = c1255910ig62.getStatusMessage()) != null) {
                                return statusMessage;
                            }
                            return "";
                        }

                        @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
                        public final boolean isModify() {
                            C1255910ig6 c1255910ig62;
                            if (!this.LIZ.isModify() && ((c1255910ig62 = this.LIZIZ) == null || !c1255910ig62.isModify())) {
                                return false;
                            }
                            return true;
                        }

                        {
                            super(stage3);
                            this.LIZ = okHttpRequestHookImpl22;
                            this.LIZIZ = c1255910ig6;
                        }
                    });
                    costTimeline22.logCostTime("after_guardTrafficPipelines", null, SystemClock.elapsedRealtimeNanos());
                    this.LIZ.LJ(costTimeline22);
                    return it2;
                }
            });
            builder.addNetworkInterceptor(new Interceptor(interfaceC1255900ig5) { // from class: X.0ig3
                public final InterfaceC1255900ig5 LIZ;

                {
                    this.LIZ = interfaceC1255900ig5;
                }

                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    if (C1242820iKz.LIZIZ) {
                        Request request = chain.request();
                        Response response = chain.proceed(request);
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(request, "request");
                            C1255920ig7 c1255920ig7 = new C1255920ig7(request, response);
                            C1242600iKd c1242600iKd = C1242600iKd.LIZIZ;
                            C1242550iKY c1242550iKYLIZIZ = c1242600iKd.LIZIZ(c1255920ig7);
                            c1242600iKd.LIZ(Stage.NETWORK_NK_RESPONSE, c1242550iKYLIZIZ);
                            c1242600iKd.LIZJ(c1242550iKYLIZIZ);
                            C1255890ig4 c1255890ig4 = (C1255890ig4) c1255920ig7.LJIIIZ;
                            if (c1255890ig4.LIZJ) {
                                Intrinsics.checkExpressionValueIsNotNull(response, "response");
                                response = c1255890ig4.LJIIIIZZ(response);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ok.TMOkHttpNetworkInterceptor", "interceptByV2", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        Intrinsics.checkExpressionValueIsNotNull(response, "response");
                        return response;
                    }
                    Response response2 = chain.proceed(chain.request());
                    try {
                        CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "okhttp_response_");
                        Intrinsics.checkExpressionValueIsNotNull(response2, "response");
                        C1255910ig6 c1255910ig6 = new C1255910ig6(response2, AbsNetworkHookApi.Stage.RESPONSE_FUSE);
                        this.LIZ.LIZ(c1255910ig6);
                        costTimeline.logCostTime("after_handleFusePipelines", null, SystemClock.elapsedRealtimeNanos());
                        Response responseBuild = null;
                        MediaType mediaTypeContentType = null;
                        responseBuild = null;
                        if (c1255910ig6.isModify()) {
                            costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                            if (c1255910ig6.isModify()) {
                                Response.Builder builderNewBuilder = c1255910ig6.LJ.newBuilder();
                                String str = c1255910ig6.LIZIZ;
                                if (str != null) {
                                    ResponseBody responseBodyBody = c1255910ig6.LJ.body();
                                    if (responseBodyBody != null) {
                                        mediaTypeContentType = responseBodyBody.contentType();
                                    }
                                    builderNewBuilder.body(ResponseBody.create(mediaTypeContentType, str));
                                }
                                responseBuild = builderNewBuilder.build();
                            }
                            costTimeline.logCostTime("after_getModifiedRequest", null, SystemClock.elapsedRealtimeNanos());
                        }
                        costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                        this.LIZ.LIZIZ(c1255910ig6);
                        costTimeline.logCostTime("after_handleGuardPipelines", null, SystemClock.elapsedRealtimeNanos());
                        this.LIZ.LJ(costTimeline);
                        if (responseBuild != null) {
                            return responseBuild;
                        }
                        return response2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.n.hoo.ok.TMOkHttpNetworkInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
                        this.LIZ.LIZLLL("TMOkHttpHookInterceptor_intercept", e);
                        Intrinsics.checkExpressionValueIsNotNull(response2, "response");
                        return response2;
                    }
                }
            });
            return null;
        }
        return null;
    }
}
