package com.ss.android.ugc.aweme.bizmodule.guide.recommend.track;

import X.C032S;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAiTrackExtension extends C032S {
    public static volatile FeedAiTrackExtension LIZ;

    public static FeedAiTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (FeedAiTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedAiTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r7, X.C03B7 r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.String r10, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r11) {
        /*
            r6 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "feedViewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabGuideDisableOldExperiment.LIZ()
            if (r0 == 0) goto L1b
            return
        L1b:
            boolean r0 = X.C20191113sg.LJ(r9)
            if (r0 != 0) goto L22
            return
        L22:
            boolean r0 = r9.isLifeItem
            if (r0 != 0) goto L27
            return
        L27:
            java.util.List<com.ss.ugc.aweme.JumpTabInfoStruct> r0 = r9.jumpTabInfoList
            r4 = 0
            if (r0 == 0) goto L75
            java.util.Iterator r2 = r0.iterator()
        L30:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r5 = r2.next()
            r0 = r5
            com.ss.ugc.aweme.JumpTabInfoStruct r0 = (com.ss.ugc.aweme.JumpTabInfoStruct) r0
            java.lang.String r1 = r0.id
            java.lang.String r0 = "homepage_groupon"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L30
        L47:
            com.ss.ugc.aweme.JumpTabInfoStruct r5 = (com.ss.ugc.aweme.JumpTabInfoStruct) r5
        L49:
            java.util.List<com.ss.ugc.aweme.JumpTabInfoStruct> r0 = r9.jumpTabInfoList
            if (r0 == 0) goto L71
            java.util.Iterator r2 = r0.iterator()
        L51:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r3 = r2.next()
            r0 = r3
            com.ss.ugc.aweme.JumpTabInfoStruct r0 = (com.ss.ugc.aweme.JumpTabInfoStruct) r0
            java.lang.String r1 = r0.id
            java.lang.String r0 = "homepage_nearby"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L51
        L68:
            com.ss.ugc.aweme.JumpTabInfoStruct r3 = (com.ss.ugc.aweme.JumpTabInfoStruct) r3
        L6a:
            if (r5 != 0) goto L77
            if (r3 != 0) goto L7d
            return
        L6f:
            r3 = r4
            goto L68
        L71:
            r3 = r4
            goto L6a
        L73:
            r5 = r4
            goto L47
        L75:
            r5 = r4
            goto L49
        L77:
            java.lang.String r2 = r5.clientExtra
            if (r2 != 0) goto L80
            if (r3 == 0) goto L7f
        L7d:
            java.lang.String r4 = r3.clientExtra
        L7f:
            r2 = r4
        L80:
            com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel r0 = r9.getExtraInfoModel()
            if (r0 == 0) goto L8d
            java.lang.String r1 = "life_jump_tab_info"
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r8, r1, r2, r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.guide.recommend.track.FeedAiTrackExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
