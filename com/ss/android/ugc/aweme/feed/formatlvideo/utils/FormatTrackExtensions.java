package com.ss.android.ugc.aweme.feed.formatlvideo.utils;

import X.C787702vg;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;

/* loaded from: classes28.dex */
public final class FormatTrackExtensions implements TrackNodeExtension {
    public static volatile FormatTrackExtensions a;

    public static FormatTrackExtensions LJJIIJ() {
        if (a == null) {
            synchronized (FormatTrackExtensions.class) {
                if (a == null) {
                    a = new FormatTrackExtensions();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C03B7 r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r8) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r2 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.getAweme()
            if (r4 == 0) goto Lad
            boolean r0 = r4.isCopyRightLongVideo()
            if (r0 == 0) goto Lad
            java.lang.String r3 = "play_mode"
            java.lang.String r1 = "auto"
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r3, r1, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.getVideoItemParams()
            if (r0 == 0) goto Lb1
            int r0 = r0.getPageType()
        L2e:
            X.0Ycn r1 = X.C1972707hK.LIZ
            java.lang.String r0 = X.C16EO.LJJIIZ(r0, r4)
            java.lang.String r3 = r1.LIZIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r3)
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.LogPbBean r1 = new com.ss.android.ugc.aweme.feed.model.LogPbBean
            r1.<init>()
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r4.logPb
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.getImprId()
            if (r0 != 0) goto L51
        L4d:
            java.lang.String r0 = r4.getRequestId()
        L51:
            r1.setImprId(r0)
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r1)
        L58:
            java.lang.String r1 = "log_pb"
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r1, r3, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.getVideoItemParams()
            r4 = 0
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.param.FeedParam r3 = r0.LJJ()
            if (r3 == 0) goto Laf
            java.lang.String r1 = r3.getFrom()
        L70:
            java.lang.String r0 = "from_profile_self"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L86
            if (r3 == 0) goto L7e
            java.lang.String r4 = r3.getFrom()
        L7e:
            java.lang.String r0 = "from_profile_other"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto Lad
        L86:
            int r1 = r3.getVideoType()
            r0 = 2
            if (r1 == r0) goto L9b
            int r1 = r3.getVideoType()
            r0 = 16
            if (r1 == r0) goto L9b
            int r0 = r3.getVideoType()
            if (r0 != 0) goto Lad
        L9b:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r3.extra
            java.lang.String r1 = "second_tab_name"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto La8
            r2 = r0
        La8:
            X.039t r0 = X.InterfaceC1992507kW.LIZ
            X.C1068800doJ.LIZ(r6, r1, r2, r0)
        Lad:
            return
        Lae:
            r3 = r4
        Laf:
            r1 = r4
            goto L70
        Lb1:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatTrackExtensions.LJIILL(X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
