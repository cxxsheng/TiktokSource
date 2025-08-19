package com.bytedance.android.monitor.lynx.jsb;

import X.C2337581GVl;
import X.C2338231GXy;
import X.C2338361GYl;
import android.content.Context;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.jsbridge.Arguments;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TypeCastException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxMonitorModule extends LynxModule {
    public static final C2338361GYl Companion = new Object() { // from class: X.1GYl
    };
    public final Gson gson;

    private final JSONObject convertJson(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        try {
            return new JSONObject(this.gson.toJson(readableMap));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon.ly.js.LynxMonitorModule", "con1j", "java/lang/Throwable", ProfileManager.VERSION);
            C2337581GVl.LIZ();
            return null;
        }
    }

    private final C2338231GXy getError(ReadableMap readableMap) {
        C2338231GXy c2338231GXy = new C2338231GXy();
        try {
            c2338231GXy.LIZIZ = "lynx_error_custom";
            c2338231GXy.LIZJ = 201;
            c2338231GXy.LIZLLL = String.valueOf(convertJson(readableMap));
            return c2338231GXy;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.js.LynxMonitorModule", "ger", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
            return c2338231GXy;
        }
    }

    public LynxMonitorModule(Context context, Object obj) {
        super(context, obj);
        this.gson = new Gson();
    }

    @LynxMethod
    public final void reportJSError(ReadableMap readableMap, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/monitor/lynx/jsb/LynxMonitorModule", "reportJSError", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        if (readableMap != null && this.mParam != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("errorCode", -1);
            Object obj = this.mParam;
            if (obj instanceof MonitorViewProvider) {
                if (obj != null) {
                    LynxView view = ((MonitorViewProvider) obj).getView();
                    if (view != null) {
                        LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
                        LynxMonitor.LJIIIIZZ.LJIIIZ(getError(readableMap), view);
                        writableMapCreateMap.putInt("errorCode", 0);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.monitor.lynx.jsb.MonitorViewProvider");
                }
            }
            if (callback != null) {
                callback.invoke(writableMapCreateMap);
            }
            lynxBridgeHook.hookReturn(null);
            return;
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void customReport(ReadableMap readableMap, Callback callback) {
        boolean z;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/monitor/lynx/jsb/LynxMonitorModule", "customReport", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        if (readableMap != null && this.mParam != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("errorCode", -1);
            Object obj = this.mParam;
            if (obj instanceof MonitorViewProvider) {
                if (obj != null) {
                    LynxView view = ((MonitorViewProvider) obj).getView();
                    if (view != null) {
                        try {
                            String string = readableMap.getString("eventName", "");
                            ReadableMap map = readableMap.getMap("category");
                            ReadableMap map2 = readableMap.getMap("metrics");
                            ReadableMap map3 = readableMap.getMap("timing");
                            ReadableMap map4 = readableMap.getMap(MiPushMessage.KEY_EXTRA);
                            int i = readableMap.getInt("canSample", 1);
                            LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
                            String templateUrl = view.getTemplateUrl();
                            JSONObject jSONObjectConvertJson = convertJson(map);
                            JSONObject jSONObjectConvertJson2 = convertJson(map2);
                            JSONObject jSONObjectConvertJson3 = convertJson(map4);
                            JSONObject jSONObjectConvertJson4 = convertJson(map3);
                            if (i == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            lynxMonitor.LJIIIIZZ(view, string, templateUrl, jSONObjectConvertJson, jSONObjectConvertJson2, jSONObjectConvertJson3, jSONObjectConvertJson4, null, z);
                            writableMapCreateMap.putInt("errorCode", 0);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.js.LynxMonitorModule", "cusr", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cause: ");
                            sb.append(e.getMessage());
                            writableMapCreateMap.putString("errorMessage", StringBuilderCache.release(sb));
                            C2337581GVl.LIZ();
                        }
                    } else {
                        writableMapCreateMap.putString("errorMessage", "view is empty.");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.monitor.lynx.jsb.MonitorViewProvider");
                }
            } else {
                writableMapCreateMap.putString("errorMessage", "mParam is not MonitorViewProvider.");
            }
            if (callback != null) {
                callback.invoke(writableMapCreateMap);
            }
            LynxBridgeHook.INSTANCE.hookReturn(null);
            return;
        }
        lynxBridgeHook.hookReturn(null);
    }
}
