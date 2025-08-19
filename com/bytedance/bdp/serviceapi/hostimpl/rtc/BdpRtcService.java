package com.bytedance.bdp.serviceapi.hostimpl.rtc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface BdpRtcService extends IBdpService {

    public interface RtcVideoReleaseListener {
        void onRelease(String str);
    }

    IBdpRtcVideo createRtcVideo(Context context, String str, IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler, JSONObject jSONObject);

    boolean isFeatureSupport();

    void releaseRtcVideo();

    void setRtcNativeLibraryLoader(IBdpRtcNativeLibraryLoader iBdpRtcNativeLibraryLoader);

    void startRtcScreenCaptureService(Activity activity, Intent intent);

    void subscribeRtcVideoRelease(RtcVideoReleaseListener rtcVideoReleaseListener);
}
