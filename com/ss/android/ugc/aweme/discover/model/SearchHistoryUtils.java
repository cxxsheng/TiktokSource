package com.ss.android.ugc.aweme.discover.model;

import X.C1162430gFK;
import X.C1168140gOX;
import X.C1181120gjT;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchHistoryCompleteIsolationExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHistoryGetOptSettings;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchLifeHistoryConfig;
import com.ss.android.ugc.aweme.settings.SearchLifeHistoryWhiteListSettings;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchHistoryUtils {
    public static final SearchHistoryUtils INSTANCE = new SearchHistoryUtils();
    public static final boolean isGuestMode = ComplianceServiceProvider.businessService().isGuestMode();

    public static ISearchHistoryManager LJIIIZ() {
        ISearchHistoryManager iSearchHistoryManagerLIZJ = SearchHistoryManager.LIZJ(1, null);
        Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLIZJ, "inst(...)");
        return iSearchHistoryManagerLIZJ;
    }

    public static ISearchHistoryManager LJIIJ() {
        ISearchHistoryManager iSearchHistoryManagerLIZJ = SearchHistoryManager.LIZJ(12, null);
        Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLIZJ, "inst(...)");
        return iSearchHistoryManagerLIZJ;
    }

    public static ISearchHistoryManager LJIIJJI() {
        ISearchHistoryManager iSearchHistoryManagerLIZJ = SearchHistoryManager.LIZJ(5, null);
        Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLIZJ, "inst(...)");
        return iSearchHistoryManagerLIZJ;
    }

    public static ISearchHistoryManager LJIIL() {
        ISearchHistoryManager iSearchHistoryManagerLIZJ = SearchHistoryManager.LIZJ(11, null);
        Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLIZJ, "inst(...)");
        return iSearchHistoryManagerLIZJ;
    }

    public static void LJ(ISearchHistoryManager iSearchHistoryManager) {
        List<SearchHistory> listLIZJ = iSearchHistoryManager.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        for (SearchHistory searchHistory : listLIZJ) {
            SearchHistoryUtils searchHistoryUtils = INSTANCE;
            Intrinsics.checkNotNull(searchHistory);
            searchHistoryUtils.getClass();
            LJI(searchHistory);
        }
    }

    public static void LJFF(ISearchHistoryManager iSearchHistoryManager) {
        List<SearchHistory> listLIZJ = iSearchHistoryManager.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        for (SearchHistory searchHistory : listLIZJ) {
            SearchHistoryUtils searchHistoryUtils = INSTANCE;
            Intrinsics.checkNotNull(searchHistory);
            searchHistoryUtils.getClass();
            LJII(searchHistory);
        }
    }

    public static boolean LJIILJJIL(SearchEnterParam searchEnterParam) {
        if (searchEnterParam == null) {
            return false;
        }
        Lazy lazy = SearchLifeHistoryWhiteListSettings.LIZIZ;
        List<String> enterFromWhiteList = ((SearchLifeHistoryConfig) lazy.getValue()).getEnterFromWhiteList();
        if (enterFromWhiteList == null || !CollectionsKt___CollectionsKt.contains(enterFromWhiteList, searchEnterParam.getEnterSearchFrom())) {
            return false;
        }
        List<String> enterFromSecondBlackList = ((SearchLifeHistoryConfig) lazy.getValue()).getEnterFromSecondBlackList();
        if (enterFromSecondBlackList != null && CollectionsKt___CollectionsKt.contains(enterFromSecondBlackList, searchEnterParam.getEnterFromSecond())) {
            return false;
        }
        return true;
    }

    public static void LJI(SearchHistory searchHistory) {
        ISearchHistoryManager iSearchHistoryManagerLJIIJJI = LJIIJJI();
        List<SearchHistory> listLIZJ = iSearchHistoryManagerLJIIJJI.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        for (SearchHistory searchHistory2 : listLIZJ) {
            if (TextUtils.equals(searchHistory2.LIZLLL(), searchHistory.LIZLLL())) {
                SearchHistoryUtils searchHistoryUtils = INSTANCE;
                Intrinsics.checkNotNull(searchHistory2);
                searchHistoryUtils.getClass();
                if (LIZJ(searchHistory2, "aweme_general") || LIZJ(searchHistory2, "aweme_poi")) {
                    iSearchHistoryManagerLJIIJJI.LIZIZ(searchHistory2);
                }
            }
        }
    }

    public static void LJIIIIZZ(SearchHistory searchHistory) {
        ISearchHistoryManager iSearchHistoryManagerLJIIJJI = LJIIJJI();
        List<SearchHistory> listLIZJ = iSearchHistoryManagerLJIIJJI.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        for (SearchHistory searchHistory2 : listLIZJ) {
            if (TextUtils.equals(searchHistory2.LIZLLL(), searchHistory.LIZLLL())) {
                SearchHistoryUtils searchHistoryUtils = INSTANCE;
                Intrinsics.checkNotNull(searchHistory2);
                searchHistoryUtils.getClass();
                if (LIZJ(searchHistory2, "aweme_general_with_poi_middle") || LIZJ(searchHistory2, "aweme_poi_with_poi_middle")) {
                    iSearchHistoryManagerLJIIJJI.LIZIZ(searchHistory2);
                }
            }
        }
    }

    public static void LJII(SearchHistory searchHistory) {
        ISearchHistoryManager iSearchHistoryManagerLJIIIZ = LJIIIZ();
        if (LIZJ(searchHistory, "aweme_general") || LIZJ(searchHistory, "aweme_poi")) {
            List<SearchHistory> listLIZJ = iSearchHistoryManagerLJIIIZ.LIZJ();
            Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
            for (SearchHistory searchHistory2 : listLIZJ) {
                if (TextUtils.equals(searchHistory2.LIZLLL(), searchHistory.LIZLLL())) {
                    iSearchHistoryManagerLJIIIZ.LIZIZ(searchHistory2);
                }
            }
        }
        if (SearchHistoryCompleteIsolationExp.LIZ()) {
            if (LIZJ(searchHistory, "aweme_general_with_poi_middle") || LIZJ(searchHistory, "aweme_poi_with_poi_middle")) {
                ISearchHistoryManager iSearchHistoryManagerLJIIL = LJIIL();
                List<SearchHistory> listLIZJ2 = iSearchHistoryManagerLJIIL.LIZJ();
                Intrinsics.checkNotNullExpressionValue(listLIZJ2, "getSearchHistory(...)");
                for (SearchHistory searchHistory3 : listLIZJ2) {
                    if (TextUtils.equals(searchHistory3.LIZLLL(), searchHistory.LIZLLL())) {
                        iSearchHistoryManagerLJIIL.LIZIZ(searchHistory3);
                    }
                }
            }
        }
    }

    public static boolean LIZJ(SearchHistory searchHistory, String str) {
        List<String> listLJ = searchHistory.LJ();
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJIILIIL(ISearchHistoryManager iSearchHistoryManager, SearchEnterParam searchEnterParam) {
        if (iSearchHistoryManager instanceof LifeMallSearchHistoryManager) {
            INSTANCE.getClass();
            if (!LJIILJJIL(searchEnterParam)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static List LJIIZILJ(SearchHistory searchHistory, String source) {
        List<String> arrayList;
        LifeMallSearchHistoryManager lifeMallSearchHistoryManager;
        SearchHistory searchHistoryLJJIII;
        Intrinsics.checkNotNullParameter(searchHistory, "searchHistory");
        Intrinsics.checkNotNullParameter(source, "source");
        ISearchHistoryManager iSearchHistoryManagerLJIIJJI = LJIIJJI();
        if (!(iSearchHistoryManagerLJIIJJI instanceof LifeMallSearchHistoryManager) || (lifeMallSearchHistoryManager = (LifeMallSearchHistoryManager) iSearchHistoryManagerLJIIJJI) == null || (searchHistoryLJJIII = lifeMallSearchHistoryManager.LJJIII(searchHistory)) == null || (arrayList = searchHistoryLJJIII.LJ()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(source)) {
            arrayList.remove(source);
        }
        arrayList.add(0, source);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public static void LIZ(final String enterSearchFrom, final SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(enterSearchFrom, "enterSearchFrom");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = param.getKeyword();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if (C1162430gFK.LIZ((String) objectRef.element)) {
            return;
        }
        if (!TextUtils.isEmpty(param.getEnterMethod())) {
            param.getEnterMethod();
        } else {
            param.getSearchFrom();
        }
        if (!zIsGuestMode) {
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils$checkAndRecordGoodsSearchHistory$1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String keyword;
                    Intrinsics.checkNotNullExpressionValue(param.getKeywordList(), "getKeywordList(...)");
                    if ((!r1.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(param.getBaseKeyword())) {
                        keyword = param.getBaseKeyword();
                    } else if (!TextUtils.isEmpty(param.getKeyword())) {
                        keyword = param.getKeyword();
                    } else {
                        keyword = objectRef.element;
                    }
                    if (!TextUtils.isEmpty(keyword)) {
                        SearchHistoryUtils searchHistoryUtils = SearchHistoryUtils.INSTANCE;
                        Intrinsics.checkNotNull(keyword);
                        SearchResultParam searchResultParam = param;
                        String str = enterSearchFrom;
                        searchHistoryUtils.getClass();
                        SearchHistoryUtils.LJIIJ().LJI(SearchHistoryUtils.LIZLLL(keyword, searchResultParam, str, SearchHistoryUtils.LJIIJ()));
                    }
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }

    public static void LIZIZ(final SearchResultParam param, final String enterSearchFrom, final String source) {
        String searchFrom;
        String skipHistoryWordStoreEnterMethod;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(enterSearchFrom, "enterSearchFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        final String keyword = param.getKeyword();
        if (param.getDeepThink() == 1) {
            return;
        }
        if (SearchHistoryCompleteIsolationExp.LIZ() && (Intrinsics.areEqual(source, "aweme_general_with_goods_middle") || Intrinsics.areEqual(source, "aweme_poi_with_goods_middle"))) {
            return;
        }
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if (C1162430gFK.LIZ(keyword)) {
            return;
        }
        if (!TextUtils.isEmpty(param.getEnterMethod())) {
            searchFrom = param.getEnterMethod();
        } else {
            searchFrom = param.getSearchFrom();
        }
        SearchEnterParam searchEnterParam = param.getSearchEnterParam();
        String skipHistoryWordStoreEnterMethod2 = null;
        if (searchEnterParam != null) {
            skipHistoryWordStoreEnterMethod = searchEnterParam.getSkipHistoryWordStoreEnterMethod();
        } else {
            skipHistoryWordStoreEnterMethod = null;
        }
        if (!TextUtils.isEmpty(skipHistoryWordStoreEnterMethod)) {
            SearchEnterParam searchEnterParam2 = param.getSearchEnterParam();
            if (searchEnterParam2 != null) {
                skipHistoryWordStoreEnterMethod2 = searchEnterParam2.getSkipHistoryWordStoreEnterMethod();
            }
            if (Intrinsics.areEqual(skipHistoryWordStoreEnterMethod2, searchFrom)) {
                return;
            }
        }
        if (!zIsGuestMode) {
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils$checkAndRecordPoiSearchHistory$1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String keyword2;
                    Intrinsics.checkNotNullExpressionValue(param.getKeywordList(), "getKeywordList(...)");
                    if ((!r1.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(param.getBaseKeyword())) {
                        keyword2 = param.getBaseKeyword();
                    } else if (!TextUtils.isEmpty(param.getKeyword())) {
                        keyword2 = param.getKeyword();
                    } else {
                        keyword2 = keyword;
                    }
                    if (!TextUtils.isEmpty(keyword2)) {
                        SearchHistoryUtils searchHistoryUtils = SearchHistoryUtils.INSTANCE;
                        Intrinsics.checkNotNull(keyword2);
                        SearchResultParam searchResultParam = param;
                        String str = enterSearchFrom;
                        searchHistoryUtils.getClass();
                        ISearchHistoryManager iSearchHistoryManagerLJIIJJI = SearchHistoryUtils.LJIIJJI();
                        String str2 = source;
                        SearchHistory searchHistoryLIZLLL = SearchHistoryUtils.LIZLLL(keyword2, searchResultParam, str, iSearchHistoryManagerLJIIJJI);
                        searchHistoryUtils.getClass();
                        searchHistoryLIZLLL.LJIJI(SearchHistoryUtils.LJIIZILJ(searchHistoryLIZLLL, str2));
                        SearchHistoryUtils.LJIIJJI().LJI(searchHistoryLIZLLL);
                        if (SearchMiddleSupportMultiTabsExp.LIZ() && !SearchHistoryCompleteIsolationExp.LIZ() && C1168140gOX.LJIIJJI(param.getSearchEnterParam())) {
                            SearchResultParam searchResultParam2 = param;
                            String str3 = enterSearchFrom;
                            ISearchHistoryManager iSearchHistoryManagerLJIIL = SearchHistoryUtils.LJIIL();
                            String str4 = source;
                            SearchHistory searchHistoryLIZLLL2 = SearchHistoryUtils.LIZLLL(keyword2, searchResultParam2, str3, iSearchHistoryManagerLJIIL);
                            searchHistoryUtils.getClass();
                            searchHistoryLIZLLL2.LJIJI(SearchHistoryUtils.LJIIZILJ(searchHistoryLIZLLL2, str4));
                            SearchHistoryUtils.LJIIL().LJI(searchHistoryLIZLLL2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }

    public static SearchHistory LIZLLL(String str, SearchResultParam searchResultParam, String str2, ISearchHistoryManager iSearchHistoryManager) {
        String extra;
        SearchHistory searchHistory = new SearchHistory(str, 0);
        String authorId = null;
        if (TextUtils.equals(str2, "others_homepage")) {
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam != null) {
                authorId = searchEnterParam.getAuthorId();
            }
            searchHistory.LJIL(authorId);
        }
        if (!(iSearchHistoryManager instanceof PersonalSearchHistoryManager)) {
            String searchFrom = searchResultParam.getSearchFrom();
            if (searchFrom == null) {
                searchFrom = "normal_search";
            }
            searchHistory.LJIJJLI(searchFrom);
        }
        String wordType = searchResultParam.getWordType();
        if (wordType == null) {
            wordType = "";
        }
        searchHistory.LJJIFFI(wordType);
        SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
        if (searchEnterParam2 != null && (extra = searchEnterParam2.getExtra()) != null) {
            String strOptString = new JSONObject(extra).optString("recommend_word_type");
            Intrinsics.checkNotNull(strOptString);
            if (StringsKt__StringsKt.isBlank(strOptString)) {
                SearchWordTypeManager.LIZLLL(str);
            }
            return searchHistory;
        }
        SearchWordTypeManager.LIZLLL(str);
        return searchHistory;
    }

    public final void LJIILL(ISearchHistoryManager currentModel, SearchEnterParam searchEnterParam, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(currentModel, "currentModel");
        if (searchEnterParam == null) {
            if (!((Boolean) SearchHistoryGetOptSettings.LIZ.getValue()).booleanValue()) {
                C1181120gjT.LIZLLL(FunctoolsKt.LIZIZ(this), "sync delete: enterParam is null");
                return;
            }
        } else {
            str2 = searchEnterParam.getEnterSearchFrom();
            str3 = searchEnterParam.getSearchStyle();
        }
        if (SearchHistoryCompleteIsolationExp.LIZ()) {
            int iLIZLLL = SearchHistoryManager.LIZLLL(str2, str3, str, searchEnterParam);
            if (iLIZLLL == 1) {
                LJ(LJIIIZ());
                return;
            }
            if (iLIZLLL == 11) {
                List<SearchHistory> listLIZJ = LJIIL().LIZJ();
                Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
                for (SearchHistory searchHistory : listLIZJ) {
                    SearchHistoryUtils searchHistoryUtils = INSTANCE;
                    Intrinsics.checkNotNull(searchHistory);
                    searchHistoryUtils.getClass();
                    LJIIIIZZ(searchHistory);
                }
                return;
            }
            if (!(currentModel instanceof LifeMallSearchHistoryManager)) {
                return;
            }
            LJFF(currentModel);
            return;
        }
        if (SearchHistoryManager.LIZLLL(str2, str3, null, null) == 1) {
            LJ(LJIIIZ());
        } else {
            if (!(currentModel instanceof LifeMallSearchHistoryManager)) {
                return;
            }
            LJFF(currentModel);
        }
    }

    public final void LJIILLIIL(ISearchHistoryManager currentModel, SearchEnterParam searchEnterParam, String str, String keyword, String str2, String str3) {
        Intrinsics.checkNotNullParameter(currentModel, "currentModel");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (searchEnterParam == null) {
            if (!((Boolean) SearchHistoryGetOptSettings.LIZ.getValue()).booleanValue()) {
                C1181120gjT.LIZLLL(FunctoolsKt.LIZIZ(this), "sync delete: enterParam is null");
                return;
            }
        } else {
            str2 = searchEnterParam.getEnterSearchFrom();
            str3 = searchEnterParam.getSearchStyle();
        }
        List<SearchHistory> listLIZJ = currentModel.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        SearchHistory searchHistory = null;
        for (SearchHistory searchHistory2 : listLIZJ) {
            if (Intrinsics.areEqual(searchHistory2.LIZLLL(), keyword)) {
                searchHistory = searchHistory2;
            }
        }
        if (searchHistory == null) {
            C1181120gjT.LIZLLL(FunctoolsKt.LIZIZ(this), "sync delete: current history is null");
            return;
        }
        if (SearchHistoryCompleteIsolationExp.LIZ()) {
            int iLIZLLL = SearchHistoryManager.LIZLLL(str2, str3, str, searchEnterParam);
            if (iLIZLLL == 1) {
                LJI(searchHistory);
                return;
            } else if (iLIZLLL == 11) {
                LJIIIIZZ(searchHistory);
                return;
            } else {
                if (!(currentModel instanceof LifeMallSearchHistoryManager)) {
                    return;
                }
                LJII(searchHistory);
                return;
            }
        }
        if (SearchHistoryManager.LIZLLL(str2, str3, null, null) == 1) {
            LJI(searchHistory);
        } else {
            if (!(currentModel instanceof LifeMallSearchHistoryManager)) {
                return;
            }
            LJII(searchHistory);
        }
    }
}
