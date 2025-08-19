package com.ss.android.ugc.aweme.mix.refactor.inner;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1296890jkC;
import X.C1296900jkD;
import X.C1699230uD8;
import X.C2396821IlR;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CompilationInnerActivity extends DetailActivity {
    public static final C1296890jkC L1 = new Object() { // from class: X.0jkC
    };
    public final Lazy H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 420));

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mix1.re.inn1.CompilationInnerActivity", "com_ss_android_ugc_aweme_mix_refactor_inner_CompilationInnerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mix1.re.inn1.CompilationInnerActivity", "com_ss_android_ugc_aweme_mix_refactor_inner_CompilationInnerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void Z3(FragmentTransaction ft) {
        Intrinsics.checkNotNullParameter(ft, "ft");
        if (C2396821IlR.LIZIZ.LJIIIIZZ()) {
            IPadMultiScreenDelegate.INSTANCE.LJJII(ft);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(FeedParam param) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(param, "param");
        Intent intent = getIntent();
        if (intent == null || (bundle = intent.getExtras()) == null) {
            bundle = new Bundle();
        }
        bundle.putSerializable("feed_param", param);
        DetailFragment detailFragment = new DetailFragment() { // from class: X.0LhS
            public static final /* synthetic */ int H = 0;

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/mix/refactor/inner/CompilationInnerFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "CompilationInnerFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
            public final C858730Xfg BV() {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
                c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
                c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
                C858730Xfg c858730Xfg = new C858730Xfg();
                c858730Xfg.LIZIZ(CompilationInnerPageFragment.class, "page_feed", 0, 1.0f, getArguments());
                c858730Xfg.LIZ(null, "page_profile", C19512111Fk.LIZIZ.getProfilePageClass());
                return c858730Xfg;
            }
        };
        detailFragment.setArguments(bundle);
        return detailFragment;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String mixId;
        Window window;
        String name = CompilationInnerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        MixVideoParam mixVideoParam = (MixVideoParam) this.H1.getValue();
        String previousPage = null;
        if (mixVideoParam != null) {
            mixId = mixVideoParam.getMixId();
        } else {
            mixId = null;
        }
        C1699230uD8 c1699230uD8LIZJ = C1296900jkD.LIZJ(mixId, "mix_video_play");
        c1699230uD8LIZJ.getClass();
        if (!Intrinsics.areEqual(c1699230uD8LIZJ, C1296900jkD.LIZJ) && c1699230uD8LIZJ.LJIIIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1699230uD8LIZJ.LJFF = jCurrentTimeMillis;
            c1699230uD8LIZJ.LJIIJJI = jCurrentTimeMillis - c1699230uD8LIZJ.LJ;
        }
        IVideoSpeedService iVideoSpeedServiceLJIIL = VideoSpeedService.LJIIL();
        MixVideoParam mixVideoParam2 = (MixVideoParam) this.H1.getValue();
        if (mixVideoParam2 != null) {
            previousPage = mixVideoParam2.getPreviousPage();
        }
        iVideoSpeedServiceLJIIL.LJIIIIZZ(this, previousPage, "", "");
        if (C2396821IlR.LIZIZ.LJIIIIZZ() && (window = getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CompilationInnerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
