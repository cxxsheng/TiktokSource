package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient;

import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchMixAmbientAdapter;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class PoiSearchAmbientModuleFactory implements IModule.IFactory {
    public static volatile PoiSearchAmbientModuleFactory LIZ;

    public static PoiSearchAmbientModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiSearchAmbientModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiSearchAmbientModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "poi";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "ambient";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final SearchAmbientConfig searchAmbientConfig;
        if (obj instanceof SearchAmbientConfig) {
            searchAmbientConfig = (SearchAmbientConfig) obj;
        } else {
            searchAmbientConfig = null;
        }
        return new SearchAmbientModule(searchAmbientConfig) { // from class: X.0Z4E
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule, X.InterfaceC900500ZEf
            public final void LJJL(SearchBackgroundConfig searchBackgroundConfig, boolean z, boolean z2, boolean z3) {
                SearchResultParam searchResultParamLJIIIZ;
                SearchEnterParam searchEnterParam;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null && (searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam()) != null && searchEnterParam.isLife7Page() == 1) {
                    return;
                }
                super.LJJL(searchBackgroundConfig, z, z2, z3);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule
            public final C0ZIH J0(RecyclerViewAbstract rvAbstract, InterfaceC899590ZAs interfaceC899590ZAs, C0ZCK c0zck, SearchScrollViewController controller, Function1<? super Integer, ? extends AbstractC887460Ykv<?>> findCardByPosition) {
                Intrinsics.checkNotNullParameter(rvAbstract, "rvAbstract");
                Intrinsics.checkNotNullParameter(controller, "controller");
                Intrinsics.checkNotNullParameter(findCardByPosition, "findCardByPosition");
                return new SearchMixAmbientAdapter(rvAbstract, interfaceC899590ZAs, c0zck, controller) { // from class: X.0Z3s
                    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchMixAmbientAdapter, X.C0ZIH
                    public final int getFirstVisibleItemPosition() {
                        return this.LIZ.getFirstVisibleItemPosition();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(rvAbstract, interfaceC899590ZAs, c0zck, controller, null);
                        Intrinsics.checkNotNullParameter(rvAbstract, "rvAbstract");
                        Intrinsics.checkNotNullParameter(controller, "scrollViewController");
                    }
                };
            }
        };
    }
}
