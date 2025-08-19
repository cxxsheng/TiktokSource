package com.ss.android.ugc.aweme.closefriends.storyfusion.item.holder;

import android.view.View;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.photo.StoryMomentPhotoRootModule;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StoryMomentPhotoViewHolder extends StoryMomentBaseViewHolder {
    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.holder.StoryMomentBaseViewHolder
    public final Class<? extends QUIModule> LJLJJLL() {
        return StoryMomentPhotoRootModule.class;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentPhotoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.holder.StoryMomentBaseViewHolder
    public final QUIModule LJLJI(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LegacyParams mLegacyParams = this.mLegacyParams;
        Intrinsics.checkNotNullExpressionValue(mLegacyParams, "mLegacyParams");
        return new StoryMomentPhotoRootModule(rootView, mLegacyParams);
    }
}
