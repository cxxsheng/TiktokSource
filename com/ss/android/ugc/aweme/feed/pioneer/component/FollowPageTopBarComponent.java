package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.AnonymousClass1415;
import X.C1FJ4;
import X.InterfaceC20205513v0;
import Y.ACListenerS50S0100000_13;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageViewComponent;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class FollowPageTopBarComponent extends AbsFollowPageViewComponent implements InterfaceC20205513v0 {
    public ViewGroup f;

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageTopBarComponent";
    }

    @Override // X.InterfaceC20205513v0
    public final DoubleColorBallAnimationView getLoadingView() {
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
            viewGroup = null;
        }
        return (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jeq);
    }

    @Override // X.InterfaceC20205513v0
    public final TextView getTitleView() {
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
            viewGroup = null;
        }
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jet);
    }

    @Override // X.InterfaceC20205513v0
    public final View h21() {
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
            viewGroup = null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jep);
    }

    @Override // X.InterfaceC20205513v0
    public final TextView yF0() {
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
            viewGroup = null;
        }
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jer);
    }

    @Override // X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        FragmentActivity fragmentActivityLJIILIIL;
        TextPaint paint;
        TextPaint paint2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (AnonymousClass1415.LIZ() && (fragmentActivityLJIILIIL = LJIILIIL()) != null) {
            Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivityLJIILIIL), R.layout.__res_0x7f0d11e1, parent, true), "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.jc9);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            int statusBarHeight = StatusBarUtil.getStatusBarHeight();
            ViewGroup viewGroup = this.f;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
                viewGroup = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin += statusBarHeight;
            }
            TextView titleView = getTitleView();
            if (titleView != null && (paint2 = titleView.getPaint()) != null) {
                paint2.setFakeBoldText(true);
            }
            TextView titleView2 = getTitleView();
            if (titleView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(titleView2, new ACListenerS50S0100000_13(this, 94));
            }
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
                viewGroup2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.jes);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if (layoutParams2 != null) {
                    int iRoundToInt = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * C1FJ4.LIZ.x3());
                    layoutParams2.width = iRoundToInt;
                    layoutParams2.height = iRoundToInt;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS50S0100000_13(this, 95));
            }
            TextView textViewYF0 = yF0();
            if (textViewYF0 != null && (paint = textViewYF0.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            ViewGroup viewGroup3 = this.f;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topBarLayout");
            } else {
                return viewGroup3;
            }
        }
        return null;
    }
}
