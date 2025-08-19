package com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder;

import X.AbstractC19417710rE;
import X.C19417410rB;
import X.C281860AuT;
import X.InterfaceC19418310rK;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class CardNotDisplayItemViewHolder extends AbstractC19417710rE {
    public final FrameLayout a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardNotDisplayItemViewHolder(C281860AuT container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19417710rE
    public final void k2(C19417410rB model) {
        View second;
        View editIconView;
        InterfaceC19418310rK interfaceC19418310rK;
        Intrinsics.checkNotNullParameter(model, "model");
        Pair<Integer, View> pair = model.LIZJ;
        if (pair != null && (second = pair.getSecond()) != 0) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(second, null);
            if ((second instanceof InterfaceC19418310rK) && (interfaceC19418310rK = (InterfaceC19418310rK) second) != null) {
                editIconView = interfaceC19418310rK.getEditIconView();
            } else {
                editIconView = null;
            }
            if (model.LIZIZ) {
                model.LIZJ.getSecond().setClickable(false);
                ViewExtensionFunctionsKt.onDebounceClick(500L, this.a, new ALambdaS922S0100000_38(model, 652));
                if (editIconView != null) {
                    ViewExtensionsKt.LJIIIIZZ(editIconView);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, editIconView, new ALambdaS922S0100000_38(model, 653));
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, null);
            if (editIconView != null) {
                ViewExtensionsKt.makeGone(editIconView);
            }
            model.LIZJ.getSecond().setClickable(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19417710rE
    public final void h2(C19417410rB model) {
        View second;
        FrameLayout.LayoutParams layoutParams;
        InterfaceC19418310rK interfaceC19418310rK;
        InterfaceC19418310rK interfaceC19418310rK2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        Pair<Integer, View> pair = model.LIZJ;
        if (pair != null && (second = pair.getSecond()) != 0) {
            second.clearAnimation();
            ViewParent parent = second.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, second);
            }
            this.a.addView(second);
            Drawable drawable = ContextCompat.getDrawable(this.a.getContext(), R.drawable.__res_0x7f084f51);
            if (drawable != null && (second instanceof InterfaceC19418310rK) && (interfaceC19418310rK2 = (InterfaceC19418310rK) second) != null) {
                Lazy lazy = PandaViewUtils.LIZ;
                interfaceC19418310rK2.LJIIJJI(drawable, PandaViewUtils.LJIIJJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060004)), true);
            }
            ViewGroup.LayoutParams layoutParams2 = second.getLayoutParams();
            if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.gravity = 17;
            if ((second instanceof InterfaceC19418310rK) && (interfaceC19418310rK = (InterfaceC19418310rK) second) != null) {
                interfaceC19418310rK.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(second, layoutParams);
        }
        k2(model);
    }
}
