package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.C1653100t0j;
import X.C1653130t0m;
import X.C1653710t1i;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentLivePhotoViewHolder extends MomentPageVideoViewHolder {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 49;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPageVideoViewHolder, com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final C1653130t0m getPreparePlayConfig() {
        C1653130t0m preparePlayConfig = super.getPreparePlayConfig();
        SimPlayOption simPlayOption = preparePlayConfig.LIZJ;
        if (simPlayOption != null) {
            simPlayOption.LJFF = true;
        }
        return preparePlayConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentLivePhotoViewHolder(VideoViewHolderProducerParams params, C1653710t1i abilityProvider, C1653100t0j moduleProvider) {
        super(params, abilityProvider, moduleProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        Intrinsics.checkNotNullParameter(moduleProvider, "moduleProvider");
    }
}
