package com.bytedance.ies.ugc.aweme.interest.ui;

import X.C1CIR;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CustomNoTintDrawable extends C1CIR {
    @Override // X.C1CIR, android.graphics.drawable.Drawable
    public final void setColorFilter(int i, PorterDuff.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    @Override // X.C1CIR, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // X.C1CIR, android.graphics.drawable.Drawable
    public final void setTint(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomNoTintDrawable(Drawable delegate) {
        super(delegate, AFLambdaS426S0000000_13.get$arr$(7));
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }
}
