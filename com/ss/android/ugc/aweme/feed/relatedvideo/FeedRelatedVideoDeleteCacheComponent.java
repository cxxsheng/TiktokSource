package com.ss.android.ugc.aweme.feed.relatedvideo;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedRelatedVideoDeleteCacheComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedRelatedVideoDeleteCacheComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x0023, B:15:0x0031, B:18:0x0037, B:20:0x003d, B:22:0x0048, B:24:0x004e, B:17:0x0035), top: B:48:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x0023, B:15:0x0031, B:18:0x0037, B:20:0x003d, B:22:0x0048, B:24:0x004e, B:17:0x0035), top: B:48:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x0023, B:15:0x0031, B:18:0x0037, B:20:0x003d, B:22:0x0048, B:24:0x004e, B:17:0x0035), top: B:48:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[Catch: Exception -> 0x00b4, TryCatch #1 {Exception -> 0x00b4, blocks: (B:27:0x0061, B:29:0x007a, B:31:0x0086, B:34:0x008d, B:36:0x0091, B:37:0x0093, B:39:0x0099, B:41:0x00a4, B:43:0x00aa), top: B:50:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091 A[Catch: Exception -> 0x00b4, TryCatch #1 {Exception -> 0x00b4, blocks: (B:27:0x0061, B:29:0x007a, B:31:0x0086, B:34:0x008d, B:36:0x0091, B:37:0x0093, B:39:0x0099, B:41:0x00a4, B:43:0x00aa), top: B:50:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099 A[Catch: Exception -> 0x00b4, TryCatch #1 {Exception -> 0x00b4, blocks: (B:27:0x0061, B:29:0x007a, B:31:0x0086, B:34:0x008d, B:36:0x0091, B:37:0x0093, B:39:0x0099, B:41:0x00a4, B:43:0x00aa), top: B:50:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4 A[Catch: Exception -> 0x00b4, TryCatch #1 {Exception -> 0x00b4, blocks: (B:27:0x0061, B:29:0x007a, B:31:0x0086, B:34:0x008d, B:36:0x0091, B:37:0x0093, B:39:0x0099, B:41:0x00a4, B:43:0x00aa), top: B:50:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r9 = this;
            java.lang.String r6 = ""
            java.lang.String r4 = "c.s.a.u.aw.f.rel7.fee132"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Exception"
            r5 = 0
            r8 = 1
            X.0tB6 r0 = r9.a     // Catch: java.lang.Exception -> L58
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()     // Catch: java.lang.Exception -> L58
            int r1 = r0.getCurrentPosition()     // Catch: java.lang.Exception -> L58
            int r1 = r1 - r8
            if (r1 < 0) goto L2a
            X.0tB6 r0 = r9.a     // Catch: java.lang.Exception -> L58
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()     // Catch: java.lang.Exception -> L58
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getItem(r1)     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L2b
            java.lang.String r7 = r0.getAid()     // Catch: java.lang.Exception -> L58
            if (r7 != 0) goto L31
            goto L2b
        L2a:
            r0 = r5
        L2b:
            r7 = r6
            if (r0 == 0) goto L2f
            goto L31
        L2f:
            r1 = r5
            goto L37
        L31:
            com.ss.ugc.aweme.RelatedVideoStruct r0 = r0.relatedVideo     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.awemeId     // Catch: java.lang.Exception -> L58
        L37:
            int r0 = r7.length()     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion     // Catch: java.lang.Exception -> L58
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r0.get()     // Catch: java.lang.Exception -> L58
            r0.LJJIIJ(r7)     // Catch: java.lang.Exception -> L58
        L46:
            if (r1 == 0) goto L61
            int r0 = r1.length()     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion     // Catch: java.lang.Exception -> L58
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r0.get()     // Catch: java.lang.Exception -> L58
            r0.LJJIIJ(r1)     // Catch: java.lang.Exception -> L58
            goto L61
        L58:
            r1 = move-exception
            java.lang.String r0 = "clepre1awca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
            com.bytedance.crash.Ensure.ensureNotReachHere(r1)
        L61:
            X.0tB6 r0 = r9.a     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()     // Catch: java.lang.Exception -> Lb4
            int r0 = r0.getCurrentPosition()     // Catch: java.lang.Exception -> Lb4
            int r1 = r0 + 1
            X.0tB6 r0 = r9.a     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()     // Catch: java.lang.Exception -> Lb4
            int r0 = r0.getItemCount()     // Catch: java.lang.Exception -> Lb4
            int r0 = r0 - r8
            if (r1 > r0) goto L93
            X.0tB6 r0 = r9.a     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getItem(r1)     // Catch: java.lang.Exception -> Lb4
            if (r1 == 0) goto L93
            java.lang.String r0 = r1.getAid()     // Catch: java.lang.Exception -> Lb4
            if (r0 == 0) goto L8d
            r6 = r0
        L8d:
            com.ss.ugc.aweme.RelatedVideoStruct r0 = r1.relatedVideo     // Catch: java.lang.Exception -> Lb4
            if (r0 == 0) goto L93
            java.lang.String r5 = r0.awemeId     // Catch: java.lang.Exception -> Lb4
        L93:
            int r0 = r6.length()     // Catch: java.lang.Exception -> Lb4
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r0.get()     // Catch: java.lang.Exception -> Lb4
            r0.LJJIIJ(r6)     // Catch: java.lang.Exception -> Lb4
        La2:
            if (r5 == 0) goto Lbd
            int r0 = r5.length()     // Catch: java.lang.Exception -> Lb4
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r0.get()     // Catch: java.lang.Exception -> Lb4
            r0.LJJIIJ(r5)     // Catch: java.lang.Exception -> Lb4
            return
        Lb4:
            r1 = move-exception
            java.lang.String r0 = "clenexawca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
            com.bytedance.crash.Ensure.ensureNotReachHere(r1)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.relatedvideo.FeedRelatedVideoDeleteCacheComponent.LJIIIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRelatedVideoDeleteCacheComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
