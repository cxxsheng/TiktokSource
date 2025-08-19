package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337140D3l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartNumberComponent {
    public final Context LIZ;
    public final Lazy LIZIZ;

    static {
        new Object() { // from class: X.0CQg
        };
    }

    public final TextView LIZ() {
        return (TextView) this.LIZIZ.getValue();
    }

    public CartNumberComponent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.CartNumberComponent$numberDotView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                if (C337140D3l.LJ()) {
                    View view = ShoppingAsyncInflater.Companion.get(this.this$0.LIZ).getView(R.layout.__res_0x7f0d34f1, null, false);
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                    return (TextView) view;
                }
                View viewInflate = LayoutInflater.from(this.this$0.LIZ).inflate(R.layout.__res_0x7f0d34f1, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                return (TextView) viewInflate;
            }
        });
    }

    public final void LIZIZ(int i) {
        String strValueOf;
        if (i > 0) {
            LIZ().setVisibility(0);
            TextView textViewLIZ = LIZ();
            if ((textViewLIZ instanceof TextView) && textViewLIZ != null) {
                if (i > 99) {
                    strValueOf = "99+";
                } else {
                    strValueOf = String.valueOf(i);
                }
                textViewLIZ.setText(strValueOf);
                return;
            }
            return;
        }
        LIZ().setVisibility(8);
    }
}
