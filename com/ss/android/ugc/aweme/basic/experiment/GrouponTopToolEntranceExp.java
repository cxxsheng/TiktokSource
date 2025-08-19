package com.ss.android.ugc.aweme.basic.experiment;

import X.C0GAL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.DefaultPoiSearchBarFlavorServiceImpl;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("life_top_tool_entrance_exp")
/* loaded from: classes17.dex */
public final class GrouponTopToolEntranceExp {

    @Group(isDefault = true, value = "线上，对照组")
    public static final TopToolConfig LIZ = new TopToolConfig(false, false, false);
    public static final Lazy LIZIZ;

    static {
        new TopToolConfig(true, true, false);
        new TopToolConfig(true, false, false);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(155));
    }

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (((TopToolConfig) LIZIZ.getValue()).getMoveCityEntrance() && LIZIZ(pageType)) {
            DefaultPoiSearchBarFlavorServiceImpl.LJI().LIZIZ(pageType);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ(NearbyPageType pageType) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        int i = C0GAL.LIZ[pageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                zBooleanValue = false;
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.valueOf(((TopToolConfig) LIZIZ.getValue()).getPageGrouponEnable());
                }
                zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            }
        } else {
            zBooleanValue = true;
        }
        if (!((TopToolConfig) LIZIZ.getValue()).getTopTools() || !zBooleanValue) {
            return false;
        }
        return true;
    }
}
