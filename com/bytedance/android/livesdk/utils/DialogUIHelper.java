package com.bytedance.android.livesdk.utils;

import X.C1621630sBy;
import X.C937180aO1;
import X.C937190aO2;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class DialogUIHelper {
    public static final DialogUIHelper INSTANCE = new DialogUIHelper();

    public final void updateMorPanelButtonColor(final View iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        final PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(C1621630sBy.LJ(R.color.__res_0x7f061e87), PorterDuff.Mode.SRC_ATOP);
        TimonTransmit.android_view_View_post(iconView, new Runnable() { // from class: X.0Wpu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = iconView;
                if (view instanceof ImageView) {
                    Drawable drawable = ((ImageView) view).getDrawable();
                    if (drawable != null) {
                        drawable.setColorFilter(porterDuffColorFilter);
                        return;
                    }
                    return;
                }
                Drawable background = view.getBackground();
                if (background == null) {
                    return;
                }
                background.setColorFilter(porterDuffColorFilter);
            }
        });
    }

    public final void updateTitleView(TextView textView) {
        ViewGroup.LayoutParams layoutParams;
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b40);
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            layoutParams.height = iLJIIIIZZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        }
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b41);
        if (textView != null) {
            textView.setTextSize(0, iLJIIIIZZ2);
        }
        updateTextColor(textView, C1621630sBy.LJ(R.color.__res_0x7f061e81));
    }

    public final void updateTextColor(TextView textView, int i) {
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public final void updateContentTextView(TextView textView, boolean z) {
        updateTextColor(textView, C1621630sBy.LJ(R.color.__res_0x7f061e81));
    }

    public final void updateUI(boolean z, Function0<Unit> operate) {
        Intrinsics.checkNotNullParameter(operate, "operate");
        Class cls = Boolean.TYPE;
        Boolean bool = Boolean.FALSE;
        Gson gson = C937190aO2.LIZ;
        Object objLJ = C937180aO1.LJ("live_panel_standardized", cls, bool, false);
        Intrinsics.checkNotNullExpressionValue(objLJ, "getValue(...)");
        if (((Boolean) objLJ).booleanValue() && z) {
            operate.invoke();
        }
    }

    public final void updateContentBackground(boolean z, SheetBaseDialog dialog, Function0<Unit> keepCurSetting) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(keepCurSetting, "keepCurSetting");
        Class cls = Boolean.TYPE;
        Boolean bool = Boolean.FALSE;
        Gson gson = C937190aO2.LIZ;
        Object objLJ = C937180aO1.LJ("live_panel_standardized", cls, bool, false);
        Intrinsics.checkNotNullExpressionValue(objLJ, "getValue(...)");
        if (((Boolean) objLJ).booleanValue() && z) {
            dialog.setApplyCommonUI(true);
        } else {
            keepCurSetting.invoke();
        }
    }
}
