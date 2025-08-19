package com.ss.android.ecom.pigeon.base.monitor;

import android.os.SystemClock;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.base.debug.PigeonDebugUtils;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TrackInfoHelper {
    public static final TrackInfoHelper INSTANCE = new TrackInfoHelper();

    public static String LIZIZ(IMProxyMessage iMProxyMessage) {
        String str = iMProxyMessage.getExt().get("type");
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LIZJ(IMProxyMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        message.getLocalExt().put("track_info_paas_end_time", String.valueOf(SystemClock.elapsedRealtime()));
    }

    public final void markSendTime(IMessageModel message) {
        Intrinsics.checkNotNullParameter(message, "message");
        message.getInternalModel().getLocalExt().put("track_info_send_time", String.valueOf(SystemClock.elapsedRealtime()));
    }

    public static void LIZLLL(IMessageModel message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
        Map<String, String> localExt = message.getInternalModel().getLocalExt();
        if (!localExt.containsKey("track_info_send_time")) {
            localExt.put("track_info_send_time", strValueOf);
        }
        localExt.put("track_info_paas_start_time", strValueOf);
    }

    public static void LIZ(IMProxyMessage message, AbsPigeonChannel pigeonChannel) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(pigeonChannel, "pigeonChannel");
        Map<String, String> localExt = message.getLocalExt();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("message_client_id", message.getUUID());
        linkedHashMap.put("timestamp_offset", String.valueOf(TimeSyncHelper.INSTANCE.getServerTime() - SystemClock.elapsedRealtime()));
        String str = localExt.get("track_info_send_time");
        if (str != null && str.length() != 0) {
            linkedHashMap.put("send_time", str);
        } else {
            PigeonDebugUtils.LIZ(pigeonChannel.getDepContext(), "TrackInfoSendTimeNotSet", LIZIZ(message));
        }
        String str2 = localExt.get("track_info_paas_start_time");
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("paas_start_time", str2);
        } else {
            PigeonDebugUtils.LIZ(pigeonChannel.getDepContext(), "TrackInfoPaasStartTimeNotSet", LIZIZ(message));
        }
        String str3 = localExt.get("track_info_paas_end_time");
        if (str3 != null && str3.length() != 0) {
            linkedHashMap.put("paas_end_time", str3);
        } else {
            PigeonDebugUtils.LIZ(pigeonChannel.getDepContext(), "TrackInfoPaasEndTimeNotSet", LIZIZ(message));
        }
        String str4 = localExt.get("track_info_duration_create_sub_conv");
        if (str4 == null || str4.length() == 0) {
            str4 = "0";
        }
        linkedHashMap.put("duration_paas_create_sub_conv", str4);
        Map<String, String> ext = message.getExt();
        String json = GsonProtectorUtils.toJson(new Gson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(trackInfo)");
        ext.put("track_info", json);
        ext.put("sender_os_type", "android");
        ext.put("sender_app_id", pigeonChannel.getPigeonOptions().LJJIFFI);
        ext.put("sender_app_version", String.valueOf(pigeonChannel.getPigeonOptions().LJIILIIL));
    }

    public final void ensureTrackInfo(JSONObject jsonObject, String appId, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(appId, "appId");
        String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
        long serverTime = TimeSyncHelper.INSTANCE.getServerTime() - SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timestamp_offset", String.valueOf(serverTime));
        linkedHashMap.put("send_time", strValueOf);
        linkedHashMap.put("paas_start_time", strValueOf);
        linkedHashMap.put("paas_end_time", strValueOf);
        linkedHashMap.put("send_server_time", strValueOf);
        linkedHashMap.put("duration_paas_create_sub_conv", "0");
        jsonObject.put("track_info", GsonProtectorUtils.toJson(new Gson(), linkedHashMap));
        jsonObject.put("sender_os_type", "android");
        jsonObject.put("sender_app_id", appId);
        jsonObject.put("sender_app_version", String.valueOf(i));
    }
}
