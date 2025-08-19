package com.ss.android.ugc.aweme.discover.model.suggest;

import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SugGoodsKt {
    public static final String LIZLLL(SearchSugEntity searchSugEntity) {
        Intrinsics.checkNotNullParameter(searchSugEntity, "<this>");
        if (LIZJ(searchSugEntity)) {
            return "enrich_ecom_sug_text";
        }
        if (LIZIZ(searchSugEntity)) {
            return "enrich_ecom_sug_cap";
        }
        return "normal_sug";
    }

    public static final boolean LIZ(SearchSugEntity searchSugEntity) {
        Integer ecomProductSug;
        SugExtraInfo sugExtraInfoLJ;
        EntryType entryType;
        Integer type;
        Intrinsics.checkNotNullParameter(searchSugEntity, "<this>");
        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
        if (sugExtraInfoLJ2 != null && (ecomProductSug = sugExtraInfoLJ2.getEcomProductSug()) != null && ecomProductSug.intValue() == 1 && (sugExtraInfoLJ = searchSugEntity.LJ()) != null && (entryType = sugExtraInfoLJ.getEntryType()) != null && (type = entryType.getType()) != null && type.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(SearchSugEntity searchSugEntity) {
        Integer ecomProductSug;
        EntryType entryType;
        Integer type;
        EntryType entryType2;
        Integer type2;
        Intrinsics.checkNotNullParameter(searchSugEntity, "<this>");
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null && (ecomProductSug = sugExtraInfoLJ.getEcomProductSug()) != null && ecomProductSug.intValue() == 1) {
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            if (sugExtraInfoLJ2 != null && (entryType2 = sugExtraInfoLJ2.getEntryType()) != null && (type2 = entryType2.getType()) != null && type2.intValue() == 1) {
                return true;
            }
            SugExtraInfo sugExtraInfoLJ3 = searchSugEntity.LJ();
            if (sugExtraInfoLJ3 != null && (entryType = sugExtraInfoLJ3.getEntryType()) != null && (type = entryType.getType()) != null && type.intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(SearchSugEntity searchSugEntity) {
        Integer ecomProductSug;
        SugExtraInfo sugExtraInfoLJ;
        EntryType entryType;
        Integer type;
        Intrinsics.checkNotNullParameter(searchSugEntity, "<this>");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            if (sugExtraInfoLJ2 != null && (ecomProductSug = sugExtraInfoLJ2.getEcomProductSug()) != null && ecomProductSug.intValue() == 1 && (sugExtraInfoLJ = searchSugEntity.LJ()) != null && (entryType = sugExtraInfoLJ.getEntryType()) != null && (type = entryType.getType()) != null && type.intValue() == 1) {
                return true;
            }
            return false;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }
}
