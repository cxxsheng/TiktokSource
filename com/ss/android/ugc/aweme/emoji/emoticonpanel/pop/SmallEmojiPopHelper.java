package com.ss.android.ugc.aweme.emoji.emoticonpanel.pop;

import X.C1740050vGy;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SmallEmojiPopHelper {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final Lazy LJIIIIZZ;

    public final ImageView LIZ() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final DmtTextView LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final RemoteImageView LIZJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    public final View LIZLLL() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final C1740050vGy LJ() {
        return (C1740050vGy) this.LJIIIIZZ.getValue();
    }

    public SmallEmojiPopHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 67));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 66));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 65));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 64));
        this.LJFF = (int) UIUtils.dip2Px(context, 88.0f);
        this.LJI = (int) UIUtils.dip2Px(context, 122.0f);
        this.LJII = "SmallEmojiPopHelper";
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 68));
    }
}
