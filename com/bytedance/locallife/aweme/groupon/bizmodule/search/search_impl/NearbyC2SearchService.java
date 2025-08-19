package com.bytedance.locallife.aweme.groupon.bizmodule.search.search_impl;

import X.C1007020cCf;
import X.C788130Up6;
import X.C849703Do;
import X.C981140bWv;
import X.C982080bYR;
import X.C990460blx;
import X.InterfaceC975600bNz;
import X.InterfaceC982040bYN;
import X.InterfaceC987320bgt;
import X.InterfaceC987450bh6;
import X.InterfaceC989020bjd;
import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.search_api.INearbyC2SearchService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2SearchService implements INearbyC2SearchService {
    public static volatile NearbyC2SearchService LIZ;

    public static NearbyC2SearchService LIZJ() {
        if (LIZ == null) {
            synchronized (NearbyC2SearchService.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2SearchService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.search_api.INearbyC2SearchService
    public final InterfaceC987320bgt LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        return (InterfaceC987320bgt) C788130Up6.LJFF(InterfaceC987320bgt.class, lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.search_api.INearbyC2SearchService
    public final void LIZIZ(ViewGroup rootView, C1007020cCf guideManager, C981140bWv c2Context, C982080bYR fullPageClickRecognition) {
        MutableLiveData<String> mutableLiveDataLJII;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(guideManager, "guideManager");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(fullPageClickRecognition, "fullPageClickRecognition");
        final NearbyC2Search nearbyC2Search = new NearbyC2Search(c2Context.getLifecycleOwner(), rootView, guideManager, c2Context);
        nearbyC2Search.LLJLL();
        nearbyC2Search.LLJLLL();
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = c2Context.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJI(nearbyC2Search.LLIZ());
        }
        InterfaceC987450bh6 interfaceC987450bh6LJ = c2Context.LJ();
        if (interfaceC987450bh6LJ != null && (mutableLiveDataLJII = interfaceC987450bh6LJ.LJII()) != null) {
            mutableLiveDataLJII.observe(c2Context.getLifecycleOwner(), new C849703Do(new ALambdaS907S0100000_23(nearbyC2Search, 96)));
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = c2Context.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC987320bgt.class, nearbyC2Search, lifecycleOwner);
        InterfaceC982040bYN interfaceC982040bYN = (InterfaceC982040bYN) C788130Up6.LJFF(InterfaceC982040bYN.class, c2Context.getLifecycleOwner());
        if (interfaceC982040bYN != null) {
            interfaceC982040bYN.bB0(new InterfaceC989020bjd(nearbyC2Search) { // from class: X.0bYL
                public final NearbyC2Search LIZ;

                @Override // X.InterfaceC989020bjd
                public final void LIZ(C987560bhH event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                }

                @Override // X.InterfaceC989020bjd
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC989020bjd
                public final void onConfigurationChanged(Configuration newConfig) {
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                }

                @Override // X.InterfaceC989020bjd
                public final void onInitEnd() {
                }

                @Override // X.InterfaceC989020bjd
                public final void onDestroy() {
                    this.LIZ.onDestroy();
                }

                {
                    Intrinsics.checkNotNullParameter(nearbyC2Search, "search");
                    this.LIZ = nearbyC2Search;
                }

                @Override // X.InterfaceC989020bjd
                public final void handlePauseP(C1690660tzJ c1690660tzJ) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handlePauseP: ");
                    PoiSearchBar poiSearchBar = null;
                    if (c1690660tzJ != null) {
                        numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    NearbyC2Search nearbyC2Search2 = this.LIZ;
                    nearbyC2Search2.getClass();
                    if (c1690660tzJ != null && c1690660tzJ.LIZ == 1) {
                        return;
                    }
                    PoiSearchBar poiSearchBar2 = nearbyC2Search2.g;
                    if (poiSearchBar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                    } else {
                        poiSearchBar = poiSearchBar2;
                    }
                    poiSearchBar.LJIIZILJ();
                }

                @Override // X.InterfaceC989020bjd
                public final void handleResumeP(C1690660tzJ c1690660tzJ) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleResumeP: ");
                    if (c1690660tzJ != null) {
                        numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    this.LIZ.onResume();
                    this.LIZ.LLJLIL(c1690660tzJ);
                }
            });
        }
    }
}
