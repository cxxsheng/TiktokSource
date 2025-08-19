package com.ss.android.ugc.aweme.homepage.landing.listen;

import X.C1BSE;
import X.InterfaceC2209351BSg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes42.dex */
public final class HomePageTabsOnSelectDelegte implements IHomePageTabsChangeService {
    public final String LIZ = "HomePageTabsOnSelectDelegte";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(349));

    public static HomePageTabsOnSelectDelegte LIZIZ() {
        return new HomePageTabsOnSelectDelegte();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService
    public final void removeAllHomePageTabsChangeListener() {
        HomePageTabsOnSelectManager homePageTabsOnSelectManager = (HomePageTabsOnSelectManager) this.LIZIZ.getValue();
        if (homePageTabsOnSelectManager != null) {
            homePageTabsOnSelectManager.LIZ();
        }
    }

    public static IHomePageTabsChangeService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageTabsChangeService.class, false);
        if (serviceFromMap != null) {
            return (IHomePageTabsChangeService) serviceFromMap;
        }
        return new HomePageTabsOnSelectDelegte();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService
    public final void registerHomePageTabsChangeListener(final Function1<? super String, Unit> function1) {
        HomePageTabsOnSelectManager homePageTabsOnSelectManager = (HomePageTabsOnSelectManager) this.LIZIZ.getValue();
        if (homePageTabsOnSelectManager != null) {
            homePageTabsOnSelectManager.LIZIZ(null, null, new InterfaceC2209351BSg() { // from class: X.1BT0
                @Override // X.InterfaceC2209351BSg
                public final void LIZ(String str) {
                    Function1<String, Unit> function12;
                    String str2 = this.LIZ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSelect tabid = ");
                    sb.append(str);
                    C1BSE.LIZ(str2, StringBuilderCache.release(sb));
                    if (str != null && str.length() != 0 && (function12 = function1) != null) {
                        function12.invoke(str);
                    }
                }
            });
        } else {
            C1BSE.LIZ(this.LIZ, "registerHomePageTabsChangeListener fail");
        }
    }
}
