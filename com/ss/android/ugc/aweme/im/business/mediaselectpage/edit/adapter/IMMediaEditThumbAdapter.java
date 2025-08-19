package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter;

import X.C1740710vI2;
import X.C1EVP;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditThumbViewHolder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMMediaEditThumbAdapter;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMMediaEditThumbAdapter extends RecyclerView.Adapter<IMMediaEditThumbViewHolder> {
    public final IMMediaEditViewModel a;
    public final int b;
    public final int c;
    public MediaModel d;
    public final Lazy e;
    public RecyclerView f;
    public final ItemTouchHelper g;

    public final List<MediaModel> getData() {
        return (List) this.e.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f = recyclerView;
        this.g.attachToRecyclerView(recyclerView);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0M13] */
    public IMMediaEditThumbAdapter(IMMediaEditViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = (int) UIUtils.dip2Px(C1740710vI2.LIZIZ(), 16.0f);
        this.c = (int) UIUtils.dip2Px(C1740710vI2.LIZIZ(), 3.0f);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(251));
        final ?? r0 = new C1EVP() { // from class: X.0M13
            @Override // X.C1EVP
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // X.C1EVP
            public final void LIZJ(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // X.C1EVP
            public final void LIZIZ(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                IMMediaEditThumbAdapter iMMediaEditThumbAdapter = this.LIZ;
                IMMediaEditViewModel iMMediaEditViewModel = iMMediaEditThumbAdapter.a;
                List<MediaModel> list = CollectionsKt___CollectionsKt.toMutableList((Collection) iMMediaEditThumbAdapter.getData());
                iMMediaEditViewModel.getClass();
                Intrinsics.checkNotNullParameter(list, "list");
                if (!list.isEmpty()) {
                    iMMediaEditViewModel.ul1().postValue(list);
                }
            }

            @Override // X.C1EVP
            public final void onMove(int i, int i2) {
                IMMediaEditThumbAdapter iMMediaEditThumbAdapter = this.LIZ;
                List<MediaModel> data = iMMediaEditThumbAdapter.getData();
                Intrinsics.checkNotNullParameter(data, "data");
                if (!data.isEmpty() && data.size() > i && data.size() > i2) {
                    if (i < i2) {
                        int i3 = i;
                        while (i3 < i2) {
                            int i4 = i3 + 1;
                            Collections.swap(data, i3, i4);
                            i3 = i4;
                        }
                    } else {
                        int i5 = i2;
                        while (i5 < i) {
                            int i6 = i5 + 1;
                            Collections.swap(data, i5, i6);
                            i5 = i6;
                        }
                    }
                    iMMediaEditThumbAdapter.notifyItemMoved(i, i2);
                }
            }
        };
        this.g = new ItemTouchHelper(new ItemTouchHelper.Callback(r0) { // from class: X.1EVO
            public static final /* synthetic */ int LIZLLL = 0;
            public final C1EVP LIZJ;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isItemViewSwipeEnabled() {
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(r0, "onCallBack");
                this.LIZJ = r0;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
                super.onSelectedChanged(viewHolder, i);
                if (viewHolder != null) {
                    this.LIZJ.LIZ(viewHolder);
                }
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                C1EVP c1evp = this.LIZJ;
                viewHolder.getLayoutPosition();
                c1evp.LIZJ(viewHolder);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                this.LIZJ.LIZIZ(recyclerView, viewHolder);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(12, 12);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                if (viewHolder.getItemViewType() != target.getItemViewType()) {
                    return false;
                }
                this.LIZJ.onMove(viewHolder.getAdapterPosition(), target.getAdapterPosition());
                return true;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = IMMediaEditThumbViewHolder.j;
        IMMediaEditViewModel viewModel = this.a;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1931, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new IMMediaEditThumbViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IMMediaEditThumbViewHolder viewHolder2 = (IMMediaEditThumbViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        viewHolder2.l2(getData().get(i));
        ViewGroup.LayoutParams layoutParams = viewHolder2.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == 0) {
            marginLayoutParams.setMargins(this.b, 0, this.c, 0);
        } else if (i == getItemCount() - 1) {
            marginLayoutParams.setMargins(this.c, 0, this.b, 0);
        } else {
            int i2 = this.c;
            marginLayoutParams.setMargins(i2, 0, i2, 0);
        }
    }
}
