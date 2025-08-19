package com.ss.android.ugc.aweme.ad.comment.act;

import X.C0XE4;
import X.C1066190dk6;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C853520XTn;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.List;

/* loaded from: classes14.dex */
public final class AdCommentDetailActivity extends C0XE4 {
    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d01b2;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        AdLogService.LJI().onAdEventWithRefer("anchor", "otherclick", AwemeRawAdExtensions.LIZIZ(AwemeService.LJIJI().LJIIJJI(String.valueOf(getIntent().getLongExtra("creative_id", 0L)))), "comment_return").LJIIIZ();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.com4.act.AdCommentDetailActivity", "com_ss_android_ugc_aweme_ad_comment_act_AdCommentDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ad.com4.act.AdCommentDetailActivity", "com_ss_android_ugc_aweme_ad_comment_act_AdCommentDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4
    public final void init() {
        super.init();
        long longExtra = getIntent().getLongExtra("creative_id", 0L);
        long longExtra2 = getIntent().getLongExtra("id", 0L);
        long longExtra3 = getIntent().getLongExtra("gid", 0L);
        long longExtra4 = getIntent().getLongExtra("cid", 0L);
        int intExtra = getIntent().getIntExtra("is_from_anchor_page", 0);
        int intExtra2 = getIntent().getIntExtra("show_feedback_icon", 0);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        boolean z = true;
        if (intExtra != 1) {
            z = false;
        }
        C1066190dk6 c1066190dk6 = new C1066190dk6();
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "creative_id", Long.valueOf(longExtra));
        FragmentBundleDataDelegateKt.put(bundle, "id", Long.valueOf(longExtra2));
        FragmentBundleDataDelegateKt.put(bundle, "gid", Long.valueOf(longExtra3));
        FragmentBundleDataDelegateKt.put(bundle, "cid", Long.valueOf(longExtra4));
        FragmentBundleDataDelegateKt.put(bundle, "show_feedback_icon", Integer.valueOf(intExtra2));
        FragmentBundleDataDelegateKt.put(bundle, "is_from_anchor_page", Boolean.valueOf(z));
        c1066190dk6.setArguments(bundle);
        fragmentTransactionBeginTransaction.add(R.id.hkp, c1066190dk6);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AdCommentDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C853520XTn.LJIILJJIL(this);
        C853520XTn.LJIIIZ(this, true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AdCommentDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
