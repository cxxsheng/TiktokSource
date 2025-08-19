package com.bytedance.android.xr.utils;

import X.C044B;
import X.C1306530jzk;
import X.InterfaceC1296920jkF;
import X.InterfaceC2283461EJh;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class SwipeBackHelper implements InterfaceC2283461EJh {
    public final Activity LIZ;
    public WeakReference<Activity> LIZIZ;
    public C1306530jzk LIZJ;
    public final Lazy LIZLLL;
    public InterfaceC1296920jkF LJ;

    @Override // X.InterfaceC2283461EJh
    public final /* synthetic */ void LJI() {
    }

    public final C044B LJ() {
        return (C044B) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1296920jkF interfaceC1296920jkF = this.LJ;
        if (interfaceC1296920jkF != null) {
            interfaceC1296920jkF.onSwipeStateChange(1, view);
        }
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1296920jkF interfaceC1296920jkF = this.LJ;
        if (interfaceC1296920jkF != null) {
            interfaceC1296920jkF.onSwipeStateChange(2, view);
        }
    }

    public SwipeBackHelper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 60));
    }

    public final View LJFF(Activity activity) {
        if (activity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current is ");
            sb.append(this.LIZ.getClass().getSimpleName());
            sb.append(",getPreviousView is null");
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", StringBuilderCache.release(sb));
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "preDecorView !is ViewGroup");
            return null;
        }
        View childAt = ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).getChildAt(0);
        if (childAt == null) {
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "preView == null");
            return null;
        }
        return childAt;
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZJ(View view) {
        Activity activity;
        C1306530jzk c1306530jzk;
        C1306530jzk c1306530jzk2;
        Intrinsics.checkNotNullParameter(view, "view");
        Activity previousActivity = ActivityStack.getPreviousActivity(this.LIZ);
        if (previousActivity == null) {
            C1306530jzk c1306530jzk3 = this.LIZJ;
            if (c1306530jzk3 != null && c1306530jzk3.getChildCount() > 0 && (c1306530jzk2 = this.LIZJ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(c1306530jzk2, 0);
            }
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "checkPreviousActivity previousActivity == null");
        } else {
            WeakReference<Activity> weakReference = this.LIZIZ;
            String simpleName = null;
            Activity activity2 = null;
            simpleName = null;
            if (weakReference != null) {
                activity = weakReference.get();
            } else {
                activity = null;
            }
            if (!Intrinsics.areEqual(previousActivity, activity)) {
                View viewLJFF = LJFF(ActivityStack.getPreviousActivity(this.LIZ));
                WeakReference<Activity> weakReference2 = this.LIZIZ;
                if (weakReference2 != null && weakReference2.get() != null) {
                    WeakReference<Activity> weakReference3 = this.LIZIZ;
                    if (weakReference3 != null) {
                        activity2 = weakReference3.get();
                    }
                    Intrinsics.checkNotNull(activity2);
                    simpleName = Reflection.getOrCreateKotlinClass(activity2.getClass()).getSimpleName();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(simpleName);
                sb.append(" -> ");
                sb.append(Reflection.getOrCreateKotlinClass(previousActivity.getClass()).getSimpleName());
                CrashlyticsWrapper.log(4, "ImSwipeBackHelper", StringBuilderCache.release(sb));
                if (viewLJFF == null) {
                    C1306530jzk c1306530jzk4 = this.LIZJ;
                    if (c1306530jzk4 != null && c1306530jzk4.getChildCount() > 0 && (c1306530jzk = this.LIZJ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(c1306530jzk, 0);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(simpleName);
                    sb2.append(" -> ");
                    sb2.append(Reflection.getOrCreateKotlinClass(previousActivity.getClass()).getSimpleName());
                    sb2.append(" preView == null");
                    CrashlyticsWrapper.log(4, "ImSwipeBackHelper", StringBuilderCache.release(sb2));
                } else {
                    LJ().setPreContentView(viewLJFF);
                }
            }
        }
        InterfaceC1296920jkF interfaceC1296920jkF = this.LJ;
        if (interfaceC1296920jkF != null) {
            interfaceC1296920jkF.onSwipeStateChange(0, view);
        }
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZLLL(float f, View panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        InterfaceC1296920jkF interfaceC1296920jkF = this.LJ;
        if (interfaceC1296920jkF == null || !interfaceC1296920jkF.onPanelSlide(panel, LJ(), f)) {
            LJ().setTranslationX((f - 1) * LJ().getWidth());
        }
    }
}
