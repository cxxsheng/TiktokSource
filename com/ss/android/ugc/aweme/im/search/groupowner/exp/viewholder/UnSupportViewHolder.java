package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C1717240ugB;
import android.view.View;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UnSupportViewHolder extends OwnerMsgTextViewHolder {
    public static final /* synthetic */ int l = 0;
    public final Lazy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnSupportViewHolder(View view) {
        super(view, null);
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 594));
    }

    @Override // com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgTextViewHolder, com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder
    public final void h2(Message msg) {
        float f;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.h2(msg);
        TextView textView = (TextView) this.k.getValue();
        if (C1717240ugB.LIZIZ(msg)) {
            f = 24.0f;
        } else {
            f = 15.0f;
        }
        textView.setTextSize(f);
        ((TextView) this.k.getValue()).setText(DefaultFlavorService.LIZIZ().LJIJI());
    }
}
