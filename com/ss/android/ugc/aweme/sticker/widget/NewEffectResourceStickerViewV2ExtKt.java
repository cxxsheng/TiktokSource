package com.ss.android.ugc.aweme.sticker.widget;

import X.C1827240xXb;
import X.C1827270xXe;
import X.C706770RhA;
import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerViewV2;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NewEffectResourceStickerViewV2ExtKt {
    public static final HashMap<Float, Float> LIZ = new HashMap<>();

    public static final float LIZ(float f, Context context) {
        if (f >= 0.0f) {
            HashMap<Float, Float> map = LIZ;
            Float f2 = map.get(Float.valueOf(f));
            if (f2 != null) {
                return f2.floatValue();
            }
            float fDip2Px = UIUtils.dip2Px(context, f);
            map.put(Float.valueOf(f), Float.valueOf(fDip2Px));
            return fDip2Px;
        }
        return f;
    }

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZIZ(final C1827240xXb c1827240xXb, final Context context, final boolean z) {
        Intrinsics.checkNotNullParameter(c1827240xXb, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        final float f = c1827240xXb.LJFF;
        final float f2 = c1827240xXb.LJI;
        final AFLambdaS394S0000000_36 configureImageView = AFLambdaS394S0000000_36.get$arr$(156);
        final int i = 2;
        final boolean z2 = false;
        AFLambdaS394S0000000_36 configLayout = AFLambdaS394S0000000_36.get$arr$(155);
        Intrinsics.checkNotNullParameter(configLayout, "configLayout");
        Intrinsics.checkNotNullParameter(configureImageView, "configureImageView");
        final int iLJIIIZ = (int) (((C706770RhA.LJIIIZ(context) - (c1827240xXb.LJJJIL * LIZ(c1827240xXb.LJIIJJI, context))) - LIZ(8.0f, context)) / c1827240xXb.LJJJIL);
        Function1<NewEffectResourceStickerViewV2.Builder, Unit> function1 = new Function1<NewEffectResourceStickerViewV2.Builder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.widget.NewEffectResourceStickerViewV2ExtKt$createNewStickerHolderItemViewV2$stickerView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NewEffectResourceStickerViewV2.Builder builder) {
                NewEffectResourceStickerViewV2.Builder createNewEffectResourceStickerViewV2 = builder;
                Intrinsics.checkNotNullParameter(createNewEffectResourceStickerViewV2, "$this$createNewEffectResourceStickerViewV2");
                createNewEffectResourceStickerViewV2.setImageWidth((int) NewEffectResourceStickerViewV2ExtKt.LIZ(f, context));
                createNewEffectResourceStickerViewV2.setImageHeight((int) NewEffectResourceStickerViewV2ExtKt.LIZ(f2, context));
                createNewEffectResourceStickerViewV2.setContainerWidth(iLJIIIZ);
                createNewEffectResourceStickerViewV2.setContainerHeight(iLJIIIZ);
                createNewEffectResourceStickerViewV2.setCircle(c1827240xXb.LIZ);
                createNewEffectResourceStickerViewV2.setEnableBorder(true);
                createNewEffectResourceStickerViewV2.setEnableText(c1827240xXb.LJIIZILJ);
                createNewEffectResourceStickerViewV2.setTextMarquee(c1827240xXb.LJIJ);
                createNewEffectResourceStickerViewV2.setMarginTop(c1827240xXb.LJIJJ);
                createNewEffectResourceStickerViewV2.setMarginLeft(c1827240xXb.LJIJJLI);
                createNewEffectResourceStickerViewV2.setTextMarginTop(c1827240xXb.LJIL);
                createNewEffectResourceStickerViewV2.setTextMarginBottom(c1827240xXb.LJJ);
                createNewEffectResourceStickerViewV2.setTextMarginLeft(i);
                createNewEffectResourceStickerViewV2.setTextMarginRight(i);
                createNewEffectResourceStickerViewV2.setBorderColorRes(c1827240xXb.LIZIZ);
                createNewEffectResourceStickerViewV2.setDownloadIconRes(c1827240xXb.LJIIL);
                createNewEffectResourceStickerViewV2.setLoadingIconRes(c1827240xXb.LJIILIIL);
                createNewEffectResourceStickerViewV2.setRoundRadius((int) NewEffectResourceStickerViewV2ExtKt.LIZ(c1827240xXb.LIZLLL, context));
                createNewEffectResourceStickerViewV2.setRoundRadiusForIcon((int) NewEffectResourceStickerViewV2ExtKt.LIZ(c1827240xXb.LIZJ, context));
                createNewEffectResourceStickerViewV2.setBorderWidth(c1827240xXb.LJ);
                createNewEffectResourceStickerViewV2.setEnableDotView(c1827240xXb.LJJIIJ);
                createNewEffectResourceStickerViewV2.setShouldShowDownloadImg(c1827240xXb.LJJIJ);
                createNewEffectResourceStickerViewV2.setUseCenterLoadingImg(c1827240xXb.LJJIJIIJI);
                createNewEffectResourceStickerViewV2.setUseNewTextEllipse(c1827240xXb.LJJIJL);
                createNewEffectResourceStickerViewV2.setSimpleLayoutMode(true);
                createNewEffectResourceStickerViewV2.setEnhancedLoadingEnabled(z);
                createNewEffectResourceStickerViewV2.setEnableNewStickerPanel(c1827240xXb.LJJIL);
                createNewEffectResourceStickerViewV2.setEnableExpandBorder(c1827240xXb.LJJJ);
                createNewEffectResourceStickerViewV2.setMultiStickerItem(z2);
                Function1<? super C1827270xXe, Unit> function12 = c1827240xXb.LJIILLIIL;
                if (function12 != null) {
                    function12.invoke(createNewEffectResourceStickerViewV2);
                }
                configureImageView.invoke(createNewEffectResourceStickerViewV2);
                return Unit.INSTANCE;
            }
        };
        NewEffectResourceStickerViewV2.Builder builder = new NewEffectResourceStickerViewV2.Builder(context);
        function1.invoke(builder);
        NewEffectResourceStickerViewV2 newEffectResourceStickerViewV2Build = builder.build();
        TextView textView = newEffectResourceStickerViewV2Build.getTextView();
        if (textView != null) {
            textView.setTextSize(11.0f);
        }
        TextView textView2 = newEffectResourceStickerViewV2Build.getTextView();
        if (textView2 != null) {
            textView2.setTypeface(Typeface.defaultFromStyle(0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) LIZ(-2.0f, context), (int) LIZ(-2.0f, context));
        layoutParams.gravity = 17;
        configLayout.invoke(layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(newEffectResourceStickerViewV2Build, layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        frameLayout.addView(newEffectResourceStickerViewV2Build);
        return TuplesKt.to(frameLayout, newEffectResourceStickerViewV2Build);
    }
}
