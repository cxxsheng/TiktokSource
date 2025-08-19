package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import X.C08D3;
import X.C1147780frh;
import X.C1279030jHO;
import X.C18U1;
import X.C18U2;
import X.C18X6;
import X.C18YD;
import X.C21333018Tt;
import X.C21333218Tv;
import X.C21339218Wd;
import X.C21340518Wq;
import X.C21340918Wu;
import X.C21341018Wv;
import X.C565940M1l;
import X.C777590UVm;
import Y.ARunnableS380S0100000_44;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwemeSplashRealtimeAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwemeSplashRealtimeModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashNpthTag;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RealtimeSplashRequestPreloadOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashTraceParamsLogExtraOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInsertFrameOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInsertFrameOptV2;
import com.bytedance.ies.ugc.aweme.commercialize.splash.api.SplashAdApi;
import com.bytedance.ies.ugc.aweme.commercialize.splash.api.SplashAdApiHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ugc.aweme.ad.base.exp.AdALogLevelExp;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelperSettings;
import com.ss.android.ugc.aweme.ad.base.log.EnableAdALogQueueOpt;
import com.ss.android.ugc.aweme.commercialize.ab.EnableAwesomeSplashAdCacheAB;
import com.ss.android.ugc.aweme.experiment.RealtimeSplashRequestEnsureParams;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.AFLambdaS459S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdRealtimeHelper {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL = true;
    public static final C21340518Wq LJ = new C18X6() { // from class: X.18Wq
        @Override // X.C18X6
        public final void log(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            AdALogHelper.LJIIIIZZ("SplashAwemeRealtime", message);
        }
    };

    public static boolean LIZJ() {
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable: ");
        sb.append(LIZJ);
        splashAdLogger.i("SplashAdRealtimeHelper", StringBuilderCache.release(sb));
        return LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.18WW] */
    public static void LJ() {
        C18U1 c18u1LJFF = SplashAdRealtimeManager.LJFF(new C18U2() { // from class: X.18WW
            @Override // X.C18U2
            public final C18W6 LIZ(HashMap params) {
                Object objCreateFailure;
                Call<String> callExecutePost;
                Object next;
                Intrinsics.checkNotNullParameter(params, "params");
                SplashAdLogger.PICK.i("SplashAdRealtimeHelper", "SplashAdAsyncTask is Running");
                C1440650nU4 c1440650nU4 = new C1440650nU4("/api/ad/splash/realtime/aweme/v14/");
                c1440650nU4.LIZIZ("is_hot_launch", SplashAdRealtimeHelper.LIZIZ ? 1 : 0);
                String strLJ = c1440650nU4.LJ();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper$getRunnableTask$1$loadRealtimeAd$providerAdapter$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                boolean z = false;
                if (!SplashAdRealtimeHelper.LIZIZ) {
                    C997103oM.LIZ.LJI("cold_boot_start_to_splash_realtime_request", false);
                }
                Map<String, C18YD> map = RealtimeSplashRequestOptHelper.LIZ;
                final String str = (String) params.get("splash_ads");
                Object obj = null;
                if (str != null && str.length() > 0) {
                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper$preloadBeforeRequest$2$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (RealtimeSplashRequestPreloadOpt.LIZ(0, "aweme")) {
                                Map<String, C18YD> map2 = RealtimeSplashRequestOptHelper.LIZ;
                                final String str2 = str;
                                RealtimeSplashRequestOptHelper.LIZ(0, "aweme", new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper$preloadBeforeRequest$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        String str3;
                                        C18YD c18ydLIZJ;
                                        String str4 = str2;
                                        try {
                                            ((ArrayList) RealtimeSplashRequestOptHelper.LJFF).clear();
                                            C08D3[] c08d3Arr = (C08D3[]) GsonUtil.getGson().fromJson(str4, C08D3[].class);
                                            Unit unit = null;
                                            if (c08d3Arr != null) {
                                                ArrayList arrayList = new ArrayList(c08d3Arr.length);
                                                for (C08D3 c08d3 : c08d3Arr) {
                                                    arrayList.add(c08d3.LIZ());
                                                }
                                                ArrayList arrayList2 = new ArrayList();
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    Object next2 = it.next();
                                                    String str5 = (String) next2;
                                                    if (str5 != null) {
                                                        String[] strArr = (String[]) RealtimeSplashRequestOptHelper.LJ.getValue();
                                                        Intrinsics.checkNotNullExpressionValue(strArr, "access$getPreloadSplashIdList(...)");
                                                        if (ArraysKt___ArraysKt.contains(strArr, str5) && (c18ydLIZJ = RealtimeSplashRequestOptHelper.LIZJ(str5)) != null && c18ydLIZJ.LJJJJI()) {
                                                            arrayList2.add(next2);
                                                        }
                                                    }
                                                }
                                                List<String> listSubList = arrayList2.subList(0, ((C21333218Tv) RealtimeSplashRequestPreloadOpt.LIZJ.getValue()).LIZJ());
                                                if (listSubList != null) {
                                                    Map<String, C18YD> map3 = RealtimeSplashRequestOptHelper.LIZ;
                                                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0jIi
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ((Boolean) SplashTraceParamsLogExtraOpt.LIZIZ.getValue()).booleanValue();
                                                            ((Boolean) SplashAdCheckDuplicateExperiment.LIZIZ.getValue()).booleanValue();
                                                            TopViewInsertFrameOpt.LIZ().getBoolean("key_topview_insert_frame_enable_on_cold", TopViewInsertFrameOpt.LIZ.LIZIZ());
                                                            TopViewInsertFrameOptV2.LIZ();
                                                            EnableAwesomeSplashAdCacheAB.LIZ();
                                                            AdALogLevelExp.LIZ(1);
                                                            EnableAdALogQueueOpt.LIZ();
                                                            ((Boolean) EnableSplashNpthTag.LIZIZ.getValue()).booleanValue();
                                                            ((Boolean) AdALogHelperSettings.LIZ.getValue()).booleanValue();
                                                        }
                                                    }));
                                                    ((ArrayList) RealtimeSplashRequestOptHelper.LJFF).addAll(listSubList);
                                                    SplashAdDataManagerSelector splashAdDataManagerSelector = SplashAdDataManagerSelector.LIZ;
                                                    splashAdDataManagerSelector.LJIILLIIL(listSubList);
                                                    C18YD c18ydLIZJ2 = RealtimeSplashRequestOptHelper.LIZJ(listSubList.get(0));
                                                    if (c18ydLIZJ2 != null && (str3 = c18ydLIZJ2.M) != null) {
                                                        splashAdDataManagerSelector.LIZ(str3);
                                                    }
                                                    RealtimeSplashRequestOptHelper.LIZLLL(listSubList, AFLambdaS403S0000000_44.get$arr$(11), null);
                                                    unit = Unit.INSTANCE;
                                                }
                                            }
                                            Result.m1866constructorimpl(unit);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.RealtimeSplashRequestOptHelper$preloadBeforeRequest$2$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                            if (RealtimeSplashRequestPreloadOpt.LIZ(0, "env")) {
                                Map<String, C18YD> map3 = RealtimeSplashRequestOptHelper.LIZ;
                                RealtimeSplashRequestOptHelper.LIZ(0, "env", AFLambdaS342S0000000_44.get$arr$(66));
                            }
                        }
                    }));
                }
                try {
                    RealtimeSplashRequestEnsureParams.LIZ();
                    if (((AwemeSplashRealtimeModel) AwemeSplashRealtimeAb.LIZIZ.getValue()).getUseGetRequest() == 1) {
                        Object value = SplashAdApiHelper.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        callExecutePost = ((SplashAdApi) value).executeGet(strLJ, params, (String) pairBuildBDNetworkTag.second);
                    } else {
                        Object value2 = SplashAdApiHelper.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        callExecutePost = ((SplashAdApi) value2).executePost(0, strLJ, params, (String) pairBuildBDNetworkTag.second);
                    }
                    SsResponse<String> ssResponseExecute = callExecutePost.execute();
                    HttpRequestInfo httpRequestInfo = (HttpRequestInfo) ssResponseExecute.raw().getExtraInfo();
                    JSONObject jSONObject = new JSONObject();
                    SplashAdRealtimeHelper.LIZ(httpRequestInfo, jSONObject);
                    SplashAdRealtimeManager.LIZ(jSONObject, "net_extra_info");
                    String strBody = ssResponseExecute.body();
                    if (strBody == null) {
                        strBody = "";
                    }
                    List<Header> listHeaders = ssResponseExecute.headers();
                    Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                    Iterator<T> it = listHeaders.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((Header) next).getName().equals("x-tt-logid")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Header header = (Header) next;
                    if (header != null) {
                        Lazy lazy = SplashAdRealtimeManager.LIZ;
                        String value3 = header.getValue();
                        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                        SplashAdRealtimeManager.LIZ(value3, "req_id");
                    }
                    if (strBody.length() > 0) {
                        JSONObject jSONObject2 = new JSONObject(strBody);
                        final JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                        if (jSONObject2.optInt("code") == 0 && jSONObjectOptJSONObject != null) {
                            z = true;
                            if (RealtimeSplashRequestPreloadOpt.LIZ(1, "aweme")) {
                                Map<String, C18YD> map2 = RealtimeSplashRequestOptHelper.LIZ;
                                RealtimeSplashRequestOptHelper.LIZ(1, "aweme", new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper$preloadAfterResponse$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        JSONObject jSONObject3 = jSONObjectOptJSONObject;
                                        try {
                                            ((ArrayList) RealtimeSplashRequestOptHelper.LJI).clear();
                                            C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
                                            C777590UVm.LIZ.getClass();
                                            List listLIZIZ = C1147780frh.LIZIZ(jSONObject3, "splash_ads", AFLambdaS403S0000000_44.get$arr$(9));
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                                            Iterator it2 = listLIZIZ.iterator();
                                            while (it2.hasNext()) {
                                                arrayList.add(((C21333018Tt) it2.next()).LIZ);
                                            }
                                            List listSubList = arrayList.subList(0, ((C21333218Tv) RealtimeSplashRequestPreloadOpt.LIZJ.getValue()).LIZ());
                                            ((ArrayList) RealtimeSplashRequestOptHelper.LJI).addAll(listSubList);
                                            RealtimeSplashRequestOptHelper.LIZLLL(listSubList, AFLambdaS403S0000000_44.get$arr$(10), AFLambdaS459S0000000_44.get$arr$(0));
                                            Result.m1866constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.RealtimeSplashRequestOptHelper$preloadAfterResponse$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                        SplashAdLogger.PICK.i("SplashAdRealtimeHelper", "SplashAdAsyncTask: isSuccess:" + z + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        C18W8 c18w8 = new C18W8();
                        c18w8.LIZIZ = z;
                        c18w8.LIZ = jSONObjectOptJSONObject;
                        objCreateFailure = new C18W6(c18w8);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.SplashAdRealtimeHelper$getRunnableTask$1", "loadRealtimeAd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (C18W6) obj;
            }
        });
        if (c18u1LJFF != null) {
            SplashAdLogger.PICK.i("SplashAdRealtimeHelper", "startRequest: runOnThreadPool");
            ThreadPoolHelper.getIOExecutor().execute(c18u1LJFF);
        }
    }

    public static void LIZLLL() {
        if (!LIZJ()) {
            return;
        }
        SplashAdRealtimeManager.LIZ.getValue().getClass();
        C21340918Wu.LIZ("onSplashFirstView");
        C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
        if (c21339218WdLIZ != null) {
            c21339218WdLIZ.LJIILJJIL = System.currentTimeMillis() - c21339218WdLIZ.LJIILLIIL;
        }
        C21339218Wd c21339218Wd = C21341018Wv.LIZ;
        if (c21339218Wd != null) {
            C565940M1l.LIZJ(5000L, new ARunnableS380S0100000_44(c21339218Wd, 82));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0291 A[EDGE_INSN: B:86:0x0291->B:80:0x0291 BREAK  A[LOOP:0: B:76:0x027f->B:87:?]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a0  */
    /* JADX WARN: Type inference failed for: r0v78, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v84, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(final boolean r14) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper.LIZIZ(boolean):boolean");
    }

    public static void LIZ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo != null) {
            try {
                jSONObject.put("cronet_plugin_install", TTNetInit.getTTNetDepend().isCronetPluginInstalled());
                jSONObject.put("appLevelRequestStart", httpRequestInfo.appLevelRequestStart);
                jSONObject.put("beforeAllInterceptors", httpRequestInfo.beforeAllInterceptors);
                jSONObject.put("requestStart", httpRequestInfo.requestStart);
                jSONObject.put("responseBack", httpRequestInfo.responseBack);
                jSONObject.put("completeReadResponse", httpRequestInfo.completeReadResponse);
                jSONObject.put("requestEnd", httpRequestInfo.requestEnd);
                jSONObject.put("recycleCount", httpRequestInfo.recycleCount);
                jSONObject.put("timing_dns", httpRequestInfo.dnsTime);
                jSONObject.put("timing_connect", httpRequestInfo.connectTime);
                jSONObject.put("timing_ssl", httpRequestInfo.sslTime);
                jSONObject.put("timing_send", httpRequestInfo.sendTime);
                jSONObject.put("timing_waiting", httpRequestInfo.ttfbMs);
                jSONObject.put("timing_receive", httpRequestInfo.receiveTime);
                jSONObject.put("timing_total", httpRequestInfo.totalTime);
                jSONObject.put("timing_isSocketReused", httpRequestInfo.isSocketReused);
                jSONObject.put("timing_totalSendBytes", httpRequestInfo.sentByteCount);
                jSONObject.put("timing_totalReceivedBytes", httpRequestInfo.receivedByteCount);
                jSONObject.put("timing_remoteIP", httpRequestInfo.remoteIp);
                jSONObject.put("native_post_task_start", httpRequestInfo.nativePostTaskStartTime);
                jSONObject.put("native_request_start", httpRequestInfo.nativeRequestStartTime);
                jSONObject.put("native_wait_ctx", httpRequestInfo.nativeWaitContext);
                jSONObject.put("content_type", httpRequestInfo.contentType);
                jSONObject.put("streaming", httpRequestInfo.downloadFile);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.uti.spl59", "geei", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
