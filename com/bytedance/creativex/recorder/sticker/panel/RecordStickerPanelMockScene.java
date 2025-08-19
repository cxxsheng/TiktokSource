package com.bytedance.creativex.recorder.sticker.panel;

import X.C0GR3;
import X.C0GX3;
import X.C0RH6;
import X.C2314321Fbf;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelMockScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes9.dex */
public final class RecordStickerPanelMockScene extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public DoubleColorBallAnimationView b;
    public int c;
    public ValueAnimator d;
    public boolean e;
    public final Lazy f;
    public final C0RH6 g;
    public final InterfaceC687550QrG h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        hide();
    }

    public final void hide() {
        ValueAnimator valueAnimator;
        this.e = false;
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null && valueAnimator2.isStarted() && (valueAnimator = this.d) != null) {
            valueAnimator.cancel();
        }
        C0GX3 c0gx3 = (C0GX3) this.f.getValue();
        if (c0gx3 != null) {
            c0gx3.LJJIJIIJIL(this.g);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0RH6] */
    public RecordStickerPanelMockScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 67));
        this.g = new C0GR3() { // from class: X.0RH6
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    RecordStickerPanelMockScene recordStickerPanelMockScene = this.a;
                    if (recordStickerPanelMockScene.e) {
                        recordStickerPanelMockScene.hide();
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.h = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C2314321Fbf.LIZIZ.LJI()) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701bb);
        } else {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701ba);
        }
        this.c = 0;
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setVisibility(8);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float dimensionPixelOffset2 = linearLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701b7);
        gradientDrawable.setCornerRadii(new float[]{dimensionPixelOffset2, dimensionPixelOffset2, dimensionPixelOffset2, dimensionPixelOffset2, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(linearLayout.getContext().getResources(), R.color.__res_0x7f061c20));
        linearLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c += dimensionPixelOffset;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-1, dimensionPixelOffset));
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        linearLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(linearLayout2.getContext().getResources(), R.color.__res_0x7f061c21));
        Intrinsics.checkNotNullExpressionValue(linearLayout2.getContext(), "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(24.0f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout2.getContext(), R.color.__res_0x7f061c28);
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        int iDip2Px3 = (int) UIUtils.dip2Px(8.0f);
        layoutParams2.setMargins(iDip2Px, iDip2Px3, iDip2Px, iDip2Px3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        imageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.__res_0x7f083180);
        linearLayout2.addView(imageView);
        Space space = new Space(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, new LinearLayout.LayoutParams(RangesKt___RangesKt.coerceAtLeast((int) UIUtils.dip2Px(0.5f), 1), -1));
        linearLayout2.addView(space);
        ImageView imageView2 = new ImageView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iDip2Px2, iDip2Px2);
        layoutParams3.leftMargin = iDip2Px;
        layoutParams3.rightMargin = iDip2Px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams3);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.MULTIPLY);
        imageView2.setImageResource(R.drawable.__res_0x7f083422);
        linearLayout2.addView(imageView2);
        ImageView imageView3 = new ImageView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iDip2Px2, iDip2Px2);
        layoutParams4.leftMargin = iDip2Px;
        layoutParams4.rightMargin = iDip2Px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
        imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView3.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.MULTIPLY);
        imageView3.setImageResource(R.drawable.__res_0x7f08311a);
        linearLayout2.addView(imageView3);
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout = new FrameLayout(context);
        int dimensionPixelOffset3 = frameLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07099d);
        this.c += dimensionPixelOffset3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, dimensionPixelOffset3));
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(context);
        int iDip2Px4 = (int) UIUtils.dip2Px(32.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iDip2Px4, iDip2Px4);
        layoutParams5.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, layoutParams5);
        frameLayout.addView(doubleColorBallAnimationView);
        this.b = doubleColorBallAnimationView;
        linearLayout.addView(frameLayout);
        return linearLayout;
    }
}
