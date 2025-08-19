package com.ss.android.ugc.aweme.live.multitask;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC2269331DlI;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.LivePlayActivity;

/* loaded from: classes46.dex */
public final class LivePlayShadowActivity extends LivePlayActivity implements InterfaceC2269331DlI {
    @Override // com.ss.android.ugc.aweme.live.LivePlayActivity, X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.live.LivePlayActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.InterfaceC2269331DlI
    public final long LIZIZ() {
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        IRoom curRoom;
        InterfaceC282640Avj interfaceC282640AvjK4 = k4();
        if (interfaceC282640AvjK4 != null && (realAction = interfaceC282640AvjK4.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null && (curRoom = realAction2.getCurRoom()) != null) {
            return curRoom.getRoomId();
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.live.LivePlayActivity, X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.multitask.LivePlayShadowActivity", "com_ss_android_ugc_aweme_live_multitask_LivePlayShadowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.multitask.LivePlayShadowActivity", "com_ss_android_ugc_aweme_live_multitask_LivePlayShadowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2269331DlI
    public final void LJJLIIIJ() {
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        InterfaceC282640Avj interfaceC282640AvjK4 = k4();
        if (interfaceC282640AvjK4 != null && (realAction = interfaceC282640AvjK4.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LivePlayActivity:");
            sb.append(hashCode());
            LiveFeedMainMonitor.printFeedLog("room", "tryStopDirectCurrentPlayer", "", "", StringBuilderCache.release(sb), "");
            InterfaceC275220Ajl realAction2 = currentFragment.getRealAction();
            if (realAction2 != null && (iLivePlatformPlayerRoomPlayerContext = realAction2.roomPlayerContext()) != null) {
                iLivePlatformPlayerRoomPlayerContext.LJJLIIIJ();
            }
        }
    }

    @Override // X.InterfaceC2269331DlI
    public final boolean LLLZZIL(String str) {
        if (k4() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LivePlayActivity:");
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("source#");
            sb2.append(str);
            LiveFeedMainMonitor.printFeedLog("room", "tryStopRoomAndFinish", "", "", strRelease, StringBuilderCache.release(sb2));
            finishAndRemoveTask();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2269331DlI
    public final boolean tryPauseStream(String str) {
        InterfaceC275220Ajl currentFragment;
        InterfaceC282640Avj interfaceC282640AvjK4 = k4();
        if (interfaceC282640AvjK4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LivePlayActivity:");
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("source: ");
            sb2.append(str);
            sb2.append("， isStopByMultiTask：");
            sb2.append(this.H);
            LiveFeedMainMonitor.printFeedLog("room", "tryPauseStream", "", "", strRelease, StringBuilderCache.release(sb2));
            InterfaceC282640Avj realAction = interfaceC282640AvjK4.getRealAction();
            if (realAction != null && (currentFragment = realAction.getCurrentFragment()) != null && !this.H) {
                InterfaceC275220Ajl realAction2 = currentFragment.getRealAction();
                if (realAction2 != null) {
                    realAction2.tryPauseStream(str);
                }
                this.H = true;
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.LivePlayActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LivePlayShadowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
