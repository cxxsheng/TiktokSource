package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter;

import X.C0M23;
import X.C560520Lrr;
import Y.ASListenerS6S0100000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMEditVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMEditPreviewAdapter extends RecyclerView.Adapter<IMMediaEditBaseHolder> {
    public final IMMediaEditViewModel a;
    public final Lazy b;
    public RecyclerView c;
    public C0M23 d;

    public final List<MediaModel> getData() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        IMMediaEditBaseHolder holder = (IMMediaEditBaseHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        IMMediaEditBaseHolder holder = (IMMediaEditBaseHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetachedFromWindow();
    }

    public IMEditPreviewAdapter(IMMediaEditViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(250));
    }

    public final void LLLLIL(MediaModel mediaModel) {
        RecyclerView recyclerView;
        if (mediaModel != null && getData().contains(mediaModel) && (recyclerView = this.c) != null) {
            recyclerView.scrollToPosition(getData().indexOf(mediaModel));
        }
    }

    public final MediaModel LLLLJI(int i) {
        if (i >= 0 && i < getData().size()) {
            return getData().get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (getData().get(i).isVideo()) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS6S0100000_13(this, 3));
        this.c = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IMMediaEditBaseHolder viewHolder2 = (IMMediaEditBaseHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        viewHolder2.l2(getData().get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        IMMediaEditBaseHolder c560520Lrr;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            int i2 = IMEditVideoViewHolder.q;
            IMMediaEditViewModel viewModel = this.a;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1936, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            c560520Lrr = new IMEditVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel);
        } else {
            int i3 = C560520Lrr.j;
            IMMediaEditViewModel viewModel2 = this.a;
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1934, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            c560520Lrr = new C560520Lrr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, viewModel2);
        }
        c560520Lrr.f = this.d;
        return c560520Lrr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        IMMediaEditBaseHolder viewHolder2 = (IMMediaEditBaseHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        viewHolder2.m2(getData().get(i), payloads);
    }
}
