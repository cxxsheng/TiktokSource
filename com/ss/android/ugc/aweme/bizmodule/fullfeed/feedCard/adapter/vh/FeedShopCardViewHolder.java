package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh;

import X.C0M4G;
import X.C1232430i4E;
import X.C21626919dg;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopCardViewHolder extends NearbyCommonCardViewHolder {
    public final FragmentActivity q;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 130;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 32;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePageResume() {
        FragmentActivity fragmentActivity = this.q;
        if (fragmentActivity != null) {
            C21626919dg c21626919dgLIZ = C0M4G.LIZ(fragmentActivity);
            Aweme aweme = this.o.b;
            c21626919dgLIZ.i = aweme;
            EventBusWrapper.post(new C1232430i4E(aweme));
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyCommonCardViewHolder, X.InterfaceC1114450ezw
    public final String getMusicURL() {
        FeedShopCardStruct feedShopCardStruct;
        UrlModel music;
        List<String> urlList;
        String str;
        Aweme aweme = this.o.b;
        if (aweme != null && (feedShopCardStruct = aweme.getFeedShopCardStruct()) != null && (music = feedShopCardStruct.getMusic()) != null && (urlList = music.getUrlList()) != null && (!urlList.isEmpty()) && (str = urlList.get(0)) != null) {
            return str;
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShopCardViewHolder(VideoViewHolderProducerParams viewHolderParams) {
        super(viewHolderParams);
        Intrinsics.checkNotNullParameter(viewHolderParams, "viewHolderParams");
        this.q = this.o.a.getActivity();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyCommonCardViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
    }
}
