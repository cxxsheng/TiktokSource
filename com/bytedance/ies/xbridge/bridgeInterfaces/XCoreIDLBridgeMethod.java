package com.bytedance.ies.xbridge.bridgeInterfaces;

import X.C1506140pBh;
import X.C1507890pEW;
import X.C1507910pEY;
import X.C600502Fs;
import X.C600902Fw;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.IDLXDynamic;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class XCoreIDLBridgeMethod<INPUT extends XBaseParamModel, OUTPUT extends XBaseResultModel> implements IDLXBridgeMethod {
    public XContextProviderFactory contextProviderFactory;

    public boolean canRunInBackground() {
        return false;
    }

    public abstract void handle(INPUT input, CompletionBlock<OUTPUT> completionBlock, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public Class<? extends XBaseParamModel> provideParamModel() {
        return null;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public Class<? extends XBaseResultModel> provideResultModel() {
        return null;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public IDLXBridgeMethod.Access getAccess() {
        return IDLXBridgeMethod.Access.PRIVATE;
    }

    public final XContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    private final Class<?> getParamsClazz() {
        Class<?> cls;
        C1506140pBh c1506140pBh = C1507890pEW.LIZIZ.get(getClass());
        if (c1506140pBh != null && (cls = c1506140pBh.LIZ) != null) {
            return cls;
        }
        System.out.println((Object) "idl Map->Model. no cache");
        Class<?>[] declaredClasses = getClass().getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "this.javaClass.declaredClasses");
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls2 : declaredClasses) {
            if (cls2.getAnnotation(XBridgeParamModel.class) != null) {
                arrayList.add(cls2);
            }
        }
        if (arrayList.isEmpty()) {
            Class<?>[] declaredClasses2 = getClass().getSuperclass().getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses2, "this.javaClass.superclass.declaredClasses");
            arrayList = new ArrayList();
            for (Class<?> cls3 : declaredClasses2) {
                if (cls3.getAnnotation(XBridgeParamModel.class) != null) {
                    arrayList.add(cls3);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("Illegal class format, no param model is defined in class");
            }
        }
        return (Class) CollectionsKt___CollectionsKt.first((List) arrayList);
    }

    public final void setContextProviderFactory(XContextProviderFactory xContextProviderFactory) {
        this.contextProviderFactory = xContextProviderFactory;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
        this.contextProviderFactory = xContextProviderFactory;
    }

    public final Object getXValue(Object obj) {
        if (obj instanceof IDLXDynamic) {
            return C600902Fw.LIZ((IDLXDynamic) obj);
        }
        return obj;
    }

    public <T> T provideContext(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        XContextProviderFactory xContextProviderFactory = this.contextProviderFactory;
        if (xContextProviderFactory != null) {
            return (T) xContextProviderFactory.provideInstance(clz);
        }
        return null;
    }

    public final JSONObject toJSON(XBaseModel xBaseModel) {
        if (xBaseModel == null) {
            return new JSONObject();
        }
        return xBaseModel.toJSON();
    }

    public final JSONArray toJSON(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return C600502Fs.LIZJ(list);
    }

    private final INPUT createParamModelProxy(final Map<String, ? extends Object> map) {
        Class<?> paramsClazz = getParamsClazz();
        if (paramsClazz != null) {
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(paramsClazz.getClassLoader(), new Class[]{paramsClazz}, new InvocationHandler(this) { // from class: X.02Fv
                public final /* synthetic */ XCoreIDLBridgeMethod<INPUT, OUTPUT> a;

                {
                    this.a = this;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object obj2;
                    Object json;
                    if (method.getName().equals("toJSON")) {
                        Map<String, Object> map2 = map;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                            for (Object obj3 : map2.entrySet()) {
                                Object key = ((Map.Entry) obj3).getKey();
                                Map.Entry entry = (Map.Entry) obj3;
                                Object value = entry.getValue();
                                if (value instanceof Long) {
                                    json = entry.getValue();
                                } else if (value instanceof Integer) {
                                    json = entry.getValue();
                                } else if (value instanceof Double) {
                                    json = entry.getValue();
                                } else if (value instanceof String) {
                                    json = entry.getValue();
                                } else if (value instanceof Boolean) {
                                    json = entry.getValue();
                                } else if (value instanceof List) {
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    json = C600702Fu.LIZ((List) value2);
                                } else if (value instanceof Map) {
                                    Object value3 = entry.getValue();
                                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                    json = C600702Fu.LIZIZ((Map) value3);
                                } else if (value instanceof IDLXDynamic) {
                                    Object value4 = entry.getValue();
                                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type com.bytedance.ies.xbridge.model.idl.IDLXDynamic");
                                    json = C600902Fw.LIZIZ((IDLXDynamic) value4);
                                } else if (entry.getValue() instanceof XBaseModel) {
                                    Object value5 = entry.getValue();
                                    Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type com.bytedance.ies.xbridge.model.idl.XBaseModel");
                                    json = ((XBaseModel) value5).toJSON();
                                } else {
                                    json = null;
                                }
                                linkedHashMap.put(key, json);
                            }
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                if (entry2.getValue() != null) {
                                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                                }
                            }
                            Result.m1866constructorimpl(jSONObject);
                            obj2 = jSONObject;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.xb.bridgeInterfaces.XCoreIDLBridgeMethod$createParamModelProxy$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            obj2 = objCreateFailure;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        if (Result.m1872isFailureimpl(obj2)) {
                            return jSONObject2;
                        }
                        return obj2;
                    }
                    return map.get(this.a.getPropertyName(method));
                }
            });
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type INPUT of com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod");
            return (INPUT) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        }
        throw new IllegalStateException("params class is null");
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public double asDouble(Number origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (origin instanceof Double) {
            return origin.doubleValue();
        }
        if (origin instanceof Integer) {
            return origin.doubleValue();
        }
        if (origin instanceof Float) {
            return origin.doubleValue();
        }
        if (origin instanceof Long) {
            return origin.doubleValue();
        }
        throw new IllegalArgumentException("Dynamic is not Double");
    }

    public final String getPropertyName(Method method) {
        C1507910pEY c1507910pEY;
        String str;
        C1506140pBh c1506140pBh = C1507890pEW.LIZIZ.get(getClass());
        if (c1506140pBh != null && (c1507910pEY = c1506140pBh.LIZJ.LIZ.get(method)) != null && (str = c1507910pEY.LIZIZ) != null) {
            return str;
        }
        return ((XBridgeParamField) method.getAnnotation(XBridgeParamField.class)).keyPath();
    }

    public final JSONObject toJSON(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return C600502Fs.LIZLLL(map);
    }

    public final <OUTPUT extends XBaseResultModel> CompletionBlock<OUTPUT> createCompletionBlockProxy(ClassLoader classLoader, final IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return (CompletionBlock<OUTPUT>) new CompletionBlock<OUTPUT>(this) { // from class: X.0p9W
            public final /* synthetic */ XCoreIDLBridgeMethod<INPUT, OUTPUT> LIZ;

            /* JADX WARN: Incorrect types in method signature: (TOUTPUT;)V */
            @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
            public final void onRawSuccess(XBaseResultModel xBaseResultModel) {
                Map<String, ? extends Object> linkedHashMap;
                if (xBaseResultModel == null || (linkedHashMap = xBaseResultModel.convert()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                callback.invoke(linkedHashMap);
            }

            {
                this.LIZ = this;
            }

            /* JADX WARN: Incorrect types in method signature: (TOUTPUT;Ljava/lang/String;)V */
            @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
            public final void onSuccess(XBaseResultModel result, String msg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Map<String, ? extends Object> mapConvert = result.convert();
                if (mapConvert == null) {
                    mapConvert = new LinkedHashMap<>();
                }
                this.LIZ.onSuccess(callback, mapConvert, msg);
            }

            /* JADX WARN: Incorrect types in method signature: (ILjava/lang/String;TOUTPUT;)V */
            @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
            public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                Map<String, ? extends Object> linkedHashMap;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (xBaseResultModel == null || (linkedHashMap = xBaseResultModel.convert()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                this.LIZ.onFailure(callback, i, msg, linkedHashMap);
            }
        };
    }

    public final Object getXValue(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof IDLXDynamic) {
            return C600902Fw.LIZ((IDLXDynamic) obj);
        }
        return obj;
    }

    public final void onSuccess(IDLXBridgeMethod.Callback callback, Map<String, ? extends Object> data, String msg) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", 1);
        linkedHashMap.put("msg", msg);
        linkedHashMap.put("data", data);
        callback.invoke(linkedHashMap);
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public void realHandle(Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XBaseParamModel xBaseParamModelCreateParamModelProxy = createParamModelProxy(params);
        if (xBaseParamModelCreateParamModelProxy == null) {
            onFailure$default(this, callback, -3, "", null, 8, null);
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        Intrinsics.checkNotNull(classLoader);
        handle(xBaseParamModelCreateParamModelProxy, createCompletionBlockProxy(classLoader, callback), type);
    }

    public final void onFailure(IDLXBridgeMethod.Callback callback, int i, String msg, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", Integer.valueOf(i));
        linkedHashMap.put("msg", msg);
        linkedHashMap.put("data", data);
        callback.invoke(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onFailure$default(XCoreIDLBridgeMethod xCoreIDLBridgeMethod, IDLXBridgeMethod.Callback callback, int i, String str, Map map, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                str = "";
            }
            if ((i2 & 8) != 0) {
                map = new LinkedHashMap();
            }
            xCoreIDLBridgeMethod.onFailure(callback, i, str, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
    }
}
