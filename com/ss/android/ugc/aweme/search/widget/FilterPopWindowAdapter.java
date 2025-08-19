package com.ss.android.ugc.aweme.search.widget;

import X.C0G0D;
import X.C1175930gb6;
import X.C1181040gjL;
import X.InterfaceC1181090gjQ;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterPopWindowAdapter extends RecyclerView.Adapter<FilterPopWindowViewHolder> {
    public final InterfaceC1181090gjQ a;
    public final Lazy b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.b.getValue()).size();
    }

    public FilterPopWindowAdapter(InterfaceC1181090gjQ itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = itemClickListener;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(969));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = FilterPopWindowViewHolder.e;
        InterfaceC1181090gjQ itemClickListener = this.a;
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        if (C1175930gb6.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31b8, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31b7, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new FilterPopWindowViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, itemClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iDp2px;
        FilterPopWindowViewHolder holder = (FilterPopWindowViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((List) this.b.getValue()).size()) {
            PoiClassFilterOptionStruct setting = (PoiClassFilterOptionStruct) ((List) this.b.getValue()).get(i);
            int itemCount = getItemCount();
            holder.getClass();
            Intrinsics.checkNotNullParameter(setting, "setting");
            Object value = holder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(setting.title);
            List<PoiOptionStruct> listLIZ = C0G0D.LIZ(setting.optionStructList);
            int i2 = itemCount - 1;
            if (i == i2) {
                iDp2px = UnitUtils.dp2px(20.0d);
            } else {
                iDp2px = 0;
            }
            ViewGroup.LayoutParams layoutParams = holder.h2().getLayoutParams();
            C1181040gjL c1181040gjL = null;
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iDp2px;
            boolean z = true;
            if (C1175930gb6.LIZ()) {
                holder.i2(holder.itemView.getContext());
                C1181040gjL c1181040gjL2 = holder.d;
                if (c1181040gjL2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeAdapter");
                } else {
                    c1181040gjL = c1181040gjL2;
                }
                c1181040gjL.a = listLIZ;
                c1181040gjL.notifyDataSetChanged();
                c1181040gjL.c = 4;
                c1181040gjL.d = 0;
                if (listLIZ.size() < c1181040gjL.c) {
                    z = false;
                }
                c1181040gjL.f = z;
                holder.j2(holder.itemView.getContext());
            } else {
                C1181040gjL c1181040gjL3 = holder.d;
                if (c1181040gjL3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeAdapter");
                } else {
                    c1181040gjL = c1181040gjL3;
                }
                c1181040gjL.a = listLIZ;
                c1181040gjL.notifyDataSetChanged();
                c1181040gjL.c = 4;
                c1181040gjL.d = 0;
                if (listLIZ.size() < c1181040gjL.c) {
                    z = false;
                }
                c1181040gjL.f = z;
            }
            int size = listLIZ.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (listLIZ.get(i3).isSelected()) {
                    holder.h2().scrollToPosition(i3);
                }
            }
        }
    }
}
