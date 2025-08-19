package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C859310Xgc;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.ExtendCommentStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HotSearchCommentExtendDiscussHolder extends EzViewHolder<HotFlowCardItem> {
    public LinearLayout a;
    public boolean b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 465));

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kvb);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1612, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(HotFlowCardItem hotFlowCardItem, int i, List list) {
        ArrayList<ExtendCommentStruct> extendCommentStruct;
        HotFlowCardItem item = hotFlowCardItem;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (!this.b) {
            this.b = true;
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            HotFlowCardInfoStruct data = item.getData();
            if (data != null && (extendCommentStruct = data.getExtendCommentStruct()) != null) {
                int size = extendCommentStruct.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ExtendCommentItemView extendCommentItemView = new ExtendCommentItemView(getContext(), i2);
                    extendCommentItemView.LIZ(extendCommentStruct.get(i2), (C859310Xgc) this.c.getValue());
                    LinearLayout linearLayout2 = this.a;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(extendCommentItemView);
                    }
                }
            }
        }
    }
}
