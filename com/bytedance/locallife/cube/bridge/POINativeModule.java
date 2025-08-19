package com.bytedance.locallife.cube.bridge;

import X.C1508960pGF;
import X.C1516410pSG;
import X.C1516420pSH;
import X.C1516440pSJ;
import X.C1516450pSK;
import X.C1516470pSM;
import X.C1533980pub;
import X.C2333271GEw;
import X.InterfaceC1516430pSI;
import android.content.Context;
import android.graphics.Paint;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class POINativeModule extends LynxModule {
    public static final C1516440pSJ Companion = new Object() { // from class: X.0pSJ
    };
    public final Context context;

    public final Context getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POINativeModule(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @LynxMethod
    public final String getNativeItem(String key) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "getNativeItem", "(Ljava/lang/String;)Ljava/lang/String;"}, key)) {
            return "";
        }
        if (key != null && key.length() != 0) {
            Intrinsics.checkNotNullParameter(key, "key");
            InterfaceC1516430pSI interfaceC1516430pSI = C1516450pSK.LIZ;
            if (interfaceC1516430pSI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bizAbilityService");
                interfaceC1516430pSI = null;
            }
            String strLIZ = interfaceC1516430pSI.LIZ(key);
            lynxBridgeHook.hookReturn(strLIZ);
            return strLIZ;
        }
        lynxBridgeHook.hookReturn("");
        return "";
    }

    @LynxMethod
    public final String fetchSessionInfo(String params) throws JSONException {
        int i = 1;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "fetchSessionInfo", "(Ljava/lang/String;)Ljava/lang/String;"}, params)) {
            return "";
        }
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = null;
        try {
            String sessionId = new JSONObject(params).optString("identifier");
            Intrinsics.checkNotNullExpressionValue(sessionId, "sessionId");
            InterfaceC1516430pSI interfaceC1516430pSI = C1516450pSK.LIZ;
            if (interfaceC1516430pSI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bizAbilityService");
                interfaceC1516430pSI = null;
            }
            jSONObject = interfaceC1516430pSI.LIZJ(sessionId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.br.poi12", "fetsesi", "java/lang/Exception", ProfileManager.VERSION);
            C2333271GEw.LIZJ("POINativeModule fetchSessionInfo getSessionInfoById err", e);
        }
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            i = 0;
        }
        jSONObject2.put("id_existed", i);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("info", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …t())\n        }.toString()");
        LynxBridgeHook.INSTANCE.hookReturn(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @LynxMethod
    public final int getTextWidthByParams(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "getTextWidthByParams", "(Lcom/lynx/react/bridge/ReadableMap;)I"}, readableMap)) {
            return 0;
        }
        try {
            if (readableMap == null) {
                lynxBridgeHook.hookReturn(0);
                return 0;
            }
            String text = readableMap.getString("text", "");
            float f = (float) readableMap.getDouble("fontSize", 0.0d);
            float f2 = (float) readableMap.getDouble("fontScale", 0.0d);
            Intrinsics.checkNotNullExpressionValue(text, "text");
            int textWidth = getTextWidth(text, f, f2);
            lynxBridgeHook.hookReturn(Integer.valueOf(textWidth));
            return textWidth;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.br.poi12", "gtewid1bp", "java/lang/Exception", ProfileManager.VERSION);
            C2333271GEw.LIZIZ("POINativeModule getTextWidthByParams err: " + e);
            LynxBridgeHook.INSTANCE.hookReturn(0);
            return 0;
        }
    }

    @LynxMethod
    public final WritableMap operatePoiLocationEmbeddedTip(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "operatePoiLocationEmbeddedTip", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        InterfaceC1516430pSI interfaceC1516430pSI = null;
        if (readableMap != null) {
            mapAsHashMap = readableMap.asHashMap();
        } else {
            mapAsHashMap = null;
        }
        InterfaceC1516430pSI interfaceC1516430pSI2 = C1516450pSK.LIZ;
        if (interfaceC1516430pSI2 != null) {
            interfaceC1516430pSI = interfaceC1516430pSI2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbilityService");
        }
        JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(interfaceC1516430pSI.LJ(mapAsHashMap));
        Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom, "CubeBizEnv.operateLocati…nlyMap.from(it)\n        }");
        lynxBridgeHook.hookReturn(javaOnlyMapFrom);
        return javaOnlyMapFrom;
    }

    @LynxMethod
    public final int publishEvent(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "publishEvent", "(Lcom/lynx/react/bridge/ReadableMap;)I"}, readableMap)) {
            return 0;
        }
        if (readableMap == null) {
            lynxBridgeHook.hookReturn(0);
            return 0;
        }
        try {
            EventBus.getDefault().post(new PublishEvent(readableMap.toHashMap()));
            lynxBridgeHook.hookReturn(1);
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.br.poi12", "pube", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            LynxBridgeHook.INSTANCE.hookReturn(0);
            return 0;
        }
    }

    @LynxMethod
    public final String spiltTextByParams(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "spiltTextByParams", "(Lcom/lynx/react/bridge/ReadableMap;)Ljava/lang/String;"}, readableMap)) {
            return "";
        }
        try {
            if (readableMap == null) {
                lynxBridgeHook.hookReturn("");
                return "";
            }
            String text = readableMap.getString("text", "");
            float f = (float) readableMap.getDouble("maxWidth", 0.0d);
            float f2 = (float) readableMap.getDouble("fontSize", 0.0d);
            float f3 = (float) readableMap.getDouble("fontScale", 0.0d);
            Intrinsics.checkNotNullExpressionValue(text, "text");
            String strSpiltTextByWidth = spiltTextByWidth(text, f, f2, f3);
            lynxBridgeHook.hookReturn(strSpiltTextByWidth);
            return strSpiltTextByWidth;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.br.poi12", "spitebp", "java/lang/Exception", ProfileManager.VERSION);
            C2333271GEw.LIZJ("POINativeModule spiltTextByParams err", e);
            LynxBridgeHook.INSTANCE.hookReturn("");
            return "";
        }
    }

    @LynxMethod
    public final WritableMap getPoiStorageItems(ReadableMap readableMap) {
        ArrayList<Object> arrayList;
        String str;
        String message;
        int i = 1;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "getPoiStorageItems", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Object objCreateFailure = null;
        if (readableMap != null) {
            try {
                ReadableArray array = readableMap.getArray("keys");
                if (array != null && (arrayList = array.toArrayList()) != null) {
                    Iterator<Object> it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if ((next instanceof String) && (str = (String) next) != null) {
                            C1533980pub.LIZLLL().LJIIJJI();
                            String strLIZ = C1516470pSM.LIZ.LIZ("poi_keva_native_module", str);
                            if (strLIZ != null) {
                                javaOnlyMap.put(str, strLIZ);
                            }
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.cu.br.poi12", "gpoisto2ite", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            i = 0;
        } else {
            message = "";
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("code", Integer.valueOf(i));
        javaOnlyMap2.put("msg", message);
        javaOnlyMap2.put("data", javaOnlyMap);
        LynxBridgeHook.INSTANCE.hookReturn(javaOnlyMap2);
        return javaOnlyMap2;
    }

    @LynxMethod
    public final WritableMap lifeStorageGet(ReadableMap readableMap) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        HashMap<String, Object> mapAsHashMap;
        HashMap<String, Object> mapAsHashMap2;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "lifeStorageGet", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        InterfaceC1516430pSI interfaceC1516430pSI = null;
        if (readableMap != null && (mapAsHashMap2 = readableMap.asHashMap()) != null) {
            obj = mapAsHashMap2.get("key");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (readableMap != null && (mapAsHashMap = readableMap.asHashMap()) != null) {
            obj2 = mapAsHashMap.get("domain");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
            str2 = "";
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        InterfaceC1516430pSI interfaceC1516430pSI2 = C1516450pSK.LIZ;
        if (interfaceC1516430pSI2 != null) {
            interfaceC1516430pSI = interfaceC1516430pSI2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbilityService");
        }
        interfaceC1516430pSI.LIZIZ();
        C1508960pGF c1508960pGF = C1508960pGF.LIZ;
        javaOnlyMap.put("value", c1508960pGF.LIZIZ(str, str2));
        javaOnlyMap.put("exist", Boolean.valueOf(c1508960pGF.LIZ(str, str2)));
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("code", Integer.valueOf(intRef.element));
        javaOnlyMap2.put("msg", objectRef.element);
        javaOnlyMap2.put("data", c1508960pGF);
        lynxBridgeHook.hookReturn(javaOnlyMap2);
        return javaOnlyMap2;
    }

    @LynxMethod
    public final WritableMap lifeStorageSet(ReadableMap readableMap) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        HashMap<String, Object> mapAsHashMap;
        HashMap<String, Object> mapAsHashMap2;
        HashMap<String, Object> mapAsHashMap3;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        int i = 1;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "lifeStorageSet", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        InterfaceC1516430pSI interfaceC1516430pSI = null;
        if (readableMap != null && (mapAsHashMap3 = readableMap.asHashMap()) != null) {
            obj = mapAsHashMap3.get("key");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        if (readableMap != null && (mapAsHashMap2 = readableMap.asHashMap()) != null) {
            obj2 = mapAsHashMap2.get("domain");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
            str2 = "";
        }
        if (readableMap != null && (mapAsHashMap = readableMap.asHashMap()) != null) {
            obj3 = mapAsHashMap.get("value");
        } else {
            obj3 = null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        InterfaceC1516430pSI interfaceC1516430pSI2 = C1516450pSK.LIZ;
        if (interfaceC1516430pSI2 != null) {
            interfaceC1516430pSI = interfaceC1516430pSI2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbilityService");
        }
        interfaceC1516430pSI.LIZIZ();
        if (!C1508960pGF.LIZ.LIZJ(obj3, str, str2)) {
            str3 = "life data board set fail, spi error";
            i = 0;
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("code", Integer.valueOf(i));
        javaOnlyMap2.put("msg", str3);
        javaOnlyMap2.put("data", javaOnlyMap);
        lynxBridgeHook.hookReturn(javaOnlyMap2);
        return javaOnlyMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @com.lynx.jsbridge.LynxMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPoiStorageItems(com.lynx.react.bridge.ReadableMap r11, com.lynx.react.bridge.Callback r12) {
        /*
            r10 = this;
            java.lang.String r5 = ""
            com.bytedance.ies.security.lancet.lynx.LynxBridgeHook r4 = com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.INSTANCE
            android.content.Context r3 = r10.mContext
            java.lang.String r2 = "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"
            java.lang.String r1 = "com/bytedance/locallife/cube/bridge/POINativeModule"
            java.lang.String r0 = "setPoiStorageItems"
            java.lang.String[] r1 = new java.lang.String[]{r1, r0, r2}
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r9 = 0
            r0[r9] = r11
            r7 = 1
            r0[r7] = r12
            boolean r0 = r4.hookParams(r3, r1, r0)
            if (r0 == 0) goto L20
            return
        L20:
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r6 = 0
            if (r11 == 0) goto L73
            java.util.HashMap r0 = r11.toHashMap()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L73
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L7b
            java.util.Iterator r8 = r0.iterator()     // Catch: java.lang.Throwable -> L7b
        L36:
            boolean r0 = r8.hasNext()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L75
            java.lang.Object r0 = r8.next()     // Catch: java.lang.Throwable -> L7b
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r4 = r0.getKey()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Throwable -> L7b
            boolean r0 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L53
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L7b
            goto L54
        L53:
            r3 = r6
        L54:
            if (r4 == 0) goto L36
            int r0 = r4.length()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L36
            X.0pud r0 = X.C1533980pub.LIZLLL()     // Catch: java.lang.Throwable -> L7b
            r0.LJIIJJI()     // Catch: java.lang.Throwable -> L7b
            X.0pSM r2 = X.C1516470pSM.LIZ     // Catch: java.lang.Throwable -> L7b
            java.lang.String r1 = "poi_keva_native_module"
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L6f
            r3 = r5
        L6f:
            r2.LIZIZ(r1, r4, r3)     // Catch: java.lang.Throwable -> L7b
            goto L36
        L73:
            r0 = r6
            goto L77
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7b
        L77:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7b
            goto L8e
        L7b:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.cu.br.poi12"
            java.lang.String r2 = "sepoisto2ite"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8e:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lc6
            java.lang.String r5 = r0.getMessage()
            if (r5 != 0) goto L9c
            java.lang.String r5 = "unknown error"
        L9c:
            r4 = 0
        L9d:
            java.lang.Object[] r3 = new java.lang.Object[r7]
            com.lynx.react.bridge.JavaOnlyMap r2 = new com.lynx.react.bridge.JavaOnlyMap
            r2.<init>()
            java.lang.String r1 = "code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.put(r1, r0)
            java.lang.String r0 = "msg"
            r2.put(r0, r5)
            java.lang.String r1 = "data"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r2.put(r1, r0)
            r3[r9] = r2
            r12.invoke(r3)
            com.bytedance.ies.security.lancet.lynx.LynxBridgeHook r0 = com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.INSTANCE
            r0.hookReturn(r6)
            return
        Lc6:
            r4 = 1
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.bridge.POINativeModule.setPoiStorageItems(com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
    }

    @LynxMethod
    public final int getTextWidth(String text, float f, float f2) {
        int iLIZJ = 0;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "getTextWidth", "(Ljava/lang/String;FF)I"}, text, Float.valueOf(f), Float.valueOf(f2))) {
            return 0;
        }
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            if (text.length() > 0 && f > 0.0f) {
                C1533980pub.LIZJ();
                C1516420pSH c1516420pSH = C1516420pSH.LIZ;
                Context contextLIZIZ = c1516420pSH.LIZIZ();
                if (contextLIZIZ == null) {
                    C1533980pub.LIZJ();
                    contextLIZIZ = c1516420pSH.LIZ();
                }
                Paint paint = new Paint();
                if (f2 < 1.0f) {
                    paint.setTextSize(RangesKt___RangesKt.coerceAtMost(C1516410pSG.LIZLLL(contextLIZIZ, f) + 0.5f, C1516410pSG.LIZ(contextLIZIZ, f) * 1.15f));
                } else {
                    paint.setTextSize(C1516410pSG.LIZ(contextLIZIZ, f) * RangesKt___RangesKt.coerceAtMost(f2, 1.15f));
                }
                iLIZJ = C1516410pSG.LIZJ(contextLIZIZ, paint.measureText(text));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.br.poi12", "gtewid1", "java/lang/Exception", ProfileManager.VERSION);
            C2333271GEw.LIZJ("POINativeModule getTextWidth error", e);
        }
        LynxBridgeHook.INSTANCE.hookReturn(Integer.valueOf(iLIZJ));
        return iLIZJ;
    }

    private final String splitTextWithNewBreakStrategy(String str, float f, float f2, float f3) {
        float fLIZ;
        String strSubstring;
        float fMeasureText;
        C1533980pub.LIZJ();
        C1516420pSH c1516420pSH = C1516420pSH.LIZ;
        Context contextLIZIZ = c1516420pSH.LIZIZ();
        if (contextLIZIZ == null) {
            C1533980pub.LIZJ();
            contextLIZIZ = c1516420pSH.LIZ();
        }
        float fLIZ2 = C1516410pSG.LIZ(contextLIZIZ, f);
        if (f3 < 1.0f) {
            fLIZ = RangesKt___RangesKt.coerceAtMost(C1516410pSG.LIZLLL(contextLIZIZ, f2) + 0.5f, C1516410pSG.LIZ(contextLIZIZ, f2) * 1.15f);
        } else {
            fLIZ = C1516410pSG.LIZ(contextLIZIZ, f2) * RangesKt___RangesKt.coerceAtMost(f3, 1.15f);
        }
        Paint paint = new Paint();
        paint.setTextSize(fLIZ);
        int length = str.length() - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            String strSubstring2 = str.substring(0, i2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            float fMeasureText2 = paint.measureText(strSubstring2);
            if (fMeasureText2 == fLIZ2) {
                return strSubstring2;
            }
            if (fMeasureText2 < fLIZ2) {
                i = i2;
            } else {
                length = i2;
            }
        }
        String strSubstring3 = str.substring(0, i + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        float fMeasureText3 = paint.measureText(strSubstring3);
        if (i != length) {
            strSubstring = str.substring(0, length + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            fMeasureText = paint.measureText(strSubstring);
        } else {
            strSubstring = strSubstring3;
            fMeasureText = fMeasureText3;
        }
        if (fMeasureText <= fLIZ2) {
            return strSubstring;
        }
        if (fMeasureText3 > fLIZ2) {
            return "";
        }
        return strSubstring3;
    }

    @LynxMethod
    public final String spiltTextByWidth(String text, float f, float f2, float f3) {
        boolean z;
        float fLIZ;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/cube/bridge/POINativeModule", "spiltTextByWidth", "(Ljava/lang/String;FFF)Ljava/lang/String;"}, text, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3))) {
            return "";
        }
        Intrinsics.checkNotNullParameter(text, "text");
        if (f > 0.0f) {
            try {
                if (text.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && f2 > 0.0f) {
                    if (CubeSettings.LIZ().getUseNewBreakStrategy()) {
                        String strSplitTextWithNewBreakStrategy = splitTextWithNewBreakStrategy(text, f, f2, f3);
                        lynxBridgeHook.hookReturn(strSplitTextWithNewBreakStrategy);
                        return strSplitTextWithNewBreakStrategy;
                    }
                    C1533980pub.LIZJ();
                    C1516420pSH c1516420pSH = C1516420pSH.LIZ;
                    Context contextLIZIZ = c1516420pSH.LIZIZ();
                    if (contextLIZIZ == null) {
                        C1533980pub.LIZJ();
                        contextLIZIZ = c1516420pSH.LIZ();
                    }
                    float fLIZ2 = C1516410pSG.LIZ(contextLIZIZ, f);
                    int length = text.length();
                    TextPaint textPaint = new TextPaint();
                    if (f3 < 1.0f) {
                        fLIZ = RangesKt___RangesKt.coerceAtMost(C1516410pSG.LIZLLL(contextLIZIZ, f2), C1516410pSG.LIZ(contextLIZIZ, f2) * 1.15f);
                    } else {
                        fLIZ = C1516410pSG.LIZ(contextLIZIZ, f2) * RangesKt___RangesKt.coerceAtMost(f3, 1.15f);
                    }
                    textPaint.setTextSize(fLIZ);
                    StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, length, textPaint, (int) fLIZ2);
                    Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(\n                …t()\n                    )");
                    StaticLayout staticLayoutBuild = builderObtain.build();
                    Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "if (Build.VERSION.SDK_IN…      )\n                }");
                    if (staticLayoutBuild.getLineCount() > 1) {
                        text = text.substring(0, staticLayoutBuild.getLineEnd(0));
                        Intrinsics.checkNotNullExpressionValue(text, "substring(...)");
                    }
                    lynxBridgeHook.hookReturn(text);
                    return text;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.cu.br.poi12", "spitebwid1", "java/lang/Exception", ProfileManager.VERSION);
                C2333271GEw.LIZJ("POINativeModule spiltTextByWidth error", e);
                LynxBridgeHook.INSTANCE.hookReturn("");
                return "";
            }
        }
        lynxBridgeHook.hookReturn("");
        return "";
    }
}
