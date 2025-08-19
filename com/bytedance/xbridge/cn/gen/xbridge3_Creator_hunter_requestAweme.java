package com.bytedance.xbridge.cn.gen;

import X.C0KVN;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.network.XRequestMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_hunter_requestAweme {
    public static IDLXBridgeMethod create() {
        return new C0KVN() { // from class: X.0KVR
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final C0KVP params = (C0KVP) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XRequestMethod xRequestMethod = new XRequestMethod();
                InterfaceC522440KUd interfaceC522440KUd = new InterfaceC522440KUd() { // from class: X.0KVQ
                    @Override // X.InterfaceC522440KUd
                    public final Map<String, Object> getExtraInfo() {
                        return null;
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Number getMaxLength() {
                        return null;
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Number getStreamLoadType() {
                        return null;
                    }

                    @Override // X.InterfaceC522440KUd
                    public final String getStreamSessionId() {
                        return null;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return params.convert();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final boolean getAddCommonParams() {
                        return params.getAddCommonParams();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Object getBody() {
                        return params.getBody();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final String getBodyType() {
                        return params.getBodyType();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Map<String, Object> getHeader() {
                        return params.getHeader();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final String getMethod() {
                        return params.getMethod();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Map<String, Object> getParams() {
                        return params.getParams();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final String getUrl() {
                        return params.getUrl();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Boolean getUsePrefetch() {
                        return params.getUsePrefetch();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Boolean getUseUIThread() {
                        return params.getUseUIThread();
                    }

                    @Override // X.InterfaceC522440KUd
                    public final Boolean isCustomizedCookie() {
                        return params.isCustomizedCookie();
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return params.toJSON();
                    }
                };
                final C0KVU hunterConfig = params.getHunterConfig();
                xRequestMethod.LIZIZ(interfaceC522440KUd, bridgeContext, new CompletionBlock<C0KPH>(bridgeContext, callback, hunterConfig) { // from class: X.0KVT
                    public final IBDXBridgeContext LIZ;
                    public final CompletionBlock<C0KVS> LIZIZ;
                    public final C0KVU LIZJ;

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                    public final void onRawSuccess(XBaseResultModel xBaseResultModel) {
                        C0KVS c0kvsLIZ;
                        C0KPH c0kph = (C0KPH) xBaseResultModel;
                        CompletionBlock<C0KVS> completionBlock = this.LIZIZ;
                        if (c0kph == null) {
                            c0kvsLIZ = null;
                        } else {
                            c0kvsLIZ = LIZ(c0kph);
                        }
                        completionBlock.onRawSuccess(c0kvsLIZ);
                    }

                    public static C0KVS LIZ(C0KPH c0kph) {
                        C0KVS c0kvs = (C0KVS) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KVS.class));
                        c0kvs.setHttpCode(c0kph.getHttpCode());
                        c0kvs.setClientCode(c0kph.getClientCode());
                        c0kvs.setHeader(c0kph.getHeader());
                        c0kvs.setResponse(c0kph.getResponse());
                        c0kvs.setResponseType(c0kph.getResponseType());
                        c0kvs.setRawResponse(c0kph.getRawResponse());
                        c0kvs.setPrefetchStatus(c0kph.getPrefetchStatus());
                        return c0kvs;
                    }

                    public static Aweme LIZIZ(JSONObject jSONObject) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        try {
                            GsonBuilder gsonBuilder = new GsonBuilder();
                            gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                            return (Aweme) GsonProtectorUtils.fromJson(gsonBuilder.create(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Aweme.class);
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.js.hun9", "tra2taw", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            e.getMessage();
                            return null;
                        }
                    }

                    public static List LIZJ(String str) {
                        try {
                            GsonBuilder gsonBuilder = new GsonBuilder();
                            gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                            return (List) GsonProtectorUtils.fromJson(gsonBuilder.create(), str, new TypeToken<List<? extends Aweme>>() { // from class: X.01lh
                            }.getType());
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.js.hun9", "tra2tawli", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            e.getMessage();
                            return null;
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa A[PHI: r2
                      0x00aa: PHI (r2v4 java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>) = 
                      (r2v1 java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>)
                      (r2v2 java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>)
                      (r2v3 java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>)
                      (r2v5 java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>)
                     binds: [B:59:0x0107, B:57:0x00f6, B:52:0x00dc, B:39:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r11, java.lang.String r12) {
                        /*
                            Method dump skipped, instructions count: 266
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0KVT.onSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel, java.lang.String):void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        this.LIZ = bridgeContext;
                        this.LIZIZ = callback;
                        this.LIZJ = hunterConfig;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                    public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                        C0KVS c0kvsLIZ;
                        C0KPH c0kph = (C0KPH) xBaseResultModel;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock<C0KVS> completionBlock = this.LIZIZ;
                        if (c0kph == null) {
                            c0kvsLIZ = null;
                        } else {
                            c0kvsLIZ = LIZ(c0kph);
                        }
                        completionBlock.onFailure(i, msg, c0kvsLIZ);
                    }
                });
            }
        };
    }
}
