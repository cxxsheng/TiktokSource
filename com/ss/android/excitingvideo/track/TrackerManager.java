package com.ss.android.excitingvideo.track;

import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.List;

/* loaded from: classes40.dex */
public class TrackerManager {
    public static void sendClick(BaseAd baseAd, List<String> list) {
        send(baseAd, list, "click");
    }

    public static void sendPlay(BaseAd baseAd, List<String> list) {
        send(baseAd, list, "play");
    }

    public static void sendPlayEffective(BaseAd baseAd, List<String> list) {
        send(baseAd, list, "play_valid");
    }

    public static void sendPlayOver(BaseAd baseAd, List<String> list) {
        send(baseAd, list, "play_over");
    }

    public static void sendShow(BaseAd baseAd, List<String> list) {
        send(baseAd, list, "show");
    }

    public static void send(BaseAd baseAd, List<String> list, String str) {
        if (baseAd != null && list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            IAdTrackerDepend iAdTrackerDepend = (IAdTrackerDepend) BDAServiceManager.getService(IAdTrackerDepend.class);
            if (iAdTrackerDepend != null) {
                AdTrackEventModel adTrackEventModel = new AdTrackEventModel(str, list, baseAd.getId(), baseAd.getLogExtra());
                RewardLogUtils.debug(adTrackEventModel.toString());
                iAdTrackerDepend.onC2SEvent(adTrackEventModel);
                return;
            }
            ExcitingSdkMonitorUtils.monitorSDKCallbackError("trackerListener is null", baseAd);
        }
    }
}
