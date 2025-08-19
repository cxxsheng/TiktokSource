package com.ss.android.ugc.aweme.header;

import X.C1697090u9g;
import X.C20848316bO;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SeriesCommentTopBar;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PlayletBarTopCommentHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int l = 0;
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d04aa;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.PLAYLET_RECOMMEND;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final Map<String, String> LIZ() {
        return C1697090u9g.LJII(LJII(), "comment_header_area_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("business_type", "playlet")), LIZLLL(), CollectionsKt__CollectionsJVMKt.listOf("from_group_id"), Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        int i;
        String str;
        SeriesStructV2 seriesStructV2;
        SeriesCommentTopBar seriesCommentTopBar;
        SeriesStructV2 seriesStructV22;
        SeriesCommentTopBar seriesCommentTopBar2;
        if (LIZLLL() == null) {
            return;
        }
        if (C20848316bO.LIZ(LIZLLL(), LJII())) {
            i = 0;
        } else {
            i = 8;
        }
        LJIJJ(i);
        TextView textView = (TextView) this.j.getValue();
        Aweme awemeLIZLLL = LIZLLL();
        String str2 = null;
        if (awemeLIZLLL != null && (seriesStructV22 = awemeLIZLLL.seriesInfo) != null && (seriesCommentTopBar2 = seriesStructV22.seriesCommentTopBar) != null) {
            str = seriesCommentTopBar2.preTitle;
        } else {
            str = null;
        }
        textView.setText(str);
        TextView textView2 = (TextView) this.k.getValue();
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 != null && (seriesStructV2 = awemeLIZLLL2.seriesInfo) != null && (seriesCommentTopBar = seriesStructV2.seriesCommentTopBar) != null) {
            str2 = seriesCommentTopBar.subTitle;
        }
        textView2.setText(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            r5 = 0
            if (r0 == 0) goto L1a
            com.ss.ugc.aweme.SeriesStructV2 r0 = r0.seriesInfo
            if (r0 == 0) goto L1a
            com.ss.ugc.aweme.SeriesCommentTopBar r0 = r0.seriesCommentTopBar
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.schema
        L16:
            r6 = 0
            if (r0 != 0) goto L1c
            return r6
        L1a:
            r0 = r5
            goto L16
        L1c:
            android.content.Context r1 = r7.a
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L92
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L92
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            java.lang.Object r4 = r0.tryGetCurVideoItemParams(r1)
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r4 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r4
        L34:
            com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService r3 = com.ss.android.ugc.aweme.playlet.service.PlayletHelperService.LJJJI()
            if (r4 == 0) goto L8f
            androidx.fragment.app.Fragment r2 = r4.fragment
            java.lang.String r1 = r4.getEventType()
        L40:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r4 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.param.FeedParam r5 = r4.LJJ()
        L4a:
            java.lang.String r1 = r3.LJI(r2, r1, r0, r5)
            android.content.Context r0 = r7.a
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)
            r0.open()
            java.lang.String r5 = r7.LJII()
            java.lang.String r0 = "from_group_id"
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.String r1 = "business_type"
            java.lang.String r0 = "playlet"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r7.LIZLLL()
            java.lang.String r0 = "skipList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto L8e
            java.lang.Class<com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService> r0 = com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService r0 = (com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService) r0
            if (r0 == 0) goto L8e
            r0.LJ(r5, r4, r3, r2)
        L8e:
            return r6
        L8f:
            r2 = r5
            r1 = r5
            goto L40
        L92:
            r4 = r5
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.PlayletBarTopCommentHeaderView.LJIILL(android.view.View):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletBarTopCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 247));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 246));
    }
}
