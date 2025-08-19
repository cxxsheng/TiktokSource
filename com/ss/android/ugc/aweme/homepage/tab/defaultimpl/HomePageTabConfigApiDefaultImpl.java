package com.ss.android.ugc.aweme.homepage.tab.defaultimpl;

import X.C1BXU;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class HomePageTabConfigApiDefaultImpl implements IHomePageTabConfigApi {
    public static volatile HomePageTabConfigApiDefaultImpl LIZ;

    public static HomePageTabConfigApiDefaultImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (HomePageTabConfigApiDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomePageTabConfigApiDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final void LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final void LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final void LJI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final C1BXU LIZLLL() {
        return new C1BXU("#FFFFFFFF", "#FF161823", "#99FFFFFF", "#99161823");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi
    public final C1BXU LJ() {
        return new C1BXU("#FFFFFFFF", "#FF161823", "#99FFFFFF", "#99161823");
    }

    public static IHomePageTabConfigApi LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageTabConfigApi.class, false);
        if (serviceFromMap != null) {
            return (IHomePageTabConfigApi) serviceFromMap;
        }
        return LJIIIIZZ();
    }
}
