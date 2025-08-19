package com.ss.android.ugc.aweme.favorites.adapter;

import X.C1513105pO;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MediaMixListAdapter extends JediBaseSingleTypeAdapter<MixStruct> {
    public final MediaMixListViewModel A;
    public int B;
    public List<MixStruct> C;
    public final LifecycleOwner z;

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MediaMixViewHolder mediaMixViewHolder = new MediaMixViewHolder(parent);
        mediaMixViewHolder.c = new ALambdaS926S0100000_42(this, 214);
        return mediaMixViewHolder;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.B == 2 && (holder instanceof MediaMixViewHolder)) {
            ((MediaMixViewHolder) holder).a = 2;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends MixStruct> list, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(list, "list");
        DiffableAdapter.DefaultImpls.submitList(this, list, function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMixListAdapter(LifecycleOwner parent, MediaMixListViewModel mediaMixListViewModel) {
        super(parent, (C1513105pO) null, 6);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = parent;
        this.A = mediaMixListViewModel;
        new ArrayList();
        this.C = new ArrayList();
    }

    @Override // X.C0DXG, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
    }
}
