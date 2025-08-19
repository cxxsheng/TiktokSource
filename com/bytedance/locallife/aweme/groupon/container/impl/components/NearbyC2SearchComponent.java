package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C012L;
import X.C1007020cCf;
import X.C1690660tzJ;
import X.C2401111IsM;
import X.C788130Up6;
import X.C861703Ie;
import X.C973600bKl;
import X.C976230bP0;
import X.C977960bRn;
import X.C979490bUG;
import X.C981220bX3;
import X.C984040bbb;
import X.C990460blx;
import X.InterfaceC973680bKt;
import X.InterfaceC975600bNz;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.InterfaceC982050bYO;
import X.InterfaceC987320bgt;
import X.InterfaceC987450bh6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponSearchRefreshInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.TopToolEntranceManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.DefaultPoiSearchBarFlavorServiceImpl;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordPrefetchExp;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2SearchComponent extends AbstractC981210bX2 {
    public FrameLayout i;
    public NearbyC2Search j;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        NearbyC2Search nearbyC2Search = this.j;
        if (nearbyC2Search != null) {
            nearbyC2Search.onDestroy();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        InterfaceC982050bYO interfaceC982050bYOLJI;
        Lazy lazy = GroupBuySearchInboxWordPrefetchExp.LIZ;
        if (GroupBuySearchInboxWordPrefetchExp.LIZ(this.a.getPageType())) {
            C990460blx c990460blx = this.d;
            C1007020cCf c1007020cCfMO = this.b.mO();
            InterfaceC973680bKt interfaceC973680bKt = this.a;
            InterfaceC981650bXk interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ();
            if (interfaceC981650bXkLIZ != null && (interfaceC982050bYOLJI = interfaceC981650bXkLIZ.LJI()) != null) {
                interfaceC982050bYOLJI.LIZ();
            }
            NearbyC2Search nearbyC2Search = new NearbyC2Search(c990460blx, null, c1007020cCfMO, interfaceC973680bKt);
            nearbyC2Search.LLJJIJIL(this.c.getContext());
            if (GrouponRefreshRefactorExp.LIZIZ()) {
                InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
                if (interfaceC975600bNzLJIIIIZZ != null) {
                    interfaceC975600bNzLJIIIIZZ.LIZ(nearbyC2Search.LLJJJJ());
                }
            } else {
                InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ2 = this.a.LJIIIIZZ();
                if (interfaceC975600bNzLJIIIIZZ2 != null) {
                    interfaceC975600bNzLJIIIIZZ2.LJI(nearbyC2Search.LLIZ());
                }
            }
            this.j = nearbyC2Search;
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.INIT_SEARCH, null, null, null, null, false, null, 1, 252), this.a.getPageType());
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        NearbyC2Search nearbyC2Search = this.j;
        if (nearbyC2Search != null) {
            nearbyC2Search.LLJLLL();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        NearbyC2Search nearbyC2Search = this.j;
        if (nearbyC2Search != null) {
            if (c1690660tzJ != null && c1690660tzJ.LIZ == 1) {
                return;
            }
            PoiSearchBar poiSearchBar = nearbyC2Search.g;
            if (poiSearchBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                poiSearchBar = null;
            }
            poiSearchBar.LJIIZILJ();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        NearbyC2Search nearbyC2Search = this.j;
        if (nearbyC2Search != null) {
            nearbyC2Search.onResume();
        }
        NearbyC2Search nearbyC2Search2 = this.j;
        if (nearbyC2Search2 != null) {
            nearbyC2Search2.LLJLIL(c1690660tzJ);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        NearbyC2Search nearbyC2Search = this.j;
        if (nearbyC2Search != null) {
            TopToolEntranceManager topToolEntranceManagerLLJL = nearbyC2Search.LLJL();
            if (topToolEntranceManagerLLJL != null && params.LIZ == NearbyPageLifecycleType.SIDE_BAR) {
                topToolEntranceManagerLLJL.LJFF = false;
            }
            PoiSearchBar poiSearchBar = nearbyC2Search.g;
            if (poiSearchBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                poiSearchBar = null;
            }
            C2401111IsM.LIZIZ.LJJIJIIJI(nearbyC2Search.d.getPageType(), false);
            poiSearchBar.LJIILLIIL();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        NearbyC2Search nearbyC2Search = this.j;
        if (nearbyC2Search != null) {
            TopToolEntranceManager topToolEntranceManagerLLJL = nearbyC2Search.LLJL();
            if (topToolEntranceManagerLLJL != null) {
                C984040bbb c984040bbb = topToolEntranceManagerLLJL.LIZLLL;
                if (c984040bbb != null) {
                    c984040bbb.LIZLLL("others");
                }
                Iterator it = ((ArrayList) topToolEntranceManagerLLJL.LIZJ).iterator();
                while (it.hasNext()) {
                    ((AbstractEntranceItem) it.next()).LJI(false);
                }
                if (params.LIZ == NearbyPageLifecycleType.SIDE_BAR) {
                    topToolEntranceManagerLLJL.LJFF = true;
                }
            }
            PoiSearchBar poiSearchBar = nearbyC2Search.g;
            if (poiSearchBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                poiSearchBar = null;
            }
            poiSearchBar.g1 = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2SearchComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<GrouponSearchRefreshInfo> mutableLiveData;
        InterfaceC982050bYO interfaceC982050bYOLJI;
        MutableLiveData<String> mutableLiveDataLJII;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i2y);
        this.i = frameLayout;
        if (frameLayout != null) {
            Lazy lazy = GroupBuySearchInboxWordPrefetchExp.LIZ;
            if (GroupBuySearchInboxWordPrefetchExp.LIZ(this.a.getPageType())) {
                NearbyC2Search nearbyC2Search = this.j;
                if (nearbyC2Search != null) {
                    nearbyC2Search.b = frameLayout;
                    Context context = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    PoiSearchBar poiSearchBar = nearbyC2Search.g;
                    if (poiSearchBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                        poiSearchBar = null;
                    }
                    poiSearchBar.LJIIL(context);
                    nearbyC2Search.LLJLL();
                }
            } else {
                C990460blx c990460blx = this.d;
                C1007020cCf c1007020cCfMO = this.b.mO();
                InterfaceC973680bKt interfaceC973680bKt = this.a;
                InterfaceC981650bXk interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ();
                if (interfaceC981650bXkLIZ != null && (interfaceC982050bYOLJI = interfaceC981650bXkLIZ.LJI()) != null) {
                    interfaceC982050bYOLJI.LIZ();
                }
                NearbyC2Search nearbyC2Search2 = new NearbyC2Search(c990460blx, frameLayout, c1007020cCfMO, interfaceC973680bKt);
                nearbyC2Search2.LLJLL();
                if (GrouponRefreshRefactorExp.LIZIZ()) {
                    InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
                    if (interfaceC975600bNzLJIIIIZZ != null) {
                        interfaceC975600bNzLJIIIIZZ.LIZ(nearbyC2Search2.LLJJJJ());
                    }
                } else {
                    InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ2 = this.a.LJIIIIZZ();
                    if (interfaceC975600bNzLJIIIIZZ2 != null) {
                        interfaceC975600bNzLJIIIIZZ2.LJI(nearbyC2Search2.LLIZ());
                    }
                }
                this.j = nearbyC2Search2;
            }
            NearbyC2Search nearbyC2Search3 = this.j;
            if (nearbyC2Search3 != null) {
                InterfaceC987450bh6 interfaceC987450bh6LJ = this.a.LJ();
                if (interfaceC987450bh6LJ != null && (mutableLiveDataLJII = interfaceC987450bh6LJ.LJII()) != null) {
                    mutableLiveDataLJII.observe(this.d, new C861703Ie(new ALambdaS907S0100000_23(nearbyC2Search3, 151)));
                }
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                C990460blx c990460blx2 = this.d;
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC987320bgt.class, nearbyC2Search3, c990460blx2);
            }
        }
        DefaultPoiSearchBarFlavorServiceImpl.LJI().LIZJ(this.a.getPageType());
        if (C012L.LIZ) {
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.INIT_SEARCH, null, null, null, null, false, null, 0, 508), this.a.getPageType());
        }
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.h) != null) {
            mutableLiveData.observe(this.c, new C861703Ie(new ALambdaS907S0100000_23(this, 152)));
        }
    }
}
