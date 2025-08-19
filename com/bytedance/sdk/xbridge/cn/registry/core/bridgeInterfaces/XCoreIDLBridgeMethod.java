package com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces;

import X.C1505900pBJ;
import X.C1506130pBg;
import X.C1507960pEd;
import X.C1507970pEe;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.IDLJSONUtils;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class XCoreIDLBridgeMethod<INPUT extends XBaseParamModel, OUTPUT extends XBaseResultModel> implements IDLXBridgeMethod {
    public final Handler handler;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public boolean canRunInBackground() {
        return false;
    }

    public abstract void handle(IBDXBridgeContext iBDXBridgeContext, INPUT input, CompletionBlock<OUTPUT> completionBlock);

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public void realHandle(IBDXBridgeContext iBDXBridgeContext, Map map, IDLXBridgeMethod.Callback callback) {
        com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle(this, iBDXBridgeContext, map, callback);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public IDLXBridgeMethod.Compatibility getCompatibility() {
        return IDLXBridgeMethod.Compatibility.InCompatible;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public IDLXBridgeMethod.Access getAccess() {
        return IDLXBridgeMethod.DefaultImpls.getAccess(this);
    }

    public XCoreIDLBridgeMethod() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XCoreIDLBridgeMethod_<init>_handler");
        this.handler = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    private final Class<?> getParamsClazz() {
        ?? EmptyList;
        Class<?>[] declaredClasses;
        Class<?> cls;
        C1506130pBg c1506130pBg = C1507960pEd.LIZ.get(getClass());
        if (c1506130pBg != null && (cls = c1506130pBg.LIZ) != null) {
            return cls;
        }
        if (C1505900pBJ.LIZJ(getClass()) != null) {
            return C1505900pBJ.LIZJ(getClass());
        }
        Class<?>[] declaredClasses2 = getClass().getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses2, "this.javaClass.declaredClasses");
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls2 : declaredClasses2) {
            if (cls2.getAnnotation(XBridgeParamModel.class) != null) {
                arrayList.add(cls2);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = arrayList;
        if (zIsEmpty) {
            Class<? super Object> superclass = getClass().getSuperclass();
            if (superclass != null && (declaredClasses = superclass.getDeclaredClasses()) != null) {
                EmptyList = new ArrayList();
                for (Class<?> cls3 : declaredClasses) {
                    if (cls3.getAnnotation(XBridgeParamModel.class) != null) {
                        EmptyList.add(cls3);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            boolean zIsEmpty2 = EmptyList.isEmpty();
            arrayList2 = EmptyList;
            if (zIsEmpty2) {
                throw new IllegalStateException("Illegal class format, no param model is defined in class");
            }
        }
        return (Class) CollectionsKt___CollectionsKt.first((List) arrayList2);
    }

    public final void runOnUIThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.handler.post(runnable);
    }

    public final JSONObject toJSON(XBaseModel xBaseModel) {
        if (xBaseModel == null) {
            return new JSONObject();
        }
        return xBaseModel.toJSON();
    }

    public final JSONObject toJSON(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ConvertUtils.INSTANCE.getClass();
        return ConvertUtils.LIZJ(0, map);
    }

    public final String getPropertyName(Method method) {
        String strKeyPath;
        C1507970pEe c1507970pEe;
        String str;
        C1506130pBg c1506130pBg = C1507960pEd.LIZ.get(getClass());
        if (c1506130pBg != null && (c1507970pEe = c1506130pBg.LIZJ.LIZ.get(method)) != null && (str = c1507970pEe.LIZIZ) != null) {
            return str;
        }
        XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
        if (xBridgeParamField == null || (strKeyPath = xBridgeParamField.keyPath()) == null) {
            return "";
        }
        return strKeyPath;
    }

    public final boolean isProperty(Method method) {
        C1506130pBg c1506130pBg = C1507960pEd.LIZ.get(getClass());
        if (c1506130pBg != null) {
            return c1506130pBg.LIZJ.LIZ.containsKey(method);
        }
        if (method.getAnnotation(XBridgeParamField.class) != null) {
            return true;
        }
        return false;
    }

    public final JSONArray toJSON(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ConvertUtils.INSTANCE.getClass();
        return ConvertUtils.LIZIZ(0, list);
    }

    public final <OUTPUT extends XBaseResultModel> CompletionBlock<OUTPUT> createCompletionBlockProxy(ClassLoader classLoader, final IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return (CompletionBlock<OUTPUT>) new CompletionBlock<OUTPUT>(this) { // from class: X.0p9X
            public final /* synthetic */ XCoreIDLBridgeMethod<INPUT, OUTPUT> LIZ;

            /* JADX WARN: Incorrect types in method signature: (TOUTPUT;)V */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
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
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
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
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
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

    private final INPUT createParamModelProxy(final Map<String, ? extends Object> map, final boolean z) {
        Class<?> paramsClazz = getParamsClazz();
        if (paramsClazz != null) {
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(paramsClazz.getClassLoader(), new Class[]{paramsClazz}, new InvocationHandler() { // from class: X.01iN
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object obj2;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    Object json;
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                    if (method.getName().equals("toJSON")) {
                        Map<String, Object> map2 = map;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                            for (Object obj3 : map2.entrySet()) {
                                Object key = ((Map.Entry) obj3).getKey();
                                Map.Entry entry = (Map.Entry) obj3;
                                Object value = entry.getValue();
                                boolean z5 = true;
                                if (!(value instanceof Long)) {
                                    z2 = value instanceof Integer;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z3 = true;
                                } else {
                                    z3 = value instanceof Double;
                                }
                                if (z3) {
                                    z4 = true;
                                } else {
                                    z4 = value instanceof String;
                                }
                                if (!z4) {
                                    z5 = value instanceof Boolean;
                                }
                                if (z5) {
                                    json = entry.getValue();
                                } else if (value instanceof List) {
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                    json = IDLJSONUtils.toJSONArray((List) value2);
                                } else if (value instanceof Map) {
                                    Object value3 = entry.getValue();
                                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                    json = IDLJSONUtils.toJSONObject((Map) value3);
                                } else if (entry.getValue() instanceof XBaseModel) {
                                    Object value4 = entry.getValue();
                                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                                    json = ((XBaseModel) value4).toJSON();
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
                            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.reg1.co.bridgeInterfaces.XCoreIDLBridgeMethod$createParamModelProxy$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
                    if (z) {
                        if (this.isProperty(method)) {
                            return map.get(this.getPropertyName(method));
                        }
                        try {
                            Map<String, Object> map3 = map;
                            if (objArr == null) {
                                objArr = new Object[0];
                            }
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, map3, Arrays.copyOf(objArr, objArr.length));
                            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.reg1.co.bridgeInterfaces.XCoreIDLBridgeMethod$createParamModelProxy$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        }
                    }
                    return map.get(this.getPropertyName(method));
                }
            });
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type INPUT of com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod");
            return (INPUT) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        }
        throw new IllegalStateException("params class is null");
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

    public void com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod__realHandle$___twin___(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<String, Object> map = bridgeContext.getBridgeCall().LJJIJIL;
        Lazy lazy = OptimizeConfigKt.LIZ;
        XBaseParamModel xBaseParamModelCreateParamModelProxy = createParamModelProxy(params, Intrinsics.areEqual(((LinkedHashMap) map).get("xbridge_model_proxy_enhancement"), Boolean.TRUE));
        if (xBaseParamModelCreateParamModelProxy == null) {
            onFailure$default(this, callback, -3, "", null, 8, null);
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        Intrinsics.checkNotNull(classLoader);
        handle(bridgeContext, xBaseParamModelCreateParamModelProxy, createCompletionBlockProxy(classLoader, callback));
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle(com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod r10, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
        /*
            java.lang.String r7 = ""
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r8 = r0.getMethodName()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r1 = r0.LIZLLL()
            r0 = 0
            r2.setCurrentJsbUrl(r8, r1, r0)
            com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = r5.enableJsbHook()
            if (r0 != 0) goto L28
            r10.com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod__realHandle$___twin___(r11, r12, r13)
            return
        L28:
            java.lang.Class r0 = r10.getClass()
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L48
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L62
            java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L45
            r9 = r7
        L45:
            java.lang.String r7 = "webview"
            goto L71
        L48:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L62
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L62
            if (r1 != r0) goto L60
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L62
            java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L5d
            r9 = r7
        L5d:
            java.lang.String r7 = "lynx"
            goto L71
        L60:
            r1 = r7
            goto L73
        L62:
            r4 = move-exception
            r9 = r7
            goto L66
        L65:
            r4 = move-exception
        L66:
            java.lang.String r3 = "c.b.sd.xb.cn.reg1.co.bridgeInterfaces.XCoreIDLBridgeMethod"
            java.lang.String r2 = "com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L71:
            r1 = r7
            r7 = r9
        L73:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7c
            r5.collectJSBInfo(r7, r1, r8, r6)
        L7c:
            r10.com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod__realHandle$___twin___(r11, r12, r13)     // Catch: java.lang.Throwable -> L89
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L88
            r5.removeJSBInfo()
        L88:
            return
        L89:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L93
            r5.removeJSBInfo()
        L93:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod.com_bytedance_sdk_xbridge_cn_registry_core_bridgeInterfaces_XCoreIDLBridgeMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle(com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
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
