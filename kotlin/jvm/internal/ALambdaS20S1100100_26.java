package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.feed.search_article.api.ArticleDetailResponse;
import com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter;
import com.ss.android.ugc.aweme.feed.search_article.tracker.ArticleFeedLoadDurationEvent;
import com.ss.android.ugc.aweme.feed.search_article.tracker.ArticleFeedLoadStatusEvent;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS20S1100100_26 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1100100_26 aLambdaS20S1100100_26, Object obj) {
        String aid;
        String authorUid;
        Object obj2;
        Map track = (Map) obj;
        Intrinsics.checkNotNullParameter(track, "$this$track");
        String eventType = ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        track.put("enter_from", eventType);
        String str2 = ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).n;
        if (str2 == null) {
            str2 = "";
        }
        track.put("process_id", str2);
        Aweme aweme = ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        track.put("group_id", aid);
        Aweme aweme2 = ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        track.put("author_id", authorUid);
        boolean zAreEqual = Intrinsics.areEqual(((DetailPagePanelParams) aLambdaS20S1100100_26.l1).p, Boolean.TRUE);
        String str3 = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        track.put("is_fold", obj2);
        track.put("title_status", aLambdaS20S1100100_26.s0);
        Aweme aweme3 = ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).getAweme();
        if (aweme3 == null || !aweme3.isAd()) {
            str3 = "0";
        }
        track.put("if_ad", str3);
        track.put("click_method", ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).d);
        String str4 = ((DetailPagePanelParams) aLambdaS20S1100100_26.l1).o;
        if (str4 != null) {
            str = str4;
        }
        track.put("function_name", str);
        track.put("duration", String.valueOf(aLambdaS20S1100100_26.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1100100_26 aLambdaS20S1100100_26, Object obj) {
        ArticleDetailResponse articleDetailResponse = (ArticleDetailResponse) obj;
        ArticleFeedLoadDurationEvent articleFeedLoadDurationEvent = new ArticleFeedLoadDurationEvent();
        articleFeedLoadDurationEvent.LJIJJ = aLambdaS20S1100100_26.s0;
        articleFeedLoadDurationEvent.LIZJ = ((FeedLongArticleLynxPresenter) aLambdaS20S1100100_26.l1).videoItemParams.getEventType();
        articleFeedLoadDurationEvent.LJIJJLI = System.currentTimeMillis() - aLambdaS20S1100100_26.j2;
        articleFeedLoadDurationEvent.post();
        Aweme aweme = articleDetailResponse.getAweme();
        String str = null;
        if (aweme != null && articleDetailResponse.status_code == 0) {
            ArticleFeedLoadStatusEvent articleFeedLoadStatusEvent = new ArticleFeedLoadStatusEvent();
            articleFeedLoadStatusEvent.LJIJJ = aLambdaS20S1100100_26.s0;
            articleFeedLoadStatusEvent.LIZJ = ((FeedLongArticleLynxPresenter) aLambdaS20S1100100_26.l1).videoItemParams.getEventType();
            articleFeedLoadStatusEvent.LJIJJLI = true;
            articleFeedLoadStatusEvent.post();
            if (!Intrinsics.areEqual(aweme.getAid(), ((FeedLongArticleLynxPresenter) aLambdaS20S1100100_26.l1).videoItemParams.getAweme().getAid())) {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/aweme/v1/aweme/detail/ request failed: aweme_id is not equal, new_aweme_id: ");
                sb.append(aweme.getAid());
                sb.append(", old_aweme_id: ");
                sb.append(((FeedLongArticleLynxPresenter) aLambdaS20S1100100_26.l1).videoItemParams.getAweme().getAid());
                feedCommonLogger.e("LongArticleLynx", StringBuilderCache.release(sb), null);
            } else {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null) {
                    iAwemeServiceLJIJI.LLIIIZ(aweme);
                }
                ((FeedLongArticleLynxPresenter) aLambdaS20S1100100_26.l1).j.setValue(aweme);
            }
        } else {
            FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("/aweme/v1/aweme/detail/ request failed: aweme is null, status_code: ");
            sb2.append(articleDetailResponse.status_code);
            sb2.append(", status_msg: ");
            sb2.append(articleDetailResponse.status_msg);
            feedCommonLogger2.e("LongArticleLynx", StringBuilderCache.release(sb2), null);
            ArticleFeedLoadStatusEvent articleFeedLoadStatusEvent2 = new ArticleFeedLoadStatusEvent();
            articleFeedLoadStatusEvent2.LJIJJ = aLambdaS20S1100100_26.s0;
            articleFeedLoadStatusEvent2.LIZJ = ((FeedLongArticleLynxPresenter) aLambdaS20S1100100_26.l1).videoItemParams.getEventType();
            articleFeedLoadStatusEvent2.LJIJJLI = false;
            articleFeedLoadStatusEvent2.LJIL = String.valueOf(articleDetailResponse.status_code);
            String str2 = articleDetailResponse.status_msg;
            if (str2 == null) {
                FilterDetail filterDetailLJJLIIIJLJLI = articleDetailResponse.LJJLIIIJLJLI();
                if (filterDetailLJJLIIIJLJLI != null) {
                    str = filterDetailLJJLIIIJLJLI.filterReason;
                }
            } else {
                str = str2;
            }
            articleFeedLoadStatusEvent2.LJJ = str;
            articleFeedLoadStatusEvent2.post();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1100100_26(String str, FeedLongArticleLynxPresenter feedLongArticleLynxPresenter, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = feedLongArticleLynxPresenter;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1100100_26(DetailPagePanelParams detailPagePanelParams, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = detailPagePanelParams;
        this.s0 = str;
        this.j2 = j;
    }
}
