package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel;

import X.C0MRZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1541590q6s;
import X.C1690690tzM;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.ui.FeedVideoRedPacketLynxTemplateView;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public final class FeedVideoRedPacketLynxPanelActivity extends FragmentActivity {
    public static RedPacketInfoResponse d;
    public static Map<String, Object> g;
    public static Function2<? super Boolean, ? super RedPacketInfo, Unit> h;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 272));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 271));
    public static VideoItemParams e = new VideoItemParams();
    public static String f = "";
    public static boolean i = true;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIJI(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FeedVideoRedPacketLynxPanelFragment feedVideoRedPacketLynxPanelFragment;
        AnimatedConstraintLayout animatedConstraintLayout;
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("FeedVideoRedPacketFragment");
        if ((fragmentFindFragmentByTag instanceof FeedVideoRedPacketLynxPanelFragment) && (feedVideoRedPacketLynxPanelFragment = (FeedVideoRedPacketLynxPanelFragment) fragmentFindFragmentByTag) != null && feedVideoRedPacketLynxPanelFragment.isVisible() && (animatedConstraintLayout = feedVideoRedPacketLynxPanelFragment.d) != null && animatedConstraintLayout.getVisibility() == 0) {
            feedVideoRedPacketLynxPanelFragment.hide();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        RedPacketInfoResponse redPacketInfoResponse;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (i && !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying() && (redPacketInfoResponse = d) != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null && redPacketInfoLJJLIIIJLLLLLLLZ.isNotVideoCover()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vid227.lyn115.FeedVideoRedPacketLynxPanelActivity", "com_ss_android_ugc_aweme_fund_redpacket_videoredpacket_lynxpanel_FeedVideoRedPacketLynxPanelActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fun.red.vid227.lyn115.FeedVideoRedPacketLynxPanelActivity", "com_ss_android_ugc_aweme_fund_redpacket_videoredpacket_lynxpanel_FeedVideoRedPacketLynxPanelActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i2) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i2));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i2);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i2), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        RedPacketInfoResponse redPacketInfoResponse;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        String name = FeedVideoRedPacketLynxPanelActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        boolean z = false;
        if (i && !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying() && (redPacketInfoResponse = d) != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null && redPacketInfoLJJLIIIJLLLLLLLZ.isNotVideoCover()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d014e);
        FeedVideoRedPacketLynxTemplateView feedVideoRedPacketLynxTemplateView = new FeedVideoRedPacketLynxTemplateView(this, null, 0);
        feedVideoRedPacketLynxTemplateView.setActivityWrapper(new C1541590q6s(this));
        IBulletActivityWrapper activityWrapper = feedVideoRedPacketLynxTemplateView.getActivityWrapper();
        if (activityWrapper != null) {
            activityWrapper.LJFF(this);
        }
        feedVideoRedPacketLynxTemplateView.setLoadCallback(new ALambdaS501S0200000_28(this, feedVideoRedPacketLynxTemplateView, 30));
        feedVideoRedPacketLynxTemplateView.LJJ(f, g);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savedInstanceState == null : ");
        if (bundle == null) {
            z = true;
        }
        sb.append(z);
        C0MRZ.LIZIZ("FeedVideoRedPacketLynxPanelActivity", StringBuilderCache.release(sb));
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FeedVideoRedPacketLynxPanelActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
