package com.ss.android.ugc.aweme.search.mob;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;

/* loaded from: classes15.dex */
public interface ISearchCommonMobParamProvider {
    SearchCommonMobParam LIZ();

    Map<String, Object> LIZIZ();

    ConcurrentHashMap<Integer, SearchCommonMobParam> LIZJ();

    @Deprecated(message = "使用setMobParamByTabType方法")
    void LIZLLL(int i, SearchCommonMobParam searchCommonMobParam);

    void LJ(int i);

    boolean LJFF(String str);

    SearchCommonMobParam LJI(String str);

    @Deprecated(message = "使用getMobParamByTabType方法")
    SearchCommonMobParam LJII(int i);

    int LJJIJIIJIL();

    void clearParams();

    SearchCommonMobParam getMobParamByTabType(String str);

    void setMobParamByTabType(String str, SearchCommonMobParam searchCommonMobParam);
}
