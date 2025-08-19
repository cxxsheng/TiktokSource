package com.ss.android.ugc.aweme.live;

import X.ActivityC1302960jtz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EWD;
import X.C21634119eq;
import X.C944780aaH;
import X.InterfaceC1489005lV;
import X.InterfaceC819210Vy8;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;

/* loaded from: classes22.dex */
public class LiveBgBroadcastActivity extends ActivityC1302960jtz implements InterfaceC1489005lV {
    public InterfaceC819210Vy8 d;
    public final String e = "saved_instance_state";

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        InterfaceC819210Vy8 interfaceC819210Vy8 = this.d;
        if (interfaceC819210Vy8 != null) {
            interfaceC819210Vy8.finish();
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!this.d.onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv423", "com_ss_android_ugc_aweme_live_LiveBgBroadcastActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.liv423", "com_ss_android_ugc_aweme_live_LiveBgBroadcastActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveInstance LiveBgBroadcastActivity:");
        sb.append(hashCode());
        sb.append(",onDestroy");
        C1EWD.LIZJ(4, "LiveBgBroadcastActivity", StringBuilderCache.release(sb));
        if (Live.getService() != null) {
            Live.getService().getLiveGiftPlayControllerManager().release(hashCode());
            if (Live.getService().roomService() != null) {
                Live.getService().roomService().setStreamerRoom(null);
            }
        }
        if (C944780aaH.LIZJ) {
            C944780aaH.LIZ.clear();
            ApmAgent.removePerfTag("live_stream_scene", "streaming_game");
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        C1EWD.LIZJ(4, "LiveBgBroadcastActivity", "SaveInstance LiveBgBroadcastActivity:onSaveInstanceState");
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null && TTLiveService.getLiveService() != null && ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_screen_shot_save_instance_create_clear_optimize", Boolean.TRUE)).booleanValue()) {
            C21634119eq.LIZ(bundle);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21dc);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveInstance LiveBgBroadcastActivity:");
        sb.append(hashCode());
        sb.append(",onCreate:");
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1EWD.LIZJ(4, "LiveBgBroadcastActivity", StringBuilderCache.release(sb));
        if (getWindow() != null) {
            getWindow().setSoftInputMode(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        }
        Bundle bundle2 = new Bundle();
        if (getIntent() != null) {
            bundle2 = getIntent().getExtras();
        }
        String str = this.e;
        if (bundle != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        bundle2.putBoolean(str, z2);
        C944780aaH.LIZJ(true);
        if (bundle != null && TTLiveService.getLiveService() != null) {
            boolean zBooleanValue = ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_screen_shot_save_instance_optimize", Boolean.FALSE)).booleanValue();
            C1EWD.LIZJ(4, "LiveBgBroadcastActivity", "SaveInstance LiveBgBroadcastActivity:" + hashCode() + ",removeAllFragment , setting:" + zBooleanValue);
            if (zBooleanValue) {
                List<Fragment> fragments = getSupportFragmentManager().getFragments();
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                for (int i = 0; i < fragments.size(); i++) {
                    if (fragments.get(i).isAdded()) {
                        fragmentTransactionBeginTransaction.remove(fragments.get(i));
                        C1EWD.LIZJ(4, "LiveBgBroadcastActivity", "SaveInstance LiveBgBroadcastActivity:" + hashCode() + ",removeAllFragment:" + fragments.get(i));
                    }
                }
                try {
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv423", "remalfr", "java/lang/Exception", ProfileManager.VERSION);
                    C1EWD.LIZJ(4, "LiveBgBroadcastActivity", "SaveInstance LiveBgBroadcastActivity:" + hashCode() + ",removeAllFragment error:" + e);
                }
            }
        }
        if (Live.getService() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            Live.getService().getLiveGiftPlayControllerManager().LIZIZ(hashCode(), this);
            InterfaceC819210Vy8 interfaceC819210Vy8CreateLiveBgBroadcastFragment = Live.getService().createLiveBgBroadcastFragment(bundle2);
            this.d = interfaceC819210Vy8CreateLiveBgBroadcastFragment;
            fragmentTransactionBeginTransaction2.add(R.id.hkp, (Fragment) interfaceC819210Vy8CreateLiveBgBroadcastFragment);
            fragmentTransactionBeginTransaction2.commit();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
