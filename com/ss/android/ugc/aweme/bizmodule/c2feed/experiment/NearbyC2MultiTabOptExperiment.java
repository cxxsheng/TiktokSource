package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C983940bbR;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_c2_multi_tab_opt")
/* loaded from: classes17.dex */
public final class NearbyC2MultiTabOptExperiment {

    @Group(isDefault = true, value = "使用优化策略")
    public static final C983940bbR LIZ = new C983940bbR(true, false, 10, false, true, false, false, false, false, null, false, null, false);
    public static final ArrayList<FeedTabInfo> LIZIZ;
    public static final Lazy LIZJ;

    public static C983940bbR LIZJ() {
        return (C983940bbR) LIZJ.getValue();
    }

    public static boolean LIZLLL() {
        return LIZJ().LJIIIIZZ();
    }

    static {
        String str;
        ArrayList<FeedTabInfo> arrayList = new ArrayList<>();
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            str = "推荐";
        } else {
            str = "热门";
        }
        arrayList.add(new FeedTabInfo(0, str, null, null, false, true, false, null, null));
        arrayList.add(new FeedTabInfo(10001, "美食", null, null, false, true, false, null, null));
        arrayList.add(new FeedTabInfo(BuildConfig.VERSION_CODE, "玩乐", null, null, false, true, false, null, null));
        arrayList.add(new FeedTabInfo(10003, "出游", null, null, false, true, false, null, null));
        arrayList.add(new FeedTabInfo(10005, "亲子", null, null, false, true, false, null, null));
        arrayList.add(new FeedTabInfo(10006, "运动", null, null, false, true, false, null, null));
        LIZIZ = arrayList;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(297));
    }

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (LIZJ().LIZ()) {
            if (pageType == NearbyPageType.TAB_GROUP_BUY || pageType == NearbyPageType.PAGE_GROUP_BUY) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (LIZJ().LIZIZ() && pageType == NearbyPageType.TAB_GROUP_BUY) {
            return true;
        }
        return false;
    }

    public static boolean LJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (LIZJ().LJIIJJI() && pageType == NearbyPageType.TAB_GROUP_BUY) {
            return true;
        }
        return false;
    }
}
