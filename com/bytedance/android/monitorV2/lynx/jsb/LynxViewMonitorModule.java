package com.bytedance.android.monitorV2.lynx.jsb;

import O.O;
import X.C1547190qFu;
import X.C1GVT;
import X.C2305641F6p;
import X.C2337721GVz;
import X.C2337951GWw;
import X.C2338371GYm;
import android.content.Context;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.exception.HybridCrashHelper;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.lynx.jsbridge.Arguments;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxViewMonitorModule extends LynxModule {
    public static final C2338371GYm Companion = new Object() { // from class: X.1GYm
    };

    private final JSONObject convertJson(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        try {
            return new JSONObject(readableMap.toHashMap());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.js.lyn42", "con1j", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return null;
        }
    }

    private final int getCanSample(ReadableMap readableMap) {
        int i = readableMap.getInt("level", 2);
        int i2 = readableMap.getInt("canSample", 1);
        boolean z = readableMap.getBoolean("canSample", true);
        if (readableMap.hasKey("level")) {
            return i;
        }
        if (!readableMap.hasKey("canSample") || (i2 != 0 && z)) {
            return 2;
        }
        return 0;
    }

    private final C2337721GVz getError(ReadableMap readableMap) {
        C2337721GVz c2337721GVz = new C2337721GVz();
        try {
            c2337721GVz.LIZ = "lynx_error_custom";
            c2337721GVz.LIZIZ = 201;
            c2337721GVz.LIZJ = String.valueOf(convertJson(readableMap));
            return c2337721GVz;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.ly.js.lyn42", "ger", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
            return c2337721GVz;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewMonitorModule(Context context, Object param) {
        super(context, param);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @LynxMethod
    public final void getInfo(ReadableMap readableMap, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/monitorV2/lynx/jsb/LynxViewMonitorModule", "getInfo", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("sdk_version", "9.2.0");
        if (callback != null) {
            callback.invoke(writableMapCreateMap);
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void config(ReadableMap readableMap, Callback callback) throws JSONException, InterruptedException {
        String str;
        String str2;
        HashMap<String, Object> hashMap;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/monitorV2/lynx/jsb/LynxViewMonitorModule", "config", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        MonitorLog.i("LynxViewMonitorModule", "config");
        if (this.mParam == null) {
            lynxBridgeHook.hookReturn(null);
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("errorCode", -1);
        Object obj = this.mParam;
        if (obj instanceof LynxViewProvider) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider");
            LynxView lynxView = ((LynxViewProvider) obj).LIZ;
            if (lynxView != null) {
                JSONObject value = C1GVT.LIZ(convertJson(readableMap));
                LynxViewNavigationDataManager lynxViewNavigationDataManager = LynxViewDataManager.j.LIZ(lynxView, null).d;
                if (lynxViewNavigationDataManager != null) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    if (Intrinsics.areEqual("jsBase", "jsBase")) {
                        if (StringsKt__StringsKt.isBlank(lynxViewNavigationDataManager.e)) {
                            String it = value.optString("bid");
                            Intrinsics.checkNotNullExpressionValue(it, "it");
                            lynxViewNavigationDataManager.e = it;
                        }
                        JSONObject jSONObjectMerge = JsonUtils.merge(lynxViewNavigationDataManager.g, value);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectMerge, "merge(this.jsConf, value)");
                        lynxViewNavigationDataManager.g = jSONObjectMerge;
                        if (!StringsKt__StringsKt.isBlank(lynxViewNavigationDataManager.e)) {
                            String str3 = HybridCrashHelper.LIZ;
                            HybridCrashHelper.LIZ(lynxViewNavigationDataManager.j, lynxViewNavigationDataManager.e);
                        }
                    }
                    writableMapCreateMap.putInt("errorCode", 0);
                }
                SLMonitorCompat.LIZ.getClass();
                if (SLMonitorCompat.LIZIZ && (str = LynxViewDataManager.j.LIZ(lynxView, null).h) != null && (!StringsKt__StringsKt.isBlank(str)) && (str2 = LynxViewDataManager.j.LIZ(lynxView, null).h) != null) {
                    SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(str2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (readableMap != null && (hashMap = readableMap.toHashMap()) != null) {
                        linkedHashMap.putAll(hashMap);
                    }
                    sLAnnieXMonitorLIZ.LJ(linkedHashMap, new ALambdaS915S0100000_31(callback, 51));
                }
            }
        }
        SLMonitorCompat.LIZ.getClass();
        if (!SLMonitorCompat.LIZIZ && callback != null) {
            callback.invoke(writableMapCreateMap);
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void customReport(ReadableMap readableMap, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/monitorV2/lynx/jsb/LynxViewMonitorModule", "customReport", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        MonitorLog.i("LynxViewMonitorModule", "customReport");
        if (readableMap != null && this.mParam != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("errorCode", -1);
            Object obj = this.mParam;
            if (obj instanceof LynxViewProvider) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider");
                LynxView lynxView = ((LynxViewProvider) obj).LIZ;
                if (lynxView != null) {
                    try {
                        String string = readableMap.getString("eventName", "");
                        ReadableMap map = readableMap.getMap("category");
                        ReadableMap map2 = readableMap.getMap("metrics");
                        ReadableMap map3 = readableMap.getMap("timing");
                        ReadableMap map4 = readableMap.getMap(MiPushMessage.KEY_EXTRA);
                        String string2 = readableMap.getString("bid");
                        int canSample = getCanSample(readableMap);
                        CustomInfo.Builder builder = new CustomInfo.Builder(string);
                        builder.setBid(string2);
                        builder.setUrl(lynxView.getTemplateUrl());
                        builder.setCategory(convertJson(map));
                        builder.setMetric(convertJson(map2));
                        builder.setExtra(convertJson(map4));
                        builder.setTiming(convertJson(map3));
                        builder.setSample(canSample);
                        CustomInfo customInfo = builder.build();
                        LynxViewMonitor.Companion.getINSTANCE();
                        Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
                        LynxViewMonitor.LIZLLL(lynxView, customInfo);
                        writableMapCreateMap.putInt("errorCode", 0);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.mon1.ly.js.lyn42", "cusr", "java/lang/Exception", ProfileManager.VERSION);
                        writableMapCreateMap.putString("errorMessage", O.C("cause: ", e.getMessage()));
                        ExceptionUtil.handleException(e);
                    }
                } else {
                    writableMapCreateMap.putString("errorMessage", "view is empty.");
                }
            } else {
                writableMapCreateMap.putString("errorMessage", "mParam is not LynxViewProvider.");
            }
            if (callback != null) {
                callback.invoke(writableMapCreateMap);
            }
            LynxBridgeHook.INSTANCE.hookReturn(null);
            return;
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void reportJSError(ReadableMap readableMap, Callback callback) {
        boolean z;
        String str;
        String str2;
        String str3;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/monitorV2/lynx/jsb/LynxViewMonitorModule", "reportJSError", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        MonitorLog.i("LynxViewMonitorModule", "reportJSError");
        CommonEvent commonEventLIZ = C2337951GWw.LIZ("js_exception", null);
        if (readableMap != null && this.mParam != null) {
            z = false;
        } else {
            z = true;
        }
        HybridEvent.TerminateType terminateType = HybridEvent.TerminateType.PARAM_EXCEPTION;
        commonEventLIZ.LJIIIIZZ(z, terminateType);
        if (z) {
            lynxBridgeHook.hookReturn(null);
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("errorCode", -1);
        Object obj = this.mParam;
        if (obj instanceof LynxViewProvider) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider");
            LynxView lynxView = ((LynxViewProvider) obj).LIZ;
            if (lynxView != null) {
                C2337721GVz error = getError(readableMap);
                commonEventLIZ.LJIILL = error;
                LynxViewMonitor.Companion.getINSTANCE().getClass();
                LynxViewMonitor.LJFF(lynxView, error, commonEventLIZ);
                writableMapCreateMap.putInt("errorCode", 0);
                SLMonitorCompat.LIZ.getClass();
                if (SLMonitorCompat.LIZIZ && (str = LynxViewDataManager.j.LIZ(lynxView, null).h) != null && (!StringsKt__StringsKt.isBlank(str)) && (str2 = LynxViewDataManager.j.LIZ(lynxView, null).h) != null && (str3 = error.LIZJ) != null) {
                    C1547190qFu.LIZ.LIZ(str2).LJIILLIIL(new C2305641F6p(str3, 201), new ALambdaS915S0100000_31(callback, 52));
                }
            } else {
                commonEventLIZ.onEventTerminated(terminateType);
            }
        } else {
            commonEventLIZ.onEventTerminated(terminateType);
        }
        SLMonitorCompat.LIZ.getClass();
        if (!SLMonitorCompat.LIZIZ && callback != null) {
            callback.invoke(writableMapCreateMap);
        }
        lynxBridgeHook.hookReturn(null);
    }
}
