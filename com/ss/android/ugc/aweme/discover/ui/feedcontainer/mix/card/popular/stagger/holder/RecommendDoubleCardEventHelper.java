package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder;

import X.InterfaceC869950Xxm;
import X.InterfaceC886810Yjs;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendResponseData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class RecommendDoubleCardEventHelper {
    public final Context LIZ;
    public final InterfaceC869950Xxm LIZIZ;
    public InterfaceC886810Yjs LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final ItemMobParam LIZ() {
        return this.LIZIZ.LJJJIL();
    }

    public final RecomWordData LIZIZ() {
        InterfaceC886810Yjs interfaceC886810Yjs = this.LIZJ;
        if (interfaceC886810Yjs != null) {
            return interfaceC886810Yjs.LIZIZ();
        }
        return null;
    }

    public final TypeWords LIZJ() {
        PopularRecommendData popularRecommendData;
        PopularRecommendResponseData popularRecommendResponseDataLIZIZ;
        InterfaceC886810Yjs interfaceC886810Yjs = this.LIZJ;
        if (interfaceC886810Yjs != null && (popularRecommendData = interfaceC886810Yjs.getPopularRecommendData()) != null && (popularRecommendResponseDataLIZIZ = popularRecommendData.LIZIZ()) != null) {
            return popularRecommendResponseDataLIZIZ.LIZJ();
        }
        return null;
    }

    public final void LIZLLL(TrendingWordsMobEvent<?> trendingWordsMobEvent) {
        String queryId;
        String strLIZLLL;
        String strLIZ;
        Integer docType;
        String str;
        TypeWordsParams typeWordsParamsLIZ;
        trendingWordsMobEvent.LJJIIJ("a1128.b9768.c308479.d0");
        trendingWordsMobEvent.LJJIIZI("dual");
        trendingWordsMobEvent.LJJLIIIJ(LIZ().LJIILJJIL);
        trendingWordsMobEvent.LJJLIIJ(Integer.valueOf(LIZ().LJIIZILJ));
        trendingWordsMobEvent.LJZ(LIZ().LJFF);
        trendingWordsMobEvent.LJJLL(LIZ().LJIIL);
        String str2 = LIZ().LJIIJ;
        if (!(!StringsKt__StringsKt.isBlank(str2))) {
            str2 = "general";
        }
        trendingWordsMobEvent.LJZI(str2);
        trendingWordsMobEvent.LLIIL("click_recom");
        trendingWordsMobEvent.LJJLIIIJL(LIZ().LJIILLIIL);
        TypeWords typeWordsLIZJ = LIZJ();
        String strLJFF = null;
        if (typeWordsLIZJ != null && (typeWordsParamsLIZ = typeWordsLIZJ.LIZ()) != null) {
            queryId = typeWordsParamsLIZ.getQueryId();
        } else {
            queryId = null;
        }
        trendingWordsMobEvent.LJLLLLLL(queryId);
        RecomWordData recomWordDataLIZIZ = LIZIZ();
        if (recomWordDataLIZIZ != null) {
            strLIZLLL = recomWordDataLIZIZ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        trendingWordsMobEvent.LJJIJIIJIL(strLIZLLL);
        trendingWordsMobEvent.LJLJLJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        RecomWordData recomWordDataLIZIZ2 = LIZIZ();
        if (recomWordDataLIZIZ2 != null) {
            strLIZ = recomWordDataLIZIZ2.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("card_id", strLIZ);
        RecomWordData recomWordDataLIZIZ3 = LIZIZ();
        if (recomWordDataLIZIZ3 != null) {
            docType = recomWordDataLIZIZ3.getDocType();
        } else {
            docType = null;
        }
        eventMapBuilderNewBuilder.appendParam("doc_type", docType);
        RecomWordData recomWordDataLIZIZ4 = LIZIZ();
        if (recomWordDataLIZIZ4 != null) {
            strLJFF = recomWordDataLIZIZ4.LJFF();
        }
        eventMapBuilderNewBuilder.appendParam("log_id", strLJFF);
        InterfaceC886810Yjs interfaceC886810Yjs = this.LIZJ;
        if (interfaceC886810Yjs != null && interfaceC886810Yjs.LIZLLL()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("include_pic", str);
        trendingWordsMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
    }

    public RecommendDoubleCardEventHelper(Context context, InterfaceC869950Xxm itemMobParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = context;
        this.LIZIZ = itemMobParam;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 612));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 613));
    }

    public final void LJ(TrendingWordsMobEvent<?> trendingWordsMobEvent, Word word, int i) {
        trendingWordsMobEvent.LJJIJIL(word.getId());
        trendingWordsMobEvent.LLIIIZ(word.getWord());
        trendingWordsMobEvent.LLIIJLIL(Integer.valueOf(i));
        LIZLLL(trendingWordsMobEvent);
    }
}
