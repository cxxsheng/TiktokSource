package com.ss.android.ugc.aweme.feed.recommenduser.util;

import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecUserCardMobExtension extends DetailFeedMobExtension<RecUserCardFeedParam> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1068800doJ.LIZ(trackParams, "relation_tag", ((RecUserCardFeedParam) getFeedParam()).getRelationTag(), InterfaceC1992507kW.LIZ);
    }
}
