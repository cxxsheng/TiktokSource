package com.ss.android.ugc.aweme.base.utils;

import X.C044C;
import X.C1306510jzi;
import X.InterfaceC2283461EJh;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class SwipeBackHelperV2 implements InterfaceC2283461EJh {
    public static final /* synthetic */ int LJFF = 0;
    public final Activity LIZ;
    public Activity LIZIZ;
    public C1306510jzi LIZJ;
    public final Lazy LIZLLL;
    public OnSwipeChangeListener LJ;

    public interface OnSwipeChangeListener {
        boolean onPanelSlide(View view, View view2, float f);

        boolean onSwipePreCancelConfirm();

        void onSwipeStateChange(int i, View view);
    }

    @Override // X.InterfaceC2283461EJh
    public final /* synthetic */ void LJI() {
    }

    public final C044C LJ() {
        return (C044C) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OnSwipeChangeListener onSwipeChangeListener = this.LJ;
        if (onSwipeChangeListener != null) {
            onSwipeChangeListener.onSwipeStateChange(1, view);
        }
    }

    public SwipeBackHelperV2(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 102));
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OnSwipeChangeListener onSwipeChangeListener = this.LJ;
        if (onSwipeChangeListener != null) {
            onSwipeChangeListener.onSwipeStateChange(2, view);
        }
        this.LIZ.finish();
        this.LIZ.overridePendingTransition(R.anim.__res_0x7f010257, R.anim.__res_0x7f010257);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "preView == null");
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZJ(View view) {
        String simpleName;
        C1306510jzi c1306510jzi;
        C1306510jzi c1306510jzi2;
        Intrinsics.checkNotNullParameter(view, "view");
        Activity previousActivity = ActivityStack.getPreviousActivity(this.LIZ);
        if (previousActivity == null) {
            C1306510jzi c1306510jzi3 = this.LIZJ;
            if (c1306510jzi3 != null && c1306510jzi3.getChildCount() > 0 && (c1306510jzi2 = this.LIZJ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(c1306510jzi2, 0);
            }
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "checkPreviousActivity previousActivity == null");
        } else if (!Intrinsics.areEqual(previousActivity, this.LIZIZ)) {
            View viewLJFF = LJFF(ActivityStack.getPreviousActivity(this.LIZ));
            Activity activity = this.LIZIZ;
            if (activity != null) {
                Intrinsics.checkNotNull(activity);
                simpleName = Reflection.getOrCreateKotlinClass(activity.getClass()).getSimpleName();
            } else {
                simpleName = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(simpleName);
            sb.append(" -> ");
            sb.append(Reflection.getOrCreateKotlinClass(previousActivity.getClass()).getSimpleName());
            CrashlyticsWrapper.log(4, "ImSwipeBackHelper", StringBuilderCache.release(sb));
            if (viewLJFF == null) {
                C1306510jzi c1306510jzi4 = this.LIZJ;
                if (c1306510jzi4 != null && c1306510jzi4.getChildCount() > 0 && (c1306510jzi = this.LIZJ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(c1306510jzi, 0);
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
        OnSwipeChangeListener onSwipeChangeListener = this.LJ;
        if (onSwipeChangeListener != null) {
            onSwipeChangeListener.onSwipeStateChange(0, view);
        }
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZLLL(float f, View panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        OnSwipeChangeListener onSwipeChangeListener = this.LJ;
        if (onSwipeChangeListener == null || !onSwipeChangeListener.onPanelSlide(panel, LJ(), f)) {
            LJ().setTranslationX((f - 1) * LJ().getWidth());
        }
    }
}
