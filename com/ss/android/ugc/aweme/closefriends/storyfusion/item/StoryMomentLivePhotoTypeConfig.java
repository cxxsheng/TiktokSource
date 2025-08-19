package com.ss.android.ugc.aweme.closefriends.storyfusion.item;

import X.C21629519e6;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.holder.StoryMomentLivePhotoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryMomentLivePhotoTypeConfig extends StoryMomentTypeConfig {
    public static StoryMomentLivePhotoTypeConfig LJJIIJ() {
        return new StoryMomentLivePhotoTypeConfig();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.StoryMomentTypeConfig, com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new StoryMomentLivePhotoViewHolder(it);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.StoryMomentTypeConfig, com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (super.LJII(typeParams, aweme)) {
            if (C21629519e6.LJJLIIIJILLIZJL(aweme) || C21629519e6.LJIJJ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
