package com.ss.android.ugc.aweme.forward.comment;

import X.C763260Tq5;
import android.content.Context;
import android.text.SpannableStringBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ForwardCommentEditTextWrapper {
    public final Context LIZ;
    public final DmtEditText LIZIZ;
    public int LIZJ;
    public final C763260Tq5 LIZLLL;
    public int LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final CharSequence LIZ(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (spannableStringBuilder.length() > this.LIZJ || this.LJIIIIZZ) {
            spannableStringBuilder.append((char) 8230);
        }
        if (this.LJFF) {
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(this.LJI.getValue(), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), 18);
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(this.LJII.getValue(), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), 18);
        }
        spannableStringBuilder.setSpan(this.LJIIIZ.getValue(), 0, spannableStringBuilder.length(), 18);
        return spannableStringBuilder;
    }

    public ForwardCommentEditTextWrapper(Context context, DmtEditText editText, int i, C763260Tq5 config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = editText;
        this.LIZJ = i;
        this.LIZLLL = config;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 564));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 565));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 186));
    }
}
