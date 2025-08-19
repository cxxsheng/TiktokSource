package com.ss.android.ugc.aweme.openplatform.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.StyleController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AuthRiskStyleController implements StyleController {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public AuthRiskStyleController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 366));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 365));
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 240.0f), (int) UIUtils.dip2Px(context, 124.0f));
        layoutParams.gravity = 1;
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        parent.addView((View) value, layoutParams);
    }
}
