package com.bytedance.unbridge;

import O.O;
import X.C0JM3;
import X.C19865212hD;
import X.InterfaceC493040JFb;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.AbsBridgeShareCallback;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.CommonBridgeShareContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.bytedance.unbridge.exception.MethodExistException;
import com.bytedance.unbridge.model.BridgeMsg;
import com.bytedance.unbridge.model.CallEntity;
import com.bytedance.unbridge.model.MethodInfo;
import com.bytedance.unbridge.model.ParamInfo;
import com.bytedance.unbridge.utils.LogUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class a implements IUNBridge, Handler.Callback {
    public static List<String> l = new ArrayList(10);

    /* renamed from: m, reason: collision with root package name */
    public static List<String> f8144m = new ArrayList(1);
    public static List<String> n = new ArrayList(2);
    public Handler g;
    public Handler h;
    public InterfaceC493040JFb k;
    public long i = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public boolean j = true;
    public List<IBridgeModule> a = new ArrayList();
    public List<String> b = new ArrayList();
    public List<String> c = new ArrayList();
    public Map<String, MethodInfo> d = new ConcurrentHashMap();
    public Map<String, CallEntity> e = new ConcurrentHashMap();
    public Map<String, UNBridgeCallback> f = new ConcurrentHashMap();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_unbridge_a_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public InterfaceC493040JFb getBridgeInterceptor() {
        return this.k;
    }

    /* renamed from: com.bytedance.unbridge.a$a, reason: collision with other inner class name */
    public class RunnableC0136a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ BridgeMsg a;

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            BridgeMsg bridgeMsg = this.a;
            aVar.getClass();
            LogUtil.d("handleUnityCallback");
            if (bridgeMsg.getType() == 0) {
                String callbackId = bridgeMsg.getCallbackId();
                CallEntity callEntity = aVar.e.get(callbackId);
                if (callEntity == null) {
                    LogUtil.d("CallEntity empty.");
                    return;
                }
                UNBridgeCallback callback = callEntity.getCallback();
                if (callback == null) {
                    LogUtil.d("Callback empty.");
                    return;
                }
                if (bridgeMsg.getCode() != 0) {
                    callback.onFailed(bridgeMsg.getCode(), bridgeMsg.getFailMsg());
                } else {
                    callback.onSuccess(bridgeMsg.getData());
                }
                aVar.e.remove(callbackId);
            }
        }

        public RunnableC0136a(BridgeMsg bridgeMsg) {
            this.a = bridgeMsg;
        }
    }

    public a() {
        TransmitHandler transmitHandler = new TransmitHandler(this);
        this.g = transmitHandler;
        transmitHandler.sendEmptyMessage(0);
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "a_<init>_h");
        this.h = transmitHandler2;
    }

    static {
        l.add(Integer.TYPE.getSimpleName());
        l.add(Integer.class.getSimpleName());
        l.add(Long.TYPE.getSimpleName());
        l.add(Long.class.getSimpleName());
        l.add(Float.TYPE.getSimpleName());
        l.add(Float.class.getSimpleName());
        l.add(Short.TYPE.getSimpleName());
        l.add(Short.class.getSimpleName());
        l.add(Double.TYPE.getSimpleName());
        l.add(Double.class.getSimpleName());
        f8144m.add(String.class.getSimpleName());
        n.add(Boolean.TYPE.getSimpleName());
        n.add(Boolean.class.getSimpleName());
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void setBridgeInterceptor(InterfaceC493040JFb interfaceC493040JFb) {
        this.k = interfaceC493040JFb;
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void setCheckParamNull(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str) {
        call(str, (JSONObject) null);
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public boolean hasNativeAPI(String str) {
        Map<String, MethodInfo> map = this.d;
        if (map != null) {
            return map.containsKey(str);
        }
        return false;
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void setCallbackTimeout(long j) {
        if (j <= 0) {
            LogUtil.w("timeout must >0");
        } else {
            this.i = j;
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void registerEvent(String str) {
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("event can't be null or empty.");
        } else if (!this.b.contains(str)) {
            this.b.add(str);
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void unListen(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("target can't be null or empty.");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("native_sdk_ver", 3);
            jSONObject.put("msg_id", C19865212hD.LIZIZ());
            jSONObject.put("type", 2);
            jSONObject.put("source", 2);
            jSONObject.put("target", str);
            jSONObject.put("callback_id", "");
            jSONObject.put("param", (Object) null);
            jSONObject.put("code", 0);
            jSONObject.put("failMsg", (Object) null);
            jSONObject.put("data", (Object) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "packUnListenMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("packUnListenMsg", e);
        }
        e.a(jSONObject);
        if (this.f.containsKey(str)) {
            this.f.remove(str);
        }
    }

    public boolean com_bytedance_unbridge_a_fork_by_async_handleMessage(Message message) {
        UNBridgeCallback callback;
        long timeout;
        LogUtil.d("Timeout Tick.");
        if (this.e.size() > 0) {
            for (String str : this.e.keySet()) {
                CallEntity callEntity = this.e.get(str);
                if (callEntity != null && (callback = callEntity.getCallback()) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - callEntity.getAddTime();
                    if (callEntity.getTimeout() > 0) {
                        timeout = callEntity.getTimeout();
                    } else {
                        timeout = this.i;
                    }
                    if (jCurrentTimeMillis >= timeout) {
                        this.e.remove(str);
                        callback.onTimeout();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CallBack Timeout{name:");
                        sb.append(callEntity.getCallName());
                        sb.append(",addTime:");
                        sb.append(callEntity.getAddTime());
                        sb.append("}");
                        LogUtil.d(StringBuilderCache.release(sb));
                    }
                }
            }
        }
        this.g.sendEmptyMessageDelayed(0, 1000L);
        return false;
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public String handleUnityMixCall(String str) {
        LogUtil.d(O.C("handleUnityMixCall:", str));
        try {
            BridgeMsg bridgeMsgLJII = C19865212hD.LJII(new JSONObject(str));
            if (bridgeMsgLJII.getSource() == 1) {
                UNBridgeContext uNBridgeContext = new UNBridgeContext(bridgeMsgLJII);
                if (!this.d.containsKey(bridgeMsgLJII.getTarget())) {
                    uNBridgeContext.callBackFailed(100, O.C("method:[", bridgeMsgLJII.getTarget(), "] not support."));
                    return null;
                }
                if (uNBridgeContext.getBridgeMsg() == null) {
                    return null;
                }
                MethodInfo methodInfo = this.d.get(uNBridgeContext.getBridgeMsg().getTarget());
                if (!methodInfo.isMixCall()) {
                    uNBridgeContext.callBackFailed(104, O.C("method:[", uNBridgeContext.getBridgeMsg().getTarget(), "] not a mix call."));
                    return null;
                }
                String strB = b(uNBridgeContext, methodInfo);
                if (!TextUtils.isEmpty(strB)) {
                    uNBridgeContext.callBackFailed(102, strB, "I");
                    return null;
                }
                Object objA = c.a(methodInfo.getMethod(), methodInfo.getObj(), a(uNBridgeContext, methodInfo));
                if (objA != null && !(objA instanceof Void)) {
                    return objA.toString();
                }
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.a", "handleUnityMixCall", "org/json/JSONException", ProfileManager.VERSION);
            LogUtil.e("handleUnityMixCall", e);
            return null;
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void handleMsgFromUnity(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        UNBridgeCallback uNBridgeCallback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsgFromUnity:");
        sb.append(str);
        LogUtil.d(StringBuilderCache.release(sb));
        try {
            BridgeMsg bridgeMsgLJII = C19865212hD.LJII(new JSONObject(str));
            if (bridgeMsgLJII.getSource() == 2) {
                this.h.post(new RunnableC0136a(bridgeMsgLJII));
                return;
            }
            if (bridgeMsgLJII.getSource() != 1) {
                return;
            }
            LogUtil.d("handleUnityCall");
            final UNBridgeContext uNBridgeContext = new UNBridgeContext(bridgeMsgLJII);
            int type = bridgeMsgLJII.getType();
            if (type != 0) {
                if (type != 1) {
                    if (type != 2) {
                        if (type != 3 || (uNBridgeCallback = this.f.get(bridgeMsgLJII.getTarget())) == null) {
                            return;
                        }
                        if (bridgeMsgLJII.getCode() != 0) {
                            uNBridgeCallback.onFailed(bridgeMsgLJII.getCode(), bridgeMsgLJII.getFailMsg());
                            return;
                        } else {
                            uNBridgeCallback.onSuccess(bridgeMsgLJII.getData());
                            return;
                        }
                    }
                    this.c.remove(bridgeMsgLJII.getTarget());
                    return;
                }
                this.c.add(bridgeMsgLJII.getTarget());
                e.a(C19865212hD.LJFF(bridgeMsgLJII, null));
                return;
            }
            InterfaceC493040JFb interfaceC493040JFb = this.k;
            if (interfaceC493040JFb != null) {
                BridgeShareContextService bridgeShareContextService = (BridgeShareContextService) ((C0JM3) interfaceC493040JFb).LIZ.getService(BridgeShareContextService.class);
                BridgeType bridgeType = BridgeType.UNBRIDGE;
                String target = uNBridgeContext.getBridgeMsg().getTarget();
                if (uNBridgeContext.getBridgeMsg().getParam() != null) {
                    jSONObject = uNBridgeContext.getBridgeMsg().getParam();
                } else {
                    jSONObject = new JSONObject();
                }
                if (bridgeShareContextService.shouldInterceptBridge(new CommonBridgeShareContext(bridgeType, target, jSONObject, null))) {
                    final C0JM3 c0jm3 = (C0JM3) this.k;
                    BridgeShareContextService bridgeShareContextService2 = (BridgeShareContextService) c0jm3.LIZ.getService(BridgeShareContextService.class);
                    String target2 = uNBridgeContext.getBridgeMsg().getTarget();
                    if (uNBridgeContext.getBridgeMsg().getParam() != null) {
                        jSONObject2 = uNBridgeContext.getBridgeMsg().getParam();
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                    BridgeShareResult bridgeShareResultInterceptBridge = bridgeShareContextService2.interceptBridge(new CommonBridgeShareContext(bridgeType, target2, jSONObject2, new AbsBridgeShareCallback<JSONObject>() { // from class: X.0JRP
                        @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.AbsBridgeShareCallback
                        public final void callback(BridgeShareResult<JSONObject> bridgeShareResult) {
                            C0JM3 c0jm32 = c0jm3;
                            UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                            c0jm32.getClass();
                            C0JM3.LIZ(uNBridgeContext2, bridgeShareResult);
                        }
                    }));
                    if (!bridgeShareResultInterceptBridge.getSync() || TextUtils.isEmpty(bridgeShareResultInterceptBridge.getResult())) {
                        return;
                    }
                    C0JM3.LIZ(uNBridgeContext, bridgeShareResultInterceptBridge);
                    return;
                }
            }
            if (!this.d.containsKey(bridgeMsgLJII.getTarget())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("method:[");
                sb2.append(bridgeMsgLJII.getTarget());
                sb2.append("] not support.");
                uNBridgeContext.callBackFailed(100, StringBuilderCache.release(sb2));
                return;
            }
            if (uNBridgeContext.getBridgeMsg() == null) {
                return;
            }
            MethodInfo methodInfo = this.d.get(uNBridgeContext.getBridgeMsg().getTarget());
            if (methodInfo.isSync()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("method:[");
                sb3.append(uNBridgeContext.getBridgeMsg().getTarget());
                sb3.append("] not support asynchronous call.");
                uNBridgeContext.callBackFailed(103, StringBuilderCache.release(sb3));
                return;
            }
            String strB = b(uNBridgeContext, methodInfo);
            if (!TextUtils.isEmpty(strB)) {
                uNBridgeContext.callBackFailed(102, strB);
            } else if (methodInfo.isThreading()) {
                d.a.submit(new b(this, methodInfo, uNBridgeContext));
            } else {
                c.a(methodInfo.getMethod(), methodInfo.getObj(), a(uNBridgeContext, methodInfo));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.a", "handleMsgFromUnity", "org/json/JSONException", ProfileManager.VERSION);
            LogUtil.e("handleMsgFromUnity", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0102  */
    @Override // com.bytedance.unbridge.IUNBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String handleMsgFromUnitySync(java.lang.String r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.unbridge.a.handleMsgFromUnitySync(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void registerModule(IBridgeModule iBridgeModule) throws SecurityException, MethodExistException {
        if (iBridgeModule == null) {
            LogUtil.w("module can't be null.");
            return;
        }
        if (!this.a.contains(iBridgeModule)) {
            this.a.add(iBridgeModule);
            Map<String, MethodInfo> map = this.d;
            for (Method method : iBridgeModule.getClass().getDeclaredMethods()) {
                UNBridgeMethod uNBridgeMethod = (UNBridgeMethod) method.getAnnotation(UNBridgeMethod.class);
                if (uNBridgeMethod != null) {
                    MethodInfo methodInfo = new MethodInfo();
                    methodInfo.setSync(uNBridgeMethod.sync());
                    methodInfo.setMixCall(uNBridgeMethod.mixCall());
                    methodInfo.setThreading(uNBridgeMethod.threading());
                    if (!TextUtils.isEmpty(uNBridgeMethod.callName())) {
                        methodInfo.setCallName(uNBridgeMethod.callName());
                    } else {
                        methodInfo.setCallName(method.getName());
                    }
                    ArrayList arrayList = new ArrayList();
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                    if (parameterAnnotations != null && parameterTypes != null) {
                        int i = 0;
                        for (Annotation[] annotationArr : parameterAnnotations) {
                            if (annotationArr != null) {
                                for (Annotation annotation : annotationArr) {
                                    ParamInfo paramInfo = new ParamInfo();
                                    UNBridgeParam uNBridgeParam = (UNBridgeParam) annotation;
                                    paramInfo.setName(uNBridgeParam.value());
                                    paramInfo.setOptional(uNBridgeParam.optional());
                                    paramInfo.setType(parameterTypes[i].getName());
                                    paramInfo.setSimpleType(parameterTypes[i].getSimpleName());
                                    arrayList.add(paramInfo);
                                }
                                i++;
                            }
                        }
                    }
                    methodInfo.setMethod(method);
                    methodInfo.setObj(iBridgeModule);
                    methodInfo.setParams(arrayList);
                    if (map.get(methodInfo.getCallName()) == null) {
                        map.put(methodInfo.getCallName(), methodInfo);
                        if (LogUtil.DEBUG) {
                            StringBuilder sb = new StringBuilder("[");
                            sb.append(methodInfo.getCallName());
                            sb.append("]");
                            sb.append(method.getName());
                            sb.append("(");
                            int i2 = 0;
                            while (i2 < arrayList.size()) {
                                ParamInfo paramInfo2 = (ParamInfo) arrayList.get(i2);
                                sb.append(paramInfo2.getName());
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(paramInfo2.getSimpleType());
                                i2++;
                                if (i2 < arrayList.size()) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                            }
                            sb.append(")");
                            LogUtil.d(sb.toString());
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Method:[");
                        sb2.append(methodInfo.getCallName());
                        sb2.append("] exist,Make sure every method have different name.");
                        throw new MethodExistException(StringBuilderCache.release(sb2));
                    }
                }
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("already register:");
        sb3.append(iBridgeModule.toString());
        LogUtil.d(StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void sendEvent(String str, Map<String, Object> map) {
        if (map != null) {
            sendEvent(str, new JSONObject(map));
        } else {
            sendEvent(str, (JSONObject) null);
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void sendEvent(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("event can't be null or empty.");
        } else if (this.b.contains(str) && this.c.contains(str)) {
            e.a(C19865212hD.LJI(str, jSONObject));
        }
    }

    public final String b(UNBridgeContext uNBridgeContext, MethodInfo methodInfo) {
        if (!this.j) {
            return null;
        }
        JSONObject param = uNBridgeContext.getBridgeMsg().getParam();
        StringBuilder sb = null;
        for (ParamInfo paramInfo : methodInfo.getParams()) {
            if (!paramInfo.getSimpleType().equals("UNBridgeContext")) {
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

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str, Map<String, Object> map) {
        if (map != null) {
            call(str, new JSONObject(map));
        } else {
            call(str, (JSONObject) null);
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void listen(String str, UNBridgeCallback uNBridgeCallback) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("target can't be null or empty.");
            return;
        }
        if (!this.f.containsKey(str)) {
            this.f.put(str, uNBridgeCallback);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("native_sdk_ver", 3);
            jSONObject.put("msg_id", C19865212hD.LIZIZ());
            jSONObject.put("type", 1);
            jSONObject.put("source", 2);
            jSONObject.put("target", str);
            jSONObject.put("callback_id", C19865212hD.LIZ());
            jSONObject.put("param", (Object) null);
            jSONObject.put("code", 0);
            jSONObject.put("failMsg", (Object) null);
            jSONObject.put("data", (Object) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "packetListenMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("packetListenMsg", e);
        }
        e.a(jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f4  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.Object> a(com.bytedance.unbridge.UNBridgeContext r13, com.bytedance.unbridge.model.MethodInfo r14) {
        /*
            r12 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r0 = r14.getParams()
            java.util.Iterator r11 = r0.iterator()
        Ld:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lfa
            java.lang.Object r4 = r11.next()
            com.bytedance.unbridge.model.ParamInfo r4 = (com.bytedance.unbridge.model.ParamInfo) r4
            java.lang.String r1 = r4.getSimpleType()
            java.lang.String r0 = "UNBridgeContext"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L29
            r5.add(r13)
            goto Ld
        L29:
            com.bytedance.unbridge.model.BridgeMsg r0 = r13.getBridgeMsg()
            org.json.JSONObject r0 = r0.getParam()
            if (r0 == 0) goto Ld
            com.bytedance.unbridge.model.BridgeMsg r0 = r13.getBridgeMsg()
            org.json.JSONObject r1 = r0.getParam()
            java.lang.String r0 = r4.getName()
            java.lang.Object r9 = r1.opt(r0)
            r2 = 0
            r3 = 0
            if (r9 != 0) goto L5d
            boolean r0 = r4.isOptional()
            if (r0 == 0) goto L5d
            java.lang.String r1 = r4.getSimpleType()
            java.util.List<java.lang.String> r0 = com.bytedance.unbridge.a.l
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
        L5d:
            java.lang.String r10 = r4.getSimpleType()
            r4.getType()
            if (r9 == 0) goto Lf5
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "null"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto Lf5
            java.lang.String r0 = "List"
            boolean r0 = r0.equals(r10)
            java.lang.String r8 = "1"
            java.lang.String r7 = "org/json/JSONException"
            java.lang.String r6 = "a"
            java.lang.String r4 = "c.b.unbridge.a"
            if (r0 == 0) goto Lbf
            boolean r0 = r9 instanceof org.json.JSONArray
            if (r0 == 0) goto Lf4
            org.json.JSONArray r9 = (org.json.JSONArray) r9
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L8d:
            int r0 = r9.length()
            if (r2 >= r0) goto Lf5
            java.lang.Object r0 = r9.get(r2)     // Catch: org.json.JSONException -> L9b
            r3.add(r0)     // Catch: org.json.JSONException -> L9b
            goto La4
        L9b:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r6, r7, r8)
            java.lang.String r0 = "convertToList"
            com.bytedance.unbridge.utils.LogUtil.e(r0, r1)
        La4:
            int r2 = r2 + 1
            goto L8d
        La7:
            java.util.List<java.lang.String> r0 = com.bytedance.unbridge.a.n
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Lb2
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            goto L5d
        Lb2:
            java.util.List<java.lang.String> r0 = com.bytedance.unbridge.a.f8144m
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Lbd
            java.lang.String r9 = ""
            goto L5d
        Lbd:
            r9 = r3
            goto L5d
        Lbf:
            java.lang.String r0 = "Map"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto Lf4
            boolean r0 = r9 instanceof org.json.JSONObject
            if (r0 == 0) goto Lf4
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Iterator r2 = r9.keys()
        Ld6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf5
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r9.get(r1)     // Catch: org.json.JSONException -> Lea
            r3.put(r1, r0)     // Catch: org.json.JSONException -> Lea
            goto Ld6
        Lea:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r6, r7, r8)
            java.lang.String r0 = "convertToMap"
            com.bytedance.unbridge.utils.LogUtil.e(r0, r1)
            goto Ld6
        Lf4:
            r3 = r9
        Lf5:
            r5.add(r3)
            goto Ld
        Lfa:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.unbridge.a.a(com.bytedance.unbridge.UNBridgeContext, com.bytedance.unbridge.model.MethodInfo):java.util.List");
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("target can't be null or empty.");
        } else {
            e.a(C19865212hD.LIZLLL(str, C19865212hD.LIZ(), jSONObject));
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str, JSONObject jSONObject, UNBridgeCallback uNBridgeCallback) {
        call(str, jSONObject, uNBridgeCallback, 0L);
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str, Map<String, Object> map, UNBridgeCallback uNBridgeCallback) {
        if (map != null) {
            call(str, new JSONObject(map), uNBridgeCallback, 0L);
        } else {
            call(str, (JSONObject) null, uNBridgeCallback, 0L);
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str, Map<String, Object> map, UNBridgeCallback uNBridgeCallback, long j) {
        if (map != null) {
            call(str, new JSONObject(map), uNBridgeCallback, j);
        } else {
            call(str, (JSONObject) null, uNBridgeCallback, j);
        }
    }

    @Override // com.bytedance.unbridge.IUNBridge
    public void call(String str, JSONObject jSONObject, UNBridgeCallback uNBridgeCallback, long j) {
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("target can't be null or empty.");
            return;
        }
        String strLIZ = C19865212hD.LIZ();
        if (!this.e.containsKey(strLIZ)) {
            CallEntity callEntity = new CallEntity();
            callEntity.setTimeout(j);
            callEntity.setAddTime(System.currentTimeMillis());
            callEntity.setCallback(uNBridgeCallback);
            callEntity.setCallName(str);
            this.e.put(strLIZ, callEntity);
        }
        e.a(C19865212hD.LIZLLL(str, strLIZ, jSONObject));
    }
}
