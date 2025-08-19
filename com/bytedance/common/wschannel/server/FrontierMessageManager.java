package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.utils.WsAsyncIOTaskManager;
import com.bytedance.common.wschannel.utils.WsAsyncTask;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class FrontierMessageManager {
    public static Context sContext;
    public static IFrontierMessageDepend sFrontierMessageDepend;
    public static volatile FrontierPersistentBuffer sFrontierPersistentBuffer;
    public static volatile boolean sQos2Enabled;
    public static Object sTTNetInitInstance;
    public static final AtomicBoolean sLazyInitFinished = new AtomicBoolean(false);
    public static CountDownLatch sQoSInitFinishedCountDown = new CountDownLatch(1);
    public static final String TAG = "FrontierMessageManager";

    public interface IFrontierMessageDepend {
        void messageLogReport(String str, JSONObject jSONObject);
    }

    public static boolean isQos2Enabled() {
        return sQos2Enabled;
    }

    public static void setPersistentBufferInitFinished() {
        sLazyInitFinished.set(true);
        sQoSInitFinishedCountDown.countDown();
    }

    public static void initTTNetInitInstance() {
        if (sTTNetInitInstance != null) {
            return;
        }
        try {
            sTTNetInitInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance();
            Logger.debug();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.FrontierMessageManager", "initTTNetInitInstance", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void tryWaitPersistentBufferInit() throws InterruptedException {
        if (!sLazyInitFinished.get()) {
            try {
                sQoSInitFinishedCountDown.await(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
                if (sQoSInitFinishedCountDown.getCount() == 1) {
                    sQoSInitFinishedCountDown.countDown();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.FrontierMessageManager", "tryWaitPersistentBufferInit", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static Map<String, String> covertMsgHeadersToMap(List<WsChannelMsg.MsgHeader> list) {
        if (list != null && !list.isEmpty()) {
            HashMap map = new HashMap();
            for (WsChannelMsg.MsgHeader msgHeader : list) {
                if (!TextUtils.isEmpty(msgHeader.getKey()) && !TextUtils.isEmpty(msgHeader.getValue())) {
                    map.put(msgHeader.getKey(), msgHeader.getValue());
                }
            }
            return map;
        }
        return null;
    }

    public static String[] getAckMsgIdFromCurrentMessage(Map<String, String> map) {
        if (!map.containsKey("x_frontier_is_ack") || !map.containsKey("x_frontier_ack_msgid") || !map.get("x_frontier_is_ack").equals(ProfileManager.VERSION) || TextUtils.isEmpty(map.get("x_frontier_ack_msgid"))) {
            return null;
        }
        return map.get("x_frontier_ack_msgid").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    public static boolean isFrontierMsgHeader(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.equals("x_frontier_qos") && !str.equals("x_frontier_msgid") && !str.equals("x_frontier_ttl") && !str.equals("x_frontier_ack_msgid") && !str.equals("x_frontier_is_ack")) {
            return false;
        }
        return true;
    }

    public static void removeFrontierHeaderForWsMsg(WsChannelMsg wsChannelMsg) {
        Iterator<WsChannelMsg.MsgHeader> it;
        if (wsChannelMsg == null || wsChannelMsg.getMsgHeaders() == null || (it = wsChannelMsg.getMsgHeaders().iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            if (isFrontierMsgHeader(it.next().getKey())) {
                it.remove();
            }
        }
    }

    public static void reportFrontierMessageLog(JSONObject jSONObject) {
        IFrontierMessageDepend iFrontierMessageDepend = sFrontierMessageDepend;
        if (iFrontierMessageDepend != null) {
            iFrontierMessageDepend.messageLogReport("frontier_qos2", jSONObject);
        }
        try {
            Object obj = sTTNetInitInstance;
            if (obj != null) {
                Reflect.on(obj).call("monitorLogSend", new Class[]{String.class, JSONObject.class}, "frontier_qos2", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.FrontierMessageManager", "reportFrontierMessageLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean isValidAckMsgHeader(Map<String, String> map) {
        if (!map.containsKey("x_frontier_qos") || !map.containsKey("x_frontier_qos_ack") || !map.containsKey("x_frontier_is_ack") || !map.containsKey("x_frontier_ack_msgid") || map.get("x_frontier_qos") == null || !map.get("x_frontier_qos").equals("2") || map.get("x_frontier_qos_ack") == null || !map.get("x_frontier_qos_ack").equals(ProfileManager.VERSION) || map.get("x_frontier_is_ack") == null || !map.get("x_frontier_is_ack").equals(ProfileManager.VERSION) || TextUtils.isEmpty(map.get("x_frontier_ack_msgid"))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [long] */
    public static boolean isValidMsgHeader(Map<String, String> map) {
        String strLongValue = "isValidMsgHeader";
        if (map.containsKey("x_frontier_qos") && map.containsKey("x_frontier_msgid") && map.containsKey("x_frontier_ttl") && map.get("x_frontier_qos") != null && map.get("x_frontier_qos").equals("2")) {
            String str = map.get("x_frontier_msgid");
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (str.getBytes("UTF-8").length == 32) {
                        try {
                            strLongValue = Long.valueOf(map.get("x_frontier_ttl")).longValue();
                            if (strLongValue <= 0) {
                                return false;
                            }
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.FrontierMessageManager", strLongValue, "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                return false;
            } catch (UnsupportedEncodingException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.wsc4.ser4.FrontierMessageManager", "isValidMsgHeader", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean shouldDropMessageByFilter(WsChannelMsg wsChannelMsg) {
        if (!sQos2Enabled) {
            return false;
        }
        try {
            Map<String, String> mapCovertMsgHeadersToMap = covertMsgHeadersToMap(wsChannelMsg.getMsgHeaders());
            if (mapCovertMsgHeadersToMap == null || mapCovertMsgHeadersToMap.isEmpty()) {
                return false;
            }
            boolean zIsValidAckMsgHeader = isValidAckMsgHeader(mapCovertMsgHeadersToMap);
            boolean zIsValidMsgHeader = isValidMsgHeader(mapCovertMsgHeadersToMap);
            if (!zIsValidAckMsgHeader && !zIsValidMsgHeader) {
                return false;
            }
            AtomicBoolean atomicBoolean = sLazyInitFinished;
            if (!atomicBoolean.get()) {
                initTTNetInitInstance();
                WsAsyncIOTaskManager.getInstance().postTask(new WsAsyncTask() { // from class: com.bytedance.common.wschannel.server.FrontierMessageManager.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        FrontierMessageManager.sFrontierPersistentBuffer = new FrontierPersistentBuffer(FrontierMessageManager.sContext);
                        FrontierMessageManager.sFrontierPersistentBuffer.initFinished();
                    }
                });
                tryWaitPersistentBufferInit();
            }
            if (!atomicBoolean.get() || sFrontierPersistentBuffer == null) {
                return false;
            }
            Logger.debug();
            if (zIsValidAckMsgHeader) {
                sFrontierPersistentBuffer.ackMessage(mapCovertMsgHeadersToMap.get("x_frontier_ack_msgid").split(Constants.ACCEPT_TIME_SEPARATOR_SP));
                return true;
            }
            sFrontierPersistentBuffer.ackMessage(getAckMsgIdFromCurrentMessage(mapCovertMsgHeadersToMap));
            removeFrontierHeaderForWsMsg(wsChannelMsg);
            return sFrontierPersistentBuffer.shouldDropMessageAndUpdateFile(mapCovertMsgHeadersToMap.get("x_frontier_msgid"), Long.valueOf(mapCovertMsgHeadersToMap.get("x_frontier_ttl")).longValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.FrontierMessageManager", "shouldDropMessageByFilter", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static void enableQos2OnFrontierConnection(boolean z, Context context, IFrontierMessageDepend iFrontierMessageDepend) {
        if (context != null) {
            sQos2Enabled = z;
            sContext = context;
            sFrontierMessageDepend = iFrontierMessageDepend;
            return;
        }
        throw new IllegalArgumentException("Context must not be null.");
    }
}
