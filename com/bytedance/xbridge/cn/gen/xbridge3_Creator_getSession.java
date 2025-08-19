package com.bytedance.xbridge.cn.gen;

import X.AbstractC513901sc;
import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.groupon.session.SessionParamsType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_getSession {
    public static IDLXBridgeMethod create() {
        return new AbstractC513901sc() { // from class: X.01tR
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Map<String, Object> mapLIZ;
                HashMap<String, Object> mapLIZIZ;
                Map<String, Object> mapLIZ2;
                Map<String, Object> mapLIZ3;
                Map<String, Object> mapLIZ4;
                Map<String, Object> mapLIZ5;
                InterfaceC518101tI params = (InterfaceC518101tI) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC513901sc() { // from class: X.01tH
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC518101tI params2, CompletionBlock<InterfaceC505201rD> callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            if (TextUtils.isEmpty(params2.getRootId())) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "rootSessionId is null", null, 4, null);
                                return;
                            }
                            String key = params2.getRootId();
                            Intrinsics.checkNotNullParameter(key, "key");
                            if (C518301tK.LIZ.get(key) != null) {
                                Map map = null;
                                if (params2.getKey() != null) {
                                    if (TextUtils.isEmpty(params2.getSessionId())) {
                                        CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "sessionId is null", null, 4, null);
                                        return;
                                    }
                                    HashMap map2 = new HashMap();
                                    String sessionId = params2.getSessionId();
                                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, new InterfaceC505201rD(map2) { // from class: X.01bA
                                        public Number LIZ = 1;
                                        public Map<String, ? extends Object> LIZIZ;

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                        public final Map<String, Object> convert() {
                                            return this.LIZIZ;
                                        }

                                        @Override // X.InterfaceC505201rD
                                        public final Number getCode() {
                                            return this.LIZ;
                                        }

                                        @Override // X.InterfaceC505201rD
                                        public final Map<String, Object> getResult() {
                                            return this.LIZIZ;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                        public final JSONObject toJSON() {
                                            return new JSONObject(this.LIZIZ);
                                        }

                                        @Override // X.InterfaceC505201rD
                                        public final void setCode(Number number) {
                                            this.LIZ = number;
                                        }

                                        @Override // X.InterfaceC505201rD
                                        public final void setResult(Map<String, ? extends Object> map3) {
                                            this.LIZIZ = map3;
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                        {
                                            ?? EmptyMap;
                                            Object value;
                                            Object value2;
                                            if (map2 != null) {
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                for (Map.Entry entry : ((HashMap) map2).entrySet()) {
                                                    Object key2 = entry.getKey();
                                                    if ((key2 instanceof String) && (value2 = entry.getValue()) != null) {
                                                        linkedHashMap.put(key2, value2);
                                                    }
                                                }
                                                EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                    Object key3 = entry2.getKey();
                                                    if (entry2.getValue() instanceof XBaseModel) {
                                                        Object value3 = entry2.getValue();
                                                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                        value = ((XBaseModel) value3).convert();
                                                        if (value == null) {
                                                            value = MapsKt__MapsKt.emptyMap();
                                                        }
                                                    } else {
                                                        value = entry2.getValue();
                                                    }
                                                    EmptyMap.put(key3, value);
                                                }
                                            } else {
                                                EmptyMap = MapsKt__MapsKt.emptyMap();
                                            }
                                            this.LIZIZ = EmptyMap;
                                        }
                                    }, null, 2, null);
                                    return;
                                }
                                String type = params2.getType();
                                if (type != null) {
                                    if (Intrinsics.areEqual(type, SessionParamsType.TRACK_PARAMS.toString())) {
                                        String sessionId2 = params2.getSessionId();
                                        Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, new InterfaceC505201rD(map) { // from class: X.01bA
                                            public Number LIZ = 1;
                                            public Map<String, ? extends Object> LIZIZ;

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final Map<String, Object> convert() {
                                                return this.LIZIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Number getCode() {
                                                return this.LIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Map<String, Object> getResult() {
                                                return this.LIZIZ;
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final JSONObject toJSON() {
                                                return new JSONObject(this.LIZIZ);
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setCode(Number number) {
                                                this.LIZ = number;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setResult(Map<String, ? extends Object> map3) {
                                                this.LIZIZ = map3;
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                            {
                                                ?? EmptyMap;
                                                Object value;
                                                Object value2;
                                                if (map != null) {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                                        Object key2 = entry.getKey();
                                                        if ((key2 instanceof String) && (value2 = entry.getValue()) != null) {
                                                            linkedHashMap.put(key2, value2);
                                                        }
                                                    }
                                                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                        Object key3 = entry2.getKey();
                                                        if (entry2.getValue() instanceof XBaseModel) {
                                                            Object value3 = entry2.getValue();
                                                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                            value = ((XBaseModel) value3).convert();
                                                            if (value == null) {
                                                                value = MapsKt__MapsKt.emptyMap();
                                                            }
                                                        } else {
                                                            value = entry2.getValue();
                                                        }
                                                        EmptyMap.put(key3, value);
                                                    }
                                                } else {
                                                    EmptyMap = MapsKt__MapsKt.emptyMap();
                                                }
                                                this.LIZIZ = EmptyMap;
                                            }
                                        }, null, 2, null);
                                        return;
                                    } else if (Intrinsics.areEqual(type, SessionParamsType.SCHEMA_PARAMS.toString())) {
                                        String sessionId3 = params2.getSessionId();
                                        Intrinsics.checkNotNullParameter(sessionId3, "sessionId");
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, new InterfaceC505201rD(map) { // from class: X.01bA
                                            public Number LIZ = 1;
                                            public Map<String, ? extends Object> LIZIZ;

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final Map<String, Object> convert() {
                                                return this.LIZIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Number getCode() {
                                                return this.LIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Map<String, Object> getResult() {
                                                return this.LIZIZ;
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final JSONObject toJSON() {
                                                return new JSONObject(this.LIZIZ);
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setCode(Number number) {
                                                this.LIZ = number;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setResult(Map<String, ? extends Object> map3) {
                                                this.LIZIZ = map3;
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                            {
                                                ?? EmptyMap;
                                                Object value;
                                                Object value2;
                                                if (map != null) {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                                        Object key2 = entry.getKey();
                                                        if ((key2 instanceof String) && (value2 = entry.getValue()) != null) {
                                                            linkedHashMap.put(key2, value2);
                                                        }
                                                    }
                                                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                        Object key3 = entry2.getKey();
                                                        if (entry2.getValue() instanceof XBaseModel) {
                                                            Object value3 = entry2.getValue();
                                                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                            value = ((XBaseModel) value3).convert();
                                                            if (value == null) {
                                                                value = MapsKt__MapsKt.emptyMap();
                                                            }
                                                        } else {
                                                            value = entry2.getValue();
                                                        }
                                                        EmptyMap.put(key3, value);
                                                    }
                                                } else {
                                                    EmptyMap = MapsKt__MapsKt.emptyMap();
                                                }
                                                this.LIZIZ = EmptyMap;
                                            }
                                        }, null, 2, null);
                                        return;
                                    } else if (Intrinsics.areEqual(type, SessionParamsType.EXTRA_PARAMS.toString())) {
                                        String sessionId4 = params2.getSessionId();
                                        Intrinsics.checkNotNullParameter(sessionId4, "sessionId");
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, new InterfaceC505201rD(map) { // from class: X.01bA
                                            public Number LIZ = 1;
                                            public Map<String, ? extends Object> LIZIZ;

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final Map<String, Object> convert() {
                                                return this.LIZIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Number getCode() {
                                                return this.LIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Map<String, Object> getResult() {
                                                return this.LIZIZ;
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final JSONObject toJSON() {
                                                return new JSONObject(this.LIZIZ);
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setCode(Number number) {
                                                this.LIZ = number;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setResult(Map<String, ? extends Object> map3) {
                                                this.LIZIZ = map3;
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                            {
                                                ?? EmptyMap;
                                                Object value;
                                                Object value2;
                                                if (map != null) {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                                        Object key2 = entry.getKey();
                                                        if ((key2 instanceof String) && (value2 = entry.getValue()) != null) {
                                                            linkedHashMap.put(key2, value2);
                                                        }
                                                    }
                                                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                        Object key3 = entry2.getKey();
                                                        if (entry2.getValue() instanceof XBaseModel) {
                                                            Object value3 = entry2.getValue();
                                                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                            value = ((XBaseModel) value3).convert();
                                                            if (value == null) {
                                                                value = MapsKt__MapsKt.emptyMap();
                                                            }
                                                        } else {
                                                            value = entry2.getValue();
                                                        }
                                                        EmptyMap.put(key3, value);
                                                    }
                                                } else {
                                                    EmptyMap = MapsKt__MapsKt.emptyMap();
                                                }
                                                this.LIZIZ = EmptyMap;
                                            }
                                        }, null, 2, null);
                                        return;
                                    } else {
                                        String sessionId5 = params2.getSessionId();
                                        Intrinsics.checkNotNullParameter(sessionId5, "sessionId");
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, new InterfaceC505201rD(map) { // from class: X.01bA
                                            public Number LIZ = 1;
                                            public Map<String, ? extends Object> LIZIZ;

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final Map<String, Object> convert() {
                                                return this.LIZIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Number getCode() {
                                                return this.LIZ;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final Map<String, Object> getResult() {
                                                return this.LIZIZ;
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                            public final JSONObject toJSON() {
                                                return new JSONObject(this.LIZIZ);
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setCode(Number number) {
                                                this.LIZ = number;
                                            }

                                            @Override // X.InterfaceC505201rD
                                            public final void setResult(Map<String, ? extends Object> map3) {
                                                this.LIZIZ = map3;
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                            {
                                                ?? EmptyMap;
                                                Object value;
                                                Object value2;
                                                if (map != null) {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                                        Object key2 = entry.getKey();
                                                        if ((key2 instanceof String) && (value2 = entry.getValue()) != null) {
                                                            linkedHashMap.put(key2, value2);
                                                        }
                                                    }
                                                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                        Object key3 = entry2.getKey();
                                                        if (entry2.getValue() instanceof XBaseModel) {
                                                            Object value3 = entry2.getValue();
                                                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                            value = ((XBaseModel) value3).convert();
                                                            if (value == null) {
                                                                value = MapsKt__MapsKt.emptyMap();
                                                            }
                                                        } else {
                                                            value = entry2.getValue();
                                                        }
                                                        EmptyMap.put(key3, value);
                                                    }
                                                } else {
                                                    EmptyMap = MapsKt__MapsKt.emptyMap();
                                                }
                                                this.LIZIZ = EmptyMap;
                                            }
                                        }, null, 2, null);
                                        return;
                                    }
                                }
                                String sessionId6 = params2.getSessionId();
                                Intrinsics.checkNotNullParameter(sessionId6, "sessionId");
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, new InterfaceC505201rD(map) { // from class: X.01bA
                                    public Number LIZ = 1;
                                    public Map<String, ? extends Object> LIZIZ;

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final Map<String, Object> convert() {
                                        return this.LIZIZ;
                                    }

                                    @Override // X.InterfaceC505201rD
                                    public final Number getCode() {
                                        return this.LIZ;
                                    }

                                    @Override // X.InterfaceC505201rD
                                    public final Map<String, Object> getResult() {
                                        return this.LIZIZ;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final JSONObject toJSON() {
                                        return new JSONObject(this.LIZIZ);
                                    }

                                    @Override // X.InterfaceC505201rD
                                    public final void setCode(Number number) {
                                        this.LIZ = number;
                                    }

                                    @Override // X.InterfaceC505201rD
                                    public final void setResult(Map<String, ? extends Object> map3) {
                                        this.LIZIZ = map3;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                    {
                                        ?? EmptyMap;
                                        Object value;
                                        Object value2;
                                        if (map != null) {
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                                Object key2 = entry.getKey();
                                                if ((key2 instanceof String) && (value2 = entry.getValue()) != null) {
                                                    linkedHashMap.put(key2, value2);
                                                }
                                            }
                                            EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                Object key3 = entry2.getKey();
                                                if (entry2.getValue() instanceof XBaseModel) {
                                                    Object value3 = entry2.getValue();
                                                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                    value = ((XBaseModel) value3).convert();
                                                    if (value == null) {
                                                        value = MapsKt__MapsKt.emptyMap();
                                                    }
                                                } else {
                                                    value = entry2.getValue();
                                                }
                                                EmptyMap.put(key3, value);
                                            }
                                        } else {
                                            EmptyMap = MapsKt__MapsKt.emptyMap();
                                        }
                                        this.LIZIZ = EmptyMap;
                                    }
                                }, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, " rootSessionId not find", null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" handle");
                sb.append(bridgeContext.getOwnerActivity());
                Log.d("getSession", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(params.getRootId())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "rootSessionId is null", null, 4, null);
                    return;
                }
                String key = params.getRootId();
                Intrinsics.checkNotNullParameter(key, "key");
                C988560bit c988560bit = C519301tU.LIZ.get(key);
                if (c988560bit != null) {
                    String key2 = params.getKey();
                    if (key2 != null) {
                        if (TextUtils.isEmpty(params.getSessionId())) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "sessionId is null", null, 4, null);
                            return;
                        }
                        HashMap map = new HashMap();
                        Object objZk1 = c988560bit.Zk1(params.getSessionId(), key2);
                        if (objZk1 != null) {
                            map.put(key2, objZk1);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505201rD(map) { // from class: X.01b9
                            public Number LIZ = 1;
                            public Map<String, ? extends Object> LIZIZ;

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC505201rD
                            public final Number getCode() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC505201rD
                            public final Map<String, Object> getResult() {
                                return this.LIZIZ;
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return new JSONObject(this.LIZIZ);
                            }

                            @Override // X.InterfaceC505201rD
                            public final void setCode(Number number) {
                                this.LIZ = number;
                            }

                            @Override // X.InterfaceC505201rD
                            public final void setResult(Map<String, ? extends Object> map2) {
                                this.LIZIZ = map2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                            {
                                ?? EmptyMap;
                                Object value;
                                if (map != null) {
                                    Map<String, Object> mapLIZ6 = C353301Iq.LIZ(map);
                                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ6.size()));
                                    for (Map.Entry entry : ((LinkedHashMap) mapLIZ6).entrySet()) {
                                        Object key3 = entry.getKey();
                                        if (entry.getValue() instanceof XBaseModel) {
                                            Object value2 = entry.getValue();
                                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                            value = ((XBaseModel) value2).convert();
                                            if (value == null) {
                                                value = MapsKt__MapsKt.emptyMap();
                                            }
                                        } else {
                                            value = entry.getValue();
                                        }
                                        EmptyMap.put(key3, value);
                                    }
                                } else {
                                    EmptyMap = MapsKt__MapsKt.emptyMap();
                                }
                                this.LIZIZ = EmptyMap;
                            }
                        }, null, 2, null);
                        return;
                    }
                    String type = params.getType();
                    if (type != null) {
                        if (Intrinsics.areEqual(type, com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType.TRACK_PARAMS.toString())) {
                            HashMap<String, Object> mapDl1 = c988560bit.dl1(params.getSessionId());
                            if (mapDl1 != null) {
                                mapLIZ5 = C021S.LIZ(mapDl1);
                            } else {
                                mapLIZ5 = null;
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505201rD(mapLIZ5) { // from class: X.01b9
                                public Number LIZ = 1;
                                public Map<String, ? extends Object> LIZIZ;

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC505201rD
                                public final Number getCode() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC505201rD
                                public final Map<String, Object> getResult() {
                                    return this.LIZIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() {
                                    return new JSONObject(this.LIZIZ);
                                }

                                @Override // X.InterfaceC505201rD
                                public final void setCode(Number number) {
                                    this.LIZ = number;
                                }

                                @Override // X.InterfaceC505201rD
                                public final void setResult(Map<String, ? extends Object> map2) {
                                    this.LIZIZ = map2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                {
                                    ?? EmptyMap;
                                    Object value;
                                    if (mapLIZ5 != null) {
                                        Map<String, Object> mapLIZ6 = C353301Iq.LIZ(mapLIZ5);
                                        EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ6.size()));
                                        for (Map.Entry entry : ((LinkedHashMap) mapLIZ6).entrySet()) {
                                            Object key3 = entry.getKey();
                                            if (entry.getValue() instanceof XBaseModel) {
                                                Object value2 = entry.getValue();
                                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                value = ((XBaseModel) value2).convert();
                                                if (value == null) {
                                                    value = MapsKt__MapsKt.emptyMap();
                                                }
                                            } else {
                                                value = entry.getValue();
                                            }
                                            EmptyMap.put(key3, value);
                                        }
                                    } else {
                                        EmptyMap = MapsKt__MapsKt.emptyMap();
                                    }
                                    this.LIZIZ = EmptyMap;
                                }
                            }, null, 2, null);
                            return;
                        }
                        if (Intrinsics.areEqual(type, com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType.SCHEMA_PARAMS.toString())) {
                            HashMap<String, Object> mapCl1 = c988560bit.cl1(params.getSessionId());
                            if (mapCl1 != null) {
                                mapLIZ4 = C021S.LIZ(mapCl1);
                            } else {
                                mapLIZ4 = null;
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505201rD(mapLIZ4) { // from class: X.01b9
                                public Number LIZ = 1;
                                public Map<String, ? extends Object> LIZIZ;

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC505201rD
                                public final Number getCode() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC505201rD
                                public final Map<String, Object> getResult() {
                                    return this.LIZIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() {
                                    return new JSONObject(this.LIZIZ);
                                }

                                @Override // X.InterfaceC505201rD
                                public final void setCode(Number number) {
                                    this.LIZ = number;
                                }

                                @Override // X.InterfaceC505201rD
                                public final void setResult(Map<String, ? extends Object> map2) {
                                    this.LIZIZ = map2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                {
                                    ?? EmptyMap;
                                    Object value;
                                    if (mapLIZ4 != null) {
                                        Map<String, Object> mapLIZ6 = C353301Iq.LIZ(mapLIZ4);
                                        EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ6.size()));
                                        for (Map.Entry entry : ((LinkedHashMap) mapLIZ6).entrySet()) {
                                            Object key3 = entry.getKey();
                                            if (entry.getValue() instanceof XBaseModel) {
                                                Object value2 = entry.getValue();
                                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                value = ((XBaseModel) value2).convert();
                                                if (value == null) {
                                                    value = MapsKt__MapsKt.emptyMap();
                                                }
                                            } else {
                                                value = entry.getValue();
                                            }
                                            EmptyMap.put(key3, value);
                                        }
                                    } else {
                                        EmptyMap = MapsKt__MapsKt.emptyMap();
                                    }
                                    this.LIZIZ = EmptyMap;
                                }
                            }, null, 2, null);
                            return;
                        }
                        if (Intrinsics.areEqual(type, com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType.EXTRA_PARAMS.toString())) {
                            HashMap<String, Object> mapBl1 = c988560bit.bl1(params.getSessionId());
                            if (mapBl1 != null) {
                                mapLIZ3 = C021S.LIZ(mapBl1);
                            } else {
                                mapLIZ3 = null;
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505201rD(mapLIZ3) { // from class: X.01b9
                                public Number LIZ = 1;
                                public Map<String, ? extends Object> LIZIZ;

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC505201rD
                                public final Number getCode() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC505201rD
                                public final Map<String, Object> getResult() {
                                    return this.LIZIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() {
                                    return new JSONObject(this.LIZIZ);
                                }

                                @Override // X.InterfaceC505201rD
                                public final void setCode(Number number) {
                                    this.LIZ = number;
                                }

                                @Override // X.InterfaceC505201rD
                                public final void setResult(Map<String, ? extends Object> map2) {
                                    this.LIZIZ = map2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                                /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                                {
                                    ?? EmptyMap;
                                    Object value;
                                    if (mapLIZ3 != null) {
                                        Map<String, Object> mapLIZ6 = C353301Iq.LIZ(mapLIZ3);
                                        EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ6.size()));
                                        for (Map.Entry entry : ((LinkedHashMap) mapLIZ6).entrySet()) {
                                            Object key3 = entry.getKey();
                                            if (entry.getValue() instanceof XBaseModel) {
                                                Object value2 = entry.getValue();
                                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                                value = ((XBaseModel) value2).convert();
                                                if (value == null) {
                                                    value = MapsKt__MapsKt.emptyMap();
                                                }
                                            } else {
                                                value = entry.getValue();
                                            }
                                            EmptyMap.put(key3, value);
                                        }
                                    } else {
                                        EmptyMap = MapsKt__MapsKt.emptyMap();
                                    }
                                    this.LIZIZ = EmptyMap;
                                }
                            }, null, 2, null);
                            return;
                        }
                        HashMap<String, Object> mapAl1 = c988560bit.al1(params.getSessionId());
                        if (mapAl1 != null) {
                            mapLIZ2 = C021S.LIZ(mapAl1);
                        } else {
                            mapLIZ2 = null;
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505201rD(mapLIZ2) { // from class: X.01b9
                            public Number LIZ = 1;
                            public Map<String, ? extends Object> LIZIZ;

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC505201rD
                            public final Number getCode() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC505201rD
                            public final Map<String, Object> getResult() {
                                return this.LIZIZ;
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return new JSONObject(this.LIZIZ);
                            }

                            @Override // X.InterfaceC505201rD
                            public final void setCode(Number number) {
                                this.LIZ = number;
                            }

                            @Override // X.InterfaceC505201rD
                            public final void setResult(Map<String, ? extends Object> map2) {
                                this.LIZIZ = map2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                            {
                                ?? EmptyMap;
                                Object value;
                                if (mapLIZ2 != null) {
                                    Map<String, Object> mapLIZ6 = C353301Iq.LIZ(mapLIZ2);
                                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ6.size()));
                                    for (Map.Entry entry : ((LinkedHashMap) mapLIZ6).entrySet()) {
                                        Object key3 = entry.getKey();
                                        if (entry.getValue() instanceof XBaseModel) {
                                            Object value2 = entry.getValue();
                                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                            value = ((XBaseModel) value2).convert();
                                            if (value == null) {
                                                value = MapsKt__MapsKt.emptyMap();
                                            }
                                        } else {
                                            value = entry.getValue();
                                        }
                                        EmptyMap.put(key3, value);
                                    }
                                } else {
                                    EmptyMap = MapsKt__MapsKt.emptyMap();
                                }
                                this.LIZIZ = EmptyMap;
                            }
                        }, null, 2, null);
                        return;
                    }
                    String sessionId = params.getSessionId();
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    C519201tT c519201tT = c988560bit.b;
                    if (c519201tT != null && (mapLIZIZ = c519201tT.LIZIZ(sessionId)) != null) {
                        mapLIZ = C021S.LIZ(mapLIZIZ);
                    } else {
                        mapLIZ = null;
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505201rD(mapLIZ) { // from class: X.01b9
                        public Number LIZ = 1;
                        public Map<String, ? extends Object> LIZIZ;

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC505201rD
                        public final Number getCode() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC505201rD
                        public final Map<String, Object> getResult() {
                            return this.LIZIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject(this.LIZIZ);
                        }

                        @Override // X.InterfaceC505201rD
                        public final void setCode(Number number) {
                            this.LIZ = number;
                        }

                        @Override // X.InterfaceC505201rD
                        public final void setResult(Map<String, ? extends Object> map2) {
                            this.LIZIZ = map2;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
                        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
                        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
                        {
                            ?? EmptyMap;
                            Object value;
                            if (mapLIZ != null) {
                                Map<String, Object> mapLIZ6 = C353301Iq.LIZ(mapLIZ);
                                EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ6.size()));
                                for (Map.Entry entry : ((LinkedHashMap) mapLIZ6).entrySet()) {
                                    Object key3 = entry.getKey();
                                    if (entry.getValue() instanceof XBaseModel) {
                                        Object value2 = entry.getValue();
                                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                        value = ((XBaseModel) value2).convert();
                                        if (value == null) {
                                            value = MapsKt__MapsKt.emptyMap();
                                        }
                                    } else {
                                        value = entry.getValue();
                                    }
                                    EmptyMap.put(key3, value);
                                }
                            } else {
                                EmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            this.LIZIZ = EmptyMap;
                        }
                    }, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, " rootSessionId not find", null, 4, null);
            }
        };
    }
}
