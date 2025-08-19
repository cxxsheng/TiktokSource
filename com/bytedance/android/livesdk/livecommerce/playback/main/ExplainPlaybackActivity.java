package com.bytedance.android.livesdk.livecommerce.playback.main;

import X.C0OFE;
import X.C0OFM;
import X.C0OG0;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.uikit.layout.SwipeOverlayFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public final class ExplainPlaybackActivity extends AbsActivity {
    public static final /* synthetic */ int b = 0;
    public C0OFM a;

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ExplainPlaybackViewModel explainPlaybackViewModel;
        super.onBackPressed();
        C0OFM c0ofm = this.a;
        if (c0ofm != null && (explainPlaybackViewModel = c0ofm.e) != null) {
            explainPlaybackViewModel.f = true;
        }
        C0OG0 c0og0 = C0OG0.LIZ;
        HashMap map = new HashMap();
        map.put("ecom_entrance_form", "replay_popup_card");
        c0og0.getClass();
        C0OG0.LIZJ("livesdk_explain_replay_return_swipe", null, null, map);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        IVideoFloatWindowAdapter liveWindowService;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowNow();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pla14.mai.ExplainPlaybackActivity", "com_bytedance_android_livesdk_livecommerce_playback_main_ExplainPlaybackActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.pla14.mai.ExplainPlaybackActivity", "com_bytedance_android_livesdk_livecommerce_playback_main_ExplainPlaybackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        IVideoFloatWindowAdapter liveWindowService;
        String name = ExplainPlaybackActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0dae);
        ((SwipeOverlayFrameLayout) findViewById(R.id.uw0)).setDisllowInterceptEnabled(true);
        String stringExtra = getIntent().getStringExtra("key_explain_play_back_schema");
        if (stringExtra != null) {
            String str = C0OFM.k;
            Bundle bundle2 = new Bundle();
            bundle2.putString("key_explain_play_back_schema", stringExtra);
            C0OFM c0ofmLIZ = C0OFE.LIZ(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.g2b, c0ofmLIZ);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.a = c0ofmLIZ;
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloatInNextLifecycle();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ExplainPlaybackActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
