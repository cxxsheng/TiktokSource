package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.AbstractC1843740xyD;
import X.AbstractC396590Fa2;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C397060Fan;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class BaseSelectListAdapter<T> extends AbstractC1843740xyD<AbstractC396590Fa2<T>, T> {
    public Function1<? super T, Unit> A;
    public View B;
    public int C;
    public Function0<Unit> D;
    public final Lazy E;
    public final LifecycleOwner y;
    public int z;

    public Function3<Integer, Integer, View, Unit> LLLZ() {
        return null;
    }

    public abstract AbstractC396590Fa2 LLLZI(int i, ViewGroup viewGroup, LifecycleOwner lifecycleOwner);

    @Override // X.AbstractC1843740xyD
    public final int LLLLZIL() {
        if (this.B == null) {
            return 0;
        }
        return 1;
    }

    public final void LLLZIIL() {
        if (this.B != null) {
            this.B = null;
            notifyItemRemoved(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        if (i < LLLLZIL()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        C1754270vdu.LIZLLL().LJJIII(holder);
    }

    public final void LLLLZLLIL(View headerView) {
        Intrinsics.checkNotNullParameter(headerView, "headerView");
        View view = this.B;
        if (view == null) {
            this.B = headerView;
            notifyItemInserted(0);
        } else {
            if (Intrinsics.areEqual(view, headerView)) {
                return;
            }
            this.B = headerView;
            notifyItemChanged(0);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: X.0Fam
            public final /* synthetic */ BaseSelectListAdapter<T> a;

            {
                this.a = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                this.a.C = i;
                super.onScrollStateChanged(recyclerView2, i);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSelectListAdapter(LifecycleOwner owner) {
        super(null);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.y = owner;
        this.z = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 40.0f);
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(235));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == Integer.MAX_VALUE) {
            View view = this.B;
            Intrinsics.checkNotNull(view);
            return new C397060Fan(view);
        }
        return LLLZI(i, parent, this.y);
    }

    public void LLLLZLLLI(AbstractC396590Fa2<T> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == getItemCount() - 1) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, this.z);
        } else {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < LLLLZIL()) {
            return;
        }
        AbstractC396590Fa2<T> abstractC396590Fa2 = (AbstractC396590Fa2) holder;
        LLLLZLLLI(abstractC396590Fa2, i);
        T item = getItem(i);
        if (item != null) {
            abstractC396590Fa2.b = LLLZ();
            if (item instanceof IMMember) {
                abstractC396590Fa2.j2(i, item, getItem(i - 1));
            } else {
                abstractC396590Fa2.h2(i, item, getItem(i - 1));
            }
        }
        Function0<Unit> function0 = this.D;
        if (function0 != null && i == Math.max((getItemCount() - 1) - ((Number) this.E.getValue()).intValue(), 0)) {
            if (this.C != 0 || i == 0) {
                function0.invoke();
            }
        }
    }
}
