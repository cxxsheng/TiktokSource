package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.C1653090t0i;
import X.C1653720t1j;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentAudioViewHolder extends MomentPagePhotosViewHolder {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 28;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentAudioViewHolder(VideoViewHolderProducerParams params, C1653720t1j abilityProvider, C1653090t0i moduleProvider) {
        super(params, abilityProvider, moduleProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        Intrinsics.checkNotNullParameter(moduleProvider, "moduleProvider");
    }
}
