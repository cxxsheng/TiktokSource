package com.tt.miniapp.video.plugin.feature.toolbar;

import X.C0XNL;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.util.VideoUtils;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class BottomToolbarLayout extends BaseVideoToolbar implements View.OnClickListener, VideoSpeedControlPanel.OnDismissListener {
    public boolean isMute;
    public View mBottomBarContainer;
    public ImageView mBottomPlayBtn;
    public View mBottomPlayStub;
    public TextView mCurTimeText;
    public int mCurrent;
    public int mDuration;
    public TextView mDurationText;
    public ImageView mFullScreenBtn;
    public View mFullScreenStub;
    public boolean mIsFullScreen;
    public boolean mIsPlaying;
    public ImageView mMuteStateIv;
    public int mOrientation;
    public TextView mResolutionBtn;
    public String mResolutionText;
    public SeekBar mSeekBar;
    public boolean mShowMuteBtn;
    public boolean mShowReplayButton;
    public boolean mShowResolutionBtn;
    public boolean mShowSpeedControlBtn;
    public TextView mSpeedTv;
    public TextView mTimeSpacer;
    public BottomBarUIListener mUIListener;
    public boolean visibleState;
    public String mTimeFormat = "%02d:%02d";
    public boolean mShowFullScreenBtn = true;
    public int mProgressBarColor = UserPublishActiveness.INVALID_VALUE;

    public interface BottomBarUIListener {
        void onFullScreenClick();

        void onMuteStateBtnClick(boolean z);

        void onPlayOrPauseClick(boolean z);

        void onProgressChanged(int i);

        void onResolutionClick();

        boolean onSeekBarTouchEvent(View view, MotionEvent motionEvent);

        void onSeekTo(int i, boolean z);

        void onSpeedControlClick();

        void onStartTrackingTouch();

        void onStopTrackingTouch(int i, int i2);

        void onVisibilityChanged(boolean z);
    }

    public static class SimpleBottomBarUIListener implements BottomBarUIListener {
        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onFullScreenClick() {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onMuteStateBtnClick(boolean z) {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onPlayOrPauseClick(boolean z) {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onProgressChanged(int i) {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onResolutionClick() {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public boolean onSeekBarTouchEvent(View view, MotionEvent motionEvent) {
            return false;
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onSeekTo(int i, boolean z) {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onSpeedControlClick() {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onStartTrackingTouch() {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onStopTrackingTouch(int i, int i2) {
        }

        @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
        public void onVisibilityChanged(boolean z) {
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getRootId() {
        return R.id.nrn;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel.OnDismissListener
    public void onDismiss() {
        this.mBottomBarContainer.setVisibility(0);
    }

    public int getPlayPauseResId() {
        if (this.mIsPlaying) {
            return R.drawable.__res_0x7f084728;
        }
        if (this.mShowReplayButton) {
            return R.drawable.__res_0x7f0846a6;
        }
        return R.drawable.__res_0x7f084727;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void reset() {
        SeekBar seekBar = this.mSeekBar;
        if (seekBar != null) {
            seekBar.setProgress(0);
            this.mSeekBar.setSecondaryProgress(0);
        }
        setVideoCurrent(0);
        updatePlayBtnShowState(false, false);
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public List<View> getCloneableViewList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mSeekBar);
        arrayList.add(this.mBottomPlayBtn);
        arrayList.add(this.mBottomPlayStub);
        arrayList.add(this.mFullScreenBtn);
        arrayList.add(this.mFullScreenStub);
        arrayList.add(this.mMuteStateIv);
        arrayList.add(this.mSpeedTv);
        arrayList.add(this.mDurationText);
        arrayList.add(this.mCurTimeText);
        arrayList.add(this.mBottomBarContainer);
        return arrayList;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void onRestoreChangeViewState() {
        int i;
        super.onRestoreChangeViewState();
        ImageView imageView = this.mBottomPlayBtn;
        if (imageView != null) {
            imageView.setImageResource(getPlayPauseResId());
        }
        ImageView imageView2 = this.mMuteStateIv;
        if (imageView2 != null) {
            if (this.isMute) {
                i = R.drawable.__res_0x7f08472c;
            } else {
                i = R.drawable.__res_0x7f084734;
            }
            imageView2.setImageResource(i);
        }
        setProgressBarColor(this.mProgressBarColor);
        setFullScreenVisibility(this.mShowFullScreenBtn);
    }

    private void setTimeSpacerVisibility() {
        TextView textView;
        String string;
        if (this.mTimeSpacer != null && (textView = this.mDurationText) != null && this.mCurTimeText != null) {
            String string2 = "";
            if (textView.getText() == null) {
                string = "";
            } else {
                string = this.mDurationText.getText().toString();
            }
            if (this.mCurTimeText.getText() != null) {
                string2 = this.mCurTimeText.getText().toString();
            }
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && this.mDurationText.getVisibility() == 0 && this.mCurTimeText.getVisibility() == 0) {
                this.mTimeSpacer.setVisibility(0);
            } else {
                this.mTimeSpacer.setVisibility(8);
            }
        }
    }

    public void updateUIStatus() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImageView imageView = this.mFullScreenBtn;
        int i6 = 0;
        if (this.mShowFullScreenBtn && !this.mIsFullScreen) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(imageView, i);
        View view = this.mFullScreenStub;
        if (this.mShowFullScreenBtn && !this.mIsFullScreen) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        UIUtils.setViewVisibility(view, i2);
        ImageView imageView2 = this.mMuteStateIv;
        if (this.mShowMuteBtn && this.mIsFullScreen) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView2.setVisibility(i3);
        if (this.mShowMuteBtn) {
            ImageView imageView3 = this.mMuteStateIv;
            if (this.isMute) {
                i5 = R.drawable.__res_0x7f08472d;
            } else {
                i5 = R.drawable.__res_0x7f084735;
            }
            imageView3.setImageResource(i5);
        }
        TextView textView = this.mSpeedTv;
        if (this.mShowSpeedControlBtn && this.mIsFullScreen && this.mOrientation != 1) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        textView.setVisibility(i4);
        TextView textView2 = this.mResolutionBtn;
        if (textView2 != null) {
            if (!this.mIsFullScreen || this.mOrientation == 1 || !this.mShowResolutionBtn) {
                i6 = 8;
            }
            textView2.setVisibility(i6);
            if (!TextUtils.isEmpty(this.mResolutionText)) {
                this.mResolutionBtn.setText(this.mResolutionText);
            }
        }
    }

    public void setUIListener(BottomBarUIListener bottomBarUIListener) {
        this.mUIListener = bottomBarUIListener;
    }

    public void setSpeedLabel(String str) {
        this.mSpeedTv.setText(str);
    }

    public void updateBuffer(int i) {
        SeekBar seekBar = this.mSeekBar;
        if (seekBar != null) {
            seekBar.setSecondaryProgress(i);
        }
    }

    public boolean outOfBuffer(int i) {
        SeekBar seekBar = this.mSeekBar;
        if (seekBar != null && i > seekBar.getSecondaryProgress()) {
            return true;
        }
        return false;
    }

    public void setProgress(int i) {
        this.mSeekBar.setProgress(VideoUtils.timeToPercent(i, this.mDuration));
    }

    public void setProgressBarColor(int i) {
        this.mProgressBarColor = i;
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) this.mSeekBar.getProgressDrawable()).findDrawableByLayerId(android.R.id.progress);
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setColorFilter(i, PorterDuff.Mode.SRC);
        }
    }

    public void setVideoCurrent(int i) {
        this.mCurrent = i;
        TextView textView = this.mCurTimeText;
        if (textView != null) {
            textView.setText(VideoUtils.formatTime(i, this.mTimeFormat));
        }
        setTimeSpacerVisibility();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void setVisible(boolean z) {
        BottomBarUIListener bottomBarUIListener;
        super.setVisible(z);
        if (z != this.visibleState && (bottomBarUIListener = this.mUIListener) != null) {
            bottomBarUIListener.onVisibilityChanged(z);
        }
        this.visibleState = z;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getLayoutId(Bundle bundle) {
        this.mOrientation = bundle.getInt("orientation");
        if (!bundle.getBoolean("fullscreen")) {
            return R.layout.__res_0x7f0d24ff;
        }
        if (this.mOrientation == 1) {
            return R.layout.__res_0x7f0d2501;
        }
        return R.layout.__res_0x7f0d2500;
    }

    public void setBottomPlayVisibility(boolean z) {
        int i;
        int i2 = 0;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBottomPlayVisibility: ");
            sb.append(z);
            BdpLogger.d("video_BottomToolbarLayout", StringBuilderCache.release(sb));
        }
        ImageView imageView = this.mBottomPlayBtn;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(imageView, i);
        View view = this.mBottomPlayStub;
        if (z) {
            i2 = 8;
        }
        UIUtils.setViewVisibility(view, i2);
    }

    public void setFullScreen(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFullScreen: ");
            sb.append(z);
            BdpLogger.d("video_BottomToolbarLayout", StringBuilderCache.release(sb));
        }
        this.mIsFullScreen = z;
        updateUIStatus();
    }

    public void setFullScreenVisibility(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFullScreenVisibility: ");
            sb.append(z);
            BdpLogger.d("video_BottomToolbarLayout", StringBuilderCache.release(sb));
        }
        this.mShowFullScreenBtn = z;
        updateUIStatus();
    }

    public void setProgressVisibility(boolean z) {
        int i;
        int i2;
        SeekBar seekBar = this.mSeekBar;
        int i3 = 0;
        if (seekBar != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            seekBar.setVisibility(i2);
        }
        TextView textView = this.mCurTimeText;
        if (textView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            textView.setVisibility(i);
        }
        TextView textView2 = this.mDurationText;
        if (textView2 != null) {
            if (!z) {
                i3 = 4;
            }
            textView2.setVisibility(i3);
        }
        setTimeSpacerVisibility();
    }

    public void setSpeedControlVisibility(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSpeedControlVisibility: ");
            sb.append(z);
            BdpLogger.d("video_BottomToolbarLayout", StringBuilderCache.release(sb));
        }
        this.mShowSpeedControlBtn = z;
        updateUIStatus();
    }

    public void setVideoDuration(int i) {
        String str;
        this.mDuration = i;
        if (i > 3600000) {
            str = "%d:%02d:%02d";
        } else {
            str = "%02d:%02d";
        }
        this.mTimeFormat = str;
        TextView textView = this.mDurationText;
        if (textView != null) {
            textView.setText(VideoUtils.formatTime(i, str));
        }
        setVideoCurrent(this.mCurrent);
        setTimeSpacerVisibility();
    }

    public void com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout__onClick$___twin___(View view) {
        BottomBarUIListener bottomBarUIListener;
        int id = view.getId();
        if (id == R.id.nrs) {
            InputMethodUtil.hideSoftKeyboard(VideoUtils.getViewAttachedActivity(this.mRootView));
            BottomBarUIListener bottomBarUIListener2 = this.mUIListener;
            if (bottomBarUIListener2 != null) {
                bottomBarUIListener2.onFullScreenClick();
                return;
            }
            return;
        }
        if (view.getId() == R.id.nro) {
            BottomBarUIListener bottomBarUIListener3 = this.mUIListener;
            if (bottomBarUIListener3 == null) {
                return;
            }
            bottomBarUIListener3.onPlayOrPauseClick(!this.mIsPlaying);
            return;
        }
        if (id == R.id.nr6) {
            BottomBarUIListener bottomBarUIListener4 = this.mUIListener;
            if (bottomBarUIListener4 == null) {
                return;
            }
            bottomBarUIListener4.onMuteStateBtnClick(this.isMute);
            return;
        }
        if (view.getId() == R.id.nsf) {
            BottomBarUIListener bottomBarUIListener5 = this.mUIListener;
            if (bottomBarUIListener5 == null) {
                return;
            }
            bottomBarUIListener5.onSpeedControlClick();
            return;
        }
        if (view.getId() != R.id.q8q || (bottomBarUIListener = this.mUIListener) == null) {
            return;
        }
        bottomBarUIListener.onResolutionClick();
    }

    public void setResolutionVisibilityAndText(boolean z, String str) {
        this.mShowResolutionBtn = z;
        this.mResolutionText = str;
        updateUIStatus();
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        super.initView(context, viewGroup);
        if (this.mRootView == null) {
            return;
        }
        innerInitView(context, viewGroup);
        updateUIStatus();
    }

    public void updatePlayBtnShowState(boolean z, boolean z2) {
        this.mShowReplayButton = z2;
        this.mIsPlaying = z;
        ImageView imageView = this.mBottomPlayBtn;
        if (imageView != null) {
            imageView.setImageResource(getPlayPauseResId());
        }
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BottomToolbarLayout bottomToolbarLayout, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bottomToolbarLayout, view);
        } else {
            OperateMonitor.onClick(view, bottomToolbarLayout.getClass().getName());
            com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bottomToolbarLayout, view);
        }
    }

    public void updateTime(int i, int i2) {
        setVideoDuration(i2);
        setVideoCurrent(i);
        SeekBar seekBar = this.mSeekBar;
        if (seekBar != null) {
            seekBar.setProgress(VideoUtils.timeToPercent(i, i2));
        }
    }

    public void setMuteState(boolean z, boolean z2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMuteState,showMuteBtn: ");
            sb.append(z);
            sb.append(" isMute: ");
            sb.append(z2);
            BdpLogger.d("video_BottomToolbarLayout", StringBuilderCache.release(sb));
        }
        this.mShowMuteBtn = z;
        if (z) {
            this.isMute = z2;
        }
        updateUIStatus();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BottomToolbarLayout bottomToolbarLayout, View view) {
        String simpleName;
        bottomToolbarLayout.com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(bottomToolbarLayout.toString());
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
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.BottomToolbarLayout", "com_tt_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void innerInitView(Context context, ViewGroup viewGroup) {
        this.mBottomPlayBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nro);
        this.mBottomPlayStub = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nrp);
        this.mCurTimeText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nsi);
        this.mSeekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nsc);
        this.mDurationText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nsh);
        this.mMuteStateIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nr6);
        this.mFullScreenBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nrs);
        this.mFullScreenStub = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nru);
        this.mBottomBarContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nsd);
        this.mSpeedTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.nsf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mFullScreenBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBottomPlayBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mMuteStateIv, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSpeedTv, this);
        this.mSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.1
            public int mLastSeekPercent;

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                this.mLastSeekPercent = seekBar.getProgress();
                BottomBarUIListener bottomBarUIListener = BottomToolbarLayout.this.mUIListener;
                if (bottomBarUIListener != null) {
                    bottomBarUIListener.onStartTrackingTouch();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                int progress = seekBar.getProgress();
                boolean zOutOfBuffer = BottomToolbarLayout.this.outOfBuffer(progress);
                BottomBarUIListener bottomBarUIListener = BottomToolbarLayout.this.mUIListener;
                if (bottomBarUIListener != null) {
                    bottomBarUIListener.onStopTrackingTouch(this.mLastSeekPercent, progress);
                }
                BottomToolbarLayout bottomToolbarLayout = BottomToolbarLayout.this;
                BottomBarUIListener bottomBarUIListener2 = bottomToolbarLayout.mUIListener;
                if (bottomBarUIListener2 != null) {
                    bottomBarUIListener2.onSeekTo((progress * bottomToolbarLayout.mDuration) / 100, zOutOfBuffer);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    BottomToolbarLayout bottomToolbarLayout = BottomToolbarLayout.this;
                    bottomToolbarLayout.setVideoCurrent((bottomToolbarLayout.mDuration * i) / 100);
                    BottomToolbarLayout bottomToolbarLayout2 = BottomToolbarLayout.this;
                    BottomBarUIListener bottomBarUIListener = bottomToolbarLayout2.mUIListener;
                    if (bottomBarUIListener != null) {
                        bottomBarUIListener.onProgressChanged((bottomToolbarLayout2.mDuration * i) / 100);
                    }
                }
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onProgressChanged: ");
                    sb.append(i);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" fromUser: ");
                    sb2.append(z);
                    BdpLogger.d("video_BottomToolbarLayout", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mSeekBar, new View.OnTouchListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                BottomBarUIListener bottomBarUIListener = BottomToolbarLayout.this.mUIListener;
                if (bottomBarUIListener != null) {
                    return bottomBarUIListener.onSeekBarTouchEvent(view, motionEvent);
                }
                return true;
            }
        });
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8q);
        this.mResolutionBtn = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        this.mTimeSpacer = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q8t);
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void changeView(Context context, ViewGroup viewGroup, Bundle bundle) {
        super.changeView(context, viewGroup, bundle);
        if (this.mRootView == null) {
            return;
        }
        innerInitView(context, viewGroup);
    }
}
