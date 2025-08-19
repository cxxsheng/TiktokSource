package com.ss.android.ugc.aweme.frontier.ws;

import X.C997103oM;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.SocketState;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsPrivateProtocolExperiment;
import com.ss.android.ugc.aweme.frontier.ws.mob.WsStateReportHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class WsConnectionReportManager {
    public static long connectStartTime;
    public static long connectingTime;
    public static long firstConnectedTime;
    public static long initStartTime;
    public static Error lastConnectError;
    public static long retryCount;
    public static final WsConnectionReportManager INSTANCE = new WsConnectionReportManager();
    public static boolean shouldSendConnectFail = true;
    public static final Queue<String> requestSourceQueue = new LinkedList();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectionState.values().length];
            try {
                iArr[ConnectionState.CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.WsConnectionReportManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ConnectionState.CONNECT_CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fro.ws.WsConnectionReportManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ConnectionState.CONNECT_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fro.ws.WsConnectionReportManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ConnectionState.CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fro.ws.WsConnectionReportManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final long getConnectStartTime() {
        return connectStartTime;
    }

    public final long getInitStartTime() {
        return initStartTime;
    }

    public final Error getLastConnectError() {
        return lastConnectError;
    }

    private final String getSourceFromQueue() {
        String strPoll;
        synchronized (this) {
            strPoll = requestSourceQueue.poll();
        }
        return strPoll;
    }

    public final void setLastConnectError(Error error) {
        lastConnectError = error;
    }

    public final void setConnectStartTime(long j) {
        if (connectStartTime == 0) {
            connectStartTime = j;
        }
    }

    public final void setInitStartTime(long j) {
        if (initStartTime == 0) {
            initStartTime = j;
        }
    }

    public final void onRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            requestSourceQueue.offer(str);
        }
    }

    private final void buildSourceInfo(JSONObject jSONObject) {
        boolean z;
        try {
            String sourceFromQueue = getSourceFromQueue();
            if (sourceFromQueue != null) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("connect_by_business", z);
            if (z) {
                jSONObject.put("source", sourceFromQueue);
            }
            IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", "buildSourceInfo byBusiness: " + z + " with source: " + sourceFromQueue);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc2", "busoi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final boolean isValidError(Error error) {
        if ((error.getWsState() != 1 && error.getWsState() != 2) || error.getCode() == -1 || error.getCode() == -2 || error.getCode() == -3 || error.getRequestLog() == null || error.getNetError() == 0) {
            return false;
        }
        return true;
    }

    private final void reportConnectDuration(JSONObject jSONObject) throws JSONException {
        ConnectionAliveTimeManager connectionAliveTimeManager = ConnectionAliveTimeManager.INSTANCE;
        jSONObject.put("connect_duration", connectionAliveTimeManager.getTotalConnectedTime());
        jSONObject.put("app_duration", connectionAliveTimeManager.getTotalAppActiveTime());
        jSONObject.put("foreground_connect_duration", connectionAliveTimeManager.getForegroundCounter().getConnectedTime());
        jSONObject.put("foreground_app_duration", connectionAliveTimeManager.getForegroundCounter().getAppActiveTime());
        jSONObject.put("background_connect_duration", connectionAliveTimeManager.getBackgroundCounter().getConnectedTime());
        jSONObject.put("background_app_duration", connectionAliveTimeManager.getBackgroundCounter().getAppActiveTime());
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", connectionAliveTimeManager.getInfo());
        connectionAliveTimeManager.clearData();
        ConnectDurationManager connectDurationManager = ConnectDurationManager.INSTANCE;
        if (connectDurationManager.getLastConnectionDuration() > 0) {
            jSONObject.put("last_connect_duration", connectDurationManager.getLastConnectionDuration());
            connectDurationManager.setLastConnectionDuration(0L);
        }
    }

    private final Error getError(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        if (str != null && str.length() != 0) {
            Error error = new Error();
            error.setError(str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ws_state")) {
                    error.setWsState(jSONObject.optInt("ws_state"));
                }
                if (jSONObject.has("message")) {
                    error.setMessage(jSONObject.optString("message"));
                }
                if (jSONObject.has("code")) {
                    error.setCode(jSONObject.optInt("code"));
                }
                if (jSONObject.has("request_log")) {
                    error.setRequestLog(jSONObject.optString("request_log"));
                    String requestLog = error.getRequestLog();
                    if (requestLog != null) {
                        JSONObject jSONObject2 = new JSONObject(requestLog);
                        if (jSONObject2.has("base") && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("base")) != null) {
                            if (jSONObjectOptJSONObject2.has("net_error")) {
                                error.setNetError(jSONObjectOptJSONObject2.optInt("net_error"));
                            }
                            if (jSONObjectOptJSONObject2.has("origin_url")) {
                                error.setOriginUrl(jSONObjectOptJSONObject2.optString("origin_url"));
                            }
                            if (jSONObjectOptJSONObject2.has("redirect_info") && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("redirect_info")) != null && jSONArrayOptJSONArray2.length() > 0) {
                                Object obj = jSONArrayOptJSONArray2.get(0);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                                error.setRedirectUrl(((JSONObject) obj).optString("url"));
                            }
                        }
                    }
                }
                if (jSONObject.has("socket") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("socket")) != null && jSONObjectOptJSONObject.has("connection_attemps") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("connection_attemps")) != null && jSONArrayOptJSONArray.length() > 0) {
                    Object obj2 = jSONArrayOptJSONArray.get(0);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                    error.setAddress(((JSONObject) obj2).optString("address"));
                }
                return error;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc2", "ger", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable unused) {
                }
                return error;
            }
        }
        return new Error();
    }

    public final String getWsUrl(Error error, String lastConnectedUrl) {
        Intrinsics.checkNotNullParameter(lastConnectedUrl, "lastConnectedUrl");
        if (error != null) {
            if (!TextUtils.isEmpty(error.getRedirectUrl())) {
                return error.getRedirectUrl();
            }
            if (!TextUtils.isEmpty(error.getOriginUrl())) {
                return error.getOriginUrl();
            }
        }
        String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(lastConnectedUrl, '?', (String) null, 2, (Object) null);
        if (strSubstringBefore$default.length() > 0) {
            return strSubstringBefore$default;
        }
        return lastConnectedUrl;
    }

    private final void buildErrorDetail(Error error, JSONObject jSONObject) {
        if (error == null) {
            return;
        }
        try {
            jSONObject.put("ws_state", error.getWsState());
            jSONObject.put("error_code", error.getCode());
            jSONObject.put("net_error", error.getNetError());
            String message = error.getMessage();
            if (message != null) {
                jSONObject.put("error_msg", message);
            }
            String requestLog = error.getRequestLog();
            if (requestLog != null) {
                jSONObject.put("request_log", requestLog);
            }
            if (!TextUtils.isEmpty(error.getAddress())) {
                jSONObject.put("address", error.getAddress());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc2", "buerdet", "java/lang/Throwable", ProfileManager.VERSION);
        }
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", "error: " + error.getError());
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", "error ws_state: " + error.getWsState() + " net_error: " + error.getNetError());
        StringBuilder sb = new StringBuilder("error request_log: ");
        sb.append(error.getRequestLog());
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", sb.toString());
    }

    public final void onConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
        if (connectEvent != null && jSONObject != null) {
            SocketState socketStateFromJson = SocketState.fromJson(jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnectEvent connectionState: ");
            sb.append(connectEvent.connectionState.name());
            IMLog.i("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onConnectEvent socketState: ");
            sb2.append(socketStateFromJson);
            IMLog.i("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb2));
            ConnectDurationManager connectDurationManager = ConnectDurationManager.INSTANCE;
            ConnectionState connectionState = connectEvent.connectionState;
            Intrinsics.checkNotNullExpressionValue(connectionState, "connectionState");
            connectDurationManager.onConnectEvent(connectionState);
            ConnectionAliveTimeManager connectionAliveTimeManager = ConnectionAliveTimeManager.INSTANCE;
            ConnectionState connectionState2 = connectEvent.connectionState;
            Intrinsics.checkNotNullExpressionValue(connectionState2, "connectionState");
            connectionAliveTimeManager.onConnectEvent(connectionState2);
            String strOptString = jSONObject.optString("connect_source");
            if (strOptString == null) {
                strOptString = "";
            }
            ConnectionState connectionState3 = connectEvent.connectionState;
            if (connectionState3 != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[connectionState3.ordinal()];
                if (i != 1) {
                    if (i != 3) {
                        if (i == 4) {
                            Intrinsics.checkNotNull(socketStateFromJson);
                            report(0, socketStateFromJson, strOptString, null);
                            shouldSendConnectFail = true;
                            retryCount = 0L;
                            return;
                        }
                        return;
                    }
                    if (socketStateFromJson.connectionType != 0) {
                        return;
                    }
                    Error error = getError(socketStateFromJson.error);
                    if (!isValidError(error)) {
                        return;
                    }
                    lastConnectError = error;
                    if (shouldSendConnectFail) {
                        Intrinsics.checkNotNull(socketStateFromJson);
                        report(1, socketStateFromJson, strOptString, error);
                        shouldSendConnectFail = false;
                    } else {
                        Intrinsics.checkNotNull(socketStateFromJson);
                        report(2, socketStateFromJson, strOptString, error);
                    }
                    retryCount++;
                    return;
                }
                connectingTime = SystemClock.uptimeMillis();
            }
        }
    }

    private final void report(int i, SocketState socketState, String str, Error error) {
        float f;
        try {
            int i2 = socketState.connectionType;
            int i3 = socketState.connectionState;
            int i4 = socketState.channelId;
            int i5 = socketState.channelType;
            long jUptimeMillis = SystemClock.uptimeMillis() - connectingTime;
            boolean zLIZ = NetworkStateManager.getInstance().LIZ();
            boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("connection_type", i2);
            jSONObject.put("connection_state", i3);
            jSONObject.put("channel_id", i4);
            jSONObject.put("channel_type", i5);
            jSONObject.put("is_background", zIsAppBackground);
            jSONObject.put("is_background_for_tea", String.valueOf(zIsAppBackground));
            jSONObject.put("is_network_available", zLIZ);
            jSONObject.put("is_private_protocol", String.valueOf(WsPrivateProtocolExperiment.isEnablePrivateProtocol()));
            jSONObject.put("is_enable_new_frontier_access", String.valueOf(WsPrivateProtocolExperiment.isEnableNewFrontierAccess()));
            jSONObject.put("source", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("total_duration", jUptimeMillis);
            WsConnectionReportManager wsConnectionReportManager = INSTANCE;
            wsConnectionReportManager.reportConnectDuration(jSONObject2);
            if (i == 2) {
                jSONObject2.put("retry_times", retryCount);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("connection_type", i2);
            jSONObject3.put("connection_state", i3);
            jSONObject3.put("channel_id", i4);
            jSONObject3.put("channel_type", i5);
            jSONObject3.put("total_duration", jUptimeMillis);
            jSONObject3.put("error", socketState.error);
            String wsUrl = wsConnectionReportManager.getWsUrl(error, WsChannelBridge.Companion.get().getLastConnectedUrl());
            if (wsUrl != null) {
                jSONObject3.put("url", wsUrl);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url: ");
                sb.append(wsUrl);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb));
            }
            if (i == 0) {
                jSONObject3.put("ws_state", 0);
                if (firstConnectedTime == 0) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    firstConnectedTime = jUptimeMillis2;
                    jSONObject3.put("connection_cost_from_launch", jUptimeMillis2 - C997103oM.LIZ.LJJIFFI);
                    jSONObject3.put("connection_cost_from_connect_start", SystemClock.uptimeMillis() - connectStartTime);
                }
            } else {
                wsConnectionReportManager.buildErrorDetail(error, jSONObject3);
            }
            jSONObject3.put("init_cost_from_launch", initStartTime - C997103oM.LIZ.LJJIFFI);
            jSONObject3.put("connect_start_cost_from_init", connectStartTime - initStartTime);
            wsConnectionReportManager.buildSourceInfo(jSONObject3);
            WsStateReportHelper wsStateReportHelper = WsStateReportHelper.INSTANCE;
            if (i == 0) {
                f = 0.01f;
            } else {
                f = 1.0f;
            }
            wsStateReportHelper.report("aweme_frontier_ws_connect", i, jSONObject, jSONObject2, jSONObject3, f);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportConnect status: ");
            sb2.append(i);
            IMLog.i("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("is_network_available: ");
            sb3.append(zLIZ);
            sb3.append(" is_background: ");
            sb3.append(zIsAppBackground);
            sb3.append(" total_duration: ");
            sb3.append(jUptimeMillis);
            sb3.append(" extra log ");
            sb3.append(FormatExtensionKtKt.toJSONString(jSONObject3));
            IMLog.i("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb3));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc2", "r", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }
}
