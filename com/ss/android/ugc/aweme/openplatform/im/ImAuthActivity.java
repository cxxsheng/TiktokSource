package com.ss.android.ugc.aweme.openplatform.im;

import X.C0LIX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C535900KtF;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform.im.ImAuthActivity;
import com.ss.android.ugc.aweme.openplatform.im.OpenPlatformAuthImSchema;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ImAuthActivity extends FragmentActivity {
    public static C0LIX c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(335));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 314));

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        C535900KtF.LIZ("ImAuthActivity", "finish");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        c = null;
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.i.ImAuthActivity", "com_ss_android_ugc_aweme_openplatform_im_ImAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.o.i.ImAuthActivity", "com_ss_android_ugc_aweme_openplatform_im_ImAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent, enterFrom:");
        sb.append(event.getEnterFrom());
        sb.append(", sessionId:");
        sb.append(event.getSessionId());
        C535900KtF.LIZ("ImAuthActivity", StringBuilderCache.release(sb));
        if (((Number) this.b.getValue()).intValue() == 1) {
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final Bundle extras;
        String name = ImAuthActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            extras = intent.getExtras();
        } else {
            extras = null;
        }
        ((OpenPlatformAuthImSchema) this.a.getValue()).openAuthIm(this, "", extras, new C0LIX() { // from class: X.0LKG
            @Override // X.C0LIX
            public final void onResult(boolean z, int i, String str, JSONObject jSONObject) throws NumberFormatException {
                ImAuthActivity imAuthActivity = this.LIZ;
                Bundle bundle2 = extras;
                if (bundle2 == null) {
                    imAuthActivity.getClass();
                } else {
                    int iIntValue = ((Number) imAuthActivity.b.getValue()).intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            ((OpenPlatformAuthImSchema) imAuthActivity.a.getValue()).doOnAuthResult(imAuthActivity, bundle2, z, i, str);
                        } else {
                            EventBusWrapper.register(imAuthActivity);
                            ((OpenPlatformAuthImSchema) imAuthActivity.a.getValue()).doOnAuthResult(imAuthActivity, bundle2, z, i, str);
                        }
                    } else {
                        imAuthActivity.finish();
                        C0LIX c0lix = ImAuthActivity.c;
                        if (c0lix != null) {
                            c0lix.onResult(z, i, str, jSONObject);
                        }
                    }
                }
                C535900KtF.LJ("ImAuthActivity", "onResult finish");
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImAuthActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
