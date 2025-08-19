package com.bytedance.ug.sdk.luckydog.api.jsb.bridge;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyDogBridgeUtilsKt {
    public static final void LIZ(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventToBulletContainer() on call; eventName = ");
        sb.append("luckycatLongLinkMessageEvent");
        sb.append("; params = ");
        sb.append(jSONObject);
        LuckyDogLogger.i("bulletEvent", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty("luckycatLongLinkMessageEvent")) {
            return;
        }
        EventCenter.enqueueEvent(new Event("luckycatLongLinkMessageEvent", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
    }

    public static final BridgeResult getResult(int i, JSONObject jSONObject) {
        return getResult(i, jSONObject, "");
    }

    public static final BridgeResult getResult(int i, JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("bridge_version", UPnP.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.br.LuckyDogBridgeUtilsKt", "gres", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i == 1) {
            return BridgeResult.Companion.createSuccessResult(jSONObject, str);
        }
        return BridgeResult.Companion.createErrorResult(str, jSONObject);
    }
}
