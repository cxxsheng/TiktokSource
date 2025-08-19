package com.tt.miniapp.video.plugin.feature.loading;

import X.C0XNL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapp.util.VideoUtils;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import com.tt.miniapp.video.view.widget.RotateImageView;
import defpackage.v2;

/* loaded from: classes23.dex */
public class VideoLoadingLayout {
    public ImageView mFullscreenBackBtn;
    public boolean mIsFullscreen;
    public boolean mIsInSmallSize;
    public boolean mIsSmallSizeBeforeFullScreen;
    public RotateImageView mLoadingLayout;
    public boolean mNetIsAvailableWhenShowRetry;
    public TextView mRetryBtn;
    public TextView mRetryTips;
    public View mRetryView;
    public View mRootView;
    public LoadingUIListener mUIListener;

    public interface LoadingUIListener {
        void onFullscreenBackClick();

        void onRetryClick();
    }

    private int getRetryTipsResId(boolean z, boolean z2) {
        return z ? z2 ? R.string.__res_0x7f115b4f : R.string.__res_0x7f115b51 : z2 ? R.string.__res_0x7f115b4e : R.string.__res_0x7f115b50;
    }

    public void updateUi() {
        if (this.mIsFullscreen) {
            updateLoadingLayout(60, R.drawable.__res_0x7f08472a);
            updateRetryTips(18);
            updateRetryTips(false);
            updateRetryButton(18, R.drawable.__res_0x7f0846ad, 18);
            this.mFullscreenBackBtn.setVisibility(this.mRetryView.getVisibility());
            return;
        }
        updateLoadingLayout(44, R.drawable.__res_0x7f084729);
        updateRetryTips(14);
        updateRetryTips(this.mIsSmallSizeBeforeFullScreen);
        updateRetryButton(14, R.drawable.__res_0x7f0846ac, 14);
        this.mFullscreenBackBtn.setVisibility(8);
    }

    public void setIsInSmallSize(boolean z) {
        this.mIsInSmallSize = z;
    }

    public void setUIListener(LoadingUIListener loadingUIListener) {
        this.mUIListener = loadingUIListener;
    }

    private void updateRetryTips(int i) {
        TextView textView = this.mRetryTips;
        if (textView == null) {
            return;
        }
        textView.setTextSize(2, i);
    }

    public void setFullscreen(boolean z) {
        if (z) {
            this.mIsSmallSizeBeforeFullScreen = this.mIsInSmallSize;
        }
        this.mIsFullscreen = z;
        updateUi();
    }

    public void updateRetryTips(boolean z) {
        int i;
        View view = this.mRetryView;
        if (view != null && view.getVisibility() == 0) {
            this.mRetryTips.setText(getRetryTipsResId(z, this.mNetIsAvailableWhenShowRetry));
            TextView textView = this.mRetryBtn;
            if (this.mRetryView.getVisibility() == 0 && !z) {
                i = 0;
            } else {
                i = 8;
            }
            UIUtils.setViewVisibility(textView, i);
        }
    }

    public void showLoading(boolean z) {
        int i = 0;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_VideoLoadingLayout", "showLoading ", Boolean.valueOf(z));
        }
        UIUtils.setViewVisibility(this.mRetryView, 4);
        if (z) {
            UIUtils.setViewVisibility(this.mLoadingLayout, 0);
            RotateImageView rotateImageView = this.mLoadingLayout;
            if (rotateImageView != null) {
                rotateImageView.startAnimation();
            }
        } else {
            UIUtils.setViewVisibility(this.mLoadingLayout, 4);
            RotateImageView rotateImageView2 = this.mLoadingLayout;
            if (rotateImageView2 != null) {
                rotateImageView2.stopAnimation();
            }
        }
        View view = this.mRootView;
        if (!z) {
            i = 4;
        }
        UIUtils.setViewVisibility(view, i);
    }

    private void updateLoadingLayout(int i, int i2) {
        RotateImageView rotateImageView = this.mLoadingLayout;
        if (rotateImageView == null) {
            return;
        }
        Context context = rotateImageView.getContext();
        ViewGroup.LayoutParams layoutParams = this.mLoadingLayout.getLayoutParams();
        if (layoutParams != null) {
            float f = i;
            layoutParams.width = (int) UIUtils.dip2Px(context, f);
            layoutParams.height = (int) UIUtils.dip2Px(context, f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLoadingLayout, layoutParams);
        }
        this.mLoadingLayout.setImageResource(i2);
    }

    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        if (context != null && viewGroup != null) {
            View viewTakeVideoLayout = PreloadVideoMgr.INSTANCE.takeVideoLayout(R.layout.__res_0x7f0d2506);
            if (viewTakeVideoLayout != null) {
                viewGroup.addView(viewTakeVideoLayout);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2506, viewGroup, true);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nr0);
            this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.mLoadingLayout = (RotateImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.nr1);
            this.mFullscreenBackBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8o);
            this.mRetryTips = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nsa);
            this.mRetryBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nr__res_0x7f0a5c5a);
            this.mRetryView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nr2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mFullscreenBackBtn, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1__onClick$___twin___(View view) {
                    InputMethodUtil.hideSoftKeyboard(VideoUtils.getViewAttachedActivity(VideoLoadingLayout.this.mRootView));
                    VideoLoadingLayout videoLoadingLayout = VideoLoadingLayout.this;
                    if (videoLoadingLayout.mUIListener != null) {
                        videoLoadingLayout.mFullscreenBackBtn.setVisibility(8);
                        VideoLoadingLayout.this.mUIListener.onFullscreenBackClick();
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.loa5.VideoLoadingLayout$1", "com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRetryView, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2__onClick$___twin___(View view) {
                    LoadingUIListener loadingUIListener = VideoLoadingLayout.this.mUIListener;
                    if (loadingUIListener != null) {
                        loadingUIListener.onRetryClick();
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                        com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    anonymousClass2.com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.loa5.VideoLoadingLayout$2", "com_tt_miniapp_video_plugin_feature_loading_VideoLoadingLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            updateUi();
        }
    }

    public void showRetry(boolean z, boolean z2) {
        int i;
        int i2;
        boolean zIsAvailable = true;
        int i3 = 0;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_VideoLoadingLayout", "showRetry ", Boolean.valueOf(z));
        }
        View view = this.mRetryView;
        if (view != null) {
            zIsAvailable = NetStateManager.getLatestNetworkType(view.getContext()).isAvailable();
        }
        if (z) {
            this.mNetIsAvailableWhenShowRetry = zIsAvailable;
        }
        updateRetryTips(z2);
        int i4 = 4;
        UIUtils.setViewVisibility(this.mLoadingLayout, 4);
        View view2 = this.mRetryView;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        UIUtils.setViewVisibility(view2, i);
        TextView textView = this.mRetryBtn;
        if (this.mRetryView.getVisibility() == 0 && !z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        UIUtils.setViewVisibility(textView, i2);
        View view3 = this.mRootView;
        if (z) {
            i4 = 0;
        }
        UIUtils.setViewVisibility(view3, i4);
        ImageView imageView = this.mFullscreenBackBtn;
        if (!z || !this.mIsFullscreen) {
            i3 = 8;
        }
        UIUtils.setViewVisibility(imageView, i3);
    }

    private void updateRetryButton(int i, int i2, int i3) {
        TextView textView = this.mRetryBtn;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        ViewGroup.LayoutParams layoutParams = this.mRetryBtn.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(context, i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRetryBtn, layoutParams);
        }
        this.mRetryBtn.setTextSize(2, i);
        this.mRetryBtn.setBackgroundResource(i2);
    }
}
