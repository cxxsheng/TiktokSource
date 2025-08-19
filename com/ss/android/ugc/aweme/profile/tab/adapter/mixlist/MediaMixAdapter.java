package com.ss.android.ugc.aweme.profile.tab.adapter.mixlist;

import X.C0DXE;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MediaMixAdapter extends C0DXE<Object> {
    public final boolean A;
    public final String B;
    public final Integer C;
    public final MediaMixListViewModel z;

    @Override // X.C0DXG, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < LLLLLZ()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return this.x.findItemViewType(i);
    }

    @Override // X.C0DXG
    public final void LLLLLZL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 457), (Function2) null, new ALambdaS922S0100000_38(this, OpenOptimizeTakePhotoMaxW.OPTION_W), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 458), (Function2) null, new ALambdaS926S0100000_42(this, 459), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 460), (Function2) null, new ALambdaS926S0100000_42(this, 461), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 462), (Function2) null, new ALambdaS926S0100000_42(this, 463), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS926S0100000_42(this, 464), (Function2) null, new ALambdaS922S0100000_38(this, 719), 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMixAdapter(LifecycleOwner parent, MediaMixListViewModel mMediaMixListViewModel, boolean z, String str, Integer num) {
        super(parent, new DiffUtil.ItemCallback<Object>() { // from class: X.16KX
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if ((oldItem instanceof CombineMixListResponse) && (newItem instanceof CombineMixListResponse) && ((CombineMixListResponse) oldItem).isEquals((CombineMixListResponse) newItem)) {
                    return true;
                }
                if ((oldItem instanceof C16KZ) && (newItem instanceof C16KZ)) {
                    oldItem.getClass();
                    return true;
                }
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if ((oldItem instanceof CombineMixListResponse) && (newItem instanceof CombineMixListResponse)) {
                    return true;
                }
                if ((oldItem instanceof C16KZ) && (newItem instanceof C16KZ)) {
                    oldItem.getClass();
                    return true;
                }
                return Intrinsics.areEqual(oldItem, newItem);
            }
        }, null, 4);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mMediaMixListViewModel, "mMediaMixListViewModel");
        this.z = mMediaMixListViewModel;
        this.A = z;
        this.B = str;
        this.C = num;
        this.mShowFooter = false;
    }
}
