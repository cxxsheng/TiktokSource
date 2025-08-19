package com.ss.android.ugc.aweme.bizmodule.c2feed.feed;

import X.AbstractC984520bcN;
import X.AbstractC988070bi6;
import X.C012Q;
import X.C0LRS;
import X.C0US1;
import X.C1002590c5W;
import X.C1017960cUJ;
import X.C1910480zhr;
import X.C2005607md;
import X.C2015807oH;
import X.C21629419e5;
import X.C2372109Bc;
import X.C547450LSi;
import X.C547560LSt;
import X.C972350bIk;
import X.C972830bJW;
import X.C973460bKX;
import X.C973480bKZ;
import X.C973590bKk;
import X.C973840bL9;
import X.C974970bMy;
import X.C975700bO9;
import X.C976530bPU;
import X.C978050bRw;
import X.C978060bRx;
import X.C979800bUl;
import X.C980760bWJ;
import X.C981140bWv;
import X.C981900bY9;
import X.C982080bYR;
import X.C982230bYg;
import X.C982310bYo;
import X.C982350bYs;
import X.C982680bZP;
import X.C982870bZi;
import X.C983130ba8;
import X.C983290baO;
import X.C984440bcF;
import X.C984690bce;
import X.C984830bcs;
import X.C985030bdC;
import X.C985040bdD;
import X.C985180bdR;
import X.C985240bdX;
import X.C987690bhU;
import X.C987930bhs;
import X.C989130bjo;
import X.C989900bl3;
import X.C990460blx;
import X.C990520bm3;
import X.C992230boo;
import X.C994330bsC;
import X.InterfaceC779410Ub2;
import X.InterfaceC972370bIm;
import X.InterfaceC972570bJ6;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC977860bRd;
import X.InterfaceC981130bWu;
import X.InterfaceC983760bb9;
import X.InterfaceC983770bbA;
import X.InterfaceC983900bbN;
import X.InterfaceC984500bcL;
import X.InterfaceC988390bic;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.manager.GrouponFeedbackManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.controller.NearbyC2RefreshPlayController;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.DelayRenderModule;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2PartlyRefreshResponse;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxHolderReleaseExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.NearbyC2AnchorMob;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2Feed extends AbstractC984520bcN<NearbyC2CardData, C973840bL9> implements InterfaceC973700bKv, InterfaceC977860bRd {
    public static final /* synthetic */ int g2 = 0;
    public final NearbyC2FeedCacheManager C1;
    public final Type H0;
    public boolean H1;
    public InterfaceC983760bb9 L0;
    public C983290baO L1;
    public InterfaceC983770bbA P0;
    public Boolean P1;
    public C0LRS T1;
    public final CopyOnWriteArrayList<InterfaceC779410Ub2> V0;
    public C0LRS V1;
    public final InterfaceC988390bic<?, ?> W;

    /* renamed from: X, reason: collision with root package name */
    public final NearbyC2DialogHelper f8712X;

    /* renamed from: Y, reason: collision with root package name */
    public final C982080bYR f8713Y;
    public final Lazy Z;
    public final CopyOnWriteArrayList<InterfaceC984500bcL> b1;
    public boolean b2;
    public final CopyOnWriteArrayList<Pair<View, Pair<AnimatorSet, AnimatorSet>>> g1;
    public final NearbyC2BridgeViewModel p1;
    public final C978050bRw u1;
    public final Map<String, Long> v1;
    public final Function0<Unit> x1;
    public final Function0<Unit> y1;

    @Override // X.InterfaceC980900bWX
    public final int J6() {
        return 1;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean Jd(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final Map<String, String> Je() {
        return null;
    }

    @Override // X.InterfaceC977860bRd
    public final String LJIILJJIL(List<String> list) {
        return null;
    }

    @Override // X.InterfaceC977860bRd
    public final void LJIJ(NearbyC2PartlyRefreshResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC977860bRd
    public final void LJJIII() {
    }

    @Override // X.InterfaceC977860bRd
    public final boolean LJJIJIIJIL() {
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final View Re(int i) {
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean bj(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean eb(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return false;
    }

    @Override // X.InterfaceC977860bRd
    public final List<NearbyC2CardData> LJIIL() {
        return this.D;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x056d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed.LJJIIZI():void");
    }

    @Override // X.InterfaceC980900bWX
    public final Pair<Integer, Integer> Cy0() {
        return Ri();
    }

    @Override // X.InterfaceC980900bWX
    public final int SC() {
        return FeedTab.RECOMMEND.getTabId();
    }

    @Override // X.InterfaceC980900bWX
    public final C978060bRx ta() {
        NearbyC2FeedData<ITEM> nearbyC2FeedData = this.E;
        if (nearbyC2FeedData != 0) {
            return nearbyC2FeedData.getFeedControlInfo();
        }
        return null;
    }

    public final boolean LJJIIJZLJL() {
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.g.getPageType());
        if ((nearbyBottomDialogStructLJIIIZ == null || nearbyBottomDialogStructLJIIIZ.getHalfScreen() == null) && !this.f8712X.LIZIZ.LJFF()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC980900bWX
    public final List<InterfaceC983900bbN> ha() {
        C985240bdX c985240bdX = this.S;
        if (c985240bdX != null) {
            return CollectionsKt__CollectionsKt.mutableListOf(c985240bdX);
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final List<FeedTabInfo> o7() {
        return CollectionsKt__CollectionsJVMKt.listOf(new FeedTabInfo(FeedTab.RECOMMEND.getTabId(), null, null, null, false, false, false, null, null));
    }

    @Override // X.InterfaceC1003420c6r
    public final int LIZLLL() {
        C2Model c2Model;
        C989130bjo c989130bjo = this.e;
        if (c989130bjo != null) {
            c2Model = c989130bjo.LIZJ;
        } else {
            c2Model = null;
        }
        if (c2Model != null) {
            return 1;
        }
        ArrayList arrayList = (ArrayList) this.D;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.areEqual(((NearbyC2CardData) listIterator.previous()).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                int iNextIndex = listIterator.nextIndex();
                if (iNextIndex >= 0) {
                    return 1 + iNextIndex;
                }
                return 0;
            }
        }
        return 0;
    }

    public final void LJIIZILJ() {
        Iterator<Pair<View, Pair<AnimatorSet, AnimatorSet>>> it = this.g1.iterator();
        while (it.hasNext()) {
            Pair<View, Pair<AnimatorSet, AnimatorSet>> next = it.next();
            next.getSecond().getFirst().cancel();
            next.getSecond().getSecond().cancel();
            ViewExtensionsKt.LJIIIZ(next.getFirst());
        }
        this.g1.clear();
    }

    @Override // X.InterfaceC977860bRd
    public final void LJJJIL() {
        RecyclerView.Adapter adapter;
        Pair<Integer, Integer> pairRi;
        int iCoerceAtLeast;
        RecyclerView recyclerView = this.z.getRecyclerView();
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C992230boo) && (pairRi = Ri()) != null && (iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(pairRi.getFirst().intValue(), this.K)) <= pairRi.getSecond().intValue()) {
            adapter.notifyItemRangeChanged(RangesKt___RangesKt.coerceAtLeast(pairRi.getFirst().intValue(), this.K), (pairRi.getSecond().intValue() - iCoerceAtLeast) + 1);
        }
    }

    @Override // X.InterfaceC983710bb4
    public final String qm0() {
        Object next;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        int iLIZ = C985180bdR.LIZ(6, this.g.getPageType());
        Iterator it = ((ArrayList) this.D).iterator();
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

    @Override // X.InterfaceC972370bIm
    public final C972350bIk<NearbyC2FeedData<NearbyC2CardData>, C973840bL9> LLIZ() {
        return new C972350bIk<>("feed", (InterfaceC972370bIm) this, (Function1) new ALambdaS907S0100000_23(this, 207), (List<? extends RefreshScene>) CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW), (List<? extends RefreshType>) CollectionsKt__CollectionsKt.arrayListOf(RefreshType.INIT, RefreshType.PULL_DOWN, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.CLICK_BOTTOM_NAV, RefreshType.LOAD_MORE, RefreshType.RETRY, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.CROSS_ENTRANCE_REFRESH_FULLY, RefreshType.CROSS_ENTRANCE_REFRESH_PARTLY, RefreshType.JSB_TRIGGER_FEED, RefreshType.JSB_TRIGGER_FEED_SETTING, RefreshType.JSB_TRIGGER_FEED_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING, RefreshType.COUPON_GET_SUCCESS, RefreshType.ORDER_MSG, RefreshType.FEED_CACHE_AFTER), (Function1<? super Boolean, Unit>) new ALambdaS907S0100000_23(this, 208), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0170 A[PHI: r1
      0x0170: PHI (r1v4 int) = (r1v3 int), (r1v13 int) binds: [B:87:0x016c, B:53:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ() {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed.LJJIJ():void");
    }

    @Override // X.InterfaceC985870beY
    public final void LJJ(NearbyC2CardData nearbyC2CardData) {
        this.B.LIZIZ(nearbyC2CardData);
    }

    @Override // X.InterfaceC980900bWX
    public final void WP0(InterfaceC983760bb9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.L0 = listener;
    }

    @Override // X.InterfaceC980900bWX
    public final void aO(InterfaceC983770bbA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.P0 = listener;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRemoveCard(C982230bYg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIJL(event.LIZ);
    }

    @Override // X.InterfaceC1003420c6r
    public final C1910480zhr LIZIZ(int i) {
        NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(this.D, i);
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getCardStyle();
        }
        return null;
    }

    @Override // X.InterfaceC1003420c6r
    public final String LIZJ(int i) {
        NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(this.D, i);
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getCardSubType();
        }
        return null;
    }

    public final void LJIJJLI(boolean z) {
        Iterator<AbstractC988070bi6> it = this.s.iterator();
        while (it.hasNext()) {
            it.next().l2(z);
        }
        LJIIZILJ();
    }

    @Override // X.InterfaceC985870beY
    public final boolean LJJJZ(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        GrouponFeedbackManager grouponFeedbackManager = this.B;
        grouponFeedbackManager.getClass();
        return grouponFeedbackManager.LJ.containsKey(cardId);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && obj != null && event.LIZ == 13) {
            this.f2763m.d.setValue(obj);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final View F5(String aid) {
        int iIntValue;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Integer numLJIL = LJIL(aid);
        if (numLJIL != null) {
            iIntValue = numLJIL.intValue();
        } else {
            iIntValue = -1;
        }
        int i = iIntValue + this.K;
        RecyclerView recyclerViewGX = gX();
        if (recyclerViewGX != null && (layoutManager = recyclerViewGX.getLayoutManager()) != null) {
            return layoutManager.findViewByPosition(i);
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final void Fb(int i) {
        int i2 = 0;
        for (Object obj : this.D) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CardFrameAttr cardFrameAttr = ((NearbyC2CardData) obj).getCardFrameAttr();
            if (cardFrameAttr != null && cardFrameAttr.getHighLightAttr() != null) {
                fd1(i2, i, null);
            }
            i2 = i3;
        }
    }

    public final NearbyC2FeedData<NearbyC2CardData> LJIILL(List<NearbyC2CardData> list) {
        NearbyC2FeedData<ITEM> nearbyC2FeedData = this.E;
        if (nearbyC2FeedData != 0) {
            return new NearbyC2FeedData<>(list, false, nearbyC2FeedData.getHasMore(), nearbyC2FeedData.isError(), nearbyC2FeedData.getExtra(), 0, null, false, false, null, 0, false, null, null);
        }
        return null;
    }

    public final Integer LJIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Iterator it = ((ArrayList) this.D).iterator();
        int i = 0;
        while (true) {
            String aid2 = null;
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = ((NearbyC2CardData) next).getAweme();
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                return Integer.valueOf(i);
            }
            i = i2;
        }
    }

    public final void LJJIFFI(boolean z) {
        NearbyPageType pageType;
        C985240bdX c985240bdX = this.S;
        if (c985240bdX != null && !z) {
            C984830bcs c984830bcs = NearbyC2FeedLynxHolderReleaseExp.LIZ;
            InterfaceC973680bKt interfaceC973680bKt = c985240bdX.LIZIZ;
            if (interfaceC973680bKt != null) {
                pageType = interfaceC973680bKt.getPageType();
            } else {
                pageType = null;
            }
            if (pageType == NearbyPageType.TAB_GROUP_BUY && ((C984830bcs) NearbyC2FeedLynxHolderReleaseExp.LIZIZ.getValue()).LIZJ() == 2) {
                CrashlyticsWrapper.log("NearbyC2FeedMemory", "handlePausePNormal: release when leave");
                c985240bdX.LIZJ("leave_page");
            }
        }
    }

    public final void LJJIJL(NearbyC2CardData nearbyC2CardData) {
        NearbyC2CardData nearbyC2CardData2;
        ArrayList arrayList = new ArrayList(this.D);
        arrayList.remove(nearbyC2CardData);
        C0LRS c0lrs = this.V1;
        if (c0lrs != null) {
            nearbyC2CardData2 = c0lrs.LIZ;
        } else {
            nearbyC2CardData2 = null;
        }
        if (Intrinsics.areEqual(nearbyC2CardData2, nearbyC2CardData)) {
            this.V1 = null;
        }
        this.T1 = null;
        this.b2 = false;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJIILL = LJIILL(arrayList);
        if (nearbyC2FeedDataLJIILL != null) {
            LJLJL(nearbyC2FeedDataLJIILL);
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        HomepageRefreshParams homepageRefreshParams;
        Intrinsics.checkNotNullParameter(params, "params");
        C975700bO9 c975700bO9 = params.LIZJ;
        if (c975700bO9 != null && (homepageRefreshParams = c975700bO9.LIZ) != null && homepageRefreshParams.requestFeed() && !AccountProxyService.userService().isLogin() && LLIZ().LJI) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NearbyC2Feed_onHomepageRequestStart");
            transmitHandler.post(new Runnable() { // from class: X.0bQ6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NearbyC2Feed nearbyC2Feed = this.a;
                    nearbyC2Feed.k.cl1(nearbyC2Feed.g);
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveEndEvent(final C0US1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC779410Ub2 interfaceC779410Ub2 = new InterfaceC779410Ub2() { // from class: X.0Uax
            @Override // X.InterfaceC779410Ub2
            public final boolean LIZ(Aweme aweme) {
                Room roomLIZ;
                if (aweme == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || roomLIZ.getRoomId() != event.LIZ) {
                    return false;
                }
                return true;
            }
        };
        if (this.b.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            LJJIL(CollectionsKt__CollectionsJVMKt.listOf(interfaceC779410Ub2));
        } else {
            this.V0.add(interfaceC779410Ub2);
        }
    }

    public final void LJJIJLIJ(Aweme aweme) {
        ArrayList arrayList = new ArrayList(this.D);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((NearbyC2CardData) next).getAweme(), aweme)) {
                arrayList2.add(next);
            }
        }
        NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2).get(0);
        if (nearbyC2CardData != null) {
            LJJIJL(nearbyC2CardData);
            RecyclerView recyclerView = this.z.getRecyclerView();
            if (recyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0baE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView.LayoutManager layoutManager;
                        StaggeredGridLayoutManager staggeredGridLayoutManager;
                        int iIntValue;
                        NearbyC2Feed nearbyC2Feed = this.a;
                        RecyclerView recyclerView2 = nearbyC2Feed.z.getRecyclerView();
                        if (recyclerView2 != null) {
                            layoutManager = recyclerView2.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                            Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                            if (numMaxOrNull != null) {
                                iIntValue = numMaxOrNull.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (((ArrayList) nearbyC2Feed.D).size() - iIntValue <= C1004360c8N.LIZ()) {
                                C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.LOAD_MORE, null, null, null, null, false, null, 0, 508), nearbyC2Feed.a);
                            }
                        }
                    }
                }, 500L);
            }
        }
    }

    public final void LJJIL(List<? extends InterfaceC779410Ub2> list) {
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJIILL;
        String aid;
        ArrayList arrayList = new ArrayList(this.D);
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (it.hasNext()) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
            if (C984440bcF.LIZIZ(nearbyC2CardData.getAweme(), list)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove aweme aid : ");
                Aweme aweme = nearbyC2CardData.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                CrashlyticsWrapper.log("NearbyC2Feed", StringBuilderCache.release(sb));
                it.remove();
                z = true;
            }
            Aweme aweme2 = nearbyC2CardData.getAweme();
            if (aweme2 != null && aweme2.isLive()) {
                nearbyC2CardData.setNeedReBind(false);
            }
        }
        if (z && (nearbyC2FeedDataLJIILL = LJIILL(arrayList)) != null) {
            LJLJL(nearbyC2FeedDataLJIILL);
        }
    }

    public final void LJJIZ(List<? extends InterfaceC984500bcL> list) {
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJIILL;
        ArrayList arrayList = new ArrayList(this.D);
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        while (it.hasNext()) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
            C984440bcF.LIZ(nearbyC2CardData, list, new ALambdaS246S0300000_23(nearbyC2CardData, (NearbyC2CardData) it, (Iterator<? extends NearbyC2CardData>) booleanRef, (Ref.BooleanRef) 18));
            Aweme aweme = nearbyC2CardData.getAweme();
            if (aweme != null && aweme.isLive()) {
                nearbyC2CardData.setNeedReBind(false);
            }
        }
        if (booleanRef.element && (nearbyC2FeedDataLJIILL = LJIILL(arrayList)) != null) {
            LJLJL(nearbyC2FeedDataLJIILL);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void j5(boolean z) {
        int iComputeVerticalScrollOffset;
        RecyclerView recyclerView;
        C984690bce c984690bce = this.C;
        if (c984690bce != null) {
            c984690bce.bl1(0);
        }
        RecyclerView recyclerView2 = this.z.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.scrollToPosition(0);
        }
        InterfaceC981130bWu interfaceC981130bWu = this.c;
        RecyclerView recyclerView3 = this.z.getRecyclerView();
        if (recyclerView3 != null) {
            iComputeVerticalScrollOffset = recyclerView3.computeVerticalScrollOffset();
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        interfaceC981130bWu.LJIIIZ(iComputeVerticalScrollOffset, this.f, false);
        NearbyC2Search.z = 1;
        if (z && C012Q.LIZ && (recyclerView = this.z.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0bcq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OScrollStateHelper oScrollStateHelper = this.z.o;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
                    }
                    this.y.LJII(false);
                }
            }, 1000L);
        }
        RecyclerView recyclerView4 = this.z.getRecyclerView();
        if (recyclerView4 != null) {
            TimonTransmit.android_view_View_post(recyclerView4, new Runnable() { // from class: X.0bcu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.M;
                    if (nearbyC2FeedPrerenderManager != null) {
                        nearbyC2FeedPrerenderManager.LIZLLL(Scene.BACK_TO_TOP, Direction.DOWN);
                    }
                }
            });
        }
        GrouponFeedbackManager.LIZ(this.B);
        C2005607md c2005607md = (C2005607md) this.Z.getValue();
        if (c2005607md != null) {
            c2005607md.b.setValue(0);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void kb(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 0) {
                j5(false);
            } else if (num.intValue() > 0) {
                C984690bce c984690bce = this.C;
                if (c984690bce != null) {
                    c984690bce.bl1(num.intValue());
                }
                RecyclerView recyclerView = this.z.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.smoothScrollBy(0, num.intValue());
                }
            }
            num.intValue();
            C2005607md c2005607md = (C2005607md) this.Z.getValue();
            if (c2005607md != null) {
                c2005607md.b.setValue(Integer.valueOf(num.intValue()));
            }
        }
    }

    @Override // X.InterfaceC983710bb4
    public final int kk(int i) {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        int iLIZ = C985180bdR.LIZ(i, this.g.getPageType());
        Iterator it = ((ArrayList) this.D).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
            if (Intrinsics.areEqual(nearbyC2CardData.getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType()) && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.getCardType() == iLIZ) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRemoveCardByAweme(C2015807oH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyPageType pageType = this.g.getPageType();
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        if (pageType == nearbyPageType) {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
            if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJFF()) {
                Aweme aweme = event.LIZ;
                LJJIJLIJ(aweme);
                C972830bJW<NearbyFeedColdCacheManager> c972830bJW2 = NearbyFeedColdCacheManager.LJIIJJI;
                NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(nearbyPageType);
                if (nearbyFeedColdCacheManagerLIZ != null) {
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    if (aid.length() != 0) {
                        nearbyFeedColdCacheManagerLIZ.LJIIIIZZ(NearbyFeedStyle.FULL, aid);
                        nearbyFeedColdCacheManagerLIZ.LJIIIIZZ(NearbyFeedStyle.DUAL, aid);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRemoveCardByAwemeInner(C2372109Bc event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyPageType pageType = this.g.getPageType();
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        if (pageType == nearbyPageType) {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
            if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJFF() && (aweme = event.LIZIZ) != null) {
                LJJIJLIJ(aweme);
                C972830bJW<NearbyFeedColdCacheManager> c972830bJW2 = NearbyFeedColdCacheManager.LJIIJJI;
                NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(nearbyPageType);
                if (nearbyFeedColdCacheManagerLIZ != null) {
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    if (aid.length() != 0) {
                        nearbyFeedColdCacheManagerLIZ.LJIIIIZZ(NearbyFeedStyle.FULL, aid);
                        nearbyFeedColdCacheManagerLIZ.LJIIIIZZ(NearbyFeedStyle.DUAL, aid);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC972370bIm
    /* renamed from: LJJJJI, reason: merged with bridge method [inline-methods] */
    public final void LJLJL(final NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.i.isDestroyed() && !this.i.isDetached()) {
            if (!data.isLoadMore()) {
                C972830bJW<NearbyC2AnchorMob> c972830bJW = NearbyC2AnchorMob.LIZJ;
                NearbyC2AnchorMob nearbyC2AnchorMobLIZ = C985040bdD.LIZ(this.g.getPageType());
                if (nearbyC2AnchorMobLIZ != null) {
                    ((HashSet) nearbyC2AnchorMobLIZ.LIZIZ).clear();
                }
                ((HashMap) this.v1).clear();
                ((HashMap) C987690bhU.LIZ).clear();
                if (!data.isCache()) {
                    NearbyC2RefreshPlayController nearbyC2RefreshPlayController = NearbyC2RefreshPlayController.LIZ;
                    NearbyC2RefreshPlayController.LIZJ(NearbyC2RefreshPlayController.AffectScene.REFRESH);
                    C979800bUl c979800bUlLJI = C989900bl3.LJI(NearbyPageType.TAB_NEARBY);
                    if (c979800bUlLJI != null && c979800bUlLJI.LIZIZ != null) {
                        NearbyC2RefreshPlayController.LJ.LIZJ();
                    } else {
                        NearbyC2RefreshPlayController.LJFF.LIZJ();
                    }
                }
                C987930bhs c987930bhs = (C987930bhs) this.o.getValue();
                if (c987930bhs != null) {
                    c987930bhs.f = 0;
                }
            } else {
                ((C983130ba8) this.p.getValue()).c.setValue(Unit.INSTANCE);
            }
            if (data.isLoadMore()) {
                C994330bsC.LJIIJ(this.g.getPageType(), "slide_up", null);
                C994330bsC.LJIIIZ(data.getCardList().size(), this.g.getPageType(), "fresh_dual_outer");
            }
            Runnable runnable = new Runnable() { // from class: X.0bbz
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:225:0x04db  */
                /* JADX WARN: Type inference failed for: r1v46, types: [X.0bTn] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 2092
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC984280bbz.run():void");
                }
            };
            NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.g.getPageType());
            if (nearbyUndertakePerfOptManagerLIZ != null) {
                nearbyUndertakePerfOptManagerLIZ.LIZIZ(runnable, DelayRenderModule.FEED, this.f2764t);
            } else {
                runnable.run();
            }
        }
    }

    @Override // X.InterfaceC980900bWX
    public final boolean i5(String aid) {
        int iIntValue;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Integer numLJIL = LJIL(aid);
        if (numLJIL != null) {
            iIntValue = numLJIL.intValue();
        } else {
            iIntValue = -1;
        }
        int i = iIntValue + this.K;
        RecyclerView recyclerView = this.z.getRecyclerView();
        Pair pair = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            pair = TuplesKt.to(Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition()), Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition()));
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstCompletelyVisibleItemPositions = staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstCompletelyVisibleItemPositions, "findFirstCompletelyVisibleItemPositions(...)");
            int iLIZIZ = C547560LSt.LIZIZ(-1, ArraysKt___ArraysKt.minOrNull(iArrFindFirstCompletelyVisibleItemPositions));
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastCompletelyVisibleItemPositions, "findLastCompletelyVisibleItemPositions(...)");
            pair = TuplesKt.to(Integer.valueOf(iLIZIZ), Integer.valueOf(C547560LSt.LIZIZ(-1, ArraysKt___ArraysKt.maxOrNull(iArrFindLastCompletelyVisibleItemPositions))));
        }
        if (pair == null || i < 0) {
            return false;
        }
        int iIntValue2 = ((Number) pair.getFirst()).intValue();
        if (i > ((Number) pair.getSecond()).intValue() || iIntValue2 > i) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, kotlin.Unit] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInsertCard(C982870bZi event) {
        boolean zAreEqual;
        NearbyContainerViewModel nearbyContainerViewModel;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        NearbyC2CardData nearbyC2CardData = event.LIZ;
        String str = event.LIZLLL;
        String str2 = event.LJ;
        C980760bWJ c980760bWJ = this.n;
        if (c980760bWJ != null && (mutableLiveData = c980760bWJ.i) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual && (((nearbyContainerViewModel = this.j) == null || nearbyContainerViewModel.getEnInsertCard()) && ((ArrayList) this.D).size() > 1)) {
            NearbyContainerViewModel nearbyContainerViewModel2 = this.j;
            if (nearbyContainerViewModel2 != null) {
                nearbyContainerViewModel2.setEnInsertCard(false);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyC2Feed$insertCardForPinTop$1(this, str2, new ArrayList(this.D), nearbyC2CardData, str, null), 2, null);
        }
        ?? r6 = Unit.INSTANCE;
        callResult.value = r6;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            LJJIJIL(event.LIZ, event.LIZIZ, event.LIZJ);
            callResult2.value = r6;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(C973460bKX data) {
        HomepageRefreshParams homepageRefreshParams;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ;
        HomepageRefreshParams homepageRefreshParams2;
        HomepageRefreshParams homepageRefreshParams3;
        Integer pullType;
        Integer pullType2;
        HomepageRefreshParams homepageRefreshParams4;
        Intrinsics.checkNotNullParameter(data, "data");
        HomepageRefreshParams homepageRefreshParams5 = data.d;
        int i = 0;
        if (homepageRefreshParams5 != null && homepageRefreshParams5.requestAll()) {
            NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ2 = C973480bKZ.LIZ(data);
            if (nearbyC2FeedDataLIZ2 != null) {
                LJLJL(nearbyC2FeedDataLIZ2);
                return;
            }
            return;
        }
        HomepageRefreshParams homepageRefreshParams6 = data.d;
        if (homepageRefreshParams6 == null || !homepageRefreshParams6.requestDiamond() || ((homepageRefreshParams4 = data.d) != null && homepageRefreshParams4.requestFeed())) {
            HomepageRefreshParams homepageRefreshParams7 = data.d;
            if (homepageRefreshParams7 == null || !homepageRefreshParams7.requestFeed() || ((homepageRefreshParams2 = data.d) != null && homepageRefreshParams2.requestDiamond())) {
                HomepageRefreshParams homepageRefreshParams8 = data.d;
                if (((homepageRefreshParams8 == null || !homepageRefreshParams8.requestDiamond()) && ((homepageRefreshParams = data.d) == null || !homepageRefreshParams.requestFeed())) || (nearbyC2FeedDataLIZ = C973480bKZ.LIZ(data)) == null) {
                    return;
                }
                LJLJL(nearbyC2FeedDataLIZ);
                return;
            }
            HomepageRefreshParams homepageRefreshParams9 = data.d;
            if ((homepageRefreshParams9 != null && (pullType2 = homepageRefreshParams9.getPullType()) != null && pullType2.intValue() == 2) || ((homepageRefreshParams3 = data.d) != null && (pullType = homepageRefreshParams3.getPullType()) != null && pullType.intValue() == 10)) {
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ3 = C973480bKZ.LIZ(data);
                if (nearbyC2FeedDataLIZ3 == null) {
                    return;
                }
                LJLJL(nearbyC2FeedDataLIZ3);
                return;
            }
            NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ4 = C973480bKZ.LIZ(data);
            if (nearbyC2FeedDataLIZ4 == null) {
                return;
            }
            Collection collection = this.D;
            if (collection != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) collection).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((NearbyC2CardData) next).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                        arrayList.add(next);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (nearbyC2FeedDataLIZ4.getCardList().isEmpty()) {
                        nearbyC2FeedDataLIZ4.getCardList().addAll(arrayList);
                    } else {
                        nearbyC2FeedDataLIZ4.getCardList().addAll(0, arrayList);
                    }
                }
            }
            for (Object obj : nearbyC2FeedDataLIZ4.getCardList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C547450LSi.LIZJ(i, (NearbyC2CardData) obj);
                i = i2;
            }
            LJLJL(nearbyC2FeedDataLIZ4);
            return;
        }
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZ5 = C973480bKZ.LIZ(data);
        if (nearbyC2FeedDataLIZ5 == null) {
            return;
        }
        Collection cardList = nearbyC2FeedDataLIZ5.getCardList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : cardList) {
            if (Intrinsics.areEqual(((NearbyC2CardData) obj2).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                arrayList2.add(obj2);
            }
        }
        Collection collection2 = this.D;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = ((ArrayList) collection2).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!Intrinsics.areEqual(((NearbyC2CardData) next2).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                arrayList3.add(next2);
            }
        }
        nearbyC2FeedDataLIZ5.getCardList().clear();
        nearbyC2FeedDataLIZ5.getCardList().addAll(arrayList2);
        nearbyC2FeedDataLIZ5.getCardList().addAll(arrayList3);
        for (Object obj3 : nearbyC2FeedDataLIZ5.getCardList()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C547450LSi.LIZJ(i, (NearbyC2CardData) obj3);
            i = i3;
        }
        LJLJL(nearbyC2FeedDataLIZ5);
    }

    @Override // X.InterfaceC980900bWX
    public final void CE(int i, int i2) {
        fd1(i, i2, null);
    }

    public final void LJJIJIL(NearbyC2CardData nearbyC2CardData, int i, int i2) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyC2Feed$insertCardForShowPosition$1(new ArrayList(this.D), i, i2, this, nearbyC2CardData, null), 2, null);
    }

    public final void LJJIJIIJI(NearbyC2CardData nearbyC2CardData, Integer num, Integer num2) {
        int iIntValue;
        ArrayList arrayList = new ArrayList(this.D);
        if (num != null) {
            iIntValue = num.intValue() + this.K;
        } else if (num2 == null) {
            return;
        } else {
            iIntValue = num2.intValue();
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyC2Feed$insertCardForDataList$1(this, arrayList, iIntValue, nearbyC2CardData, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    @Override // X.InterfaceC972370bIm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJZI(X.C973590bKk<X.C973840bL9> r19, kotlin.coroutines.CoroutineContext r20, kotlin.coroutines.Continuation<? super com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData<com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData>> r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed.LJJJJZI(X.0bKk, kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[PHI: r12
      0x0021: PHI (r12v1 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr) = 
      (r12v0 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr)
      (r12v4 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr)
     binds: [B:6:0x0017, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC980900bWX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fd1(int r10, int r11, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr r12) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed.fd1(int, int, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr):void");
    }

    @Override // X.InterfaceC985870beY
    public final void LJJIIJ(NearbyC2CardData nearbyC2CardData, ViewGroup itemView, boolean z, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.B.LIZLLL(nearbyC2CardData, itemView, z, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NearbyC2Feed(C981140bWv c2Context, InterfaceC981130bWu c2Container, InterfaceC988390bic interfaceC988390bic, C989130bjo c989130bjo, NearbyC2DialogHelper halfDialogHelper, C982080bYR fullPageClickRecognition) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2Container, "c2Container");
        Intrinsics.checkNotNullParameter(halfDialogHelper, "halfDialogHelper");
        Intrinsics.checkNotNullParameter(fullPageClickRecognition, "fullPageClickRecognition");
        NearbyPageType pageType = c2Context.getPageType();
        C990460blx lifecycleOwner = c2Context.getLifecycleOwner();
        final NearbyPageType pageType2 = c2Context.getPageType();
        super(pageType, lifecycleOwner, c2Container, CollectionsKt__CollectionsKt.arrayListOf(new C982310bYo(), NearbyC2RefreshPlayController.LIZ, C1017960cUJ.LIZ, new InterfaceC972570bJ6(pageType2) { // from class: X.0bdA
            public final NearbyPageType LIZ;

            @Override // X.InterfaceC972570bJ6
            public final void LIZ() {
            }

            @Override // X.InterfaceC972570bJ6
            public final boolean LIZIZ() {
                boolean z;
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.LIZ);
                if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJI()) {
                    z = true;
                } else {
                    z = false;
                }
                return !z;
            }

            {
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                this.LIZ = pageType2;
            }
        }, new C990520bm3(c2Context)), c989130bjo, C1002590c5W.LIZIZ(c2Context.getPageType()).LIZIZ(), C982350bYs.LIZ, c2Context, halfDialogHelper);
        this.W = interfaceC988390bic;
        this.f8712X = halfDialogHelper;
        this.f8713Y = fullPageClickRecognition;
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 205));
        this.H0 = new TypeToken<List<? extends String>>() { // from class: X.01mY
        }.getType();
        this.V0 = new CopyOnWriteArrayList<>();
        this.b1 = new CopyOnWriteArrayList<>();
        this.g1 = new CopyOnWriteArrayList<>();
        this.p1 = C982680bZP.LIZ(this.i, c2Context.getPageType());
        this.u1 = C981900bY9.LIZ(this.i, c2Context.getPageType());
        this.v1 = new HashMap();
        this.x1 = new ALambdaS854S0100000_23(this, 209);
        this.y1 = new ALambdaS854S0100000_23(this, 210);
        C972830bJW<NearbyC2FeedCacheManager> c972830bJW = NearbyC2FeedCacheManager.LJIJ;
        this.C1 = C974970bMy.LIZ(c2Context.getPageType());
        this.H1 = true;
    }
}
