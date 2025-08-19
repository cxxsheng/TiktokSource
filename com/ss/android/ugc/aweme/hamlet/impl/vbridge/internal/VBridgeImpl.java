package com.ss.android.ugc.aweme.hamlet.impl.vbridge.internal;

import O.O;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeAPI;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeRemoteMsgHook;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.RemoteUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeEventCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.BridgeMsg;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.CallEntity;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.MethodInfo;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.ParamInfo;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.MethodUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.MsgPacker;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.ThreadPool;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.TypeUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class VBridgeImpl implements IVBridge, Handler.Callback {
    public String mCurrentTunnel;
    public volatile long mLastCallbackId;
    public Handler mainHandler;
    public Handler timeoutChecker;
    public static List<String> NUMBER_TYPE = new ArrayList(10);
    public static List<String> STRING_TYPE = new ArrayList(1);
    public static List<String> BOOLEAN_TYPE = new ArrayList(2);
    public long maxTimeout = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public boolean mCheckParamNull = true;
    public List<String> moduleClassList = new ArrayList();
    public Map<String, MethodInfo> methodMap = new ConcurrentHashMap();
    public Map<String, IVBridgeAPI> apiMap = new ConcurrentHashMap();
    public Map<Long, CallEntity> callbackMap = new ConcurrentHashMap();
    public Map<String, Set<VBridgeEventCallback>> eventCallbackMap = new ConcurrentHashMap();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_ugc_aweme_hamlet_impl_vbridge_internal_VBridgeImpl_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    private synchronized long getCallBackId() {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) * 1000;
        if (jCurrentTimeMillis > this.mLastCallbackId) {
            this.mLastCallbackId = jCurrentTimeMillis;
            return jCurrentTimeMillis;
        }
        this.mLastCallbackId++;
        return this.mLastCallbackId;
    }

    static {
        NUMBER_TYPE.add(Integer.TYPE.getSimpleName());
        NUMBER_TYPE.add(Integer.class.getSimpleName());
        NUMBER_TYPE.add(Long.TYPE.getSimpleName());
        NUMBER_TYPE.add(Long.class.getSimpleName());
        NUMBER_TYPE.add(Float.TYPE.getSimpleName());
        NUMBER_TYPE.add(Float.class.getSimpleName());
        NUMBER_TYPE.add(Short.TYPE.getSimpleName());
        NUMBER_TYPE.add(Short.class.getSimpleName());
        NUMBER_TYPE.add(Double.TYPE.getSimpleName());
        NUMBER_TYPE.add(Double.class.getSimpleName());
        STRING_TYPE.add(String.class.getSimpleName());
        BOOLEAN_TYPE.add(Boolean.TYPE.getSimpleName());
        BOOLEAN_TYPE.add(Boolean.class.getSimpleName());
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void setCheckParamNull(boolean z) {
        this.mCheckParamNull = z;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void call(String str) {
        call(str, (JSONObject) null);
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public boolean hasNativeAPI(String str) {
        Map<String, MethodInfo> map = this.methodMap;
        if (map != null) {
            return map.containsKey(str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void setCallbackTimeout(long j) {
        if (j <= 0) {
            VBridgeLogger.w("timeout must >0");
        } else {
            this.maxTimeout = j;
        }
    }

    private Object getDefaultValue(String str) {
        if (NUMBER_TYPE.contains(str)) {
            return 0;
        }
        if (BOOLEAN_TYPE.contains(str)) {
            return Boolean.FALSE;
        }
        if (STRING_TYPE.contains(str)) {
            return "";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void registerAPI(IVBridgeAPI iVBridgeAPI) throws Exception {
        if (iVBridgeAPI == null) {
            return;
        }
        if (!TextUtils.isEmpty(iVBridgeAPI.getName())) {
            if (!this.apiMap.containsKey(iVBridgeAPI.getName())) {
                this.apiMap.put(iVBridgeAPI.getName(), iVBridgeAPI);
                return;
            }
            return;
        }
        throw new Exception("registerAPI name can not be null.");
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void unListen(String str) {
        if (TextUtils.isEmpty(str)) {
            VBridgeLogger.w("target can't be null or empty.");
        } else {
            this.eventCallbackMap.remove(str);
        }
    }

    public VBridgeImpl(String str) {
        TransmitHandler transmitHandler = new TransmitHandler(this);
        QmiHandler.setName2(transmitHandler, "VBridgeImpl_<init>_timeoutChecker");
        this.timeoutChecker = transmitHandler;
        transmitHandler.sendEmptyMessage(0);
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "VBridgeImpl_<init>_mainHandler");
        this.mainHandler = transmitHandler2;
        this.mCurrentTunnel = str;
    }

    private boolean handleRemoteCallback(BridgeMsg bridgeMsg) {
        if (bridgeMsg.getType() != 0) {
            return false;
        }
        long callbackId = bridgeMsg.getCallbackId();
        CallEntity callEntity = this.callbackMap.get(Long.valueOf(callbackId));
        if (callEntity == null) {
            VBridgeLogger.d("CallEntity empty.");
            return false;
        }
        VBridgeCallback callback = callEntity.getCallback();
        if (callback == null) {
            VBridgeLogger.d("Callback empty.");
            return false;
        }
        if (bridgeMsg.getCode() != 0) {
            callback.onFailed(bridgeMsg.getCode(), bridgeMsg.getFailMsg());
        } else {
            callback.onSuccess(bridgeMsg.getData());
        }
        this.callbackMap.remove(Long.valueOf(callbackId));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void registerModule(IVBridgeModule iVBridgeModule) {
        if (iVBridgeModule == null) {
            VBridgeLogger.w("module can't be null.");
            return;
        }
        if (!this.moduleClassList.contains(iVBridgeModule.getClass().getName())) {
            MethodUtil.parseModule(iVBridgeModule, this.methodMap);
            this.moduleClassList.add(iVBridgeModule.getClass().getName());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already register:");
            sb.append(iVBridgeModule.getClass().getName());
            VBridgeLogger.d(StringBuilderCache.release(sb));
        }
    }

    public boolean com_ss_android_ugc_aweme_hamlet_impl_vbridge_internal_VBridgeImpl_fork_by_async_handleMessage(Message message) {
        VBridgeCallback callback;
        long timeout;
        if (this.callbackMap.size() > 0) {
            for (Long l : this.callbackMap.keySet()) {
                CallEntity callEntity = this.callbackMap.get(l);
                if (callEntity != null && (callback = callEntity.getCallback()) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - callEntity.getAddTime();
                    if (callEntity.getTimeout() > 0) {
                        timeout = callEntity.getTimeout();
                    } else {
                        timeout = this.maxTimeout;
                    }
                    if (jCurrentTimeMillis >= timeout) {
                        this.callbackMap.remove(l);
                        callback.onTimeout();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CallBack Timeout{name:");
                        sb.append(callEntity.getCallName());
                        sb.append(",addTime:");
                        sb.append(callEntity.getAddTime());
                        sb.append("}");
                        VBridgeLogger.d(StringBuilderCache.release(sb));
                    }
                }
            }
        }
        this.timeoutChecker.sendEmptyMessageDelayed(0, 1000L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callNativeMethod$1(MethodInfo methodInfo, VBridgeContext vBridgeContext) {
        MethodUtil.callMethod(methodInfo.getMethod(), methodInfo.getObj(), buildParamList(vBridgeContext, methodInfo));
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void sendEvent(String str, Map<String, Object> map) {
        if (map != null) {
            sendEvent(str, new JSONObject(map));
        } else {
            sendEvent(str, (JSONObject) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void handleMsgFromRemote(final JSONObject jSONObject, final IVBridgeRemoteMsgHook iVBridgeRemoteMsgHook) {
        final BridgeMsg bridgeMsgUnPacketMsg = MsgPacker.unPacketMsg(jSONObject);
        if (bridgeMsgUnPacketMsg.getIsCallback() == 1) {
            this.mainHandler.post(new Runnable() { // from class: X.12T6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$handleMsgFromRemote$0(bridgeMsgUnPacketMsg, iVBridgeRemoteMsgHook, jSONObject);
                }
            });
        } else {
            handleRemoteCall(bridgeMsgUnPacketMsg, iVBridgeRemoteMsgHook);
        }
    }

    public void sendEvent(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            VBridgeLogger.w("event can't be null or empty.");
        } else {
            RemoteUtil.callRemoteBridge(this.mCurrentTunnel, MsgPacker.packetEventMsg(str, jSONObject));
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void unListen(String str, VBridgeEventCallback vBridgeEventCallback) {
        if (TextUtils.isEmpty(str)) {
            VBridgeLogger.w("target can't be null or empty.");
            return;
        }
        Set<VBridgeEventCallback> set = this.eventCallbackMap.get(str);
        if (set != null) {
            set.remove(vBridgeEventCallback);
        }
    }

    private void callNativeMethod(final VBridgeContext vBridgeContext, final MethodInfo methodInfo) {
        if (vBridgeContext.getBridgeMsg() == null) {
            return;
        }
        String strCheckParam = checkParam(vBridgeContext, methodInfo);
        if (!TextUtils.isEmpty(strCheckParam)) {
            vBridgeContext.callBackFailed(101, strCheckParam);
        } else if (methodInfo.isThreading()) {
            ThreadPool.submit(new Runnable() { // from class: X.12T7
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$callNativeMethod$1(methodInfo, vBridgeContext);
                }
            });
        } else {
            MethodUtil.callMethod(methodInfo.getMethod(), methodInfo.getObj(), buildParamList(vBridgeContext, methodInfo));
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void call(String str, Map<String, Object> map) {
        if (map != null) {
            call(str, new JSONObject(map));
        } else {
            call(str, (JSONObject) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void listen(String str, VBridgeEventCallback vBridgeEventCallback) {
        if (TextUtils.isEmpty(str)) {
            VBridgeLogger.w("target can't be null or empty.");
            return;
        }
        Set<VBridgeEventCallback> concurrentHashSet = this.eventCallbackMap.get(str);
        if (concurrentHashSet == null) {
            concurrentHashSet = new ConcurrentHashSet<>();
            this.eventCallbackMap.put(str, concurrentHashSet);
        }
        concurrentHashSet.add(vBridgeEventCallback);
    }

    private List<Object> buildParamList(VBridgeContext vBridgeContext, MethodInfo methodInfo) {
        ArrayList arrayList = new ArrayList();
        for (ParamInfo paramInfo : methodInfo.getParams()) {
            if (paramInfo.getSimpleType().equals("VBridgeContext")) {
                arrayList.add(vBridgeContext);
            } else if (vBridgeContext.getBridgeMsg().getParam() != null) {
                Object objOpt = vBridgeContext.getBridgeMsg().getParam().opt(paramInfo.getName());
                if (objOpt == null && paramInfo.isOptional()) {
                    objOpt = getDefaultValue(paramInfo.getSimpleType());
                }
                arrayList.add(convertParam(paramInfo.getSimpleType(), paramInfo.getType(), objOpt));
            }
        }
        return arrayList;
    }

    private String checkParam(VBridgeContext vBridgeContext, MethodInfo methodInfo) {
        if (!this.mCheckParamNull) {
            return null;
        }
        JSONObject param = vBridgeContext.getBridgeMsg().getParam();
        StringBuilder sb = null;
        for (ParamInfo paramInfo : methodInfo.getParams()) {
            if (!paramInfo.getSimpleType().equals("VBridgeContext")) {
                if (param == null) {
                    if (sb == null) {
                        sb = new StringBuilder("lack all params.");
                    }
                } else if (!param.has(paramInfo.getName()) && !paramInfo.isOptional()) {
                    if (sb == null) {
                        sb = new StringBuilder("lack params:");
                    }
                    sb.append("[");
                    sb.append(paramInfo.getSimpleType());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(paramInfo.getName());
                    sb.append("]");
                }
            }
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }

    private void call(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            VBridgeLogger.w("target can't be null or empty.");
        } else {
            RemoteUtil.callRemoteBridge(this.mCurrentTunnel, MsgPacker.packetCallMsg(str, jSONObject, getCallBackId()));
        }
    }

    private void handleRemoteCall(BridgeMsg bridgeMsg, IVBridgeRemoteMsgHook iVBridgeRemoteMsgHook) {
        Set<VBridgeEventCallback> set;
        VBridgeContext vBridgeContext = new VBridgeContext(this.mCurrentTunnel, bridgeMsg);
        int type = bridgeMsg.getType();
        if (type != 0) {
            if (type == 3 && (set = this.eventCallbackMap.get(bridgeMsg.getTarget())) != null && set.size() > 0) {
                Iterator<VBridgeEventCallback> it = set.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onVBridgeEvent(bridgeMsg.getTarget(), bridgeMsg.getData());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.in.VBridgeImpl", "handleRemoteCall", "java/lang/Exception", ProfileManager.VERSION);
                        VBridgeLogger.e("callback event throw exception.", e);
                    }
                }
            }
            if (iVBridgeRemoteMsgHook != null) {
                iVBridgeRemoteMsgHook.onRemoteCallMsg(bridgeMsg);
                return;
            }
            return;
        }
        IVBridgeAPI iVBridgeAPI = this.apiMap.get(bridgeMsg.getTarget());
        if (iVBridgeAPI != null) {
            iVBridgeAPI.onCall(vBridgeContext, bridgeMsg.getParam());
            return;
        }
        MethodInfo methodInfo = this.methodMap.get(bridgeMsg.getTarget());
        if (methodInfo == null) {
            vBridgeContext.callBackFailed(100, O.C("method:[", bridgeMsg.getTarget(), "] not support."));
        } else {
            callNativeMethod(vBridgeContext, methodInfo);
        }
    }

    private void call(String str, JSONObject jSONObject, VBridgeCallback vBridgeCallback) {
        call(str, jSONObject, vBridgeCallback, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMsgFromRemote$0(BridgeMsg bridgeMsg, IVBridgeRemoteMsgHook iVBridgeRemoteMsgHook, JSONObject jSONObject) {
        boolean zHandleRemoteCallback = handleRemoteCallback(bridgeMsg);
        if (iVBridgeRemoteMsgHook != null) {
            iVBridgeRemoteMsgHook.afterHandleRemoteCallback(zHandleRemoteCallback, bridgeMsg, jSONObject);
        }
    }

    private Object convertParam(String str, String str2, Object obj) {
        if (obj != null && !"null".equalsIgnoreCase(obj.toString())) {
            if ("List".equals(str)) {
                if (obj instanceof JSONArray) {
                    return TypeUtil.convertToList(obj);
                }
            } else if ("Map".equals(str) && (obj instanceof JSONObject)) {
                return TypeUtil.convertToMap(obj);
            }
            return obj;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void call(String str, Map<String, Object> map, VBridgeCallback vBridgeCallback) {
        if (map != null) {
            call(str, new JSONObject(map), vBridgeCallback);
        } else {
            call(str, (JSONObject) null, vBridgeCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridge
    public void call(String str, Map<String, Object> map, VBridgeCallback vBridgeCallback, long j) {
        if (map != null) {
            call(str, new JSONObject(map), vBridgeCallback, j);
        } else {
            call(str, (JSONObject) null, vBridgeCallback, j);
        }
    }

    private void call(String str, JSONObject jSONObject, VBridgeCallback vBridgeCallback, long j) {
        long callBackId;
        if (TextUtils.isEmpty(str)) {
            VBridgeLogger.w("target can't be null or empty.");
            return;
        }
        if (vBridgeCallback != null) {
            callBackId = getCallBackId();
            if (!this.callbackMap.containsKey(Long.valueOf(callBackId))) {
                CallEntity callEntity = new CallEntity();
                callEntity.setTimeout(j);
                callEntity.setAddTime(System.currentTimeMillis());
                callEntity.setCallback(vBridgeCallback);
                callEntity.setCallName(str);
                this.callbackMap.put(Long.valueOf(callBackId), callEntity);
            } else {
                VBridgeLogger.e("callback not registered because same callbackId already exists", null);
            }
        } else {
            callBackId = 0;
        }
        RemoteUtil.callRemoteBridge(this.mCurrentTunnel, MsgPacker.packetCallMsg(str, jSONObject, callBackId));
    }
}
