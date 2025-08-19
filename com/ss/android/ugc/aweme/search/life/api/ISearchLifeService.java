package com.ss.android.ugc.aweme.search.life.api;

import X.C1168000gOJ;
import X.C1186500gs9;
import X.C1186980gsv;
import X.InterfaceC1176720gcN;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.patch.PoiPatchDataCenter;
import com.ss.android.ugc.aweme.discover.preload.LifePagePreloadManager;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy;
import com.ss.android.ugc.aweme.search.abtest.settings.LifeMallSearchSettings;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public interface ISearchLifeService {
    LifeMallSearchSettings LIZ();

    C1168000gOJ LIZIZ();

    List<InterfaceC1176720gcN> LIZJ(FragmentActivity fragmentActivity, SearchEnterParam searchEnterParam);

    C1186500gs9 LIZLLL();

    void LJ(Context context, SearchEnterParam searchEnterParam, Function1<? super String, Unit> function1);

    PoiSearchPrefetchStrategy LJFF();

    LifePagePreloadManager LJI();

    boolean LJII(Fragment fragment);

    C1186980gsv LJIIIIZZ();

    PoiPatchDataCenter LJIIIZ();
}
