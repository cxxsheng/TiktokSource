package com.tt.miniapphost.ad.video;

import X.C0JH0;
import X.C19BT;
import X.C19E0;
import X.C19E1;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.DialogInfo;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import com.ss.android.excitingvideo.model.reward.StandardRewardInfo;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import com.ss.android.excitingvideo.sdk.ExcitingVideoFragment;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListener;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.ad.callback.JumpAdCallback;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.window.utils.BdpLargeScreenConfig;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper;
import com.tt.miniapphost.ad.ctrl.AbsMiniAppAdService;
import com.tt.miniapphost.ad.ctrl.video.IVideoService;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;
import com.tt.miniapphost.ad.util.AdMonitorHelper;
import com.tt.miniapphost.ad.util.BdpAdOptUtil;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.JsonBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class VideoServiceImpl extends AbsMiniAppAdService implements IVideoService, IFragmentCloseListener {
    public static final HashSet<String> pangleActivitys = new HashSet<>();
    public int MIN_SHOW_INTERNAL;
    public int defaultScreenOrientation;
    public INextRewardListener iNextRewardListener;
    public IRewardCompleteListener iRewardCompleteListener;
    public boolean isAddPangleVideoActivityToRoot;
    public boolean isAddVideoFragmentToRoot;
    public final AtomicBoolean isCreated;
    public volatile boolean mIsAdLoaded;
    public volatile long mLastShowTimestamp;
    public volatile ExcitingVideoFragment mVideoFragment;
    public int minDuration;
    public boolean multiMode;
    public String multiRewardMsg;
    public List<String> multitonRewardMsg;
    public int multitonRewardTimes;
    public boolean progressTip;
    public int restoreScreenOrientation;
    public int rewardAgainTimes;

    /* loaded from: classes30.dex */
    public interface GetImageCallback {
        void onGet(Bitmap bitmap);
    }

    /* loaded from: classes30.dex */
    public interface ShowModalFailCallback {
        void onFail();
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapphost.ad.video.VideoServiceImpl.getVideoAdContainerId()");
    }

    public AdType getAdType() {
        return AdType.APP_EXCITING_VIDEO;
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentCloseListener
    public void closeFragment() {
        removeVideoFragmentFromRoot();
        this.mIsAdLoaded = false;
    }

    public FragmentActivity getFragmentActivity() {
        Activity activity = getActivity();
        if (activity instanceof FragmentActivity) {
            return (FragmentActivity) activity;
        }
        return null;
    }

    private int getVideoAdContainerId() {
        ViewGroup videoAdContainer = getVideoAdContainer();
        if (videoAdContainer == null) {
            return -1;
        }
        if (videoAdContainer.getId() == -1) {
            android_view_View_fork_by_sceneContext_setId(videoAdContainer, R.id.ns2);
        }
        return videoAdContainer.getId();
    }

    public boolean isPlayPangleVideoView() {
        if (this.isAddPangleVideoActivityToRoot && pangleActivitys.contains(ActivityUtil.getTopActivityName())) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public boolean isShowingVideoAd() {
        if ((!this.isAddVideoFragmentToRoot || this.mVideoFragment == null) && !isPlayPangleVideoView()) {
            return false;
        }
        return true;
    }

    private void requestScreenOrientationPortrait() {
        if (getActivity() != null && !UIUtils.isScreenOriatationPortrait(getActivity())) {
            if (WindowAdapterUtil.isAdaptLargeScreenAndEnableOrientation(getActivity()) && BdpLargeScreenConfig.INSTANCE.getLargeScreenConfigAd()) {
                return;
            }
            this.restoreScreenOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(getActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(getActivity(), 1);
        }
    }

    private void restoreScreenOrientation() {
        if (getActivity() != null && this.restoreScreenOrientation != this.defaultScreenOrientation && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(getActivity()) != this.restoreScreenOrientation) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(getActivity(), this.restoreScreenOrientation);
            this.restoreScreenOrientation = this.defaultScreenOrientation;
        }
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public boolean onBackPressed() {
        if (((RewardVideoAdSidebarRevisitService) getAppContext().getService(RewardVideoAdSidebarRevisitService.class)).onBackPressed()) {
            return true;
        }
        if (this.isAddVideoFragmentToRoot && this.mVideoFragment != null) {
            this.mVideoFragment.onBackPressed();
            return true;
        }
        return false;
    }

    private void removeVideoFragmentFromRoot() {
        if (getFragmentActivity() == null) {
            return;
        }
        if (this.mVideoFragment != null) {
            FragmentManager fragmentManager = this.mVideoFragment.getFragmentManager();
            if (fragmentManager != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(this.mVideoFragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            this.mVideoFragment = null;
            this.isAddVideoFragmentToRoot = false;
            this.mCallback.onCloseVideoAd();
            ((AudioCrossServiceImpl) getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("video-ad", 0, AudioStatus.AudioStatusState.PAUSE);
            this.mMiniAppAdManager.updateInterstitialAdTime();
        }
        restoreScreenOrientation();
    }

    private int getExcitingRitByAppId(String str) {
        if (Objects.equals(str, "8663")) {
            return 64009;
        }
        if (Objects.equals(str, "615883")) {
            return 91037;
        }
        return 0;
    }

    public void requestVideoAdData(final MiniAppAdModel miniAppAdModel) {
        AdEventServiceImpl.videoAdRequest(false, getAppContext(), miniAppAdModel.adUnitId, null, miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
        miniAppAdModel.multiMode = this.multiMode;
        miniAppAdModel.multitonRewardMsg = this.multitonRewardMsg;
        miniAppAdModel.multitonRewardTimes = this.multitonRewardTimes;
        miniAppAdModel.progressTip = this.progressTip;
        miniAppAdModel.minDuration = this.minDuration;
        ExcitingAdParamsModel excitingAdParamsModelMakeExcitingAdParamsModel = makeExcitingAdParamsModel(miniAppAdModel);
        final MiniAppVideoListener miniAppVideoListener = new MiniAppVideoListener(getAppContext(), miniAppAdModel) { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.6
            @Override // com.tt.miniapphost.ad.video.MiniAppVideoListener, com.ss.android.excitingvideo.ExcitingVideoListener
            public void onSuccess() {
                VideoServiceImpl.this.mIsAdLoaded = true;
                super.onSuccess();
            }

            @Override // com.tt.miniapphost.ad.video.MiniAppVideoListener, com.ss.android.excitingvideo.ExcitingVideoListener
            public void onError(int i, String str) throws JSONException {
                VideoServiceImpl.this.mIsAdLoaded = false;
                super.onError(i, str);
            }
        };
        this.iNextRewardListener = new INextRewardListener() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.7
            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
            public INextRewardListener.IRequestNextInspireCallback getNextInspireCallback(INextRewardListener.RequestParams requestParams) {
                return new INextRewardListener.IRequestNextInspireCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.7.1
                    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
                    public void onError(int i, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestNextRewardInfo no reward multiMode:");
                        sb.append(miniAppAdModel.multiMode);
                        sb.append(" multitonRewardTimes:");
                        sb.append(miniAppAdModel.multitonRewardTimes);
                        BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb));
                    }
                };
            }

            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
            public void requestNextRewardInfo(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback iRewardInfoCallback) {
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                if (miniAppAdModel2.multiMode && miniAppAdModel2.multitonRewardTimes > 0) {
                    int rewardedTimes = requestParams.getRewardedTimes();
                    if (rewardedTimes < 0) {
                        rewardedTimes = 0;
                    }
                    if (rewardedTimes >= miniAppAdModel.multitonRewardTimes) {
                        iRewardInfoCallback.onError(GeckoXAdapter.INVALID_BUCKET_ID, "no reward");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestNextRewardInfo reward has done hasRewardTimes:");
                        sb.append(rewardedTimes);
                        sb.append(" multitonRewardTimes:");
                        sb.append(VideoServiceImpl.this.multitonRewardTimes);
                        BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb));
                        return;
                    }
                    if (VideoServiceImpl.this.progressTip) {
                        nextRewardInfoWithProgressTips(requestParams, iRewardInfoCallback, rewardedTimes);
                        return;
                    } else {
                        nextRewardInfoNormal(requestParams, iRewardInfoCallback, rewardedTimes);
                        return;
                    }
                }
                iRewardInfoCallback.onError(GeckoXAdapter.INVALID_BUCKET_ID, "no reward");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestNextRewardInfo no reward multiMode:");
                sb2.append(miniAppAdModel.multiMode);
                sb2.append(" multitonRewardTimes:");
                sb2.append(miniAppAdModel.multitonRewardTimes);
                BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb2));
            }

            public void nextRewardInfoNormal(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback iRewardInfoCallback, int i) {
                String str;
                INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
                resultParams.setRewardedTimes(i);
                if (!miniAppAdModel.multitonRewardMsg.isEmpty()) {
                    if (i >= miniAppAdModel.multitonRewardMsg.size()) {
                        i = miniAppAdModel.multitonRewardMsg.size() - 1;
                    }
                    str = miniAppAdModel.multitonRewardMsg.get(i);
                } else {
                    str = "更多奖励";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("再看1个");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                resultParams.setTitle(strRelease);
                resultParams.setHasNextReward(true);
                StandardRewardInfo standardRewardInfo = new StandardRewardInfo();
                standardRewardInfo.setModalTitleTemplate("是否继续观看视频，再得额外奖励");
                standardRewardInfo.setModalConfirmButton(strRelease);
                StandardNextRewardPanelInfo standardNextRewardPanelInfo = new StandardNextRewardPanelInfo();
                standardNextRewardPanelInfo.setModalTitleTemplate(strRelease);
                resultParams.setExtraRewardInfo(GsonUtilKt.toJsonString(standardRewardInfo));
                resultParams.setStandardNextRewardPanelInfo(standardNextRewardPanelInfo);
                iRewardInfoCallback.onSuccess(resultParams);
            }

            public void nextRewardInfoWithProgressTips(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback iRewardInfoCallback, int i) {
                String str;
                int size;
                INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
                resultParams.setRewardedTimes(i);
                if (!miniAppAdModel.multitonRewardMsg.isEmpty()) {
                    if (i >= miniAppAdModel.multitonRewardMsg.size()) {
                        size = miniAppAdModel.multitonRewardMsg.size() - 1;
                    } else {
                        size = i;
                    }
                    str = miniAppAdModel.multitonRewardMsg.get(size);
                } else {
                    str = "更多奖励";
                }
                int i2 = miniAppAdModel.multitonRewardTimes - i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("再看");
                sb.append(i2);
                sb.append("个");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                resultParams.setTitle(strRelease);
                resultParams.setHasNextReward(true);
                StandardRewardInfo standardRewardInfo = new StandardRewardInfo();
                standardRewardInfo.setModalTitleTemplate("是否继续观看视频，再得额外奖励");
                standardRewardInfo.setModalConfirmButton(strRelease);
                StandardNextRewardPanelInfo standardNextRewardPanelInfo = new StandardNextRewardPanelInfo();
                standardNextRewardPanelInfo.setModalTitleTemplate(strRelease);
                resultParams.setExtraRewardInfo(GsonUtilKt.toJsonString(standardRewardInfo));
                resultParams.setStandardNextRewardPanelInfo(standardNextRewardPanelInfo);
                iRewardInfoCallback.onSuccess(resultParams);
            }
        };
        this.iRewardCompleteListener = new IRewardCompleteListener() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.8
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public void onClose() {
                super.onClose();
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public void onDestroy() {
                int i;
                super.onDestroy();
                int completeCount = miniAppVideoListener.getCompleteCount();
                if (completeCount > 0) {
                    VideoServiceImpl.this.getAdContextService().increaseVideoAdPlayFinishCount(completeCount);
                }
                int playCount = miniAppVideoListener.getPlayCount();
                BdpAppContext appContext = VideoServiceImpl.this.getAppContext();
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                String str = miniAppAdModel2.adUnitId;
                String str2 = miniAppAdModel2.csjadUnitId;
                int playTime = miniAppVideoListener.getPlayTime();
                int effectTime = miniAppVideoListener.getEffectTime();
                int duration = miniAppVideoListener.getDuration();
                int playCount2 = miniAppVideoListener.getPlayCount();
                int completeCount2 = miniAppVideoListener.getCompleteCount();
                MiniAppAdModel miniAppAdModel3 = miniAppAdModel;
                boolean z = miniAppAdModel3.multiMode;
                int i2 = miniAppAdModel3.multitonRewardTimes;
                boolean z2 = true;
                if (completeCount > 0) {
                    i = completeCount - 1;
                } else {
                    i = 0;
                }
                if (playCount <= 1) {
                    z2 = false;
                }
                AdEventServiceImpl.videoAdExit(false, appContext, str, str2, playTime, effectTime, duration, playCount2, completeCount2, z, i2, i, z2);
                MiniAppAdModel miniAppAdModel4 = miniAppAdModel;
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("mode", "ad");
                jsonBuilder.put("count", Integer.valueOf(miniAppVideoListener.getCompleteCount()));
                miniAppAdModel4.onAdStateChanged("close", jsonBuilder.build());
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams rewardCompleteParams) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRewardComplete  watchTime: ");
                sb.append(rewardCompleteParams.getWatchTime());
                sb.append(" inspireTime: ");
                sb.append(rewardCompleteParams.getInspireTime());
                BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb));
            }
        };
        ExcitingVideoAd.requestExcitingVideo(excitingAdParamsModelMakeExcitingAdParamsModel, miniAppVideoListener);
    }

    private ExcitingAdParamsModel makeExcitingAdParamsModel(MiniAppAdModel miniAppAdModel) {
        String str;
        String str2 = miniAppAdModel.adUnitId;
        IAppInfo appInfo = getAppContext().getAppInfo();
        String groupId = getAdContextService().getGroupId();
        String ttId = appInfo.getTtId();
        String appId = appInfo.getAppId();
        Map<String, Object> mpParamsDataMap = getAdContextService().getMpParamsDataMap(str2);
        if (miniAppAdModel.multitonRewardMsg.isEmpty()) {
            str = "";
        } else {
            str = miniAppAdModel.multitonRewardMsg.get(0);
        }
        mpParamsDataMap.put("reward_again_times", Integer.valueOf(miniAppAdModel.multitonRewardTimes));
        mpParamsDataMap.put("reward_title", str);
        mpParamsDataMap.put(Constants.APP_ID, appId);
        int i = miniAppAdModel.minDuration;
        if (i != 0) {
            mpParamsDataMap.put("min_duration", Integer.valueOf(i));
        }
        JSONObject jSONObject = miniAppAdModel.extra;
        if (jSONObject != null) {
            mpParamsDataMap.put("novel_id", jSONObject.optString("novel_id", ""));
            mpParamsDataMap.put("novel_name", miniAppAdModel.extra.optString("novel_name", ""));
            mpParamsDataMap.put("chapter_id", miniAppAdModel.extra.optString("chapter_id", ""));
            mpParamsDataMap.put("chapter_name", miniAppAdModel.extra.optString("chapter_name", ""));
            mpParamsDataMap.put("now_chapter_num", miniAppAdModel.extra.optString("now_chapter_num", ""));
            mpParamsDataMap.put("total_chapter_num", miniAppAdModel.extra.optString("total_chapter_num", ""));
            mpParamsDataMap.put("lock_chapter_num", miniAppAdModel.extra.optString("lock_chapter_num", ""));
            mpParamsDataMap.put("entrance_type", miniAppAdModel.extra.optString("entrance_type", ""));
        }
        String appId2 = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        C19BT c19bt = new C19BT();
        c19bt.LIZ.setGroupId(groupId);
        c19bt.LIZ.setCreatorId(ttId);
        c19bt.LIZ.setMpParamsDataMap(mpParamsDataMap);
        c19bt.LIZ.setEnableRewardOneMore(miniAppAdModel.multiMode);
        c19bt.LIZ.setAdFrom(getAdFrom());
        c19bt.LIZ.setRitIdentity(getExcitingRitByAppId(appId2));
        return c19bt.LIZ.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void checkMultiMode(com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel r11) {
        /*
            r10 = this;
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            android.app.Application r2 = r0.getApplicationContext()
            r6 = 2
            java.lang.Enum[] r1 = new java.lang.Enum[r6]
            com.tt.miniapp.settings.keys.Settings r3 = com.tt.miniapp.settings.keys.Settings.BDP_ADVERTISEMENT_MORE_REWARD
            r5 = 0
            r1[r5] = r3
            com.tt.miniapp.settings.keys.Settings$BdpAdvertisementMoreReward r0 = com.tt.miniapp.settings.keys.Settings.BdpAdvertisementMoreReward.ENABLE_LIST
            r4 = 1
            r1[r4] = r0
            java.util.List r8 = com.tt.miniapp.settings.data.SettingsDAO.getListString(r2, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            android.app.Application r2 = r0.getApplicationContext()
            java.lang.Enum[] r1 = new java.lang.Enum[r6]
            r1[r5] = r3
            com.tt.miniapp.settings.keys.Settings$BdpAdvertisementMoreReward r0 = com.tt.miniapp.settings.keys.Settings.BdpAdvertisementMoreReward.ENABLE_MULTITON
            r1[r4] = r0
            int r7 = com.tt.miniapp.settings.data.SettingsDAO.getInt(r2, r5, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            android.app.Application r2 = r0.getApplicationContext()
            java.lang.Enum[] r1 = new java.lang.Enum[r6]
            r1[r5] = r3
            com.tt.miniapp.settings.keys.Settings$BdpAdvertisementMoreReward r0 = com.tt.miniapp.settings.keys.Settings.BdpAdvertisementMoreReward.AB_TEST
            r1[r4] = r0
            int r9 = com.tt.miniapp.settings.data.SettingsDAO.getInt(r2, r5, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            android.app.Application r2 = r0.getApplicationContext()
            java.lang.Enum[] r1 = new java.lang.Enum[r6]
            r1[r5] = r3
            com.tt.miniapp.settings.keys.Settings$BdpAdvertisementMoreReward r0 = com.tt.miniapp.settings.keys.Settings.BdpAdvertisementMoreReward.INNER_APP_SPECIAL
            r1[r4] = r0
            int r3 = com.tt.miniapp.settings.data.SettingsDAO.getInt(r2, r5, r1)
            java.lang.String r0 = "bdp_advertisement_more_reward"
            org.json.JSONObject r1 = com.tt.miniapp.settings.util.SettingsUtil.getHostJson(r0)
            if (r1 == 0) goto La1
            java.lang.String r0 = "enableMultiton"
            int r2 = r1.optInt(r0, r5)
        L63:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = r8.contains(r0)
            if (r0 != 0) goto L9f
            if (r7 == r4) goto L9f
            r1 = 0
            if (r3 <= 0) goto L8f
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            boolean r0 = r0.isInnerApp()
            if (r0 == 0) goto L8f
            if (r3 == r4) goto L9d
            if (r3 == r6) goto L9b
            r0 = 3
            if (r3 == r0) goto L9d
        L8f:
            if (r9 == 0) goto L94
            if (r2 == r4) goto L94
            r4 = 0
        L94:
            if (r1 == 0) goto L98
            if (r4 != 0) goto L9a
        L98:
            r11.multiMode = r5
        L9a:
            return
        L9b:
            r1 = 0
            goto L8f
        L9d:
            r1 = 1
            goto L8f
        L9f:
            r1 = 1
            goto L8f
        La1:
            r2 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.video.VideoServiceImpl.checkMultiMode(com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel):void");
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public void createVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (getFragmentActivity() == null) {
            adCallback.onNotSupported("getFragmentActivity() == null");
        } else {
            doCreateVideoAd(miniAppAdModel, adCallback);
        }
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public void operateVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (getFragmentActivity() == null) {
            adCallback.onNotSupported("getFragmentActivity() == null");
        } else {
            doOperateVideoAd(miniAppAdModel, adCallback);
        }
    }

    public void showModalIfNeed(final BdpShowModalCallback bdpShowModalCallback, final ShowModalFailCallback showModalFailCallback) {
        JumpAdImageHelper.INSTANCE.getAJumpAdImage(getAppContext(), new GetImageCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.5
            @Override // com.tt.miniapphost.ad.video.VideoServiceImpl.GetImageCallback
            public void onGet(Bitmap bitmap) {
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setTitle("使用免广告券跳过广告");
                builder.setTitleSize(17);
                builder.setTitleBold(true);
                builder.showCancel(true);
                builder.cancelable(false);
                builder.setIsFromSDK(true);
                builder.setCancelText("下次再用");
                builder.setCancelColor("#161823BF");
                builder.setConfirmText("使用");
                builder.setConfirmColor("#161823");
                builder.setConfirmBold(true);
                builder.setEditable(false);
                builder.setImageBitmap(bitmap);
                if (((BasicUiService) VideoServiceImpl.this.getAppContext().getService(BasicUiService.class)).showModal(builder.build(), bdpShowModalCallback).isSuccess()) {
                    AdEventServiceImpl.mpSkipAdPushShow(VideoServiceImpl.this.getAppContext());
                } else {
                    showModalFailCallback.onFail();
                }
            }
        });
    }

    public void doOperatePangleVideoView(final MiniAppAdModel miniAppAdModel, final AdCallback adCallback) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.mLastShowTimestamp) < this.MIN_SHOW_INTERNAL * 1000) {
            miniAppAdModel.onAdError(1003, "invoke is too frequently", 3, "D");
            adCallback.onFailure(1003, "invoke is too frequently", 3, "D");
        } else {
            this.mLastShowTimestamp = jCurrentTimeMillis;
            final BdpAppContext appContext = getAppContext();
            MicroAppPangleHelper.Companion.createVideoView(appContext, miniAppAdModel, adCallback, new TTAdNative.RewardVideoAdListener() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.4
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) throws JSONException {
                    BdpLogger.d("G_Ad.Video.Impl", "onRewardVideoAdLoad");
                    if (tTRewardVideoAd == null) {
                        VideoServiceImpl.this.mLastShowTimestamp = 0L;
                        AdResultModel adResultModelConvertCSJError = TTAdUtils.convertCSJError(-1, "ad load success but ttRewardVideoAd is null");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doOperatePangleVideoView onError, code:-1,message:");
                        sb.append("ad load success but ttRewardVideoAd is null");
                        BdpLogger.e("G_Ad.Video.Impl", StringBuilderCache.release(sb));
                        miniAppAdModel.onAdError(adResultModelConvertCSJError.code, adResultModelConvertCSJError.message, adResultModelConvertCSJError.errorCode, adResultModelConvertCSJError.errType);
                        adCallback.onFailure(adResultModelConvertCSJError.code, adResultModelConvertCSJError.message, adResultModelConvertCSJError.errorCode, adResultModelConvertCSJError.errType);
                        BdpAppContext bdpAppContext = appContext;
                        MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                        AdEventServiceImpl.videoAdRequestFail(true, bdpAppContext, miniAppAdModel2.adUnitId, miniAppAdModel2.csjadUnitId, 1003, "ad load success but ttRewardVideoAd is null", miniAppAdModel2.multiMode, miniAppAdModel2.multitonRewardTimes);
                        return;
                    }
                    BdpLogger.d("G_Ad.Video.Impl", "onVideoAdStateChange: loaded");
                    miniAppAdModel.onAdStateChanged("loaded", new JSONObject());
                    BdpAppContext bdpAppContext2 = appContext;
                    MiniAppAdModel miniAppAdModel3 = miniAppAdModel;
                    AdEventServiceImpl.videoAdRequestSuccess(true, bdpAppContext2, miniAppAdModel3.adUnitId, miniAppAdModel3.csjadUnitId, miniAppAdModel3.multiMode, miniAppAdModel3.multitonRewardTimes);
                    Activity currentActivity = appContext.getCurrentActivity();
                    if (!VideoServiceImpl.this.checkCanAddVideoFragmentToRoot(true, currentActivity, miniAppAdModel, adCallback)) {
                        VideoServiceImpl.this.mLastShowTimestamp = 0L;
                        return;
                    }
                    final int[] iArr = {0};
                    tTRewardVideoAd.setRewardAdInteractionListener(new TTRewardVideoAd.RewardAdInteractionListener() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.4.1
                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onAdVideoBarClick() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onRewardVerify(boolean z, int i, String str, int i2, String str2) {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onSkippedVideo() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onVideoComplete() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onVideoError() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onAdShow() {
                            ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
                            VideoServiceImpl.this.getAdContextService().increaseVideoAdPlayCount();
                            VideoServiceImpl videoServiceImpl = VideoServiceImpl.this;
                            videoServiceImpl.isAddPangleVideoActivityToRoot = true;
                            videoServiceImpl.mCallback.onShowVideoAd();
                            ((AudioCrossServiceImpl) appContext.getService(AudioCrossServiceImpl.class)).onAdStateChange("video-ad", 0, AudioStatus.AudioStatusState.PLAYING);
                            VideoServiceImpl.this.mMiniAppAdManager.updateInterstitialAdTime();
                            adCallback.onSuccess();
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onAdClose() {
                            VideoServiceImpl.this.mLastShowTimestamp = 0L;
                            VideoServiceImpl videoServiceImpl = VideoServiceImpl.this;
                            videoServiceImpl.isAddPangleVideoActivityToRoot = false;
                            videoServiceImpl.mCallback.onCloseVideoAd();
                            ((AudioCrossServiceImpl) appContext.getService(AudioCrossServiceImpl.class)).onAdStateChange("video-ad", 0, AudioStatus.AudioStatusState.PAUSE);
                            VideoServiceImpl.this.mMiniAppAdManager.updateInterstitialAdTime();
                            BdpAppContext appContext2 = VideoServiceImpl.this.getAppContext();
                            MiniAppAdModel miniAppAdModel4 = miniAppAdModel;
                            AdEventServiceImpl.videoAdExit(true, appContext2, miniAppAdModel4.adUnitId, miniAppAdModel4.csjadUnitId, -1, -1, -1, 1, iArr[0], false, 0, 0, false);
                            if (iArr[0] > 0) {
                                VideoServiceImpl.this.getAdContextService().increaseVideoAdPlayFinishCount(iArr[0]);
                            }
                            MiniAppAdModel miniAppAdModel5 = miniAppAdModel;
                            JsonBuilder jsonBuilder = new JsonBuilder();
                            jsonBuilder.put("mode", "ad");
                            jsonBuilder.put("count", Integer.valueOf(iArr[0]));
                            miniAppAdModel5.onAdStateChanged("close", jsonBuilder.build());
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                        public void onRewardArrived(boolean z, int i, Bundle bundle) {
                            if (z) {
                                int[] iArr2 = iArr;
                                iArr2[0] = iArr2[0] + 1;
                            }
                        }
                    });
                    if (!VideoServiceImpl.this.isPlayPangleVideoView()) {
                        tTRewardVideoAd.showRewardVideoAd(currentActivity);
                    } else {
                        miniAppAdModel.onAdError(1003, "There is an Video playing now", 3, "D");
                        adCallback.onFailure(1003, "There is an Video playing now", 3, "D");
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                public void onError(int i, String str) throws JSONException {
                    VideoServiceImpl.this.mLastShowTimestamp = 0L;
                    AdResultModel adResultModelConvertCSJError = TTAdUtils.convertCSJError(i, str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doOperatePangleVideoView onError, code:");
                    sb.append(i);
                    sb.append(",message:");
                    sb.append(str);
                    BdpLogger.e("G_Ad.Video.Impl", StringBuilderCache.release(sb));
                    miniAppAdModel.onAdError(adResultModelConvertCSJError.code, adResultModelConvertCSJError.message, adResultModelConvertCSJError.errorCode, adResultModelConvertCSJError.errType);
                    adCallback.onFailure(adResultModelConvertCSJError.code, adResultModelConvertCSJError.message, adResultModelConvertCSJError.errorCode, adResultModelConvertCSJError.errType);
                    BdpAppContext bdpAppContext = appContext;
                    MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                    AdEventServiceImpl.videoAdRequestFail(true, bdpAppContext, miniAppAdModel2.adUnitId, miniAppAdModel2.csjadUnitId, i, str, miniAppAdModel2.multiMode, miniAppAdModel2.multitonRewardTimes);
                }
            });
        }
    }

    public VideoServiceImpl(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        super(miniAppAdManagerImpl, callback);
        this.defaultScreenOrientation = -101;
        this.restoreScreenOrientation = -101;
        this.MIN_SHOW_INTERNAL = 6;
        this.isCreated = new AtomicBoolean(false);
        this.multiMode = false;
        this.multiRewardMsg = "";
        this.rewardAgainTimes = 0;
        this.multitonRewardMsg = new ArrayList();
        this.multitonRewardTimes = 0;
        this.progressTip = false;
        this.minDuration = 0;
        HashSet<String> hashSet = pangleActivitys;
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Activity_T");
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Portrait_Activity");
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Activity");
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Landscape_Activity");
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_SingleTask_Activity_T");
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_Activity");
        hashSet.add("com.bytedance.sdk.openadsdk.stub.activity.Stub_SingleTask_Activity");
    }

    private void doCreateVideoAd(final MiniAppAdModel miniAppAdModel, AdCallback adCallback) throws JSONException, InterruptedException {
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(miniAppAdModel.adUnitId, getAdType());
        if (!adResultModelCheckAdUnitId.isValid) {
            miniAppAdModel.onAdError(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            return;
        }
        checkMultiMode(miniAppAdModel);
        this.multiMode = miniAppAdModel.multiMode;
        this.multitonRewardMsg = miniAppAdModel.multitonRewardMsg;
        this.multitonRewardTimes = miniAppAdModel.multitonRewardTimes;
        this.progressTip = miniAppAdModel.progressTip;
        this.minDuration = miniAppAdModel.minDuration;
        BdpLogger.d("G_Ad.Video.Impl", "createVideoAd", "adUnitId", miniAppAdModel.adUnitId);
        adCallback.onSuccess();
        if (!VideoAdEarnCoinsBusiness.Companion.settingsEarnCoinsEnable(getAppContext().getAppInfo().getLaunchFrom())) {
            getAdContextService().canJumpAdV2(miniAppAdModel.adUnitId, new JumpAdCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.1
                @Override // com.tt.miniapp.ad.callback.JumpAdCallback
                public void canJump(boolean z) {
                    if (z) {
                        VideoServiceImpl.this.showModalIfNeed(new BdpShowModalCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.1.1
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onShow() {
                                BdpShowModalCallback.CC.$default$onShow(this);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public void onCancelClick() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                VideoServiceImpl.this.requestVideoAdData(miniAppAdModel);
                                AdEventServiceImpl.mpSkipAdPushClick(VideoServiceImpl.this.getAppContext(), "abandon");
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public void onConfirmClick() {
                                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                                JsonBuilder jsonBuilder = new JsonBuilder();
                                jsonBuilder.put("count", 1);
                                jsonBuilder.put("mode", "ad");
                                miniAppAdModel2.onAdStateChanged("close", jsonBuilder.build());
                                AdEventServiceImpl.mpSkipAdPushClick(VideoServiceImpl.this.getAppContext(), "use");
                                VideoServiceImpl.this.getAdContextService().jumpAdV2(miniAppAdModel.adUnitId);
                            }
                        }, new ShowModalFailCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.1.2
                            @Override // com.tt.miniapphost.ad.video.VideoServiceImpl.ShowModalFailCallback
                            public void onFail() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                VideoServiceImpl.this.requestVideoAdData(miniAppAdModel);
                            }
                        });
                    } else {
                        VideoServiceImpl.this.requestVideoAdData(miniAppAdModel);
                    }
                }
            });
        } else {
            requestVideoAdData(miniAppAdModel);
        }
    }

    private void doOperateVideoAd(final MiniAppAdModel miniAppAdModel, final AdCallback adCallback) throws JSONException, InterruptedException {
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(miniAppAdModel.adUnitId, getAdType());
        if (!adResultModelCheckAdUnitId.isValid) {
            miniAppAdModel.onAdError(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            return;
        }
        BdpLogger.d("G_Ad.Video.Impl", "operateVideoAd", "adUnitId", miniAppAdModel.adUnitId, "type", miniAppAdModel.type);
        if (TextUtils.equals(miniAppAdModel.type, TrackLoadSettingsAtom.TYPE)) {
            if (!this.isAddVideoFragmentToRoot && !isPlayPangleVideoView()) {
                if (!VideoAdEarnCoinsBusiness.Companion.settingsEarnCoinsEnable(getAppContext().getAppInfo().getLaunchFrom())) {
                    getAdContextService().canJumpAdV2(miniAppAdModel.adUnitId, new JumpAdCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.2
                        @Override // com.tt.miniapp.ad.callback.JumpAdCallback
                        public void canJump(boolean z) {
                            if (z) {
                                VideoServiceImpl.this.showModalIfNeed(new BdpShowModalCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.2.1
                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public final /* synthetic */ void onShow() {
                                        BdpShowModalCallback.CC.$default$onShow(this);
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public void onCancelClick() {
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        VideoServiceImpl.this.requestVideoAdData(miniAppAdModel);
                                        adCallback.onSuccess();
                                        AdEventServiceImpl.mpSkipAdPushClick(VideoServiceImpl.this.getAppContext(), "abandon");
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public void onConfirmClick() {
                                        MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                                        JsonBuilder jsonBuilder = new JsonBuilder();
                                        jsonBuilder.put("count", 1);
                                        jsonBuilder.put("mode", "ad");
                                        miniAppAdModel2.onAdStateChanged("close", jsonBuilder.build());
                                        adCallback.onSuccess();
                                        AdEventServiceImpl.mpSkipAdPushClick(VideoServiceImpl.this.getAppContext(), "use");
                                        VideoServiceImpl.this.getAdContextService().jumpAdV2(miniAppAdModel.adUnitId);
                                    }
                                }, new ShowModalFailCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.2.2
                                    @Override // com.tt.miniapphost.ad.video.VideoServiceImpl.ShowModalFailCallback
                                    public void onFail() {
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        VideoServiceImpl.this.requestVideoAdData(miniAppAdModel);
                                        adCallback.onSuccess();
                                    }
                                });
                            } else {
                                VideoServiceImpl.this.requestVideoAdData(miniAppAdModel);
                                adCallback.onSuccess();
                            }
                        }
                    });
                    return;
                } else {
                    requestVideoAdData(miniAppAdModel);
                    adCallback.onSuccess();
                    return;
                }
            }
            adCallback.onFailure(1003, "There is an Video playing now", 3, "D");
            return;
        }
        if (TextUtils.equals(miniAppAdModel.type, "show")) {
            if (!addVideoFragmentToRoot(miniAppAdModel, adCallback)) {
                return;
            }
            ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("mode", "ad");
            miniAppAdModel.onAdStateChanged("show", jsonBuilder.build());
            return;
        }
        if (TextUtils.equals(miniAppAdModel.type, "destroy")) {
            adCallback.onSuccess();
        } else {
            adCallback.onFailure(1001, "operate type is invalid", 9, "F");
        }
    }

    public void operatePangleVideoView(final MiniAppAdModel miniAppAdModel, final AdCallback adCallback) {
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(miniAppAdModel.adUnitId, getAdType());
        if (!adResultModelCheckAdUnitId.isValid) {
            miniAppAdModel.onAdError(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            return;
        }
        BdpLogger.d("G_Ad.Video.Impl", "operatePangleVideoView", "adUnitId", miniAppAdModel.adUnitId, "type", miniAppAdModel.type);
        if (!this.isAddVideoFragmentToRoot && !isPlayPangleVideoView()) {
            if (!VideoAdEarnCoinsBusiness.Companion.settingsEarnCoinsEnable(getAppContext().getAppInfo().getLaunchFrom())) {
                getAdContextService().canJumpAdV2(miniAppAdModel.adUnitId, new JumpAdCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.3
                    @Override // com.tt.miniapp.ad.callback.JumpAdCallback
                    public void canJump(boolean z) throws JSONException {
                        if (z) {
                            VideoServiceImpl.this.showModalIfNeed(new BdpShowModalCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.3.1
                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                public final /* synthetic */ void onConfirmClickWithContent(String str) {
                                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                public final /* synthetic */ void onShow() {
                                    BdpShowModalCallback.CC.$default$onShow(this);
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                public void onCancelClick() throws JSONException {
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    VideoServiceImpl.this.doOperatePangleVideoView(miniAppAdModel, adCallback);
                                    AdEventServiceImpl.mpSkipAdPushClick(VideoServiceImpl.this.getAppContext(), "abandon");
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                public void onConfirmClick() {
                                    MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                                    JsonBuilder jsonBuilder = new JsonBuilder();
                                    jsonBuilder.put("count", 1);
                                    jsonBuilder.put("mode", "ad");
                                    miniAppAdModel2.onAdStateChanged("close", jsonBuilder.build());
                                    adCallback.onSuccess();
                                    AdEventServiceImpl.mpSkipAdPushClick(VideoServiceImpl.this.getAppContext(), "use");
                                    VideoServiceImpl.this.getAdContextService().jumpAdV2(miniAppAdModel.adUnitId);
                                }
                            }, new ShowModalFailCallback() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.3.2
                                @Override // com.tt.miniapphost.ad.video.VideoServiceImpl.ShowModalFailCallback
                                public void onFail() throws JSONException {
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    VideoServiceImpl.this.doOperatePangleVideoView(miniAppAdModel, adCallback);
                                }
                            });
                        } else {
                            VideoServiceImpl.this.doOperatePangleVideoView(miniAppAdModel, adCallback);
                        }
                    }
                });
                return;
            } else {
                doOperatePangleVideoView(miniAppAdModel, adCallback);
                return;
            }
        }
        miniAppAdModel.onAdError(1003, "There is an Video playing now", 3, "D");
        adCallback.onFailure(1003, "There is an Video playing now", 3, "D");
    }

    private boolean addVideoFragmentToRoot(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        FragmentActivity fragmentActivity = getFragmentActivity();
        if (!checkCanAddVideoFragmentToRoot(false, fragmentActivity, miniAppAdModel, adCallback)) {
            return false;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        Boolean boolValueOf = Boolean.FALSE;
        if (fragmentActivity instanceof BaseContainerActivity) {
            boolValueOf = Boolean.valueOf(((BaseContainerActivity) fragmentActivity).isInHostStack());
        }
        C19E0 c19e0 = C0JH0.LIZ;
        String uniqueId = getAppContext().getUniqueId();
        int videoAdContainerId = getVideoAdContainerId();
        c19e0.getClass();
        C19E1 c19e1 = C19E0.LIZIZ;
        c19e1.LIZ = appId;
        c19e1.LIZIZ = uniqueId;
        c19e1.LIZLLL = videoAdContainerId;
        c19e1.LIZJ = boolValueOf;
        try {
            final Application application = TTAdUtils.getApplication();
            ExcitingVideoAd.setDialogInfoListener(new IDialogInfoListener() { // from class: com.tt.miniapphost.ad.video.VideoServiceImpl.9
                @Override // com.ss.android.excitingvideo.sdk.IDialogInfoListener
                public DialogInfo getCustomDialogInfo(int i, String str) {
                    DialogInfo.Builder builder = new DialogInfo.Builder();
                    if (!TextUtils.isEmpty(str)) {
                        builder.setTitle(str.replaceAll("%d", String.valueOf(i)));
                    } else {
                        builder.setTitle(application.getString(R.string.__res_0x7f115b3b, Integer.valueOf(i)));
                    }
                    builder.setBitmap(BitmapFactory.decodeResource(application.getResources(), R.drawable.__res_0x7f08461b));
                    return builder.build();
                }
            });
            if (BdpAdOptUtil.INSTANCE.isVideoAdBackgroundOptEnable() && ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
                adCallback.onFailure(10501, "app in background", 94, "U");
                return false;
            }
            requestScreenOrientationPortrait();
            ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(makeExcitingAdParamsModel(miniAppAdModel), getFragmentActivity(), this.iNextRewardListener);
            excitingVideoConfig.setCloseVideoFragmentListener(this);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            this.mVideoFragment = ExcitingVideoAd.createRewardVideoAdFragment(excitingVideoConfig, this.iRewardCompleteListener);
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.replace(getVideoAdContainerId(), this.mVideoFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            getAdContextService().increaseVideoAdPlayCount();
            ExcitingVideoAd.onClickVideoEvent(fragmentActivity);
            this.isAddVideoFragmentToRoot = true;
            this.mCallback.onShowVideoAd();
            ((AudioCrossServiceImpl) getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("video-ad", 0, AudioStatus.AudioStatusState.PLAYING);
            this.mMiniAppAdManager.updateInterstitialAdTime();
            adCallback.onSuccess();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.vi.vid94", "avifrtroo", "java/lang/Exception", ProfileManager.VERSION);
            this.isAddVideoFragmentToRoot = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show fail");
            sb.append(e.getMessage());
            adCallback.onFailure(1003, StringBuilderCache.release(sb), null, 8, "F");
            BdpLogger.e("G_Ad.Video.Impl", "addVideoFragmentToRoot");
            AdMonitorHelper.monitorVideoStatus(this.mCallback.getAppContext(), -3, true);
            restoreScreenOrientation();
            AdEventServiceImpl.videoAdOperateFail(false, getAppContext(), miniAppAdModel.adUnitId, null, "show", 1, e.getMessage(), "F", miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
            return false;
        }
    }

    public boolean checkCanAddVideoFragmentToRoot(boolean z, Activity activity, MiniAppAdModel miniAppAdModel, AdCallback adCallback) throws JSONException {
        if (activity == null || (!z && !this.mIsAdLoaded)) {
            miniAppAdModel.onAdError(1003, "show fail, activity == null", 8, "F");
            adCallback.onFailure(1003, "show fail, activity == null", null, 8, "F");
            AdEventServiceImpl.videoAdOperateFail(z, getAppContext(), miniAppAdModel.adUnitId, miniAppAdModel.csjadUnitId, "show", 91, "activity == null", "F", miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
            return false;
        }
        if (isShowingVideoAd()) {
            miniAppAdModel.onAdError(1003, "Reward vodeo ad is playing, can't show now!", 8, "D");
            adCallback.onFailure(1003, "Reward vodeo ad is playing, can't show now!", null, 8, "D");
            AdEventServiceImpl.videoAdOperateFail(z, getAppContext(), miniAppAdModel.adUnitId, miniAppAdModel.csjadUnitId, "show", 5, "Reward vodeo ad is playing, can't show now!", "D", miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
            return false;
        }
        if (this.mMiniAppAdManager.isShowingInterstitialAd()) {
            miniAppAdModel.onAdError(1003, "Interstitial Ad is showing, can't show now!", 8, "D");
            adCallback.onFailure(1003, "Interstitial Ad is showing, can't show now!", null, 8, "D");
            AdEventServiceImpl.videoAdOperateFail(z, getAppContext(), miniAppAdModel.adUnitId, miniAppAdModel.csjadUnitId, "show", 5, "Interstitial Ad is showing, can't show now!", "D", miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
            return false;
        }
        if (((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
            miniAppAdModel.onAdError(1003, "app in background is not support show ad", 8, "D");
            adCallback.onFailure(1003, "app in background is not support show ad", null, 8, "D");
            AdEventServiceImpl.videoAdOperateFail(z, getAppContext(), miniAppAdModel.adUnitId, miniAppAdModel.csjadUnitId, "show", 94, "app in background is not support show ad", "D", miniAppAdModel.multiMode, miniAppAdModel.multitonRewardTimes);
            return false;
        }
        return true;
    }
}
