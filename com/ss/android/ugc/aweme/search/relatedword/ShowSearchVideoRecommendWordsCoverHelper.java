package com.ss.android.ugc.aweme.search.relatedword;

import X.AbstractC1331410kds;
import X.C09E0;
import X.C0YBY;
import X.C1975207hj;
import X.C874320YBn;
import X.C884810Yge;
import X.InterfaceC874310YBm;
import X.InterfaceC884800Ygd;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.relatedword.SearchRecomWordModel;
import com.ss.android.ugc.aweme.search.view.SearchRecommendWordsCover;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ShowSearchVideoRecommendWordsCoverHelper {
    public final SearchRecomWordModel LIZ;
    public final InterfaceC874310YBm LIZIZ;
    public final SearchRecommendWordsCover LIZJ;
    public final Lazy LIZLLL;
    public ItemMobParam LJ;

    public final void LIZ() {
        SearchRecomWordModel searchRecomWordModel = this.LIZ;
        ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 207);
        searchRecomWordModel.getClass();
        aLambdaS905S0100000_21.invoke(((LiveData) searchRecomWordModel.b.getValue()).getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        AwemeVideoType awemeVideoType;
        String str;
        String creativeIdStr;
        String groupId;
        Object obj = this.LIZIZ;
        Aweme aweme = (Aweme) ((AbstractC1331410kds) obj).a;
        SearchResultParam searchResultParam = ((C0YBY) obj).f2557J;
        if (searchResultParam != null) {
            SearchRecomWordModel searchRecomWordModel = this.LIZ;
            if (!searchRecomWordModel.f && ABManager.getInstance().getIntValue(true, "recom_word_show_in_video_search", 31744, 1) == 1 && !((Boolean) searchRecomWordModel.e.getValue()).booleanValue()) {
                SearchRecommendWordsCover searchRecommendWordsCover = this.LIZJ;
                if (searchRecommendWordsCover != null && searchRecommendWordsCover.getVisibility() == 0) {
                    return;
                }
                this.LIZ.f70(((C0YBY) this.LIZIZ).LJIIZILJ());
                final SearchRecomWordModel searchRecomWordModel2 = this.LIZ;
                final int iLJIIZILJ = ((C0YBY) this.LIZIZ).LJIIZILJ();
                searchRecomWordModel2.getClass();
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (iLJIIZILJ % 2 == 0) {
                    if (((HashSet) searchRecomWordModel2.d).contains(Integer.valueOf(iLJIIZILJ + 1))) {
                        return;
                    }
                } else if (((HashSet) searchRecomWordModel2.d).contains(Integer.valueOf(iLJIIZILJ - 1))) {
                    return;
                }
                if (((HashSet) searchRecomWordModel2.d).contains(Integer.valueOf(iLJIIZILJ + 2))) {
                    return;
                }
                if (((HashSet) searchRecomWordModel2.d).contains(Integer.valueOf(iLJIIZILJ - 2))) {
                    return;
                }
                searchRecomWordModel2.Yk1().setValue(new C874320YBn(iLJIIZILJ, RecomWordFetchStage.DATA_FETCHING));
                String keyword = searchResultParam.getKeyword();
                String str2 = "";
                if (keyword == null) {
                    keyword = "";
                }
                String aid = aweme.getAid();
                if (aid != null) {
                    str2 = aid;
                }
                AwemeVideoType.Companion.getClass();
                if (aweme.isAd()) {
                    awemeVideoType = AwemeVideoType.AWEME_VIDEO_AD;
                } else if (aweme.isAwemeFromXiGua()) {
                    awemeVideoType = AwemeVideoType.XIGUA_VIDEO;
                } else {
                    awemeVideoType = AwemeVideoType.AWEME_VIDEO;
                }
                C884810Yge c884810Yge = (C884810Yge) ((LiveData) searchRecomWordModel2.b.getValue()).getValue();
                if (c884810Yge != null && c884810Yge.LIZ == iLJIIZILJ) {
                    searchRecomWordModel2.Zk1(iLJIIZILJ, str2, keyword, c884810Yge.LIZLLL, awemeVideoType, false);
                    return;
                }
                if (C1975207hj.LIZ(aweme)) {
                    str = "30021";
                } else {
                    str = "30003";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
                if (searchEnterParam != null && (groupId = searchEnterParam.getGroupId()) != null) {
                    linkedHashMap.put("feed_gid", groupId);
                }
                String json = GsonProtectorUtils.toJson(C09E0.LIZ(), linkedHashMap);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                SuggestWordsApi.LIZ.getClass();
                SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                SuggestWordsApi.LIZ.getClass();
                final String str3 = str2;
                final String str4 = keyword;
                final AwemeVideoType awemeVideoType2 = awemeVideoType;
                suggestWordsApiLIZ.getRecommendWords(str2, keyword, "aweme_video", "aweme_video", str, creativeIdStr, null, json).continueWith(new Continuation() { // from class: X.0Yj6
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        SuggestWordResponse suggestWordResponse;
                        TypeWords typeWords;
                        if (task.isCompleted() && (suggestWordResponse = (SuggestWordResponse) task.getResult()) != null) {
                            List<TypeWords> listLIZ = suggestWordResponse.LIZ();
                            SearchRecomWordModel searchRecomWordModel3 = searchRecomWordModel2;
                            int i = iLJIIZILJ;
                            String str5 = str3;
                            String str6 = str4;
                            if (listLIZ != null) {
                                typeWords = (TypeWords) CollectionsKt___CollectionsKt.first((List) listLIZ);
                            } else {
                                typeWords = null;
                            }
                            searchRecomWordModel3.Zk1(i, str5, str6, new C886340Yj7<>(typeWords), awemeVideoType2, true);
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public ShowSearchVideoRecommendWordsCoverHelper(SearchRecomWordModel searchRecomWordModel, InterfaceC874310YBm videoViewHolder, SearchRecommendWordsCover searchRecommendWordsCover) {
        Fragment fragment;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
        this.LIZ = searchRecomWordModel;
        this.LIZIZ = videoViewHolder;
        this.LIZJ = searchRecommendWordsCover;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 997));
        AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(this, 343);
        searchRecomWordModel.getClass();
        WeakReference<Fragment> weakReference = searchRecomWordModel.a;
        if (weakReference != null && (fragment2 = weakReference.get()) != null) {
            ((LiveData) searchRecomWordModel.b.getValue()).observe(fragment2, aObjectS159S0100000_21);
        }
        AObjectS159S0100000_21 aObjectS159S0100000_212 = new AObjectS159S0100000_21(this, 344);
        WeakReference<Fragment> weakReference2 = searchRecomWordModel.a;
        if (weakReference2 != null && (fragment = weakReference2.get()) != null) {
            searchRecomWordModel.Yk1().observe(fragment, aObjectS159S0100000_212);
        }
        if (searchRecommendWordsCover != null) {
            searchRecommendWordsCover.setIsFullCover(ABManager.getInstance().getIntValue(true, "recommend_word_show_cover_style", 31744, 1) == 0);
            searchRecommendWordsCover.setOnCloseListener(new InterfaceC884800Ygd() { // from class: X.0YgX
                @Override // X.InterfaceC884800Ygd
                public final void onClosed() {
                    this.LIZ.LIZ.reset();
                }
            });
        }
    }
}
