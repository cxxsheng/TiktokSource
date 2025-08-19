package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.sug;

import X.C0KIM;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202310hHe;
import X.C1202560hI3;
import X.C2228008hP;
import X.C515090K1w;
import X.C517580KBl;
import X.InterfaceC1202480hHv;
import Y.ACListenerS49S0100000_12;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchSugApi;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.sug.SearchAiSugWidget;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.sug.SearchAiSug;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchAiSug implements InterfaceC1202480hHv {
    public final FragmentActivity LIZ;
    public final SearchAiSugWidget LIZIZ;
    public String LIZJ;

    @Override // X.InterfaceC1202480hHv
    public final void onHide() {
        LIZIZ();
    }

    public final void LIZIZ() {
        this.LIZIZ.setVisibility(8);
    }

    public final SearchAiViewModel LIZJ() {
        return C517580KBl.LIZ(this.LIZ);
    }

    public final boolean LIZ() {
        SearchAiViewModel searchAiViewModelLIZJ;
        SearchAiViewModel searchAiViewModelLIZJ2;
        MutableLiveData<Boolean> mutableLiveData;
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAiViewModel searchAiViewModelLIZJ3 = LIZJ();
        if (searchAiViewModelLIZJ3 != null && !searchAiViewModelLIZJ3.al1() && (((searchAiViewModelLIZJ = LIZJ()) == null || (searchAIInputEditBar = searchAiViewModelLIZJ.E) == null || !searchAIInputEditBar.LJII()) && ((searchAiViewModelLIZJ2 = LIZJ()) == null || (mutableLiveData = searchAiViewModelLIZJ2.j) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1202480hHv
    public final void onShow() {
        SearchAiViewModel searchAiViewModelLIZJ;
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAiViewModel searchAiViewModelLIZJ2;
        SearchAIInputEditBar searchAIInputEditBar2;
        String strValueOf;
        if (((!SearchAiFoldAndPadUtils.LIZIZ() && !SearchAiFoldAndPadUtils.LIZJ()) || ((searchAiViewModelLIZJ = LIZJ()) != null && (searchAIInputEditBar = searchAiViewModelLIZJ.E) != null && searchAIInputEditBar.LJIILL.hasFocus())) && (searchAiViewModelLIZJ2 = LIZJ()) != null && (searchAIInputEditBar2 = searchAiViewModelLIZJ2.E) != null && (strValueOf = String.valueOf(searchAIInputEditBar2.LJIILL.getText())) != null && strValueOf.length() > 0 && LIZ()) {
            LIZLLL(strValueOf);
        }
    }

    public final void LIZLLL(String query) {
        String groupId;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        MutableLiveData<C1202310hHe> mutableLiveData;
        C1202310hHe value;
        List<String> list;
        Intrinsics.checkNotNullParameter(query, "query");
        final String string = StringsKt__StringsKt.trimStart((CharSequence) query).toString();
        if (StringsKt__StringsKt.isBlank(string)) {
            return;
        }
        SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
        if (searchAiViewModelLIZJ != null && (mutableLiveData = searchAiViewModelLIZJ.o) != null && (value = mutableLiveData.getValue()) != null && (list = value.LJ) != null && list.contains("sug")) {
            return;
        }
        SearchSugRequest searchSugRequest = new SearchSugRequest();
        searchSugRequest.keyword = string;
        searchSugRequest.source = "ai_search";
        SearchAiViewModel searchAiViewModelLIZJ2 = LIZJ();
        if (searchAiViewModelLIZJ2 != null && (c1202560hI3 = searchAiViewModelLIZJ2.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            groupId = enterMobParams.getGroupId();
        } else {
            groupId = null;
        }
        searchSugRequest.gid = groupId;
        Futures.addCallback(SearchSugApi.LIZ(searchSugRequest, new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null)), new FutureCallback<SearchSugResponse>() { // from class: X.0h5C
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.LIZ.LIZIZ();
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(SearchSugResponse searchSugResponse) {
                String string2;
                List<SearchSugEntity> listLJJLIIIJLJLI;
                SearchAiViewModel searchAiViewModelLIZJ3;
                String enterFrom;
                String groupId2;
                String imprId;
                String str;
                String enterFrom2;
                String groupId3;
                String id;
                String imprId2;
                String queryId;
                String str2;
                C1202560hI3 c1202560hI32;
                EnterMobParams enterMobParams2;
                C1202560hI3 c1202560hI33;
                EnterMobParams enterMobParams3;
                C1202560hI3 c1202560hI34;
                EnterMobParams enterMobParams4;
                C1202560hI3 c1202560hI35;
                EnterMobParams enterMobParams5;
                NextLiveData<Pair<String, Boolean>> nextLiveData;
                Pair<String, Boolean> value2;
                String first;
                SearchSugResponse searchSugResponse2 = searchSugResponse;
                SearchAiViewModel searchAiViewModelLIZJ4 = this.LIZ.LIZJ();
                if (searchAiViewModelLIZJ4 != null && (nextLiveData = searchAiViewModelLIZJ4.v) != null && (value2 = nextLiveData.getValue()) != null && (first = value2.getFirst()) != null) {
                    string2 = StringsKt__StringsKt.trimStart((CharSequence) first).toString();
                } else {
                    string2 = null;
                }
                if (Intrinsics.areEqual(string2, string) && searchSugResponse2 != null && (listLJJLIIIJLJLI = searchSugResponse2.LJJLIIIJLJLI()) != null) {
                    SearchAiSug searchAiSug = this.LIZ;
                    String rawQuery = string;
                    SearchAiSugWidget searchAiSugWidget = searchAiSug.LIZIZ;
                    searchAiSugWidget.getClass();
                    Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
                    C2228008hP c2228008hP = searchAiSugWidget.b;
                    if (c2228008hP == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchAiSugAdapter");
                        c2228008hP = null;
                    }
                    c2228008hP.getClass();
                    ((ArrayList) c2228008hP.c).clear();
                    ((ArrayList) c2228008hP.c).addAll(listLJJLIIIJLJLI);
                    c2228008hP.d = searchSugResponse2;
                    c2228008hP.e = rawQuery;
                    c2228008hP.notifyDataSetChanged();
                    if (listLJJLIIIJLJLI.size() > 0) {
                        searchAiSug.LIZIZ.setVisibility(0);
                        SearchAiViewModel searchAiViewModelLIZJ5 = searchAiSug.LIZJ();
                        if ((searchAiViewModelLIZJ5 == null || searchAiViewModelLIZJ5.G == null) && (searchAiViewModelLIZJ3 = searchAiSug.LIZJ()) != null) {
                            searchAiViewModelLIZJ3.G = String.valueOf(System.currentTimeMillis());
                        }
                        searchAiSug.LIZJ = rawQuery;
                        SearchAiViewModel searchAiViewModelLIZJ6 = searchAiSug.LIZJ();
                        if (searchAiViewModelLIZJ6 != null && (c1202560hI35 = searchAiViewModelLIZJ6.a) != null && (enterMobParams5 = c1202560hI35.LIZ) != null) {
                            enterFrom = enterMobParams5.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        SearchAiViewModel searchAiViewModelLIZJ7 = searchAiSug.LIZJ();
                        if (searchAiViewModelLIZJ7 != null && (c1202560hI34 = searchAiViewModelLIZJ7.a) != null && (enterMobParams4 = c1202560hI34.LIZ) != null) {
                            groupId2 = enterMobParams4.getGroupId();
                        } else {
                            groupId2 = null;
                        }
                        LogPbBean logPb = searchSugResponse2.getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        } else {
                            imprId = null;
                        }
                        SearchAiViewModel searchAiViewModelLIZJ8 = searchAiSug.LIZJ();
                        if (searchAiViewModelLIZJ8 != null) {
                            str = searchAiViewModelLIZJ8.G;
                        } else {
                            str = null;
                        }
                        int size = listLJJLIIIJLJLI.size();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                        eventMapBuilderNewBuilder.appendParam("enter_group_id", groupId2);
                        eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
                        eventMapBuilderNewBuilder.appendParam("search_position", "ai_chat");
                        eventMapBuilderNewBuilder.appendParam("sug_session_id", str);
                        eventMapBuilderNewBuilder.appendParam("words_num", size);
                        eventMapBuilderNewBuilder.appendParam("words_source", "ai_sug");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiSugMob", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiSugMob", "mobTrendingShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
                        int wordPosition = 0;
                        for (Object obj : listLJJLIIIJLJLI) {
                            int i = wordPosition + 1;
                            if (wordPosition < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SearchSugEntity searchSugEntity = (SearchSugEntity) obj;
                            SearchAiViewModel searchAiViewModelLIZJ9 = searchAiSug.LIZJ();
                            if (searchAiViewModelLIZJ9 != null && (c1202560hI33 = searchAiViewModelLIZJ9.a) != null && (enterMobParams3 = c1202560hI33.LIZ) != null) {
                                enterFrom2 = enterMobParams3.getEnterFrom();
                            } else {
                                enterFrom2 = null;
                            }
                            SearchAiViewModel searchAiViewModelLIZJ10 = searchAiSug.LIZJ();
                            if (searchAiViewModelLIZJ10 != null && (c1202560hI32 = searchAiViewModelLIZJ10.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
                                groupId3 = enterMobParams2.getGroupId();
                            } else {
                                groupId3 = null;
                            }
                            Word wordLJI = searchSugEntity.LJI();
                            if (wordLJI != null) {
                                id = wordLJI.getId();
                            } else {
                                id = null;
                            }
                            LogPbBean logPb2 = searchSugResponse2.getLogPb();
                            if (logPb2 != null) {
                                imprId2 = logPb2.getImprId();
                            } else {
                                imprId2 = null;
                            }
                            RecommendWordMob recommendWordMob = searchSugResponse2.getRecommendWordMob();
                            if (recommendWordMob != null) {
                                queryId = recommendWordMob.getQueryId();
                            } else {
                                queryId = null;
                            }
                            SearchAiViewModel searchAiViewModelLIZJ11 = searchAiSug.LIZJ();
                            if (searchAiViewModelLIZJ11 != null) {
                                str2 = searchAiViewModelLIZJ11.G;
                            } else {
                                str2 = null;
                            }
                            String strLIZ = searchSugEntity.LIZ();
                            Word wordLJI2 = searchSugEntity.LJI();
                            if (wordLJI2 != null) {
                                wordPosition = wordLJI2.getWordPosition();
                            }
                            String strValueOf = String.valueOf(wordPosition);
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom2);
                            eventMapBuilderNewBuilder2.appendParam("enter_group_id", groupId3);
                            eventMapBuilderNewBuilder2.appendParam("group_id", id);
                            eventMapBuilderNewBuilder2.appendParam("impr_id", imprId2);
                            eventMapBuilderNewBuilder2.appendParam("query_id", queryId);
                            eventMapBuilderNewBuilder2.appendParam("raw_query", rawQuery);
                            eventMapBuilderNewBuilder2.appendParam("search_position", "ai_chat");
                            eventMapBuilderNewBuilder2.appendParam("sug_session_id", str2);
                            eventMapBuilderNewBuilder2.appendParam("words_content", strLIZ);
                            eventMapBuilderNewBuilder2.appendParam("words_position", strValueOf);
                            eventMapBuilderNewBuilder2.appendParam("words_source", "ai_sug");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiSugMob", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiSugMob", "mobTrendingWordsShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                            wordPosition = i;
                        }
                        if ((listLJJLIIIJLJLI instanceof Collection) && listLJJLIIIJLJLI.isEmpty()) {
                            return;
                        }
                        Iterator<T> it = listLJJLIIIJLJLI.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((SearchSugEntity) it.next()).LIZ(), rawQuery)) {
                                ((ArrayList) C1164660gIv.LIZ).add(TuplesKt.to(rawQuery, searchSugResponse2));
                                return;
                            }
                        }
                        return;
                    }
                    searchAiSug.LIZIZ();
                }
            }
        }, MainThreadExecutor.INSTANCE);
    }

    public SearchAiSug(FragmentActivity activity, SearchAiSugWidget sugWidget) {
        MutableLiveData<C1201590hGU> mutableLiveData;
        NextLiveData<Pair<String, Boolean>> nextLiveData;
        SearchAIInputEditBar searchAIInputEditBar;
        List<InterfaceC1202480hHv> list;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sugWidget, "sugWidget");
        this.LIZ = activity;
        this.LIZIZ = sugWidget;
        SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
        if (searchAiViewModelLIZJ != null && (searchAIInputEditBar = searchAiViewModelLIZJ.E) != null && (list = searchAIInputEditBar.LJII) != null) {
            ((ArrayList) list).add(this);
        }
        SearchAiViewModel searchAiViewModelLIZJ2 = LIZJ();
        if (searchAiViewModelLIZJ2 != null && (nextLiveData = searchAiViewModelLIZJ2.v) != null) {
            nextLiveData.observe(activity, new C515090K1w(new ALambdaS910S0100000_26(this, 281)));
        }
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(activity);
        if (c1201570hGSLIZ != null && (mutableLiveData = c1201570hGSLIZ.a) != null) {
            mutableLiveData.observe(activity, new C515090K1w(new ALambdaS910S0100000_26(this, 282)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sugWidget, new ACListenerS49S0100000_12(this, 52));
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 283);
        ALambdaS910S0100000_26 aLambdaS910S0100000_262 = new ALambdaS910S0100000_26(this, 284);
        sugWidget.getClass();
        C2228008hP c2228008hP = new C2228008hP(aLambdaS910S0100000_26, aLambdaS910S0100000_262);
        sugWidget.b = c2228008hP;
        sugWidget.a.setAdapter(c2228008hP);
    }
}
