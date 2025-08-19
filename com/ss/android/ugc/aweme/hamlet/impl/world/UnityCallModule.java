package com.ss.android.ugc.aweme.hamlet.impl.world;

import X.C0OED;
import X.C12QL;
import X.C12QP;
import X.C12R8;
import X.C19762912Dw;
import X.C19787912Nm;
import X.C19794512Qa;
import X.C19797912Ri;
import X.C19800512Si;
import X.C405550FoU;
import X.C460260HuX;
import X.C460270HuY;
import X.InterfaceC19801012Sn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.ExpandCallback;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.ss.android.ugc.aweme.hamlet.impl.net.unity.HamletUnityRetrofitApi;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.android.ugc.aweme.hamlet.impl.view.GameShellView;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class UnityCallModule implements IVBridgeModule {
    public final String tag = "UnityCallModule";

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return "tunnel_unity_native";
    }

    public final String getTag() {
        return this.tag;
    }

    @VBridgeMethod(callName = "unityInitEnd")
    public final void unityInitEnd() {
        C405550FoU.LIZJ("launch_unity", null);
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.tag, "unityInitEnd");
        C12R8.LJFF();
        C12QL.LIZ.LIZJ("unityInitEnd", null);
    }

    @VBridgeMethod(callName = "getEnvInfo")
    public final void getEnvInfo(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C405550FoU.LIZ("launch_unity", "getEnvInfo", null);
        WorldTechMonitor.enterRoomFlow(0, "get_envInfo_dy", null);
        C19794512Qa.LIZ();
        C12QL.LIZ.LIZJ("getEnvInfo", null);
        JSONObject param = context.getBridgeMsg().getParam();
        boolean zOptBoolean = true;
        if (param != null) {
            zOptBoolean = param.optBoolean("unity_recorder_compact", true);
        }
        C19762912Dw.LJFF = zOptBoolean;
    }

    @VBridgeMethod(callName = "getTestEnterParam")
    public final void getTestEnterParam(@VBridgeParam VBridgeContext vBridgeContext) throws JSONException {
        C19787912Nm c19787912Nm;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.tag, "getTestEnterParam");
        JSONObject jSONObject = new JSONObject();
        if (DebugHelper.LIZ() && (c19787912Nm = DebugHelper.LJIILLIIL) != null) {
            jSONObject.put("uid", c19787912Nm.LIZ);
            jSONObject.put("roomId", c19787912Nm.LIZIZ);
            jSONObject.put("serverAddress", c19787912Nm.LIZJ);
            jSONObject.put("serverId", c19787912Nm.LIZLLL);
            jSONObject.put("worldId", c19787912Nm.LJ);
            jSONObject.put("bundleUrl", c19787912Nm.LJFF);
            jSONObject.put("assetName", c19787912Nm.LJI);
            jSONObject.put("bundleName", c19787912Nm.LJII);
        }
        if (vBridgeContext != null) {
            vBridgeContext.callBackResult(jSONObject);
        }
    }

    @VBridgeMethod(callName = "queryScreenSize")
    public final void queryScreenSize(@VBridgeParam VBridgeContext vBridgeContext) {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.tag, "queryScreenSize");
        if (vBridgeContext != null) {
            WorldActivity worldActivity = C12R8.LIZJ;
            Map mapMapOf = null;
            GameShellView gameShellView = null;
            if (worldActivity != null) {
                Pair[] pairArr = new Pair[2];
                GameShellView gameShellView2 = worldActivity.b;
                if (gameShellView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                    gameShellView2 = null;
                }
                pairArr[0] = TuplesKt.to("width", Integer.valueOf(gameShellView2.getWidth()));
                GameShellView gameShellView3 = worldActivity.b;
                if (gameShellView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                } else {
                    gameShellView = gameShellView3;
                }
                pairArr[1] = TuplesKt.to("height", Integer.valueOf(gameShellView.getHeight()));
                mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            }
            vBridgeContext.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("size", mapMapOf)));
        }
    }

    @VBridgeMethod(callName = "syncUnityWorldState")
    public final void syncUnityWorldState(@VBridgeParam(optional = true, value = "state") Map<String, ? extends Object> map, @VBridgeParam(optional = true, value = "commonParams") Map<String, ? extends Object> map2) {
        Lazy lazy = LogUtil.LIZ;
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncUnityWorldState:");
        sb.append(map);
        sb.append(",commonParams:");
        sb.append(map2);
        LogUtil.LIZ(str, StringBuilderCache.release(sb));
        if (map != null && !map.isEmpty()) {
            C0OED.LIZ.LIZ(map);
        }
        if (map2 != null && !map2.isEmpty()) {
            C12QP.LIZ.LIZ(map2);
        }
    }

    @VBridgeMethod(callName = "getHamletSettings")
    public final void getHamletSettings(@VBridgeParam("settingsKey") String key, @VBridgeParam VBridgeContext vBridgeContext) {
        Collection<Object> collectionValues;
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = LogUtil.LIZ;
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHamletSettings:");
        sb.append(key);
        LogUtil.LIZ(str, StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> settings = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getSettings(CollectionsKt__CollectionsKt.arrayListOf(key));
        if (settings != null && (collectionValues = settings.values()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(collectionValues)) != null) {
            linkedHashMap.put(key, objFirstOrNull);
        }
        if (vBridgeContext != null) {
            vBridgeContext.callBackResult(linkedHashMap);
        }
    }

    @VBridgeMethod(callName = "UnityCallToFe")
    public final void unityCallToFe(@VBridgeParam("funcName") String funcName, @VBridgeParam(optional = true, value = "param") JSONObject jSONObject, @VBridgeParam final VBridgeContext context) {
        Map mapLJI;
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = VBridgeManager.TUNNEL_FE;
        VBridgeCallback vBridgeCallback = null;
        if (jSONObject == null) {
            mapLJI = null;
        } else {
            mapLJI = C19800512Si.LJI(jSONObject);
        }
        if (context.needCallback()) {
            vBridgeCallback = new VBridgeCallback() { // from class: X.12Rt
                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onTimeout() {
                }

                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onSuccess(JSONObject jSONObject2) {
                    context.callBackResult(jSONObject2);
                }

                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onFailed(int i, String str2) {
                    context.callBackFailed(i, str2);
                }
            };
        }
        VBridgeManager.call(str, funcName, mapLJI, vBridgeCallback);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.12S0] */
    @VBridgeMethod(callName = "httpRequest")
    public final void httpRequest(@VBridgeParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String path, @VBridgeParam(optional = true, value = "parameter") JSONObject jSONObject, @VBridgeParam(optional = true, value = "header") JSONObject jSONObject2, @VBridgeParam("method") String method, @VBridgeParam final VBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Map<String, Object> map = new HashMap<>();
        HashMap map2 = new HashMap();
        if (jSONObject != null) {
            map = C19800512Si.LIZIZ(jSONObject);
        }
        if (jSONObject2 != null) {
            for (Map.Entry entry : ((LinkedHashMap) C19800512Si.LJI(jSONObject2)).entrySet()) {
                map2.put(entry.getKey(), entry.getValue().toString());
            }
        }
        final ?? r4 = new InterfaceC19801012Sn() { // from class: X.12S0
            @Override // X.InterfaceC19801012Sn
            public final void onSuccess(JSONObject jSONObject3) {
                bridgeContext.callBackResult(jSONObject3);
            }

            @Override // X.InterfaceC19801012Sn
            public final void onFailure(int i, String str) {
                bridgeContext.callBackFailed(i, str);
            }
        };
        method.getClass();
        switch (method.hashCode()) {
            case 79599:
                if (method.equals("PUT")) {
                    C460270HuY c460270HuYLIZIZ = C460260HuX.LIZIZ(map, map2);
                    Call<String> callDoPut = ((HamletUnityRetrofitApi) C19797912Ri.LIZIZ.create(HamletUnityRetrofitApi.class)).doPut(path, c460270HuYLIZIZ.LIZ, c460270HuYLIZIZ.LIZIZ);
                    WorldTechMonitor.netApiRequest(callDoPut);
                    callDoPut.enqueue(new ExpandCallback<String>() { // from class: X.12Sj
                        @Override // com.bytedance.retrofit2.ExpandCallback
                        public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onFailure(Call<String> call, Throwable th) throws JSONException {
                            String url;
                            InterfaceC19801012Sn interfaceC19801012Sn = r4;
                            String message = th.getMessage();
                            try {
                                url = call.request().getUrl();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                                url = null;
                            }
                            Lazy lazy = LogUtil.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailure, url:");
                            sb.append(url);
                            sb.append(", throwable:");
                            sb.append(message);
                            LogUtil.LIZIZ("HamletUnityNet", StringBuilderCache.release(sb));
                            C460260HuX.LIZJ(-9999, url, message, "");
                            if (interfaceC19801012Sn != null) {
                                interfaceC19801012Sn.onFailure(-9999, message);
                            }
                            WorldTechMonitor.netApiError(call, th);
                        }

                        @Override // com.bytedance.retrofit2.ExpandCallback
                        public final void onAsyncResponse(Call<String> call, final SsResponse<String> ssResponse) throws JSONException {
                            String url;
                            Header firstHeader;
                            final InterfaceC19801012Sn interfaceC19801012Sn = r4;
                            String method2 = null;
                            try {
                                url = call.request().getUrl();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                                url = null;
                            }
                            try {
                                method2 = call.request().getMethod();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getMethodFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            String value = "";
                            if (ssResponse == null) {
                                LogUtil.LIZIZ("HamletUnityNet", "onResponse ssResponse == null");
                                C460260HuX.LIZJ(-6001, url, "ssResponse == null", "");
                                if (interfaceC19801012Sn != null) {
                                    HamletPool.LIZJ(new Runnable() { // from class: X.12Sl
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            interfaceC19801012Sn.onFailure(-6001, "ssResponse == null");
                                        }
                                    });
                                }
                            } else {
                                boolean zIsSuccessful = ssResponse.isSuccessful();
                                final int iCode = ssResponse.code();
                                String strBody = ssResponse.body();
                                if (C12TL.LIZJ()) {
                                    Lazy lazy = LogUtil.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(url);
                                    sb.append(" onResponse, method:");
                                    sb.append(method2);
                                    sb.append(", code:");
                                    sb.append(iCode);
                                    sb.append("\n header: ");
                                    sb.append(ssResponse.headers());
                                    LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(url);
                                    sb2.append(" rawData: ");
                                    sb2.append(strBody);
                                    LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb2));
                                }
                                if (!zIsSuccessful) {
                                    if (ssResponse.raw() != null) {
                                        String url2 = ssResponse.raw().getUrl();
                                        int iCode2 = ssResponse.code();
                                        String reason = ssResponse.raw().getReason();
                                        Response responseRaw = ssResponse.raw();
                                        if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("X-Tt-Logid")) != null) {
                                            value = firstHeader.getValue();
                                        }
                                        C460260HuX.LIZJ(iCode2, url2, reason, value);
                                    }
                                    if (interfaceC19801012Sn != null) {
                                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sk
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                InterfaceC19801012Sn interfaceC19801012Sn2 = interfaceC19801012Sn;
                                                int iCode3 = ssResponse.code();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("response failed: http status code = ");
                                                sb3.append(iCode);
                                                interfaceC19801012Sn2.onFailure(iCode3, StringBuilderCache.release(sb3));
                                            }
                                        });
                                    }
                                } else if (interfaceC19801012Sn != null) {
                                    try {
                                        final JSONObject jSONObject3 = new JSONObject(strBody);
                                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sm
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                interfaceC19801012Sn.onSuccess(jSONObject3);
                                            }
                                        });
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "handleOnResponse", "java/lang/Throwable", ProfileManager.VERSION);
                                        LogUtil.LIZJ("HamletUnityNet", "handleOnResponse, parse error", th3);
                                    }
                                }
                            }
                            WorldTechMonitor.netApiResponseString(call, ssResponse);
                        }
                    });
                    return;
                }
                break;
            case 2461856:
                if (method.equals("POST")) {
                    C460270HuY c460270HuYLIZIZ2 = C460260HuX.LIZIZ(map, map2);
                    Call<String> callDoPost = ((HamletUnityRetrofitApi) C19797912Ri.LIZIZ.create(HamletUnityRetrofitApi.class)).doPost(path, c460270HuYLIZIZ2.LIZ, c460270HuYLIZIZ2.LIZIZ);
                    WorldTechMonitor.netApiRequest(callDoPost);
                    callDoPost.enqueue(new ExpandCallback<String>() { // from class: X.12Sj
                        @Override // com.bytedance.retrofit2.ExpandCallback
                        public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onFailure(Call<String> call, Throwable th) throws JSONException {
                            String url;
                            InterfaceC19801012Sn interfaceC19801012Sn = r4;
                            String message = th.getMessage();
                            try {
                                url = call.request().getUrl();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                                url = null;
                            }
                            Lazy lazy = LogUtil.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailure, url:");
                            sb.append(url);
                            sb.append(", throwable:");
                            sb.append(message);
                            LogUtil.LIZIZ("HamletUnityNet", StringBuilderCache.release(sb));
                            C460260HuX.LIZJ(-9999, url, message, "");
                            if (interfaceC19801012Sn != null) {
                                interfaceC19801012Sn.onFailure(-9999, message);
                            }
                            WorldTechMonitor.netApiError(call, th);
                        }

                        @Override // com.bytedance.retrofit2.ExpandCallback
                        public final void onAsyncResponse(Call<String> call, final SsResponse ssResponse) throws JSONException {
                            String url;
                            Header firstHeader;
                            final InterfaceC19801012Sn interfaceC19801012Sn = r4;
                            String method2 = null;
                            try {
                                url = call.request().getUrl();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                                url = null;
                            }
                            try {
                                method2 = call.request().getMethod();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getMethodFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            String value = "";
                            if (ssResponse == null) {
                                LogUtil.LIZIZ("HamletUnityNet", "onResponse ssResponse == null");
                                C460260HuX.LIZJ(-6001, url, "ssResponse == null", "");
                                if (interfaceC19801012Sn != null) {
                                    HamletPool.LIZJ(new Runnable() { // from class: X.12Sl
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            interfaceC19801012Sn.onFailure(-6001, "ssResponse == null");
                                        }
                                    });
                                }
                            } else {
                                boolean zIsSuccessful = ssResponse.isSuccessful();
                                final int iCode = ssResponse.code();
                                String strBody = ssResponse.body();
                                if (C12TL.LIZJ()) {
                                    Lazy lazy = LogUtil.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(url);
                                    sb.append(" onResponse, method:");
                                    sb.append(method2);
                                    sb.append(", code:");
                                    sb.append(iCode);
                                    sb.append("\n header: ");
                                    sb.append(ssResponse.headers());
                                    LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(url);
                                    sb2.append(" rawData: ");
                                    sb2.append(strBody);
                                    LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb2));
                                }
                                if (!zIsSuccessful) {
                                    if (ssResponse.raw() != null) {
                                        String url2 = ssResponse.raw().getUrl();
                                        int iCode2 = ssResponse.code();
                                        String reason = ssResponse.raw().getReason();
                                        Response responseRaw = ssResponse.raw();
                                        if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("X-Tt-Logid")) != null) {
                                            value = firstHeader.getValue();
                                        }
                                        C460260HuX.LIZJ(iCode2, url2, reason, value);
                                    }
                                    if (interfaceC19801012Sn != null) {
                                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sk
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                InterfaceC19801012Sn interfaceC19801012Sn2 = interfaceC19801012Sn;
                                                int iCode3 = ssResponse.code();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("response failed: http status code = ");
                                                sb3.append(iCode);
                                                interfaceC19801012Sn2.onFailure(iCode3, StringBuilderCache.release(sb3));
                                            }
                                        });
                                    }
                                } else if (interfaceC19801012Sn != null) {
                                    try {
                                        final JSONObject jSONObject3 = new JSONObject(strBody);
                                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sm
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                interfaceC19801012Sn.onSuccess(jSONObject3);
                                            }
                                        });
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "handleOnResponse", "java/lang/Throwable", ProfileManager.VERSION);
                                        LogUtil.LIZJ("HamletUnityNet", "handleOnResponse, parse error", th3);
                                    }
                                }
                            }
                            WorldTechMonitor.netApiResponseString(call, ssResponse);
                        }
                    });
                    return;
                }
                break;
            case 2012838315:
                if (method.equals("DELETE")) {
                    C460270HuY c460270HuYLIZIZ3 = C460260HuX.LIZIZ(map, map2);
                    Call<String> callDoDelete = ((HamletUnityRetrofitApi) C19797912Ri.LIZIZ.create(HamletUnityRetrofitApi.class)).doDelete(path, c460270HuYLIZIZ3.LIZ, c460270HuYLIZIZ3.LIZIZ);
                    WorldTechMonitor.netApiRequest(callDoDelete);
                    callDoDelete.enqueue(new ExpandCallback<String>() { // from class: X.12Sj
                        @Override // com.bytedance.retrofit2.ExpandCallback
                        public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onFailure(Call<String> call, Throwable th) throws JSONException {
                            String url;
                            InterfaceC19801012Sn interfaceC19801012Sn = r4;
                            String message = th.getMessage();
                            try {
                                url = call.request().getUrl();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                                url = null;
                            }
                            Lazy lazy = LogUtil.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailure, url:");
                            sb.append(url);
                            sb.append(", throwable:");
                            sb.append(message);
                            LogUtil.LIZIZ("HamletUnityNet", StringBuilderCache.release(sb));
                            C460260HuX.LIZJ(-9999, url, message, "");
                            if (interfaceC19801012Sn != null) {
                                interfaceC19801012Sn.onFailure(-9999, message);
                            }
                            WorldTechMonitor.netApiError(call, th);
                        }

                        @Override // com.bytedance.retrofit2.ExpandCallback
                        public final void onAsyncResponse(Call<String> call, final SsResponse ssResponse) throws JSONException {
                            String url;
                            Header firstHeader;
                            final InterfaceC19801012Sn interfaceC19801012Sn = r4;
                            String method2 = null;
                            try {
                                url = call.request().getUrl();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                                url = null;
                            }
                            try {
                                method2 = call.request().getMethod();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getMethodFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            String value = "";
                            if (ssResponse == null) {
                                LogUtil.LIZIZ("HamletUnityNet", "onResponse ssResponse == null");
                                C460260HuX.LIZJ(-6001, url, "ssResponse == null", "");
                                if (interfaceC19801012Sn != null) {
                                    HamletPool.LIZJ(new Runnable() { // from class: X.12Sl
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            interfaceC19801012Sn.onFailure(-6001, "ssResponse == null");
                                        }
                                    });
                                }
                            } else {
                                boolean zIsSuccessful = ssResponse.isSuccessful();
                                final int iCode = ssResponse.code();
                                String strBody = ssResponse.body();
                                if (C12TL.LIZJ()) {
                                    Lazy lazy = LogUtil.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(url);
                                    sb.append(" onResponse, method:");
                                    sb.append(method2);
                                    sb.append(", code:");
                                    sb.append(iCode);
                                    sb.append("\n header: ");
                                    sb.append(ssResponse.headers());
                                    LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(url);
                                    sb2.append(" rawData: ");
                                    sb2.append(strBody);
                                    LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb2));
                                }
                                if (!zIsSuccessful) {
                                    if (ssResponse.raw() != null) {
                                        String url2 = ssResponse.raw().getUrl();
                                        int iCode2 = ssResponse.code();
                                        String reason = ssResponse.raw().getReason();
                                        Response responseRaw = ssResponse.raw();
                                        if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("X-Tt-Logid")) != null) {
                                            value = firstHeader.getValue();
                                        }
                                        C460260HuX.LIZJ(iCode2, url2, reason, value);
                                    }
                                    if (interfaceC19801012Sn != null) {
                                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sk
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                InterfaceC19801012Sn interfaceC19801012Sn2 = interfaceC19801012Sn;
                                                int iCode3 = ssResponse.code();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("response failed: http status code = ");
                                                sb3.append(iCode);
                                                interfaceC19801012Sn2.onFailure(iCode3, StringBuilderCache.release(sb3));
                                            }
                                        });
                                    }
                                } else if (interfaceC19801012Sn != null) {
                                    try {
                                        final JSONObject jSONObject3 = new JSONObject(strBody);
                                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sm
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                interfaceC19801012Sn.onSuccess(jSONObject3);
                                            }
                                        });
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "handleOnResponse", "java/lang/Throwable", ProfileManager.VERSION);
                                        LogUtil.LIZJ("HamletUnityNet", "handleOnResponse, parse error", th3);
                                    }
                                }
                            }
                            WorldTechMonitor.netApiResponseString(call, ssResponse);
                        }
                    });
                    return;
                }
                break;
        }
        Call<String> callDoGet = ((HamletUnityRetrofitApi) C19797912Ri.LIZIZ.create(HamletUnityRetrofitApi.class)).doGet(path, map, C460260HuX.LIZ(map2), null);
        WorldTechMonitor.netApiRequest(callDoGet);
        callDoGet.enqueue(new ExpandCallback<String>() { // from class: X.12Sj
            @Override // com.bytedance.retrofit2.ExpandCallback
            public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<String> call, Throwable th) throws JSONException {
                String url;
                InterfaceC19801012Sn interfaceC19801012Sn = r4;
                String message = th.getMessage();
                try {
                    url = call.request().getUrl();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                    url = null;
                }
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailure, url:");
                sb.append(url);
                sb.append(", throwable:");
                sb.append(message);
                LogUtil.LIZIZ("HamletUnityNet", StringBuilderCache.release(sb));
                C460260HuX.LIZJ(-9999, url, message, "");
                if (interfaceC19801012Sn != null) {
                    interfaceC19801012Sn.onFailure(-9999, message);
                }
                WorldTechMonitor.netApiError(call, th);
            }

            @Override // com.bytedance.retrofit2.ExpandCallback
            public final void onAsyncResponse(Call<String> call, final SsResponse ssResponse) throws JSONException {
                String url;
                Header firstHeader;
                final InterfaceC19801012Sn interfaceC19801012Sn = r4;
                String method2 = null;
                try {
                    url = call.request().getUrl();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getUrlFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                    url = null;
                }
                try {
                    method2 = call.request().getMethod();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "getMethodFromCall", "java/lang/Throwable", ProfileManager.VERSION);
                }
                String value = "";
                if (ssResponse == null) {
                    LogUtil.LIZIZ("HamletUnityNet", "onResponse ssResponse == null");
                    C460260HuX.LIZJ(-6001, url, "ssResponse == null", "");
                    if (interfaceC19801012Sn != null) {
                        HamletPool.LIZJ(new Runnable() { // from class: X.12Sl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC19801012Sn.onFailure(-6001, "ssResponse == null");
                            }
                        });
                    }
                } else {
                    boolean zIsSuccessful = ssResponse.isSuccessful();
                    final int iCode = ssResponse.code();
                    String strBody = ssResponse.body();
                    if (C12TL.LIZJ()) {
                        Lazy lazy = LogUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(url);
                        sb.append(" onResponse, method:");
                        sb.append(method2);
                        sb.append(", code:");
                        sb.append(iCode);
                        sb.append("\n header: ");
                        sb.append(ssResponse.headers());
                        LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(url);
                        sb2.append(" rawData: ");
                        sb2.append(strBody);
                        LogUtil.LIZ("HamletUnityNet", StringBuilderCache.release(sb2));
                    }
                    if (!zIsSuccessful) {
                        if (ssResponse.raw() != null) {
                            String url2 = ssResponse.raw().getUrl();
                            int iCode2 = ssResponse.code();
                            String reason = ssResponse.raw().getReason();
                            Response responseRaw = ssResponse.raw();
                            if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("X-Tt-Logid")) != null) {
                                value = firstHeader.getValue();
                            }
                            C460260HuX.LIZJ(iCode2, url2, reason, value);
                        }
                        if (interfaceC19801012Sn != null) {
                            HamletPool.LIZJ(new Runnable() { // from class: X.12Sk
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC19801012Sn interfaceC19801012Sn2 = interfaceC19801012Sn;
                                    int iCode3 = ssResponse.code();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("response failed: http status code = ");
                                    sb3.append(iCode);
                                    interfaceC19801012Sn2.onFailure(iCode3, StringBuilderCache.release(sb3));
                                }
                            });
                        }
                    } else if (interfaceC19801012Sn != null) {
                        try {
                            final JSONObject jSONObject3 = new JSONObject(strBody);
                            HamletPool.LIZJ(new Runnable() { // from class: X.12Sm
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC19801012Sn.onSuccess(jSONObject3);
                                }
                            });
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ham.im.ne.unity.HamletUnityNet", "handleOnResponse", "java/lang/Throwable", ProfileManager.VERSION);
                            LogUtil.LIZJ("HamletUnityNet", "handleOnResponse, parse error", th3);
                        }
                    }
                }
                WorldTechMonitor.netApiResponseString(call, ssResponse);
            }
        });
    }
}
