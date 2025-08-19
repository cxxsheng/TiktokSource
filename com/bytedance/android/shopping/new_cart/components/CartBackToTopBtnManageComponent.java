package com.bytedance.android.shopping.new_cart.components;

import X.AbstractC360950Dyk;
import X.C360930Dyi;
import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CartBackToTopBtnManageComponent extends AbstractC360950Dyk {
    public final C360930Dyi LIZIZ;
    public final View LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        Drawable drawable;
        int i;
        float fFloatValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Float currentFontScale;
        View view = this.LIZJ;
        if (view != null) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels);
            int i2 = (int) ((iCoerceAtMost * 40) / 375.0f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i2;
                layoutParams.width = i2;
                if (((Boolean) this.LJ.getValue()).booleanValue()) {
                    i = iCoerceAtMost * 8;
                } else {
                    i = iCoerceAtMost * 13;
                }
                int i3 = (int) (i / 375.0f);
                if (CartSettingUtils.LIZIZ() && (currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale()) != null) {
                    fFloatValue = currentFontScale.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                boolean z = layoutParams instanceof ViewGroup.MarginLayoutParams;
                if (z) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginEnd(i3);
                    }
                    if (z && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = (int) (((60 * fFloatValue) * iCoerceAtMost) / 375.0f);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            if (((Boolean) this.LJ.getValue()).booleanValue()) {
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable = companion.getDrawable(context, R.drawable.__res_0x7f0818d7);
            } else {
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawable = companion2.getDrawable(context2, R.drawable.__res_0x7f0810d9);
            }
            view.setBackground(drawable);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS20S0200000_7(view, this, 33));
        }
    }

    public final void LJIIL(boolean z) {
        if (z) {
            View view = this.LIZJ;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Dv0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ.LIZ.Zk1("cart_list_tab_show", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", "back_to_top_button")));
                        ExtensionsKt.visible(this.a.LIZJ);
                    }
                });
                return;
            }
            return;
        }
        View view2 = this.LIZJ;
        if (view2 == null) {
            return;
        }
        ExtensionsKt.gone(view2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartBackToTopBtnManageComponent(C360930Dyi objectContainer, View view) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = view;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 613));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 614));
    }
}
