package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BannerFilter implements IDataFilter {
    public static volatile BannerFilter LIZ;

    public static BannerFilter LIZJ() {
        if (LIZ == null) {
            synchronized (BannerFilter.class) {
                if (LIZ == null) {
                    LIZ = new BannerFilter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("0");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.getAwemeType() == 161) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        if (r2 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0089, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, com.bytedance.common.profilesdk.ProfileManager.VERSION) == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.ugc.aweme.GofeedBizStruct r0 = r8.gofeedBizFields
            r6 = 0
            if (r0 == 0) goto L31
            java.util.List<com.ss.ugc.aweme.MediumVideoBannerStruct> r0 = r0.mediumBannerList
        Lc:
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L8f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8f
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerTypeSkipFilter.LIZIZ
            java.lang.Object r2 = r0.getValue()
            java.util.Set r2 = (java.util.Set) r2
            java.util.Map<java.lang.String, java.lang.String> r1 = r8.mlVideoBannerStruct
            if (r1 == 0) goto L2f
            java.lang.String r0 = "spotKey"
            java.lang.Object r0 = r1.get(r0)
        L28:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r2, r0)
            if (r0 == 0) goto L33
            return r5
        L2f:
            r0 = r6
            goto L28
        L31:
            r0 = r6
            goto Lc
        L33:
            int r2 = com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerValidType.LIZ()
            if (r2 == 0) goto L43
            java.lang.String r1 = "1"
            if (r2 == r3) goto L7f
            r0 = 2
            if (r2 == r0) goto L70
            r0 = 3
            if (r2 == r0) goto L8e
        L43:
            r5 = 1
        L44:
            com.ss.ugc.aweme.GofeedBizStruct r0 = r8.gofeedBizFields
            if (r0 == 0) goto L8e
            java.util.List<com.ss.ugc.aweme.MediumVideoBannerStruct> r0 = r0.mediumBannerList
            if (r0 == 0) goto L8e
            java.util.Iterator r4 = r0.iterator()
        L50:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r4.next()
            com.ss.ugc.aweme.MediumVideoBannerStruct r0 = (com.ss.ugc.aweme.MediumVideoBannerStruct) r0
            java.lang.String r3 = r0.confId
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r8.chanFeedVideo
            if (r0 == 0) goto L6e
            java.lang.String r2 = r0.type
        L64:
            com.ss.android.ugc.aweme.ml.video.channel.mob.business.SingleBannerFilterReason r1 = com.ss.android.ugc.aweme.ml.video.channel.mob.business.SingleBannerFilterReason.UNSUPPORT_CARD_TYPE
            java.lang.String r0 = r8.getRequestId()
            X.C1B48.LIZIZ(r3, r2, r1, r0)
            goto L50
        L6e:
            r2 = r6
            goto L64
        L70:
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r8.chanFeedVideo
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.type
        L76:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r5 == 0) goto L8e
            goto L44
        L7d:
            r0 = r6
            goto L76
        L7f:
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r8.chanFeedVideo
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.type
        L85:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L8e
            goto L43
        L8c:
            r0 = r6
            goto L85
        L8e:
            return r5
        L8f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.filter.BannerFilter.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
