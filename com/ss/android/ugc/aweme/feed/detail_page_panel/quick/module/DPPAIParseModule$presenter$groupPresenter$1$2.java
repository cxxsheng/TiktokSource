package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C1225100hsP;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseContentPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public /* synthetic */ class DPPAIParseModule$presenter$groupPresenter$1$2 extends FunctionReferenceImpl implements Function1<SearchExtraStruct, Unit> {
    public DPPAIParseModule$presenter$groupPresenter$1$2(Object obj) {
        super(1, obj, DPPAIParseModule.class, "requestSuccess", "requestSuccess(Lcom/ss/android/ugc/aweme/feed/model/search/SearchExtraStruct;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SearchExtraStruct searchExtraStruct) {
        invoke2(searchExtraStruct);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SearchExtraStruct p0) {
        Aweme aweme;
        String aid;
        AIParseContentContainer aIParseContentContainer;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct;
        Intrinsics.checkNotNullParameter(p0, "p0");
        DPPAIParseModule dPPAIParseModule = (DPPAIParseModule) this.receiver;
        C1225100hsP c1225100hsP = dPPAIParseModule.c;
        if (c1225100hsP != null && (p0.getGeneralAbstract() != null || p0.getCaptionGeneralAbstract() != null)) {
            c1225100hsP.getQuery().LJIIJ(R.id.___res_0x7f0a067a).LJJIJLIJ(0);
            c1225100hsP.LJJJLL();
        }
        DPPAIParseContentPresenter dPPAIParseContentPresenter = dPPAIParseModule.e;
        if (dPPAIParseContentPresenter != null && (aIParseContentContainer = dPPAIParseContentPresenter.s) != null && (videoItemParams = aIParseContentContainer.a) != null && (aweme2 = videoItemParams.getAweme()) != null) {
            aweme2.setSearchExtraStruct(p0);
            SearchExtraStruct searchExtraStruct2 = aweme2.getSearchExtraStruct();
            if ((searchExtraStruct2 != null && searchExtraStruct2.getGeneralAbstract() != null) || ((searchExtraStruct = aweme2.getSearchExtraStruct()) != null && searchExtraStruct.getCaptionGeneralAbstract() != null)) {
                aIParseContentContainer.LJI();
            }
        }
        DPPAIParseChapterPresenter dPPAIParseChapterPresenter = dPPAIParseModule.d;
        if (dPPAIParseChapterPresenter != null && (aweme = dPPAIParseChapterPresenter.LJJIZ().getAweme()) != null && (aid = aweme.getAid()) != null) {
            List<ChapterInfo> chapterList = p0.getChapterList();
            if (chapterList != null) {
                DPPAIParseChapterPresenter.w.put(aid, chapterList);
            }
            if (dPPAIParseChapterPresenter.LJJL(aweme)) {
                dPPAIParseChapterPresenter.LJJJLL();
                dPPAIParseChapterPresenter.LJJJZ();
            }
        }
    }
}
