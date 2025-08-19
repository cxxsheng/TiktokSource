package com.bytedance.ies.ugc.aweme.category.component.viewholder;

import X.C1078580e45;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class QueryRVHolder extends RecyclerView.ViewHolder {
    public final Lazy a;

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryRVHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 10));
    }

    public final <T extends View> T h2(int i) {
        C1078580e45 c1078580e45 = (C1078580e45) this.a.getValue();
        T t2 = (T) c1078580e45.LIZIZ.get(i);
        if (t2 == null) {
            t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1078580e45.LIZ, i);
        }
        c1078580e45.LIZIZ.put(i, t2);
        if (t2 instanceof View) {
            return t2;
        }
        return null;
    }
}
