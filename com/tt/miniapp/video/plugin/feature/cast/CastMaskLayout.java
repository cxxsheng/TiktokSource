package com.tt.miniapp.video.plugin.feature.cast;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.cast.SimpleOnConnStatusChanged;
import com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class CastMaskLayout extends RelativeLayout {
    public int mCastConnectState;
    public boolean mCastEnable;
    public CastInfo mCastInfo;
    public CastMaskLayout$mCastListener$1 mCastListener;
    public long mCurProgress;
    public boolean mFullScreenBtnVisibility;
    public boolean mIsFullScreen;
    public boolean mIsPlaying;
    public String mMaskLayoutType;
    public IOnCastMaskUIListener mOnCastMaskUIListener;
    public boolean mUpdateProgressEnable;
    public BottomToolbarLayout vBottomToolbarLayout;
    public final CenterCastStatusLayout vCenterCastStatusLayout;
    public final ViewGroup vFullScreenBackContainer;
    public final ImageView vIvFullScreenBack;

    public boolean com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final long getCurProgress() {
        return this.mCurProgress;
    }

    public final boolean getMIsFullScreen() {
        return this.mIsFullScreen;
    }

    public final BottomToolbarLayout getVBottomToolbarLayout() {
        return this.vBottomToolbarLayout;
    }

    public final void registerListener() {
        ByteCastSourceManager.addOnConnStatusChangedListener(this.mCastListener);
    }

    private final void uiSetCastDeviceName() {
        ServiceInfo serviceInfo;
        CastInfo castInfo = this.mCastInfo;
        if (castInfo != null && (serviceInfo = castInfo.serviceInfo()) != null) {
            this.vCenterCastStatusLayout.uiSetCastDeviceName(serviceInfo.name);
        }
    }

    private final void uiSetVideoDurationInfo() {
        BottomToolbarLayout bottomToolbarLayout;
        CastInfo castInfo = this.mCastInfo;
        if (castInfo != null && (bottomToolbarLayout = this.vBottomToolbarLayout) != null) {
            bottomToolbarLayout.updateTime((int) castInfo.startCastProgress(), (int) castInfo.totalDuration());
        }
    }

    public final void uiResetState() {
        uiSetPlayState(Boolean.FALSE);
        uiSetCastConnectState(10003);
        uiSetCastInfoAndUpdateView(null);
        uiUpdateProgress(0L, 0L);
    }

    private final void initBaseOnMaskLayoutType() throws Throwable {
        String str = this.mMaskLayoutType;
        if (str != null && str.length() != 0) {
            String str2 = this.mMaskLayoutType;
            if (Intrinsics.areEqual(str2, "CAST_MASK_TYPE_LIVE")) {
                uiSetFullScreenBackBtnVisibility(false);
            } else {
                if (!Intrinsics.areEqual(str2, "CAST_MASK_TYPE_VIDEO")) {
                    return;
                }
                initBottomToolbarLayout();
            }
        }
    }

    private final void uiUpdateWhenFullScreen() {
        if (Intrinsics.areEqual(this.mMaskLayoutType, "CAST_MASK_TYPE_LIVE")) {
            uiSetFullScreenBackBtnVisibility(false);
        } else {
            uiSetFullScreenBackBtnVisibility(this.mIsFullScreen);
        }
        this.vCenterCastStatusLayout.uiUpdateWhenFullScreen(Boolean.valueOf(this.mIsFullScreen));
        BottomToolbarLayout bottomToolbarLayout = this.vBottomToolbarLayout;
        if (bottomToolbarLayout != null) {
            bottomToolbarLayout.setFullScreen(this.mIsFullScreen);
        }
    }

    public void initBottomToolbarLayout() throws Throwable {
        if (this.vBottomToolbarLayout == null) {
            BottomToolbarLayout bottomToolbarLayout = new BottomToolbarLayout();
            bottomToolbarLayout.initView(getContext(), this);
            BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
            Intrinsics.checkNotNullExpressionValue(customUiConfig, "getCustomUiConfig()");
            bottomToolbarLayout.setProgressBarColor(customUiConfig.getBdpCustomColorConfig().getVideoComponentPlayedProgressColor());
            bottomToolbarLayout.setBottomPlayVisibility(false);
            bottomToolbarLayout.setSpeedControlVisibility(false);
            bottomToolbarLayout.setMuteState(false, false);
            bottomToolbarLayout.setVisible(true);
            bottomToolbarLayout.setUIListener(new BottomToolbarLayout.SimpleBottomBarUIListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$initBottomToolbarLayout$1$1
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onFullScreenClick() {
                    IOnCastMaskUIListener iOnCastMaskUIListener = this.this$0.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        iOnCastMaskUIListener.onFullScreenBtnClick();
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onStartTrackingTouch() {
                    CastMaskLayout castMaskLayout = this.this$0;
                    castMaskLayout.mUpdateProgressEnable = false;
                    IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        iOnCastMaskUIListener.onSeekStart();
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onPlayOrPauseClick(boolean z) {
                    CastMaskLayout castMaskLayout = this.this$0;
                    if (castMaskLayout.mCastConnectState < 10005) {
                        return;
                    }
                    if (castMaskLayout.mCastEnable) {
                        if (ByteCastSourceManager.isPlaying()) {
                            ByteCastSourceManager.pause();
                        } else {
                            ByteCastSourceManager.resume();
                        }
                    }
                    this.this$0.uiSetPlayState(Boolean.valueOf(z));
                    IOnCastMaskUIListener iOnCastMaskUIListener = this.this$0.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        iOnCastMaskUIListener.onPlayOrPauseBtnClick(z);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onProgressChanged(int i) {
                    long j;
                    CastMaskLayout castMaskLayout = this.this$0;
                    Long lValueOf = Long.valueOf(i);
                    CastInfo castInfo = this.this$0.mCastInfo;
                    if (castInfo != null) {
                        j = castInfo.totalDuration();
                    } else {
                        j = 0;
                    }
                    castMaskLayout.uiUpdateProgress(lValueOf, Long.valueOf(j));
                    IOnCastMaskUIListener iOnCastMaskUIListener = this.this$0.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        iOnCastMaskUIListener.onProgressChanged(i);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onStopTrackingTouch(int i, int i2) {
                    CastMaskLayout castMaskLayout = this.this$0;
                    castMaskLayout.mUpdateProgressEnable = true;
                    IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        iOnCastMaskUIListener.onSeekComplete(i, i2);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public boolean onSeekBarTouchEvent(View view, MotionEvent motionEvent) {
                    CastMaskLayout castMaskLayout = this.this$0;
                    if (castMaskLayout.mCastConnectState < 10005) {
                        return true;
                    }
                    IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        return iOnCastMaskUIListener.onSeekBarTouchEvent(view, motionEvent);
                    }
                    return super.onSeekBarTouchEvent(view, motionEvent);
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.SimpleBottomBarUIListener, com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onSeekTo(int i, boolean z) {
                    long j;
                    if (this.this$0.mCastEnable) {
                        ByteCastSourceManager.seekTo(i);
                    }
                    CastMaskLayout castMaskLayout = this.this$0;
                    Long lValueOf = Long.valueOf(i);
                    CastInfo castInfo = this.this$0.mCastInfo;
                    if (castInfo != null) {
                        j = castInfo.totalDuration();
                    } else {
                        j = 0;
                    }
                    castMaskLayout.uiUpdateProgress(lValueOf, Long.valueOf(j));
                    IOnCastMaskUIListener iOnCastMaskUIListener = this.this$0.mOnCastMaskUIListener;
                    if (iOnCastMaskUIListener != null) {
                        iOnCastMaskUIListener.onSeekTo(i, z);
                    }
                }
            });
            this.vBottomToolbarLayout = bottomToolbarLayout;
        }
        BottomToolbarLayout bottomToolbarLayout2 = this.vBottomToolbarLayout;
        if (bottomToolbarLayout2 != null) {
            bottomToolbarLayout2.setFullScreenVisibility(false);
        }
    }

    public final void setMIsFullScreen(boolean z) {
        this.mIsFullScreen = z;
    }

    public final void setOnCastMaskUIListener(IOnCastMaskUIListener iOnCastMaskUIListener) {
        this.mOnCastMaskUIListener = iOnCastMaskUIListener;
    }

    public final void setVBottomToolbarLayout(BottomToolbarLayout bottomToolbarLayout) {
        this.vBottomToolbarLayout = bottomToolbarLayout;
    }

    public final void uiSetBottomToolbarVisibility(boolean z) {
        BottomToolbarLayout bottomToolbarLayout = this.vBottomToolbarLayout;
        if (bottomToolbarLayout != null) {
            bottomToolbarLayout.setVisible(z);
        }
    }

    public final void uiSetPlayOrPauseBtnVisibility(boolean z) {
        BottomToolbarLayout bottomToolbarLayout = this.vBottomToolbarLayout;
        if (bottomToolbarLayout != null) {
            bottomToolbarLayout.setBottomPlayVisibility(z);
        }
    }

    public final void uiSetCastInfoAndUpdateView(CastInfo castInfo) {
        this.mCastInfo = castInfo;
        uiSetCastDeviceName();
        uiSetVideoDurationInfo();
    }

    public final void uiSetFullScreenBackBtnVisibility(boolean z) {
        int i;
        ViewGroup viewGroup = this.vFullScreenBackContainer;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroup.setVisibility(i);
    }

    public final void uiSetCastConnectState(Integer num) {
        if (num != null) {
            num.intValue();
            if (this.mCastConnectState != num.intValue()) {
                int iIntValue = num.intValue();
                this.mCastConnectState = iIntValue;
                this.vCenterCastStatusLayout.uiSetCastConnectState(Integer.valueOf(iIntValue));
            }
        }
    }

    public final void uiSetPlayState(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            if (!Intrinsics.areEqual(Boolean.valueOf(this.mIsPlaying), bool)) {
                boolean zBooleanValue = bool.booleanValue();
                this.mIsPlaying = zBooleanValue;
                BottomToolbarLayout bottomToolbarLayout = this.vBottomToolbarLayout;
                if (bottomToolbarLayout != null) {
                    bottomToolbarLayout.updatePlayBtnShowState(zBooleanValue, false);
                }
            }
        }
    }

    public void uiSetFullScreen(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            if (!Intrinsics.areEqual(Boolean.valueOf(this.mIsFullScreen), bool)) {
                this.mIsFullScreen = bool.booleanValue();
                uiUpdateWhenFullScreen();
            }
        }
        if (this.mIsFullScreen) {
            uiSetFullScreenBtnVisibility$default(this, false, false, 2, null);
        } else {
            uiSetFullScreenBtnVisibility$default(this, this.mFullScreenBtnVisibility, false, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1] */
    public CastMaskLayout(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCurProgress = -1L;
        this.mCastConnectState = 10003;
        this.mMaskLayoutType = "";
        this.mCastEnable = true;
        this.mUpdateProgressEnable = true;
        this.mCastListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() {
                this.this$0.mCastEnable = true;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastInfoUpdate(CastInfo castInfo) {
                this.this$0.mCastInfo = castInfo;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onConnectionStateChanged(int i) {
                this.this$0.uiSetCastConnectState(Integer.valueOf(i));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
                this.this$0.mCastEnable = false;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onPlayStateChanged(boolean z) {
                this.this$0.uiSetPlayState(Boolean.valueOf(z));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) {
                CastMaskLayout castMaskLayout = this.this$0;
                if (castMaskLayout.mUpdateProgressEnable) {
                    castMaskLayout.uiUpdateProgress(Long.valueOf(j), Long.valueOf(j2));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c6, this, true);
        setBackgroundResource(R.drawable.__res_0x7f084646);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34l_res_0x7f0ac32e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vFullScreenBackContainer)");
        this.vFullScreenBackContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34q_res_0x7f0ac333);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vIvFullScreenBack)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.vIvFullScreenBack = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._33__res_0x7f0ac322);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vCenterCastStatusLayout)");
        CenterCastStatusLayout centerCastStatusLayout = (CenterCastStatusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.vCenterCastStatusLayout = centerCastStatusLayout;
        centerCastStatusLayout.uiSetCastConnectState(10003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(View view) {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onFullScreenBackBtnClick();
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CastMaskLayout$1", "com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        centerCastStatusLayout.setOnCastStatusBtnClickListener(new SimpleOnCastStatusClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.2
            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onReConnectClick() {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onReConnectCastBtnClick();
                }
            }

            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onExitClick() {
                if (CastMaskLayout.this.mCastEnable) {
                    ByteCastSourceManager.exit();
                }
                CastMaskLayout castMaskLayout = CastMaskLayout.this;
                IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onExitCastBtnClick(castMaskLayout.mCurProgress);
                }
            }
        });
        registerListener();
    }

    public void uiSetFullScreenBtnVisibility(boolean z, boolean z2) {
        BottomToolbarLayout bottomToolbarLayout;
        if (z2) {
            this.mFullScreenBtnVisibility = z;
        }
        if (!this.mIsFullScreen && (bottomToolbarLayout = this.vBottomToolbarLayout) != null) {
            bottomToolbarLayout.setFullScreenVisibility(z);
        }
    }

    public final void uiUpdateProgress(Long l, Long l2) {
        if (l != null && l2 != null) {
            this.mCurProgress = l.longValue();
            BottomToolbarLayout bottomToolbarLayout = this.vBottomToolbarLayout;
            if (bottomToolbarLayout != null) {
                bottomToolbarLayout.updateTime((int) l.longValue(), (int) l2.longValue());
            }
        }
    }

    public static boolean com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CastMaskLayout castMaskLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(castMaskLayout.com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, castMaskLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CastMaskLayout", "com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1] */
    public CastMaskLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCurProgress = -1L;
        this.mCastConnectState = 10003;
        this.mMaskLayoutType = "";
        this.mCastEnable = true;
        this.mUpdateProgressEnable = true;
        this.mCastListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() {
                this.this$0.mCastEnable = true;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastInfoUpdate(CastInfo castInfo) {
                this.this$0.mCastInfo = castInfo;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onConnectionStateChanged(int i) {
                this.this$0.uiSetCastConnectState(Integer.valueOf(i));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
                this.this$0.mCastEnable = false;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onPlayStateChanged(boolean z) {
                this.this$0.uiSetPlayState(Boolean.valueOf(z));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) {
                CastMaskLayout castMaskLayout = this.this$0;
                if (castMaskLayout.mUpdateProgressEnable) {
                    castMaskLayout.uiUpdateProgress(Long.valueOf(j), Long.valueOf(j2));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c6, this, true);
        setBackgroundResource(R.drawable.__res_0x7f084646);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34l_res_0x7f0ac32e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vFullScreenBackContainer)");
        this.vFullScreenBackContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34q_res_0x7f0ac333);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vIvFullScreenBack)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.vIvFullScreenBack = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._33__res_0x7f0ac322);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vCenterCastStatusLayout)");
        CenterCastStatusLayout centerCastStatusLayout = (CenterCastStatusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.vCenterCastStatusLayout = centerCastStatusLayout;
        centerCastStatusLayout.uiSetCastConnectState(10003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(View view) {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onFullScreenBackBtnClick();
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CastMaskLayout$1", "com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        centerCastStatusLayout.setOnCastStatusBtnClickListener(new SimpleOnCastStatusClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.2
            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onReConnectClick() {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onReConnectCastBtnClick();
                }
            }

            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onExitClick() {
                if (CastMaskLayout.this.mCastEnable) {
                    ByteCastSourceManager.exit();
                }
                CastMaskLayout castMaskLayout = CastMaskLayout.this;
                IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onExitCastBtnClick(castMaskLayout.mCurProgress);
                }
            }
        });
        registerListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1] */
    public CastMaskLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCurProgress = -1L;
        this.mCastConnectState = 10003;
        this.mMaskLayoutType = "";
        this.mCastEnable = true;
        this.mUpdateProgressEnable = true;
        this.mCastListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() {
                this.this$0.mCastEnable = true;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastInfoUpdate(CastInfo castInfo) {
                this.this$0.mCastInfo = castInfo;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onConnectionStateChanged(int i2) {
                this.this$0.uiSetCastConnectState(Integer.valueOf(i2));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
                this.this$0.mCastEnable = false;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onPlayStateChanged(boolean z) {
                this.this$0.uiSetPlayState(Boolean.valueOf(z));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) {
                CastMaskLayout castMaskLayout = this.this$0;
                if (castMaskLayout.mUpdateProgressEnable) {
                    castMaskLayout.uiUpdateProgress(Long.valueOf(j), Long.valueOf(j2));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c6, this, true);
        setBackgroundResource(R.drawable.__res_0x7f084646);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34l_res_0x7f0ac32e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vFullScreenBackContainer)");
        this.vFullScreenBackContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34q_res_0x7f0ac333);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vIvFullScreenBack)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.vIvFullScreenBack = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._33__res_0x7f0ac322);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vCenterCastStatusLayout)");
        CenterCastStatusLayout centerCastStatusLayout = (CenterCastStatusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.vCenterCastStatusLayout = centerCastStatusLayout;
        centerCastStatusLayout.uiSetCastConnectState(10003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(View view) {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onFullScreenBackBtnClick();
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CastMaskLayout$1", "com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        centerCastStatusLayout.setOnCastStatusBtnClickListener(new SimpleOnCastStatusClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.2
            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onReConnectClick() {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onReConnectCastBtnClick();
                }
            }

            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onExitClick() {
                if (CastMaskLayout.this.mCastEnable) {
                    ByteCastSourceManager.exit();
                }
                CastMaskLayout castMaskLayout = CastMaskLayout.this;
                IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onExitCastBtnClick(castMaskLayout.mCurProgress);
                }
            }
        });
        registerListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1] */
    public CastMaskLayout(Context context, Boolean bool, String str) throws Throwable {
        boolean zBooleanValue;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCurProgress = -1L;
        this.mCastConnectState = 10003;
        this.mMaskLayoutType = "";
        this.mCastEnable = true;
        this.mUpdateProgressEnable = true;
        this.mCastListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout$mCastListener$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() {
                this.this$0.mCastEnable = true;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastInfoUpdate(CastInfo castInfo) {
                this.this$0.mCastInfo = castInfo;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onConnectionStateChanged(int i2) {
                this.this$0.uiSetCastConnectState(Integer.valueOf(i2));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
                this.this$0.mCastEnable = false;
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onPlayStateChanged(boolean z) {
                this.this$0.uiSetPlayState(Boolean.valueOf(z));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) {
                CastMaskLayout castMaskLayout = this.this$0;
                if (castMaskLayout.mUpdateProgressEnable) {
                    castMaskLayout.uiUpdateProgress(Long.valueOf(j), Long.valueOf(j2));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c6, this, true);
        setBackgroundResource(R.drawable.__res_0x7f084646);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34l_res_0x7f0ac32e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vFullScreenBackContainer)");
        this.vFullScreenBackContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34q_res_0x7f0ac333);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vIvFullScreenBack)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.vIvFullScreenBack = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._33__res_0x7f0ac322);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vCenterCastStatusLayout)");
        CenterCastStatusLayout centerCastStatusLayout = (CenterCastStatusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.vCenterCastStatusLayout = centerCastStatusLayout;
        centerCastStatusLayout.uiSetCastConnectState(10003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(View view) {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onFullScreenBackBtnClick();
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CastMaskLayout$1", "com_tt_miniapp_video_plugin_feature_cast_CastMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        centerCastStatusLayout.setOnCastStatusBtnClickListener(new SimpleOnCastStatusClickListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout.2
            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onReConnectClick() {
                IOnCastMaskUIListener iOnCastMaskUIListener = CastMaskLayout.this.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onReConnectCastBtnClick();
                }
            }

            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastStatusClickListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastStatusBtnClick
            public void onExitClick() {
                if (CastMaskLayout.this.mCastEnable) {
                    ByteCastSourceManager.exit();
                }
                CastMaskLayout castMaskLayout = CastMaskLayout.this;
                IOnCastMaskUIListener iOnCastMaskUIListener = castMaskLayout.mOnCastMaskUIListener;
                if (iOnCastMaskUIListener != null) {
                    iOnCastMaskUIListener.onExitCastBtnClick(castMaskLayout.mCurProgress);
                }
            }
        });
        registerListener();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.mIsFullScreen = zBooleanValue;
        this.mMaskLayoutType = str;
        uiUpdateWhenFullScreen();
        initBaseOnMaskLayoutType();
    }

    public static /* synthetic */ void uiSetFullScreenBtnVisibility$default(CastMaskLayout castMaskLayout, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            castMaskLayout.uiSetFullScreenBtnVisibility(z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uiSetFullScreenBtnVisibility");
    }
}
