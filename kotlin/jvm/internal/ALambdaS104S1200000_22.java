package kotlin.jvm.internal;

import X.C0C61;
import X.C0ZTR;
import X.C1329580kav;
import android.widget.TextView;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* loaded from: classes16.dex */
public class ALambdaS104S1200000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS104S1200000_22 aLambdaS104S1200000_22, Object obj) {
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl = (GamePromoteCommentAnchorImpl) aLambdaS104S1200000_22.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkGameDownloadAndInstallStatus onError: ");
        sb.append((Throwable) obj);
        String strRelease = StringBuilderCache.release(sb);
        gamePromoteCommentAnchorImpl.getClass();
        GamePromoteCommentAnchorImpl.LJIJ(strRelease);
        Function5 function5 = (Function5) aLambdaS104S1200000_22.l1;
        String str = aLambdaS104S1200000_22.s0;
        Boolean bool = Boolean.FALSE;
        function5.invoke(str, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS104S1200000_22 aLambdaS104S1200000_22, Object obj) {
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS104S1200000_22.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkGameDownloadAndInstallStatus onError: ");
        sb.append((Throwable) obj);
        gamePromoteFeedAnchorImpl.LJJIIZI(StringBuilderCache.release(sb));
        Function5 function5 = (Function5) aLambdaS104S1200000_22.l1;
        String str = aLambdaS104S1200000_22.s0;
        Boolean bool = Boolean.FALSE;
        function5.invoke(str, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS104S1200000_22 aLambdaS104S1200000_22, Object obj) {
        Pair pair = (Pair) obj;
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl = (GamePromoteCommentAnchorImpl) aLambdaS104S1200000_22.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkGameDownloadAndInstallStatus onSuccess: ");
        sb.append(pair);
        String strRelease = StringBuilderCache.release(sb);
        gamePromoteCommentAnchorImpl.getClass();
        GamePromoteCommentAnchorImpl.LJIJ(strRelease);
        ((Function5) aLambdaS104S1200000_22.l1).invoke(aLambdaS104S1200000_22.s0, pair.getFirst(), ((Triple) pair.getSecond()).getFirst(), ((Triple) pair.getSecond()).getSecond(), ((Triple) pair.getSecond()).getThird());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS104S1200000_22 aLambdaS104S1200000_22, Object obj) {
        Pair pair = (Pair) obj;
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS104S1200000_22.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkGameDownloadAndInstallStatus onSuccess: ");
        sb.append(pair);
        gamePromoteFeedAnchorImpl.LJJIIZI(StringBuilderCache.release(sb));
        ((Function5) aLambdaS104S1200000_22.l1).invoke(aLambdaS104S1200000_22.s0, pair.getFirst(), ((Triple) pair.getSecond()).getFirst(), ((Triple) pair.getSecond()).getSecond(), ((Triple) pair.getSecond()).getThird());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS104S1200000_22 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse r10 = (com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse) r10
            java.util.List r0 = r10.getData()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            r4 = 0
            if (r0 == 0) goto L2d
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.0UXu r0 = (X.C778190UXu) r0
            if (r0 == 0) goto Lf
            long r3 = r0.LIZ()
            r1 = 209(0xd1, double:1.033E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lf
            r7.add(r5)
            goto Lf
        L2d:
            int r0 = r7.size()
            if (r0 <= 0) goto L6d
            java.lang.Object r0 = r7.get(r4)
        L37:
            X.0UXu r0 = (X.C778190UXu) r0
            r7 = 0
            if (r0 == 0) goto Lb6
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb6
            java.lang.String r6 = r9.s0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r0.iterator()
        L4e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r0 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r0
            long r0 = r0.LIZLLL()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L4e
            r5.add(r2)
            goto L4e
        L6d:
            r0 = 0
            goto L37
        L6f:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r5.iterator()
        L7e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r0 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r0
            long r0 = r0.LIZJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L7e
        L96:
            int r0 = r3.size()
            if (r0 <= 0) goto Ld9
            java.lang.Object r0 = r3.get(r4)
        La0:
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r1 = r0.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld6
        Lb6:
            java.lang.Object r0 = r9.l2
            X.0ZTR r0 = (X.C0ZTR) r0
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = r0.i
            if (r0 == 0) goto Lc1
            r0.stop()
        Lc1:
            java.lang.Object r0 = r9.l2
            X.0ZTR r0 = (X.C0ZTR) r0
            X.0Zq9 r1 = r0.k
            if (r1 == 0) goto Lce
            com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState r0 = com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState.END
            r1.LJIL(r0)
        Lce:
            r2 = 4
            java.lang.String r1 = "AvatarPreviewView"
            java.lang.String r0 = "checkLiveAlive: end, send End"
            X.C1EWD.LIZJ(r2, r1, r0)
        Ld6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld9:
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S1200000_22.invoke$4(kotlin.jvm.internal.ALambdaS104S1200000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS104S1200000_22 aLambdaS104S1200000_22, Object obj) {
        String keyword = (String) obj;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        DescWidget descWidget = (DescWidget) aLambdaS104S1200000_22.l2;
        String str = aLambdaS104S1200000_22.s0;
        descWidget.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_search_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("search_position", "introduction"), TuplesKt.to("enter_from", "challenge"), TuplesKt.to("enter_group_id", str), TuplesKt.to("words_content", keyword)), "com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget", "com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget", "mobSearchClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((TextView) aLambdaS104S1200000_22.l1).getContext(), "aweme://search");
        smartRouteBuildRoute.withParam("enter_from", "challenge");
        smartRouteBuildRoute.withParam("keyword", keyword);
        smartRouteBuildRoute.withParam("search_from", "long_press_search");
        smartRouteBuildRoute.withParam("enter_from_second", "introduction");
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        smartRouteBuildRoute.withParam("tab_status", 1);
        smartRouteBuildRoute.withParam("group_id", aLambdaS104S1200000_22.s0);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS104S1200000_22 aLambdaS104S1200000_22, Object obj) {
        String keyword = (String) obj;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1329580kav c1329580kav = (C1329580kav) aLambdaS104S1200000_22.l2;
        String str = aLambdaS104S1200000_22.s0;
        c1329580kav.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_search_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("search_position", "introduction"), TuplesKt.to("enter_from", "challenge"), TuplesKt.to("enter_group_id", str), TuplesKt.to("words_content", keyword)), "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "mobSearchClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((TextView) aLambdaS104S1200000_22.l1).getContext(), "aweme://search");
        smartRouteBuildRoute.withParam("enter_from", "challenge");
        smartRouteBuildRoute.withParam("keyword", keyword);
        smartRouteBuildRoute.withParam("search_from", "long_press_search");
        smartRouteBuildRoute.withParam("enter_from_second", "introduction");
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        smartRouteBuildRoute.withParam("tab_status", 1);
        smartRouteBuildRoute.withParam("group_id", aLambdaS104S1200000_22.s0);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS104S1200000_22 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S1200000_22.invoke$6(kotlin.jvm.internal.ALambdaS104S1200000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1200000_22(DescWidget descWidget, String str, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l2 = descWidget;
        this.s0 = str;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1200000_22(C1329580kav c1329580kav, String str, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1329580kav;
        this.s0 = str;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S1200000_22(GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl, GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl2, Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit> function5, String str) {
        super(1);
        this.$t = str;
        this.l2 = gamePromoteFeedAnchorImpl;
        this.l1 = gamePromoteFeedAnchorImpl2;
        this.s0 = function5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1200000_22(LivePreviewMultiLinkLoader livePreviewMultiLinkLoader, String str, C0C61 c0c61, int i) {
        super(1);
        this.$t = i;
        this.l2 = livePreviewMultiLinkLoader;
        this.s0 = str;
        this.l1 = c0c61;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1200000_22(Room room, C0ZTR c0ztr, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.l2 = c0ztr;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S1200000_22(GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl, GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl2, Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit> function5, String str) {
        super(1);
        this.$t = str;
        this.l2 = gamePromoteCommentAnchorImpl;
        this.l1 = gamePromoteCommentAnchorImpl2;
        this.s0 = function5;
    }
}
