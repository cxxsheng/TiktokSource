package com.bytedance.im.mangguo.answer;

import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;

/* loaded from: classes5.dex */
public final class IMGuessFacialActivity extends AmeSSActivity {
    public static final /* synthetic */ int b = 0;
    public IMGuessFacialFragment a;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IMGuessFacialFragment iMGuessFacialFragment = this.a;
        if (iMGuessFacialFragment != null) {
            iMGuessFacialFragment.WV();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.man3.ans.IMGuessFacialActivity", "com_bytedance_im_mangguo_answer_IMGuessFacialActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.man3.ans.IMGuessFacialActivity", "com_bytedance_im_mangguo_answer_IMGuessFacialActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = IMGuessFacialActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163f);
        String stringExtra = getIntent().getStringExtra("uid");
        String stringExtra2 = getIntent().getStringExtra("topic_id");
        String stringExtra3 = getIntent().getStringExtra("reflow_cid");
        long longExtra = getIntent().getLongExtra("conversation_short_id", 0L);
        long longExtra2 = getIntent().getLongExtra("exercise_conversation_short_id", 0L);
        int intExtra = getIntent().getIntExtra("conversation_type", 0);
        long longExtra3 = getIntent().getLongExtra("message_id", 0L);
        String stringExtra4 = getIntent().getStringExtra("reflow_msg_id");
        boolean booleanExtra = getIntent().getBooleanExtra("is_from_back_flow", false);
        int intExtra2 = getIntent().getIntExtra("is_mute", -1);
        String stringExtra5 = getIntent().getStringExtra("activity_enter_from");
        this.a = new IMGuessFacialFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("uid", stringExtra);
        bundle2.putString("topic_id", stringExtra2);
        bundle2.putString("reflow_cid", stringExtra3);
        bundle2.putLong("conversation_short_id", longExtra);
        bundle2.putLong("exercise_conversation_short_id", longExtra2);
        bundle2.putInt("conversation_type", intExtra);
        bundle2.putLong("message_id", longExtra3);
        bundle2.putString("reflow_msg_id", stringExtra4);
        bundle2.putBoolean("is_from_back_flow", booleanExtra);
        bundle2.putInt("is_mute", intExtra2);
        bundle2.putString("activity_enter_from", stringExtra5);
        bundle2.putString("mango_reflow_channel", getIntent().getStringExtra("mango_reflow_channel"));
        IMGuessFacialFragment iMGuessFacialFragment = this.a;
        if (iMGuessFacialFragment != null) {
            iMGuessFacialFragment.setArguments(bundle2);
        }
        IMGuessFacialFragment iMGuessFacialFragment2 = this.a;
        if (iMGuessFacialFragment2 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.hkp, iMGuessFacialFragment2);
            fragmentTransactionBeginTransaction.commit();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMGuessFacialActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
