package com.ss.android.ugc.aweme.profile.tab3.core;

import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FireFoxDetailMobExtension extends DetailFeedMobExtension<DetailFeedParam> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        FirefoxProfileDetailParam firefoxProfileDetailParam;
        Map<String, String> mobParam;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        PARAM feedParam = getFeedParam();
        if ((feedParam instanceof FirefoxProfileDetailParam) && (firefoxProfileDetailParam = (FirefoxProfileDetailParam) feedParam) != null && (mobParam = firefoxProfileDetailParam.getMobParam()) != null) {
            for (Map.Entry<String, String> entry : mobParam.entrySet()) {
                C1068800doJ.LIZ(trackParams, entry.getKey(), entry.getValue(), InterfaceC1992507kW.LIZ);
            }
        }
    }
}
