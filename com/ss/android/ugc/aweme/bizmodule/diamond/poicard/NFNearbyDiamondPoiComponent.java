package com.ss.android.ugc.aweme.bizmodule.diamond.poicard;

import X.AbstractC999230c06;
import X.C1005440cA7;
import X.C1005470cAA;
import X.C1690660tzJ;
import X.C999250c08;
import X.InterfaceC1659530tB6;
import X.InterfaceC999270c0A;
import Y.AObjectS79S0200000_23;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.ExtraInfoStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.experiment.NearbyDiamondAnimationExperiment;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NFNearbyDiamondPoiComponent extends AbsFeedComponent implements InterfaceC999270c0A {
    public AbstractC999230c06 j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NFNearbyDiamondPoiComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (this.j != null) {
            C1005440cA7 c1005440cA7 = C1005440cA7.LIZ;
            CopyOnWriteArrayList<InterfaceC999270c0A> copyOnWriteArrayList = C1005440cA7.LIZLLL;
            if (copyOnWriteArrayList.contains(this)) {
                copyOnWriteArrayList.remove(this);
            }
        }
        AbstractC999230c06 abstractC999230c06 = this.j;
        if (abstractC999230c06 != null) {
            abstractC999230c06.LJIIIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NFNearbyDiamondPoiComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        AbstractC999230c06 abstractC999230c06;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        int i = params.LIZ;
        if ((i == 3 || i == 4 || i == 5) && (abstractC999230c06 = this.j) != null) {
            abstractC999230c06.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        AbstractC999230c06 abstractC999230c06;
        String strLIZ = null;
        if (this.j == null) {
            Fragment fragmentLIZ = C999250c08.LIZ(getFragment());
            if (fragmentLIZ instanceof NearByFullScreenFragment) {
                final NearByFullScreenFragment nearByFullScreenFragment = (NearByFullScreenFragment) fragmentLIZ;
                final NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
                abstractC999230c06 = new AbstractC999230c06(nearByFullScreenFragment, nearbyPageType) { // from class: X.0c03
                    public final NearByFullScreenFragment h;
                    public C999310c0E i;
                    public final C999280c0B j;
                    public final C999210c04 k;
                    public final AObjectS79S0200000_23 l;

                    /* renamed from: m, reason: collision with root package name */
                    public final AObjectS79S0200000_23 f2778m;

                    @Override // X.AbstractC999230c06
                    public final Fragment LIZJ() {
                        return this.h;
                    }

                    @Override // X.AbstractC999230c06
                    public final boolean LJ() {
                        C999310c0E c999310c0E = this.i;
                        if (c999310c0E == null || !c999310c0E.U) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.AbstractC999230c06
                    public final void LJIIIIZZ() {
                        this.h.L.LJLLL(false);
                    }

                    @Override // X.AbstractC999230c06
                    public final void LJFF() {
                        MutableLiveData<C999260c09> mutableLiveData;
                        C999310c0E c999310c0E = this.i;
                        if (c999310c0E != null && (mutableLiveData = c999310c0E.P0) != null) {
                            mutableLiveData.setValue(new C999260c09(1, 1, "refresh"));
                        }
                    }

                    @Override // X.AbstractC999230c06
                    public final void LJIIIZ() {
                        super.LJIIIZ();
                        this.i = null;
                        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.h.L;
                        C999280c0B refreshSettingsListener = this.j;
                        nearbyFullScreenFragmentPanel.getClass();
                        Intrinsics.checkNotNullParameter(refreshSettingsListener, "refreshSettingsListener");
                        ((ArrayList) nearbyFullScreenFragmentPanel.K4).remove(refreshSettingsListener);
                        C999310c0E c999310c0E = this.h.L.l4;
                        if (c999310c0E != null) {
                            C999210c04 listener = this.k;
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            ((ArrayList) c999310c0E.a).remove(listener);
                            C1009660cGv.LIZJ(listener);
                        }
                    }

                    @Override // X.AbstractC999230c06
                    public final void LIZ() {
                        super.LIZ();
                        if (this.h.isAdded()) {
                            C999310c0E c999310c0ELIZ = C992520bpH.LIZ(this.h);
                            c999310c0ELIZ.u1.observe(this.h.XV(), this.f2778m);
                            c999310c0ELIZ.P0.observe(this.h.XV(), this.l);
                            c999310c0ELIZ.k.observe(this.h.XV(), this.g);
                            this.i = c999310c0ELIZ;
                        }
                        C999310c0E c999310c0E = this.h.L.l4;
                        if (c999310c0E != null) {
                            c999310c0E.Yk1(this.k);
                        }
                    }

                    @Override // X.AbstractC999230c06, X.InterfaceC999290c0C
                    public final void LIZIZ() {
                        MutableLiveData<NearbySettingResponse> mutableLiveData;
                        NearbySettingResponse value;
                        ExtraInfoStruct extraInfo;
                        C999310c0E c999310c0E;
                        MutableLiveData<Boolean> mutableLiveData2;
                        MutableLiveData<C999260c09> mutableLiveData3;
                        MutableLiveData<Integer> mutableLiveData4;
                        C999310c0E c999310c0E2 = this.i;
                        int i = 1;
                        if (c999310c0E2 != null && !c999310c0E2.U && c999310c0E2.W && (mutableLiveData = c999310c0E2.f) != null && (value = mutableLiveData.getValue()) != null && (extraInfo = value.getExtraInfo()) != null && extraInfo.getPermanentDisplay() == 1 && (c999310c0E = this.i) != null && (mutableLiveData2 = c999310c0E.d) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                            int i2 = NFNearbyDiamondPoiStatusHelper.LJ;
                            NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.a);
                            if (nFNearbyDiamondPoiStatusHelperLIZ != null && nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 1) {
                                return;
                            }
                            C999310c0E c999310c0E3 = this.i;
                            if (c999310c0E3 != null && (mutableLiveData4 = c999310c0E3.b1) != null) {
                                mutableLiveData4.setValue(3);
                            }
                            if (((Number) NearbyDiamondAnimationExperiment.LIZ.getValue()).intValue() != 1) {
                                i = 2;
                            }
                            C999310c0E c999310c0E4 = this.i;
                            if (c999310c0E4 == null || (mutableLiveData3 = c999310c0E4.P0) == null) {
                                return;
                            }
                            mutableLiveData3.setValue(new C999260c09(i, 4, "default"));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0c0B] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0c04] */
                    {
                        super(nearByFullScreenFragment, nearbyPageType);
                        Intrinsics.checkNotNullParameter(nearByFullScreenFragment, "fragment");
                        Intrinsics.checkNotNullParameter(nearbyPageType, "pageType");
                        this.h = nearByFullScreenFragment;
                        this.j = new Object() { // from class: X.0c0B
                        };
                        this.k = new InterfaceC989220bjx() { // from class: X.0c04
                            @Override // X.InterfaceC989220bjx
                            public final void er0(C993750brG requestModel) {
                                Intrinsics.checkNotNullParameter(requestModel, "requestModel");
                            }

                            @Override // X.InterfaceC989220bjx
                            public final void Ls0(NearbySettingResponse response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                                LJIIJ(true);
                            }

                            @Override // X.InterfaceC989220bjx
                            public final void U10(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                LJIIJ(false);
                            }
                        };
                        this.l = new AObjectS79S0200000_23(nearbyPageType, this, 4);
                        this.f2778m = new AObjectS79S0200000_23(nearbyPageType, this, 3);
                    }
                };
            } else if (fragmentLIZ instanceof NearbyC2BaseFragment) {
                final NearbyC2BaseFragment nearbyC2BaseFragment = (NearbyC2BaseFragment) fragmentLIZ;
                final NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
                abstractC999230c06 = new AbstractC999230c06(nearbyC2BaseFragment, nearbyPageType2) { // from class: X.0blu
                    public final NearbyC2BaseFragment h;
                    public NearbyDiamondVM i;

                    @Override // X.AbstractC999230c06
                    public final void LJIIIIZZ() {
                    }

                    @Override // X.AbstractC999230c06
                    public final Fragment LIZJ() {
                        return this.h;
                    }

                    @Override // X.AbstractC999230c06
                    public final void LJIIIZ() {
                        super.LJIIIZ();
                        this.i = null;
                    }

                    @Override // X.AbstractC999230c06
                    public final void LIZ() {
                        super.LIZ();
                        if (this.h.isAdded()) {
                            NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(this.h);
                            nearbyDiamondVMLIZ.k.observe(this.h.GV(), this.g);
                            this.i = nearbyDiamondVMLIZ;
                        }
                    }

                    @Override // X.AbstractC999230c06
                    public final boolean LJ() {
                        NearbyDiamondVM nearbyDiamondVM;
                        Integer value;
                        NearbyDiamondVM nearbyDiamondVM2 = this.i;
                        if (nearbyDiamondVM2 != null && nearbyDiamondVM2.Y7() && (nearbyDiamondVM = this.i) != null && (value = nearbyDiamondVM.l.getValue()) != null && value.intValue() == 1) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(nearbyC2BaseFragment, nearbyPageType2);
                        Intrinsics.checkNotNullParameter(nearbyC2BaseFragment, "fragment");
                        Intrinsics.checkNotNullParameter(nearbyPageType2, "pageType");
                        this.h = nearbyC2BaseFragment;
                    }
                };
            } else {
                abstractC999230c06 = null;
            }
            this.j = abstractC999230c06;
        }
        if (this.j != null) {
            C1005440cA7 c1005440cA7 = C1005440cA7.LIZ;
            CopyOnWriteArrayList<InterfaceC999270c0A> copyOnWriteArrayList = C1005440cA7.LIZLLL;
            if (!copyOnWriteArrayList.contains(this)) {
                copyOnWriteArrayList.add(this);
                if (C1005440cA7.LIZJ) {
                    C1005470cAA c1005470cAA = C1005440cA7.LJ;
                    NearbySyncData nearbySyncData = C1005440cA7.LJFF;
                    if (nearbySyncData != null) {
                        if (c1005470cAA != null) {
                            strLIZ = c1005470cAA.LIZ();
                        }
                        if (Intrinsics.areEqual(strLIZ, "enter")) {
                            LJJJLL(1, c1005470cAA, nearbySyncData);
                        } else if (Intrinsics.areEqual(strLIZ, "leave")) {
                            LJJJLL(2, c1005470cAA, nearbySyncData);
                        }
                    }
                }
            }
        }
        AbstractC999230c06 abstractC999230c062 = this.j;
        if (abstractC999230c062 != null) {
            abstractC999230c062.LIZ();
        }
    }

    @Override // X.InterfaceC999270c0A
    public final void LJJJLL(int i, C1005470cAA poiMessage, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(poiMessage, "poiMessage");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        AbstractC999230c06 abstractC999230c06 = this.j;
        if (abstractC999230c06 != null) {
            abstractC999230c06.LJJJLL(i, poiMessage, syncData);
        }
    }
}
