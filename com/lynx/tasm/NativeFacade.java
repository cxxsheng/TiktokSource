package com.lynx.tasm;

import X.C2292541Ehd;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.BuildConfig;
import com.lynx.jsbridge.LynxModuleFactory;
import com.lynx.jsbridge.LynxModuleWrapper;
import com.lynx.jsbridge.MethodDescriptor;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.core.JSProxy;
import com.lynx.tasm.core.LynxEngineProxy;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.event.LynxEvent;
import com.lynx.tasm.event.LynxEventDetail;
import com.lynx.tasm.event.LynxInternalEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import com.lynx.tasm.theme.LynxTheme;
import com.lynx.tasm.utils.CallStackUtil;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes46.dex */
public class NativeFacade implements EventEmitter.LynxEventReporter {
    public Callback mCallback;
    public LynxViewClient mClient;
    public boolean mEnableJSRuntime;
    public WeakReference<LynxEngineProxy> mEngineProxy;
    public WeakReference<JSProxy> mJSProxy;
    public WeakReference<LynxContext> mLynxContext;
    public LynxModuleFactory mModuleFactory;
    public int mSize;
    public String mUrl;

    public interface Callback {
        void onCallJSBFinished(Map<String, Object> map);

        void onClearAllNativeTimingInfo();

        void onDataUpdated();

        void onDynamicComponentPerfReady(HashMap<String, Object> map);

        void onErrorOccurred(LynxError lynxError);

        void onEventBubble(long j, boolean z, long j2);

        void onEventCapture(long j, boolean z, long j2);

        void onEventFire(long j, boolean z, long j2);

        void onJSBInvoked(Map<String, Object> map);

        void onLoaded(int i);

        void onModuleFunctionInvoked(String str, String str2, int i);

        void onPageChanged(boolean z);

        void onPageConfigDecoded(PageConfig pageConfig);

        void onReceiveMessageEvent(ReadableMap readableMap);

        void onRuntimeReady();

        void onSSRHydrateFinished();

        void onTASMFinishedByNative();

        void onTemplateBundleReady(TemplateBundle templateBundle);

        void onThemeUpdatedByJs(LynxTheme lynxTheme);

        void onUIMethodInvoked(int i, JavaOnlyMap javaOnlyMap);

        void onUpdateDataWithoutChange();

        void onUpdateI18nResource(String str, String str2, int i);

        String translateResourceForTheme(String str, String str2);
    }

    @Override // com.lynx.tasm.EventEmitter.LynxEventReporter
    public void onInternalEvent(LynxInternalEvent lynxInternalEvent) {
    }

    public boolean getEnableJSRuntime() {
        return this.mEnableJSRuntime;
    }

    public WeakReference<LynxContext> getLynxContext() {
        return this.mLynxContext;
    }

    public LynxModuleFactory getModuleFactory() {
        return this.mModuleFactory;
    }

    private void onDataUpdated() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onDataUpdated();
        }
    }

    private void onRuntimeReady() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onRuntimeReady();
        }
    }

    private void onSSRHydrateFinished() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onSSRHydrateFinished();
        }
    }

    private void onTASMFinishedByNative() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onTASMFinishedByNative();
        }
    }

    private void onUpdateDataWithoutChange() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onUpdateDataWithoutChange();
        }
    }

    public void clearAllNativeTimingInfo() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onClearAllNativeTimingInfo();
        }
    }

    private void dispatchOnLoaded() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onLoaded(this.mSize);
        }
    }

    public void destroyUiThreadPart() {
        LynxViewClient lynxViewClient = this.mClient;
        if (lynxViewClient != null) {
            lynxViewClient.onDestroy();
            this.mClient = null;
        }
    }

    public void destroyAnyThreadPart() {
        LynxModuleFactory lynxModuleFactory = this.mModuleFactory;
        if (lynxModuleFactory != null) {
            if (this.mEnableJSRuntime) {
                lynxModuleFactory.LJ();
            } else {
                lynxModuleFactory.destroy();
            }
            this.mModuleFactory = null;
        }
    }

    public int getInstanceId() {
        LynxContext lynxContext = this.mLynxContext.get();
        if (lynxContext == null) {
            return -1;
        }
        return lynxContext.getInstanceId();
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public void setModuleFactory(LynxModuleFactory lynxModuleFactory) {
        this.mModuleFactory = lynxModuleFactory;
    }

    public void setSize(int i) {
        this.mSize = i;
    }

    public void setTemplateLoadClient(LynxViewClient lynxViewClient) {
        this.mClient = lynxViewClient;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public NativeFacade(boolean z) {
        this.mEnableJSRuntime = z;
    }

    private void onPageChanged(boolean z) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onPageChanged(z);
        }
    }

    private void onReceiveMessageEvent(ReadableMap readableMap) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onReceiveMessageEvent(readableMap);
        }
    }

    private void onTemplateBundleReady(TemplateBundle templateBundle) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onTemplateBundleReady(templateBundle);
        }
    }

    public void reportError(LynxError lynxError) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onErrorOccurred(lynxError);
        }
    }

    public void setEngineProxy(LynxEngineProxy lynxEngineProxy) {
        this.mEngineProxy = new WeakReference<>(lynxEngineProxy);
    }

    public void setJSProxy(JSProxy jSProxy) {
        this.mJSProxy = new WeakReference<>(jSProxy);
    }

    public void setLynxContext(LynxContext lynxContext) {
        this.mLynxContext = new WeakReference<>(lynxContext);
    }

    private void onDynamicComponentPerfReady(ReadableMap readableMap) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onDynamicComponentPerfReady(readableMap.asHashMap());
        }
    }

    private void onTimingSetup(ReadableMap readableMap) {
        LynxViewClient lynxViewClient = this.mClient;
        if (lynxViewClient == null) {
            return;
        }
        lynxViewClient.onTimingSetup(readableMap.asHashMap());
    }

    public void onPageConfigDecoded(ReadableMap readableMap) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onPageConfigDecoded(new PageConfig(readableMap));
        }
    }

    /* renamed from: com.lynx.tasm.NativeFacade$1, reason: invalid class name */
    public class AnonymousClass1 extends LynxResourceCallback<String> {
        public final /* synthetic */ String val$channelOrUrl;
        public final WeakReference<NativeFacade> weakFacade;

        @Override // com.lynx.tasm.provider.LynxResourceCallback
        public void onResponse(final LynxResourceResponse<String> lynxResourceResponse) {
            super.onResponse(lynxResourceResponse);
            if (!UIThreadUtils.isOnUiThread()) {
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.NativeFacade.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1.this.callbackResponse(lynxResourceResponse);
                    }
                });
            } else {
                callbackResponse(lynxResourceResponse);
            }
        }

        public void callbackResponse(LynxResourceResponse<String> lynxResourceResponse) {
            LynxContext lynxContext;
            NativeFacade nativeFacade = this.weakFacade.get();
            if (nativeFacade != null) {
                if (TextUtils.isEmpty(lynxResourceResponse.getData()) && (lynxContext = nativeFacade.mLynxContext.get()) != null) {
                    lynxContext.reportResourceError(30400, this.val$channelOrUrl, "I18nResource", "empty i18n resource return");
                    nativeFacade.mCallback.onUpdateI18nResource(this.val$channelOrUrl, "", -1);
                } else {
                    nativeFacade.mCallback.onUpdateI18nResource(this.val$channelOrUrl, lynxResourceResponse.getData(), lynxResourceResponse.getCode());
                }
            }
        }

        public AnonymousClass1(String str) {
            this.val$channelOrUrl = str;
            this.weakFacade = new WeakReference<>(NativeFacade.this);
        }
    }

    private void flushJSBTiming(ReadableMap readableMap) {
        Callback callback;
        if (!BuildConfig.enable_lite.booleanValue() && (callback = this.mCallback) != null && readableMap != null) {
            callback.onJSBInvoked(JavaOnlyMap.from(readableMap.getMap("info").asHashMap()));
            if (readableMap.getMap("info").getInt("jsb_status_code", 0) != 1) {
                return;
            }
            this.mCallback.onCallJSBFinished(readableMap.asHashMap());
        }
    }

    @Override // com.lynx.tasm.EventEmitter.LynxEventReporter
    public boolean onLynxEvent(LynxEvent lynxEvent) {
        LynxContext lynxContext;
        if (this.mClient != null && (lynxContext = this.mLynxContext.get()) != null && lynxContext.getLynxUIOwner() != null) {
            LynxEvent.LynxEventType type = lynxEvent.getType();
            LynxEvent.LynxEventType lynxEventType = LynxEvent.LynxEventType.kTouch;
            if (type == lynxEventType && (lynxEvent instanceof LynxTouchEvent)) {
                LynxTouchEvent lynxTouchEvent = (LynxTouchEvent) lynxEvent;
                if (lynxTouchEvent.getIsMultiTouch()) {
                    JavaOnlyMap uITouchMap = lynxTouchEvent.getUITouchMap();
                    Iterator<Map.Entry<String, Object>> it = uITouchMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Object> next = it.next();
                        EventTarget eventTarget = (EventTarget) lynxTouchEvent.getActiveTargetMap().get(Integer.valueOf(Integer.parseInt(next.getKey())));
                        if (eventTarget != null) {
                            HashMap map = new HashMap();
                            Iterator it2 = ((ArrayList) next.getValue()).iterator();
                            while (it2.hasNext()) {
                                ArrayList arrayList = (ArrayList) it2.next();
                                map.put(arrayList.get(0), new LynxTouchEvent.Point(((Float) arrayList.get(5)).floatValue(), ((Float) arrayList.get(6)).floatValue()));
                            }
                            LynxEventDetail lynxEventDetail = new LynxEventDetail(new LynxTouchEvent(eventTarget.getSign(), lynxEvent.getName(), map), eventTarget, lynxContext.getLynxView());
                            lynxEventDetail.setMotionEvent(lynxTouchEvent.getMotionEvent());
                            if (eventTarget.dispatchEvent(lynxEventDetail)) {
                                it.remove();
                            } else {
                                this.mClient.onLynxEvent(lynxEventDetail);
                            }
                        }
                    }
                    if (uITouchMap.size() != 0) {
                        return false;
                    }
                    return true;
                }
            }
            EventTarget eventTarget2 = (EventTarget) lynxEvent.getTarget();
            if (eventTarget2 == null) {
                return false;
            }
            LynxEventDetail lynxEventDetail2 = new LynxEventDetail(lynxEvent, eventTarget2, lynxContext.getLynxView());
            if (lynxEvent.getType() == lynxEventType && (lynxEvent instanceof LynxTouchEvent)) {
                lynxEventDetail2.setMotionEvent(((LynxTouchEvent) lynxEvent).getMotionEvent());
            }
            if (eventTarget2.dispatchEvent(lynxEventDetail2)) {
                return true;
            }
            this.mClient.onLynxEvent(lynxEventDetail2);
        }
        return false;
    }

    public String translateResourceForTheme(String str, String str2) {
        Callback callback = this.mCallback;
        if (callback != null) {
            return callback.translateResourceForTheme(str, str2);
        }
        return null;
    }

    public void getI18nResourceByNative(String str, String str2) {
        LynxContext lynxContext = this.mLynxContext.get();
        if (lynxContext != null) {
            LynxResourceProvider providerByKey = lynxContext.getProviderRegistry().getProviderByKey("I18N_TEXT");
            if (providerByKey == null) {
                lynxContext.reportResourceError(30400, str, "I18nResource", "no i18n provider found");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fallbackUrl", str2);
            providerByKey.request(new LynxResourceRequest(str.toLowerCase(), bundle), new AnonymousClass1(str));
        }
    }

    private void onConfigUpdatedByJS(String str, Object obj) {
        if (str != null && obj != null && (obj instanceof HashMap)) {
            HashMap map = (HashMap) obj;
            if ("theme".equals(str)) {
                LynxTheme lynxTheme = new LynxTheme();
                for (Map.Entry entry : map.entrySet()) {
                    lynxTheme.update((String) entry.getKey(), (String) entry.getValue());
                }
                Callback callback = this.mCallback;
                if (callback != null) {
                    callback.onThemeUpdatedByJs(lynxTheme);
                }
            }
        }
    }

    public void triggerLepusBridgeAsync(final String str, Object obj) {
        LynxEngineProxy lynxEngineProxy;
        WeakReference<LynxEngineProxy> weakReference = this.mEngineProxy;
        if (weakReference != null) {
            lynxEngineProxy = weakReference.get();
        } else {
            lynxEngineProxy = null;
        }
        LynxModuleFactory lynxModuleFactory = this.mModuleFactory;
        if (obj instanceof ReadableMap) {
            if (lynxModuleFactory == null) {
                LLog.e("LynxLepusModule", "mModuleFactory does not exist!");
                return;
            }
            final ReadableMap readableMap = (ReadableMap) obj;
            ReadableMap map = readableMap.getMap("methodDetail", new JavaOnlyMap());
            String string = map.getString("module", null);
            map.getString("method", null);
            if (string == null) {
                return;
            }
            LynxModuleWrapper lynxModuleWrapperLIZIZ = lynxModuleFactory.LIZIZ(string);
            if (lynxModuleWrapperLIZIZ == null && (lynxModuleWrapperLIZIZ = LynxEnv.inst().getModuleFactory().LIZIZ(string)) == null) {
                return;
            }
            if (!readableMap.getBoolean("lepusUseUIThread", false) && readableMap.getBoolean("useAirThread", false)) {
                final WeakReference weakReference2 = new WeakReference(lynxModuleWrapperLIZIZ);
                final WeakReference weakReference3 = new WeakReference(lynxEngineProxy);
                LynxThreadPool.getAsyncLepusBridgeExecutor().execute(new Runnable() { // from class: X.1Ehg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxModuleWrapper lynxModuleWrapper = (LynxModuleWrapper) weakReference2.get();
                        LynxEngineProxy lynxEngineProxy2 = (LynxEngineProxy) weakReference3.get();
                        if (lynxModuleWrapper != null && lynxEngineProxy2 != null) {
                            C2292541Ehd.LIZ(lynxModuleWrapper, lynxEngineProxy2, readableMap, str);
                        } else {
                            LLog.i("LynxLepusModule", "triggerLepusBridgeAsync failed, LynxModule or LynxEngine has been released.");
                        }
                    }
                });
                return;
            }
            C2292541Ehd.LIZ(lynxModuleWrapperLIZIZ, lynxEngineProxy, readableMap, str);
        }
    }

    public ByteBuffer triggerLepusBridge(String str, Object obj) {
        boolean z;
        LepusBuffer lepusBuffer = LepusBuffer.INSTANCE;
        LynxModuleFactory lynxModuleFactory = this.mModuleFactory;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        if (obj instanceof ReadableMap) {
            if (lynxModuleFactory == null) {
                LLog.e("LynxLepusModule", "mModuleFactory does not exist!");
            } else {
                ReadableMap map = ((ReadableMap) obj).getMap("methodDetail", new JavaOnlyMap());
                String string = map.getString("module", null);
                String string2 = map.getString("method", null);
                if (string != null) {
                    LynxModuleWrapper lynxModuleWrapperLIZIZ = lynxModuleFactory.LIZIZ(string);
                    if (lynxModuleWrapperLIZIZ == null) {
                        lynxModuleWrapperLIZIZ = LynxEnv.inst().getModuleFactory().LIZIZ(string);
                    }
                    if (lynxModuleWrapperLIZIZ != null) {
                        if (str.equals("call") || str.equals("callSync") || (string2 != null && string2.length() != 0)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        for (MethodDescriptor methodDescriptor : lynxModuleWrapperLIZIZ.getMethodDescriptors()) {
                            String name = methodDescriptor.getName();
                            if (name != null && !name.isEmpty() && name.equals(str)) {
                                try {
                                    if (z) {
                                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodDescriptor.getMethod(), lynxModuleWrapperLIZIZ.getModule(), new Object[]{string2, map});
                                    } else {
                                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodDescriptor.getMethod(), lynxModuleWrapperLIZIZ.getModule(), new Object[]{map});
                                    }
                                } catch (Exception e) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Lepus Module invokeSync: ");
                                    sb.append(e.toString());
                                    LLog.e("LynxLepusModule", StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                }
            }
        }
        return lepusBuffer.encodeMessage(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
    }

    public void onEventBubble(long j, boolean z, long j2) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onEventBubble(j, z, j2);
        }
    }

    public void onEventCapture(long j, boolean z, long j2) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onEventCapture(j, z, j2);
        }
    }

    public void onEventFire(long j, boolean z, long j2) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onEventFire(j, z, j2);
        }
    }

    private void onModuleFunctionInvoked(String str, String str2, int i) {
        Callback callback = this.mCallback;
        if (callback != null) {
            try {
                callback.onModuleFunctionInvoked(str, str2, i);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Callback 'onModuleFunctionInvoked' called after method '");
                sb.append(str2);
                sb.append("' in module '");
                sb.append(str);
                sb.append("' threw an exception: ");
                sb.append(e.getMessage());
                LynxError lynxError = new LynxError(99900, StringBuilderCache.release(sb));
                lynxError.setCallStack(CallStackUtil.getStackTraceStringWithLineTrimmed(e));
                reportError(lynxError);
            }
        }
    }

    private void onTimingUpdate(ReadableMap readableMap, ReadableMap readableMap2, String str) {
        if (this.mClient == null) {
            return;
        }
        Object obj = readableMap2.asHashMap().get(str);
        if (!(obj instanceof HashMap)) {
            return;
        }
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if ((key instanceof String) && (value instanceof Long)) {
                map.put(key, value);
            }
        }
        this.mClient.onTimingUpdate(readableMap.asHashMap(), map, str);
    }

    private void InvokeUIMethod(LynxGetUIResult lynxGetUIResult, String str, JavaOnlyMap javaOnlyMap, final int i) {
        LynxContext lynxContext;
        WeakReference<LynxContext> weakReference = this.mLynxContext;
        if (weakReference != null && (lynxContext = weakReference.get()) != null && lynxContext.getLynxUIOwner() != null) {
            lynxContext.getLynxUIOwner().invokeUIMethodForSelectorQuery(lynxGetUIResult.getUiArray().getInt(0), str, javaOnlyMap, new com.lynx.react.bridge.Callback() { // from class: com.lynx.tasm.NativeFacade.2
                @Override // com.lynx.react.bridge.Callback
                public void invoke(Object... objArr) {
                    if (i < 0) {
                        return;
                    }
                    JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                    javaOnlyMap2.putInt("code", ((Integer) objArr[0]).intValue());
                    if (objArr.length > 1) {
                        javaOnlyMap2.put("data", objArr[1]);
                    }
                    Callback callback = NativeFacade.this.mCallback;
                    if (callback != null) {
                        callback.onUIMethodInvoked(i, javaOnlyMap2);
                    }
                }
            });
        }
    }
}
