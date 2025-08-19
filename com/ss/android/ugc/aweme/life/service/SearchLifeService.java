package com.ss.android.ugc.aweme.life.service;

import X.C1168000gOJ;
import X.C1176630gcE;
import X.C1176660gcH;
import X.C1177580gdl;
import X.C1178060geX;
import X.C1186500gs9;
import X.C1186980gsv;
import X.InterfaceC1176720gcN;
import X.InterfaceC1187200gtH;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.model.patch.PoiPatchDataCenter;
import com.ss.android.ugc.aweme.discover.preload.LifePagePreloadManager;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediatePoiLifeMallFragment;
import com.ss.android.ugc.aweme.partshow.helper.delegate.SearchPartShowLifeFullScreenDelegate;
import com.ss.android.ugc.aweme.search.abtest.settings.LifeMallSearchSettings;
import com.ss.android.ugc.aweme.search.life.api.ISearchLifeService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchLifeService implements ISearchLifeService {
    public static volatile SearchLifeService LIZ;

    public static SearchLifeService LJIIJJI() {
        if (LIZ == null) {
            synchronized (SearchLifeService.class) {
                if (LIZ == null) {
                    LIZ = new SearchLifeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final LifeMallSearchSettings LIZ() {
        return LifeMallSearchSettings.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final C1168000gOJ LIZIZ() {
        return C1168000gOJ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final PoiSearchPrefetchStrategy LJFF() {
        return PoiSearchPrefetchStrategy.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0gs9] */
    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final C1186500gs9 LIZLLL() {
        return new InterfaceC1187200gtH() { // from class: X.0gs9
            @Override // X.InterfaceC1187200gtH
            public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return C1186520gsB.LIZ(parent);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0gsv] */
    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final C1186980gsv LJIIIIZZ() {
        return new InterfaceC1187200gtH() { // from class: X.0gsv
            @Override // X.InterfaceC1187200gtH
            public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return C1186990gsw.LIZ(parent);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final LifePagePreloadManager LJI() {
        return LifePagePreloadManager.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final PoiPatchDataCenter LJIIIZ() {
        PoiPatchDataCenter.Companion.getClass();
        return PoiPatchDataCenter.instance$delegate.getValue();
    }

    public static ISearchLifeService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchLifeService.class, false);
        if (serviceFromMap != null) {
            return (ISearchLifeService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final boolean LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof ContainerIntermediatePoiLifeMallFragment;
    }

    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    public final List<InterfaceC1176720gcN> LIZJ(FragmentActivity activity, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        return CollectionsKt__CollectionsKt.mutableListOf(new C1178060geX(activity, searchEnterParam), new C1177580gdl(activity), new C1176660gcH(activity), new SearchPartShowLifeFullScreenDelegate(activity, searchEnterParam), new C1176630gcE(activity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0136  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.search.life.api.ISearchLifeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Context r20, com.ss.android.ugc.aweme.search.model.SearchEnterParam r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.life.service.SearchLifeService.LJ(android.content.Context, com.ss.android.ugc.aweme.search.model.SearchEnterParam, kotlin.jvm.functions.Function1):void");
    }
}
