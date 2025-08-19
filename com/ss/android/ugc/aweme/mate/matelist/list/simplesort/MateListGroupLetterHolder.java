package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.C370800EYx;
import android.widget.TextView;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MateListGroupLetterHolder extends EzLayoutViewHolder<C370800EYx> {
    public final Lazy b;

    public MateListGroupLetterHolder() {
        super(R.layout.__res_0x7f0d1331);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 375));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        String strValueOf;
        C370800EYx item = (C370800EYx) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        TextView textView = (TextView) this.b.getValue();
        if (textView != null) {
            int i2 = item.LIZ;
            if (i2 == -1) {
                strValueOf = "#";
            } else {
                strValueOf = String.valueOf((char) (i2 + 65));
            }
            textView.setText(strValueOf);
        }
    }
}
