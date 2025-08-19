package com.ss.cast.sourcecommon.monitor;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.BytecastBrowseType;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class SourceMonitor {
    public static volatile SourceMonitor LJFF;
    public final CastLogger LIZ;
    public final CastMonitor LIZIZ;
    public final TeaEventTrack LIZJ;
    public String LIZLLL = "";
    public static final ConcurrentHashMap<ContextManager.CastContext, SourceMonitor> LJ = new ConcurrentHashMap<>();
    public static final Object LJI = new Object();

    public static SourceMonitor LIZ() {
        if (LJFF == null) {
            synchronized (SourceMonitor.class) {
                if (LJFF == null) {
                    LJFF = new SourceMonitor(null);
                }
            }
        }
        return LJFF;
    }

    public SourceMonitor(ContextManager.CastContext castContext) {
        this.LIZ = ContextManager.getLogger(castContext);
        this.LIZIZ = ContextManager.getMonitor(castContext);
        this.LIZJ = ContextManager.getTeaEventTrack(castContext);
    }

    public static SourceMonitor getSourceMonitor(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return LIZ();
        }
        ConcurrentHashMap<ContextManager.CastContext, SourceMonitor> concurrentHashMap = LJ;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (LJI) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, new SourceMonitor(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public final void LIZIZ(boolean z) throws JSONException {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "success";
        } else {
            str = "failure";
        }
        map.put("result", str);
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        this.LIZIZ.sendSourceEvent("bytecast_append_bdlink_info_result", map, map2, "");
    }

    public final void LJIILL(BytecastBrowseType bytecastBrowseType) throws JSONException {
        HashMap map = new HashMap();
        map.put("event_type", bytecastBrowseType.getValue());
        map.put(MiPushMessage.KEY_CONTENT, "");
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        this.LIZIZ.sendSourceEvent("bytecast_stop_browse_v2", map, map2, "");
    }

    public final void LJIJI(String str) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        map.put("protocol", str.toLowerCase(Locale.ROOT));
        map.put(MiPushMessage.KEY_CONTENT, "");
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        this.LIZIZ.sendSourceEvent("bytecast_stop_browse_protocol_v2", map, map2, "");
    }

    public final void LJIIIIZZ(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trackByteCastGetMediaInfoProtocol, protocolType: ");
        sb.append(str);
        Logger.d("SourceMonitor", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, "");
        map.put("state", "start");
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map.put("cast_protocol", str.toLowerCase(locale));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_GET_MEDIA_INFO_PROTOCOL, map);
    }

    public final void LJIILJJIL(BytecastBrowseType bytecastBrowseType) throws JSONException {
        this.LIZ.d("SourceMonitor", "trackBytecastStartBrowse");
        String string = UUID.randomUUID().toString();
        this.LIZLLL = string;
        this.LIZJ.browseId = string;
        this.LIZIZ.browseId = string;
        HashMap map = new HashMap();
        map.put("event_type", bytecastBrowseType.getValue());
        map.put(MiPushMessage.KEY_CONTENT, "");
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        this.LIZIZ.sendSourceEvent("bytecast_start_browse_v2", map, map2, "");
        map2.put("state", "start");
        map2.put("browse_protocol", "");
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BROWSE, map, map2);
    }

    public final void LJIJ(String str) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, "");
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        this.LIZIZ.sendSourceEvent("bytecast_start_browse_protocol_v2", map, map2, "");
        map2.put("state", "start");
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map2.put("browse_protocol", "");
        map2.put("cast_protocol", str);
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BROWSE_PROTOCOL, map, map2);
    }

    public final void LJIIZILJ(Long l, String str) throws JSONException {
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, l) { // from class: com.ss.cast.sourcecommon.monitor.SourceMonitor.1
            public final /* synthetic */ String val$protocol;
            public final /* synthetic */ Long val$startPlayTime;

            {
                this.val$protocol = str;
                this.val$startPlayTime = l;
                put("state", "push_success");
                put("cast_protocol", str.toLowerCase(Locale.ROOT));
                if (l != null) {
                    SourceMonitor.this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PUSH_TIME, new HashMap<String, String>() { // from class: com.ss.cast.sourcecommon.monitor.SourceMonitor.1.1
                        {
                            put("cast_protocol", AnonymousClass1.this.val$protocol);
                            put("cast_duration", String.valueOf(System.currentTimeMillis() - AnonymousClass1.this.val$startPlayTime.longValue()));
                        }
                    });
                }
            }
        });
    }

    public final void LJIJJ(long j, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("protocol", str.toLowerCase(Locale.ROOT));
        HashMap map2 = new HashMap();
        map2.put("duration", String.valueOf(j));
        this.LIZIZ.sendSourceEvent("bytecast_video_duration", map, map2, "");
    }

    public final void LJIIIZ(String str, boolean z) throws JSONException {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trackByteCastGetMediaInfoResultProtocol, protocolType: ");
        sb.append(str);
        sb.append(", result: ");
        sb.append(z);
        Logger.d("SourceMonitor", StringBuilderCache.release(sb));
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        map.put("protocol", str.toLowerCase(Locale.ROOT));
        map.put(MiPushMessage.KEY_CONTENT, "");
        if (z) {
            str2 = "success";
        } else {
            str2 = "failure";
        }
        map.put("state", str2);
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_GET_MEDIA_INFO_PROTOCOL, map);
    }

    public final void LJ(String str, String str2, String str3) throws JSONException {
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str);
        HashMap map2 = new HashMap();
        map2.put("url", str2);
        this.LIZIZ.sendSourceEvent("BDDLNA_Play_Failure", map, map2, str3);
    }

    public final void LJIILLIIL(ServiceInfo serviceInfo, int i, String str) throws JSONException {
        HashMap map = new HashMap();
        if (serviceInfo != null) {
            map.put("protocol", serviceInfo.protocols.toLowerCase(Locale.ROOT));
        }
        map.put("state", str);
        map.put("err_code", String.valueOf(i));
        this.LIZJ.trackSourceEvent("bytecastsdk_indicator_detect_device", map);
    }

    public final void LJII(Long l, String str, String str2) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, "");
        map.put("cast_id", str2);
        map.put("state", "success");
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map.put("cast_protocol", str.toLowerCase(locale));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CONNECT_PROTOCOL, map);
        if (l != null) {
            this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CONNECT_TIME, new HashMap<String, String>(l, str) { // from class: com.ss.cast.sourcecommon.monitor.SourceMonitor.4
                public final /* synthetic */ String val$finalProtocolType;
                public final /* synthetic */ Long val$startTime;

                {
                    this.val$startTime = l;
                    this.val$finalProtocolType = str;
                    put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
                    put("cast_protocol", str);
                }
            });
        }
    }

    public final void LJIIJJI(Long l, String str, String str2) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, "");
        this.LIZIZ.sendSourceEvent("bytecast_play_success_protocol_v2", map, str2);
        map.put("state", "success");
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map.put("cast_protocol", str.toLowerCase(locale));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, map);
        if (l != null) {
            this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_TIME, new HashMap<String, String>(str, l) { // from class: com.ss.cast.sourcecommon.monitor.SourceMonitor.3
                public final /* synthetic */ String val$finalProtocolType;
                public final /* synthetic */ Long val$startTime;

                {
                    this.val$finalProtocolType = str;
                    this.val$startTime = l;
                    put("cast_protocol", str);
                    put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
                }
            });
        }
    }

    public final void LJIIL(String str, String str2, String str3) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, str3);
        map.put("action", str2);
        map.put("state", "start");
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map.put("cast_protocol", str.toLowerCase(locale));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_DRAMA, map);
    }

    public void trackLelinkPlayEvent(String str, String str2, String str3) throws JSONException {
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str);
        HashMap map2 = new HashMap();
        map2.put("url", str2);
        this.LIZIZ.sendSourceEvent("LeLink_Play", map, map2, str3);
        TeaEventTrack teaEventTrack = this.LIZJ;
        teaEventTrack.castUrl = str2;
        teaEventTrack.castProtocol = "LeLink";
        map2.put("cast_url", str2);
        map2.put("cast_protocol", "LeLink");
        map2.remove("url");
        map.put("state", "start");
        map2.put("connect_id", str3);
        map2.put("cast_protocol", "LeLink");
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_LELINK_PLAY, map, map2);
    }

    public void trackLelinkPlayFailureEvent(String str, String str2, String str3) throws JSONException {
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str);
        HashMap map2 = new HashMap();
        map2.put("url", str2);
        this.LIZIZ.sendSourceEvent("LeLink_Play_Failure", map, map2, str3);
        map.put("state", "failure");
        map.put("err_msg", str);
        map2.put("connect_id", str3);
        map2.put("cast_protocol", "LeLink");
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_LELINK_PLAY, map, map2);
    }

    public final void LJIIJ(PlayerInfo playerInfo, String str, String str2, String str3) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, "");
        HashMap map2 = new HashMap();
        map2.put("url", str2);
        this.LIZIZ.sendSourceEvent("bytecast_play_protocol_v2", map, map2, str3);
        map.put("state", "start");
        this.LIZJ.castUrl = str2;
        if (playerInfo != null && playerInfo.isUseBdLedService() && TextUtils.equals(str.toLowerCase(locale), "BDDLNA".toLowerCase(locale))) {
            map.put("cast_protocol", "BDLE".toLowerCase(locale));
            this.LIZJ.castProtocol = "BDLE".toLowerCase(locale);
        } else {
            map.put("cast_protocol", str.toLowerCase(locale));
            this.LIZJ.castProtocol = str.toLowerCase(locale);
        }
        map.put("cast_url", str2);
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, map, map2);
    }

    public final void LIZJ(HashMap map, String str, int i, String str2, boolean z) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("error_code", String.valueOf(i));
        map2.put(PushMessageHelper.ERROR_MESSAGE, str);
        if (map != null) {
            map2.putAll(map);
        }
        if (!z) {
            this.LIZIZ.sendSourceEvent("bddlna_cmd_play_failure_info", map2, str2);
            return;
        }
        HashMap map3 = new HashMap();
        TeaEventTrack teaEventTrack = this.LIZJ;
        teaEventTrack.castProtocol = "BDDLNA";
        teaEventTrack.connectId = str2;
        map3.put("state", "failure");
        map3.put("err_code", String.valueOf(i));
        map3.put("err_msg", str);
        map3.put("err_path", "");
        map3.put("connect_id", str2);
        map3.put("cast_protocol", "BDDLNA");
        if (map != null) {
            map3.putAll(map);
        }
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_DEBUG_BDDLNA_PLAY_COMMAND, map3);
    }

    public final void LIZLLL(HashMap map, String str, int i, String str2, boolean z) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("error_code", String.valueOf(i));
        map2.put(PushMessageHelper.ERROR_MESSAGE, str);
        if (map != null) {
            map2.putAll(map);
        }
        if (!z) {
            this.LIZIZ.sendSourceEvent("bddlna_cmd_uri_failure_info", map2, str2);
            return;
        }
        TeaEventTrack teaEventTrack = this.LIZJ;
        teaEventTrack.castProtocol = "BDDLNA";
        teaEventTrack.connectId = str2;
        HashMap map3 = new HashMap();
        map3.put("state", "failure");
        map3.put("err_code", String.valueOf(i));
        map3.put("err_msg", str);
        map3.put("connect_id", str2);
        map3.put("cast_protocol", "BDDLNA");
        if (map != null) {
            map3.putAll(map);
        }
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDDLNA_PLAY, map3);
    }

    public final void LJI(int i, String str, String str2, String str3, String str4) throws JSONException {
        if (str == null) {
            str = "";
        }
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        map.put(MiPushMessage.KEY_CONTENT, "");
        map.put("cast_id", str3);
        if (i != 0) {
            map.put("err_code", String.valueOf(i));
            map.put("err_msg", str4);
        }
        map.put("state", str2);
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map.put("cast_protocol", str.toLowerCase(locale));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CONNECT_PROTOCOL, map);
    }

    public final void LJIILIIL(BytecastBrowseType bytecastBrowseType, String str, String str2, String str3, boolean z, Long l) throws JSONException {
        HashMap map = new HashMap();
        map.put("event_type", bytecastBrowseType.getValue());
        map.put("result", "success");
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        map2.put(MiPushMessage.KEY_CONTENT, str);
        map2.put("device_name", str2);
        map2.put("manufacture", str3);
        if (z) {
            this.LIZIZ.sendSourceEvent("bytecast_browse_result_v2", map, map2, "");
        }
        map.remove("result");
        map2.put("state", "success");
        map2.put("browse_protocol", "");
        if (l != null) {
            map2.put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        map2.put("support_play", String.valueOf(z));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BROWSE, map, map2);
    }

    public final void LJFF(Long l, String str, String str2, String str3, String str4, boolean z) throws JSONException {
        String str5;
        HashMap map = new HashMap();
        Locale locale = Locale.ROOT;
        map.put("protocol", str.toLowerCase(locale));
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.LIZLLL);
        map2.put(MiPushMessage.KEY_CONTENT, str2);
        map2.put("device_name", str3);
        map2.put("manufacture", str4);
        if (z) {
            this.LIZIZ.sendSourceEvent("bytecast_browse_result_protocol_v2", map, map2, "");
        }
        if (TextUtils.isEmpty(str3)) {
            str5 = "failure";
        } else {
            str5 = "success";
        }
        map2.put("state", str5);
        this.LIZJ.castProtocol = str.toLowerCase(locale);
        map2.put("browse_protocol", "");
        map2.put("cast_protocol", str);
        map2.put("support_play", String.valueOf(z));
        this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BROWSE_PROTOCOL, map, map2);
        if (!TextUtils.isEmpty(str3) && l != null) {
            this.LIZJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BROWSE_TIME, new HashMap<String, String>(l, str) { // from class: com.ss.cast.sourcecommon.monitor.SourceMonitor.2
                public final /* synthetic */ String val$finalProtocolType;
                public final /* synthetic */ Long val$startBrowseProtocolTime;

                {
                    this.val$startBrowseProtocolTime = l;
                    this.val$finalProtocolType = str;
                    put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
                    put("cast_protocol", str);
                }
            });
        }
    }
}
