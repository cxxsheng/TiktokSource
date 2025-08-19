package com.ss.android.excitingvideo;

import X.C0XNL;
import X.C21472018tn;
import X.C21473018tx;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.runtime.AdImageDependCompatKt;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.network.BaseRequest;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.sdk.IBannerCloseListener;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BannerAdView extends FrameLayout {
    public Activity mActivity;
    public IAdImageView mAdImageView;
    public BaseAd mBannerAd;
    public IBannerCloseListener mBannerCloseListener;
    public ImageView mCloseView;
    public IDownloadStatus mDownloadStatus;
    public boolean mHasReportShow;
    public boolean mHasReportShowOver;
    public int mImageMaxHeight;
    public int mImageMinHeight;
    public View mImageView;
    public int mImageWidth;
    public boolean mIsDyStyle;
    public TextView mLabel;
    public BannerAdListener mListener;

    public boolean com_ss_android_excitingvideo_BannerAdView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_excitingvideo_BannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setAdUnitId(String str) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public void onPause() {
        reportShowOverEvent();
    }

    public void hide() {
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unbind();
    }

    public void resetShowAndOverFlag() {
        this.mHasReportShow = false;
        this.mHasReportShowOver = false;
    }

    public void show() {
        super.setVisibility(0);
        reportShowEvent();
    }

    private void reportShowEvent() {
        if (!this.mHasReportShow && this.mBannerAd != null) {
            this.mHasReportShow = true;
            bannerAdShowEvent();
        }
    }

    public void closeBannerAd() {
        hide();
        reportShowOverEvent();
        IBannerCloseListener iBannerCloseListener = this.mBannerCloseListener;
        if (iBannerCloseListener != null) {
            iBannerCloseListener.close();
        }
    }

    public void reportShowOverEvent() {
        if (!this.mHasReportShowOver && this.mBannerAd != null) {
            this.mHasReportShowOver = true;
            bannerAdShowOverEvent();
        }
    }

    public void bannerAdShowOverEvent() {
        AdLog.Log log = AdLog.get(this.mBannerAd);
        log.tag("game_ad");
        log.label("show_over");
        log.refer("bannner");
        log.sendV1(this.mActivity);
    }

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

    public void unbind() {
        BaseAd baseAd;
        if (BDAServiceManager.getService(IDownloadListener.class) != null && (baseAd = this.mBannerAd) != null && baseAd.isDownload()) {
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).unbind(this.mActivity, this.mBannerAd.getDownloadUrl(), this.mBannerAd);
        }
    }

    public void bindData() {
        int iDip2Px;
        C21472018tn.LIZIZ(this.mBannerAd);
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
        buildImageLayoutParams(height, iDip2Px);
        AdImageParams adImageParams = new AdImageParams(imageInfo.getUrl(), height, iDip2Px);
        this.mAdImageView.download(adImageParams, new C21473018tx(this, adImageParams, height, iDip2Px));
    }

    public void setBannerCloseListener(IBannerCloseListener iBannerCloseListener) {
        this.mBannerCloseListener = iBannerCloseListener;
    }

    public BannerAdView(Context context) {
        super(context);
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u1
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
            }
        };
        init(context);
    }

    public void setWidth(int i) {
        ImageInfo imageInfo;
        int width = this.mImageView.getWidth();
        if (width != 0) {
            buildImageLayoutParams(i, (int) (((this.mImageView.getHeight() * i) * 1.0d) / width));
            return;
        }
        this.mImageWidth = i;
        BaseAd baseAd = this.mBannerAd;
        if (baseAd == null || (imageInfo = baseAd.getImageInfo()) == null || imageInfo.getWidth() <= 0 || imageInfo.getWidth() <= 0) {
            return;
        }
        buildImageLayoutParams(i, (int) (((imageInfo.getHeight() * 1.0d) * this.mImageWidth) / imageInfo.getWidth()));
    }

    public void init(Context context) {
        this.mIsDyStyle = FlavorUtils.isAweme();
        Activity activity = (Activity) context;
        this.mActivity = activity;
        IAdImageView iAdImageViewCreateAdImageView = AdImageDependCompatKt.createAdImageView(activity);
        this.mAdImageView = iAdImageViewCreateAdImageView;
        this.mImageView = iAdImageViewCreateAdImageView.getView();
        ImageView imageView = new ImageView(this.mActivity);
        this.mCloseView = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.mCloseView.setImageResource(R.drawable.__res_0x7f081cc1);
        int iDip2Px = (int) UIUtils.dip2Px(this.mActivity, 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDip2Px, iDip2Px);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.mActivity, 3.0f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(this.mActivity, 3.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCloseView, layoutParams);
        TextView textView = new TextView(this.mActivity);
        this.mLabel = textView;
        textView.setTextSize(1, 10.0f);
        this.mLabel.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ccffffff"));
        this.mLabel.setBackgroundResource(R.drawable.__res_0x7f081cbe);
        this.mLabel.setGravity(17);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(this.mActivity, 30.0f), (int) UIUtils.dip2Px(this.mActivity, 14.0f));
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLabel, layoutParams2);
        this.mImageMaxHeight = (int) UIUtils.dip2Px(this.mActivity, 107.0f);
        this.mImageMinHeight = (int) UIUtils.dip2Px(this.mActivity, 72.0f);
        addView(this.mImageView);
        addView(this.mCloseView);
        addView(this.mLabel);
        this.mCloseView.setVisibility(4);
        this.mLabel.setVisibility(4);
    }

    public BannerAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u1
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
            }
        };
        init(context);
    }

    public void buildImageLayoutParams(int i, int i2) {
        View view;
        if (i > 0 && i2 > 0 && (view = this.mImageView) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i, i2);
            } else {
                layoutParams.width = i;
                layoutParams.height = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mImageView, layoutParams);
        }
    }

    public static boolean com_ss_android_excitingvideo_BannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BannerAdView bannerAdView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bannerAdView.com_ss_android_excitingvideo_BannerAdView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bannerAdView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.BannerAdView", "com_ss_android_excitingvideo_BannerAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.18sq, com.ss.android.excitingvideo.network.BaseRequest] */
    public void createBannerAd(ExcitingAdParamsModel excitingAdParamsModel, BannerAdListener bannerAdListener) {
        if (excitingAdParamsModel != null) {
            this.mListener = bannerAdListener;
            if (excitingAdParamsModel.isNeedHide()) {
                hide();
            }
            final BaseRequestModel baseRequestModel = new BaseRequestModel(excitingAdParamsModel);
            final ?? r2 = new BaseRequest(baseRequestModel) { // from class: X.18sq
                @Override // com.ss.android.excitingvideo.network.BaseRequest
                public final void handleParams() {
                }

                @Override // com.ss.android.excitingvideo.network.BaseRequest
                public final String subUrl() {
                    return "banner/";
                }

                @Override // com.ss.android.excitingvideo.network.BaseRequest
                public final BaseAd convertJson2AdObject(JSONObject jSONObject) {
                    return new BaseAd(jSONObject);
                }
            };
            final boolean zIsPreload = excitingAdParamsModel.isPreload();
            r2.setAdRequestListener(new IAdRequestListener() { // from class: X.18tz
                @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                public final void success(List<BaseAd> list, Response response) throws JSONException {
                    if (list != null && list.size() > 0) {
                        this.LIZJ.resetShowAndOverFlag();
                        this.LIZJ.unbind();
                        this.LIZJ.mBannerAd = list.get(0);
                        this.LIZJ.bindData();
                        ExcitingSdkMonitorUtils.monitorAdRequest(r2, 1, 0, null, this.LIZJ.mBannerAd, list.size(), 2, zIsPreload);
                    }
                }

                @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                public final void error(int i, String str, JSONObject jSONObject, Response response) throws JSONException {
                    BannerAdListener bannerAdListener2 = this.LIZJ.mListener;
                    if (bannerAdListener2 != null) {
                        bannerAdListener2.error(i, str);
                    }
                    ExcitingSdkMonitorUtils.monitorAdRequestError(r2, i, str, jSONObject, 2, false);
                }
            });
            r2.execute();
            return;
        }
        throw new NullPointerException("adParamsModel is not allow to null");
    }

    public BannerAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDownloadStatus = new IDownloadStatus() { // from class: X.18u1
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo adDownloadInfo) {
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
            }
        };
        init(context);
    }

    public void createBannerAd(String str, ExcitingAdParamsModel excitingAdParamsModel, BannerAdListener bannerAdListener) {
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
        builder.setAdFrom("game");
        builder.setCreatorId(str);
        builder.setGroupId(groupId);
        builder.isNeedHide(zIsNeedHide);
        createBannerAd(builder.build(), bannerAdListener);
    }
}
