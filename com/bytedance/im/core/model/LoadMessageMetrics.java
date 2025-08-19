package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LoadMessageMetrics extends SdkNetworkMetrics {
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;
    public long LJIIJ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public boolean LJIILIIL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long j = this.LIZ;
        if (j > 0) {
            long j2 = this.LIZIZ;
            if (j2 > 0 && j2 > j) {
                jSONObject.put("sdk_network_request_send_check_handle_duration", j2 - j);
            }
        }
        long j3 = this.LIZIZ;
        if (j3 > 0) {
            long j4 = this.LIZJ;
            if (j4 > 0 && j4 > j3) {
                jSONObject.put("sdk_network_request_before_send_duration", j4 - j3);
            }
        }
        long j5 = this.LIZJ;
        if (j5 > 0) {
            long j6 = this.LIZLLL;
            if (j6 > 0 && j6 > j5) {
                jSONObject.put("sdk_network_duration", j6 - j5);
            }
        }
        long j7 = this.LIZLLL;
        if (j7 > 0) {
            long j8 = this.LJ;
            if (j8 > 0 && j8 > j7) {
                jSONObject.put("sdk_network_request_received_handle_msg_duration", j8 - j7);
            }
        }
        long j9 = this.LJ;
        if (j9 > 0) {
            long j10 = this.LJFF;
            if (j10 > 0 && j10 > j9) {
                jSONObject.put("sdk_network_request_received_before_handle_rsp", j10 - j9);
            }
        }
        long j11 = this.LJFF;
        if (j11 > 0) {
            long j12 = this.LJI;
            if (j12 > 0 && j12 > j11) {
                jSONObject.put("sdk_network_request_received_check_handler_thread_duration", j12 - j11);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_success_");
        sb.append("load_message");
        jSONObject.put(StringBuilderCache.release(sb), this.LJII);
        long j13 = this.LJIIIIZZ;
        if (j13 > 0) {
            long j14 = this.LJIIIZ;
            if (j14 > 0 && j14 > j13) {
                jSONObject.put("sdk_request_check_thread_duration", j14 - j13);
            }
        }
        long j15 = this.LJIIJJI;
        if (j15 > 0) {
            long j16 = this.LJIIJ;
            if (j16 > 0 && j16 > j15) {
                jSONObject.put("sdk_handle_response_duration", j16 - j15);
            }
        }
        long j17 = this.LJIIL;
        if (j17 > 0) {
            long j18 = this.LJIIJ;
            if (j18 > 0 && j17 > j18) {
                jSONObject.put("sdk_notify_callback_check_thread_duration", j17 - j18);
            }
        }
        jSONObject.put("is_from_preload", this.LJIILIIL);
        return jSONObject;
    }
}
