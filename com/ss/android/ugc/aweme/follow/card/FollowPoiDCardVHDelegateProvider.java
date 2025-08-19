package com.ss.android.ugc.aweme.follow.card;

import X.C20137813k5;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FollowPoiDCardVHDelegateProvider implements IPoiDCardVHDelegateProvider {
    public static FollowPoiDCardVHDelegateProvider LIZJ() {
        return new FollowPoiDCardVHDelegateProvider();
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final DCardVHDelegate LIZIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        return new C20137813k5(params, viewHolder, aweme, poiDCardStruct);
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final boolean LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        PoiDcardStruct poiDcardStruct = aweme.poiDcardStruct;
        if (poiDcardStruct != null) {
            str = poiDcardStruct.scene;
        } else {
            str = null;
        }
        return Intrinsics.areEqual("FeedConcern_LifeGoodsSpu", str);
    }
}
