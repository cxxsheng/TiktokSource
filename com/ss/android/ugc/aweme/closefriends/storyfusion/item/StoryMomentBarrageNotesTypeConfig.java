package com.ss.android.ugc.aweme.closefriends.storyfusion.item;

import X.C21629519e6;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.holder.StoryMomentNotesViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryMomentBarrageNotesTypeConfig extends StoryMomentBarrageTypeConfig {
    public static StoryMomentBarrageNotesTypeConfig LJJIIJZLJL() {
        return new StoryMomentBarrageNotesTypeConfig();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.StoryMomentBarrageTypeConfig, com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StoryMomentBarrageTypeConfig.LJJIIJ(it);
        return new StoryMomentNotesViewHolder(it);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.StoryMomentBarrageTypeConfig, com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (super.LJII(typeParams, aweme)) {
            if (C21629519e6.LJJLIIIJJI(aweme) || C21629519e6.LJIJJLI(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
