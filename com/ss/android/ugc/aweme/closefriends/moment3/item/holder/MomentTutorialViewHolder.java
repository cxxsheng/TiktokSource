package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.C1653060t0f;
import X.C1653710t1i;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentTutorialViewHolder extends MomentPageVideoViewHolder {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 47;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentTutorialViewHolder(VideoViewHolderProducerParams params, C1653710t1i provider, C1653060t0f moduleProvider) {
        super(params, provider, moduleProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(moduleProvider, "moduleProvider");
    }
}
