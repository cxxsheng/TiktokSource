package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AbsSubscribeFeedRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSubscribeFeedRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<SubscribeFeedStatusModel>> getSubscribeFeedAllSceneStatus(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        return requestSubscribeFeedApi$default(this, "SubscribeFeedAllSceneStatus", "/mgplatform/api/apps/feed/get_all_scene_subscribe_status", "GET", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mp_id", mpId)), null, AFLambdaS364S0000000_11.get$arr$(45), 40, null);
    }

    public final Chain<NetResult<SubscribeFeedTemplateModel>> getSubscribeFeedAllSceneTemplate(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        return requestSubscribeFeedApi$default(this, "SubscribeFeedAllSceneTemplate", "/mgplatform/api/apps/feed/request_all_scene_subscribe", "GET", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mp_id", mpId)), null, AFLambdaS364S0000000_11.get$arr$(46), 40, null);
    }

    public final Chain<NetResult<SubscribeFeedSettingInfoModel>> getSubscribeFeedSettingInfo(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        return requestSubscribeFeedApi$default(this, "SubscribeFeedSettingInfo", "/mgplatform/api/apps/feed/get_feed_game_sub_setting_info", "GET", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mp_id", mpId)), null, AFLambdaS364S0000000_11.get$arr$(47), 40, null);
    }

    public final Chain<NetResult<SubscribeFeedStatusModel>> getSubscribeFeedStatus(String mpId, int i) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        return requestSubscribeFeedApi$default(this, "SubscribeFeedStatus", "/mgplatform/api/apps/feed/get_feed_game_subscribe_status", "GET", null, MapsKt__MapsKt.mapOf(TuplesKt.to("mp_id", mpId), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(i))), null, AFLambdaS364S0000000_11.get$arr$(48), 40, null);
    }

    public final Chain<NetResult<SubscribeFeedTemplateModel>> getSubscribeFeedTemplate(String mpId, List<String> contentIds, int i) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(contentIds, "contentIds");
        return requestSubscribeFeedApi$default(this, "SubscribeFeedTemplate", "/mgplatform/api/apps/feed/request_feed_game_subscribe", "GET", null, MapsKt__MapsKt.mapOf(TuplesKt.to("mp_id", mpId), TuplesKt.to("content_ids", CollectionsKt___CollectionsKt.joinToString$default(contentIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(i))), null, AFLambdaS364S0000000_11.get$arr$(49), 40, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.chain.Chain<com.bytedance.bdp.appbase.netapi.base.NetResult<kotlin.Unit>> requestSubscribeFeed(boolean r15, java.lang.String r16, java.lang.Integer r17, java.lang.Boolean r18) throws org.json.JSONException {
        /*
            r14 = this;
            java.lang.String r0 = "mpId"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r15 == 0) goto L18
            java.lang.String r5 = "SubscribeFeed"
        Lb:
            if (r15 == 0) goto L15
            java.lang.String r6 = "/mgplatform/api/apps/feed/subscribe_feed_game"
        Lf:
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            goto L1b
        L15:
            java.lang.String r6 = "/mgplatform/api/apps/feed/unsubscribe_feed_game"
            goto Lf
        L18:
            java.lang.String r5 = "UnSubscribeFeed"
            goto Lb
        L1b:
            java.lang.String r0 = "mp_id"
            r10.put(r0, r1)     // Catch: org.json.JSONException -> L47
            if (r17 == 0) goto L2e
            if (r18 != 0) goto L30
            java.lang.String r1 = "scene"
            int r0 = r17.intValue()     // Catch: org.json.JSONException -> L47
            r10.put(r1, r0)     // Catch: org.json.JSONException -> L47
            goto L6e
        L2e:
            if (r18 == 0) goto L6e
        L30:
            if (r15 == 0) goto L3c
            java.lang.String r1 = "sub_all"
            boolean r0 = r18.booleanValue()     // Catch: org.json.JSONException -> L47
            r10.put(r1, r0)     // Catch: org.json.JSONException -> L47
            goto L6e
        L3c:
            java.lang.String r1 = "un_sub_all"
            boolean r0 = r18.booleanValue()     // Catch: org.json.JSONException -> L47
            r10.put(r1, r0)     // Catch: org.json.JSONException -> L47
            goto L6e
        L47:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.mi.me.net18.apt.m.se.abs98"
            java.lang.String r0 = "resub1fe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "add post params err, "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "AbsSubscribeFeedRequester"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
        L6e:
            java.lang.String r7 = "POST"
            r8 = 0
            r0 = 50
            kotlin.jvm.internal.AFLambdaS364S0000000_11 r11 = kotlin.jvm.internal.AFLambdaS364S0000000_11.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS364S0000000_11 r11 = (kotlin.jvm.internal.AFLambdaS364S0000000_11) r11
            r12 = 24
            r4 = r14
            r9 = r8
            r13 = r8
            com.bytedance.bdp.appbase.chain.Chain r0 = requestSubscribeFeedApi$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSubscribeFeedRequester.requestSubscribeFeed(boolean, java.lang.String, java.lang.Integer, java.lang.Boolean):com.bytedance.bdp.appbase.chain.Chain");
    }

    private final <T> Chain<NetResult<T>> requestSubscribeFeedApi(final String str, final String str2, final String str3, final Map<String, String> map, final Map<String, String> map2, final JSONObject jSONObject, final Function1<? super JSONObject, ? extends T> function1) {
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect(str);
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask(str);
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnTask(builderBuildTask);
        return (Chain<NetResult<T>>) chainCreate.map(new Function2<Flow, Object, NetResult<T>>() { // from class: com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSubscribeFeedRequester.requestSubscribeFeedApi.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Flow flow, Object obj) {
                NetResult<?> netResult;
                Flow map3 = flow;
                Intrinsics.checkNotNullParameter(map3, "$this$map");
                try {
                    String gameHostUrl = AbsSubscribeFeedRequester.this.getGameHostUrl(str);
                    AbsSubscribeFeedRequester.this.stageStartUp(reqInfoCollect, gameHostUrl, str2);
                    Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path(str2);
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        builderPath.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod(str3);
                    bdpRequest.addHeader("Content-Type", "application/json");
                    Iterator<T> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        bdpRequest.addHeader((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    bdpRequest.setData(AbsSubscribeFeedRequester.this.postJsonToBytes(jSONObject, bdpRequest));
                    AbsSubscribeFeedRequester.this.stageRequest(reqInfoCollect, map2, bdpRequest);
                    BdpResponse bdpResponseDoRequest = AbsSubscribeFeedRequester.this.doRequest(str, bdpRequest);
                    AbsSubscribeFeedRequester.this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                        int i = jSONObject2.getInt("err_no");
                        if (i == 0) {
                            T tInvoke = function1.invoke(jSONObject2.optJSONObject("data"));
                            ErrorCode errorCode = DefLocalErrorCode.success;
                            netResult = new NetResult<>(tInvoke, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                        } else {
                            netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), AbsSubscribeFeedRequester.this.createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_msg"), null, null));
                        }
                    } else {
                        AbsSubscribeFeedRequester absSubscribeFeedRequester = AbsSubscribeFeedRequester.this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absSubscribeFeedRequester.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                } finally {
                    try {
                        AbsSubscribeFeedRequester.this.stageFinish(reqInfoCollect, netResult, "");
                        return netResult;
                    } catch (Throwable th) {
                    }
                }
                AbsSubscribeFeedRequester.this.stageFinish(reqInfoCollect, netResult, "");
                return netResult;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Chain requestSubscribeFeedApi$default(AbsSubscribeFeedRequester absSubscribeFeedRequester, String str, String str2, String str3, Map map, Map map2, JSONObject jSONObject, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                map = MapsKt__MapsKt.emptyMap();
            }
            if ((i & 16) != 0) {
                map2 = MapsKt__MapsKt.emptyMap();
            }
            if ((i & 32) != 0) {
                jSONObject = new JSONObject();
            }
            return absSubscribeFeedRequester.requestSubscribeFeedApi(str, str2, str3, map, map2, jSONObject, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestSubscribeFeedApi");
    }
}
