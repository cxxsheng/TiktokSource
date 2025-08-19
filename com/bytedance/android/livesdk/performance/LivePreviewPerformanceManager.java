package com.bytedance.android.livesdk.performance;

import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LivePreviewPerformanceManager implements IPreviewPerformanceManager {
    public final JSONObject performanceData = new JSONObject();
    public int mNetQuality = 0;
    public double mRealFps = 0.0d;
    public double mRenderFps = 0.0d;
    public long mStartTime = 0;
    public long mVideoStallDuration = 0;
    public String mResolution = null;
    public String mRoomType = null;
    public Room mRoom = null;
    public JSONObject mClientState = null;
    public IHostApp mHostApp = null;

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public void start() {
        this.mStartTime = System.currentTimeMillis();
    }

    private void reset() {
        this.mNetQuality = 0;
        this.mRealFps = 0.0d;
        this.mRenderFps = 0.0d;
        this.mStartTime = 0L;
        this.mVideoStallDuration = 0L;
        this.mResolution = null;
        this.mRoomType = null;
        this.mRoom = null;
        this.mClientState = null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public int getNetQuality() {
        Map<String, String> nQEParams;
        if (this.mHostApp == null) {
            this.mHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        }
        IHostApp iHostApp = this.mHostApp;
        if (iHostApp != null && (nQEParams = iHostApp.getNQEParams()) != null && nQEParams.get("net_effective_connection_type") != null) {
            this.mNetQuality = Integer.valueOf(nQEParams.get("net_effective_connection_type")).intValue();
        }
        return this.mNetQuality;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public String getRoomType() {
        if (this.mRoom != null) {
            if (Long.valueOf(r0.roomLayout).longValue() == 1) {
                this.mRoomType = LiveMode.MEDIA.name();
            } else {
                Room room = this.mRoom;
                if (room.isScreenshot) {
                    this.mRoomType = LiveMode.SCREEN_RECORD.name();
                } else if (room.isThirdParty) {
                    this.mRoomType = LiveMode.THIRD_PARTY.name();
                } else if (room.isLiveTypeAudio()) {
                    this.mRoomType = LiveMode.AUDIO.name();
                } else {
                    this.mRoomType = LiveMode.VIDEO.name();
                }
            }
        }
        return this.mRoomType;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public JSONObject stop() throws JSONException {
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.mStartTime);
        getNetQuality();
        getRoomType();
        JSONObject jSONObject = this.mClientState;
        if (jSONObject != null) {
            this.mRealFps = jSONObject.optDouble("push_client_fps:");
            this.mRenderFps = this.mClientState.optDouble("render_fps:");
            this.mResolution = this.mClientState.optString("resolution:");
        }
        if (lValueOf.longValue() != 0) {
            try {
                this.performanceData.put("video_render_stall_rate", Double.valueOf(this.mVideoStallDuration).doubleValue() / lValueOf.longValue());
                this.performanceData.put("net_quality", this.mNetQuality);
                this.performanceData.put("real_fps", this.mRealFps);
                this.performanceData.put("render_fps", this.mRenderFps);
                this.performanceData.put("resolution", this.mResolution);
                this.performanceData.put("room_type", this.mRoomType);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv526", "sto", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        reset();
        return this.performanceData;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public void setClientState(JSONObject jSONObject) {
        this.mClientState = jSONObject;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public void setRoomData(Room room) {
        this.mRoom = room;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager
    public void onVideoRenderStall(Long l) {
        this.mVideoStallDuration += l.longValue();
    }
}
