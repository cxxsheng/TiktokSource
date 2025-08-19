package com.tt.miniapp.video.plugin.feature.toolbar.v2;

import X.C0XNL;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RightToolbarLayout extends BaseVideoToolbar implements View.OnClickListener {
    public boolean mIsFullScreen;
    public boolean mIsShowMoreBtn;
    public ImageView mLockBtn;
    public boolean mLockState;
    public ImageView mShowMoreBtn;
    public RightToolbarCallback rightToolbarCallback;

    public interface RightToolbarCallback {
        void onLock(boolean z, boolean z2);

        void onShowMore();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getRootId() {
        return R.id._4it_res_0x7f0ac60c;
    }

    public final boolean onBackPressed() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final RightToolbarCallback getRightToolbarCallback() {
        return this.rightToolbarCallback;
    }

    private final void updateUIStatus() {
        int i;
        if (this.mLockState) {
            ImageView imageView = this.mLockBtn;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08472b);
            }
        } else {
            ImageView imageView2 = this.mLockBtn;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f084733);
            }
        }
        ImageView imageView3 = this.mShowMoreBtn;
        if (this.mIsShowMoreBtn) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(imageView3, i);
    }

    public final void setRightToolbarCallback(RightToolbarCallback rightToolbarCallback) {
        this.rightToolbarCallback = rightToolbarCallback;
    }

    public final void setScreenLockState(boolean z) {
        this.mLockState = z;
        updateUIStatus();
    }

    public final void setShowMoreVisibility(boolean z) {
        this.mIsShowMoreBtn = z;
        updateUIStatus();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void setVisible(boolean z) {
        if (this.mIsFullScreen) {
            super.setVisible(z);
        } else {
            super.setVisible(false);
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getLayoutId(Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.getInt("orientation") == 1) {
            return R.layout.__res_0x7f0d250b;
        }
        return R.layout.__res_0x7f0d250a;
    }

    public final void setFullScreen(boolean z) {
        this.mIsFullScreen = z;
        if (!z) {
            this.mLockState = false;
            RightToolbarCallback rightToolbarCallback = this.rightToolbarCallback;
            if (rightToolbarCallback != null) {
                rightToolbarCallback.onLock(false, false);
            }
        }
        updateUIStatus();
    }

    public final void setScreenLockVisibility(boolean z) {
        int i;
        ImageView imageView = this.mLockBtn;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        updateUIStatus();
    }

    public void com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout__onClick$___twin___(View view) {
        Integer numValueOf;
        RightToolbarCallback rightToolbarCallback;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.q8p) {
                this.mLockState = !this.mLockState;
                updateUIStatus();
                RightToolbarCallback rightToolbarCallback2 = this.rightToolbarCallback;
                if (rightToolbarCallback2 != null) {
                    rightToolbarCallback2.onLock(this.mLockState, true);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != R.id.q8s || (rightToolbarCallback = this.rightToolbarCallback) == null) {
                return;
            }
            rightToolbarCallback.onShowMore();
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        super.initView(context, viewGroup);
        innerInitView(context, viewGroup);
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RightToolbarLayout rightToolbarLayout, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(rightToolbarLayout, view);
        } else {
            OperateMonitor.onClick(view, rightToolbarLayout.getClass().getName());
            com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(rightToolbarLayout, view);
        }
    }

    private final void innerInitView(Context context, ViewGroup viewGroup) {
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8p);
        this.mLockBtn = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8s);
        this.mShowMoreBtn = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
        updateUIStatus();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RightToolbarLayout rightToolbarLayout, View view) {
        String simpleName;
        rightToolbarLayout.com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(rightToolbarLayout.toString());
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
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.RightToolbarLayout", "com_tt_miniapp_video_plugin_feature_toolbar_v2_RightToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void changeView(Context context, ViewGroup viewGroup, Bundle bundle) {
        super.changeView(context, viewGroup, bundle);
        innerInitView(context, viewGroup);
    }
}
