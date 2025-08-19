package com.bytedance.android.livesdk.player;

import X.C273120AgN;
import X.C299220BhN;
import X.C919870Zw6;
import X.C919890Zw8;
import X.C936910aNa;
import X.C936980aNh;
import X.InterfaceC919900Zw9;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.config.LIVE_ROOM_SLARDAR_EXTENSION;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.alog.TTLiveALogTag;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerMonitor extends BaseMonitor {
    public C273120AgN LIZ;
    public long LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public C919890Zw8 LJI;

    public final long LJIJ() {
        long j;
        long jUptimeMillis;
        long j2;
        C273120AgN c273120AgN = this.LIZ;
        if (c273120AgN != null) {
            c273120AgN.getClass();
            jUptimeMillis = SystemClock.elapsedRealtime();
            j2 = c273120AgN.LIZIZ;
        } else if (this.LIZIZ > 0) {
            jUptimeMillis = SystemClock.uptimeMillis();
            j2 = this.LIZIZ;
        } else {
            j = 0;
            this.LIZ = null;
            this.LIZIZ = 0L;
            return j;
        }
        j = jUptimeMillis - j2;
        this.LIZ = null;
        this.LIZIZ = 0L;
        return j;
    }

    public final void LJIL(C919870Zw6 c919870Zw6) {
        if (this.LIZLLL) {
            return;
        }
        if (c919870Zw6.LIZ != 115) {
            this.LIZLLL = true;
        }
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "exit_code", c919870Zw6.LIZ);
        String str = c919870Zw6.LIZIZ;
        if (str != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "exit_msg", str);
        }
        BaseMonitor.LJIILIIL(jSONObject, "room_id", c919870Zw6.LIZLLL);
        BaseMonitor.LJIIL(jSONObject, "real_error_code", 0);
        JSONObject jSONObject2 = c919870Zw6.LIZJ;
        if (jSONObject2 != null) {
            BaseMonitor.LJIILL(jSONObject, "room_info", jSONObject2);
        }
        LJIIZILJ(c919870Zw6.LJI, c919870Zw6.LJII, jSONObject);
        LJJ(c919870Zw6.LJ, c919870Zw6.LJFF, jSONObject);
        InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
        if (interfaceC919900Zw9LJII != null) {
            if (c919870Zw6.LIZ()) {
                interfaceC919900Zw9LJII.monitorStatus("ttlive_audience_leave_room_error", c919870Zw6.LIZ, jSONObject);
            } else {
                interfaceC919900Zw9LJII.monitorStatus("ttlive_audience_leave_room", c919870Zw6.LIZ, jSONObject);
            }
        } else if (c919870Zw6.LIZ()) {
            C936910aNa.LJIIIIZZ("ttlive_audience_leave_room_error", c919870Zw6.LIZ, jSONObject);
        } else {
            C936910aNa.LJIIIIZZ("ttlive_audience_leave_room", c919870Zw6.LIZ, jSONObject);
        }
        HashMap map = new HashMap();
        map.put("service_name", "ttlive_audience_leave_room");
        map.put("exit_code", String.valueOf(c919870Zw6.LIZ));
        String str2 = c919870Zw6.LIZIZ;
        if (str2 != null) {
            map.put("exit_msg", str2);
        }
        map.put("room_id", String.valueOf(c919870Zw6.LIZLLL));
        LiveTraceLogger.inst().LIZIZ("ttlive_room_exit", map);
    }

    public final void LJIIZILJ(String str, String str2, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            BaseMonitor.LJIILJJIL(jSONObject, "enter_from_merge", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            BaseMonitor.LJIILJJIL(jSONObject, "enter_method", str2);
        }
        int i = this.LJ;
        if (i != 2) {
            if (i != 3) {
                BaseMonitor.LJIILJJIL(jSONObject, "source_room_type", LiveAudienceAvatarConfig.DEFAULT);
                return;
            } else {
                BaseMonitor.LJIILJJIL(jSONObject, "source_room_type", "vs_video");
                return;
            }
        }
        BaseMonitor.LJIILJJIL(jSONObject, "source_room_type", "replay");
    }

    public static void LJJ(RoomError roomError, EnterRoomErrorResult enterRoomErrorResult, JSONObject jSONObject) throws JSONException {
        if (!LIVE_ROOM_SLARDAR_EXTENSION.INSTANCE.getValue().booleanValue()) {
            return;
        }
        if (roomError != null) {
            BaseMonitor.LJIIL(jSONObject, "endCode", roomError.LJII);
            if (!TextUtils.isEmpty(roomError.LJFF) && !TextUtils.isEmpty(roomError.LJI)) {
                BaseMonitor.LJIILJJIL(jSONObject, "sourceKey", roomError.LJFF);
                BaseMonitor.LJIILJJIL(jSONObject, "sourceValue", roomError.LJI);
            }
            EndReason endReason = roomError.LJ;
            if (endReason != null) {
                BaseMonitor.LJIILJJIL(jSONObject, "endReason", endReason.toString());
            }
            if (!TextUtils.isEmpty(roomError.LJIIIIZZ)) {
                BaseMonitor.LJIILJJIL(jSONObject, "playerState", roomError.LJIIIIZZ);
            }
        }
        if (enterRoomErrorResult != null && !TextUtils.isEmpty(enterRoomErrorResult.getLogId())) {
            BaseMonitor.LJIILJJIL(jSONObject, "api_error_log_id", enterRoomErrorResult.getLogId());
        }
    }

    public final void LJJIFFI(int i, String str, String str2) {
        this.LJFF = 2;
        C919890Zw8 c919890Zw8 = this.LJI;
        if (c919890Zw8 != null) {
            LJIJJLI(c919890Zw8.LIZIZ, c919890Zw8.LIZJ, c919890Zw8.LIZLLL, c919890Zw8.LJ, c919890Zw8.LIZ, i, str, str2);
            RxBus rxBusLIZJ = RxBus.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code: ");
            sb.append(this.LJI.LIZ);
            sb.append(", msg: ");
            sb.append(this.LJI.LIZIZ);
            rxBusLIZJ.LIZ(new ApmTraceEvent("enter_error", StringBuilderCache.release(sb)));
            this.LJI = null;
        }
    }

    public final void LJIJI(int i, long j, String str, String str2) {
        String str3;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        C273120AgN c273120AgN = this.LIZ;
        if (c273120AgN != null) {
            str3 = c273120AgN.LIZ;
        } else {
            str3 = "other";
        }
        long jLJIJ = LJIJ();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "enter_room_type", str3);
        BaseMonitor.LJIILIIL(jSONObject, "room_id", j);
        BaseMonitor.LJIIL(jSONObject, "is_auto_enter", i);
        LJIIZILJ(str, str2, jSONObject);
        InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
        if (interfaceC919900Zw9LJII != null) {
            interfaceC919900Zw9LJII.xi(2, jLJIJ, jSONObject);
        } else {
            C936910aNa.LJIIJ("ttlive_audience_enter_room_all", 2, jLJIJ, jSONObject);
        }
        C299220BhN c299220BhNLIZIZ = C299220BhN.LIZIZ();
        String str4 = TTLiveALogTag.Room.info;
        c299220BhNLIZIZ.getClass();
        C299220BhN.LIZLLL(2, str4, "ttlive_audience_enter_room", jSONObject);
    }

    public final void LJIJJLI(String str, long j, String str2, String str3, int i, int i2, String str4, String str5) {
        LJIJJ(i, str, j, str2, str3, str4, str5, null, null, i2);
    }

    public final void LJJI(String str, long j, String str2, String str3, int i, int i2, String str4, String str5) {
        int i3 = this.LJFF;
        if (i3 == 1) {
            return;
        }
        if (i3 == 2) {
            LJIJJLI(str, j, str2, str3, i, i2, str4, str5);
            RxBus rxBusLIZJ = RxBus.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code: ");
            sb.append(i);
            sb.append(", msg: ");
            sb.append(str);
            rxBusLIZJ.LIZ(new ApmTraceEvent("enter_error", StringBuilderCache.release(sb)));
            return;
        }
        if (this.LJI == null) {
            this.LJI = new C919890Zw8(i, str, j, str2, str3);
        }
    }

    public final void LJIJJ(int i, String str, long j, String str2, String str3, String str4, String str5, RoomError roomError, EnterRoomErrorResult enterRoomErrorResult, int i2) {
        String str6;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        C273120AgN c273120AgN = this.LIZ;
        if (c273120AgN != null) {
            str6 = c273120AgN.LIZ;
        } else {
            str6 = "other";
        }
        LJIJ();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "enter_room_type", str6);
        BaseMonitor.LJIILJJIL(jSONObject, "room_type", str2);
        if (enterRoomErrorResult != null && enterRoomErrorResult.getLogId() != null && (enterRoomErrorResult.getLogId().contains("JsonSyntaxException") || enterRoomErrorResult.getLogId().contains("JsonIOException"))) {
            i = 107;
        }
        BaseMonitor.LJIIL(jSONObject, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str);
        BaseMonitor.LJIILIIL(jSONObject, "room_id", j);
        BaseMonitor.LJIILJJIL(jSONObject, "pull_url", str3);
        BaseMonitor.LJIIL(jSONObject, "is_auto_enter", i2);
        LJIIZILJ(str4, str5, jSONObject);
        LJJ(roomError, enterRoomErrorResult, jSONObject);
        InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
        if (interfaceC919900Zw9LJII != null) {
            interfaceC919900Zw9LJII.wi(jSONObject);
        } else {
            C936910aNa.LJIIJJI("ttlive_audience_enter_room_all", 1, null, jSONObject);
        }
        C299220BhN c299220BhNLIZIZ = C299220BhN.LIZIZ();
        String str7 = TTLiveALogTag.Room.info;
        c299220BhNLIZIZ.getClass();
        C299220BhN.LIZLLL(1, str7, "ttlive_audience_enter_room", jSONObject);
    }
}
