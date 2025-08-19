package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.C21629419e5;
import X.C2401111IsM;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.DefaultProductCardViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.RecommendStickerCardViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.RecommendUserCardViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedVoipPreviewConfig;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedShareFullFeedPagerAdapter extends ForwardSupportedFullFeedPagerAdapter {
    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS391S0000000_33.get$arr$(143));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<FeedTypeConfig> LJJJ() {
        List<FeedTypeConfig> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(RecommendUserCardViewHolderTypeConfig.LJFF, LJJJLL(), DefaultProductCardViewHolderTypeConfig.LJFF, RecommendStickerCardViewHolderTypeConfig.LJFF, FeedShareHorizonPhotosViewHolderTypeConfig.LJI, FeedShareHorizonSlidesViewHolderTypeConfig.LJFF, FeedShareStoryViewHolderTypeConfig.LJI);
        listMutableListOf.addAll(LJJJJIZL());
        LiveFeedVoipPreviewConfig liveFeedVoipPreviewConfig = null;
        if (LiveOuterService.LLLLLLIL().LJJJJI() != null) {
            liveFeedVoipPreviewConfig = LiveFeedVoipPreviewConfig.LJFF;
        }
        if ((liveFeedVoipPreviewConfig instanceof FeedTypeConfig) && liveFeedVoipPreviewConfig != null) {
            listMutableListOf.add(liveFeedVoipPreviewConfig);
        }
        List<Object> listLJJZZIII = C2401111IsM.LIZIZ.LJJZZIII(this.o.LIZIZ());
        if (true ^ listLJJZZIII.isEmpty()) {
            for (Object obj : listLJJZZIII) {
                if ((obj instanceof FeedTypeConfig) && obj != null) {
                    listMutableListOf.add(obj);
                }
            }
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new FeedShareReversionVideoViewHolder(params);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter, com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r7) {
        /*
            r6 = this;
            super.setData(r7)
            boolean r0 = X.C148D.LIZ()
            if (r0 == 0) goto L5d
            if (r7 == 0) goto L56
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.Iterator r4 = r7.iterator()
        L14:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r3 = r4.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aid:"
            r2.append(r0)
            r1 = 0
            if (r3 == 0) goto L4e
            java.lang.String r0 = r3.getAid()
        L30:
            r2.append(r0)
            java.lang.String r0 = ", desc:"
            r2.append(r0)
            if (r3 == 0) goto L3e
            java.lang.String r1 = r3.getDesc()
        L3e:
            r2.append(r1)
            r0 = 10
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r5.append(r0)
            goto L14
        L4e:
            r0 = r1
            goto L30
        L50:
            java.lang.String r1 = r5.toString()
            if (r1 != 0) goto L58
        L56:
            java.lang.String r1 = ""
        L58:
            java.lang.String r0 = "MsgLogger"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFullFeedPagerAdapter.setData(java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareFullFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
    }
}
