package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.recommend;

import X.C780520Ucp;
import X.C842420WuT;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommonTitleViewHolder extends C842420WuT<C780520Ucp> {
    public final Lazy c;

    public CommonTitleViewHolder() {
        super(R.layout.__res_0x7f0d06a1);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 154));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C780520Ucp item = (C780520Ucp) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        ((TextView) this.c.getValue()).setText(this.itemView.getContext().getString(item.LIZ));
    }
}
