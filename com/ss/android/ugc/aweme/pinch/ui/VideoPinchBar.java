package com.ss.android.ugc.aweme.pinch.ui;

import X.AbstractC1072490duG;
import X.C0XNL;
import X.C1656390t62;
import X.C1658270t94;
import X.InterfaceC1658360t9D;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchPIPButtonExp;
import com.ss.android.ugc.aweme.control.speed.experiment.PinchLongPressHotAreaOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoBottomBarSettings;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class VideoPinchBar extends AbstractC1072490duG {
    public final PinchSpeedView g;
    public final PinchMoreView h;
    public final PinchPIPView i;
    public IPinchViewModel j;
    public final AObjectS80S0200000_24 k;

    public final void LIZLLL() {
        C1658270t94 mPinchParams = getMPinchParams();
        if (mPinchParams == null) {
            return;
        }
        setupSpeedView(mPinchParams);
        if (PinchPIPButtonExp.LIZ() && !PinchVideoBottomBarSettings.LIZ()) {
            this.i.onResume();
        }
    }

    public final void LIZJ(WeakHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (PinchLongPressHotAreaOptAB.LIZ()) {
            PinchMoreView pinchMoreView = this.h;
            pinchMoreView.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pinchMoreView, new ACListenerS16S0200000_2(pinchMoreView, handler, 862));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(pinchMoreView, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
    }

    @Override // X.AbstractC1072490duG, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.VideoPinchBar", "com_ss_android_ugc_aweme_pinch_ui_VideoPinchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C1658270t94 params) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = params;
        this.b = params.LJII;
        this.c = params.LJ;
        setupSpeedView(params);
        C1658270t94 mPinchParams = getMPinchParams();
        if (mPinchParams != null && (fragment = mPinchParams.LIZIZ) != null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            InterfaceC1658360t9D pinchItemViewModel = feedPinchService.getPinchItemViewModel(fragment);
            if (pinchItemViewModel != null) {
                pinchItemViewModel.c4(fragment, this.k);
            }
            this.j = feedPinchService.getPinchViewModel(params.LIZ, params.LJ);
        }
        getMAweme();
        if (PinchLongPressHotAreaOptAB.LIZ()) {
            this.h.setVisibility(0);
        }
        if (PinchPIPButtonExp.LIZ() && !PinchVideoBottomBarSettings.LIZ()) {
            this.i.setVisibility(0);
            this.i.LIZJ(params);
        }
    }

    private final void setupSpeedView(C1658270t94 c1658270t94) {
        float fFloatValue;
        C1658270t94 mPinchParams;
        FragmentActivity fragmentActivity;
        Triple<String, String, Float> value;
        Aweme mAweme;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        FeedPlayerContext feedPlayerContext = c1658270t94.LJIILLIIL;
        if (feedPlayerContext != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            fFloatValue = videoInfoProvider.getSpeed();
        } else {
            fFloatValue = 1.0f;
        }
        if ((FamiliarFeedService.INSTANCE.getFeedMixService().isSpeedContinuationEnabled(c1658270t94.LJ, getMAweme()) || ((c1658270t94.LJJIIJ && (mAweme = getMAweme()) != null && mAweme.isStory()) || (FollowUpPlaybackSequenceExperiment.LIZIZ() && Intrinsics.areEqual(c1658270t94.LJ, "watch_later_play")))) && (mPinchParams = getMPinchParams()) != null && (fragmentActivity = mPinchParams.LIZ) != null && (value = ((C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class)).a.getValue()) != null) {
            fFloatValue = value.getThird().floatValue();
        }
        this.g.LIZJ(fFloatValue, getMAweme(), getMEventType(), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPinchBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMRootView(), R.id.yr3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PinchSpeedView pinchSpeedView = (PinchSpeedView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = pinchSpeedView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMRootView(), R.id.rk_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        PinchMoreView pinchMoreView = (PinchMoreView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.h = pinchMoreView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMRootView(), R.id.tew);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        PinchPIPView pinchPIPView = (PinchPIPView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.i = pinchPIPView;
        this.k = new AObjectS80S0200000_24(this, context, 13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMRootView(), new View.OnClickListener() { // from class: X.04hN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1208604hN.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1208604hN viewOnClickListenerC1208604hN, View view) {
                String simpleName;
                viewOnClickListenerC1208604hN.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1208604hN.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.VideoPinchBar$1", "com_ss_android_ugc_aweme_pinch_ui_VideoPinchBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (PinchLargeFontExperiment.LIZ()) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            pinchSpeedView.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
            if (PinchLongPressHotAreaOptAB.LIZ()) {
                int i = PinchLargeFontExperiment.LIZJ;
                pinchMoreView.setPadding(i, i, i, i);
            }
            if (PinchPIPButtonExp.LIZ() && !PinchVideoBottomBarSettings.LIZ()) {
                int i2 = PinchLargeFontExperiment.LIZJ;
                pinchPIPView.setPadding(i2, i2, i2, i2);
            }
        }
    }
}
