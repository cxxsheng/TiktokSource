package com.tt.miniapphost.ad.video;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapphost.ad.util.AdMonitorHelper;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.JsonBuilder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class MiniAppVideoListener implements ExcitingVideoListener {
    public int completeCount;
    public int duration;
    public int effectTime;
    public boolean isFirstPlayAd = true;
    public final MiniAppAdModel mAdModel;
    public BdpAppContext mAppContext;
    public int playCount;
    public int playTime;

    public BdpAppContext getAppContext() {
        return this.mAppContext;
    }

    public int getCompleteCount() {
        return this.completeCount;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getEffectTime() {
        return this.effectTime;
    }

    public int getPlayCount() {
        return this.playCount;
    }

    public int getPlayTime() {
        return this.playTime;
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public void onSuccess() {
        BdpLogger.d("G_Ad.Video.Listener", "onVideoAdStateChange: loaded");
        this.mAdModel.onAdStateChanged("loaded", new JSONObject());
        BdpAppContext appContext = getAppContext();
        MiniAppAdModel miniAppAdModel = this.mAdModel;
        AdEventServiceImpl.videoAdRequestSuccess(false, appContext, miniAppAdModel.adUnitId, null, miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
        AdMonitorHelper.monitorVideoStatus(this.mAppContext, 0, false);
        getAdContextService().recordAdShowForRevisitGuide();
    }

    public MiniAppVideoListener(BdpAppContext bdpAppContext, MiniAppAdModel miniAppAdModel) {
        this.mAppContext = bdpAppContext;
        this.mAdModel = miniAppAdModel;
    }

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public void onError(int i, String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoAdStateChange: error, code = ");
        sb.append(i);
        sb.append(", msg = ");
        sb.append(str);
        BdpLogger.i("G_Ad.Video.Listener", StringBuilderCache.release(sb));
        AdResultModel adResultModelConvertError = TTAdUtils.convertError(i, str);
        BdpAppContext appContext = getAppContext();
        MiniAppAdModel miniAppAdModel = this.mAdModel;
        AdEventServiceImpl.videoAdRequestFail(false, appContext, miniAppAdModel.adUnitId, null, adResultModelConvertError.code, adResultModelConvertError.message, miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
        BdpAppContext bdpAppContext = this.mAppContext;
        if (!TTAdUtils.isNetworkAvailable()) {
            i = -2;
        }
        AdMonitorHelper.monitorVideoStatus(bdpAppContext, i, false);
        this.mAdModel.onAdError(adResultModelConvertError.code, adResultModelConvertError.message, adResultModelConvertError.errorCode, adResultModelConvertError.errType);
    }

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public void onComplete(int i, int i2, int i3) {
        int i4;
        boolean z;
        BdpLogger.d("G_Ad.Video.Listener", "onVideoAdStateChange: close");
        this.playTime = i;
        this.effectTime = i2;
        this.duration = i3;
        this.playCount++;
        if (this.isFirstPlayAd) {
            this.isFirstPlayAd = false;
        } else {
            getAdContextService().increaseVideoAdPlayCount();
        }
        if (i >= i2) {
            this.completeCount++;
        }
        if (!TTAdUtils.flavorIsDouyin() && !TTAdUtils.flavorIsTtLite()) {
            MiniAppAdModel miniAppAdModel = this.mAdModel;
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("count", Integer.valueOf(this.completeCount));
            miniAppAdModel.onAdStateChanged("close", jsonBuilder.build());
            BdpAppContext appContext = getAppContext();
            MiniAppAdModel miniAppAdModel2 = this.mAdModel;
            String str = miniAppAdModel2.adUnitId;
            String str2 = miniAppAdModel2.csjadUnitId;
            int i5 = this.playCount;
            int i6 = this.completeCount;
            boolean z2 = miniAppAdModel2.multiMode;
            int i7 = miniAppAdModel2.multitonRewardTimes;
            if (i6 > 0) {
                i4 = i6 - 1;
            } else {
                i4 = 0;
            }
            if (i5 > 1) {
                z = true;
            } else {
                z = false;
            }
            AdEventServiceImpl.videoAdExit(false, appContext, str, str2, i, i2, i3, i5, i6, z2, i7, i4, z);
            if (this.completeCount > 0) {
                getAdContextService().increaseVideoAdPlayFinishCount(this.completeCount);
            }
        }
    }
}
