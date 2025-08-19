package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C09E0;
import X.C1176270gbe;
import X.C147100aY;
import X.C1975207hj;
import X.C2380391I0c;
import X.C883510YeY;
import X.C885820YiH;
import X.C886090Yii;
import X.C886140Yin;
import X.C886340Yj7;
import X.C886430YjG;
import X.C886510YjO;
import X.C886870Yjy;
import X.C887790YlS;
import Y.ACallableS0S5400000_21;
import Y.AObjectS77S0200000_21;
import android.util.SparseArray;
import androidx.core.util.SparseArrayKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchStage;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchState;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AlignMultiColumnSubTypeExperiment;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchRecomWordModel extends ViewModel implements ISearchRecomWordModel {
    public static final /* synthetic */ int o = 0;
    public WeakReference<Fragment> a;
    public boolean h;
    public Function0<Unit> j;

    /* renamed from: m, reason: collision with root package name */
    public final C886090Yii f9424m;
    public C2380391I0c n;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(ReportExperiment.MASK_REPORT));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(239));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(3211));
    public final Set<Integer> e = new HashSet();
    public final Set<Integer> f = new HashSet();
    public final Map<String, String> g = new LinkedHashMap();
    public final int i = C885820YiH.LIZLLL();
    public final Map<Observer<RecomWordData>, Observer<RecomWordData>> k = new LinkedHashMap();
    public final int[] l = {-1, -2, 1, 2};

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void Oo0() {
        ((LiveData) this.d.getValue()).setValue(Boolean.FALSE);
    }

    public final NextLiveData<RecomWordFetchState> bl1() {
        return (NextLiveData) this.c.getValue();
    }

    public final NextLiveData<RecomWordData> cl1() {
        return (NextLiveData) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void uR0() {
        ((LiveData) this.d.getValue()).setValue(Boolean.TRUE);
    }

    public SearchRecomWordModel() {
        C886090Yii c886090Yii;
        if (AlignMultiColumnSubTypeExperiment.LIZ()) {
            c886090Yii = new C886090Yii();
        } else {
            c886090Yii = null;
        }
        this.f9424m = c886090Yii;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void eU0(Function1<? super Boolean, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        Object value = ((LiveData) this.d.getValue()).getValue();
        if (value != 0) {
            func.invoke(value);
        }
    }

    public final void gl1(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new WeakReference<>(fragment);
        if (C886140Yin.LIZ) {
            this.n = (C2380391I0c) ViewModelProviders.of(fragment).get(C2380391I0c.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void wj(Function1<? super RecomWordFetchState, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(bl1().getValue());
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void xp(Observer<RecomWordFetchState> observer) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakReference<Fragment> weakReference = this.a;
        if (weakReference != null && (fragment = weakReference.get()) != null) {
            bl1().observe(fragment, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void Eh1(int i) {
        bl1().setValue(new RecomWordFetchState(i, RecomWordFetchStage.TIMING, 0L, 4, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRecomWordModel.startTiming: index=");
        sb.append(i);
        sb.append(", stage=TIMING");
        C886510YjO.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void IA(Observer<RecomWordData> observer) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakReference<Fragment> weakReference = this.a;
        if (weakReference != null && (fragment = weakReference.get()) != null) {
            AObjectS77S0200000_21 aObjectS77S0200000_21 = new AObjectS77S0200000_21(this, observer, 5);
            this.k.put(observer, aObjectS77S0200000_21);
            cl1().observe(fragment, aObjectS77S0200000_21);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void f70(int i) {
        RecomWordFetchState value = bl1().getValue();
        if (value != null && value.LIZ() == i) {
            bl1().setValue(new RecomWordFetchState(i, RecomWordFetchStage.FINISHED, 0L, 4, null));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchRecomWordModel.resetFetchStateFor: index=");
            sb.append(i);
            sb.append(", stage=FINISHED");
            C886510YjO.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public final boolean Zk1(int i) {
        Fragment fragment;
        MultiColumnViewModel multiColumnViewModel;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        Integer numValueOf;
        if (C147100aY.LIZ) {
            WeakReference<Fragment> weakReference = this.a;
            if (weakReference == null || (fragment = weakReference.get()) == null) {
                return true;
            }
            if (SearchMultiColumnOptV1.LIZ()) {
                numValueOf = Integer.valueOf(SearchMultiColumnUtils.LIZIZ(fragment));
            } else {
                FragmentActivity activity = fragment.getActivity();
                if (activity == null || (multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(activity).get(MultiColumnViewModel.class)) == null || (nextLiveDataFl1 = multiColumnViewModel.fl1()) == null || (value = nextLiveDataFl1.getValue()) == null) {
                    return true;
                }
                numValueOf = Integer.valueOf(value.LIZ);
            }
            if (numValueOf == null || numValueOf.intValue() != 1) {
                return true;
            }
        } else if (i == 2) {
            return true;
        }
        return false;
    }

    public final void dl1(int i, boolean z) {
        ((HashSet) this.f).add(Integer.valueOf(i));
        C886090Yii c886090Yii = this.f9424m;
        if (c886090Yii != null) {
            c886090Yii.LIZ.put(i, Boolean.valueOf(z));
        }
    }

    public final void hl1(int i, Set positions, int i2) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        if (Zk1(i2)) {
            ((HashSet) this.f).clear();
            this.f.addAll(positions);
        } else {
            ((HashSet) this.e).clear();
            this.e.addAll(positions);
        }
        C886090Yii c886090Yii = this.f9424m;
        if (c886090Yii != null) {
            SparseArray sparseArray = new SparseArray();
            SparseArray<Boolean> sparseArray2 = c886090Yii.LIZ;
            int size = sparseArray2.size();
            for (int i3 = 0; i3 < size; i3++) {
                int iKeyAt = sparseArray2.keyAt(i3);
                boolean zBooleanValue = sparseArray2.valueAt(i3).booleanValue();
                if (i <= iKeyAt) {
                    iKeyAt--;
                }
                sparseArray.put(iKeyAt, Boolean.valueOf(zBooleanValue));
            }
            c886090Yii.LIZ.clear();
            SparseArrayKt.putAll(c886090Yii.LIZ, sparseArray);
        }
    }

    public static String al1(SearchRecomWordModel searchRecomWordModel, SearchResultParam searchResultParam, Map map, int i) {
        SearchEnterParam searchEnterParam;
        String groupId;
        if ((i & 2) != 0) {
            map = null;
        }
        searchRecomWordModel.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null && (groupId = searchEnterParam.getGroupId()) != null) {
            linkedHashMap.put("feed_gid", groupId);
        }
        linkedHashMap.put("search_id", C1176270gbe.LIZLLL());
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String json = GsonProtectorUtils.toJson(C09E0.LIZ(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Yk1(java.lang.String r14, int r15, int r16, int r17, java.lang.Integer r18) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel.Yk1(java.lang.String, int, int, int, java.lang.Integer):boolean");
    }

    public static void el1(Task task, String str, Integer num, String str2, String str3, String str4, ItemMobParam itemMobParam, String str5, TrendingSource trendingSource) {
        Task.callInBackground(new ACallableS0S5400000_21(task, str2, str5, num, str, str3, str4, itemMobParam, trendingSource, 0));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel
    public final void fetchData(final Aweme aweme, SearchResultParam searchParam, final int i, final TrendingSource trendingSource, int i2, final int i3, Object obj, Map<String, Object> map, boolean z, final Integer num, final String str, final Integer num2) {
        String str2;
        C886340Yj7<TypeWords> c886340Yj7LJI;
        TypeWords typeWords;
        List<Word> listLIZLLL;
        C887790YlS c887790YlS;
        C886870Yjy c886870YjyLJIILIIL;
        C886430YjG c886430YjGLIZ;
        JsonObject jsonObjectLIZLLL;
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (Yk1(aweme.getAid(), i, i2, i3, num)) {
            return;
        }
        bl1().setValue(new RecomWordFetchState(i, RecomWordFetchStage.DATA_FETCHING, 0L, 4, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRecomWordModel.fetchData 非容器化: index=");
        sb.append(i);
        sb.append(", stage=DATA_FETCHING");
        C886510YjO.LIZIZ(StringBuilderCache.release(sb));
        String keyword = searchParam.getKeyword();
        String str3 = "";
        if (keyword == null) {
            keyword = "";
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        AwemeVideoType.Companion.getClass();
        final AwemeVideoType awemeVideoTypeLIZ = AwemeVideoType.Companion.LIZ(aweme);
        RecomWordData value = cl1().getValue();
        String creativeIdStr = null;
        if (Intrinsics.areEqual(str, "toutiao_web") && (obj instanceof C887790YlS) && (c887790YlS = (C887790YlS) obj) != null && (c886870YjyLJIILIIL = c887790YlS.LJIILIIL()) != null && (c886430YjGLIZ = c886870YjyLJIILIIL.LIZ()) != null && (jsonObjectLIZLLL = c886430YjGLIZ.LIZLLL()) != null && (jsonElement = jsonObjectLIZLLL.get("text")) != null && (asString = jsonElement.getAsString()) != null) {
            str3 = asString;
        }
        if (value == null || (((c886340Yj7LJI = value.LJI()) != null && (typeWords = c886340Yj7LJI.LIZ) != null && (listLIZLLL = typeWords.LIZLLL()) != null && listLIZLLL.isEmpty()) || value.LIZJ() != i)) {
            if (trendingSource != null) {
                if (z) {
                    str2 = "30138";
                } else if (C1975207hj.LIZ(aweme)) {
                    str2 = "30021";
                } else {
                    str2 = "30003";
                }
                String strAl1 = al1(this, searchParam, map, 4);
                SuggestWordsApi.LIZ.getClass();
                SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                }
                final String str4 = aid;
                final String str5 = keyword;
                suggestWordsApiLIZ.getRecommendWords(aid, keyword, "aweme_general", "aweme_general", str2, creativeIdStr, str3, strAl1).continueWith(new Continuation() { // from class: X.0Yj4
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        SuggestWordResponse suggestWordResponse;
                        TypeWords typeWords2;
                        if (task.isCompleted() && (suggestWordResponse = (SuggestWordResponse) task.getResult()) != null) {
                            List<TypeWords> listLIZ = suggestWordResponse.LIZ();
                            SearchRecomWordModel searchRecomWordModel = this.a;
                            int i4 = i;
                            String str6 = str4;
                            String str7 = str5;
                            if (listLIZ != null) {
                                typeWords2 = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
                            } else {
                                typeWords2 = null;
                            }
                            SearchRecomWordModel.fl1(searchRecomWordModel, i4, str6, str7, new C886340Yj7(typeWords2), trendingSource, awemeVideoTypeLIZ, i3, null, null, num, str, num2, Boolean.valueOf(C1975207hj.LIZ(aweme)), null, null, 57728);
                        }
                        SearchRecomWordModel searchRecomWordModel2 = this.a;
                        Intrinsics.checkNotNull(task);
                        String str8 = str4;
                        Integer num3 = num;
                        searchRecomWordModel2.getClass();
                        SearchRecomWordModel.el1(task, str8, num3, null, null, null, null, null, null);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            return;
        }
        fl1(this, i, aid, keyword, value.LJI(), value.LJIIIIZZ(), awemeVideoTypeLIZ, i3, null, null, value.getDocType(), value.getAlaSrc(), value.getAdStyleType(), Boolean.valueOf(C1975207hj.LIZ(aweme)), null, null, 57728);
    }

    public static void fl1(final SearchRecomWordModel searchRecomWordModel, final int i, final String str, final String str2, final C886340Yj7 c886340Yj7, final TrendingSource trendingSource, final AwemeVideoType awemeVideoType, final int i2, String str3, String str4, Integer num, String str5, Integer num2, Boolean bool, String str6, String str7, int i3) {
        final String str8 = str7;
        final String str9 = str6;
        final Integer num3 = num2;
        final String str10 = str4;
        final Integer num4 = num;
        final String str11 = str5;
        final Boolean bool2 = bool;
        final String str12 = str3;
        final PopularRecommendData popularRecommendData = null;
        if ((i3 & 128) != 0) {
            str12 = null;
        }
        if ((i3 & 256) != 0) {
            str10 = "";
        }
        if ((i3 & 512) != 0) {
            num4 = null;
        }
        if ((i3 & 1024) != 0) {
            str11 = null;
        }
        if ((i3 & 2048) != 0) {
            num3 = null;
        }
        if ((i3 & 4096) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i3 & 8192) != 0) {
            str9 = null;
        }
        if ((i3 & 16384) != 0) {
            str8 = null;
        }
        searchRecomWordModel.getClass();
        C886510YjO.LIZIZ("SearchRecomWordModel.postData");
        searchRecomWordModel.wj(new Function1<RecomWordFetchState, Unit>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel$postData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RecomWordFetchState recomWordFetchState) {
                RecomWordFetchState recomWordFetchState2 = recomWordFetchState;
                if (recomWordFetchState2 != null) {
                    if (recomWordFetchState2.LIZJ() == RecomWordFetchStage.DATA_FETCHING && i == recomWordFetchState2.LIZ()) {
                        searchRecomWordModel.cl1().postValue(new RecomWordData(i, str, str2, trendingSource, c886340Yj7, awemeVideoType, i2, str12, str10, num4, str11, num3, bool2, str9, str8, popularRecommendData, 8192));
                        searchRecomWordModel.bl1().setValue(new RecomWordFetchState(i, RecomWordFetchStage.FINISHED, 0L, 4, null));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SearchRecomWordModel.postData: index=");
                        sb.append(i);
                        sb.append(", stage=FINISHED");
                        C886510YjO.LIZIZ(StringBuilderCache.release(sb));
                    } else {
                        C886510YjO.LIZIZ("SearchRecomWordModel.postData: cancel");
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
