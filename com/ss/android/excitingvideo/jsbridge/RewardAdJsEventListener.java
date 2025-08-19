package com.ss.android.excitingvideo.jsbridge;

import X.C21433118nW;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.android.ad.rewarded.api.OnJsEventListener;
import com.bytedance.android.ad.rewarded.pitaya.RewardAdDayLevelFeatureUtils;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RewardAdJsEventListener implements OnJsEventListener {
    public final VideoCacheModel LIZ;
    public final IRewardOneMoreFragmentListener LIZIZ;

    public RewardAdJsEventListener(VideoCacheModel videoCacheModel, IRewardOneMoreFragmentListener iRewardOneMoreFragmentListener) {
        this.LIZ = videoCacheModel;
        this.LIZIZ = iRewardOneMoreFragmentListener;
    }

    @Override // com.bytedance.android.ad.rewarded.api.OnJsEventListener
    public void onEvent(String event, JSONObject jSONObject) {
        VideoAd videoAd;
        MonitorParams monitorParams;
        OnJsEventListener jsEventListener;
        C21433118nW rewardOnceMoreAdParams;
        CoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner;
        VideoAd videoAd2;
        MonitorParams monitorParams2;
        Intrinsics.checkNotNullParameter(event, "event");
        String strOptString = null;
        if (Intrinsics.areEqual(event, "next_reward_panel_show")) {
            VideoCacheModel videoCacheModel = this.LIZ;
            if (videoCacheModel != null && (videoAd2 = videoCacheModel.getVideoAd()) != null && (monitorParams2 = videoAd2.getMonitorParams()) != null) {
                monitorParams2.hasShowAgainPanel = 1;
            }
            IRewardOneMoreFragmentListener iRewardOneMoreFragmentListener = this.LIZIZ;
            if (iRewardOneMoreFragmentListener != null && (rewardOnceMoreAdParams = iRewardOneMoreFragmentListener.getRewardOnceMoreAdParams()) != null) {
                IRewardOneMoreFragmentListener iRewardOneMoreFragmentListener2 = this.LIZIZ;
                if (iRewardOneMoreFragmentListener2 == null || (lifecycleOwner = iRewardOneMoreFragmentListener2.getLifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                    lifecycleScope = GlobalScope.INSTANCE;
                }
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new RewardAdJsEventListener$onEvent$1$1(rewardOnceMoreAdParams, this, null), 3, null);
            }
            RewardAdDayLevelFeatureUtils.LIZ("WATCH_ONE_MORE_PANEL_TIMES", RewardAdDayLevelFeatureUtils.LIZIZ);
        } else if (Intrinsics.areEqual(event, "next_reward_panel_click")) {
            VideoCacheModel videoCacheModel2 = this.LIZ;
            if (videoCacheModel2 != null && (videoAd = videoCacheModel2.getVideoAd()) != null && (monitorParams = videoAd.getMonitorParams()) != null) {
                monitorParams.hasClickAgainPanel = 1;
            }
            if (jSONObject != null) {
                strOptString = jSONObject.optString("refer");
            }
            if (Intrinsics.areEqual(strOptString, "next")) {
                RewardAdDayLevelFeatureUtils.LIZ("CLICK_ONE_MORE_NEXT_TIMES", RewardAdDayLevelFeatureUtils.LIZIZ);
            }
        }
        VideoCacheModel videoCacheModel3 = this.LIZ;
        if (videoCacheModel3 != null && (jsEventListener = videoCacheModel3.getJsEventListener()) != null) {
            jsEventListener.onEvent(event, jSONObject);
        }
    }
}
