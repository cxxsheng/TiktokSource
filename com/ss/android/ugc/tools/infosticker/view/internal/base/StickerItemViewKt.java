package com.ss.android.ugc.tools.infosticker.view.internal.base;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerItemViewKt {
    public static final Pair<FrameLayout, EffectResourceStickerView> LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iDip2Px = (int) UIUtils.dip2Px(context, 57.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 75.0f);
        Float fValueOf = Float.valueOf(8.0f);
        return LIZ(context, 40.0f, 40.0f, iDip2Px, iDip2Px2, null, fValueOf, null, fValueOf);
    }

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(context, 93.0f, 93.0f, (int) UIUtils.dip2Px(context, 125.0f), (int) UIUtils.dip2Px(context, 109.0f), Float.valueOf(16.0f), Float.valueOf(8.0f), Float.valueOf(16.0f), Float.valueOf(8.0f));
    }

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(context, 80.0f, 80.0f, (int) UIUtils.dip2Px(context, 86.0f), (int) UIUtils.dip2Px(context, 86.0f), Float.valueOf(3.0f), Float.valueOf(3.0f), Float.valueOf(3.0f), Float.valueOf(3.0f));
    }

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZ(Context context, float f, float f2, int i, int i2, Float f3, Float f4, Float f5, Float f6) {
        Intrinsics.checkNotNullParameter(context, "context");
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(context);
        builder.setImageWidth((int) UIUtils.dip2Px(context, f));
        builder.setImageHeight((int) UIUtils.dip2Px(context, f2));
        builder.setEnableText(false);
        builder.setEnableBorder(false);
        builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(effectResourceStickerViewBuild, layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(i, i2));
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(context, 1384);
        frameLayout.setPadding(((Number) aLambdaS900S0100000_16.invoke(f3)).intValue(), ((Number) aLambdaS900S0100000_16.invoke(f4)).intValue(), ((Number) aLambdaS900S0100000_16.invoke(f5)).intValue(), ((Number) aLambdaS900S0100000_16.invoke(f6)).intValue());
        frameLayout.addView(effectResourceStickerViewBuild);
        return TuplesKt.to(frameLayout, effectResourceStickerViewBuild);
    }
}
