package kotlin.jvm.internal;

import X.C1213670hZy;
import X.C1213690ha0;
import X.C1213760ha7;
import X.C1690690tzM;
import X.C407360FrP;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS6S1300100_26 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1300100_26 aLambdaS6S1300100_26, Object obj) {
        String aid;
        String authorUid;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        VisualSearchBarBtn visualSearchBarBtn = (VisualSearchBarBtn) aLambdaS6S1300100_26.l3;
        Activity activity = visualSearchBarBtn.LIZ;
        Aweme aweme = visualSearchBarBtn.LJIIIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((VisualSearchBarBtn) aLambdaS6S1300100_26.l3).LJIIIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        String strLIZ = C407360FrP.LIZ(((VisualSearchBarBtn) aLambdaS6S1300100_26.l3).LJIIIZ);
        execute.LLLLLJLJLL(activity, new VisualSearchParams("video_detail", aLambdaS6S1300100_26.s0, null, "general_search_icon", null, aid, authorUid, "result", 0, Float.valueOf(-1.0f), null, null, 1, 1, Boolean.FALSE, null, aLambdaS6S1300100_26.s0, (Integer) aLambdaS6S1300100_26.l2, Long.valueOf(aLambdaS6S1300100_26.j4), null, null, strLIZ, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null), (Bitmap) aLambdaS6S1300100_26.l1);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1300100_26 aLambdaS6S1300100_26, Object obj) {
        String aid;
        String authorUid;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        VisualSearchBarBtn visualSearchBarBtn = (VisualSearchBarBtn) aLambdaS6S1300100_26.l3;
        Activity activity = visualSearchBarBtn.LIZ;
        Aweme aweme = visualSearchBarBtn.LJIIIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((VisualSearchBarBtn) aLambdaS6S1300100_26.l3).LJIIIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        String strLIZ = C407360FrP.LIZ(((VisualSearchBarBtn) aLambdaS6S1300100_26.l3).LJIIIZ);
        execute.LLLLLJLJLL(activity, new VisualSearchParams("video_detail", aLambdaS6S1300100_26.s0, null, "general_search_icon", null, aid, authorUid, "result", 0, Float.valueOf(-1.0f), null, null, 1, 1, Boolean.FALSE, null, aLambdaS6S1300100_26.s0, (Integer) aLambdaS6S1300100_26.l2, Long.valueOf(aLambdaS6S1300100_26.j4), null, null, strLIZ, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null), (Bitmap) aLambdaS6S1300100_26.l1);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1300100_26 aLambdaS6S1300100_26, Object obj) {
        String aid;
        String authorUid;
        String aid2;
        String authorUid2;
        String aid3;
        String authorUid3;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C1213670hZy c1213670hZy = (C1213670hZy) aLambdaS6S1300100_26.l2;
        if (c1213670hZy != null && c1213670hZy.LIZLLL) {
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS6S1300100_26.l1;
            Aweme aweme = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF;
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            Aweme aweme2 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF;
            if (aweme2 != null) {
                authorUid3 = aweme2.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            C1213760ha7 c1213760ha7 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ;
            String str = c1213760ha7.LIZLLL;
            String strLIZ = C407360FrP.LIZ(c1213760ha7.LJFF);
            C1213670hZy c1213670hZy2 = (C1213670hZy) aLambdaS6S1300100_26.l2;
            execute.LLLLLJLJLL(fragmentActivity, new VisualSearchParams(str, "screenshot_channel_visual", null, "screenshot_click", null, aid3, authorUid3, "result", 0, Float.valueOf(-1.0f), null, null, 1, 1, Boolean.FALSE, c1213670hZy2.LJFF, "screenshot_click", c1213670hZy2.LJI, Long.valueOf(aLambdaS6S1300100_26.j4), null, null, strLIZ, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null), ((C1213670hZy) aLambdaS6S1300100_26.l2).LJ);
            return null;
        }
        if (execute.LLZILL().isVisualSearchEntranceOptOpen()) {
            FragmentActivity fragmentActivity2 = (FragmentActivity) aLambdaS6S1300100_26.l1;
            Aweme aweme3 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF;
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            Aweme aweme4 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF;
            if (aweme4 != null) {
                authorUid2 = aweme4.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            C1213760ha7 c1213760ha72 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ;
            execute.LLLLLJLJLL(fragmentActivity2, new VisualSearchParams(c1213760ha72.LIZLLL, "screenshot_channel_visual", null, "screenshot_click", null, aid2, authorUid2, "result", 0, Float.valueOf(-1.0f), new ScanHistory("", 0L, aLambdaS6S1300100_26.s0, null, null), null, 1, 1, Boolean.FALSE, null, "screenshot_click", Integer.valueOf((int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()), Long.valueOf(aLambdaS6S1300100_26.j4), null, null, C407360FrP.LIZ(c1213760ha72.LJFF), Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null), null);
            return null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((FragmentActivity) aLambdaS6S1300100_26.l1, "//search/visual");
        Aweme aweme5 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        smartRouteBuildRoute.withParam("group_id", aid);
        Aweme aweme6 = ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF;
        if (aweme6 != null) {
            authorUid = aweme6.getAuthorUid();
        } else {
            authorUid = null;
        }
        smartRouteBuildRoute.withParam("author_id", authorUid);
        smartRouteBuildRoute.withParam("enter_from", ((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LIZLLL);
        smartRouteBuildRoute.withParam("enter_from_second", "screenshot_channel_visual");
        smartRouteBuildRoute.withParam("search_from", "screenshot_click");
        smartRouteBuildRoute.withParam("federation_info", C407360FrP.LIZ(((C1213690ha0) aLambdaS6S1300100_26.l3).LIZ.LJFF));
        smartRouteBuildRoute.withParam("page_type", "result");
        smartRouteBuildRoute.withParam("show_bg", 1);
        smartRouteBuildRoute.withParam("show_selector", 1);
        smartRouteBuildRoute.withParam("support_publish", 0);
        smartRouteBuildRoute.withParam("scan_data", new ScanHistory("", 0L, aLambdaS6S1300100_26.s0, null, null));
        smartRouteBuildRoute.withParam("item_play_time", (int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        smartRouteBuildRoute.withParam("open_search_page", "screenshot_click");
        smartRouteBuildRoute.withParam("click_search_at", aLambdaS6S1300100_26.j4);
        smartRouteBuildRoute.open();
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1300100_26(VisualSearchBarBtn visualSearchBarBtn, String str, Integer num, long j, Bitmap bitmap, int i) {
        super(1);
        this.$t = i;
        this.l3 = visualSearchBarBtn;
        this.s0 = str;
        this.l2 = num;
        this.j4 = j;
        this.l1 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1300100_26(C1213670hZy c1213670hZy, FragmentActivity fragmentActivity, C1213690ha0 c1213690ha0, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1213670hZy;
        this.l1 = fragmentActivity;
        this.l3 = c1213690ha0;
        this.j4 = j;
        this.s0 = str;
    }
}
