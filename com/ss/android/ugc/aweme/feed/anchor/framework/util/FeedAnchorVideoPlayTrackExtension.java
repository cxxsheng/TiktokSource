package com.ss.android.ugc.aweme.feed.anchor.framework.util;

import X.C032S;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAnchorVideoPlayTrackExtension extends C032S {
    public static volatile FeedAnchorVideoPlayTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time"});

    public static FeedAnchorVideoPlayTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (FeedAnchorVideoPlayTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAnchorVideoPlayTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r6, X.C03B7 r7, com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r10) {
        /*
            r5 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "feedViewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.ugc.aweme.CommonAnchorStruct r1 = r8.commonAnchor
            r4 = 0
            if (r1 == 0) goto L4a
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r1.basicInfo
            if (r0 == 0) goto L4a
            java.lang.String r3 = r0.id
        L1f:
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r1.basicInfo
            if (r0 == 0) goto L2d
            int r0 = r0.type
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = r0.toString()
        L2d:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L3b
            java.lang.String r2 = "anchor_type_real"
            r1 = 0
            java.lang.String r0 = "default"
            r7.LIZJ(r4, r2, r1, r0)
        L3b:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L49
            java.lang.String r2 = "anchor_id_real"
            r1 = 0
            java.lang.String r0 = "default"
            r7.LIZJ(r3, r2, r1, r0)
        L49:
            return
        L4a:
            r3 = r4
            if (r1 == 0) goto L2d
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.util.FeedAnchorVideoPlayTrackExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
