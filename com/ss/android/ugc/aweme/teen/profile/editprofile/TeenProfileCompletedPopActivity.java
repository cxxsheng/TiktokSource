package com.ss.android.ugc.aweme.teen.profile.editprofile;

import X.AbstractActivityC1514205pZ;
import X.AnimationAnimationListenerC1513505pS;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298460jmj;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.NonRecurrNumberPicker;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenProfileCompletedPopActivity extends AbstractActivityC1514205pZ {
    public Animation A;
    public Map<Integer, View> w = new LinkedHashMap();
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 423));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 422));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 424));

    @Override // X.AbstractActivityC1514205pZ
    public final int B4() {
        return 2;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final void V4(int i) {
    }

    @Override // X.AbstractActivityC1514205pZ
    public final boolean a4(boolean z, boolean z2) {
        return z2;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final int getLayout() {
        return R.layout.__res_0x7f0d36b8;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View q4() {
        return null;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View t4() {
        return null;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final Animation o4() {
        return this.A;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View k4() {
        return _$_findCachedViewById(R.id.yyc);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View n4() {
        return _$_findCachedViewById(R.id.fb3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        X4("drag");
    }

    @Override // X.AbstractActivityC1514205pZ
    public final NonRecurrNumberPicker H4() {
        return (NonRecurrNumberPicker) _$_findCachedViewById(R.id.z6w);
    }

    public final Animation Y4() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
    }

    public final Animation Z4() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final TextView h4() {
        return (TextView) _$_findCachedViewById(R.id._9c_res_0x7f0a05db);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final TextView l4() {
        return (TextView) _$_findCachedViewById(R.id.yyd);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final ImageView r4() {
        return (ImageView) _$_findCachedViewById(R.id.z9e);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final NonRecurrNumberPicker w4() {
        return (NonRecurrNumberPicker) _$_findCachedViewById(R.id.z6v);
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

    @Override // X.AbstractActivityC1514205pZ
    public final void L4() {
        _$_findCachedViewById(R.id.ub3).startAnimation(Z4());
        _$_findCachedViewById(R.id.z8__res_0x7f0aaaa5).startAnimation(Y4());
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.cancel_btn);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 4170));
        }
    }

    @Override // X.AbstractActivityC1514205pZ
    public final void c4() {
        if (M4()) {
            k4().setBackgroundResource(R.drawable.__res_0x7f085e79);
            l4().setText(R.string.__res_0x7f1189ce);
            l4().setTextColor(-1);
        }
    }

    @Override // X.AbstractActivityC1514205pZ, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.TeenProfileCompletedPopActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileCompletedPopActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.TeenProfileCompletedPopActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileCompletedPopActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC1514205pZ
    public final boolean d4() throws Resources.NotFoundException {
        if (this.A == null && !isFinishing()) {
            if (Z4().hasStarted() && !Z4().hasEnded()) {
                Z4().cancel();
            }
            if (Y4().hasStarted() && !Y4().hasEnded()) {
                Y4().cancel();
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0102f7);
            this.A = animationLoadAnimation;
            if (animationLoadAnimation != null) {
                animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC1513505pS() { // from class: X.05pV
                    @Override // X.AnimationAnimationListenerC1513505pS, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        this.a._$_findCachedViewById(R.id.ub3).setVisibility(8);
                        this.a.finish();
                    }
                });
            }
            Object value = this.z.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Animation) value).setAnimationListener(new AnimationAnimationListenerC1513505pS() { // from class: X.05pW
                @Override // X.AnimationAnimationListenerC1513505pS, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a._$_findCachedViewById(R.id.z8__res_0x7f0aaaa5).setVisibility(8);
                }
            });
            _$_findCachedViewById(R.id.ub3).startAnimation(this.A);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.z8__res_0x7f0aaaa5);
            Object value2 = this.z.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            view_$_findCachedViewById.startAnimation((Animation) value2);
            return true;
        }
        return false;
    }

    public final void X4(String str) {
        if (d4()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("if_select_gender", this.s);
            eventMapBuilderNewBuilder.appendParam("if_select_age", v4());
            eventMapBuilderNewBuilder.appendParam("cancel_method", str);
            eventMapBuilderNewBuilder.appendParam("page_type", 2);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.q);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_profile_collection_cancel", mapBuilder);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.w == null) {
            this.w = new LinkedHashMap();
        }
        View viewFindViewById = this.w.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.w.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.AbstractActivityC1514205pZ, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenProfileCompletedPopActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final void N4(boolean z, boolean z2) {
        if (!z2) {
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f1189cc).show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileCompletedPopActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
