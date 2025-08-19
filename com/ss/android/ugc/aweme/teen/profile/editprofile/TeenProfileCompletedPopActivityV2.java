package com.ss.android.ugc.aweme.teen.profile.editprofile;

import X.ActivityC1298470jmk;
import X.AnimationAnimationListenerC1513505pS;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298460jmj;
import X.C1305620jyH;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class TeenProfileCompletedPopActivityV2 extends ActivityC1298470jmk {
    public Animation d;
    public List<WheelView> f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 426));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 425));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 427));
    public String e = "";
    public int g = -1;
    public final List<String> h = new ArrayList();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        c4("drag");
    }

    public final Animation Z3() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
    }

    public final Animation a4() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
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

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.TeenProfileCompletedPopActivityV2", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileCompletedPopActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.TeenProfileCompletedPopActivityV2", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileCompletedPopActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean Y3() {
        if (this.d == null && !isFinishing()) {
            if (a4().hasStarted() && !a4().hasEnded()) {
                a4().cancel();
            }
            if (Z3().hasStarted() && !Z3().hasEnded()) {
                Z3().cancel();
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0102f7);
            this.d = animationLoadAnimation;
            if (animationLoadAnimation != null) {
                animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC1513505pS() { // from class: X.05pP
                    @Override // X.AnimationAnimationListenerC1513505pS, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        this.a.findViewById(R.id.ub3).setVisibility(8);
                        this.a.finish();
                    }
                });
            }
            Object value = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Animation) value).setAnimationListener(new AnimationAnimationListenerC1513505pS() { // from class: X.05pQ
                @Override // X.AnimationAnimationListenerC1513505pS, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a.findViewById(R.id.z8__res_0x7f0aaaa5).setVisibility(8);
                }
            });
            findViewById(R.id.ub3).startAnimation(this.d);
            View viewFindViewById = findViewById(R.id.z8__res_0x7f0aaaa5);
            Object value2 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            viewFindViewById.startAnimation((Animation) value2);
            return true;
        }
        return false;
    }

    public final void c4(String str) {
        if (Y3()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("cancel_method", str);
            eventMapBuilderNewBuilder.appendParam("page_type", 2);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_profile_collection_cancel", mapBuilder);
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        int i;
        String name = TeenProfileCompletedPopActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d36b9);
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        this.e = stringExtra;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", 2);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_profile_collection_popup", mapBuilder);
        Map<String, String> mapBuilder2 = EventMapBuilder.newBuilder().builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        c1298460jmj.onEvent("teen_age_setting_umbrella_popup", mapBuilder2);
        DuxPicker duxPicker = (DuxPicker) findViewById(R.id.pg);
        List<WheelView> list = null;
        if (duxPicker != null) {
            ArrayList arrayList = (ArrayList) this.h;
            arrayList.clear();
            int i2 = 1;
            do {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append((char) 23681);
                arrayList.add(StringBuilderCache.release(sb));
                i2++;
            } while (i2 < 19);
            arrayList.add("18岁以上");
            List<WheelView> entries = duxPicker.setEntries(this.h);
            this.f = entries;
            if (entries == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
                entries = null;
            }
            WheelView wheelView = entries.get(0);
            wheelView.setSelectedTextSizePx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            wheelView.setHighlightConorRadiusPx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            wheelView.setItemHeightPx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            List<WheelView> list2 = this.f;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
                list2 = null;
            }
            list2.get(0).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.05pR
                @Override // com.bytedance.dux.picker.OnWheelChangedListener
                public final void onChanged(int i3, int i4) {
                }

                @Override // com.bytedance.dux.picker.OnWheelChangedListener
                public final void onStopped(int i3) {
                    this.LIZ.g = i3 + 1;
                }
            });
        }
        View viewFindViewById = findViewById(R.id.yyc);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.drawable.__res_0x7f085e79);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 1121));
        }
        TextView textView = (TextView) findViewById(R.id.yyd);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f1189ce);
            textView.setTextColor(-1);
        }
        findViewById(R.id.ub3).startAnimation(a4());
        findViewById(R.id.z8__res_0x7f0aaaa5).startAnimation(Z3());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cancel_btn), new ACListenerS40S0100000_2(this, 4171));
        int age = C1305620jyH.LIZIZ.getAge();
        if (age >= 0) {
            int i3 = age / 10;
            if (i3 >= 19) {
                i = 18;
            } else if (i3 < 1) {
                i = 0;
            } else {
                i = i3 - 1;
            }
            List<WheelView> list3 = this.f;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
            } else {
                list = list3;
            }
            list.get(0).setCurrentIndex(i);
            this.g = i + 1;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileCompletedPopActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
