package com.ss.android.ugc.aweme.teen.xbridge.bridge;

import X.AbstractC1021290cZg;
import X.C1021320cZj;
import X.C1023000ccR;
import X.C397801Zt;
import X.InterfaceC1021310cZi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class TeenLoadFeedsMethod extends AbstractC1021290cZg implements StatefulMethod {
    public String d = "";
    public final C397801Zt e = new XBaseResultModel() { // from class: X.01Zt
        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
        public final Map<String, Object> convert() {
            return MapsKt__MapsKt.emptyMap();
        }

        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
        public final JSONObject toJSON() {
            return new JSONObject();
        }
    };
    public final Lazy f = LazyKt__LazyJVMKt.lazy((TeenLoadFeedsMethod$parser$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.teen.xbridge.bridge.TeenLoadFeedsMethod$parser$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(Boolean.TYPE, new JsonDeserializer<Boolean>() { // from class: com.ss.android.ugc.aweme.teen.xbridge.bridge.TeenLoadFeedsMethod$parser$2.1
                /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
                @Override // com.google.gson.JsonDeserializer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Boolean deserialize(com.google.gson.JsonElement r10, java.lang.reflect.Type r11, com.google.gson.JsonDeserializationContext r12) {
                    /*
                        r9 = this;
                        r8 = 1
                        if (r10 == 0) goto Lb
                        int r0 = r10.getAsInt()     // Catch: java.lang.Exception -> L11
                        if (r0 != r8) goto Lb
                        r0 = 1
                        goto Lc
                    Lb:
                        r0 = 0
                    Lc:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L11
                        return r0
                    L11:
                        r0 = move-exception
                        java.lang.String r7 = "c.s.a.u.aw.te.xb.br.TeenLoadFeedsMethod$parser$2$1"
                        java.lang.String r6 = "des2"
                        java.lang.String r5 = "java/lang/Exception"
                        java.lang.String r4 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r6, r5, r4)
                        java.lang.String r1 = "aweme解析尝试Int错误. msg: "
                        java.lang.String r0 = r0.getMessage()
                        java.lang.String r0 = O.O.C(r1, r0)
                        r3 = 4
                        java.lang.String r2 = "TeenLoadFeedsMethod"
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r3, r2, r0)
                        if (r10 == 0) goto L30
                        goto L32
                    L30:
                        r8 = 0
                        goto L38
                    L32:
                        boolean r0 = r10.getAsBoolean()     // Catch: java.lang.Exception -> L3d
                        if (r0 != r8) goto L30
                    L38:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Exception -> L3d
                        return r0
                    L3d:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r6, r5, r4)
                        java.lang.String r1 = "aweme解析尝试Boolean错误. msg: "
                        java.lang.String r0 = r0.getMessage()
                        java.lang.String r0 = O.O.C(r1, r0)
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r3, r2, r0)
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.xbridge.bridge.TeenLoadFeedsMethod$parser$2.AnonymousClass1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                }
            });
            return gsonBuilder.create();
        }
    });

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        CrashlyticsWrapper.log(4, "TeenLoadFeedsMethod", BuildConfig.BUILD_TYPE);
        String reactId = this.d;
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        Map<String, C1023000ccR> map = C1021320cZj.LIZ;
        C1023000ccR c1023000ccR = (C1023000ccR) ((LinkedHashMap) map).get(reactId);
        if (c1023000ccR != null) {
            c1023000ccR.a = c1023000ccR.a;
            List<Aweme> value = c1023000ccR.c.getValue();
            if (value != null) {
                value.clear();
            }
            EventBus eventBus = EventBus.getDefault();
            if (eventBus.isRegistered(c1023000ccR)) {
                eventBus.unregister(c1023000ccR);
            }
        }
        map.remove(reactId);
    }

    public static String LIZJ(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            try {
                for (Object obj : list) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    jSONArray.put(new JSONObject((Map) obj));
                }
            } catch (TypeCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.xb.br.tee24", "litjsonarstr", "kotlin/TypeCastException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("类型转换错误，awemeList中传入的不是Map对象. msg:");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(6, "TeenLoadFeedsMethod", StringBuilderCache.release(sb));
                return null;
            }
        }
        return jSONArray.toString();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        boolean z;
        List<Aweme> arrayList;
        boolean zBooleanValue;
        Aweme[] awemeArr;
        InterfaceC1021310cZi params = (InterfaceC1021310cZi) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String reactId = params.getReactId();
        if (reactId != null && reactId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            CrashlyticsWrapper.log(6, "TeenLoadFeedsMethod", "非法参数！reactId不能为空!");
            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "reactId 不能为空", null, 4, null);
            return;
        }
        try {
            awemeArr = (Aweme[]) ((Gson) this.f.getValue()).fromJson(LIZJ(params.getAwemeList()), Aweme[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.xb.br.tee24", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme解析出错. msg: ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "TeenLoadFeedsMethod", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme解析出错. msg: ");
            sb2.append(e.getMessage());
            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, StringBuilderCache.release(sb2), null, 4, null);
        }
        if (awemeArr != null) {
            arrayList = ArraysKt___ArraysKt.toMutableList(awemeArr);
        } else {
            arrayList = null;
        }
        String str = "";
        if (arrayList != null) {
            for (Aweme aweme : arrayList) {
                String imprId = params.getImprId();
                if (imprId == null) {
                    imprId = "";
                }
                aweme.setRequestId(imprId);
            }
        }
        String reactId2 = params.getReactId();
        if (reactId2 != null) {
            str = reactId2;
        }
        this.d = str;
        C1023000ccR c1023000ccRLIZ = C1021320cZj.LIZ(str);
        if (c1023000ccRLIZ != null) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            Boolean hasMore = params.getHasMore();
            if (hasMore != null) {
                zBooleanValue = hasMore.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean insertBefore = params.getInsertBefore();
            if (insertBefore != null) {
                insertBefore.booleanValue();
            }
            String reactId3 = this.d;
            Intrinsics.checkNotNullParameter(reactId3, "reactId");
            if (!Intrinsics.areEqual(reactId3, c1023000ccRLIZ.a)) {
                c1023000ccRLIZ.a = reactId3;
                List<Aweme> value = c1023000ccRLIZ.c.getValue();
                if (value != null) {
                    value.clear();
                }
            }
            if (c1023000ccRLIZ.c.getValue() == null) {
                c1023000ccRLIZ.c.setValue(new ArrayList());
            }
            c1023000ccRLIZ.b = zBooleanValue;
            if (!arrayList.isEmpty()) {
                List<Aweme> value2 = c1023000ccRLIZ.c.getValue();
                if (value2 != null) {
                    value2.addAll(arrayList);
                }
                c1023000ccRLIZ.e.setValue(0);
            } else if (!zBooleanValue) {
                c1023000ccRLIZ.e.setValue(-1);
            }
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, this.e, null, 2, null);
    }
}
