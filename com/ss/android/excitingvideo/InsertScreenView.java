package com.ss.android.excitingvideo;

import X.C0XNL;
import X.C21465218sh;
import X.C21472018tn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ADListenerS724S0100000_44;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.runtime.AdImageDependCompatKt;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.interstitial.CloseType;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.AdEventModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.DownloadProgressView;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.RouterUtils;
import com.ss.android.excitingvideo.utils.ToolUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.excitingvideo.utils.ViewUtils;
import com.ss.android.excitingvideo.video.BaseVideoView;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.excitingvideo.video.VideoStatusListener;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class InsertScreenView extends RelativeLayout {
    public static int IMAGE_WIDTH_DP = 290;
    public AdEventModel mAdEventModel;
    public IAdImageView mAdImageView;
    public TextView mAdLabelTv;
    public AlertDialog mAlertDialog;
    public BaseAd mBaseAd;
    public DownloadProgressView mButtonTv;
    public ImageView mCloseIv;
    public CloseType mCloseType;
    public Activity mContext;
    public IDownloadStatus mDownloadStatus;
    public boolean mHasComplete;
    public boolean mHasPlayed;
    public boolean mHasReportShow;
    public boolean mHasReportShowOver;
    public int mImageHeight;
    public View mImageView;
    public int mImageWidth;
    public boolean mIsAutoPlay;
    public boolean mIsDyStyle;
    public boolean mIsMute;
    public boolean mIsOnPause;
    public BannerAdListener mListener;
    public ImageView mMuteView;
    public int mPlayCurrentPosition;
    public ImageView mPlayIconIv;
    public ImageView mReplayIconIv;
    public View mRootView;
    public TextView mSourceTv;
    public TextView mTitleTv;
    public IToastListener mToastListener;
    public RelativeLayout mTopRegionRellay;
    public VideoAd mVideoAd;
    public VideoController mVideoController;
    public VideoStatusListener mVideoStatusListener;
    public BaseVideoView mVideoView;
    public IViewDismissListenerV2 mViewDismissListener;
    public IViewShowListener mViewShowListener;

    public interface IToastListener {
        void show(String str);
    }

    public interface IViewDismissListener {
        void onDismiss();
    }

    public interface IViewDismissListenerV2 {
        void onDismiss(String str);
    }

    public interface IViewShowListener {
        void onShow();
    }

    public boolean com_ss_android_excitingvideo_InsertScreenView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_excitingvideo_InsertScreenView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void onDestroy() {
        releaseVideo();
    }

    public void hideView() {
        hideView(CloseType.UNKNOWN);
    }

    public void resetShowAndOverFlag() {
        this.mHasReportShow = false;
        this.mHasReportShowOver = false;
    }

    private void monitorPlayComplete() throws JSONException {
        ExcitingSdkMonitorUtils.monitorVideoPlayEffective(this.mVideoAd, this.mHasPlayed, this.mHasComplete, this.mPlayCurrentPosition, 4, false);
    }

    private void pauseVideoIfNeed() {
        if (isVideoAd() && this.mVideoController != null) {
            pauseVideo(false);
        }
    }

    public boolean isFinishing() {
        Activity activity = this.mContext;
        if (activity != null && !activity.isFinishing()) {
            return false;
        }
        return true;
    }

    public boolean isShowing() {
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            return true;
        }
        return false;
    }

    public void onPause() {
        reportShowOverEvent();
        this.mIsOnPause = true;
        pauseVideoIfNeed();
        unbind();
    }

    public void onResume() {
        this.mIsOnPause = false;
        resumeVideoIfNeed();
        bind();
    }

    public void reportShow() {
        if (isShowing()) {
            reportShowEvent();
        }
    }

    public void reportShowOver() {
        if (isShowing()) {
            reportShowOverEvent();
        }
    }

    public void reportShowOverEvent() {
        if (!this.mHasReportShowOver) {
            this.mHasReportShowOver = true;
            reportAdEvent("show_over");
        }
    }

    private boolean isVideoAd() {
        BaseAd baseAd = this.mBaseAd;
        if (baseAd != null && (baseAd instanceof VideoAd) && baseAd.getImageMode() == 5) {
            return true;
        }
        return false;
    }

    public void handleClickOpenWebUrl() {
        BaseAd baseAd = this.mBaseAd;
        if (baseAd == null) {
            return;
        }
        RouterUtils.open(this.mContext, baseAd);
        if (!this.mIsDyStyle) {
            hideView(CloseType.OPEN_WEB);
        }
    }

    public void playVideo() {
        VideoController videoController;
        if (isVideoAd() && (videoController = this.mVideoController) != null) {
            videoController.play(VideoPlayModel.from(this.mVideoAd), false);
        }
    }

    public void releaseVideo() {
        if (isVideoAd() && this.mVideoController != null) {
            monitorPlayComplete();
            this.mVideoController.release();
            this.mVideoController.setVideoStatusListener(null);
            this.mVideoController = null;
        }
    }

    public void showView() {
        if (this.mAlertDialog != null && !isFinishing() && !isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mAlertDialog);
            this.mAlertDialog.setContentView(this.mRootView);
        }
    }

    private void resumeVideoIfNeed() {
        VideoController videoController;
        if (isVideoAd() && (videoController = this.mVideoController) != null) {
            if (videoController.isVideoPause()) {
                reportVideo("play_continue");
            } else if (this.mVideoController.isVideoComplete()) {
                ViewUtils.setVisibility(this.mImageView, 0);
            }
            this.mVideoController.resume();
        }
    }

    private void unbind() {
        BaseAd baseAd = this.mBaseAd;
        if (baseAd != null && baseAd.isDownload() && BDAServiceManager.getService(IDownloadListener.class) != null) {
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).unbind(this.mContext, this.mBaseAd.getDownloadUrl(), this.mBaseAd);
        }
    }

    public void bind() {
        BaseAd baseAd = this.mBaseAd;
        if (baseAd != null && baseAd.isDownload() && BDAServiceManager.getService(IDownloadListener.class) != null) {
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).bind(this.mContext, this.mBaseAd.getId(), this.mBaseAd.getDownloadUrl(), this.mDownloadStatus, this.mBaseAd);
        }
    }

    public void handleClickDownload() {
        if (BDAServiceManager.getService(IDownloadListener.class) != null) {
            generateDownloadEventModel();
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).download(this.mContext, this.mBaseAd.getDownloadUrl(), this.mBaseAd);
        }
    }

    public void reportShowEvent() {
        if (!this.mHasReportShow && this.mBaseAd != null) {
            this.mHasReportShow = true;
            reportAdEvent("show", null);
            BaseAd baseAd = this.mBaseAd;
            if (baseAd != null && baseAd.getTrackUrl() != null) {
                BaseAd baseAd2 = this.mBaseAd;
                TrackerManager.sendShow(baseAd2, baseAd2.getTrackUrl());
            }
        }
    }

    private void bindVideoData() {
        this.mVideoAd = (VideoAd) this.mBaseAd;
        this.mVideoView = new BaseVideoView(this.mContext);
        VideoController videoController = new VideoController(this.mVideoView, this.mVideoAd, "xview", 4);
        this.mVideoController = videoController;
        videoController.setVideoStatusListener(this.mVideoStatusListener);
        if (this.mVideoView.getParent() == null) {
            View view = this.mImageView;
            if (view != null && view.getParent() != null) {
                this.mTopRegionRellay.addView(this.mVideoView, 1);
            } else {
                this.mTopRegionRellay.addView(this.mVideoView, 0);
                this.mVideoView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#222222"));
            }
        }
        if (this.mIsDyStyle) {
            if (this.mIsMute) {
                this.mMuteView.setImageResource(R.drawable.__res_0x7f081cd3);
                return;
            } else {
                this.mMuteView.setImageResource(R.drawable.__res_0x7f081cd4);
                return;
            }
        }
        if (this.mIsMute) {
            this.mMuteView.setImageResource(R.drawable.__res_0x7f081cc9);
        } else {
            this.mMuteView.setImageResource(R.drawable.__res_0x7f081cd8);
        }
    }

    private void generateDownloadEventModel() {
        String tag;
        ExcitingDownloadAdEventModel excitingDownloadAdEventModelBuild;
        AdEventModel adEventModel = this.mAdEventModel;
        if (adEventModel != null && !TextUtils.isEmpty(adEventModel.getTag())) {
            tag = this.mAdEventModel.getTag();
        } else {
            tag = "detail_ad";
        }
        if (this.mIsDyStyle) {
            ExcitingDownloadAdEventModel.Builder builder = new ExcitingDownloadAdEventModel.Builder();
            builder.setClickButtonTag(tag);
            builder.setClickItemTag(tag);
            builder.setClickRefer("button");
            builder.setExtraEventObject(new JSONObject() { // from class: X.04S0
                {
                    try {
                        put("refer", "button");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.InsertScreenView$11", "<i", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
            builder.setIsEnableClickEvent(true);
            builder.setIsEnableCompletedEvent(true);
            builder.setIsEnableV3Event(false);
            builder.setIsClickButton(true);
            excitingDownloadAdEventModelBuild = builder.build();
        } else {
            ExcitingDownloadAdEventModel.Builder builder2 = new ExcitingDownloadAdEventModel.Builder();
            builder2.setClickButtonTag(tag);
            builder2.setClickItemTag(tag);
            builder2.setClickRefer("download_button");
            builder2.setClickPauseLabel("click_pause");
            builder2.setClickContinueLabel("click_continue");
            builder2.setIsEnableClickEvent(true);
            builder2.setIsEnableCompletedEvent(true);
            builder2.setIsEnableV3Event(false);
            builder2.setIsClickButton(true);
            excitingDownloadAdEventModelBuild = builder2.build();
        }
        this.mBaseAd.setDownloadEvent(excitingDownloadAdEventModelBuild);
    }

    public void setButtonText() {
        if (!TextUtils.isEmpty(this.mBaseAd.getButtonText())) {
            this.mButtonTv.setText(this.mBaseAd.getButtonText());
        } else if (this.mBaseAd.isDownload()) {
            this.mButtonTv.setText(getString(R.string.__res_0x7f112784));
        } else {
            if (!this.mBaseAd.isWeb()) {
                return;
            }
            this.mButtonTv.setText(getString(R.string.__res_0x7f112c57));
        }
    }

    public void bindData() {
        if (this.mBaseAd != null && !isFinishing()) {
            C21472018tn.LIZIZ(this.mBaseAd);
            if (isVideoAd()) {
                bindVideoData();
                ViewUtils.setVisibility(this.mPlayIconIv, 0);
                playVideo();
            } else {
                ViewUtils.setVisibility(this.mPlayIconIv, 8);
            }
            ViewUtils.setVisibility(this.mMuteView, 8);
            ViewUtils.setVisibility(this.mReplayIconIv, 8);
            registerListener(isVideoAd());
            if (this.mIsDyStyle) {
                setButtonText();
                if (TextUtils.isEmpty(this.mBaseAd.getSource())) {
                    this.mSourceTv.setVisibility(8);
                } else {
                    this.mSourceTv.setText(this.mBaseAd.getSource());
                }
            } else if (this.mBaseAd.isDownload()) {
                if (ToolUtils.isInstalledApp(this.mContext, this.mBaseAd.getPackageName())) {
                    this.mButtonTv.setText(getString(R.string.__res_0x7f112785));
                } else if (BDAServiceManager.getService(IDownloadListener.class) != null && ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).isDownloaded(this.mContext, this.mBaseAd.getDownloadUrl())) {
                    this.mButtonTv.setText(getString(R.string.__res_0x7f112783));
                } else {
                    this.mButtonTv.setText(this.mBaseAd.getButtonText());
                }
            } else {
                this.mButtonTv.setText(this.mBaseAd.getButtonText());
            }
            if (TextUtils.isEmpty(this.mBaseAd.getTitle())) {
                ViewUtils.setVisibility(this.mTitleTv, 8);
            } else {
                this.mTitleTv.setText(this.mBaseAd.getTitle());
            }
            if (!TextUtils.isEmpty(this.mBaseAd.getLabel())) {
                this.mAdLabelTv.setText(this.mBaseAd.getLabel());
            } else {
                this.mAdLabelTv.setText(getString(R.string.__res_0x7f11277d));
            }
            ImageInfo imageInfo = this.mBaseAd.getImageInfo();
            if (imageInfo != null && this.mAdImageView != null && !TextUtils.isEmpty(imageInfo.getUrl())) {
                final AdImageParams adImageParams = new AdImageParams(imageInfo.getUrl(), this.mImageWidth, this.mImageHeight);
                this.mAdImageView.download(adImageParams, new IAdImageDownloadListener() { // from class: X.18uP
                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener
                    public final void onFailed() {
                        InsertScreenView insertScreenView = this.LIZIZ;
                        BannerAdListener bannerAdListener = insertScreenView.mListener;
                        if (bannerAdListener != null) {
                            bannerAdListener.error(8, insertScreenView.getString(R.string.__res_0x7f112c5e));
                        }
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener
                    public final void onSuccess() {
                        InsertScreenView insertScreenView = this.LIZIZ;
                        BannerAdListener bannerAdListener = insertScreenView.mListener;
                        if (bannerAdListener != null) {
                            bannerAdListener.success(insertScreenView.mImageWidth, insertScreenView.mImageHeight);
                        }
                        this.LIZIZ.mAdImageView.display(adImageParams, null);
                    }
                });
            } else {
                BannerAdListener bannerAdListener = this.mListener;
                if (bannerAdListener == null) {
                    return;
                }
                bannerAdListener.error(8, getString(R.string.__res_0x7f112c5d));
            }
        }
    }

    public void setAdEventModel(AdEventModel adEventModel) {
        this.mAdEventModel = adEventModel;
    }

    public void setToastListener(IToastListener iToastListener) {
        this.mToastListener = iToastListener;
    }

    public void setViewDismissListenerV2(IViewDismissListenerV2 iViewDismissListenerV2) {
        this.mViewDismissListener = iViewDismissListenerV2;
    }

    public void setViewShowListener(IViewShowListener iViewShowListener) {
        this.mViewShowListener = iViewShowListener;
    }

    public String getString(int i) {
        return getString(i, "");
    }

    public void reportAdEvent(String str) {
        reportAdEvent(str, null);
    }

    public void hideView(CloseType closeType) {
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            this.mCloseType = closeType;
            alertDialog.dismiss();
        }
    }

    public void setViewDismissListener(final IViewDismissListener iViewDismissListener) {
        if (iViewDismissListener != null) {
            this.mViewDismissListener = new IViewDismissListenerV2() { // from class: X.18uq
                @Override // com.ss.android.excitingvideo.InsertScreenView.IViewDismissListenerV2
                public final void onDismiss(String str) {
                    iViewDismissListener.onDismiss();
                }
            };
        } else {
            this.mViewDismissListener = null;
        }
    }

    public InsertScreenView(Context context) throws Throwable {
        super(context);
        this.mIsMute = true;
        this.mIsAutoPlay = true;
        this.mCloseType = CloseType.UNKNOWN;
        this.mVideoStatusListener = new VideoStatusListener() { // from class: X.18u4
            public boolean LIZ;

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onStartPlay() {
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPause() {
                ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 0);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onComplete() {
                InsertScreenView insertScreenView = this.LIZIZ;
                insertScreenView.mHasComplete = true;
                ViewUtils.setVisibility(insertScreenView.mReplayIconIv, 0);
                if (!this.LIZIZ.mVideoAd.getPlayOverTrackUrl().isEmpty()) {
                    VideoAd videoAd = this.LIZIZ.mVideoAd;
                    TrackerManager.sendPlayOver(videoAd, videoAd.getPlayOverTrackUrl());
                }
                this.LIZIZ.reportVideo("play_over");
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlay() {
                InsertScreenView insertScreenView = this.LIZIZ;
                insertScreenView.mHasPlayed = true;
                ViewUtils.setVisibility(insertScreenView.mMuteView, 0);
                ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 8);
                ViewUtils.setVisibility(this.LIZIZ.mImageView, 8);
                ViewUtils.setVisibility(this.LIZIZ.mReplayIconIv, 8);
                this.LIZ = false;
                InsertScreenView insertScreenView2 = this.LIZIZ;
                if (insertScreenView2.mIsAutoPlay) {
                    insertScreenView2.reportAdEvent("auto_play");
                    this.LIZIZ.mIsAutoPlay = false;
                } else {
                    insertScreenView2.reportAdEvent("play");
                }
                VideoAd videoAd = this.LIZIZ.mVideoAd;
                if (videoAd != null && !videoAd.getPlayTrackUrl().isEmpty()) {
                    VideoAd videoAd2 = this.LIZIZ.mVideoAd;
                    TrackerManager.sendPlay(videoAd2, videoAd2.getPlayTrackUrl());
                }
                InsertScreenView insertScreenView3 = this.LIZIZ;
                VideoController videoController = insertScreenView3.mVideoController;
                if (videoController != null) {
                    videoController.setMute(insertScreenView3.mIsMute);
                    if (this.LIZIZ.mIsOnPause) {
                        RewardLogUtils.debug("onPlay... start to pause video due to onPause");
                        this.LIZIZ.pauseVideo(false);
                    }
                }
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onRenderFirstFrame(int i) throws JSONException {
                ExcitingSdkMonitorUtils.monitorVideoFirstFrame(this.LIZIZ.mVideoAd, i, 4, false);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onError(int i, String str) throws JSONException {
                this.LIZIZ.reportPlayFailed(i, str);
                ExcitingSdkMonitorUtils.monitorVideoLoadError(this.LIZIZ.mVideoAd, i, str, 0, 4, false);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlayProgress(int i, int i2) {
                int i3 = i / 1000;
                InsertScreenView insertScreenView = this.LIZIZ;
                VideoAd videoAd = insertScreenView.mVideoAd;
                if (videoAd != null && i3 > 0) {
                    insertScreenView.mPlayCurrentPosition = i3;
                    if (i3 == videoAd.getEffectivePlayTime() && !this.LIZIZ.mVideoAd.getEffectPlayTrackUrl().isEmpty() && !this.LIZ) {
                        this.LIZ = true;
                        VideoAd videoAd2 = this.LIZIZ.mVideoAd;
                        TrackerManager.sendPlayEffective(videoAd2, videoAd2.getEffectPlayTrackUrl());
                    }
                    ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 8);
                }
            }
        };
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u9
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView = this.LIZ;
                if (insertScreenView.mIsDyStyle) {
                    insertScreenView.setButtonText();
                } else {
                    insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112784));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112784));
                InsertScreenView insertScreenView2 = this.LIZ;
                InsertScreenView.IToastListener iToastListener = insertScreenView2.mToastListener;
                if (iToastListener != null) {
                    iToastListener.show(insertScreenView2.getString(R.string.__res_0x7f112c5c));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(insertScreenView2.mContext, insertScreenView2.getString(R.string.__res_0x7f112c5c), 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.FINISH);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112783));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.FINISH);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112785));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
                if (this.LIZ.isFinishing()) {
                    return;
                }
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112787));
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView2 = this.LIZ;
                InsertScreenView.IToastListener iToastListener = insertScreenView2.mToastListener;
                if (iToastListener != null) {
                    iToastListener.show(insertScreenView2.getString(R.string.__res_0x7f112c5a));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(insertScreenView2.mContext, insertScreenView2.getString(R.string.__res_0x7f112c5a), 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mButtonTv.setProgressInt(currBytes);
                DownloadProgressView downloadProgressView = this.LIZ.mButtonTv;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currBytes);
                sb.append("%");
                downloadProgressView.setText(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                InsertScreenView insertScreenView = this.LIZ;
                if (insertScreenView.mIsDyStyle) {
                    insertScreenView.mButtonTv.setStatus(DownloadProgressView.Status.DOWNLOADING);
                    InsertScreenView insertScreenView2 = this.LIZ;
                    insertScreenView2.mButtonTv.setText(insertScreenView2.getString(R.string.__res_0x7f112781));
                } else {
                    insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112781));
                    this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.PAUSE);
                }
                this.LIZ.mButtonTv.setProgressInt(currBytes);
            }
        };
        init(context);
    }

    public void pauseVideo(boolean z) {
        VideoController videoController = this.mVideoController;
        if (videoController == null) {
            return;
        }
        if (videoController.isVideoPlaying() && z) {
            reportVideo("play_pause");
        }
        this.mVideoController.pause();
    }

    private void registerListener(boolean z) {
        this.mAlertDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.18uW
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.bind();
                this.a.reportShowEvent();
                InsertScreenView.IViewShowListener iViewShowListener = this.a.mViewShowListener;
                if (iViewShowListener != null) {
                    iViewShowListener.onShow();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.mAlertDialog, new ADListenerS724S0100000_44(this, 0));
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this.mAlertDialog, new DialogInterface.OnCancelListener() { // from class: X.18uX
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.reportAdEvent("close");
                this.a.mCloseType = CloseType.CANCEL;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseIv, new ACListenerS40S0100000_2(this, 1243));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootView, new ACListenerS43S0100000_6(this, 374));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mButtonTv, new ACListenerS43S0100000_6(this, 375));
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mPlayIconIv, new ACListenerS43S0100000_6(this, 376));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mReplayIconIv, new ACListenerS43S0100000_6(this, 377));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mVideoView, new ACListenerS40S0100000_2(this, 1244));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mMuteView, new ACListenerS43S0100000_6(this, 373));
        }
    }

    public void reportVideo(String str) {
        VideoController videoController;
        int i;
        if (this.mVideoAd != null && (videoController = this.mVideoController) != null) {
            int currentPosition = videoController.getCurrentPosition() * 1000;
            int duration = this.mVideoController.getDuration() * 1000;
            if (TextUtils.equals(str, "play_over")) {
                currentPosition = duration;
            }
            if (duration != 0) {
                i = (int) (((currentPosition * 1.0d) / duration) * 100.0d);
            } else {
                i = 0;
            }
            AdLog.Log log = AdLog.get(this.mVideoAd);
            log.tag("detail_ad");
            log.label(str);
            log.param("duration", Integer.valueOf(currentPosition));
            log.param("video_length", Integer.valueOf(duration));
            log.param("percent", Integer.valueOf(i));
            log.sendV1(this.mContext);
        }
    }

    private void init(Context context) throws Throwable {
        int i;
        this.mContext = (Activity) context;
        boolean zIsAweme = FlavorUtils.isAweme();
        this.mIsDyStyle = zIsAweme;
        if (zIsAweme) {
            i = 280;
        } else {
            i = 290;
        }
        IMAGE_WIDTH_DP = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.mContext), R.layout.__res_0x7f0d1f64, this, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.mTopRegionRellay = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vyc);
        this.mTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._1_c_res_0x7f0ab777);
        this.mButtonTv = (DownloadProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._1_a_res_0x7f0ab775);
        this.mCloseIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.myd);
        this.mAdLabelTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._19__res_0x7f0ab774);
        if (this.mIsDyStyle) {
            this.mSourceTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._1_b_res_0x7f0ab776);
        }
        this.mPlayIconIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.m6__res_0x7f0a586a);
        this.mReplayIconIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.m6__res_0x7f0a586b);
        this.mMuteView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.m6_);
        this.mImageWidth = (int) UIUtils.dip2Px(this.mContext, IMAGE_WIDTH_DP);
        this.mImageHeight = (int) UIUtils.dip2Px(this.mContext, 163.0f);
        IAdImageView iAdImageViewCreateAdImageView = AdImageDependCompatKt.createAdImageView(this.mContext);
        this.mAdImageView = iAdImageViewCreateAdImageView;
        if (iAdImageViewCreateAdImageView != null) {
            this.mImageView = iAdImageViewCreateAdImageView.getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mImageView, new RelativeLayout.LayoutParams(this.mImageWidth, this.mImageHeight));
            View view = this.mImageView;
            if (view instanceof ImageView) {
                ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            this.mTopRegionRellay.addView(this.mImageView, 0);
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.mContext, R.style.__res_0x7f120776).create();
        this.mAlertDialog = alertDialogCreate;
        WindowManager.LayoutParams attributes = alertDialogCreate.getWindow().getAttributes();
        attributes.width = this.mImageWidth;
        attributes.height = -2;
        this.mAlertDialog.getWindow().setAttributes(attributes);
        this.mAlertDialog.getWindow().setBackgroundDrawable(getResources().getDrawable(R.drawable.__res_0x7f081cdf));
        this.mAlertDialog.setCancelable(true);
        this.mAlertDialog.setCanceledOnTouchOutside(true);
    }

    public void createView(BaseAd baseAd, BannerAdListener bannerAdListener) {
        this.mListener = bannerAdListener;
        resetShowAndOverFlag();
        this.mBaseAd = baseAd;
        this.mHasPlayed = false;
        bindData();
    }

    private String getString(int i, String str) {
        if (!isFinishing() && getResources() != null) {
            return getResources().getString(i);
        }
        return str;
    }

    public InsertScreenView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.mIsMute = true;
        this.mIsAutoPlay = true;
        this.mCloseType = CloseType.UNKNOWN;
        this.mVideoStatusListener = new VideoStatusListener() { // from class: X.18u4
            public boolean LIZ;

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onStartPlay() {
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPause() {
                ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 0);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onComplete() {
                InsertScreenView insertScreenView = this.LIZIZ;
                insertScreenView.mHasComplete = true;
                ViewUtils.setVisibility(insertScreenView.mReplayIconIv, 0);
                if (!this.LIZIZ.mVideoAd.getPlayOverTrackUrl().isEmpty()) {
                    VideoAd videoAd = this.LIZIZ.mVideoAd;
                    TrackerManager.sendPlayOver(videoAd, videoAd.getPlayOverTrackUrl());
                }
                this.LIZIZ.reportVideo("play_over");
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlay() {
                InsertScreenView insertScreenView = this.LIZIZ;
                insertScreenView.mHasPlayed = true;
                ViewUtils.setVisibility(insertScreenView.mMuteView, 0);
                ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 8);
                ViewUtils.setVisibility(this.LIZIZ.mImageView, 8);
                ViewUtils.setVisibility(this.LIZIZ.mReplayIconIv, 8);
                this.LIZ = false;
                InsertScreenView insertScreenView2 = this.LIZIZ;
                if (insertScreenView2.mIsAutoPlay) {
                    insertScreenView2.reportAdEvent("auto_play");
                    this.LIZIZ.mIsAutoPlay = false;
                } else {
                    insertScreenView2.reportAdEvent("play");
                }
                VideoAd videoAd = this.LIZIZ.mVideoAd;
                if (videoAd != null && !videoAd.getPlayTrackUrl().isEmpty()) {
                    VideoAd videoAd2 = this.LIZIZ.mVideoAd;
                    TrackerManager.sendPlay(videoAd2, videoAd2.getPlayTrackUrl());
                }
                InsertScreenView insertScreenView3 = this.LIZIZ;
                VideoController videoController = insertScreenView3.mVideoController;
                if (videoController != null) {
                    videoController.setMute(insertScreenView3.mIsMute);
                    if (this.LIZIZ.mIsOnPause) {
                        RewardLogUtils.debug("onPlay... start to pause video due to onPause");
                        this.LIZIZ.pauseVideo(false);
                    }
                }
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onRenderFirstFrame(int i) throws JSONException {
                ExcitingSdkMonitorUtils.monitorVideoFirstFrame(this.LIZIZ.mVideoAd, i, 4, false);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onError(int i, String str) throws JSONException {
                this.LIZIZ.reportPlayFailed(i, str);
                ExcitingSdkMonitorUtils.monitorVideoLoadError(this.LIZIZ.mVideoAd, i, str, 0, 4, false);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlayProgress(int i, int i2) {
                int i3 = i / 1000;
                InsertScreenView insertScreenView = this.LIZIZ;
                VideoAd videoAd = insertScreenView.mVideoAd;
                if (videoAd != null && i3 > 0) {
                    insertScreenView.mPlayCurrentPosition = i3;
                    if (i3 == videoAd.getEffectivePlayTime() && !this.LIZIZ.mVideoAd.getEffectPlayTrackUrl().isEmpty() && !this.LIZ) {
                        this.LIZ = true;
                        VideoAd videoAd2 = this.LIZIZ.mVideoAd;
                        TrackerManager.sendPlayEffective(videoAd2, videoAd2.getEffectPlayTrackUrl());
                    }
                    ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 8);
                }
            }
        };
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u9
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView = this.LIZ;
                if (insertScreenView.mIsDyStyle) {
                    insertScreenView.setButtonText();
                } else {
                    insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112784));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112784));
                InsertScreenView insertScreenView2 = this.LIZ;
                InsertScreenView.IToastListener iToastListener = insertScreenView2.mToastListener;
                if (iToastListener != null) {
                    iToastListener.show(insertScreenView2.getString(R.string.__res_0x7f112c5c));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(insertScreenView2.mContext, insertScreenView2.getString(R.string.__res_0x7f112c5c), 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.FINISH);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112783));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.FINISH);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112785));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
                if (this.LIZ.isFinishing()) {
                    return;
                }
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112787));
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView2 = this.LIZ;
                InsertScreenView.IToastListener iToastListener = insertScreenView2.mToastListener;
                if (iToastListener != null) {
                    iToastListener.show(insertScreenView2.getString(R.string.__res_0x7f112c5a));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(insertScreenView2.mContext, insertScreenView2.getString(R.string.__res_0x7f112c5a), 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mButtonTv.setProgressInt(currBytes);
                DownloadProgressView downloadProgressView = this.LIZ.mButtonTv;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currBytes);
                sb.append("%");
                downloadProgressView.setText(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                InsertScreenView insertScreenView = this.LIZ;
                if (insertScreenView.mIsDyStyle) {
                    insertScreenView.mButtonTv.setStatus(DownloadProgressView.Status.DOWNLOADING);
                    InsertScreenView insertScreenView2 = this.LIZ;
                    insertScreenView2.mButtonTv.setText(insertScreenView2.getString(R.string.__res_0x7f112781));
                } else {
                    insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112781));
                    this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.PAUSE);
                }
                this.LIZ.mButtonTv.setProgressInt(currBytes);
            }
        };
        init(context);
    }

    public static boolean com_ss_android_excitingvideo_InsertScreenView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(InsertScreenView insertScreenView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(insertScreenView.com_ss_android_excitingvideo_InsertScreenView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, insertScreenView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.ins6", "com_ss_android_excitingvideo_InsertScreenView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void createView(ExcitingAdParamsModel excitingAdParamsModel, BannerAdListener bannerAdListener) {
        if (excitingAdParamsModel != null) {
            this.mListener = bannerAdListener;
            final C21465218sh c21465218sh = new C21465218sh(new BaseRequestModel(excitingAdParamsModel));
            final boolean zIsPreload = excitingAdParamsModel.isPreload();
            c21465218sh.setAdRequestListener(new IAdRequestListener() { // from class: X.18uB
                @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                public final void success(List<BaseAd> list, Response response) throws JSONException {
                    if (list != null && list.size() > 0) {
                        this.LIZJ.mBaseAd = list.get(0);
                        this.LIZJ.resetShowAndOverFlag();
                        this.LIZJ.mBaseAd = list.get(0);
                        InsertScreenView insertScreenView = this.LIZJ;
                        insertScreenView.mHasPlayed = false;
                        insertScreenView.bindData();
                        ExcitingSdkMonitorUtils.monitorAdRequest(c21465218sh, 1, 0, null, list.get(0), list.size(), 4, zIsPreload);
                    }
                }

                @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                public final void error(int i, String str, JSONObject jSONObject, Response response) throws JSONException {
                    BannerAdListener bannerAdListener2 = this.LIZJ.mListener;
                    if (bannerAdListener2 != null) {
                        bannerAdListener2.error(i, str);
                    }
                    ExcitingSdkMonitorUtils.monitorAdRequestError(c21465218sh, i, str, jSONObject, 4, false);
                }
            });
            c21465218sh.execute();
            return;
        }
        throw new NullPointerException("adParamsModel is not allow to null");
    }

    public void reportPlayFailed(int i, String str) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        AdLog.Log log = AdLog.get(videoAd);
        log.tag("detail_ad");
        log.label("play_failed");
        log.adExtraData("error_code", Integer.valueOf(i));
        log.adExtraData("error_msg", str);
        log.sendV1(this.mContext);
    }

    public void reportAdEvent(String str, String str2) {
        String tag;
        if (this.mBaseAd != null && !isFinishing()) {
            AdEventModel adEventModel = this.mAdEventModel;
            if (adEventModel != null && !TextUtils.isEmpty(adEventModel.getTag())) {
                tag = this.mAdEventModel.getTag();
            } else {
                tag = "detail_ad";
            }
            AdLog.Log log = AdLog.get(this.mBaseAd);
            log.tag(tag);
            log.label(str);
            log.refer(str2);
            log.sendV1(this.mContext);
            if (TextUtils.equals(str, "click") && this.mBaseAd.getClickTrackUrl() != null) {
                BaseAd baseAd = this.mBaseAd;
                TrackerManager.sendClick(baseAd, baseAd.getClickTrackUrl());
            }
        }
    }

    public InsertScreenView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        this.mIsMute = true;
        this.mIsAutoPlay = true;
        this.mCloseType = CloseType.UNKNOWN;
        this.mVideoStatusListener = new VideoStatusListener() { // from class: X.18u4
            public boolean LIZ;

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onStartPlay() {
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPause() {
                ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 0);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onComplete() {
                InsertScreenView insertScreenView = this.LIZIZ;
                insertScreenView.mHasComplete = true;
                ViewUtils.setVisibility(insertScreenView.mReplayIconIv, 0);
                if (!this.LIZIZ.mVideoAd.getPlayOverTrackUrl().isEmpty()) {
                    VideoAd videoAd = this.LIZIZ.mVideoAd;
                    TrackerManager.sendPlayOver(videoAd, videoAd.getPlayOverTrackUrl());
                }
                this.LIZIZ.reportVideo("play_over");
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlay() {
                InsertScreenView insertScreenView = this.LIZIZ;
                insertScreenView.mHasPlayed = true;
                ViewUtils.setVisibility(insertScreenView.mMuteView, 0);
                ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 8);
                ViewUtils.setVisibility(this.LIZIZ.mImageView, 8);
                ViewUtils.setVisibility(this.LIZIZ.mReplayIconIv, 8);
                this.LIZ = false;
                InsertScreenView insertScreenView2 = this.LIZIZ;
                if (insertScreenView2.mIsAutoPlay) {
                    insertScreenView2.reportAdEvent("auto_play");
                    this.LIZIZ.mIsAutoPlay = false;
                } else {
                    insertScreenView2.reportAdEvent("play");
                }
                VideoAd videoAd = this.LIZIZ.mVideoAd;
                if (videoAd != null && !videoAd.getPlayTrackUrl().isEmpty()) {
                    VideoAd videoAd2 = this.LIZIZ.mVideoAd;
                    TrackerManager.sendPlay(videoAd2, videoAd2.getPlayTrackUrl());
                }
                InsertScreenView insertScreenView3 = this.LIZIZ;
                VideoController videoController = insertScreenView3.mVideoController;
                if (videoController != null) {
                    videoController.setMute(insertScreenView3.mIsMute);
                    if (this.LIZIZ.mIsOnPause) {
                        RewardLogUtils.debug("onPlay... start to pause video due to onPause");
                        this.LIZIZ.pauseVideo(false);
                    }
                }
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onRenderFirstFrame(int i2) throws JSONException {
                ExcitingSdkMonitorUtils.monitorVideoFirstFrame(this.LIZIZ.mVideoAd, i2, 4, false);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onError(int i2, String str) throws JSONException {
                this.LIZIZ.reportPlayFailed(i2, str);
                ExcitingSdkMonitorUtils.monitorVideoLoadError(this.LIZIZ.mVideoAd, i2, str, 0, 4, false);
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlayProgress(int i2, int i22) {
                int i3 = i2 / 1000;
                InsertScreenView insertScreenView = this.LIZIZ;
                VideoAd videoAd = insertScreenView.mVideoAd;
                if (videoAd != null && i3 > 0) {
                    insertScreenView.mPlayCurrentPosition = i3;
                    if (i3 == videoAd.getEffectivePlayTime() && !this.LIZIZ.mVideoAd.getEffectPlayTrackUrl().isEmpty() && !this.LIZ) {
                        this.LIZ = true;
                        VideoAd videoAd2 = this.LIZIZ.mVideoAd;
                        TrackerManager.sendPlayEffective(videoAd2, videoAd2.getEffectPlayTrackUrl());
                    }
                    ViewUtils.setVisibility(this.LIZIZ.mPlayIconIv, 8);
                }
            }
        };
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u9
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView = this.LIZ;
                if (insertScreenView.mIsDyStyle) {
                    insertScreenView.setButtonText();
                } else {
                    insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112784));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112784));
                InsertScreenView insertScreenView2 = this.LIZ;
                InsertScreenView.IToastListener iToastListener = insertScreenView2.mToastListener;
                if (iToastListener != null) {
                    iToastListener.show(insertScreenView2.getString(R.string.__res_0x7f112c5c));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(insertScreenView2.mContext, insertScreenView2.getString(R.string.__res_0x7f112c5c), 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.FINISH);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112783));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.FINISH);
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112785));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
                if (this.LIZ.isFinishing()) {
                    return;
                }
                InsertScreenView insertScreenView = this.LIZ;
                insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112787));
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.IDLE);
                InsertScreenView insertScreenView2 = this.LIZ;
                InsertScreenView.IToastListener iToastListener = insertScreenView2.mToastListener;
                if (iToastListener != null) {
                    iToastListener.show(insertScreenView2.getString(R.string.__res_0x7f112c5a));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(insertScreenView2.mContext, insertScreenView2.getString(R.string.__res_0x7f112c5a), 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mButtonTv.setProgressInt(currBytes);
                DownloadProgressView downloadProgressView = this.LIZ.mButtonTv;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currBytes);
                sb.append("%");
                downloadProgressView.setText(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                InsertScreenView insertScreenView = this.LIZ;
                if (insertScreenView.mIsDyStyle) {
                    insertScreenView.mButtonTv.setStatus(DownloadProgressView.Status.DOWNLOADING);
                    InsertScreenView insertScreenView2 = this.LIZ;
                    insertScreenView2.mButtonTv.setText(insertScreenView2.getString(R.string.__res_0x7f112781));
                } else {
                    insertScreenView.mButtonTv.setText(insertScreenView.getString(R.string.__res_0x7f112781));
                    this.LIZ.mButtonTv.setStatus(DownloadProgressView.Status.PAUSE);
                }
                this.LIZ.mButtonTv.setProgressInt(currBytes);
            }
        };
        init(context);
    }
}
