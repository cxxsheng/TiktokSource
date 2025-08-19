package com.tt.miniapp.video.plugin.feature.toolbar;

import X.C0XNL;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.util.VideoUtils;
import defpackage.v2;

/* loaded from: classes30.dex */
public class TopToolbarLayout extends BaseVideoToolbar implements View.OnClickListener {
    public ImageView mFullScreenBackBtn;
    public boolean mIsFullScreen;
    public boolean mIsShowCastBtn;
    public TopBarUIListener mUIListener;
    public ImageView mVideoCast;

    public interface TopBarUIListener {
        void onDeviceCastBtnClick();

        void onFullScreenBackClick();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getRootId() {
        return R.id.nsk;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public boolean isFullScreen() {
        return this.mIsFullScreen;
    }

    public void updateUIStatus() {
        int i;
        ImageView imageView = this.mFullScreenBackBtn;
        int i2 = 0;
        if (this.mIsFullScreen) {
            i = 0;
        } else {
            i = 4;
        }
        UIUtils.setViewVisibility(imageView, i);
        ImageView imageView2 = this.mVideoCast;
        if (!this.mIsShowCastBtn) {
            i2 = 4;
        }
        UIUtils.setViewVisibility(imageView2, i2);
    }

    public void setUIListener(TopBarUIListener topBarUIListener) {
        this.mUIListener = topBarUIListener;
    }

    public void setFullScreen(boolean z) {
        this.mIsFullScreen = z;
        updateUIStatus();
    }

    public void setIsShowCastBtn(boolean z) {
        this.mIsShowCastBtn = z;
        updateUIStatus();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getLayoutId(Bundle bundle) {
        int i = bundle.getInt("orientation");
        if (!bundle.getBoolean("fullscreen")) {
            return R.layout.__res_0x7f0d250c;
        }
        if (i == 1) {
            return R.layout.__res_0x7f0d250e;
        }
        return R.layout.__res_0x7f0d250d;
    }

    public void com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout__onClick$___twin___(View view) {
        TopBarUIListener topBarUIListener;
        int id = view.getId();
        if (id == R.id.nrv) {
            InputMethodUtil.hideSoftKeyboard(VideoUtils.getViewAttachedActivity(this.mRootView));
            TopBarUIListener topBarUIListener2 = this.mUIListener;
            if (topBarUIListener2 != null) {
                topBarUIListener2.onFullScreenBackClick();
                return;
            }
            return;
        }
        if (id != R.id.q8l || (topBarUIListener = this.mUIListener) == null) {
            return;
        }
        topBarUIListener.onDeviceCastBtnClick();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(TopToolbarLayout topToolbarLayout, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(topToolbarLayout, view);
        } else {
            OperateMonitor.onClick(view, topToolbarLayout.getClass().getName());
            com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(topToolbarLayout, view);
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        super.initView(context, viewGroup);
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nrv);
        this.mFullScreenBackBtn = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8l);
        this.mVideoCast = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
        updateUIStatus();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(TopToolbarLayout topToolbarLayout, View view) {
        String simpleName;
        topToolbarLayout.com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(topToolbarLayout.toString());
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
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.TopToolbarLayout", "com_tt_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void changeView(Context context, ViewGroup viewGroup, Bundle bundle) {
        super.changeView(context, viewGroup, bundle);
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nrv);
        this.mFullScreenBackBtn = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8l);
        this.mVideoCast = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
    }
}
