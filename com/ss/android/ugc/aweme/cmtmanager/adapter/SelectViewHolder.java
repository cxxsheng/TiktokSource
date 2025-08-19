package com.ss.android.ugc.aweme.cmtmanager.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SelectViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Lazy b;
    public Function2<? super Boolean, ? super Integer, Unit> c;

    public final CmtModel h2() {
        return (CmtModel) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 199));
    }

    public final void i2(TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (z) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ViewUtils.getActivity(this.a), R.color.TextPrimary));
            ViewExtensionFunctionsKt.setBold(textView, true, false);
        } else {
            ViewExtensionFunctionsKt.setBold(textView, false, false);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ViewUtils.getActivity(this.a), R.color.__res_0x7f060198));
        }
        textView.setSelected(z);
    }
}
