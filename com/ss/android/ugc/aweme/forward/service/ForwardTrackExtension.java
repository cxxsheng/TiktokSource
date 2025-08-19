package com.ss.android.ugc.aweme.forward.service;

import X.C032S;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ForwardTrackExtension extends C032S {
    public static volatile ForwardTrackExtension LIZIZ;
    public final String[] LIZ = {"video_play", "video_play_finish", "like", "post_comment"};

    public static ForwardTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (ForwardTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ForwardTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return ArraysKt___ArraysKt.contains(this.LIZ, eventName);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2 A[PHI: r1
      0x00b2: PHI (r1v1 boolean) = (r1v0 boolean), (r1v14 boolean) binds: [B:37:0x00ae, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4 A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:41:0x00b8, B:43:0x00c4), top: B:48:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r8, X.C03B7 r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r12) {
        /*
            r7 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "feedViewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r12.getVideoItemParams()
            r4 = 0
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.feed.param.FeedParam r3 = r0.LJJ()
        L1f:
            r2 = 1
            if (r3 == 0) goto Lad
            boolean r0 = r3.isFromForwardSticker()
            if (r0 != r2) goto Lad
            r1 = 1
        L29:
            boolean r0 = r3.isShareText()
            if (r0 != r2) goto Lb2
            r6 = 1
        L30:
            if (r1 == 0) goto L44
            java.lang.String r0 = "video_play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L44
            java.lang.String r3 = "enter_method"
            java.lang.String r2 = "share_to_diary"
            r1 = 1
            java.lang.String r0 = "default"
            r9.LIZJ(r2, r3, r1, r0)
        L44:
            com.ss.ugc.aweme.SharePostInfo r5 = r10.sharePostInfo
            if (r5 == 0) goto L68
            java.lang.String r2 = "share_to_story_type"
            java.lang.String r1 = r5.shareType
            r3 = 0
            java.lang.String r0 = "default"
            r9.LIZJ(r1, r2, r3, r0)
            java.lang.String r2 = "is_open_platform"
            int r0 = r5.isOpenPlatform
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "default"
            r9.LIZJ(r1, r2, r3, r0)
            java.lang.String r2 = "open_platform_key"
            java.lang.String r1 = r5.openPlatformKey
            java.lang.String r0 = "default"
            r9.LIZJ(r1, r2, r3, r0)
        L68:
            java.lang.String r5 = "is_share_text"
            com.ss.ugc.aweme.SharePostInfo r0 = r10.sharePostInfo
            if (r0 == 0) goto L70
            java.lang.String r4 = r0.shareText
        L70:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r2 = "0"
            java.lang.String r4 = "1"
            if (r0 == 0) goto L8a
            if (r6 != 0) goto L8a
            com.ss.ugc.aweme.SharePostInfo r0 = r10.sharePostInfo
            if (r0 == 0) goto Lab
            java.lang.String r0 = r10.getDesc()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lab
        L8a:
            r1 = r4
        L8b:
            r3 = 0
            java.lang.String r0 = "default"
            r9.LIZJ(r1, r5, r3, r0)
            java.lang.String r1 = "is_from_share"
            com.ss.ugc.aweme.SharePostInfo r0 = r10.sharePostInfo
            if (r0 == 0) goto L98
            r2 = r4
        L98:
            java.lang.String r0 = "default"
            r9.LIZJ(r2, r1, r3, r0)
            java.lang.String r2 = "is_new_share"
            int r0 = r10.isNewShare
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "default"
            r9.LIZJ(r1, r2, r3, r0)
            goto Lb8
        Lab:
            r1 = r2
            goto L8b
        Lad:
            r1 = 0
            if (r3 == 0) goto Lb2
            goto L29
        Lb2:
            r6 = 0
            goto L30
        Lb5:
            r3 = r4
            goto L1f
        Lb8:
            X.0eSH r0 = X.C1093580eSH.LIZIZ     // Catch: java.lang.Throwable -> Lce
            X.0tYD r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lce
            boolean r0 = r0.LJIIIIZZ(r10, r11)     // Catch: java.lang.Throwable -> Lce
            if (r0 == 0) goto Ldb
            java.lang.String r2 = "is_share_use_lynx"
            java.lang.String r1 = "1"
            java.lang.String r0 = "default"
            r9.LIZJ(r1, r2, r3, r0)     // Catch: java.lang.Throwable -> Lce
            return
        Lce:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.for1.se.for35"
            java.lang.String r0 = "apfeep"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.service.ForwardTrackExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
