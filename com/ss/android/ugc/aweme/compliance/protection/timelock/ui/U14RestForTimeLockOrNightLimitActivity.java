package com.ss.android.ugc.aweme.compliance.protection.timelock.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1315250kDo;
import X.C568630MBu;
import X.C817460VvJ;
import X.CountDownTimerC568610MBs;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class U14RestForTimeLockOrNightLimitActivity extends AmeSSActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public final String b = "U14RestForTimeLockOrNightLimitActivity";
    public final int c = 21600000;
    public CountDownTimerC568610MBs d;
    public ObjectAnimator e;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.d = null;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tim6.ui.U14RestForTimeLockOrNightLimitActivity", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_U14RestForTimeLockOrNightLimitActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tim6.ui.U14RestForTimeLockOrNightLimitActivity", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_U14RestForTimeLockOrNightLimitActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void X3(long j) {
        if (j == 0) {
            ObjectAnimator objectAnimator = this.e;
            if (objectAnimator != null) {
                objectAnimator.reverse();
            }
            ObjectAnimator objectAnimator2 = this.e;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
            }
            ObjectAnimator objectAnimator3 = this.e;
            if (objectAnimator3 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new AnimatorListenerAdapter() { // from class: X.0MBt
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.finish();
                    }
                });
                return;
            }
            return;
        }
        long j2 = j / 3600;
        long j3 = 60;
        long j4 = j - ((j2 * j3) * j3);
        long j5 = j4 / j3;
        String str = String.format("%02d: %02d: %02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j5), Long.valueOf(j4 - (j3 * j5))}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((TextView) _$_findCachedViewById(R.id.e_f_res_0x7f0a2624)).setText(str);
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.0MBs, android.os.CountDownTimer, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        long jLIZ;
        int i;
        String name = U14RestForTimeLockOrNightLimitActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0a3b);
        long jLIZIZ = C1315250kDo.LIZIZ();
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.setTime(new Date(jLIZIZ));
        if (calendar.get(11) >= 6) {
            jLIZ = C568630MBu.LIZ() + 86400000;
            i = this.c;
        } else {
            jLIZ = C568630MBu.LIZ();
            i = this.c;
        }
        final long j = (jLIZ + i) - jLIZIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start count down time ");
        sb.append(j);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        X3(j / 1000);
        if (this.d == null) {
            ?? r0 = new CountDownTimer(j) { // from class: X.0MBs
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.X3(0L);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    this.X3(j2 / 1000);
                }
            };
            this.d = r0;
            CallbackContextCarrier.captureAndSet(r0);
            r0.start();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(_$_findCachedViewById(R.id.ao2), "alpha", 0.0f, 0.85f);
        this.e = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
        }
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        ObjectAnimator objectAnimator2 = this.e;
        if (objectAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator2, new AnimatorListenerAdapter() { // from class: X.0MBr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ((LottieAnimationView) this.a._$_findCachedViewById(R.id.lottie_view)).playAnimation();
                    ((LottieAnimationView) this.a._$_findCachedViewById(R.id.lottie_view)).setRepeatCount(0);
                }
            });
        }
        C817460VvJ.LIZJ(1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), U14RestForTimeLockOrNightLimitActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
