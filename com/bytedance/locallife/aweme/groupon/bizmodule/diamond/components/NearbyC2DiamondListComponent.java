package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components;

import X.AbstractC981210bX2;
import X.C1002760c5n;
import X.C972830bJW;
import X.C973460bKX;
import X.C973550bKg;
import X.C973590bKk;
import X.C975700bO9;
import X.C981220bX3;
import X.C982350bYs;
import X.C985180bdR;
import X.C985590be6;
import X.C985670beE;
import X.C986050beq;
import X.InterfaceC1003420c6r;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC980940bWb;
import X.InterfaceC983710bb4;
import X.InterfaceC985600be7;
import X.InterfaceC986560bff;
import android.content.res.Configuration;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.DelayRenderModule;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCommonHalfTTIOpt;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.DiamondCardOperateInfo;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondListComponent extends AbstractC981210bX2 implements InterfaceC973700bKv, InterfaceC983710bb4, InterfaceC986560bff {
    public static final /* synthetic */ int v = 0;
    public final List<NearbyC2CardData> i;
    public final NearbyC2FmpManager j;
    public final C1002760c5n k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7923m;
    public boolean n;
    public final C985670beE o;
    public final C985590be6 p;
    public FrameLayout q;
    public RecyclerView r;
    public NearbyC2HomepageRequestViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public NearbyDiamondVM f7924t;
    public InterfaceC985600be7 u;

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroyView() {
        C1002760c5n c1002760c5n = this.k;
        if (c1002760c5n != null) {
            c1002760c5n.destroy();
        }
    }

    @Override // X.InterfaceC983710bb4
    public final RecyclerView kp() {
        InterfaceC985600be7 interfaceC985600be7 = this.u;
        if (interfaceC985600be7 != null) {
            return interfaceC985600be7.getRecyclerView();
        }
        return null;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        MutableLiveData<DiamondCardOperateInfo> mutableLiveData;
        NearbyDiamondVM nearbyDiamondVM = this.f7924t;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.E) != null) {
            mutableLiveData.removeObservers(this.d);
        }
    }

    @Override // X.InterfaceC986560bff
    public final int LJIIL() {
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.s;
        if (nearbyC2HomepageRequestViewModel == null || nearbyC2HomepageRequestViewModel.q != 0) {
            return 0;
        }
        return ExtKt.LJ(this.o.LJ);
    }

    @Override // X.InterfaceC983710bb4
    public final Pair<Integer, Integer> Ri() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        InterfaceC985600be7 interfaceC985600be7 = this.u;
        if (interfaceC985600be7 != null && (recyclerView = interfaceC985600be7.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                int[] iArr = new int[spanCount];
                int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                int[] iArr2 = new int[spanCount2];
                staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
                iFindFirstVisibleItemPosition = iArr[0];
                iFindLastVisibleItemPosition = iArr2[0];
                for (int i = 1; i < spanCount; i++) {
                    int i2 = iArr[i];
                    if (iFindFirstVisibleItemPosition > i2) {
                        iFindFirstVisibleItemPosition = i2;
                    }
                }
                for (int i3 = 1; i3 < spanCount2; i3++) {
                    int i4 = iArr2[i3];
                    if (iFindLastVisibleItemPosition < i4) {
                        iFindLastVisibleItemPosition = i4;
                    }
                }
            }
            return TuplesKt.to(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
        }
        return null;
    }

    @Override // X.InterfaceC983710bb4
    public final List<String> cG() {
        DiamondGuideTipVO diamondGuideTipVO;
        String nodeTag;
        List<NearbyC2CardData> list = this.i;
        ArrayList arrayList = new ArrayList();
        for (NearbyC2CardData nearbyC2CardData : list) {
            NearbyC2CardData nearbyC2CardData2 = nearbyC2CardData;
            if (Intrinsics.areEqual(nearbyC2CardData2.getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType()) || Intrinsics.areEqual(nearbyC2CardData2.getCardSubType(), NearbyC2CardSubType.DiamondGuideTipCard.getSubType())) {
                arrayList.add(nearbyC2CardData);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NearbyC2CardData nearbyC2CardData3 = (NearbyC2CardData) it.next();
            NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData3.getNearbyC2DynamicCard();
            if ((nearbyC2DynamicCard == null || (nodeTag = nearbyC2DynamicCard.getCardId()) == null) && ((diamondGuideTipVO = nearbyC2CardData3.getDiamondGuideTipVO()) == null || (nodeTag = diamondGuideTipVO.getNodeTag()) == null)) {
                nodeTag = "null";
            }
            arrayList2.add(nodeTag);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @Override // X.InterfaceC983710bb4
    public final String qm0() {
        Object next;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        int iLIZ = C985180bdR.LIZ(6, this.a.getPageType());
        List<NearbyC2CardData> list = this.i;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) next;
                if (Intrinsics.areEqual(nearbyC2CardData.getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType()) && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard2.getCardType() == iLIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) next;
        if (nearbyC2CardData2 == null || (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) == null) {
            return null;
        }
        return nearbyC2DynamicCard.getCardData();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC985600be7 interfaceC985600be7 = this.u;
        if (interfaceC985600be7 != null) {
            interfaceC985600be7.LIZIZ(params);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC985600be7 interfaceC985600be7 = this.u;
        if (interfaceC985600be7 != null) {
            interfaceC985600be7.LIZJ(params);
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(final C973460bKX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HomepageRefreshParams homepageRefreshParams = data.d;
        if (homepageRefreshParams != null && homepageRefreshParams.requestDiamond()) {
            Runnable runnable = new Runnable() { // from class: X.0be9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<? extends NearbyC2CardData> list;
                    C973460bKX c973460bKX = data;
                    if (c973460bKX != null && (list = c973460bKX.i) != null) {
                        this.LJIIZILJ(list, false);
                    }
                }
            };
            if (NearbyCommonHalfTTIOpt.LIZ()) {
                NearbyPageType pageType = this.a.getPageType();
                NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(pageType);
                if (nearbyUndertakePerfOptManagerLIZ != null) {
                    C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                    nearbyUndertakePerfOptManagerLIZ.LIZIZ(runnable, DelayRenderModule.DIAMOND, C973550bKg.LIZIZ(pageType));
                    return;
                }
                runnable.run();
                return;
            }
            runnable.run();
        }
    }

    @Override // X.InterfaceC983710bb4
    public final List<NearbyC2CardData> Se1(Function1<Object, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List<NearbyC2CardData> list = this.i;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyC2DiamondListComponent_onConfigurationChanged");
        transmitHandler.post(new Runnable() { // from class: X.0be3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                try {
                    InterfaceC985600be7 interfaceC985600be7 = this.a.u;
                    if (interfaceC985600be7 != null && (recyclerView = interfaceC985600be7.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemRangeChanged(0, adapter.getItemCount());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.com7.NearbyC2DiamondListComponent$onConfigurationChanged$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.InterfaceC983710bb4
    public final int kk(int i) {
        DiamondGuideTipVO diamondGuideTipVO;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        int iLIZ = C985180bdR.LIZ(i, this.a.getPageType());
        Iterator it = ((ArrayList) this.i).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
            if (Intrinsics.areEqual(nearbyC2CardData.getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType()) && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.getCardType() == iLIZ) {
                return i2;
            }
            if (Intrinsics.areEqual(nearbyC2CardData.getCardSubType(), NearbyC2CardSubType.DiamondGuideTipCard.getSubType()) && (diamondGuideTipVO = nearbyC2CardData.getDiamondGuideTipVO()) != null && diamondGuideTipVO.getCardType() == iLIZ) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // X.InterfaceC983710bb4
    public final boolean lh0(Integer num, String str) {
        if ((str == null || str.length() == 0) && num == null) {
            return false;
        }
        List<? extends NearbyC2CardData> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.i);
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS148S1100000_23(str, num, 0));
        if (mutableList.size() == ((ArrayList) this.i).size()) {
            return false;
        }
        LJIIZILJ(mutableList, false);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0be6] */
    public NearbyC2DiamondListComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        C985670beE c985670beE;
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = new ArrayList();
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        this.j = C973550bKg.LIZIZ(this.e);
        this.k = new C1002760c5n(false);
        this.l = true;
        this.f7923m = true;
        this.n = true;
        C986050beq c986050beq = C982350bYs.LIZ;
        if (c986050beq != null) {
            c985670beE = c986050beq.LIZJ();
        } else {
            c985670beE = new C985670beE(3, 3, 5, 5, 8, 8, 8, 21, 16);
        }
        this.o = c985670beE;
        this.p = new InterfaceC1003420c6r() { // from class: X.0be6
            @Override // X.InterfaceC1003420c6r
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1003420c6r
            public final int LJ() {
                return 0;
            }

            @Override // X.InterfaceC1003420c6r
            public final int LIZLLL() {
                return ((ArrayList) this.a.i).size();
            }

            @Override // X.InterfaceC1003420c6r
            public final C1910480zhr LIZIZ(int i) {
                NearbyC2CardData nearbyC2CardData;
                List<NearbyC2CardData> list = this.a.i;
                if (list != null && (nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                    return nearbyC2CardData.getCardStyle();
                }
                return null;
            }

            @Override // X.InterfaceC1003420c6r
            public final String LIZJ(int i) {
                NearbyC2CardData nearbyC2CardData;
                List<NearbyC2CardData> list = this.a.i;
                if (list != null && (nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                    return nearbyC2CardData.getCardSubType();
                }
                return null;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0114 A[EDGE_INSN: B:96:0x0114->B:65:0x0114 BREAK  A[LOOP:1: B:26:0x0076->B:64:0x0110], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(java.util.List<? extends com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData> r12, final boolean r13) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondListComponent.LJIIZILJ(java.util.List, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02fd  */
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondListComponent.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
