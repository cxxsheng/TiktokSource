package com.tt.miniapp.debug.remote;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugSocket;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS26S1110000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoteDebugManager extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public List<JSONObject> cacheList;
    public final Lazy deviceName$delegate;
    public volatile boolean isCompleted;
    public final Lazy isProfileWithPreload$delegate;
    public final Lazy isProfileWithoutPreload$delegate;
    public volatile boolean isRenderInspectReady;
    public volatile boolean isRenderInspectReadyFailed;
    public volatile boolean isV8InspectReady;
    public final Lazy mAppData$delegate;
    public String mBaseDebugUrl;
    public String mBaseLocalDebugUrl;
    public long mEntrustedTs;
    public final Lazy mHandler$delegate;
    public volatile Boolean mHasHotReload;
    public volatile boolean mHasSendInspectReady;
    public volatile Boolean mHotReloadResult;
    public final Lazy mHt$delegate;
    public String mIDEIp;
    public volatile String mInspectFailMsg;
    public long mInspectReadyTs;
    public Integer mInspectVersion;
    public final Lazy mIsInFastCode$delegate;
    public final Lazy mIsInLocalNetwork$delegate;
    public final Lazy mIsPerformanceTest$delegate;
    public final Lazy mIsRemoteDebug$delegate;
    public volatile boolean mIsServerSwitch;
    public final ArrayList<Listener> mListeners;
    public final Lazy mNetwork$delegate;
    public volatile int mRenderInspectReadyId;
    public String mServerType;
    public RemoteDebugSocket mSocket;
    public long mStartOpenDebugTs;
    public final Lazy mStorage$delegate;
    public long mWebSocketConnectedTs;
    public final Lazy v8DisableCdpMethods$delegate;
    public final Lazy v8EnableCdpScope$delegate;
    public final Lazy webViewDisableCdpMethods$delegate;
    public final Lazy webViewEnableCdpScope$delegate;

    public static final class Companion {
    }

    public interface Listener {
        void onConnectFailed(boolean z);

        void onConnectSuccess();

        void onConnecting();

        void onRetryConnect(boolean z, int i);
    }

    public void connectToRenderView() {
    }

    public String getPagePathByWebViewId(int i) {
        return "";
    }

    public void handleLocalFastDebugConnectFail(ErrorCode errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
    }

    public void notifyPerformanceEndTest() {
    }

    public void sendAppRoute(int i, String pagePath, RenderType renderType) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
    }

    public void sendEndTestToIde() {
    }

    public void sendPerformanceData(String routeId, String event, long j, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void sendToRenderView(int i, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void webViewDOMReady(int i, String pagePath) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
    }

    public final String getServerType() {
        return this.mServerType;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isPerformanceTest() {
        return getMIsPerformanceTest();
    }

    public final void retryConnectSocket() {
        RemoteDebugSocket remoteDebugSocket = this.mSocket;
        if (remoteDebugSocket != null) {
            remoteDebugSocket.retryConnect();
        }
    }

    private final String getDeviceName() {
        return (String) this.deviceName$delegate.getValue();
    }

    private final RemoteDebugStorage getMStorage() {
        return (RemoteDebugStorage) this.mStorage$delegate.getValue();
    }

    private final List<String> getV8DisableCdpMethods() {
        return (List) this.v8DisableCdpMethods$delegate.getValue();
    }

    private final List<String> getV8EnableCdpScope() {
        return (List) this.v8EnableCdpScope$delegate.getValue();
    }

    private final List<String> getWebViewDisableCdpMethods() {
        return (List) this.webViewDisableCdpMethods$delegate.getValue();
    }

    private final List<String> getWebViewEnableCdpScope() {
        return (List) this.webViewEnableCdpScope$delegate.getValue();
    }

    public final void closeSocket() {
        RemoteDebugSocket remoteDebugSocket = this.mSocket;
        if (remoteDebugSocket != null) {
            remoteDebugSocket.close("end_test");
        }
    }

    public final String getDebugUrl() {
        String localDebugUrl = getLocalDebugUrl();
        if (localDebugUrl.length() == 0) {
            return getRemoteDebugUrl();
        }
        return localDebugUrl;
    }

    public final boolean getIsInLocalNetwork() {
        Boolean mIsInLocalNetwork = getMIsInLocalNetwork();
        Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
        return mIsInLocalNetwork.booleanValue();
    }

    public final RemoteDebugAppData getMAppData() {
        return (RemoteDebugAppData) this.mAppData$delegate.getValue();
    }

    public final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    public final HandlerThread getMHt() {
        Object value = this.mHt$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mHt>(...)");
        return (HandlerThread) value;
    }

    public final boolean getMIsInFastCode() {
        return ((Boolean) this.mIsInFastCode$delegate.getValue()).booleanValue();
    }

    public final Boolean getMIsInLocalNetwork() {
        return (Boolean) this.mIsInLocalNetwork$delegate.getValue();
    }

    public final boolean getMIsPerformanceTest() {
        return ((Boolean) this.mIsPerformanceTest$delegate.getValue()).booleanValue();
    }

    public final boolean getMIsRemoteDebug() {
        return ((Boolean) this.mIsRemoteDebug$delegate.getValue()).booleanValue();
    }

    public final RemoteDebugNetwork getMNetwork() {
        return (RemoteDebugNetwork) this.mNetwork$delegate.getValue();
    }

    public final boolean isClose() {
        RemoteDebugSocket remoteDebugSocket = this.mSocket;
        if (remoteDebugSocket == null || !remoteDebugSocket.isClose()) {
            return false;
        }
        return true;
    }

    public final boolean isConnected() {
        RemoteDebugSocket remoteDebugSocket = this.mSocket;
        if (remoteDebugSocket == null || !remoteDebugSocket.isConnected()) {
            return false;
        }
        return true;
    }

    public final boolean isProfileWithPreload() {
        return ((Boolean) this.isProfileWithPreload$delegate.getValue()).booleanValue();
    }

    public final boolean isProfileWithoutPreload() {
        return ((Boolean) this.isProfileWithoutPreload$delegate.getValue()).booleanValue();
    }

    public RemoteDebugAppData getRemoteDebugAppData() {
        BdpAppContext appContext = getAppContext();
        Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new RemoteDebugAppData(appContext, looper);
    }

    public RemoteDebugNetwork getRemoteDebugNetwork() {
        BdpAppContext appContext = getAppContext();
        Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new RemoteDebugNetwork(appContext, looper);
    }

    public RemoteDebugStorage getRemoteDebugStorage() {
        BdpAppContext appContext = getAppContext();
        Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new RemoteDebugStorage(appContext, looper);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("RemoteDebugManager", "onDestroy");
        RemoteDebugSocket remoteDebugSocket = this.mSocket;
        if (remoteDebugSocket != null) {
            remoteDebugSocket.close("miniapp destroy");
        }
    }

    public final void sendHotReloadStartToIde() {
        if (!getMIsRemoteDebug()) {
            return;
        }
        BdpLogger.i("RemoteDebugManager", "sendHotReloadStartToIde");
    }

    public final void connectToJsRuntime() {
        IJsRuntimeDebugger debugger;
        JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull != null && (debugger = orNull.getDebugger()) != null) {
            debugger.connect();
        }
    }

    public final String getIDEIp() {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        String str = "";
        if (schemeInfo == null) {
            return "";
        }
        if (this.mIDEIp == null) {
            JSONObject jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config");
            if (jsonObjectCustomField != null && (jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("extra_info")) != null && (strOptString = jSONObjectOptJSONObject.optString("ip")) != null) {
                str = strOptString;
            }
            this.mIDEIp = str;
        }
        String str2 = this.mIDEIp;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final int getInspectVersion() {
        int iValueOf;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return 0;
        }
        if (this.mInspectVersion == null) {
            String customField = schemeInfo.getCustomField("ide_inspect_version");
            if (customField != null) {
                iValueOf = Integer.valueOf(Integer.parseInt(customField));
            } else {
                iValueOf = 0;
            }
            this.mInspectVersion = iValueOf;
        }
        Integer num = this.mInspectVersion;
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    public final boolean isLocalDebug() {
        String strOptString;
        JSONObject jsonObjectCustomField;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config")) == null || (strOptString = jsonObjectCustomField.optString("local_debug")) == null) {
            strOptString = "false";
        }
        return Intrinsics.areEqual(strOptString, "true");
    }

    public final void onV8InspectReady() {
        if (this.isV8InspectReady) {
            return;
        }
        this.isV8InspectReady = true;
        BdpLogger.i("RemoteDebugManager", "onV8InspectReady");
        if (this.isRenderInspectReady && this.isV8InspectReady) {
            BdpPool.execute(new ALambdaS842S0100000_11(this, 552));
        }
    }

    public final String getLocalDebugUrl() {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        String strRelease = "";
        if (schemeInfo == null) {
            return "";
        }
        if (this.mBaseLocalDebugUrl == null) {
            JSONObject jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config");
            if (jsonObjectCustomField != null && (jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("extra_info")) != null && (strOptString = jSONObjectOptJSONObject.optString("local_room_service_url")) != null && strOptString.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString);
                sb.append("&role=android_");
                sb.append(getAppContext().getUniqueId());
                strRelease = StringBuilderCache.release(sb);
            }
            this.mBaseLocalDebugUrl = strRelease;
        }
        String str = this.mBaseLocalDebugUrl;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String getRemoteDebugUrl() {
        IAppInfo appInfo;
        SchemaInfo schemeInfo;
        String strOptString;
        BdpAppContext appContext = getAppContext();
        String strRelease = "";
        if (appContext == null || (appInfo = appContext.getAppInfo()) == null || (schemeInfo = appInfo.getSchemeInfo()) == null) {
            return "";
        }
        if (this.mBaseDebugUrl == null) {
            JSONObject inspect = schemeInfo.getInspect();
            if (inspect != null && (strOptString = inspect.optString("gtoken")) != null && strOptString.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString);
                sb.append("&role=android_");
                sb.append(getAppContext().getUniqueId());
                strRelease = StringBuilderCache.release(sb);
            }
            this.mBaseDebugUrl = strRelease;
        }
        String str = this.mBaseDebugUrl;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final void notifySendToIDE() throws JSONException {
        Integer numValueOf;
        List<JSONObject> list;
        if (!getMIsRemoteDebug()) {
            return;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifySendToIDE, ");
        List<JSONObject> list2 = this.cacheList;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("RemoteDebugManager", objArr);
        List<JSONObject> list3 = this.cacheList;
        if (list3 != null && !list3.isEmpty() && this.mSocket != null && (list = this.cacheList) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                sendToIde((JSONObject) it.next());
            }
        }
        List<JSONObject> list4 = this.cacheList;
        if (list4 != null) {
            list4.clear();
        }
        this.cacheList = null;
    }

    public final void reportInspectResult() {
        int webSocketStatus;
        String localDebugUrl;
        String debugStatus;
        int webSocketStatus2;
        String localDebugUrl2;
        String debugStatus2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isRenderInspectReady: ");
        sb.append(this.isRenderInspectReady);
        sb.append(", isV8InspectReady: ");
        sb.append(this.isV8InspectReady);
        BdpLogger.i("RemoteDebugManager", "reportInspectResult", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartOpenDebugTs;
        String str = "NOT_INIT";
        if (this.isRenderInspectReady && this.isV8InspectReady) {
            this.mInspectReadyTs = SystemClock.elapsedRealtime();
            BdpAppContext appContext = getAppContext();
            long j = this.mInspectReadyTs - this.mEntrustedTs;
            RemoteDebugSocket remoteDebugSocket = this.mSocket;
            if (remoteDebugSocket != null && (debugStatus2 = remoteDebugSocket.getDebugStatus()) != null) {
                str = debugStatus2;
            }
            RemoteDebugSocket remoteDebugSocket2 = this.mSocket;
            if (remoteDebugSocket2 != null) {
                webSocketStatus2 = remoteDebugSocket2.getWebSocketStatus();
            } else {
                webSocketStatus2 = -1;
            }
            if (this.mIsServerSwitch) {
                localDebugUrl2 = getRemoteDebugUrl();
            } else {
                localDebugUrl2 = getLocalDebugUrl();
            }
            Boolean mIsInLocalNetwork = getMIsInLocalNetwork();
            Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
            DebugEventHelper.mpRemoteDebugResult(appContext, "inspect_ready", jElapsedRealtime, j, 0, "", str, webSocketStatus2, localDebugUrl2, mIsInLocalNetwork.booleanValue(), this.mIsServerSwitch, getMIsInFastCode(), null, null);
            return;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.mWebSocketConnectedTs;
        BdpAppContext appContext2 = getAppContext();
        String str2 = this.mInspectFailMsg;
        RemoteDebugSocket remoteDebugSocket3 = this.mSocket;
        if (remoteDebugSocket3 != null && (debugStatus = remoteDebugSocket3.getDebugStatus()) != null) {
            str = debugStatus;
        }
        RemoteDebugSocket remoteDebugSocket4 = this.mSocket;
        if (remoteDebugSocket4 != null) {
            webSocketStatus = remoteDebugSocket4.getWebSocketStatus();
        } else {
            webSocketStatus = -1;
        }
        if (this.mIsServerSwitch) {
            localDebugUrl = getRemoteDebugUrl();
        } else {
            localDebugUrl = getLocalDebugUrl();
        }
        Boolean mIsInLocalNetwork2 = getMIsInLocalNetwork();
        Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork2, "mIsInLocalNetwork");
        DebugEventHelper.mpRemoteDebugResult(appContext2, "inspect_ready_failed", jElapsedRealtime, jElapsedRealtime2, 1000, str2, str, webSocketStatus, localDebugUrl, mIsInLocalNetwork2.booleanValue(), this.mIsServerSwitch, getMIsInFastCode(), this.mHasHotReload, this.mHotReloadResult);
    }

    public final void sendInspectReadyByAnnie(int i) throws JSONException {
        sendInspectReady(i);
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }

    public final void notifyClearRemoteStorage(boolean z) {
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMStorage().notifyClearStorageToIde(z);
    }

    public final void register(final Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMHandler().post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager.register.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteDebugManager.this.mListeners.add(listener);
            }
        });
    }

    public final void sendHotReloadCompletedToIde(boolean z) {
        if (!getMIsRemoteDebug()) {
            return;
        }
        this.mHotReloadResult = Boolean.valueOf(z);
        BdpLogger.i("RemoteDebugManager", "sendHotReloadCompletedToIde");
    }

    public final void unRegister(final Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMHandler().post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager.unRegister.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteDebugManager.this.mListeners.remove(listener);
            }
        });
    }

    public boolean onRenderInspectReady(int i) {
        if (this.isRenderInspectReady) {
            return true;
        }
        this.isRenderInspectReady = true;
        this.mRenderInspectReadyId = i;
        BdpLogger.i("RemoteDebugManager", "onRenderInspectReady", Integer.valueOf(i));
        if (this.isRenderInspectReady && this.isV8InspectReady) {
            BdpPool.execute(new ALambdaS842S0100000_11(this, 551));
        }
        return false;
    }

    public void openIfNeed(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mStartOpenDebugTs = SystemClock.elapsedRealtime();
        if (!getMIsRemoteDebug()) {
            this.isCompleted = true;
            callback.invoke();
            showUpdateTipIfNeed(getDebugUrl());
        } else {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.nonCancel();
            builder.runnable(new ALambdaS536S0200000_11(this, (RemoteDebugManager) callback, (Function0<Unit>) 119));
            builder.start();
        }
    }

    public void receivePhoneCursorMessage(JSONObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        JSONObject jSONObjectOptJSONObject = body.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("method");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
        if (Intrinsics.areEqual(strOptString, "app_data")) {
            getMAppData().receiveIdeAppDataChange(jSONObjectOptJSONObject2);
        }
    }

    public void receiveV8CursorMessage(JSONObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        JSONObject jSONObjectOptJSONObject = body.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String method = jSONObjectOptJSONObject.optString("method");
        if (!getV8DisableCdpMethods().contains(method)) {
            List<String> v8EnableCdpScope = getV8EnableCdpScope();
            Intrinsics.checkNotNullExpressionValue(method, "method");
            if (v8EnableCdpScope.contains(StringsKt__StringsKt.substringBefore(method, ".", ""))) {
                Chain<N> map = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().map(new ALambdaS948S0100000_11(jSONObjectOptJSONObject, 520));
                final AFLambdaS423S0000000_10 aFLambdaS423S0000000_10 = AFLambdaS423S0000000_10.get$arr$(12);
                map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager$receiveV8CursorMessage$$inlined$catch$1
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final R call(Throwable param, Flow flow) {
                        Function2 function2 = aFLambdaS423S0000000_10;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return (R) function2.invoke(flow, param);
                    }
                }).start();
                return;
            }
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS187S1100000_11(this, method, 24));
    }

    public final void sendToIde(JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!getMIsRemoteDebug()) {
            return;
        }
        RemoteDebugSocket remoteDebugSocket = this.mSocket;
        if (remoteDebugSocket != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target", "ide");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("context_id", getAppContext().getUniqueId());
            jSONObject2.put("cursor", "ide");
            jSONObject2.put("data", data);
            jSONObject.put("body", jSONObject2);
            remoteDebugSocket.send(jSONObject);
            return;
        }
        if (this.cacheList == null) {
            this.cacheList = Collections.synchronizedList(new ArrayList());
        }
        List<JSONObject> list = this.cacheList;
        if (list == null) {
            return;
        }
        list.add(data);
    }

    public final void sendToV8DevTool(JSONObject data) throws JSONException {
        RemoteDebugSocket remoteDebugSocket;
        Intrinsics.checkNotNullParameter(data, "data");
        if (getMIsRemoteDebug() && (remoteDebugSocket = this.mSocket) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target", "ide");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("context_id", getAppContext().getUniqueId());
            jSONObject2.put("cursor", "v8");
            jSONObject2.put("data", data);
            jSONObject.put("body", jSONObject2);
            remoteDebugSocket.send(jSONObject);
        }
    }

    public final void sendToWebViewDevTool(JSONObject data) throws JSONException {
        RemoteDebugSocket remoteDebugSocket;
        Intrinsics.checkNotNullParameter(data, "data");
        if (getMIsRemoteDebug() && (remoteDebugSocket = this.mSocket) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target", "ide");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("context_id", getAppContext().getUniqueId());
            jSONObject2.put("cursor", "webview");
            jSONObject2.put("data", data);
            jSONObject.put("body", jSONObject2);
            remoteDebugSocket.send(jSONObject);
        }
    }

    public final void showUpdateTipIfNeed(String url) {
        String string;
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            return;
        }
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
        if (settings == null || (string = settings.optString("upgrade_tip")) == null) {
            string = getAppContext().getApplicationContext().getString(R.string.__res_0x7f115a82);
            Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…ote_debug_update_ide_tip)");
        }
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, string, 26));
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartOpenDebugTs;
        BdpAppContext appContext = getAppContext();
        Boolean mIsInLocalNetwork = getMIsInLocalNetwork();
        Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
        DebugEventHelper.mpRemoteDebugResult(appContext, "inspect_version_limit", jElapsedRealtime, -1L, 0, "", "NOT_INIT", -1, url, mIsInLocalNetwork.booleanValue(), this.mIsServerSwitch, getMIsInFastCode(), null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteDebugManager(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mHt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(532));
        this.mHandler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 545));
        this.deviceName$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 137));
        this.mIsInLocalNetwork$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 138));
        this.mStorage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 550));
        this.mAppData$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 544));
        this.mNetwork$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 549));
        this.mListeners = new ArrayList<>();
        this.mIsInFastCode$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 546));
        this.mServerType = "广域网";
        this.v8EnableCdpScope$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 554));
        this.v8DisableCdpMethods$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 553));
        this.webViewEnableCdpScope$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 556));
        this.webViewDisableCdpMethods$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 555));
        this.isProfileWithPreload$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 542));
        this.isProfileWithoutPreload$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 543));
        this.mIsRemoteDebug$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 548));
        this.mIsPerformanceTest$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 547));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public void receiveWebViewCursorMessage(JSONObject body) throws JSONException {
        Intrinsics.checkNotNullParameter(body, "body");
        int iOptInt = body.optInt("webview_id", -1);
        if (iOptInt == -1) {
            sendErrorToIde(-1, "webview_id not found");
            return;
        }
        JSONObject jSONObjectOptJSONObject = body.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String method = jSONObjectOptJSONObject.optString("method");
        if (!getWebViewDisableCdpMethods().contains(method)) {
            List<String> webViewEnableCdpScope = getWebViewEnableCdpScope();
            Intrinsics.checkNotNullExpressionValue(method, "method");
            if (webViewEnableCdpScope.contains(StringsKt__StringsKt.substringBefore(method, ".", ""))) {
                switch (method.hashCode()) {
                    case -2015244045:
                        if (method.equals("DOMStorage.disable")) {
                            getMStorage().disable(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case -1154924519:
                        if (method.equals("Network.getResponseBody")) {
                            getMNetwork().getResponseBody(iOptInt, jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case -470436135:
                        if (method.equals("DOMStorage.setDOMStorageItem")) {
                            getMStorage().setDOMStorageItem(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case -360486120:
                        if (method.equals("DOMStorage.clear")) {
                            getMStorage().clearDOMStorage(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case 618852101:
                        if (method.equals("DOMStorage.removeDOMStorageItem")) {
                            getMStorage().removeDomStorageItem(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case 796265827:
                        if (method.equals("Network.enable")) {
                            getMNetwork().enable(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case 1676315462:
                        if (method.equals("DOMStorage.getDOMStorageItems")) {
                            getMStorage().getDomStorageItem(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                    case 1768819224:
                        if (method.equals("DOMStorage.enable")) {
                            getMStorage().enable(jSONObjectOptJSONObject);
                            return;
                        }
                        break;
                }
                sendToRenderView(iOptInt, jSONObjectOptJSONObject);
                return;
            }
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS187S1100000_11(this, method, 25));
    }

    public final void sendInspectReady(int i) throws JSONException {
        String debugStatus;
        int webSocketStatus;
        String localDebugUrl;
        if (getMIsRemoteDebug() && !this.mHasSendInspectReady) {
            RegularDeviceInfo regularDeviceInfo = ((DeviceInfoService) getAppContext().getService(DeviceInfoService.class)).getRegularDeviceInfo();
            RegularHostAppInfo regularHostAppInfo = ((HostInfoService) getAppContext().getService(HostInfoService.class)).getRegularHostAppInfo();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "inspect_ready");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("system", regularDeviceInfo.getOsVersion());
            jSONObject2.put("platform", regularDeviceInfo.getOsName());
            jSONObject2.put(Constants.PHONE_BRAND, regularDeviceInfo.getBrand());
            jSONObject2.put("model", regularDeviceInfo.getModel());
            jSONObject2.put("version", regularHostAppInfo.getOfficialAppVersion());
            jSONObject2.put("appChannel", BdpAppInfoUtil.getInstance().getChannel());
            jSONObject2.put("appName", regularHostAppInfo.getAppName());
            jSONObject2.put("SDKVersion", ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundleVerString());
            jSONObject2.put("nativeSDKVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
            jSONObject2.put("deviceName", getDeviceName());
            jSONObject2.put("webview_id", i);
            jSONObject.put("params", jSONObject2);
            sendToIde(jSONObject);
            this.mInspectReadyTs = SystemClock.elapsedRealtime();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartOpenDebugTs;
            this.mHasSendInspectReady = true;
            BdpAppContext appContext = getAppContext();
            long j = this.mInspectReadyTs - this.mEntrustedTs;
            RemoteDebugSocket remoteDebugSocket = this.mSocket;
            if (remoteDebugSocket == null || (debugStatus = remoteDebugSocket.getDebugStatus()) == null) {
                debugStatus = "NOT_INIT";
            }
            RemoteDebugSocket remoteDebugSocket2 = this.mSocket;
            if (remoteDebugSocket2 != null) {
                webSocketStatus = remoteDebugSocket2.getWebSocketStatus();
            } else {
                webSocketStatus = -1;
            }
            if (this.mIsServerSwitch) {
                localDebugUrl = getRemoteDebugUrl();
            } else {
                localDebugUrl = getLocalDebugUrl();
            }
            Boolean mIsInLocalNetwork = getMIsInLocalNetwork();
            Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
            DebugEventHelper.mpRemoteDebugResult(appContext, "inspect_ready", jElapsedRealtime, j, 0, "", debugStatus, webSocketStatus, localDebugUrl, mIsInLocalNetwork.booleanValue(), this.mIsServerSwitch, getMIsInFastCode(), null, null);
        }
    }

    public final void startMonitorRequest(int i, BdpUploadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        startMonitorRequest(i, request, (String) null);
    }

    public final void notifyRemoveRemoteStorage(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMStorage().notifyRemoveStorageToIde(key, z);
    }

    public final void renderInspectReadyFailed(String str, boolean z) {
        if (!this.isRenderInspectReady && !this.isRenderInspectReadyFailed) {
            this.isRenderInspectReadyFailed = true;
            this.mInspectFailMsg = str;
            this.mHasHotReload = Boolean.valueOf(z);
            BdpLogger.i("RemoteDebugManager", "renderInspectReadyFailed");
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS26S1110000_11(this, str, z, 2));
        }
    }

    public final void sendErrorToIde(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", "error");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", i);
        jSONObject2.put("msg", str);
        jSONObject.put("params", jSONObject2);
        sendToIde(jSONObject);
    }

    public final void connectToIde(final String url, final Function0<Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("RemoteDebugManager", "ideDebugUrl", url);
        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "ma-ws.zijieapi.com", false, 2, (Object) null)) {
            str = "广域网";
        } else {
            str = "局域网";
        }
        this.mServerType = str;
        BdpAppContext appContext = getAppContext();
        int inspectVersion = getInspectVersion();
        long j = this.mStartOpenDebugTs;
        boolean mIsInFastCode = getMIsInFastCode();
        boolean z = this.mIsServerSwitch;
        boolean z2 = this.isCompleted;
        boolean mIsPerformanceTest = getMIsPerformanceTest();
        Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        RemoteDebugSocket remoteDebugSocket = new RemoteDebugSocket(appContext, url, inspectVersion, j, mIsInFastCode, z, z2, mIsPerformanceTest, looper, new RemoteDebugSocket.Callback() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager.connectToIde.1
            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onEndTest() {
                BdpLogger.i("RemoteDebugManager", "onEndTest");
                RemoteDebugManager.this.notifyPerformanceEndTest();
                Handler mHandler = RemoteDebugManager.this.getMHandler();
                final RemoteDebugManager remoteDebugManager = RemoteDebugManager.this;
                mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager$connectToIde$1$onEndTest$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<RemoteDebugManager.Listener> it = remoteDebugManager.mListeners.iterator();
                        while (it.hasNext()) {
                            it.next().onConnectFailed(false);
                        }
                    }
                }, RemoteDebugSocket.Companion.getRetryDelayTime());
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onMessageRetry(final boolean z3, final int i) {
                BdpLogger.i("RemoteDebugManager", "onMessageRetry", Integer.valueOf(i));
                Handler mHandler = RemoteDebugManager.this.getMHandler();
                final RemoteDebugManager remoteDebugManager = RemoteDebugManager.this;
                mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager$connectToIde$1$onMessageRetry$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<RemoteDebugManager.Listener> arrayList = remoteDebugManager.mListeners;
                        boolean z4 = z3;
                        int i2 = i;
                        Iterator<RemoteDebugManager.Listener> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onRetryConnect(z4, i2);
                        }
                    }
                });
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onMessage(String cursor, JSONObject body) throws JSONException {
                Intrinsics.checkNotNullParameter(cursor, "cursor");
                Intrinsics.checkNotNullParameter(body, "body");
                BdpLogger.i("RemoteDebugManager", "onMessage", body);
                int iHashCode = cursor.hashCode();
                if (iHashCode != 3714) {
                    if (iHashCode != 106642798) {
                        if (iHashCode == 1224424441 && cursor.equals("webview")) {
                            RemoteDebugManager.this.receiveWebViewCursorMessage(body);
                            return;
                        }
                    } else if (cursor.equals("phone")) {
                        RemoteDebugManager.this.receivePhoneCursorMessage(body);
                        return;
                    }
                } else if (cursor.equals("v8")) {
                    RemoteDebugManager.this.receiveV8CursorMessage(body);
                    return;
                }
                RemoteDebugManager.this.sendErrorToIde(-1, "cursor not found");
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onSocketOpen(String debugStatus, int i) {
                Intrinsics.checkNotNullParameter(debugStatus, "debugStatus");
                BdpLogger.i("RemoteDebugManager", "onConnected");
                RemoteDebugManager.this.mWebSocketConnectedTs = SystemClock.elapsedRealtime();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.this;
                long j2 = jElapsedRealtime - remoteDebugManager.mStartOpenDebugTs;
                BdpAppContext appContext2 = remoteDebugManager.getAppContext();
                RemoteDebugManager remoteDebugManager2 = RemoteDebugManager.this;
                long j3 = remoteDebugManager2.mWebSocketConnectedTs - remoteDebugManager2.mStartOpenDebugTs;
                String str2 = url;
                Boolean mIsInLocalNetwork = remoteDebugManager2.getMIsInLocalNetwork();
                Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
                DebugEventHelper.mpRemoteDebugResult(appContext2, "connected", j2, j3, 0, "", debugStatus, i, str2, mIsInLocalNetwork.booleanValue(), RemoteDebugManager.this.mIsServerSwitch, RemoteDebugManager.this.getMIsInFastCode(), null, null);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onEntrusted(String debugStatus, int i) {
                Intrinsics.checkNotNullParameter(debugStatus, "debugStatus");
                BdpLogger.i("RemoteDebugManager", "onEntrust");
                RemoteDebugManager.this.mEntrustedTs = SystemClock.elapsedRealtime();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.this;
                long j2 = jElapsedRealtime - remoteDebugManager.mStartOpenDebugTs;
                if (remoteDebugManager.isCompleted()) {
                    RemoteDebugManager.this.reportInspectResult();
                } else {
                    RemoteDebugManager.this.setCompleted(true);
                    callback.invoke();
                }
                Handler mHandler = RemoteDebugManager.this.getMHandler();
                final RemoteDebugManager remoteDebugManager2 = RemoteDebugManager.this;
                mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager$connectToIde$1$onEntrusted$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<RemoteDebugManager.Listener> it = remoteDebugManager2.mListeners.iterator();
                        while (it.hasNext()) {
                            it.next().onConnectSuccess();
                        }
                    }
                });
                BdpAppContext appContext2 = RemoteDebugManager.this.getAppContext();
                RemoteDebugManager remoteDebugManager3 = RemoteDebugManager.this;
                long j3 = remoteDebugManager3.mEntrustedTs - remoteDebugManager3.mWebSocketConnectedTs;
                String str2 = url;
                Boolean mIsInLocalNetwork = remoteDebugManager3.getMIsInLocalNetwork();
                Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
                DebugEventHelper.mpRemoteDebugResult(appContext2, "entrust", j2, j3, 0, "", debugStatus, i, str2, mIsInLocalNetwork.booleanValue(), RemoteDebugManager.this.mIsServerSwitch, RemoteDebugManager.this.getMIsInFastCode(), null, null);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onClose(int i, String reason, String debugStatus, int i2) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(debugStatus, "debugStatus");
                BdpLogger.i("RemoteDebugManager", "onClose", Integer.valueOf(i), reason);
                connectFailed("close", false, i, reason, debugStatus, i2, SystemClock.elapsedRealtime() - RemoteDebugManager.this.mStartOpenDebugTs, true, false);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onEntrustFailed(int i, String msg, String debugStatus, int i2) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(debugStatus, "debugStatus");
                BdpLogger.i("RemoteDebugManager", "onEntrustFailed", Integer.valueOf(i), msg);
                connectFailed("entrust_failed", false, i, msg, debugStatus, i2, SystemClock.elapsedRealtime() - RemoteDebugManager.this.mWebSocketConnectedTs, true, false);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onSocketFailed(int i, String msg, String debugStatus, int i2) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(debugStatus, "debugStatus");
                BdpLogger.i("RemoteDebugManager", "onConnectFailed", Integer.valueOf(i), msg);
                connectFailed("connect_failed", false, i, msg, debugStatus, i2, SystemClock.elapsedRealtime() - RemoteDebugManager.this.mStartOpenDebugTs, true, false);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugSocket.Callback
            public void onMessageFailed(boolean z3, int i, String msg, String debugStatus, int i2, boolean z4, boolean z5) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(debugStatus, "debugStatus");
                BdpLogger.i("RemoteDebugManager", "onMessageFailed", Integer.valueOf(i), msg);
                connectFailed("message_failed", z3, i, msg, debugStatus, i2, -1L, z4, z5);
            }

            private final void connectFailed(String str2, final boolean z3, int i, String str3, String str4, int i2, long j2, boolean z4, boolean z5) {
                Integer numValueOf;
                BdpLogger.i("RemoteDebugManager", "connectFailed", Integer.valueOf(i), str2, str3);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.this;
                long j3 = jElapsedRealtime - remoteDebugManager.mStartOpenDebugTs;
                if (!remoteDebugManager.isCompleted() && RemoteDebugManager.this.mIsServerSwitch) {
                    RemoteDebugManager.this.setCompleted(true);
                    callback.invoke();
                }
                if (z4) {
                    BdpAppContext appContext2 = RemoteDebugManager.this.getAppContext();
                    String str5 = url;
                    Boolean mIsInLocalNetwork = RemoteDebugManager.this.getMIsInLocalNetwork();
                    Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
                    DebugEventHelper.mpRemoteDebugResult(appContext2, str2, j3, j2, i, str3, str4, i2, str5, mIsInLocalNetwork.booleanValue(), RemoteDebugManager.this.mIsServerSwitch, RemoteDebugManager.this.getMIsInFastCode(), null, null);
                }
                if (!RemoteDebugManager.this.mIsServerSwitch && (!TextUtils.equals(str2, "close") || !CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ide_close", "miniapp destroy", "end_test"}).contains(str3))) {
                    RemoteDebugManager remoteDebugManager2 = RemoteDebugManager.this;
                    String str6 = url;
                    Boolean mIsInLocalNetwork2 = remoteDebugManager2.getMIsInLocalNetwork();
                    Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork2, "mIsInLocalNetwork");
                    remoteDebugManager2.reportEventWhenLocalToOnline(str2, z5, j3, j2, str4, i2, str6, mIsInLocalNetwork2.booleanValue(), RemoteDebugManager.this.mIsServerSwitch);
                    RemoteDebugSocket remoteDebugSocket2 = RemoteDebugManager.this.mSocket;
                    if (remoteDebugSocket2 != null) {
                        remoteDebugSocket2.release("local server switch to remote server");
                    }
                    RemoteDebugManager.this.mIsServerSwitch = true;
                    JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
                    if (settings != null) {
                        numValueOf = Integer.valueOf(settings.optInt("local_fast_not_switch", 1));
                    } else {
                        numValueOf = null;
                    }
                    if (RemoteDebugManager.this.getMIsInFastCode() && i2 == RemoteDebugSocket.WebSocketStatus.CONNECTING.ordinal() && (numValueOf == null || numValueOf.intValue() != 0)) {
                        RemoteDebugManager.this.handleLocalFastDebugConnectFail(ErrorCode.MAIN.REMOTE_DEBUG_LOCAL_FAST_CONNECT_FAIL, "局域网快速调试连接失败");
                        return;
                    } else {
                        RemoteDebugManager remoteDebugManager3 = RemoteDebugManager.this;
                        remoteDebugManager3.connectToIde(remoteDebugManager3.getRemoteDebugUrl(), callback);
                        return;
                    }
                }
                Handler mHandler = RemoteDebugManager.this.getMHandler();
                final RemoteDebugManager remoteDebugManager4 = RemoteDebugManager.this;
                mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager$connectToIde$1$connectFailed$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<RemoteDebugManager.Listener> arrayList = remoteDebugManager4.mListeners;
                        boolean z6 = z3;
                        Iterator<RemoteDebugManager.Listener> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onConnectFailed(z6);
                        }
                    }
                }, RemoteDebugSocket.Companion.getRetryDelayTime());
            }
        });
        this.mSocket = remoteDebugSocket;
        remoteDebugSocket.connect();
        getMHandler().post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugManager.connectToIde.2
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r13 = this;
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    java.util.ArrayList<com.tt.miniapp.debug.remote.RemoteDebugManager$Listener> r0 = r0.mListeners
                    java.util.Iterator r1 = r0.iterator()
                L8:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L18
                    java.lang.Object r0 = r1.next()
                    com.tt.miniapp.debug.remote.RemoteDebugManager$Listener r0 = (com.tt.miniapp.debug.remote.RemoteDebugManager.Listener) r0
                    r0.onConnecting()
                    goto L8
                L18:
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
                    com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
                    com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r0.getSchemeInfo()
                    r6 = 0
                    if (r1 == 0) goto L96
                    java.lang.String r0 = "ide_config"
                    org.json.JSONObject r1 = r1.getJsonObjectCustomField(r0)
                    if (r1 == 0) goto L97
                    java.lang.String r0 = "ide_version"
                    java.lang.String r4 = r1.optString(r0)
                L37:
                    java.lang.String r5 = "unknown"
                    if (r4 != 0) goto L3d
                    r4 = r5
                L3d:
                    if (r1 == 0) goto L48
                    java.lang.String r0 = "ide_os"
                    java.lang.String r0 = r1.optString(r0)
                    if (r0 == 0) goto L48
                    r5 = r0
                L48:
                    if (r1 == 0) goto L50
                    java.lang.String r0 = "ide_device_id"
                    java.lang.String r6 = r1.optString(r0)
                L50:
                    java.lang.String r7 = ""
                    if (r6 != 0) goto L55
                    r6 = r7
                L55:
                    if (r1 == 0) goto L60
                    java.lang.String r0 = "ide_user_id"
                    java.lang.String r0 = r1.optString(r0)
                    if (r0 == 0) goto L60
                    r7 = r0
                L60:
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    int r8 = r0.getInspectVersion()
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    boolean r9 = r0.isLocalDebug()
                    java.lang.Boolean r2 = com.bytedance.bdp.appbase.network.dns.NetAddressUtil.isInIPv4()
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    com.bytedance.bdp.appbase.context.BdpAppContext r3 = r0.getAppContext()
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    java.lang.Boolean r1 = r0.getMIsInLocalNetwork()
                    java.lang.String r0 = "mIsInLocalNetwork"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    boolean r10 = r1.booleanValue()
                    java.lang.String r0 = "isInIPv4"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    boolean r11 = r2.booleanValue()
                    com.tt.miniapp.debug.remote.RemoteDebugManager r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.this
                    boolean r12 = r0.mIsServerSwitch
                    com.tt.miniapp.debug.remote.DebugEventHelper.mpRemoteDebugStart(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    return
                L96:
                    r1 = r6
                L97:
                    r4 = r6
                    goto L37
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.remote.RemoteDebugManager.AnonymousClass2.run():void");
            }
        });
    }

    public final void interceptWebviewPublishData(int i, String str, String str2) {
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMAppData().interceptWebviewPublishData(i, str, str2);
    }

    public final void endMonitorRequest(int i, BdpUploadRequest request, BdpNetResponse response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        endMonitorRequest(i, request, response, (Long) null, (String) null);
    }

    public final void startMonitorRequest(int i, BdpDownloadRequest request, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().startMonitorRequest(String.valueOf(i), request, str);
    }

    public final void startMonitorRequest(int i, BdpUploadRequest request, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().startMonitorRequest(String.valueOf(i), request, str);
    }

    public final void startMonitorRequest(int i, BdpNetRequest request, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().startMonitorRequest(String.valueOf(i), request, str);
    }

    public final void notifyUpdateRemoteStorage(String key, String str, String newValue, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMStorage().notifyUpdateStorageToIde(key, str, newValue, z);
    }

    public final void endMonitorRequest(int i, BdpNetRequest request, BdpNetResponse response, Long l, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().endMonitorRequest(String.valueOf(i), request, response, l, str, "request");
    }

    public final void endMonitorRequest(int i, BdpUploadRequest request, BdpNetResponse response, Long l, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().endMonitorRequest(String.valueOf(i), request, response, l, str);
    }

    public static /* synthetic */ void startMonitorRequest$default(RemoteDebugManager remoteDebugManager, int i, BdpDownloadRequest bdpDownloadRequest, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                str = null;
            }
            remoteDebugManager.startMonitorRequest(i, bdpDownloadRequest, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMonitorRequest");
    }

    public static /* synthetic */ void startMonitorRequest$default(RemoteDebugManager remoteDebugManager, int i, BdpNetRequest bdpNetRequest, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                str = null;
            }
            remoteDebugManager.startMonitorRequest(i, bdpNetRequest, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMonitorRequest");
    }

    public final void endMonitorRequest(int i, BdpDownloadRequest request, BdpDownloadResponse response, File file, Long l, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().endMonitorRequest(String.valueOf(i), request, response, file, l, str);
    }

    public static /* synthetic */ void endMonitorRequest$default(RemoteDebugManager remoteDebugManager, int i, BdpNetRequest bdpNetRequest, BdpNetResponse bdpNetResponse, Long l, String str, int i2, Object obj) {
        Long l2 = l;
        if (obj == null) {
            String str2 = null;
            if ((i2 & 8) != 0) {
                l2 = null;
            }
            if ((i2 & 16) == 0) {
                str2 = str;
            }
            remoteDebugManager.endMonitorRequest(i, bdpNetRequest, bdpNetResponse, l2, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: endMonitorRequest");
    }

    public static /* synthetic */ void endMonitorRequest$default(RemoteDebugManager remoteDebugManager, int i, BdpDownloadRequest bdpDownloadRequest, BdpDownloadResponse bdpDownloadResponse, File file, Long l, String str, int i2, Object obj) {
        Long l2 = l;
        if (obj == null) {
            String str2 = null;
            if ((i2 & 16) != 0) {
                l2 = null;
            }
            if ((i2 & 32) == 0) {
                str2 = str;
            }
            remoteDebugManager.endMonitorRequest(i, bdpDownloadRequest, bdpDownloadResponse, file, l2, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: endMonitorRequest");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reportEventWhenLocalToOnline(java.lang.String r14, boolean r15, final long r16, final long r18, final java.lang.String r20, final int r21, final java.lang.String r22, final boolean r23, final boolean r24) {
        /*
            r13 = this;
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unknown error: "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.element = r0
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            r0 = -1
            r6.element = r0
            int r1 = r14.hashCode()
            r0 = 176248621(0xa81572d, float:1.245504E-32)
            if (r1 == r0) goto L6e
            r0 = 618908533(0x24e3cb75, float:9.879023E-17)
            if (r1 == r0) goto L53
            r0 = 716053810(0x2aae1d32, float:3.0928867E-13)
            if (r1 != r0) goto L3b
            java.lang.String r0 = "connect_failed"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L76
        L3b:
            com.tt.miniapp.debug.remote.RemoteDebugManager$reportEventWhenLocalToOnline$1 r0 = new com.tt.miniapp.debug.remote.RemoteDebugManager$reportEventWhenLocalToOnline$1
            r11 = r23
            r10 = r22
            r8 = r20
            r9 = r21
            r2 = r16
            r1 = r13
            r12 = r24
            r4 = r18
            r0.<init>()
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.executeQuickly(r0)
            return
        L53:
            java.lang.String r0 = "message_failed"
            boolean r0 = r14.equals(r0)
            if (r0 == 0) goto L3b
            if (r15 == 0) goto L66
            java.lang.String r0 = "wifi disconnected"
            r7.element = r0
            r0 = -3
            r6.element = r0
            goto L3b
        L66:
            java.lang.String r0 = "network unstable"
            r7.element = r0
            r0 = -4
            r6.element = r0
            goto L3b
        L6e:
            java.lang.String r0 = "entrust_failed"
            boolean r0 = r14.equals(r0)
            if (r0 == 0) goto L3b
        L76:
            java.lang.String r0 = "not in lan"
            r7.element = r0
            r0 = -2
            r6.element = r0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.remote.RemoteDebugManager.reportEventWhenLocalToOnline(java.lang.String, boolean, long, long, java.lang.String, int, java.lang.String, boolean, boolean):void");
    }
}
