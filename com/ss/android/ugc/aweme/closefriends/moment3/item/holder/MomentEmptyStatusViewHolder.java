package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.InterfaceC1400690mRc;
import android.view.View;
import com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentQModelViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentEmptyStatusRootModule;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentEmptyStatusViewHolder extends BaseMomentQModelViewHolder<InterfaceC1400690mRc> {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder
    public final String LJIILIIL() {
        return "MomentFeedModelVH";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 45;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentQModelViewHolder
    public final Class<? extends QUIModule> LJIIZILJ() {
        return MomentEmptyStatusRootModule.class;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentQModelViewHolder
    public final MomentEmptyStatusRootModule LJIILJJIL() {
        return new MomentEmptyStatusRootModule(this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentEmptyStatusViewHolder(View rootView, VideoViewHolderProducerParams vhParams) {
        super(rootView, vhParams);
        Intrinsics.checkNotNullParameter(vhParams, "vhParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }
}
