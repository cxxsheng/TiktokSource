package com.ss.android.ugc.aweme.feed.adapter;

import X.InterfaceC1652670t02;
import X.InterfaceC1652680t03;
import X.InterfaceC1652900t0P;
import X.InterfaceC1653480t1L;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView;
import com.ss.android.ugc.aweme.bigcard.viewholder.FeedCardPagerHolder;
import com.ss.android.ugc.aweme.familiar.sticker.vh.FeedStickerCardViewHolder;
import com.ss.android.ugc.aweme.feed.formatlvideo.FormatFeedVideoViewHolder;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardSingleUserPagerView;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.view.MentionFeedEmptyViewHolder;

/* loaded from: classes12.dex */
public interface IFeedAdapterService {
    View LIZ(LayoutInflater layoutInflater, ViewGroup viewGroup);

    FeedRecommendSingleUserPagerView LIZIZ(Context context, String str);

    FormatFeedVideoViewHolder LIZJ(VideoViewHolderProducerParams videoViewHolderProducerParams);

    FeedStoryHorizontalListPlayerView LIZLLL(ViewGroup viewGroup, VideoViewHolderProducerParams videoViewHolderProducerParams, VideoViewHolder videoViewHolder);

    FeedIMGreetCardSingleUserPagerView LJ(Context context, String str);

    FeedCardPagerHolder LJFF(VideoViewHolderProducerParams videoViewHolderProducerParams);

    FeedCardPagerHolder LJI(VideoViewHolderProducerParams videoViewHolderProducerParams);

    FeedCardPagerHolder LJII(VideoViewHolderProducerParams videoViewHolderProducerParams);

    View LJIIIIZZ(LayoutInflater layoutInflater, ViewGroup viewGroup);

    FeedStickerCardViewHolder LJIIIZ(VideoViewHolderProducerParams videoViewHolderProducerParams);

    MusicViewHolder LJIIJ(VideoViewHolderProducerParams videoViewHolderProducerParams);

    InterfaceC1652680t03 LJIIJJI(VideoViewHolderProducerParams videoViewHolderProducerParams, InterfaceC1653480t1L interfaceC1653480t1L, boolean z);

    InterfaceC1652670t02 LJIIL(VideoViewHolderProducerParams videoViewHolderProducerParams, InterfaceC1652900t0P interfaceC1652900t0P);

    MentionFeedEmptyViewHolder LJIILIIL(View view);

    IFeedViewHolder getHorizonFamiliarViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams);

    IFeedViewHolder getHorizonPhotosViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams);
}
