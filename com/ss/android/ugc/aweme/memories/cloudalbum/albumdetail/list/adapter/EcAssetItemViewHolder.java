package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter;

import X.AbstractC540180L0j;
import X.C528780Khl;
import X.C528800Khn;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class EcAssetItemViewHolder extends AbstractC540180L0j {
    public static final String l = Reflection.getOrCreateKotlinClass(EcAssetItemViewHolder.class).getSimpleName();
    public Job a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;

    public final ImageView h2() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView i2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final void j2() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(8);
        Object value2 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
        Object value3 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(8);
    }

    public final void k2(C528800Khn c528800Khn) {
        String string;
        View view = this.itemView;
        C528780Khl c528780Khl = c528800Khn.LIZ;
        if (c528780Khl != null && c528780Khl.LJII()) {
            string = view.getContext().getString(R.string.__res_0x7f1123aa);
        } else {
            string = view.getContext().getString(R.string.__res_0x7f11238c);
        }
        view.setContentDescription(string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAssetItemViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 197));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 195));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 194));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, CameraPositionSearchWaitTime.DEFAULT));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 199));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 193));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 198));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 192));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 196));
        this.k = true;
    }
}
