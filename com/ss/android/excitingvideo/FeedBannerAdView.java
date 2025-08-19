package com.ss.android.excitingvideo;

import X.C0XNL;
import X.C21472018tn;
import X.C21473118ty;
import Y.ACListenerS81S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.runtime.AdImageDependCompatKt;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.excitingvideo.FeedBannerAdView;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.sdk.DownloadProgressView;
import com.ss.android.excitingvideo.sdk.ICustomToastListener;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.ss.android.excitingvideo.utils.RouterUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class FeedBannerAdView extends BannerAdView implements View.OnClickListener {
    public static int ICON_EDGE_LENGTH_DP_DOUYIN = 32;
    public static boolean initWithLayoutRes = true;
    public static int layoutRes = 2131566435;
    public int mBannerHeight;
    public int mBannerWidth;
    public ExcitingDownloadAdEventModel mDownloadEvent;
    public DownloadProgressView mDownloadProgressView;
    public IDownloadStatus mDownloadStatus;
    public IAdImageView mIconAdImageView;
    public View mIconImageView;
    public RelativeLayout mIconRootView;
    public RelativeLayout mRightLayout;
    public TextView mRightTextView;
    public int mRightWidth;
    public RelativeLayout mRootLayout;
    public int mScreenWidth;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.excitingvideo.FeedBannerAdView.initWithXml()");
    }

    public boolean com_ss_android_excitingvideo_FeedBannerAdView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_excitingvideo_FeedBannerAdView_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.ss.android.excitingvideo.BannerAdView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setViewOnClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mIconImageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mImageView, this);
    }

    @Override // com.ss.android.excitingvideo.BannerAdView
    public void bannerAdShowOverEvent() {
        AdLog.Log log = AdLog.get(this.mBannerAd);
        log.tag("game_ad");
        log.label("show_over");
        log.refer("banner");
        log.sendV1(this.mActivity);
    }

    @Override // com.ss.android.excitingvideo.BannerAdView
    public void bannerAdShowEvent() {
        BaseAd baseAd = this.mBannerAd;
        if (baseAd != null) {
            AdLog.Log log = AdLog.get(baseAd);
            log.tag("game_ad");
            log.label("show");
            log.refer("banner");
            log.sendV1(this.mActivity);
            if (!this.mBannerAd.getTrackUrl().isEmpty()) {
                BaseAd baseAd2 = this.mBannerAd;
                TrackerManager.sendShow(baseAd2, baseAd2.getTrackUrl());
            }
        }
    }

    public void constructEventModel() {
        if (this.mDownloadEvent == null) {
            ExcitingDownloadAdEventModel.Builder builder = new ExcitingDownloadAdEventModel.Builder();
            builder.setClickButtonTag("game_ad");
            builder.setClickItemTag("game_ad");
            builder.setClickRefer("button");
            builder.setExtraEventObject(new JSONObject() { // from class: X.04Rz
                {
                    try {
                        put("refer", "button");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.FeedBannerAdView$4", "<i", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
            builder.setIsEnableClickEvent(true);
            builder.setIsEnableCompletedEvent(true);
            builder.setIsEnableV3Event(false);
            builder.setIsClickButton(true);
            this.mDownloadEvent = builder.build();
        }
        this.mBannerAd.setDownloadEvent(this.mDownloadEvent);
    }

    @Override // com.ss.android.excitingvideo.BannerAdView
    public void bindData() throws Resources.NotFoundException {
        int iDip2Px;
        C21472018tn.LIZIZ(this.mBannerAd);
        boolean z = false;
        this.mRightLayout.setVisibility(0);
        this.mRightTextView.setText(this.mBannerAd.getSource());
        if (TextUtils.isEmpty(this.mBannerAd.getAvatarUrl())) {
            this.mIconImageView.setVisibility(8);
            this.mIconRootView.setVisibility(8);
        } else {
            int iDip2Px2 = (int) UIUtils.dip2Px(this.mActivity, ICON_EDGE_LENGTH_DP_DOUYIN);
            updateIconImageView(iDip2Px2);
            this.mIconAdImageView.display(new AdImageParams(this.mBannerAd.getAvatarUrl(), iDip2Px2, iDip2Px2), new IAdImageDisplayListener() { // from class: X.18u0
                @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                public final void onSuccess(AdImageInfo adImageInfo) {
                }

                @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                public final void onFailed(String str, Throwable th) {
                    this.LIZ.mIconImageView.setVisibility(8);
                    this.LIZ.mIconRootView.setVisibility(8);
                }
            });
        }
        if (!TextUtils.isEmpty(this.mBannerAd.getButtonText())) {
            this.mDownloadProgressView.setText(this.mBannerAd.getButtonText());
        }
        if (this.mBannerAd.isDownload()) {
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).bind(this.mActivity, this.mBannerAd.getId(), this.mBannerAd.getDownloadUrl(), this.mDownloadStatus, this.mBannerAd);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDownloadProgressView, new ACListenerS81S0100000_44(this, 6));
        ImageInfo imageInfo = this.mBannerAd.getImageInfo();
        if (imageInfo == null) {
            BannerAdListener bannerAdListener = this.mListener;
            if (bannerAdListener != null) {
                bannerAdListener.error(8, "imageInfo is null");
                return;
            }
            return;
        }
        int height = this.mImageWidth;
        if (height != 0) {
            iDip2Px = (int) (((height * 1.0d) * imageInfo.getHeight()) / imageInfo.getWidth());
        } else {
            iDip2Px = (int) UIUtils.dip2Px(this.mActivity, 90.0f);
            height = (int) (((iDip2Px * 1.0d) / imageInfo.getHeight()) * imageInfo.getWidth());
        }
        if (this.mBannerWidth >= this.mScreenWidth) {
            z = true;
        }
        buildImageLayoutParams(height, iDip2Px);
        buildRightLayoutParams(iDip2Px, z);
        if (!z) {
            float dimensionPixelSize = this.mActivity.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070598);
            this.mAdImageView.LIZ(dimensionPixelSize, dimensionPixelSize);
        }
        AdImageParams adImageParams = new AdImageParams(imageInfo.getUrl(), height, iDip2Px);
        this.mAdImageView.download(adImageParams, new C21473118ty(this, adImageParams, iDip2Px));
        setRootViewBg(z);
    }

    public static void setInitWithLayoutRes(boolean z) {
        initWithLayoutRes = z;
    }

    public static void setLayoutRes(int i) {
        layoutRes = i;
    }

    public FeedBannerAdView(Context context) {
        super(context);
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u2
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                if (!TextUtils.isEmpty(this.LIZ.mBannerAd.getButtonText())) {
                    FeedBannerAdView feedBannerAdView = this.LIZ;
                    feedBannerAdView.mDownloadProgressView.setText(feedBannerAdView.mBannerAd.getButtonText());
                } else {
                    this.LIZ.mDownloadProgressView.setText("立即下载");
                }
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("立即安装");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("立即打开");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("重新下载");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
                if (BDAServiceManager.getService(ICustomToastListener.class) != null) {
                    ((ICustomToastListener) BDAServiceManager.getService(ICustomToastListener.class)).toast(this.LIZ.mActivity, "下载失败，请重新下载");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.mActivity, "下载失败，请重新下载", 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                this.LIZ.mDownloadProgressView.setText("继续下载");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mDownloadProgressView.setProgressInt(currBytes);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                DownloadProgressView downloadProgressView = this.LIZ.mDownloadProgressView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currBytes);
                sb.append("%");
                downloadProgressView.setText(StringBuilderCache.release(sb));
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mDownloadProgressView.setProgressInt(currBytes);
            }
        };
    }

    private void setRootViewBg(boolean z) {
        if (z) {
            this.mRootLayout.setBackgroundResource(R.drawable.__res_0x7f081ce3);
        } else {
            this.mRootLayout.setBackgroundResource(R.drawable.__res_0x7f081ce2);
        }
    }

    private void updateIconImageView(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mIconImageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIconImageView, layoutParams);
    }

    @Override // com.ss.android.excitingvideo.BannerAdView
    public void init(Context context) {
        Activity activity = (Activity) context;
        this.mActivity = activity;
        this.mScreenWidth = UIUtils.getScreenWidth(activity);
        if (initWithLayoutRes && layoutRes != 0) {
            initWithXml(context);
        } else {
            initWithoutXml(context);
        }
    }

    @Override // com.ss.android.excitingvideo.BannerAdView
    public void setWidth(int i) {
        double d = i;
        int i2 = this.mScreenWidth;
        if (d < i2 * 0.8d) {
            i = (int) (i2 * 0.8d);
        } else if (i > i2) {
            i = i2;
        }
        this.mBannerWidth = i;
        int i3 = (int) (i * 0.619d);
        this.mImageWidth = i3;
        this.mRightWidth = i - i3;
    }

    public void com_ss_android_excitingvideo_FeedBannerAdView__onClick$___twin___(View view) {
        String str;
        BaseAd baseAd = this.mBannerAd;
        if (baseAd == null) {
            return;
        }
        if (view == this.mIconImageView) {
            str = "icon";
        } else if (view == this.mImageView) {
            str = "picture";
        } else {
            str = "blank";
        }
        if (!baseAd.getClickTrackUrl().isEmpty()) {
            BaseAd baseAd2 = this.mBannerAd;
            TrackerManager.sendClick(baseAd2, baseAd2.getClickTrackUrl());
        }
        constructEventModel();
        RouterUtils.open(this.mActivity, this.mBannerAd);
        AdLog.Log log = AdLog.get(this.mBannerAd);
        log.tag("game_ad");
        log.label("click");
        log.refer(str);
        log.sendV1(this.mActivity);
    }

    private void initWithXml(Context context) {
        this.mRootLayout = (RelativeLayout) View.inflate(context, layoutRes, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRootLayout, new FrameLayout.LayoutParams(-2, -2));
        IAdImageView iAdImageViewCreateAdImageView = AdImageDependCompatKt.createAdImageView(this.mActivity);
        this.mAdImageView = iAdImageViewCreateAdImageView;
        View view = iAdImageViewCreateAdImageView.getView();
        this.mImageView = view;
        android_view_View_fork_by_sceneContext_setId(view, R.id.h0j);
        this.mImageView.setBackgroundResource(R.drawable.__res_0x7f081cde);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id.iy0)).addView(this.mImageView);
        this.mCloseView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id.myc);
        this.mLabel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id._19__res_0x7f0ab772);
        this.mRightLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id.wbv);
        IAdImageView iAdImageViewCreateAdImageView2 = AdImageDependCompatKt.createAdImageView(this.mActivity);
        this.mIconAdImageView = iAdImageViewCreateAdImageView2;
        iAdImageViewCreateAdImageView2.setCornersRadius(UIUtils.dip2Px(this.mActivity, 2.0f));
        this.mIconImageView = this.mIconAdImageView.getView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(this.mActivity, ICON_EDGE_LENGTH_DP_DOUYIN), (int) UIUtils.dip2Px(this.mActivity, ICON_EDGE_LENGTH_DP_DOUYIN));
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIconImageView, layoutParams);
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id.wbw);
        this.mIconRootView = relativeLayout;
        relativeLayout.addView(this.mIconImageView);
        this.mRightTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id._19__res_0x7f0ab773);
        DownloadProgressView downloadProgressView = (DownloadProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootLayout, R.id._19__res_0x7f0ab771);
        this.mDownloadProgressView = downloadProgressView;
        downloadProgressView.setRadius((int) UIUtils.dip2Px(this.mActivity, 2.0f));
        this.mDownloadProgressView.setIdleTextColor(-1);
        this.mDownloadProgressView.setDownloadingTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        this.mDownloadProgressView.setReachedColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        this.mDownloadProgressView.setUnreachedColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
        addView(this.mRootLayout);
    }

    private void initWithoutXml(Context context) {
        this.mRootLayout = new RelativeLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRootLayout, new FrameLayout.LayoutParams(-2, -2));
        IAdImageView iAdImageViewCreateAdImageView = AdImageDependCompatKt.createAdImageView(this.mActivity);
        this.mAdImageView = iAdImageViewCreateAdImageView;
        View view = iAdImageViewCreateAdImageView.getView();
        this.mImageView = view;
        android_view_View_fork_by_sceneContext_setId(view, R.id.h0j);
        this.mImageView.setBackgroundResource(R.drawable.__res_0x7f081cde);
        ImageView imageView = new ImageView(this.mActivity);
        this.mCloseView = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.mCloseView.setImageResource(R.drawable.__res_0x7f081cc1);
        int iDip2Px = (int) UIUtils.dip2Px(this.mActivity, 20.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDip2Px, iDip2Px);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.mActivity, 5.0f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(this.mActivity, 5.0f);
        layoutParams.addRule(10, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCloseView, layoutParams);
        TextView textView = new TextView(this.mActivity);
        this.mLabel = textView;
        textView.setTextSize(1, 10.0f);
        this.mLabel.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ccffffff"));
        this.mLabel.setBackgroundResource(R.drawable.__res_0x7f081cc3);
        this.mLabel.setGravity(17);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(this.mActivity, 26.0f), (int) UIUtils.dip2Px(this.mActivity, 14.0f));
        layoutParams2.addRule(12, -1);
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.mActivity, 5.0f);
        layoutParams2.bottomMargin = (int) UIUtils.dip2Px(this.mActivity, 5.0f);
        this.mLabel.setIncludeFontPadding(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLabel, layoutParams2);
        this.mRootLayout.addView(this.mImageView);
        this.mRootLayout.addView(this.mCloseView);
        this.mRootLayout.addView(this.mLabel);
        this.mCloseView.setVisibility(4);
        this.mLabel.setVisibility(4);
        this.mRightLayout = new RelativeLayout(this.mActivity);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(1, R.id.h0j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRightLayout, layoutParams3);
        this.mRightLayout.setBackgroundColor(-1);
        this.mRightLayout.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(this.mActivity);
        linearLayout.setOrientation(1);
        IAdImageView iAdImageViewCreateAdImageView2 = AdImageDependCompatKt.createAdImageView(this.mActivity);
        this.mIconAdImageView = iAdImageViewCreateAdImageView2;
        iAdImageViewCreateAdImageView2.setCornersRadius(UIUtils.dip2Px(this.mActivity, 6.0f));
        this.mIconImageView = this.mIconAdImageView.getView();
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(this.mActivity, 44.0f), (int) UIUtils.dip2Px(this.mActivity, 44.0f));
        layoutParams4.gravity = 1;
        int iDip2Px2 = (int) UIUtils.dip2Px(this.mActivity, 0.8f);
        layoutParams5.leftMargin = iDip2Px2;
        layoutParams5.topMargin = iDip2Px2;
        layoutParams5.rightMargin = iDip2Px2;
        layoutParams5.bottomMargin = iDip2Px2;
        layoutParams5.addRule(13);
        RelativeLayout relativeLayout = new RelativeLayout(this.mActivity);
        this.mIconRootView = relativeLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIconImageView, layoutParams5);
        this.mIconRootView.setBackgroundResource(R.drawable.__res_0x7f081cce);
        this.mIconRootView.addView(this.mIconImageView);
        linearLayout.addView(this.mIconRootView);
        TextView textView2 = new TextView(this.mActivity);
        this.mRightTextView = textView2;
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff505050"));
        this.mRightTextView.setTextSize(1, 12.0f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = (int) UIUtils.dip2Px(this.mActivity, 4.0f);
        layoutParams6.gravity = 1;
        this.mRightTextView.setSingleLine(true);
        this.mRightTextView.setEllipsize(TextUtils.TruncateAt.END);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRightTextView, layoutParams6);
        linearLayout.addView(this.mRightTextView);
        this.mDownloadProgressView = new DownloadProgressView(this.mActivity);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(this.mActivity, 56.0f), (int) UIUtils.dip2Px(this.mActivity, 24.0f));
        layoutParams7.topMargin = (int) UIUtils.dip2Px(this.mActivity, 6.0f);
        layoutParams7.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mDownloadProgressView, layoutParams7);
        this.mDownloadProgressView.setBackgroundResource(R.drawable.__res_0x7f081a98);
        this.mDownloadProgressView.setTextSize(1, 12.0f);
        this.mDownloadProgressView.setMinHeight(0);
        this.mDownloadProgressView.setPadding(0, 0, 0, 0);
        this.mDownloadProgressView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        linearLayout.addView(this.mDownloadProgressView);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(13, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams8);
        this.mRightLayout.addView(linearLayout);
        this.mRootLayout.addView(this.mRightLayout);
        addView(this.mRootLayout);
    }

    public static void com_ss_android_excitingvideo_FeedBannerAdView_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(FeedBannerAdView feedBannerAdView, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(feedBannerAdView, view);
        } else {
            OperateMonitor.onClick(view, feedBannerAdView.getClass().getName());
            com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(feedBannerAdView, view);
        }
    }

    public FeedBannerAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u2
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                if (!TextUtils.isEmpty(this.LIZ.mBannerAd.getButtonText())) {
                    FeedBannerAdView feedBannerAdView = this.LIZ;
                    feedBannerAdView.mDownloadProgressView.setText(feedBannerAdView.mBannerAd.getButtonText());
                } else {
                    this.LIZ.mDownloadProgressView.setText("立即下载");
                }
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("立即安装");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("立即打开");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("重新下载");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
                if (BDAServiceManager.getService(ICustomToastListener.class) != null) {
                    ((ICustomToastListener) BDAServiceManager.getService(ICustomToastListener.class)).toast(this.LIZ.mActivity, "下载失败，请重新下载");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.mActivity, "下载失败，请重新下载", 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                this.LIZ.mDownloadProgressView.setText("继续下载");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mDownloadProgressView.setProgressInt(currBytes);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                DownloadProgressView downloadProgressView = this.LIZ.mDownloadProgressView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currBytes);
                sb.append("%");
                downloadProgressView.setText(StringBuilderCache.release(sb));
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mDownloadProgressView.setProgressInt(currBytes);
            }
        };
    }

    public static boolean com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FeedBannerAdView feedBannerAdView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(feedBannerAdView.com_ss_android_excitingvideo_FeedBannerAdView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, feedBannerAdView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.FeedBannerAdView", "com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void buildRightLayoutParams(int i, boolean z) throws Resources.NotFoundException {
        int i2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mRightLayout.getLayoutParams();
        layoutParams.width = this.mRightWidth;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRightLayout, layoutParams);
        this.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
        this.mDownloadProgressView.setText(this.mBannerAd.getButtonText());
        ViewGroup.LayoutParams layoutParams2 = this.mRootLayout.getLayoutParams();
        int dimensionPixelSize = this.mActivity.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07059e);
        if (!z) {
            i2 = dimensionPixelSize;
        } else {
            i2 = 0;
        }
        layoutParams2.width = this.mBannerWidth;
        layoutParams2.height = i;
        this.mRootLayout.setPadding(i2, dimensionPixelSize, i2, dimensionPixelSize);
    }

    public static void com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(FeedBannerAdView feedBannerAdView, View view) {
        String simpleName;
        feedBannerAdView.com_ss_android_excitingvideo_FeedBannerAdView__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(feedBannerAdView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.FeedBannerAdView", "com_ss_android_excitingvideo_FeedBannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            BaseAd baseAd = this.mBannerAd;
            if (baseAd != null && baseAd.isDownload()) {
                ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).bind(this.mActivity, this.mBannerAd.getId(), this.mBannerAd.getDownloadUrl(), this.mDownloadStatus, this.mBannerAd);
                return;
            }
            return;
        }
        BaseAd baseAd2 = this.mBannerAd;
        if (baseAd2 == null || !baseAd2.isDownload()) {
            return;
        }
        ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).unbind(this.mActivity, this.mBannerAd.getDownloadUrl(), this.mBannerAd);
    }

    public FeedBannerAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u2
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                if (!TextUtils.isEmpty(this.LIZ.mBannerAd.getButtonText())) {
                    FeedBannerAdView feedBannerAdView = this.LIZ;
                    feedBannerAdView.mDownloadProgressView.setText(feedBannerAdView.mBannerAd.getButtonText());
                } else {
                    this.LIZ.mDownloadProgressView.setText("立即下载");
                }
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("立即安装");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("立即打开");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
                this.LIZ.mDownloadProgressView.setText("重新下载");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
                if (BDAServiceManager.getService(ICustomToastListener.class) != null) {
                    ((ICustomToastListener) BDAServiceManager.getService(ICustomToastListener.class)).toast(this.LIZ.mActivity, "下载失败，请重新下载");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.mActivity, "下载失败，请重新下载", 0));
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                this.LIZ.mDownloadProgressView.setText("继续下载");
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mDownloadProgressView.setProgressInt(currBytes);
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                DownloadProgressView downloadProgressView = this.LIZ.mDownloadProgressView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currBytes);
                sb.append("%");
                downloadProgressView.setText(StringBuilderCache.release(sb));
                this.LIZ.mDownloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                this.LIZ.mDownloadProgressView.setProgressInt(currBytes);
            }
        };
    }

    public void createBannerAd(String str, ExcitingAdParamsModel excitingAdParamsModel, BannerAdListener bannerAdListener, String str2) {
        String groupId;
        boolean zIsNeedHide;
        if (excitingAdParamsModel != null) {
            groupId = excitingAdParamsModel.getGroupId();
            zIsNeedHide = excitingAdParamsModel.isNeedHide();
        } else {
            groupId = "";
            zIsNeedHide = true;
        }
        ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
        builder.setAdFrom(str2);
        builder.setCreatorId(str);
        builder.setGroupId(groupId);
        builder.isNeedHide(zIsNeedHide);
        createBannerAd(builder.build(), bannerAdListener);
    }
}
