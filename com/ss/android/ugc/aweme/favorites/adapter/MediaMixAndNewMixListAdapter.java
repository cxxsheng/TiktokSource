package com.ss.android.ugc.aweme.favorites.adapter;

import X.C0DXE;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MediaMixAndNewMixListAdapter extends C0DXE<Object> {
    public final MediaMixAndNewMixListViewModel A;
    public int B;
    public List<MixStruct> C;
    public final LifecycleOwner z;

    @Override // X.C0DXG, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < LLLLLZ()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return this.x.findItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.B == 2 && (holder instanceof MediaMixBaseViewHolder)) {
            ((MediaMixBaseViewHolder) holder).a = 2;
        }
    }

    @Override // X.C0DXG
    public final void LLLLLZL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 210), (Function2) null, new ALambdaS926S0100000_42(this, 212), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 213), (Function2) null, AFLambdaS391S0000000_33.get$arr$(94), 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaMixAndNewMixListAdapter(LifecycleOwner parent, MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel) {
        super(parent, null, 0 == true ? 1 : 0, 6);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = parent;
        this.A = mediaMixAndNewMixListViewModel;
        this.C = new ArrayList();
    }
}
