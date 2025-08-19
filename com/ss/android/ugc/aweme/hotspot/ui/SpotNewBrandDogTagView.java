package com.ss.android.ugc.aweme.hotspot.ui;

import X.C085A;
import X.C0Y7Q;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SpotNewBrandDogTagView extends RecyclerView.ViewHolder implements C0Y7Q {
    public static final /* synthetic */ int j = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;

    public final LinearLayout h2() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ViewGroup i2() {
        return (ViewGroup) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotNewBrandDogTagView(ViewGroup itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 309));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 397));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 396));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 395));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, itemView, 51));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 400));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 399));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 398));
    }

    public final String j2(int i, String str) {
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        String string = i2().getContext().getString(i);
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0Y7Q
    public final void LLIZLLLIL(int i, boolean z, String str, Boolean bool) throws Resources.NotFoundException {
        int i2;
        if (z) {
            ViewUtils.LJIILIIL(this.itemView, 8);
            return;
        }
        ViewUtils.LJIILIIL(this.itemView, 0);
        h2().setBackground(i2().getResources().getDrawable(R.drawable.__res_0x7f0824eb));
        Pair pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f08253d), j2(R.string.__res_0x7f1139d5, str));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str2 = (String) pair.getSecond();
        if (this.i != iIntValue) {
            this.i = iIntValue;
            Drawable drawable = i2().getResources().getDrawable(iIntValue);
            Object value = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).getLayoutParams().width = drawable.getIntrinsicWidth() - ((int) C085A.LIZIZ(9));
            ((DraweeView) this.d.getValue()).setImageDrawable(drawable);
        }
        Object value2 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((TextView) value2).setText(str2);
        if (1 <= i && i <= 20) {
            i2 = i;
        } else {
            i2 = -1;
        }
        if (i2 > 0) {
            Object value3 = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            Object value4 = this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ViewUtils.LJIILJJIL(true, value3, value4);
            Object value5 = this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((TextView) value5).setText(String.valueOf(i));
        } else {
            Object value6 = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            Object value7 = this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            ViewUtils.LJIILJJIL(false, value6, value7);
        }
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            Object value8 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
            Object value9 = this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
            ViewUtils.LJIILJJIL(false, value8, value9);
        } else {
            Object value10 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
            Object value11 = this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
            ViewUtils.LJIILJJIL(true, value10, value11);
        }
        if (i2 <= 0 && Intrinsics.areEqual(bool, bool2)) {
            ViewUtils.LJIILIIL(h2(), 8);
        } else {
            ViewUtils.LJIILIIL(h2(), 0);
        }
    }
}
