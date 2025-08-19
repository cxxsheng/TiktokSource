package com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.BridgeMsg;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class MsgPacker {
    public static volatile long lastUniqueId;

    public static synchronized long getUniqueId() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > lastUniqueId) {
            lastUniqueId = jCurrentTimeMillis;
            return jCurrentTimeMillis;
        }
        lastUniqueId++;
        return lastUniqueId;
    }

    public static JSONObject parseParam(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str.trim())) {
                return new JSONObject();
            }
            try {
                return new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "papar", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        if (obj == JSONObject.NULL) {
            return null;
        }
        try {
            return (JSONObject) obj;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "papar", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return null;
        }
    }

    public static JSONObject packUnListenMsg(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg_id", getUniqueId());
            jSONObject.put("type", 2);
            jSONObject.put("target", str);
            jSONObject.put("callback_id", 0);
            jSONObject.put("param", (Object) null);
            jSONObject.put("code", 0);
            jSONObject.put("failMsg", (Object) null);
            jSONObject.put("data", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "packUnListenMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("packUnListenMsg", e);
            return jSONObject;
        }
    }

    public static JSONObject packetListenMsg(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg_id", getUniqueId());
            jSONObject.put("type", 1);
            jSONObject.put("target", str);
            jSONObject.put("callback_id", getUniqueId());
            jSONObject.put("param", (Object) null);
            jSONObject.put("code", 0);
            jSONObject.put("failMsg", (Object) null);
            jSONObject.put("data", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "packetListenMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("packetListenMsg", e);
            return jSONObject;
        }
    }

    public static BridgeMsg unPacketMsg(JSONObject jSONObject) {
        BridgeMsg bridgeMsg = new BridgeMsg();
        try {
            bridgeMsg.setMsgId(jSONObject.optLong("msg_id"));
            bridgeMsg.setCallbackId(jSONObject.optLong("callback_id"));
            bridgeMsg.setType(jSONObject.optInt("type"));
            bridgeMsg.setTarget(jSONObject.optString("target"));
            bridgeMsg.setParam(parseParam(jSONObject.opt("param")));
            bridgeMsg.setData(jSONObject.optJSONObject("data"));
            bridgeMsg.setCode(jSONObject.optInt("code"));
            bridgeMsg.setFailMsg(jSONObject.optString("failMsg"));
            boolean z = true;
            if (jSONObject.optInt("isCallback") != 1) {
                z = false;
            }
            bridgeMsg.setIsCallback(z);
            return bridgeMsg;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "unPacketMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("unPacketMsg", e);
            return bridgeMsg;
        }
    }

    public static JSONObject packetEventMsg(String str, Map<String, Object> map) {
        return packetEventMsg(str, new JSONObject(map));
    }

    public static JSONObject packetCallbackMsg(BridgeMsg bridgeMsg, Map<String, Object> map) {
        if (map != null) {
            return packetCallbackMsg(bridgeMsg, new JSONObject(map));
        }
        return packetCallbackMsg(bridgeMsg, (JSONObject) null);
    }

    public static JSONObject packetCallbackMsg(BridgeMsg bridgeMsg, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("msg_id", getUniqueId());
            jSONObject2.put("type", bridgeMsg.getType());
            jSONObject2.put("target", bridgeMsg.getTarget());
            jSONObject2.put("callback_id", bridgeMsg.getCallbackId());
            jSONObject2.put("isCallback", 1);
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("code", 0);
            jSONObject2.put("failMsg", (Object) null);
            jSONObject2.put("param", (Object) null);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "packetCallbackMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("packetCallbackMsg", e);
            return jSONObject2;
        }
    }

    public static JSONObject packetEventMsg(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("msg_id", getUniqueId());
            jSONObject2.put("type", 3);
            jSONObject2.put("target", str);
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("callback_id", 0);
            jSONObject2.put("code", 0);
            jSONObject2.put("failMsg", (Object) null);
            jSONObject2.put("param", (Object) null);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "packetEventMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("packetEventMsg", e);
            return jSONObject2;
        }
    }

    public static JSONObject packetCallMsg(String str, Map<String, Object> map, long j) {
        return packetCallMsg(str, new JSONObject(map), j);
    }

    public static JSONObject packetCallMsg(String str, JSONObject jSONObject, long j) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("msg_id", getUniqueId());
            jSONObject2.put("type", 0);
            jSONObject2.put("target", str);
            jSONObject2.put("callback_id", j);
            jSONObject2.put("param", jSONObject);
            jSONObject2.put("code", 0);
            jSONObject2.put("failMsg", (Object) null);
            jSONObject2.put("data", (Object) null);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "packetCallMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("packetCallMsg", e);
            return jSONObject2;
        }
    }

    public static JSONObject packetCallbackFailMsg(BridgeMsg bridgeMsg, int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg_id", getUniqueId());
            jSONObject.put("type", bridgeMsg.getType());
            jSONObject.put("target", bridgeMsg.getTarget());
            jSONObject.put("callback_id", bridgeMsg.getCallbackId());
            jSONObject.put("isCallback", 1);
            jSONObject.put("code", i);
            jSONObject.put("failMsg", str);
            jSONObject.put("data", (Object) null);
            jSONObject.put("param", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.MsgPacker", "packetCallbackFailMsg", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("packetCallbackFailMsg", e);
            return jSONObject;
        }
    }
}
