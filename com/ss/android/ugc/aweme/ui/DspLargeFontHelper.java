package com.ss.android.ugc.aweme.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper;
import com.ss.android.ugc.aweme.experiment.DspLargeFontAdaptionExp;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public final class DspLargeFontHelper implements IDspLargeFontHelper {
    public static volatile DspLargeFontHelper LIZLLL;
    public final float LIZ = FontMode.LargeFont130.getFontScale();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(896));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 611));

    public static DspLargeFontHelper LIZLLL() {
        if (LIZLLL == null) {
            synchronized (DspLargeFontHelper.class) {
                if (LIZLLL == null) {
                    LIZLLL = new DspLargeFontHelper();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper
    public final float LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper
    public final boolean isLargeFontMode() {
        return ((Boolean) this.LIZJ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper
    public final float getScale() {
        FontMode fontMode;
        FontMode fontMode2;
        float fontScale = 1.0f;
        if (!DspLargeFontAdaptionExp.LIZ()) {
            return 1.0f;
        }
        if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null && (fontMode2 = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                fontScale = fontMode2.getFontScale();
            }
            return RangesKt___RangesKt.coerceAtMost(fontScale, FontMode.LargeFont115.getFontScale());
        }
        ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ2 == null || (fontMode = iLargeFontModeServiceLIZ2.getFontMode()) == null) {
            return 1.0f;
        }
        return fontMode.getFontScale();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper
    public final void LIZJ(TextView view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextSize(0, view.getTextSize() * f);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper
    public final void LIZIZ(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getLayoutParams().width < 0 && view.getLayoutParams().height < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (Integer.valueOf(layoutParams.width).intValue() > 0) {
                layoutParams.width = (int) (r1.intValue() * f);
            }
            if (Integer.valueOf(layoutParams.height).intValue() > 0) {
                layoutParams.height = (int) (r1.intValue() * f);
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
