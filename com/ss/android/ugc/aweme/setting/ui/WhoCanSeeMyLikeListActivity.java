package com.ss.android.ugc.aweme.setting.ui;

import X.C0LM4;
import X.C0W5X;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1IMO;
import X.C2244551CmQ;
import X.C818910Vxe;
import X.C820990W2k;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class WhoCanSeeMyLikeListActivity extends C0LM4 {
    public static final C820990W2k j = new C0W5X() { // from class: X.0W2k
        @Override // X.C0W5X
        public final boolean S() {
            return false;
        }

        @Override // X.C0W5X
        public final void onFailed(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
        }

        @Override // X.C0W5X
        public final void onSuccess(PushSettings settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Integer numR = settings.r();
            C1IMO c1imo = C818910Vxe.LIZ;
            if (!Intrinsics.areEqual(numR, c1imo.LJIILLIIL().getCache())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("server: ");
                sb.append(settings.r());
                sb.append(" local: ");
                sb.append(c1imo.LJIILLIIL().getCache());
                CrashlyticsWrapper.log("who_can_see_my_like_list_value", StringBuilderCache.release(sb));
            }
            if (settings.r() != null) {
                c1imo.LJIILLIIL().LIZLLL(settings.r(), false);
            }
            EventBusWrapper.post(new C0W2J());
        }
    };
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 299));

    @Override // X.C0LM4
    public final String Y3() {
        return "favorite_permission";
    }

    @Override // X.C0LM4
    public final void initData() {
        this.f = getIntent().getIntExtra("currentSettingsValue", 0);
    }

    @Override // X.C0LM4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ((C2244551CmQ) this.i.getValue()).unBindView();
    }

    @Override // X.C0LM4
    public final void X3() {
        this.b.setTag(0);
        this.c.setTag(1);
        this.d.setTag(3);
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

    @Override // X.C0LM4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.WhoCanSeeMyLikeListActivity", "com_ss_android_ugc_aweme_setting_ui_WhoCanSeeMyLikeListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.WhoCanSeeMyLikeListActivity", "com_ss_android_ugc_aweme_setting_ui_WhoCanSeeMyLikeListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0LM4
    public final void initView() {
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LJIIL == null) {
            c1imo.LJIIL = new SharePrefCacheItem<>("has_entered_like_self_visible_settings", Boolean.FALSE);
        }
        c1imo.LJIIL.LIZLLL(Boolean.TRUE, false);
        this.a.setText(getString(R.string.__res_0x7f11b8b3));
        this.d.setVisibility(8);
        this.c.setLeftText(getString(R.string.__res_0x7f1164b4));
        int i = this.f;
        if (i != 0) {
            if (i == 1) {
                a4(this.c);
                return;
            }
            return;
        }
        a4(this.b);
    }

    @Override // X.C0LM4
    public final void Z3(int i) {
        ((C2244551CmQ) this.i.getValue()).sendRequest("favorite_permission", Integer.valueOf(i));
    }

    @Override // X.C0LM4
    public final void c4(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    a4(this.d);
                    return;
                }
                return;
            }
            a4(this.c);
            return;
        }
        a4(this.b);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WhoCanSeeMyLikeListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
