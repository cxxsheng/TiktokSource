package com.ss.android.ugc.aweme.profile.tab;

import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;

/* loaded from: classes6.dex */
public final class ProfilePostTabDetailMobExtensions extends DetailFeedMobExtension<ProfileDetailParam> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void provideViewHolderParams(X.C03B7 r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r8) {
        /*
            r5 = this;
            java.lang.String r0 = "trackParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam r0 = (com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam) r0
            java.util.List r1 = r0.getUnReadAids()
            r4 = 0
            r3 = 1
            if (r1 == 0) goto L8c
            if (r7 == 0) goto L8a
            java.lang.String r0 = r7.getAid()
        L1e:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r3) goto L8c
            r0 = 1
        L25:
            java.lang.String r2 = "is_unread"
            if (r0 == 0) goto L82
            java.lang.String r1 = "1"
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r2, r1, r0)
        L30:
            if (r7 == 0) goto L3a
            int r0 = r7.getFollowStatus()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L3a:
            int r0 = X.C2245708kG.LIZ(r4)
            java.lang.String r2 = "relation_tag"
            java.lang.String r1 = java.lang.String.valueOf(r0)
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r2, r1, r0)
            if (r7 == 0) goto L8e
            boolean r0 = r7.isSeriesAweme()
            if (r0 != r3) goto L8e
            com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.INSTANCE
            r0.getClass()
            java.util.HashMap r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.LIZIZ()
            if (r0 == 0) goto L8e
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L64:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r2, r1, r0)
            goto L64
        L82:
            java.lang.String r1 = "0"
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r2, r1, r0)
            goto L30
        L8a:
            r0 = r4
            goto L1e
        L8c:
            r0 = 0
            goto L25
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.ProfilePostTabDetailMobExtensions.provideViewHolderParams(X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
