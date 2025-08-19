package com.ss.android.ugc.aweme.commentfeed;

import X.C1035830cx8;
import X.C1036780cyf;
import X.C1056470dUQ;
import X.C1056490dUS;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C616180NzR;
import X.InterfaceC1035380cwP;
import X.InterfaceC1038170d0u;
import X.InterfaceC1050720dL9;
import X.InterfaceC1052820dOX;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedActivity extends AmeSSActivity {
    public PopupToast b;
    public boolean a = true;
    public final C616180NzR c = new JsEventSubscriber() { // from class: X.0NzR
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null && (string = params.getString("message")) != null) {
                DuxToastV2.INSTANCE.LJFF(this.a, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        }
    };
    public final C1056470dUQ d = new JsEventSubscriber() { // from class: X.0dUQ
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            PopupToast popupToast = this.a.b;
            if (popupToast != null) {
                popupToast.dismiss();
            }
            CommentFeedActivity commentFeedActivity = this.a;
            commentFeedActivity.b = DuxToastV2.LJ(DuxToastV2.INSTANCE, commentFeedActivity, null, false, false, "保存中", 30);
        }
    };
    public final C1056490dUS e = new JsEventSubscriber() { // from class: X.0dUS
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            PopupToast popupToast = this.a.b;
            if (popupToast != null) {
                popupToast.dismiss();
            }
        }
    };

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
        if (this.a) {
            overridePendingTransition(R.anim.__res_0x7f0103f9, R.anim.__res_0x7f0103f9);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        PopupToast popupToast = this.b;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        EventCenter.unregisterJsEventSubscriber("hotspotLongImageShowLoadingEvent", this.d);
        EventCenter.unregisterJsEventSubscriber("hotspotLongImageHideLoadingEvent", this.e);
        EventCenter.unregisterJsEventSubscriber("hotspotLongImageShowToastEvent", this.c);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com49.CommentFeedActivity", "com_ss_android_ugc_aweme_commentfeed_CommentFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com49.CommentFeedActivity", "com_ss_android_ugc_aweme_commentfeed_CommentFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        String name = CommentFeedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d042b);
        C1035830cx8 c1035830cx8 = (C1035830cx8) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "comment_feed_param", 14)).getValue();
        Boolean bool = (Boolean) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "comment_feed_normal_animate", 15)).getValue();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.a = zBooleanValue;
        InterfaceC1038170d0u interfaceC1038170d0u = (InterfaceC1038170d0u) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "comment_feed_internal", 16)).getValue();
        InterfaceC1035380cwP interfaceC1035380cwP = (InterfaceC1035380cwP) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "comment_feed_publish_tag", 17)).getValue();
        InterfaceC1050720dL9 interfaceC1050720dL9 = (InterfaceC1050720dL9) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "comment_feed_long_panel_listener", 18)).getValue();
        InterfaceC1052820dOX interfaceC1052820dOX = (InterfaceC1052820dOX) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this, "comment_feed_intercept", 19)).getValue();
        if (c1035830cx8 != null) {
            CommentFeedFragment commentFeedFragment = new CommentFeedFragment();
            commentFeedFragment.c = c1035830cx8;
            commentFeedFragment.f9034m = interfaceC1052820dOX;
            commentFeedFragment.g = interfaceC1038170d0u;
            commentFeedFragment.h = interfaceC1035380cwP;
            commentFeedFragment.k = interfaceC1050720dL9;
            commentFeedFragment.o = new C1036780cyf();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            commentFeedFragment.r = supportFragmentManager;
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager2.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(R.id.hkp, commentFeedFragment, "comment_feed_page");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            EventCenter.registerJsEventSubscriber("hotspotLongImageShowLoadingEvent", this.d);
            EventCenter.registerJsEventSubscriber("hotspotLongImageHideLoadingEvent", this.e);
            EventCenter.registerJsEventSubscriber("hotspotLongImageShowToastEvent", this.c);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommentFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
