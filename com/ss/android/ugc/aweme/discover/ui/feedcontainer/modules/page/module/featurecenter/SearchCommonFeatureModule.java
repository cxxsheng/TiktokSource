package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter;

import X.AbstractC887860YlZ;
import X.C0Z4H;
import X.C0ZHL;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.IFeaturePool;
import com.ss.android.ugc.aweme.search.smart.common.SearchSmartServiceImpl;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchCommonFeatureModule extends BaseModule {
    public C0Z4H<C898510Z6o> d;
    public InterfaceC891850Ys0<?> e;
    public int f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0;
        String strLJIIJ;
        IFeatureCenter featureCenter;
        IFeaturePool commonFeaturePool;
        super.onDetach();
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (c0zhlB0 = B0()) != null && (strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0)) != null && (featureCenter = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity).getFeatureCenter(strLJIIJ)) != null && (commonFeaturePool = featureCenter.getCommonFeaturePool()) != null) {
            commonFeaturePool.removeFeatureProvider(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"list_status", "search_id", "search_source", "enter_from", "loadmore_cnt", "lag_info", "slide_info"}));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        Object next2;
        Object next3;
        String strLJIIJ;
        IFeatureCenter featureCenter;
        IFeaturePool commonFeaturePool;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        Object obj = null;
        if (fragmentActivity != null && (strLJIIJ = C897930Z4i.LJIIJ(moduleContext)) != null && (featureCenter = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity).getFeatureCenter(strLJIIJ)) != null && (commonFeaturePool = featureCenter.getCommonFeaturePool()) != null) {
            commonFeaturePool.addFeatureProvider(MapsKt__MapsKt.mapOf(TuplesKt.to("search_id", new ALambdaS857S0100000_26(moduleContext, 171)), TuplesKt.to("search_source", new ALambdaS857S0100000_26(this, 172)), TuplesKt.to("lag_info", new ALambdaS857S0100000_26(moduleContext, 173)), TuplesKt.to("slide_info", new ALambdaS857S0100000_26(moduleContext, 174)), TuplesKt.to("enter_from", new ALambdaS852S0100000_21(moduleContext, 660)), TuplesKt.to("loadmore_cnt", new ALambdaS857S0100000_26(this, 175)), TuplesKt.to("keyword", new ALambdaS857S0100000_26(moduleContext, 176))));
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z = next instanceof AbstractC887860YlZ;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        this.d = (C0Z4H) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof InterfaceC891850Ys0) {
            obj = next3;
        }
        this.e = (InterfaceC891850Ys0) obj;
        C0Z4H<C898510Z6o> c0z4h = this.d;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 31));
        }
    }
}
