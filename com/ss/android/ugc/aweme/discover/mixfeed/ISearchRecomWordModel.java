package com.ss.android.ugc.aweme.discover.mixfeed;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchState;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public interface ISearchRecomWordModel {
    void Eh1(int i);

    void IA(Observer<RecomWordData> observer);

    void Oo0();

    void eU0(Function1<? super Boolean, Unit> function1);

    void f70(int i);

    void fetchData(Aweme aweme, SearchResultParam searchResultParam, int i, TrendingSource trendingSource, int i2, int i3, Object obj, Map<String, Object> map, boolean z, Integer num, String str, Integer num2);

    void uR0();

    void wj(Function1<? super RecomWordFetchState, Unit> function1);

    void xp(Observer<RecomWordFetchState> observer);

    public static final class DefaultImpls {
        public static /* synthetic */ void fetchData$default(ISearchRecomWordModel iSearchRecomWordModel, Aweme aweme, SearchResultParam searchResultParam, int i, TrendingSource trendingSource, int i2, int i3, Object obj, Map map, boolean z, Integer num, String str, Integer num2, int i4, Object obj2) {
            String str2 = str;
            Integer num3 = num;
            boolean z2 = z;
            Map map2 = map;
            Object obj3 = obj;
            if (obj2 == null) {
                Integer num4 = null;
                if ((i4 & 64) != 0) {
                    obj3 = null;
                }
                if ((i4 & 128) != 0) {
                    map2 = null;
                }
                if ((i4 & 256) != 0) {
                    z2 = false;
                }
                if ((i4 & 512) != 0) {
                    num3 = null;
                }
                if ((i4 & 1024) != 0) {
                    str2 = null;
                }
                if ((i4 & 2048) == 0) {
                    num4 = num2;
                }
                iSearchRecomWordModel.fetchData(aweme, searchResultParam, i, trendingSource, i2, i3, obj3, map2, z2, num3, str2, num4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchData");
        }
    }
}
