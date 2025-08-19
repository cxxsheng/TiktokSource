package com.ss.android.ugc.aweme.localize.debug.history;

import X.C05MY;
import X.C05MZ;
import X.C1381305Ma;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogDatabaseInfoWindowKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LocalizeLogDatabaseInfoWindowKt {
    public static final Keva LIZ;
    public static boolean LIZIZ;
    public static Pair<Float, Float> LIZJ;
    public static WeakReference<Activity> LIZLLL;
    public static C05MY LJ;
    public static final C05MZ LJFF;

    public static final void LIZJ() {
        ToolsExtKt.runInUIThread(AFLambdaS298S0000000_2.get$arr$(152));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.05MZ] */
    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("localize_log_debug_keva_1128", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LJFF = new Application.ActivityLifecycleCallbacks() { // from class: X.05MZ
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Activity activity2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                WeakReference<Activity> weakReference = LocalizeLogDatabaseInfoWindowKt.LIZLLL;
                if (weakReference != null) {
                    activity2 = weakReference.get();
                } else {
                    activity2 = null;
                }
                if (Intrinsics.areEqual(activity2, activity)) {
                    return;
                }
                LocalizeLogDatabaseInfoWindowKt.LIZ(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Activity activity2;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(activity, "activity");
                WeakReference<Activity> weakReference = LocalizeLogDatabaseInfoWindowKt.LIZLLL;
                if (weakReference != null) {
                    activity2 = weakReference.get();
                } else {
                    activity2 = null;
                }
                if (Intrinsics.areEqual(activity2, activity) && LocalizeLogDatabaseInfoWindowKt.LJ != null) {
                    Window window = activity.getWindow();
                    if (window != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LocalizeLogDatabaseInfoWindowKt.LJ);
                    }
                    LocalizeLogDatabaseInfoWindowKt.LJ = null;
                    LocalizeLogDatabaseInfoWindowKt.LIZLLL = null;
                }
            }
        };
    }

    public static final State LIZLLL() {
        return State.getEntries().get(LIZ.getInt("state", State.MIN.ordinal()));
    }

    public static final void LIZIZ(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZ.storeInt("state", state.ordinal());
    }

    public static final void LIZ(Activity activity) {
        float fFloatValue;
        FragmentManager supportFragmentManager;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        LIZLLL = new WeakReference<>(activity);
        C05MY c05my = new C05MY(activity);
        float fFloatValue2 = 0.0f;
        if (LIZJ == null) {
            LIZJ = new Pair<>(Float.valueOf(0.0f), Float.valueOf(ScreenUtils.getScreenHeight(activity) / 3.0f));
        }
        Pair<Float, Float> pair = LIZJ;
        if (pair != null) {
            fFloatValue = pair.getFirst().floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        c05my.setTranslationX(fFloatValue);
        Pair<Float, Float> pair2 = LIZJ;
        if (pair2 != null) {
            fFloatValue2 = pair2.getSecond().floatValue();
        }
        c05my.setTranslationY(fFloatValue2);
        LJ = c05my;
        Intrinsics.checkNotNull(c05my);
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(activity);
        if (fragmentActivityTryAsFragmentActivity != null) {
            supportFragmentManager = fragmentActivityTryAsFragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        c05my.setFm(supportFragmentManager);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        Window window = activity.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(LJ, layoutParams);
            C05MY c05my2 = LJ;
            Intrinsics.checkNotNull(c05my2);
            c05my2.setClickable(true);
            View viewInflate = LayoutInflater.from(c05my2.getContext()).inflate(R.layout.__res_0x7f0d22be, (ViewGroup) null);
            LocalizeLogView localizeLogView = new LocalizeLogView(AppContextManager.INSTANCE.getApplicationContext(), null, 6);
            localizeLogView.setData(c05my2.f);
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p0x)).addView(localizeLogView);
            c05my2.addView(viewInflate);
            int i = C1381305Ma.LIZ[LIZLLL().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ViewParent parent = c05my2.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c05my2);
                        LJ = null;
                        LIZLLL = null;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05my2, R.id.qmd).setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05my2, R.id.ylu).setVisibility(8);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05my2, R.id.qmd).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05my2, R.id.ylu).setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.close), new ACListenerS40S0100000_2(c05my2, 3069));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fp4), new ACListenerS40S0100000_2(c05my2, 3070));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ru2), new ACListenerS40S0100000_2(c05my2, 3071));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ylu), new ACListenerS40S0100000_2(c05my2, 3072));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f7a), new ACListenerS16S0200000_2(c05my2, viewInflate, 743));
        }
    }
}
