package com.ss.cast.sink;

import com.byted.cast.common.Logger;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.CodecType;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.IMirrorListener;
import com.byted.cast.common.sink.Statistics;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper$initSink$mirrorListener$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ByteCastSinkImpl$11 implements IMirrorListener {
    public final /* synthetic */ IMirrorListener LIZ;

    public ByteCastSinkImpl$11(ByteCastSinkWrapper$initSink$mirrorListener$1 byteCastSinkWrapper$initSink$mirrorListener$1) {
        this.LIZ = byteCastSinkWrapper$initSink$mirrorListener$1;
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onInviteResult(boolean z) {
        this.LIZ.onInviteResult(z);
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onStatistics(Statistics statistics) {
        this.LIZ.onStatistics(statistics);
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onVolume(String str, int i) {
        this.LIZ.onVolume(str, i);
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onCast(int i, CastInfo castInfo) throws JSONException {
        this.LIZ.onCast(i, castInfo);
        if (castInfo != null) {
            if (castInfo.castType == 2 && castInfo.infoType == 100) {
                TeaEventTrack.getInstance().trackSinkReceiverCast(Boolean.FALSE, castInfo.protocol);
                TeaEventTrack.getInstance().trackSinkReceiverPlay(castInfo.protocol, "start");
            }
            if (castInfo.castType == 2 && castInfo.infoType == 108) {
                TeaEventTrack.getInstance().trackSinkReceiverPlay(castInfo.protocol, "success");
            }
        }
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onNotifyLatency(String str, Long l, HashMap<String, Long> map) {
        this.LIZ.onNotifyLatency(str, l, map);
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onSinkLatencyStat(int i, String str, String str2) {
        this.LIZ.onSinkStuckStat(i, str, str2);
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onError(String str, int i, String str2) throws JSONException {
        this.LIZ.onError(str, i, str2);
        TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str2, i) { // from class: com.ss.cast.sink.ByteCastSinkImpl$11.1
            public final /* synthetic */ int val$errCode;
            public final /* synthetic */ String val$errMsg;

            {
                this.val$errMsg = str2;
                this.val$errCode = i;
                put("state", "failure");
                put("err_msg", str2);
                put("err_code", String.valueOf(i));
            }
        });
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onSinkStuckStat(int i, String str, String str2) {
        this.LIZ.onSinkStuckStat(i, str, str2);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_LATENCY_TIME, new HashMap<String, String>(jSONObject) { // from class: com.ss.cast.sink.ByteCastSinkImpl$11.2
                public final /* synthetic */ JSONObject val$jsonObject;

                {
                    this.val$jsonObject = jSONObject;
                    put("cast_protocol", "ByteLink");
                    put("rtt", JSONObjectProtectorUtils.getString(jSONObject, "ping"));
                }
            });
            TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_MINUTE_CATON, new HashMap<String, String>(jSONObject) { // from class: com.ss.cast.sink.ByteCastSinkImpl$11.3
                public final /* synthetic */ JSONObject val$jsonObject;

                {
                    this.val$jsonObject = jSONObject;
                    put("cast_protocol", "ByteLink");
                    put("minute_caton", JSONObjectProtectorUtils.getString(jSONObject, "stuckVCountMinute"));
                }
            });
            TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_MINUTE_CATON_TIME, new HashMap<String, String>(jSONObject) { // from class: com.ss.cast.sink.ByteCastSinkImpl$11.4
                public final /* synthetic */ JSONObject val$jsonObject;

                {
                    this.val$jsonObject = jSONObject;
                    put("cast_protocol", "ByteLink");
                    put("minute_caton_time", JSONObjectProtectorUtils.getString(jSONObject, "stuckVTotalMinute"));
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.sin1.ByteCastSinkImpl$11", "onSinkStuckStat", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSinkStuckStat JSONException:");
            sb.append(e.getMessage());
            Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onVideoOutput(String str, CodecType.VCODEC_ID vcodec_id, byte[] bArr, int i, int i2, long j, int i3) {
        this.LIZ.onVideoOutput(str, vcodec_id, bArr, i, i2, j, i3);
    }

    @Override // com.byted.cast.common.sink.IMirrorListener
    public final void onAudioOutput(String str, CodecType.ACODEC_ID acodec_id, byte[] bArr, int i, int i2, int i3, int i4, long j) {
        this.LIZ.onAudioOutput(str, acodec_id, bArr, i, i2, i3, i4, j);
    }
}
