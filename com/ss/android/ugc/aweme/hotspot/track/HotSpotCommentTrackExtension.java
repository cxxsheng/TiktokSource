package com.ss.android.ugc.aweme.hotspot.track;

import X.AbstractC1056020dTh;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSpotCommentTrackExtension extends AbstractC1056020dTh {
    public static volatile HotSpotCommentTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("cancel_like_comment", "like_comment", "post_comment", "cancel_like_comment");

    public static HotSpotCommentTrackExtension LIZLLL() {
        if (LIZIZ == null) {
            synchronized (HotSpotCommentTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HotSpotCommentTrackExtension();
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    @Override // X.AbstractC1056020dTh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r7, X.C03B7 r8, X.C03AH r9) {
        /*
            r6 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "contextGetter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = r7.hashCode()
            r0 = -1642623552(0xffffffff9e178dc0, float:-8.023187E-21)
            java.lang.String r4 = "cancel_like_comment"
            java.lang.String r5 = "like_comment"
            if (r1 == r0) goto L83
            r0 = -1348026953(0xffffffffafa6bdb7, float:-3.0330025E-10)
            if (r1 == r0) goto L6a
            r0 = -671559844(0xffffffffd7f8cf5c, float:-5.47138971E14)
            if (r1 != r0) goto L5f
            boolean r0 = r7.equals(r4)
            if (r0 == 0) goto L5f
            java.lang.Class<X.0dRi> r0 = X.C1054790dRi.class
            com.bytedance.ies.ugc.aweme.track.chain.ITrackContext r0 = r9.get(r0)
            X.0dRi r0 = (X.C1054790dRi) r0
            if (r0 == 0) goto L5f
            X.0dRT r0 = r0.LIZ
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.LIZIZ
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
        L42:
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.profile.model.HotListStruct r0 = r0.getHotListStruct()
            if (r0 == 0) goto L5f
            java.util.HashMap r0 = r0.getExtra()
            if (r0 == 0) goto L5f
            X.C03B7.LJ(r8, r0)
            java.lang.String r3 = "hotspot_params"
            java.lang.String r2 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            r1 = 0
            java.lang.String r0 = "default"
            r8.LIZJ(r2, r3, r1, r0)
        L5f:
            java.lang.Class<X.0dTi> r0 = X.C1056030dTi.class
            com.bytedance.ies.ugc.aweme.track.chain.ITrackContext r1 = r9.get(r0)
            X.0dTi r1 = (X.C1056030dTi) r1
            if (r1 != 0) goto L9e
            return
        L6a:
            boolean r0 = r7.equals(r5)
            if (r0 == 0) goto L5f
            java.lang.Class<X.0dRd> r0 = X.C1054740dRd.class
            com.bytedance.ies.ugc.aweme.track.chain.ITrackContext r0 = r9.get(r0)
            X.0dRd r0 = (X.C1054740dRd) r0
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.LIZ
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            goto L42
        L83:
            java.lang.String r0 = "post_comment"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L5f
            java.lang.Class<X.0dR5> r0 = X.C1054400dR5.class
            com.bytedance.ies.ugc.aweme.track.chain.ITrackContext r0 = r9.get(r0)
            X.0dR5 r0 = (X.C1054400dR5) r0
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.comment.param.PublishMobParam r0 = r0.LIZ
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZIZ()
            goto L42
        L9e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r0 != 0) goto Laa
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r0 == 0) goto Le6
        Laa:
            java.lang.String r1 = r1.LIZ
            java.lang.String r0 = "trending_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le6
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r1 = r0.getCurrentActivity()
            if (r1 == 0) goto Le6
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity
            if (r0 == 0) goto Le6
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel> r0 = com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel r0 = (com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel) r0
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r0.bl1()
            java.util.Map r1 = r0.getMobLogMap()
            java.lang.String r0 = "search_params"
            java.lang.Object r3 = r1.get(r0)
            if (r3 == 0) goto Le6
            java.lang.String r2 = "search_params"
            r1 = 0
            java.lang.String r0 = "default"
            r8.LIZJ(r3, r2, r1, r0)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.track.HotSpotCommentTrackExtension.LIZJ(java.lang.String, X.03B7, X.03AH):void");
    }
}
