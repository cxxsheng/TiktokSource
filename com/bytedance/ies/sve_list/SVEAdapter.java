package com.bytedance.ies.sve_list;

import X.C19672911rI;
import X.InterfaceC19673111rK;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SVEAdapter<Item extends InterfaceC19673111rK, RV extends RecyclerView> extends ListAdapter<Item, C19672911rI<Item>> {
    public final List<Item> b;
    public final Function2<Integer, SVEAdapter<Item, RV>, RecyclerViewItemWidget<? extends Item>> c;
    public final RecyclerList<?, Item, RV> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return getItem(i).getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.ListAdapter
    public final void submitList(List<? extends Item> list) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        if (list != 0) {
            arrayList.addAll(list);
        }
        super.submitList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C19672911rI c19672911rI = (C19672911rI) viewHolder;
        super.onViewAttachedToWindow(c19672911rI);
        RecyclerViewItemWidget<Item> recyclerViewItemWidget = c19672911rI.a;
        recyclerViewItemWidget.getClass();
        recyclerViewItemWidget.Kg(AFLambdaS397S0000000_39.get$arr$(188));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C19672911rI c19672911rI = (C19672911rI) viewHolder;
        super.onViewDetachedFromWindow(c19672911rI);
        RecyclerViewItemWidget<Item> recyclerViewItemWidget = c19672911rI.a;
        recyclerViewItemWidget.getClass();
        recyclerViewItemWidget.Kg(AFLambdaS397S0000000_39.get$arr$(189));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SVEAdapter(Function2<? super Integer, ? super SVEAdapter<Item, RV>, ? extends RecyclerViewItemWidget<? extends Item>> function2, RecyclerList<?, Item, RV> recyclerList) {
        super(new DiffUtil.ItemCallback<Item>() { // from class: X.11rJ
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(Object obj, Object obj2) {
                return obj2;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object obj, Object obj2) {
                return ((InterfaceC19673111rK) obj).LIZIZ((InterfaceC19673111rK) obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object obj, Object obj2) {
                return Intrinsics.areEqual(((InterfaceC19673111rK) obj).getId(), ((InterfaceC19673111rK) obj2).getId());
            }
        });
        this.c = function2;
        this.d = recyclerList;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C19672911rI c19672911rI = (C19672911rI) viewHolder;
        Item itemProps = getItem(i);
        RecyclerViewItemWidget<Item> recyclerViewItemWidget = c19672911rI.a;
        Intrinsics.checkExpressionValueIsNotNull(itemProps, "itemProps");
        recyclerViewItemWidget.J4(itemProps);
        c19672911rI.a.afterUpdate(itemProps);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerViewItemWidget<? extends Item> recyclerViewItemWidgetInvoke = this.c.invoke(Integer.valueOf(i), this);
        if (recyclerViewItemWidgetInvoke.xh()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d35c1, viewGroup, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d35c0, viewGroup, false);
        }
        RecyclerList<?, Item, RV> recyclerList = this.d;
        Integer numValueOf = Integer.valueOf(R.id.zlf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            recyclerViewItemWidgetInvoke.load(recyclerList, numValueOf, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C19672911rI(recyclerViewItemWidgetInvoke);
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
