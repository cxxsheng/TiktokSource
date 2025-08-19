package kotlin.jvm.internal;

import X.C1189210gwW;
import X.C1208440hRX;
import X.C1209030hSU;
import X.InterfaceC1659530tB6;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot.SearchAiCopilotStateProvider;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes20.dex */
public class ALambdaS236S1100000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S1100000_26(PoiSearchBar poiSearchBar, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = poiSearchBar;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS236S1100000_26 aLambdaS236S1100000_26, Object obj, Object obj2) {
        ((SearchAiCopilotStateProvider) aLambdaS236S1100000_26.l1).LJIIIZ(aLambdaS236S1100000_26.s0, (C1209030hSU) obj, (C1208440hRX) obj2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S1100000_26(SearchAiCopilotStateProvider searchAiCopilotStateProvider, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchAiCopilotStateProvider;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS236S1100000_26 aLambdaS236S1100000_26, Object obj, Object obj2) {
        C1209030hSU c1209030hSU = (C1209030hSU) obj;
        C1208440hRX c1208440hRX = (C1208440hRX) obj2;
        if (c1209030hSU != null) {
            SearchAiCopilotStateProvider searchAiCopilotStateProvider = (SearchAiCopilotStateProvider) aLambdaS236S1100000_26.l1;
            String str = aLambdaS236S1100000_26.s0;
            searchAiCopilotStateProvider.getClass();
            c1209030hSU.LJ = new ALambdaS55S1300000_26(searchAiCopilotStateProvider, str, c1208440hRX, c1209030hSU, 3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S1100000_26(VisualSearchBarBtn visualSearchBarBtn, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = visualSearchBarBtn;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS236S1100000_26 aLambdaS236S1100000_26, Object obj, Object obj2) {
        Integer num;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Bitmap bitmap = (Bitmap) obj;
        ((Number) obj2).intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IFeedViewHolder iFeedViewHolder = ((VisualSearchBarBtn) aLambdaS236S1100000_26.l1).LJII;
        if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            num = (Integer) iPlayerManagerLJIIJ.execCommand(PlayerCommand.Getter.PlayTimeSync.INSTANCE);
        } else {
            num = null;
        }
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(((VisualSearchBarBtn) aLambdaS236S1100000_26.l1).LIZ);
        asyncServiceFrom.execute(new ALambdaS6S1300100_26((VisualSearchBarBtn) aLambdaS236S1100000_26.l1, aLambdaS236S1100000_26.s0, num, jCurrentTimeMillis, bitmap, 2)).onFailure(AFLambdaS377S0000000_19.get$arr$(453));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS236S1100000_26 aLambdaS236S1100000_26, Object obj, Object obj2) throws JSONException, NumberFormatException {
        List sugWords = (List) obj;
        SuggestWordResponse suggestWordResponse = (SuggestWordResponse) obj2;
        Intrinsics.checkNotNullParameter(sugWords, "sugWords");
        if (sugWords.size() > 1) {
            int size = sugWords.size();
            for (int i = 1; i < size; i++) {
                ((PoiSearchBar) aLambdaS236S1100000_26.l1).C2.add(new C1189210gwW((Word) sugWords.get(i), suggestWordResponse));
            }
        }
        ((PoiSearchBar) aLambdaS236S1100000_26.l1).LJIILJJIL((Word) CollectionsKt___CollectionsKt.getOrNull(sugWords, 0), suggestWordResponse, aLambdaS236S1100000_26.s0, false, null);
        return Unit.INSTANCE;
    }
}
