package com.tt.miniapp.video.plugin.feature.poster;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.secure.HttpSecureControlResult;
import com.tt.miniapp.secure.HttpSecureController;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import com.tt.miniapp.video.plugin.base.IVideoPluginHost;
import com.tt.miniapp.video.plugin.feature.poster.PosterImageView;
import com.tt.miniapp.video.plugin.feature.poster.PosterLayoutImageRequest;
import com.tt.miniapp.video.report.VideoReportLogic;
import defpackage.v2;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class PosterLayout {
    public boolean mHidePosterPlay;
    public IVideoPluginHost mHost;
    public boolean mIsFullscreen;
    public boolean mPostPlayEnableShow;
    public int mPosterHeight;
    public PosterImageView mPosterImageIv;
    public ImageView mPosterPlayIv;
    public String mPosterSize;
    public String mPosterUrl;
    public int mPosterWidth;
    public View mRootView;
    public PosterUIListener mUIListener;
    public boolean videoStarted;
    public boolean mLoading = true;
    public PosterLayoutImageRequest imageRequest = new PosterLayoutImageRequest();

    public interface ImageViewSizeChangedCallback {
        void onSizeChanged();
    }

    /* loaded from: classes23.dex */
    public interface PosterUIListener {
        void onPlayClick(View view);
    }

    public void reset() {
        if (this.mHidePosterPlay) {
            this.mHidePosterPlay = false;
            updatePostPlayVisible();
        }
    }

    private void updatePostPlayVisible() {
        if (!this.mLoading && this.mPostPlayEnableShow && !this.mHidePosterPlay) {
            UIUtils.setViewVisibility(this.mPosterPlayIv, 0);
        } else {
            UIUtils.setViewVisibility(this.mPosterPlayIv, 4);
        }
    }

    public boolean usePosterImagePrefetch() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_poster_preload");
        if (settingJson == null) {
            return false;
        }
        return settingJson.optBoolean("native_poster_use_cache", false);
    }

    private void reportLoadImageFailed() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_PosterLayout", "poster load fail");
        }
        IVideoPluginHost iVideoPluginHost = this.mHost;
        if (iVideoPluginHost != null) {
            iVideoPluginHost.getEventsSubscriber().onEvent(new VideoEvents.OnVideoPosterLoad("fail", System.currentTimeMillis()));
        }
    }

    public void setUIListener(PosterUIListener posterUIListener) {
        this.mUIListener = posterUIListener;
    }

    public void setVideoStarted(boolean z) {
        this.videoStarted = z;
    }

    public void setFullscreen(boolean z) {
        if (this.mIsFullscreen == z) {
            return;
        }
        this.mIsFullscreen = z;
    }

    public void invalidate(VideoReportLogic videoReportLogic) {
        View view = this.mRootView;
        if (view != null && view.getVisibility() == 0) {
            setBackgroundUrl("", this.mPosterUrl, this.mPosterSize, true, videoReportLogic);
        }
    }

    public void setLoading(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLoading: ");
            sb.append(z);
            BdpLogger.d("video_PosterLayout", StringBuilderCache.release(sb));
        }
        this.mLoading = z;
        updatePostPlayVisible();
    }

    public void setPostPlayEnableShow(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPosterPlayEnableShow: ");
            sb.append(z);
            BdpLogger.d("video_PosterLayout", StringBuilderCache.release(sb));
        }
        this.mPostPlayEnableShow = z;
        updatePostPlayVisible();
    }

    public void setVisible(boolean z) {
        int i = 0;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set poster view visible: ");
            sb.append(z);
            BdpLogger.d("video_PosterLayout", StringBuilderCache.release(sb));
        }
        View view = this.mRootView;
        if (!z) {
            i = 4;
        }
        UIUtils.setViewVisibility(view, i);
        if (!z) {
            this.mHidePosterPlay = true;
            updatePostPlayVisible();
        }
    }

    private void reportLoadImageSuccess(VideoReportLogic videoReportLogic) {
        IVideoPluginHost iVideoPluginHost;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_PosterLayout", "poster load success");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (videoReportLogic != null && videoReportLogic.getNaVideoInfo().posterShowTs.compareAndSet(0L, jCurrentTimeMillis) && (iVideoPluginHost = this.mHost) != null) {
            iVideoPluginHost.getEventsSubscriber().onEvent(new VideoEvents.OnVideoPosterLoad("success", videoReportLogic.getNaVideoInfo().posterShowTs.get()));
        }
    }

    private void observeImageViewSizeChanged(final boolean z, final ImageViewSizeChangedCallback imageViewSizeChangedCallback) {
        PosterImageView posterImageView = this.mPosterImageIv;
        if (posterImageView != null) {
            posterImageView.setSizeChangedListener(new PosterImageView.ImageViewSizeChangedListener() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayout.5
                public long startTime = SystemClock.elapsedRealtime();

                @Override // com.tt.miniapp.video.plugin.feature.poster.PosterImageView.ImageViewSizeChangedListener
                public void onSizeChanged(int i, int i2, int i3, int i4) {
                    if (SystemClock.elapsedRealtime() - this.startTime > PageSessionHandleDelay.DEFAULT) {
                        PosterLayout.this.mPosterImageIv.setSizeChangedListener(null);
                        return;
                    }
                    if ((i != 0 && i != PosterLayout.this.mPosterWidth) || (i2 != 0 && i2 != PosterLayout.this.mPosterHeight)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("observeImageViewSizeChanged, width = ");
                        sb.append(i);
                        sb.append(", height = ");
                        sb.append(i2);
                        BdpLogger.i("video_PosterLayout", StringBuilderCache.release(sb));
                        PosterLayout posterLayout = PosterLayout.this;
                        posterLayout.mPosterWidth = i;
                        posterLayout.mPosterHeight = i2;
                        imageViewSizeChangedCallback.onSizeChanged();
                        if (!z) {
                            PosterLayout.this.mPosterImageIv.setSizeChangedListener(null);
                        }
                    }
                }
            });
        }
    }

    private void updatePostImageView(String str, Bitmap bitmap) {
        if (this.mPosterImageIv == null) {
            return;
        }
        if (bitmap == null) {
            setVisible(false);
            return;
        }
        if (Objects.equals(str, "cover")) {
            this.mPosterImageIv.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else if (Objects.equals(str, "fill")) {
            this.mPosterImageIv.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            this.mPosterImageIv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        this.mPosterImageIv.setImageBitmap(bitmap);
    }

    public void showPosterImage(final String str, final VideoReportLogic videoReportLogic) {
        if (this.mPosterUrl != null && this.mPosterImageIv != null) {
            if (!this.videoStarted) {
                setVisible(true);
            }
            final BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(this.mPosterUrl));
            bdpLoadImageOptions.into(this.mPosterImageIv);
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayout.3
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onSuccess() {
                    IVideoPluginHost iVideoPluginHost;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("video_PosterLayout", "poster load success");
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    VideoReportLogic videoReportLogic2 = videoReportLogic;
                    if (videoReportLogic2 != null && videoReportLogic2.getNaVideoInfo().posterShowTs.compareAndSet(0L, jCurrentTimeMillis) && (iVideoPluginHost = PosterLayout.this.mHost) != null) {
                        iVideoPluginHost.getEventsSubscriber().onEvent(new VideoEvents.OnVideoPosterLoad("success", videoReportLogic.getNaVideoInfo().posterShowTs.get()));
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onFail(Exception exc) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("video_PosterLayout", "poster load fail");
                    }
                    BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayout.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            PosterLayout.this.setVisible(false);
                        }
                    });
                    IVideoPluginHost iVideoPluginHost = PosterLayout.this.mHost;
                    if (iVideoPluginHost != null) {
                        iVideoPluginHost.getEventsSubscriber().onEvent(new VideoEvents.OnVideoPosterLoad("fail", System.currentTimeMillis()));
                    }
                }
            });
            int iHashCode = str.hashCode();
            if (iHashCode != 3143043) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612) {
                        str.equals("contain");
                    }
                } else if (str.equals("cover")) {
                    bdpLoadImageOptions.isCenterCrop = true;
                }
                bdpLoadImageOptions.isCenterInside = true;
            } else if (!str.equals("fill")) {
                bdpLoadImageOptions.isCenterInside = true;
            } else {
                bdpLoadImageOptions.isFitXY = true;
            }
            bdpLoadImageOptions.clearTag = true;
            this.mPosterWidth = this.mPosterImageIv.getWidth();
            int height = this.mPosterImageIv.getHeight();
            this.mPosterHeight = height;
            bdpLoadImageOptions.resize(this.mPosterWidth, height);
            if (this.mPosterWidth != 0 && this.mPosterHeight != 0) {
                if (usePosterImagePrefetch()) {
                    loadAndUpdateImageView(videoReportLogic, this.mPosterUrl, str, new Size(this.mPosterWidth, this.mPosterHeight));
                } else {
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.mRootView.getContext(), bdpLoadImageOptions);
                }
            }
            observeImageViewSizeChanged(true, new ImageViewSizeChangedCallback() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayout.4
                @Override // com.tt.miniapp.video.plugin.feature.poster.PosterLayout.ImageViewSizeChangedCallback
                public void onSizeChanged() {
                    BdpLoadImageOptions bdpLoadImageOptions2 = bdpLoadImageOptions;
                    PosterLayout posterLayout = PosterLayout.this;
                    bdpLoadImageOptions2.resize(posterLayout.mPosterWidth, posterLayout.mPosterHeight);
                    if (PosterLayout.this.usePosterImagePrefetch()) {
                        PosterLayout posterLayout2 = PosterLayout.this;
                        VideoReportLogic videoReportLogic2 = videoReportLogic;
                        String str2 = posterLayout2.mPosterUrl;
                        String str3 = str;
                        PosterLayout posterLayout3 = PosterLayout.this;
                        posterLayout2.loadAndUpdateImageView(videoReportLogic2, str2, str3, new Size(posterLayout3.mPosterWidth, posterLayout3.mPosterHeight));
                        return;
                    }
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(PosterLayout.this.mRootView.getContext(), bdpLoadImageOptions);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$loadAndUpdateImageView$2(String str, Bitmap bitmap, Flow flow) {
        updatePostImageView(str, bitmap);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadAndUpdateImageView$1(VideoReportLogic videoReportLogic, PosterLayoutImageRequest.PosterLayoutImageResponse posterLayoutImageResponse, Flow flow) {
        if (posterLayoutImageResponse != null && posterLayoutImageResponse.bitmap != null) {
            videoReportLogic.getNaVideoInfo().posterSourceType = posterLayoutImageResponse.sourceType;
            reportLoadImageSuccess(videoReportLogic);
        } else {
            reportLoadImageFailed();
            if (posterLayoutImageResponse == null) {
                return null;
            }
        }
        return posterLayoutImageResponse.bitmap;
    }

    public void initView(Context context, ViewGroup viewGroup, IVideoPluginHost iVideoPluginHost) throws Throwable {
        if (context != null && viewGroup != null) {
            this.mHost = iVideoPluginHost;
            View viewTakeVideoLayout = PreloadVideoMgr.INSTANCE.takeVideoLayout(R.layout.__res_0x7f0d2509);
            if (viewTakeVideoLayout != null) {
                viewGroup.addView(viewTakeVideoLayout);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2509, viewGroup, true);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zfq);
            this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.mPosterImageIv = (PosterImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.nr__res_0x7f0a5c57);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nr_);
            this.mPosterPlayIv = imageView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayout.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1__onClick$___twin___(View view) {
                    PosterUIListener posterUIListener = PosterLayout.this.mUIListener;
                    if (posterUIListener != null) {
                        posterUIListener.onPlayClick(null);
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.pos4.PosterLayout$1", "com_tt_miniapp_video_plugin_feature_poster_PosterLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public void setBackgroundUrl(String str, String str2, String str3, VideoReportLogic videoReportLogic) {
        setBackgroundUrl(str, str2, str3, false, videoReportLogic);
    }

    public void setBackgroundUrl(String str, String str2, boolean z, VideoReportLogic videoReportLogic) {
        setBackgroundUrl(str, str2, this.mPosterSize, z, videoReportLogic);
    }

    public void loadAndUpdateImageView(final VideoReportLogic videoReportLogic, String str, final String str2, final Size size) {
        if (videoReportLogic != null && str != null) {
            final Uri uri = Uri.parse(str);
            Chain<Object> chainCreate = Chain.create();
            chainCreate.runOnIO();
            Chain map = chainCreate.map(new ICnCall() { // from class: X.1CBq
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object obj, Flow flow) {
                    return this.LIZ.lambda$loadAndUpdateImageView$0(videoReportLogic, uri, size, obj, flow);
                }
            }).map((ICnCall<N, N>) new ICnCall() { // from class: X.1CBr
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object obj, Flow flow) {
                    return this.LIZ.lambda$loadAndUpdateImageView$1(videoReportLogic, (PosterLayoutImageRequest.PosterLayoutImageResponse) obj, flow);
                }
            });
            map.runOnMain();
            map.map(new ICnCall() { // from class: X.1CBs
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object obj, Flow flow) {
                    return this.LIZ.lambda$loadAndUpdateImageView$2(str2, (Bitmap) obj, flow);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ PosterLayoutImageRequest.PosterLayoutImageResponse lambda$loadAndUpdateImageView$0(VideoReportLogic videoReportLogic, Uri uri, Size size, Object obj, Flow flow) {
        return this.imageRequest.getBitmapFromCache(videoReportLogic.getAppContext(), uri, videoReportLogic.getPageUrl(), size);
    }

    public void setBackgroundUrl(String str, String str2, final String str3, boolean z, final VideoReportLogic videoReportLogic) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBackgroundUrl: ");
        sb.append(str2);
        sb.append(", posterSize: ");
        sb.append(str3);
        sb.append(", isInvalidate: ");
        sb.append(z);
        BdpLogger.i("video_PosterLayout", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str3)) {
            str3 = "contain";
        }
        HttpSecureControlResult httpSecureControlResultExecSecureControl = HttpSecureController.INSTANCE.execSecureControl(AppContextManager.getAppContextByAppId(str), str2, null, "video.poster");
        if (httpSecureControlResultExecSecureControl != null) {
            if (httpSecureControlResultExecSecureControl.shouldIntercept()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("http image url, block it, url: ");
                sb2.append(str2);
                BdpLogger.i("video_PosterLayout", StringBuilderCache.release(sb2));
                return;
            }
            if (httpSecureControlResultExecSecureControl.needAutoUpgradeHttps()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("auto upgrade https success, url: ");
                sb3.append(str2);
                BdpLogger.i("video_PosterLayout", StringBuilderCache.release(sb3));
                str2 = httpSecureControlResultExecSecureControl.getAutoUpgradedUrl();
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            if (!z && str2.equals(this.mPosterUrl) && str3.equals(this.mPosterSize)) {
                if (this.mPosterImageIv != null) {
                    observeImageViewSizeChanged(false, new ImageViewSizeChangedCallback() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayout.2
                        @Override // com.tt.miniapp.video.plugin.feature.poster.PosterLayout.ImageViewSizeChangedCallback
                        public void onSizeChanged() {
                            PosterLayout.this.showPosterImage(str3, videoReportLogic);
                        }
                    });
                    return;
                }
                return;
            } else {
                this.mPosterUrl = str2;
                this.mPosterSize = str3;
                showPosterImage(str3, videoReportLogic);
                return;
            }
        }
        this.mPosterUrl = str2;
        setVisible(false);
    }
}
