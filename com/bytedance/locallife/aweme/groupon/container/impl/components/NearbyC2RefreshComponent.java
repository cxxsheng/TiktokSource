package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1009660cGv;
import X.C18NZ;
import X.C284450Aye;
import X.C441201gt;
import X.C507240Jo7;
import X.C972340bIj;
import X.C972350bIk;
import X.C972410bIq;
import X.C972460bIv;
import X.C972480bIx;
import X.C972560bJ5;
import X.C972830bJW;
import X.C973460bKX;
import X.C973470bKY;
import X.C973480bKZ;
import X.C973550bKg;
import X.C973590bKk;
import X.C973600bKl;
import X.C973980bLN;
import X.C975320bNX;
import X.C975490bNo;
import X.C975570bNw;
import X.C975700bO9;
import X.C975860bOP;
import X.C975910bOU;
import X.C976240bP1;
import X.C976290bP6;
import X.C976320bP9;
import X.C980760bWJ;
import X.C981910bYA;
import X.C981940bYD;
import X.C984700bcf;
import X.C988360biZ;
import X.InterfaceC972330bIi;
import X.InterfaceC972360bIl;
import X.InterfaceC972370bIm;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975600bNz;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DitoDataDeserializerOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class NearbyC2RefreshComponent extends AbstractC981210bX2 implements InterfaceC972370bIm<C973460bKX, C975700bO9>, InterfaceC972360bIl<C973460bKX, C975700bO9>, InterfaceC973700bKv {
    public NearbyC2HomepageRequestViewModel i;
    public final Lazy j;
    public NearbyDiamondVM k;
    public C976320bP9 l;

    /* renamed from: m, reason: collision with root package name */
    public final NearbyC2FmpManager f7951m;
    public long n;
    public final TransmitHandler o;
    public boolean p;
    public List<? extends InterfaceC973700bKv> q;
    public final C975570bNw r;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.r);
        GrouponHomePageRepository grouponHomePageRepository = (GrouponHomePageRepository) this.j.getValue();
        if (grouponHomePageRepository != null) {
            grouponHomePageRepository.LJIIIIZZ.clear();
        }
    }

    @Override // X.InterfaceC972370bIm
    public final C972350bIk<C973460bKX, C975700bO9> LLIZ() {
        return new C972350bIk<>("homepage", this, new ALambdaS907S0100000_23(this, 150), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW, RefreshScene.DIAMOND_VISIBLE), LJIJ(), (Function1) null, 96);
    }

    public static List LJIJ() {
        return CollectionsKt__CollectionsKt.arrayListOf(RefreshType.PULL_DOWN, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.RETRY, RefreshType.LOAD_MORE, RefreshType.COLLECT, RefreshType.POI_ARRIVE, RefreshType.CLICK_POI_BUBBLE, RefreshType.ORDER_MSG, RefreshType.CROSS_ENTRANCE_REFRESH_FULLY, RefreshType.CROSS_ENTRANCE_REFRESH_PARTLY, RefreshType.TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_SETTING, RefreshType.JSB_TRIGGER_FEED, RefreshType.CLICK_FEED_TAB, RefreshType.JSB_TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_SETTING, RefreshType.JSB_TRIGGER_FEED_RESOURCE, RefreshType.JSB_TRIGGER_RESOURCE_SETTING, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING, RefreshType.DIAMOND_UPDATE, RefreshType.COUPON_GET_SUCCESS, RefreshType.FEED_CACHE_AFTER, RefreshType.PERSONAL_RECOMMEND_CHANGE);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        if (GrouponRefreshRefactorExp.LIZIZ()) {
            InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
            if (interfaceC975600bNzLJIIIIZZ != null) {
                interfaceC975600bNzLJIIIIZZ.LIZ(new C972340bIj<>("homepage", this, new ALambdaS907S0100000_23(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW, RefreshScene.DIAMOND_VISIBLE), LJIJ()));
            }
        } else {
            InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ2 = this.a.LJIIIIZZ();
            if (interfaceC975600bNzLJIIIIZZ2 != null) {
                interfaceC975600bNzLJIIIIZZ2.LJI(LLIZ());
            }
        }
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModelLIZ = C981910bYA.LIZ(this.a.getFragment(), this.a.getPageType());
        Intrinsics.checkNotNull(nearbyC2HomepageRequestViewModelLIZ);
        this.i = nearbyC2HomepageRequestViewModelLIZ;
        this.k = C976240bP1.LIZ(this.a.getFragment());
        this.l = C981940bYD.LIZ(this.c.getActivity(), this.e);
        if (NearbyC2PreHomepageApiExp.LIZIZ()) {
            NearbyPageType pageType = this.e;
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            ConcurrentHashMap<String, Boolean> concurrentHashMap = C988360biZ.LIZJ;
            if (concurrentHashMap.containsKey(pageType.name())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isPrefetchGroupon pageType: ");
                sb.append(pageType);
                sb.append(' ');
                sb.append(concurrentHashMap.get(pageType.name()));
                C972560bJ5.LIZ(StringBuilderCache.release(sb), null);
                Boolean bool = concurrentHashMap.get(pageType.name());
                if (bool != null && bool.booleanValue()) {
                    return;
                }
            }
            if (GrouponRefreshRefactorExp.LIZJ().LJI() && GrouponRefreshRefactorExp.LIZJ().LJII() && GrouponRefreshRefactorExp.LIZJ().LJIIIIZZ() && this.e == NearbyPageType.TAB_GROUP_BUY) {
                C441201gt.LIZ("homepage_prefetch_fail", ProfileManager.VERSION, "");
            }
            LJIJJLI(NearbyC2PrefetchType.PREFETCH);
        }
    }

    @Override // X.InterfaceC972360bIl
    public final void LLIILII(InterfaceC972330bIi interfaceC972330bIi) {
        C973460bKX data = (C973460bKX) interfaceC972330bIi;
        Intrinsics.checkNotNullParameter(data, "data");
        LJLJL(data);
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        List<InterfaceC973700bKv> listLJ;
        Intrinsics.checkNotNullParameter(params, "params");
        this.n = System.currentTimeMillis();
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.i;
        if (nearbyC2HomepageRequestViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homepageRequestViewModel");
            nearbyC2HomepageRequestViewModel = null;
        }
        nearbyC2HomepageRequestViewModel.d = true;
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null && (listLJ = interfaceC975600bNzLJIIIIZZ.LJ()) != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                ((InterfaceC973700bKv) it.next()).LJJLL(params);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        List<InterfaceC973700bKv> listLJ;
        C973460bKX c973460bKX;
        int size;
        int size2;
        MutableLiveData mutableLiveData;
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            listLJ = interfaceC975600bNzLJIIIIZZ.LJ();
        } else {
            listLJ = null;
        }
        List<? extends InterfaceC973700bKv> list = this.q;
        C976320bP9 c976320bP9 = this.l;
        if (c976320bP9 != null && (mutableLiveData = c976320bP9.b) != null) {
            c973460bKX = (C973460bKX) mutableLiveData.getValue();
        } else {
            c973460bKX = null;
        }
        if (listLJ != null) {
            size = listLJ.size();
        } else {
            size = 0;
        }
        if (list != null) {
            size2 = list.size();
        } else {
            size2 = 0;
        }
        if (size > size2 && c973460bKX != null && listLJ != null) {
            for (InterfaceC973700bKv interfaceC973700bKv : listLJ) {
                if (list != null && !list.contains(interfaceC973700bKv)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("homepageListener: ");
                    sb.append(interfaceC973700bKv);
                    C972560bJ5.LIZ(StringBuilderCache.release(sb), null);
                    C441201gt.LIZ("homepage_prefetch_homepage_listener", "0", "");
                    interfaceC973700bKv.LJJII(c973460bKX);
                }
            }
        }
    }

    @Override // X.InterfaceC972370bIm
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final void LJLJL(C973460bKX data) {
        Integer numValueOf;
        Integer feedStartPosition;
        Integer numValueOf2;
        Boolean boolValueOf;
        RefreshType refreshType;
        C973980bLN c973980bLNLIZ;
        Integer num;
        Integer num2;
        List<ITEM> cardList;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh component update View:cardList.size : ");
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ = C973480bKZ.LIZ(data);
        String serverLatency = null;
        if (nearbyC2FeedDataLIZ != null && (cardList = nearbyC2FeedDataLIZ.getCardList()) != 0) {
            numValueOf = Integer.valueOf(cardList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" ;feedStartPosition:");
        NearbyC2HomepageInfo nearbyC2HomepageInfo = data.s;
        if (nearbyC2HomepageInfo != null) {
            feedStartPosition = nearbyC2HomepageInfo.getFeedStartPosition();
        } else {
            feedStartPosition = null;
        }
        sb.append(feedStartPosition);
        sb.append('-');
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ2 = C973480bKZ.LIZ(data);
        if (nearbyC2FeedDataLIZ2 != null) {
            numValueOf2 = Integer.valueOf(nearbyC2FeedDataLIZ2.getRealFeedStartIndex());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(";isFromHomepageApi：");
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ3 = C973480bKZ.LIZ(data);
        if (nearbyC2FeedDataLIZ3 != null) {
            boolValueOf = Boolean.valueOf(nearbyC2FeedDataLIZ3.isFromHomepageApi());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        C973600bKl c973600bKl = data.b;
        if (c973600bKl != null) {
            refreshType = c973600bKl.LIZIZ;
        } else {
            refreshType = null;
        }
        if (refreshType == RefreshType.CLICK_FEED_TAB && (c973980bLNLIZ = C976290bP6.LIZ(this.c)) != null) {
            C973600bKl c973600bKl2 = data.b;
            if (c973600bKl2 != null) {
                num = c973600bKl2.LJ;
            } else {
                num = null;
            }
            long j = data.x;
            if (num != null) {
                num.intValue();
                if (j > 0) {
                    c973980bLNLIZ.d.put(num, Long.valueOf(j));
                }
            }
            C973600bKl c973600bKl3 = data.b;
            if (c973600bKl3 != null) {
                num2 = c973600bKl3.LJ;
            } else {
                num2 = null;
            }
            long j2 = data.y;
            NearbyC2HomepageInfo nearbyC2HomepageInfo2 = data.s;
            if (nearbyC2HomepageInfo2 != null) {
                serverLatency = nearbyC2HomepageInfo2.getServerLatency();
            }
            if (num2 != null) {
                num2.intValue();
                if (j2 > 0) {
                    c973980bLNLIZ.c.put(num2, Long.valueOf(j2));
                }
                if (!TextUtils.isEmpty(serverLatency)) {
                    HashMap<Integer, String> map = c973980bLNLIZ.g;
                    if (serverLatency == null) {
                        serverLatency = "";
                    }
                    map.put(num2, serverLatency);
                }
            }
        }
        LJJII(data);
    }

    public final void LJIJJLI(NearbyC2PrefetchType nearbyC2PrefetchType) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        InterfaceC980900bWX interfaceC980900bWXLIZ;
        if (!NearbyC2PreHomepageApiExp.LIZIZ() && (interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.a)) != null && interfaceC980900bWXLIZ.Nf()) {
            z = true;
        } else {
            z = false;
        }
        RefreshScene refreshScene = RefreshScene.NOW;
        RefreshType refreshType = RefreshType.INIT;
        C973600bKl c973600bKl = new C973600bKl(refreshScene, refreshType, null, null, null, null, z, nearbyC2PrefetchType, 0, 316);
        if (GrouponRefreshRefactorExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleFirstRefresh c2PrefetchType: ");
            sb.append(nearbyC2PrefetchType);
            C972560bJ5.LIZ(StringBuilderCache.release(sb), null);
            new GrouponRefreshEngine(this.e).LIZLLL(new C972410bIq(c973600bKl, null, this.a, this.c.getActivity()), new C972460bIv(), AFLambdaS381S0000000_23.get$arr$(76));
            i = 1;
        } else {
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            NearbyPageType pageType = this.a.getPageType();
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
            if (newNearbyUndertakeManagerLIZ != null) {
                if (c973600bKl.LIZIZ == refreshType) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                newNearbyUndertakeManagerLIZ.updateNearbyStateIn(z3);
            }
            C972350bIk<C973460bKX, C975700bO9> c972350bIkLLIZ = LLIZ();
            if (c973600bKl.LIZIZ == RefreshType.LOAD_MORE) {
                z2 = true;
            } else {
                z2 = false;
            }
            C973590bKk c973590bKk = new C973590bKk(c973600bKl, z2, c972350bIkLLIZ.LIZJ.invoke(c973600bKl));
            if (nearbyC2PrefetchType != NearbyC2PrefetchType.CHECK) {
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.a.getPageType());
                if (nearbyC2FmpManagerLIZIZ != null) {
                    nearbyC2FmpManagerLIZIZ.LJJJJLI(System.currentTimeMillis());
                }
                NearbyC2FmpManager nearbyC2FmpManager = this.f7951m;
                if (nearbyC2FmpManager != null) {
                    nearbyC2FmpManager.LJJI();
                }
                NearbyC2FmpManager nearbyC2FmpManager2 = this.f7951m;
                if (nearbyC2FmpManager2 != null) {
                    nearbyC2FmpManager2.LJJ();
                }
            }
            i = 1;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NearbyC2RefreshComponent$handleFirstRefresh$2(nearbyC2PrefetchType, this, c972350bIkLLIZ, c973590bKk, null), 3, null);
        }
        C284450Aye c284450Aye = NearbyC2DitoDataDeserializerOptExp.LIZ;
        if (NearbyC2DitoDataDeserializerOptExp.LIZ(this.e) && ((C284450Aye) NearbyC2DitoDataDeserializerOptExp.LIZIZ.getValue()).LIZIZ() == i) {
            NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.i;
            if (nearbyC2HomepageRequestViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homepageRequestViewModel");
                nearbyC2HomepageRequestViewModel = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NearbyC2RefreshComponent$tryPreloadBoundField$1(nearbyC2HomepageRequestViewModel, this, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0189  */
    @Override // X.InterfaceC973700bKv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C973460bKX r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent.LJJII(X.0bKX):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0bNw] */
    public NearbyC2RefreshComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 123));
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        this.f7951m = C973550bKg.LIZIZ(nearbyC2Context.getPageType());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyC2RefreshComponent_<init>_mainHandler");
        this.o = transmitHandler;
        this.r = new C18NZ() { // from class: X.0bNw
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                if (this.a.p != z) {
                    C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.PERSONAL_RECOMMEND_CHANGE, null, null, null, null, false, null, 0, 508), this.a.e);
                }
                this.a.p = z;
            }
        };
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData mutableLiveData;
        C980760bWJ c980760bWJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String str = C975860bOP.LIZ;
        if (str != null && (c980760bWJ = (C980760bWJ) this.a.LIZJ(C980760bWJ.class)) != null) {
            c980760bWJ.bl1(str);
        }
        if (NearbyC2PreHomepageApiExp.LIZIZ()) {
            if (GrouponRefreshRefactorExp.LIZJ().LIZJ()) {
                C972560bJ5.LIZ("onViewCreated send refresh check", null);
                LJIJJLI(NearbyC2PrefetchType.CHECK);
            }
        } else {
            LJIJJLI(NearbyC2PrefetchType.DIRECT);
        }
        C976320bP9 c976320bP9 = this.l;
        if (c976320bP9 != null && (mutableLiveData = c976320bP9.b) != null) {
            mutableLiveData.observe(this.c, new C507240Jo7(new ALambdaS907S0100000_23(this, 148)));
        }
        this.p = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.r);
    }

    public final void LJIL(C973460bKX c973460bKX, int i, C973590bKk<C975700bO9> c973590bKk) {
        Integer numLIZIZ;
        C973470bKY c973470bKY;
        if (LJIILIIL() != null) {
            GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
            String strLIZIZ = GuessLikePerfManager.LIZIZ();
            if (strLIZIZ != null) {
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.e);
                if (nearbyC2FmpManagerLIZIZ != null) {
                    String strLJIIIIZZ = nearbyC2FmpManagerLIZIZ.LJIIIIZZ();
                    if (Intrinsics.areEqual(strLJIIIIZZ, ProfileManager.VERSION) || Intrinsics.areEqual(strLJIIIIZZ, "3")) {
                        return;
                    }
                }
                NearbyC2HomepageInfo nearbyC2HomepageInfo = c973460bKX.s;
                C975320bNX c975320bNX = null;
                if (nearbyC2HomepageInfo != null) {
                    numLIZIZ = Integer.valueOf(nearbyC2HomepageInfo.getCurrentFeedTab());
                } else {
                    C975910bOU c975910bOU = c973590bKk.LIZJ.LIZLLL;
                    if (c975910bOU != null) {
                        numLIZIZ = c975910bOU.LIZIZ();
                    } else {
                        numLIZIZ = null;
                    }
                }
                Map<Integer, C973470bKY> map = c973460bKX.f2755m;
                if (map != null && (c973470bKY = map.get(numLIZIZ)) != null) {
                    c975320bNX = c973470bKY.LIZLLL;
                }
                C1009660cGv.LIZ(new C975490bNo(strLIZIZ, i, c975320bNX));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams r7, final X.C973460bKX r8, boolean r9) {
        /*
            r6 = this;
            com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel r4 = r6.i
            r3 = 0
            if (r4 != 0) goto Lb
            java.lang.String r0 = "homepageRequestViewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r4 = r3
        Lb:
            r5 = 1
            r2 = 0
            if (r8 == 0) goto L1f
            boolean r0 = r8.c
            if (r0 != 0) goto L18
            r4.f = r3
            r4.g = r3
            return
        L18:
            X.0bKl r0 = r8.b
            if (r0 == 0) goto L1f
            com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType r1 = r0.LIZIZ
            goto L20
        L1f:
            r1 = r3
        L20:
            com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType r0 = com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType.INIT
            if (r1 != r0) goto L2c
            boolean r0 = r4.ml1()
            if (r0 != 0) goto L2c
            r4.p = r2
        L2c:
            com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType r0 = com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType.CLICK_FEED_TAB
            if (r1 != r0) goto L38
            boolean r0 = X.C973480bKZ.LIZJ(r8)
            if (r0 != 0) goto L38
            r4.p = r2
        L38:
            if (r9 == 0) goto L3e
            boolean r0 = r4.e
            if (r0 == 0) goto L4a
        L3e:
            io.reactivex.Scheduler r1 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            X.0bKs r0 = new X.0bKs
            r0.<init>()
            r1.scheduleDirect(r0)
        L4a:
            if (r8 == 0) goto Laf
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = r8.e
        L4e:
            r4.b = r0
            if (r8 == 0) goto L74
            com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo r0 = r8.s
            if (r0 == 0) goto L74
            java.lang.Integer r0 = r0.getFeedStartPosition()
            if (r0 == 0) goto L74
            int r0 = r0.intValue()
            if (r0 <= 0) goto L74
            if (r8 == 0) goto Lad
            com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo r0 = r8.s
            if (r0 == 0) goto Lad
            java.lang.Integer r0 = r0.getFeedStartPosition()
            if (r0 == 0) goto Lad
            int r0 = r0.intValue()
        L72:
            r4.f7955m = r0
        L74:
            if (r7 == 0) goto La2
            boolean r0 = r7.requestAll()
            if (r0 != r5) goto La2
            if (r8 == 0) goto Lab
            com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig r0 = r8.k
            if (r0 == 0) goto Lab
            java.util.List r0 = r0.getTabInfoList()
            if (r0 == 0) goto Lab
            int r1 = r0.size()
            r0 = 5
            if (r1 < r0) goto Lab
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.e
            int r0 = X.C975920bOV.LIZJ(r0)
            if (r0 == r5) goto La0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.e
            int r0 = X.C975920bOV.LIZJ(r0)
            r5 = 2
            if (r0 != r5) goto Lab
        La0:
            r4.q = r5
        La2:
            r4.e = r2
            r4.h = r2
            r4.f = r3
            r4.g = r3
            return
        Lab:
            r5 = 0
            goto La0
        Lad:
            r0 = 0
            goto L72
        Laf:
            r0 = r3
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent.LJIIZILJ(com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams, X.0bKX, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    @Override // X.InterfaceC972370bIm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJZI(X.C973590bKk<X.C975700bO9> r13, kotlin.coroutines.CoroutineContext r14, kotlin.coroutines.Continuation<? super X.C973460bKX> r15) {
        /*
            r12 = this;
            r7 = r13
            boolean r0 = r15 instanceof com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$1
            if (r0 == 0) goto Lb4
            r4 = r15
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$1 r4 = (com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb4
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r6 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r11 = 0
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L57
            if (r0 == r2) goto L43
            if (r0 != r3) goto Lbb
            java.lang.Object r10 = r4.L$2
            kotlin.jvm.internal.Ref$IntRef r10 = (kotlin.jvm.internal.Ref.IntRef) r10
            java.lang.Object r7 = r4.L$1
            X.0bKk r7 = (X.C973590bKk) r7
            java.lang.Object r9 = r4.L$0
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent r9 = (com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent) r9
            kotlin.ResultKt.throwOnFailure(r6)
        L33:
            r1 = r6
            X.0bKX r1 = (X.C973460bKX) r1
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader r0 = com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZ
            r0.getClass()
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZIZ = r2
            int r0 = r10.element
            r9.LJIL(r1, r0, r7)
            return r6
        L43:
            java.lang.Object r8 = r4.L$3
            com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams r8 = (com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams) r8
            java.lang.Object r14 = r4.L$2
            kotlin.coroutines.CoroutineContext r14 = (kotlin.coroutines.CoroutineContext) r14
            java.lang.Object r7 = r4.L$1
            X.0bKk r7 = (X.C973590bKk) r7
            java.lang.Object r9 = r4.L$0
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent r9 = (com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent) r9
            kotlin.ResultKt.throwOnFailure(r6)
            goto L90
        L57:
            kotlin.ResultKt.throwOnFailure(r6)
            r12.LJJLL(r7)
            ReqParams r0 = r7.LIZJ
            X.0bO9 r0 = (X.C975700bO9) r0
            com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams r8 = r0.LIZ
            boolean r0 = r8.requestFeed()
            if (r0 == 0) goto L8d
            X.0bKl r0 = r7.LIZ
            com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType r0 = r0.LIZIZ
            boolean r0 = r0.scroll2Top()
            if (r0 == 0) goto L8d
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$2 r0 = new com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$2
            r0.<init>(r12, r11)
            r4.L$0 = r12
            r4.L$1 = r7
            r4.L$2 = r14
            r4.L$3 = r8
            r4.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r0 != r5) goto L8f
            return r5
        L8d:
            r9 = r12
            goto L90
        L8f:
            r9 = r12
        L90:
            kotlin.jvm.internal.Ref$IntRef r10 = new kotlin.jvm.internal.Ref$IntRef
            r10.<init>()
            r0 = -1
            r10.element = r0
            if (r14 != 0) goto L9e
            kotlinx.coroutines.CoroutineDispatcher r14 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
        L9e:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$3 r6 = new com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$3
            r6.<init>(r7, r8, r9, r10, r11)
            r4.L$0 = r9
            r4.L$1 = r7
            r4.L$2 = r10
            r4.L$3 = r11
            r4.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r14, r6, r4)
            if (r6 != r5) goto L33
            return r5
        Lb4:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$1 r4 = new com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$1
            r4.<init>(r12, r15)
            goto L13
        Lbb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent.LJJJJZI(X.0bKk, kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    @Override // X.InterfaceC972360bIl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLJIJIL(X.C973590bKk<X.C975700bO9> r15, X.C972460bIv r16, kotlin.coroutines.Continuation<? super X.C973460bKX> r17) {
        /*
            r14 = this;
            r10 = r15
            r3 = r17
            r6 = r16
            boolean r0 = r3 instanceof com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$1
            r8 = r14
            if (r0 == 0) goto La8
            r4 = r3
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$1 r4 = (com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La8
            int r2 = r2 - r1
            r4.label = r2
        L18:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L67
            if (r0 != r2) goto Laf
            java.lang.Object r11 = r4.L$3
            kotlin.jvm.internal.Ref$IntRef r11 = (kotlin.jvm.internal.Ref.IntRef) r11
            java.lang.Object r6 = r4.L$2
            X.0bIv r6 = (X.C972460bIv) r6
            java.lang.Object r10 = r4.L$1
            X.0bKk r10 = (X.C973590bKk) r10
            java.lang.Object r3 = r4.L$0
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent r3 = (com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent) r3
            kotlin.ResultKt.throwOnFailure(r5)
        L38:
            X.0bKX r5 = (X.C973460bKX) r5
            if (r6 == 0) goto L41
            java.lang.String r0 = "refreshNew_End"
            X.C972460bIv.LIZ(r6, r0)
        L41:
            ReqParams r0 = r10.LIZJ
            X.0bO9 r0 = (X.C975700bO9) r0
            com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams r1 = r0.LIZ
            boolean r0 = r10.LIZIZ
            r3.LJIIZILJ(r1, r5, r0)
            if (r6 == 0) goto L53
            java.lang.String r0 = "dealHomePageVMData"
            X.C972460bIv.LIZ(r6, r0)
        L53:
            if (r5 != 0) goto L66
            X.0bKX r5 = new X.0bKX
            r5.<init>()
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader r0 = com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZ
            r0.getClass()
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZIZ = r2
            int r0 = r11.element
            r3.LJIL(r5, r0, r10)
        L66:
            return r5
        L67:
            kotlin.ResultKt.throwOnFailure(r5)
            if (r6 == 0) goto L71
            java.lang.String r0 = "refreshNew"
            X.C972460bIv.LIZ(r6, r0)
        L71:
            r8.LJJLL(r10)
            ReqParams r0 = r10.LIZJ
            X.0bO9 r0 = (X.C975700bO9) r0
            com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams r7 = r0.LIZ
            X.0bKl r9 = r10.LIZ
            X.0bPN r12 = new X.0bPN
            r0 = 0
            r12.<init>(r0)
            kotlin.jvm.internal.Ref$IntRef r11 = new kotlin.jvm.internal.Ref$IntRef
            r11.<init>()
            r0 = -1
            r11.element = r0
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$struct$1 r5 = new com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$struct$1
            r13 = 0
            r0 = r5
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r4.L$0 = r8
            r4.L$1 = r10
            r4.L$2 = r6
            r4.L$3 = r11
            r4.label = r2
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r5 != r3) goto La6
            return r3
        La6:
            r3 = r8
            goto L38
        La8:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$1 r4 = new com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$1
            r4.<init>(r8, r3)
            goto L18
        Laf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent.LLJIJIL(X.0bKk, X.0bIv, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
