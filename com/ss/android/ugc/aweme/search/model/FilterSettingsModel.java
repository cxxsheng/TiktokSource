package com.ss.android.ugc.aweme.search.model;

import X.C1165780gKj;
import X.InterfaceC899920ZBz;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.search.filter.SearchPublishTime;
import com.ss.android.ugc.aweme.search.filter.SearchSortType;
import com.ss.android.ugc.aweme.utils.SearchJsDataProvider;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterSettingsModel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(773));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(774));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(772));

    public static Map LIZIZ() {
        return (Map) LIZIZ.getValue();
    }

    public static void LIZ() {
        long jLongValue;
        for (Object tabType : LIZIZ().keySet()) {
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            List list = (List) LIZIZ().get(tabType);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC899920ZBz interfaceC899920ZBz = (InterfaceC899920ZBz) ((Reference) it.next()).get();
                    if (interfaceC899920ZBz != null) {
                        Long l = (Long) ((Map) LIZJ.getValue()).get(tabType);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        interfaceC899920ZBz.LIZ(jLongValue, true);
                    }
                }
            }
        }
    }

    public static boolean LIZLLL(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (((List) ((Map) LIZ.getValue()).get(tabType)) != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    public static List LIZJ(int i) {
        boolean z;
        String str;
        boolean z2;
        String strLJ = C1165780gKj.LJ(i);
        Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
        List listListOf = (List) ((Map) LIZ.getValue()).get(strLJ);
        if (listListOf == null) {
            Lazy lazy = SearchJsDataProvider.LIZ;
            PoiClassFilterOptionStruct[] poiClassFilterOptionStructArr = new PoiClassFilterOptionStruct[2];
            PoiClassFilterOptionStruct poiClassFilterOptionStruct = new PoiClassFilterOptionStruct();
            poiClassFilterOptionStruct.title = (String) ((List) SearchJsDataProvider.LIZ.getValue()).get(0);
            poiClassFilterOptionStruct.name = "sort_type";
            poiClassFilterOptionStruct.logName = "by_top";
            poiClassFilterOptionStruct.defaultIndex = 0;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) SearchJsDataProvider.LIZJ.getValue()).iterator();
            int i2 = 0;
            while (true) {
                String str2 = "";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PoiOptionStruct poiOptionStruct = new PoiOptionStruct();
                String value = ((SearchSortType) next).getValue();
                poiOptionStruct.value = value;
                if (i2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                poiOptionStruct.isSelected = z2;
                if (i2 == 0) {
                    poiOptionStruct.isDefault = true;
                }
                poiOptionStruct.setName((String) ((List) SearchJsDataProvider.LIZIZ.getValue()).get(i2));
                if (Intrinsics.areEqual(value, SearchSortType.SORT_GENERAL.getValue())) {
                    str2 = "top_all";
                } else if (Intrinsics.areEqual(value, SearchSortType.SORT_PUBLISH_TIME.getValue())) {
                    str2 = "top_likes";
                } else if (Intrinsics.areEqual(value, SearchSortType.SORT_DIGG.getValue())) {
                    str2 = "top_time";
                }
                poiOptionStruct.logValue = str2;
                poiOptionStruct.type = 1;
                arrayList.add(poiOptionStruct);
                i2 = i3;
            }
            poiClassFilterOptionStruct.optionStructList = arrayList;
            poiClassFilterOptionStructArr[0] = poiClassFilterOptionStruct;
            PoiClassFilterOptionStruct poiClassFilterOptionStruct2 = new PoiClassFilterOptionStruct();
            poiClassFilterOptionStruct2.title = (String) ((List) SearchJsDataProvider.LIZ.getValue()).get(1);
            poiClassFilterOptionStruct2.name = "publish_time";
            poiClassFilterOptionStruct2.logName = "by_time";
            poiClassFilterOptionStruct2.defaultIndex = 0;
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            for (Object obj : (List) SearchJsDataProvider.LJ.getValue()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PoiOptionStruct poiOptionStruct2 = new PoiOptionStruct();
                String value2 = ((SearchPublishTime) obj).getValue();
                poiOptionStruct2.value = value2;
                if (i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                poiOptionStruct2.isSelected = z;
                if (i4 == 0) {
                    poiOptionStruct2.isDefault = true;
                }
                poiOptionStruct2.setName((String) ((List) SearchJsDataProvider.LIZLLL.getValue()).get(i4));
                if (Intrinsics.areEqual(value2, SearchPublishTime.LIMIT_NO.getValue())) {
                    str = "time_all";
                } else if (Intrinsics.areEqual(value2, SearchPublishTime.LIMIT_ONE.getValue())) {
                    str = "within_day";
                } else if (Intrinsics.areEqual(value2, SearchPublishTime.LIMIT_SEVEN.getValue())) {
                    str = "within_week";
                } else if (!Intrinsics.areEqual(value2, SearchPublishTime.LIMIT_HALF_YEAR.getValue())) {
                    str = "";
                } else {
                    str = "within_half_year";
                }
                poiOptionStruct2.logValue = str;
                poiOptionStruct2.type = 0;
                arrayList2.add(poiOptionStruct2);
                i4 = i5;
            }
            poiClassFilterOptionStruct2.optionStructList = arrayList2;
            poiClassFilterOptionStructArr[1] = poiClassFilterOptionStruct2;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) poiClassFilterOptionStructArr);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listListOf.iterator();
        while (it2.hasNext()) {
            PoiClassFilterOptionStruct poiClassFilterOptionStructCopySelf = ((PoiClassFilterOptionStruct) it2.next()).copySelf();
            Intrinsics.checkNotNullExpressionValue(poiClassFilterOptionStructCopySelf, "copySelf(...)");
            arrayList3.add(poiClassFilterOptionStructCopySelf);
        }
        return arrayList3;
    }

    public static void LJ(int i, long j, List settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        String strLJ = C1165780gKj.LJ(i);
        Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
        ((Map) LIZ.getValue()).put(strLJ, settings);
        ((Map) LIZJ.getValue()).put(strLJ, Long.valueOf(j));
        List list = (List) LIZIZ().get(strLJ);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC899920ZBz interfaceC899920ZBz = (InterfaceC899920ZBz) ((Reference) it.next()).get();
                if (interfaceC899920ZBz != null) {
                    interfaceC899920ZBz.LIZ(j, false);
                }
            }
        }
    }
}
