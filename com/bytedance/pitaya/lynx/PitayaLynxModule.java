package com.bytedance.pitaya.lynx;

import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.pitaya.lynx.PitayaLynxModule;
import com.lynx.jsbridge.LynxContextModule;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class PitayaLynxModule extends LynxContextModule implements ReflectionCall {
    public final String mHostAid;

    @LynxMethod
    public boolean isPreloadReady() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "isPreloadReady", "()Z"}, new Object[0])) {
            return false;
        }
        String str = this.mHostAid;
        if (str == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        boolean zIsPreloadReady = PitayaCoreFactory.getCore(str).isPreloadReady();
        lynxBridgeHook.hookReturn(Boolean.valueOf(zIsPreloadReady));
        return zIsPreloadReady;
    }

    @LynxMethod
    public boolean isReady() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "isReady", "()Z"}, new Object[0])) {
            return false;
        }
        String str = this.mHostAid;
        if (str == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        boolean zIsReady = PitayaCoreFactory.getCore(str).isReady();
        lynxBridgeHook.hookReturn(Boolean.valueOf(zIsReady));
        return zIsReady;
    }

    public static JavaOnlyArray toArray(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        if (jSONArray == null) {
            return javaOnlyArray;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                javaOnlyArray.add(toMap((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                javaOnlyArray.add(toArray((JSONArray) objOpt));
            } else {
                javaOnlyArray.add(objOpt);
            }
        }
        return javaOnlyArray;
    }

    public static JavaOnlyMap toMap(JSONObject jSONObject) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (jSONObject == null) {
            return javaOnlyMap;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                javaOnlyMap.put(next, toMap((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                javaOnlyMap.put(next, toArray((JSONArray) objOpt));
            } else {
                javaOnlyMap.put(next, objOpt);
            }
        }
        return javaOnlyMap;
    }

    @LynxMethod
    public boolean registerAppLogRunEventCallback2(final String str) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "registerAppLogRunEventCallback2", "(Ljava/lang/String;)Z"}, str)) {
            return false;
        }
        String str2 = this.mHostAid;
        if (str2 == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        PitayaCoreFactory.getCore(str2).registerApplogRunEventCallback(str, new PTYTaskResultCallback() { // from class: X.18qE
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public final void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                this.a.lambda$registerAppLogRunEventCallback2$2(str, z, pTYError, pTYTaskData, pTYPackageInfo);
            }
        });
        lynxBridgeHook.hookReturn(Boolean.TRUE);
        return true;
    }

    @LynxMethod
    public boolean registerMessageHandler2(final String str) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "registerMessageHandler2", "(Ljava/lang/String;)Z"}, str)) {
            return false;
        }
        String str2 = this.mHostAid;
        if (str2 == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        PitayaCoreFactory.getCore(str2).registerMessageHandler(str, new PTYMessageHandler() { // from class: X.18qF
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public final JSONObject onMessage(JSONObject jSONObject) {
                return this.a.lambda$registerMessageHandler2$0(str, jSONObject);
            }
        });
        lynxBridgeHook.hookReturn(Boolean.TRUE);
        return true;
    }

    @LynxMethod
    public boolean removeApplogRunEventCallback(String str) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "removeApplogRunEventCallback", "(Ljava/lang/String;)Z"}, str)) {
            return false;
        }
        String str2 = this.mHostAid;
        if (str2 == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        PitayaCoreFactory.getCore(str2).removeApplogRunEventCallback(str);
        lynxBridgeHook.hookReturn(Boolean.TRUE);
        return true;
    }

    @LynxMethod
    public boolean removeMessageHandler(String str) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "removeMessageHandler", "(Ljava/lang/String;)Z"}, str)) {
            return false;
        }
        String str2 = this.mHostAid;
        if (str2 == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        PitayaCoreFactory.getCore(str2).removeMessageHandler(str);
        lynxBridgeHook.hookReturn(Boolean.TRUE);
        return true;
    }

    public static String getErrorStr(PTYError pTYError) {
        StringBuilder sb = new StringBuilder("code:");
        sb.append(pTYError.getCode());
        sb.append(",summary:");
        sb.append(pTYError.getSummary());
        List<String> stacks = pTYError.getStacks();
        if (stacks != null) {
            int size = stacks.size();
            sb.append(",stack:");
            for (int i = 0; i < size; i++) {
                sb.append(stacks.get(i));
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public PitayaLynxModule(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.mHostAid = (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ JSONObject lambda$registerMessageHandler2$0(String str, JSONObject jSONObject) {
        JavaOnlyMap map = toMap(jSONObject);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.add(map);
        LynxView lynxView = this.mLynxContext.getLynxView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message_handler_callback_");
        sb.append(str);
        lynxView.sendGlobalEvent(StringBuilderCache.release(sb), javaOnlyArray);
        return null;
    }

    @LynxMethod
    public boolean registerAppLogRunEventCallback(String str, final Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "registerAppLogRunEventCallback", "(Ljava/lang/String;Lcom/lynx/react/bridge/Callback;)Z"}, str, callback)) {
            return false;
        }
        String str2 = this.mHostAid;
        if (str2 == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        PitayaCoreFactory.getCore(str2).registerApplogRunEventCallback(str, new PTYTaskResultCallback() { // from class: X.18qD
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public final void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                PitayaLynxModule.lambda$registerAppLogRunEventCallback$1(callback, z, pTYError, pTYTaskData, pTYPackageInfo);
            }
        });
        lynxBridgeHook.hookReturn(Boolean.TRUE);
        return true;
    }

    @LynxMethod
    public boolean registerMessageHandler(String str, final Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "registerMessageHandler", "(Ljava/lang/String;Lcom/lynx/react/bridge/Callback;)Z"}, str, callback)) {
            return false;
        }
        if (this.mHostAid == null) {
            lynxBridgeHook.hookReturn(Boolean.FALSE);
            return false;
        }
        PitayaCoreFactory.getCore(this.mHostAid).registerMessageHandler(str, new PTYMessageHandler() { // from class: com.bytedance.pitaya.lynx.PitayaLynxModule.2
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject jSONObject) {
                callback.invoke(PitayaLynxModule.toMap(jSONObject));
                return new JSONObject();
            }
        });
        lynxBridgeHook.hookReturn(Boolean.TRUE);
        return true;
    }

    public static /* synthetic */ void lambda$registerAppLogRunEventCallback$1(Callback callback, boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (pTYTaskData != null) {
            javaOnlyMap = toMap(pTYTaskData.getParams());
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        String summary = "success";
        javaOnlyMap2.put("success", Integer.valueOf(z ? 1 : 0));
        if (pTYError != null) {
            summary = pTYError.getSummary();
        }
        javaOnlyMap2.put("msg", summary);
        javaOnlyMap2.put("result", javaOnlyMap);
        javaOnlyMap2.put("pitaya_extra_info", "registerAppLogRunEventCallback was Deprecated, using registerAppLogRunEventCallback2");
        callback.invoke(javaOnlyMap2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerAppLogRunEventCallback2$2(String str, boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (pTYTaskData != null) {
            javaOnlyMap = toMap(pTYTaskData.getParams());
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        String summary = "success";
        javaOnlyMap2.put("success", Integer.valueOf(z ? 1 : 0));
        if (pTYError != null) {
            summary = pTYError.getSummary();
        }
        javaOnlyMap2.put("msg", summary);
        javaOnlyMap2.put("result", javaOnlyMap);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.add(javaOnlyMap2);
        LynxView lynxView = this.mLynxContext.getLynxView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applog_run_event_callback_");
        sb.append(str);
        lynxView.sendGlobalEvent(StringBuilderCache.release(sb), javaOnlyArray);
    }

    @LynxMethod
    public void runTask(String str, ReadableMap readableMap, String str2, float f, final Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/pitaya/lynx/PitayaLynxModule", "runTask", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Ljava/lang/String;FLcom/lynx/react/bridge/Callback;)V"}, str, readableMap, str2, Float.valueOf(f), callback)) {
            return;
        }
        if (this.mHostAid == null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("success", 0);
            javaOnlyMap.put("msg", "mHostAid is null, please set mHostAid first.");
            javaOnlyMap.put("result", new JavaOnlyMap());
            callback.invoke(javaOnlyMap);
            lynxBridgeHook.hookReturn(null);
            return;
        }
        PitayaCoreFactory.getCore(this.mHostAid).runTask(str, new PTYTaskData(new JSONObject(readableMap.toHashMap())), new PTYTaskConfig(false, str2, f), new PTYTaskResultCallback() { // from class: com.bytedance.pitaya.lynx.PitayaLynxModule.1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                if (pTYTaskData != null) {
                    javaOnlyMap2 = PitayaLynxModule.toMap(pTYTaskData.getParams());
                }
                JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
                String errorStr = "success";
                javaOnlyMap3.put("success", Integer.valueOf(z ? 1 : 0));
                if (pTYError != null) {
                    errorStr = PitayaLynxModule.getErrorStr(pTYError);
                }
                javaOnlyMap3.put("msg", errorStr);
                javaOnlyMap3.put("result", javaOnlyMap2);
                callback.invoke(javaOnlyMap3);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
