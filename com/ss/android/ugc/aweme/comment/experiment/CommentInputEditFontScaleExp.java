package com.ss.android.ugc.aweme.comment.experiment;

import android.widget.TextView;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_input_edit_font_scale_exp")
/* loaded from: classes18.dex */
public final class CommentInputEditFontScaleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(117));

    @JvmStatic
    public static final void LIZ(TextView textView, float f) {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            if (textView != null) {
                textView.setTextSize(2, f);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setTextSize(1, f);
        }
    }
}
