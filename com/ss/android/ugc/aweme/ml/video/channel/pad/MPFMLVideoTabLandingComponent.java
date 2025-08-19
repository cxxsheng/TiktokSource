package com.ss.android.ugc.aweme.ml.video.channel.pad;

import X.C039G;
import X.C0O4K;
import X.C1DEO;
import X.C2203151B4k;
import X.InterfaceC23449090q;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MPFMLVideoTabLandingComponentExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.pad.MLVideoTabLandingConfigChangeListener$refreshCache$1;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class MPFMLVideoTabLandingComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final MLVideoTabLandingRouterListener a = new MLVideoTabLandingRouterListener();
    public final C2203151B4k b = new InterfaceC23449090q() { // from class: X.1B4k
        @Override // X.InterfaceC23449090q
        public final void LIZ(List<C1DEZ> strategyList) {
            Intrinsics.checkNotNullParameter(strategyList, "strategyList");
            if ((strategyList instanceof Collection) && strategyList.isEmpty()) {
                return;
            }
            Iterator<T> it = strategyList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1DEZ) it.next()).LJFF(), "homepage_mediumvideo")) {
                    Lazy lazy = CacheRepository.LIZ;
                    CacheRepository.LIZ().getClass();
                    if (BaseCacheRepository.LJ().getLong("last_response_time", -1L) != -1) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        CacheRepository.LIZ().getClass();
                        if (jCurrentTimeMillis - BaseCacheRepository.LJFF() <= MPFMLVideoTabLandingComponentExperiment.LIZ().LJ()) {
                            return;
                        }
                    }
                    PageMonitor.LJJIIZ = 1;
                    CacheRepository.LIZ().getClass();
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MLVideoTabLandingConfigChangeListener$refreshCache$1(null), 3, null);
                    return;
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFMLVideoTabLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ;
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ2;
        LifecycleOwner viewLifecycleOwner;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (MPFMLVideoTabLandingComponentExperiment.LIZ().LIZLLL() && (iHomePageRouteServiceLJIIIIZZ2 = HomePageRouteServiceImpl.LJIIIIZZ()) != null) {
                Fragment fragment = getFragment();
                if (fragment != null) {
                    viewLifecycleOwner = fragment.getViewLifecycleOwner();
                } else {
                    viewLifecycleOwner = null;
                }
                iHomePageRouteServiceLJIIIIZZ2.LJFF(viewLifecycleOwner, this.a);
            }
            if (MPFMLVideoTabLandingComponentExperiment.LIZ().LIZJ()) {
                C1DEO.LIZIZ.LIZ(this.b);
                return;
            }
            return;
        }
        if (i == 102) {
            if (MPFMLVideoTabLandingComponentExperiment.LIZ().LIZLLL() && (iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ()) != null) {
                iHomePageRouteServiceLJIIIIZZ.removeRouteListener(this.a);
            }
            if (MPFMLVideoTabLandingComponentExperiment.LIZ().LIZJ()) {
                C1DEO.LIZIZ.LIZIZ(this.b);
            }
        }
    }
}
