package com.tt.miniapp.video.plugin.feature.toolbar;

import X.C0XNL;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes30.dex */
public class CenterToolbarLayout extends BaseVideoToolbar implements View.OnClickListener {
    public boolean mIsFullScreen;
    public boolean mIsPlaying;
    public ImageView mPlayPauseBtn;
    public boolean mShowReplayButton;
    public CenterBarUIListener mUIListener;

    public interface CenterBarUIListener {
        void onPlayOrPauseClick(boolean z, boolean z2);
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getLayoutId(Bundle bundle) {
        return R.layout.__res_0x7f0d2502;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getRootId() {
        return R.id.zej;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void reset() {
        super.reset();
        updatePlayBtnShowState(false, false);
    }

    public int getPlayPauseResId() {
        if (this.mIsPlaying) {
            return R.drawable.__res_0x7f0846a9;
        }
        if (this.mShowReplayButton) {
            return R.drawable.__res_0x7f0846ab;
        }
        return R.drawable.__res_0x7f0846aa;
    }

    public void setUIListener(CenterBarUIListener centerBarUIListener) {
        this.mUIListener = centerBarUIListener;
    }

    public void setFullScreen(boolean z) {
        if (this.mIsFullScreen == z) {
            return;
        }
        this.mIsFullScreen = z;
        updatePlayBtnShowState(this.mIsPlaying, this.mShowReplayButton);
    }

    public void com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout__onClick$___twin___(View view) {
        CenterBarUIListener centerBarUIListener;
        if (view.getId() == R.id.nr8 && (centerBarUIListener = this.mUIListener) != null) {
            centerBarUIListener.onPlayOrPauseClick(!this.mIsPlaying, this.mShowReplayButton);
        }
    }

    public void setCenterPlayVisibility(boolean z) {
        int i = 0;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCenterPlayBtnVisibility: ");
            sb.append(z);
            BdpLogger.d("video_CenterToolbarLayout", StringBuilderCache.release(sb));
        }
        ImageView imageView = this.mPlayPauseBtn;
        if (!z) {
            i = 8;
        }
        UIUtils.setViewVisibility(imageView, i);
    }

    public void updatePlayBtnShowState(boolean z, boolean z2) {
        this.mShowReplayButton = z2;
        this.mIsPlaying = z;
        ImageView imageView = this.mPlayPauseBtn;
        if (imageView != null) {
            imageView.setImageResource(getPlayPauseResId());
        }
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CenterToolbarLayout centerToolbarLayout, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(centerToolbarLayout, view);
        } else {
            OperateMonitor.onClick(view, centerToolbarLayout.getClass().getName());
            com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(centerToolbarLayout, view);
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        super.initView(context, viewGroup);
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nr8);
        this.mPlayPauseBtn = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CenterToolbarLayout centerToolbarLayout, View view) {
        String simpleName;
        centerToolbarLayout.com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(centerToolbarLayout.toString());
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
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.CenterToolbarLayout", "com_tt_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
