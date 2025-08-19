package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class NearbyLifeServiceCommonCardViewHolder extends NearbyCommonCardViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 24;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyCommonCardViewHolder, X.InterfaceC1114450ezw
    public final String getMusicURL() {
        NearbyLifeCardStruct nearbyLifeCardStruct;
        UrlModel musicUrl;
        List<String> urlList;
        String str;
        Aweme aweme = this.o.b;
        if (aweme != null && (nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct()) != null && (musicUrl = nearbyLifeCardStruct.getMusicUrl()) != null && (urlList = musicUrl.getUrlList()) != null && (!urlList.isEmpty()) && (str = urlList.get(0)) != null) {
            return str;
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLifeServiceCommonCardViewHolder(VideoViewHolderProducerParams vhParams) {
        super(vhParams);
        Intrinsics.checkNotNullParameter(vhParams, "vhParams");
    }
}
