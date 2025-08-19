package com.ss.android.ugc.aweme.lancet.view;

import X.C1289090jXc;
import X.C1289100jXd;
import X.C1289110jXe;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import com.ss.android.ugc.aweme.experiment.AppCompatSkipInsetOpt;
import kotlin.Lazy;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class AppCompatLancet {
    public static void requestApplyInsets(View view) {
        Lazy lazy = AppCompatSkipInsetOpt.LIZ;
        if (!AppCompatSkipInsetOpt.LIZIZ(view.getContext())) {
            Origin.callVoid();
        }
    }

    public static void checkAppCompatTheme(View view, Context context) {
        if (!C1289100jXd.LIZ()) {
            Origin.callVoid();
        }
    }

    public final void callbackFailAsync(int i, Handler handler) {
        if (!C1289090jXc.LIZ()) {
            Origin.callVoid();
        }
    }

    public static void checkCompatibleTheme(Context context, AttributeSet attributeSet, int i, int i2) {
        if (!C1289110jXe.LIZ()) {
            Origin.callVoid();
        }
    }

    public static void checkTextAppearance(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        if (!C1289110jXe.LIZ()) {
            Origin.callVoid();
        }
    }
}
