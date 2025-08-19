package com.ss.android.ugc.aweme.discover.commodity;

import O.O;
import X.AbstractC883080Ydr;
import X.AbstractC897210Z1o;
import X.C015L;
import X.C0WJ0;
import X.C0Y11;
import X.C0Y5X;
import X.C0Y6Y;
import X.C0YET;
import X.C0YEU;
import X.C0YG6;
import X.C0YJ2;
import X.C0YLT;
import X.C0YM0;
import X.C0YVX;
import X.C0YWK;
import X.C0YZI;
import X.C0Z7D;
import X.C0Z8G;
import X.C0Z8H;
import X.C0ZJR;
import X.C1163990gHq;
import X.C1165780gKj;
import X.C1167980gOH;
import X.C1168140gOX;
import X.C1178580gfN;
import X.C1183500gnJ;
import X.C1972707hK;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C3156014d;
import X.C333401Az;
import X.C887540Yl3;
import X.C888000Yln;
import X.C889880Yop;
import X.C889920Yot;
import X.C890940YqX;
import X.C891030Yqg;
import X.C891080Yql;
import X.C891250Yr2;
import X.C891260Yr3;
import X.C893560Yul;
import X.C893960YvP;
import X.C894700Ywb;
import X.C895310Yxa;
import X.InterfaceC2295641Emd;
import X.InterfaceC872300Y3t;
import X.InterfaceC876570YKe;
import X.InterfaceC876950YLq;
import X.InterfaceC881850Ybs;
import X.InterfaceC881890Ybw;
import X.InterfaceC891070Yqk;
import X.InterfaceC893600Yup;
import X.InterfaceC900690ZEy;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityCardParam;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegateKt;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.topsection.HybridTopSectionManager;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.SearchActionRecordManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickDiggResManagerKt;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.settings.SearchMixVideoPlayFixSettings;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS1007S0100000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchGridCommodityAdapter extends AbstractC883080Ydr<SearchAggregateCommodity> implements C0Y11, C0YJ2, InterfaceC900690ZEy, InterfaceC876570YKe, InterfaceC2295641Emd<SearchAggregateCommodity>, ISearchCommodityAdapter, InterfaceC881850Ybs {
    public final SearchGridCommodityFragment G;
    public final RecyclerView H;
    public final Map<Integer, WeakReference<RecyclerView.ViewHolder>> H0;
    public final C1183500gnJ I;

    /* renamed from: J, reason: collision with root package name */
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> f9352J;
    public final LinkedHashSet<SearchAggregateCommodity> K;
    public boolean L;
    public final List<Integer> L0;
    public InterfaceC872300Y3t M;
    public a0 N;

    /* renamed from: O, reason: collision with root package name */
    public String f9353O;
    public String P;
    public final Map<Integer, Boolean> P0;
    public DynamicDocument Q;
    public final C889920Yot R;
    public final SearchCommodityCardParam S;
    public String T;
    public C0Y6Y U;
    public final InterfaceC876950YLq V;
    public boolean V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public C0YVX f9354X;

    /* renamed from: Y, reason: collision with root package name */
    public C0YM0 f9355Y;
    public int Z;
    public int b1;
    public HybridTopSectionManager g1;
    public final String p1;
    public final AsyncVhManager<SearchAggregateCommodity> u1;
    public final Lazy v1;

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // X.InterfaceC881850Ybs
    public final InterfaceC881890Ybw LLJJJJ() {
        return this.g1;
    }

    public final boolean LLZ() {
        if (this.g1 != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC876570YKe
    public final String getBtmPageId() {
        return this.G.N4;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
    public final int getPageType() {
        return ISearchCommodityAdapter.DefaultImpls.getPageType(this);
    }

    public final boolean LLZLI() {
        return Intrinsics.areEqual(this.f9353O, "double");
    }

    public final boolean LLZLL() {
        return Intrinsics.areEqual(this.f9353O, "single_card");
    }

    public final boolean LLZLLIL() {
        return Intrinsics.areEqual(this.f9353O, "single_column");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
    public final ISearchCommodityLynxParam getCommodityLynxParam() {
        if (C3156014d.LIZ()) {
            return this.S;
        }
        return null;
    }

    public final boolean LLZILL() {
        List<T> list = this.mItems;
        if (list != 0) {
            if (list.isEmpty() && this.K.isEmpty()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        HybridTopSectionManager hybridTopSectionManager;
        super.clearData();
        if (LLZ() && (hybridTopSectionManager = this.g1) != null) {
            hybridTopSectionManager.Zk1();
        }
    }

    @Override // X.C0YJ2
    public final void onResume() {
        C0Y6Y c0y6y = this.U;
        if (c0y6y != null) {
            c0y6y.onResume();
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YqZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a0 a0Var = this.a.N;
                if (a0Var != null) {
                    a0Var.LJIILL();
                }
            }
        });
        C891030Yqg c891030Yqg = (C891030Yqg) this.v1.getValue();
        if (c891030Yqg != null) {
            C888000Yln.LIZJ.LIZ(c891030Yqg);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
    public final Map<String, Object> getCurrentState() {
        int iIntValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("docs_visited", Integer.valueOf(this.Z));
        Integer numXV = this.G.xV();
        if (numXV != null) {
            iIntValue = numXV.intValue();
        } else {
            iIntValue = -1;
        }
        linkedHashMap.put("click_pos", Integer.valueOf(iIntValue));
        return linkedHashMap;
    }

    @Override // X.C0YJ2
    public final void onDestroy() {
        this.W = true;
        a0 a0Var = this.N;
        if (a0Var != null) {
            a0Var.LIZ();
        }
        C891030Yqg c891030Yqg = (C891030Yqg) this.v1.getValue();
        if (c891030Yqg != null) {
            C888000Yln.LIZJ.LIZLLL(c891030Yqg);
        }
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.u1;
        if (asyncVhManager != null) {
            asyncVhManager.LJII();
        }
    }

    @Override // X.C0YJ2
    public final void onPause() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YqY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a0 a0Var = this.a.N;
                if (a0Var != null) {
                    a0Var.LJIILJJIL();
                }
            }
        });
        if (!((Boolean) SearchMixVideoPlayFixSettings.LIZ.getValue()).booleanValue() || this.G.getUserVisibleHintCompat()) {
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZIZ = null;
    }

    @Override // X.InterfaceC2295471EmM
    public final int LLJJJ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<T> list = this.mItems;
        if (list != 0) {
            return list.indexOf(data);
        }
        return -1;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.L) {
            super.onBindFooterViewHolder(holder);
        }
    }

    @Override // X.InterfaceC2295471EmM
    /* renamed from: LLLZLZ, reason: merged with bridge method [inline-methods] */
    public final SearchAggregateCommodity LJFF(int i) {
        if (!LJJIJLIJ(i)) {
            return null;
        }
        return (SearchAggregateCommodity) this.mItems.get(i);
    }

    public final void LLZZ(RecyclerView.ViewHolder viewHolder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = viewHolder.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            layoutParams.setFullSpan(true);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return LLLZLL((SearchAggregateCommodity) obj);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C0Y6Y) {
            this.U = null;
        }
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.u1;
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJJIJLIJ(int i) {
        FragmentActivity activity;
        List<T> list = this.mItems;
        if (list != 0) {
            int size = list.size();
            SearchGridCommodityFragment searchGridCommodityFragment = this.G;
            if (searchGridCommodityFragment != null && searchGridCommodityFragment.getActivity() != null && !this.G.isDetached() && (((activity = this.G.getActivity()) == null || !activity.isFinishing()) && i >= 0 && i < size)) {
                return true;
            }
        }
        return false;
    }

    public final int LLLZZ(long j) {
        List<T> mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        Iterator it = mItems.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((SearchAggregateCommodity) it.next()).getDocId() != j) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final int getRealPosition(int i) {
        List<T> mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        Iterator it = mItems.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Integer resultType = ((SearchAggregateCommodity) it.next()).getResultType();
            if (resultType != null && resultType.intValue() == 11) {
                if (i2 != -1 && i >= i2) {
                    return RangesKt___RangesKt.coerceAtLeast(i - 2, 0);
                }
                return i;
            }
            i2++;
        }
        return i;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        ViewGroup viewGroupLIZIZ;
        AppBarLayout appBarLayout;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        if (this.N != null && this.M != null) {
            if (LLZ()) {
                HybridTopSectionManager hybridTopSectionManager = this.g1;
                if (hybridTopSectionManager == null || (appBarLayout = hybridTopSectionManager.f) == null || (viewGroupLIZIZ = C0WJ0.LIZIZ(appBarLayout)) == null) {
                    return;
                }
            } else {
                viewGroupLIZIZ = recyclerView;
            }
            a0 a0Var = this.N;
            Intrinsics.checkNotNull(a0Var);
            InterfaceC872300Y3t interfaceC872300Y3t = this.M;
            Intrinsics.checkNotNull(interfaceC872300Y3t);
            recyclerView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK(viewGroupLIZIZ, interfaceC872300Y3t, this, a0Var));
        }
    }

    @Override // X.InterfaceC900690ZEy
    public final RecyclerView.ViewHolder LJI(int i) {
        Map<Integer, WeakReference<RecyclerView.ViewHolder>> map;
        if (Intrinsics.areEqual(((LinkedHashMap) this.P0).get(Integer.valueOf(i)), Boolean.TRUE) && (map = this.H0) != null) {
            Reference reference = (Reference) ((LinkedHashMap) map).get(Integer.valueOf(i));
            if (reference != null && reference.get() != null) {
                return null;
            }
        }
        if (((ArrayList) this.L0).contains(Integer.valueOf(i))) {
            this.V0 = true;
        }
        if (this.W) {
            return null;
        }
        return createViewHolder(this.H, i);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
    public final void LLLFZ(int i) {
        int size;
        List<T> list = this.mItems;
        if (list != 0) {
            size = list.size();
        } else {
            size = -1;
        }
        if (size > i && i != -1) {
            Object objRemove = this.mItems.remove(i);
            notifyItemRemoved(i);
            C0ZJR c0zjrFX = this.G.fX();
            if (c0zjrFX != null) {
                try {
                    C0YZI<T> c0yzi = c0zjrFX.a;
                    if (objRemove == null) {
                        c0yzi.getClass();
                        return;
                    }
                    LinkedHashSet linkedHashSet = (LinkedHashSet) c0yzi.a.getValue();
                    if (linkedHashSet != null) {
                        linkedHashSet.remove(objRemove);
                    }
                    List list2 = (List) c0yzi.b.getValue();
                    if (list2 != null) {
                        list2.remove(objRemove);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.sea39", "remit", "java/lang/Throwable", ProfileManager.VERSION);
                    AbstractC897210Z1o.LJIIZILJ(c0zjrFX, th);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<SearchAggregateCommodity> list) {
        if (LLZ()) {
            int i = 0;
            if (list != null) {
                Iterator<SearchAggregateCommodity> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer resultType = it.next().getResultType();
                    if (resultType != null && resultType.intValue() == 9999) {
                        if (i2 >= 0) {
                            ArrayList arrayList = new ArrayList();
                            if (list != null) {
                                for (Object obj : list) {
                                    int i3 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    } else if (i > i2) {
                                        arrayList.add(obj);
                                    }
                                    i = i3;
                                }
                            }
                            FragmentActivity activity = this.G.getActivity();
                            if (activity != null) {
                                C890940YqX.LIZ(activity, this.G.hX()).hl1(4, arrayList);
                            }
                            super.LLLLZI(arrayList);
                            AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.u1;
                            if (asyncVhManager != null) {
                                asyncVhManager.LJIIJ();
                                return;
                            }
                            return;
                        }
                    } else {
                        i2++;
                    }
                }
            }
            FragmentActivity activity2 = this.G.getActivity();
            if (activity2 != null) {
                C890940YqX.LIZ(activity2, this.G.hX()).hl1(4, list);
            }
            super.LLLLZI(list);
            AsyncVhManager<SearchAggregateCommodity> asyncVhManager2 = this.u1;
            if (asyncVhManager2 != null) {
                asyncVhManager2.LJIIJ();
                return;
            }
            return;
        }
        FragmentActivity activity3 = this.G.getActivity();
        if (activity3 != null) {
            C890940YqX.LIZ(activity3, this.G.hX()).hl1(4, list);
        }
        super.LLLLZI(list);
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager3 = this.u1;
        if (asyncVhManager3 != null) {
            asyncVhManager3.LJIIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLZIL(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.List<T> r0 = r9.mItems
            r8 = -1
            if (r0 == 0) goto Ld0
            java.util.Iterator r7 = r0.iterator()
            r2 = 0
            r6 = 0
        L10:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r4 = r7.next()
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r4 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            r3 = 0
            if (r0 == 0) goto Lcd
            java.lang.String r1 = r0.getAid()
        L27:
            java.lang.String r0 = r10.getAid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r5 = 1
            if (r0 != 0) goto Lc4
            java.lang.Integer r0 = r4.getResultType()
            if (r0 == 0) goto L62
            int r1 = r0.intValue()
            r0 = 9
            if (r1 != r0) goto L62
            java.util.List r0 = r4.getUsers()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            com.ss.android.ugc.aweme.discover.model.SearchUser r0 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r0
            if (r0 == 0) goto Lcb
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getLiveInfo()
            if (r0 == 0) goto Lcb
            java.lang.String r1 = r0.getAid()
        L58:
            java.lang.String r0 = r10.getAid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lc4
        L62:
            java.lang.Integer r0 = r4.getResultType()
            if (r0 == 0) goto L94
            int r0 = r0.intValue()
            if (r0 != r5) goto L94
            com.ss.android.ugc.aweme.discover.model.Commodity r0 = r4.getCommodity()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.discover.model.VideoPlayInfo r0 = r0.getVideoPlayInfo()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.discover.model.Commodity r0 = r4.getCommodity()
            if (r0 == 0) goto Lc9
            com.ss.android.ugc.aweme.discover.model.VideoPlayInfo r0 = r0.getVideoPlayInfo()
            if (r0 == 0) goto Lc9
            java.lang.String r1 = r0.getVid()
        L8a:
            java.lang.String r0 = r10.getAid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lc4
        L94:
            java.lang.Integer r0 = r4.getResultType()
            if (r0 == 0) goto Lc5
            int r1 = r0.intValue()
            r0 = 99
            if (r1 != r0) goto Lc5
            com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch r0 = r4.getDynamicPatch()
            if (r0 == 0) goto Lba
            java.util.List r0 = r0.getAwemeList()
            if (r0 == 0) goto Lba
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto Lba
            java.lang.String r3 = r0.getAid()
        Lba:
            java.lang.String r0 = r10.getAid()
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto Lc5
        Lc4:
            return r6
        Lc5:
            int r6 = r6 + 1
            goto L10
        Lc9:
            r1 = r3
            goto L8a
        Lcb:
            r1 = r3
            goto L58
        Lcd:
            r1 = r3
            goto L27
        Ld0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter.LLZIL(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    @Override // X.AbstractC883080Ydr, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        SearchActionRecordManager searchActionRecordManager;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C891250Yr2) || (holder instanceof C891260Yr3)) {
            LLZZ(holder);
        } else if (holder instanceof C0Y6Y) {
            this.U = (C0Y6Y) holder;
        } else if (holder instanceof C893560Yul) {
            DynamicCardContext dynamicCardContext = ((C893560Yul) holder).h;
            Intrinsics.checkNotNullParameter(dynamicCardContext, "<this>");
            if (Intrinsics.areEqual(dynamicCardContext.LIZ("extra_layout_full_span"), Boolean.TRUE)) {
                ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
                if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                    layoutParams.setFullSpan(true);
                }
            }
        }
        C895310Yxa.LIZ().LIZIZ().LIZJ(holder, this.f9355Y);
        if (this.u1 != null) {
        }
        try {
            SearchGridCommodityFragment searchGridCommodityFragment = this.G;
            if (searchGridCommodityFragment != null && (searchActionRecordManager = searchGridCommodityFragment.V3) != null) {
                searchActionRecordManager.LIZ(LJFF(holder.getAdapterPosition()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.sea56", "ovatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
            DoubleClickDiggResManagerKt.logI("searchAdapter", O.C("recordShowAction error: ", th.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLLZLL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r11) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter.LLLZLL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1 A[PHI: r9
      0x00c1: PHI (r9v1 int) = (r9v0 int), (r9v4 int) binds: [B:47:0x00bd, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b4  */
    @Override // X.AbstractC883080Ydr, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> r12) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter.setData(java.util.List):void");
    }

    @Override // X.InterfaceC2295641Emd
    public final boolean LJJJJLI(C0Z7D handler, int i) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return false;
    }

    @Override // X.InterfaceC876570YKe
    public final void LJLIL(int i, Aweme aweme) {
        C0YVX c0yvx = this.f9354X;
        if (c0yvx != null) {
            c0yvx.LIZ(i, aweme);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter$setData$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<SearchAggregateCommodity, Integer, ItemMobParam> {
        public AnonymousClass3(Object obj) {
            super(2, obj, SearchGridCommodityAdapter.class, "newItemMobParam", "newItemMobParam(Lcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;I)Lcom/ss/android/ugc/aweme/search/mob/ItemMobParam;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ ItemMobParam invoke(SearchAggregateCommodity searchAggregateCommodity, Integer num) {
            return invoke(searchAggregateCommodity, num.intValue());
        }

        public final ItemMobParam invoke(SearchAggregateCommodity p0, int i) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((SearchGridCommodityAdapter) this.receiver).LLZLLLL(p0, i);
        }
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJLLL(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return false;
        }
        return Intrinsics.areEqual(obj, obj2);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
    public final void LJJIIZ(Uri uri, AnnieXLynxView enterView) {
        Intrinsics.checkNotNullParameter(enterView, "enterView");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Lazy lazy = TransitionAnimationHelper.LIZ;
        TransitionAnimationHelper.LJII(enterView, "product");
        SmartRouter.buildRoute(enterView.getContext(), uri.toString()).open();
    }

    public final RecyclerView.ViewHolder LLLZIL(int i, ViewGroup viewGroup) {
        if (SearchTool.LJIIJJI()) {
            Context context = this.G.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create miss : [");
            sb.append(i);
            sb.append(']');
            DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb), 1).show();
        }
        final View view = new View(viewGroup.getContext());
        return new RecyclerView.ViewHolder(view) { // from class: X.0Yqf
        };
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws ExecutionException, InterruptedException, TimeoutException {
        RecyclerView.ViewHolder viewHolderLJLJLLL;
        Intrinsics.checkNotNullParameter(parent, "parent");
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.u1;
        if (asyncVhManager != null) {
            viewHolderLJLJLLL = asyncVhManager.LIZLLL(i);
        } else {
            viewHolderLJLJLLL = LJLJLLL(i, false);
        }
        if (((ArrayList) this.L0).contains(Integer.valueOf(i)) && viewHolderLJLJLLL != null && this.V0) {
            this.V0 = false;
            this.H0.put(Integer.valueOf(i), new WeakReference<>(viewHolderLJLJLLL));
        }
        return viewHolderLJLJLLL;
    }

    public final void LLLZI(SearchAggregateCommodity item, final int i) {
        int size;
        List list;
        Intrinsics.checkNotNullParameter(item, "item");
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            size = list2.size();
        } else {
            size = -1;
        }
        if (size <= i) {
            return;
        }
        this.mItems.add(i, item);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YqW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View itemView;
                InterfaceC877010YLw interfaceC877010YLw;
                InterfaceC877010YLw interfaceC877010YLw2;
                Object objFindViewHolderForAdapterPosition = this.a.H.findViewHolderForAdapterPosition(i);
                View itemView2 = null;
                if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof InterfaceC877010YLw) && (interfaceC877010YLw2 = (InterfaceC877010YLw) objFindViewHolderForAdapterPosition) != null) {
                    itemView = interfaceC877010YLw2.getItemView();
                } else {
                    itemView = null;
                }
                Object objFindViewHolderForAdapterPosition2 = this.a.H.findViewHolderForAdapterPosition(i + 1);
                if (objFindViewHolderForAdapterPosition2 != null && (objFindViewHolderForAdapterPosition2 instanceof InterfaceC877010YLw) && (interfaceC877010YLw = (InterfaceC877010YLw) objFindViewHolderForAdapterPosition2) != null) {
                    itemView2 = interfaceC877010YLw.getItemView();
                }
                SearchGridCommodityAdapter searchGridCommodityAdapter = this.a;
                C901840ZJj c901840ZJj = searchGridCommodityAdapter.G.L4;
                if (c901840ZJj != null) {
                    c901840ZJj.z = itemView;
                    c901840ZJj.A = itemView2;
                }
                searchGridCommodityAdapter.notifyItemInserted(i);
            }
        });
        C0ZJR c0zjrFX = this.G.fX();
        if (c0zjrFX != null) {
            try {
                C0YZI<T> c0yzi = c0zjrFX.a;
                if (c0yzi.c) {
                    LinkedHashSet linkedHashSet = (LinkedHashSet) c0yzi.a.getValue();
                    if (linkedHashSet != null && linkedHashSet.add(item) && (list = (List) c0yzi.b.getValue()) != null) {
                        list.add(i, item);
                        return;
                    }
                    return;
                }
                List list3 = (List) c0yzi.b.getValue();
                if (list3 != null) {
                    list3.add(i, item);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.sea39", "aitbind", "java/lang/Throwable", ProfileManager.VERSION);
                AbstractC897210Z1o.LJIIZILJ(c0zjrFX, th);
            }
        }
    }

    @Override // X.AbstractC883080Ydr, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.Z = Math.max(i + 1, this.Z);
        try {
            if (!C891080Yql.LIZ) {
                this.D.LIZJ = 0;
            }
            this.D.LIZ(i, getBasicItemCount());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.sea56", "obibas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.u1;
        if (asyncVhManager != null) {
            asyncVhManager.LIZJ(i, holder);
        } else {
            LJJLIIIJJIZ(holder, i, false);
        }
        if (holder.getItemViewType() == 9999) {
            this.b1 = i;
        }
    }

    public final void LLLZL(List list, boolean z) {
        RecyclerView.ViewHolder viewHolderLJI;
        RecyclerView recyclerView;
        RecyclerView.RecycledViewPool recycledViewPool;
        Integer resultType;
        Boolean boolIsPreBindData;
        SearchAggregateCommodity searchAggregateCommodity;
        SearchAggregateCommodity searchAggregateCommodity2;
        Integer resultType2 = null;
        selectInfo = null;
        SelectInfo selectInfo = null;
        int i = 0;
        if (z) {
            int i2 = this.b1;
            SearchAggregateCommodity searchAggregateCommodityLJFF = LJFF(i2);
            if (i2 >= 0 && searchAggregateCommodityLJFF != null && (resultType = searchAggregateCommodityLJFF.getResultType()) != null && resultType.intValue() == 9999) {
                if (list != null && (searchAggregateCommodity2 = (SearchAggregateCommodity) list.get(0)) != null) {
                    boolIsPreBindData = searchAggregateCommodity2.isPreBindData();
                } else {
                    boolIsPreBindData = null;
                }
                searchAggregateCommodityLJFF.setPreBindData(boolIsPreBindData);
                if (list != null && (searchAggregateCommodity = (SearchAggregateCommodity) list.get(0)) != null) {
                    selectInfo = searchAggregateCommodity.getSelectInfo();
                }
                searchAggregateCommodityLJFF.setSelectInfo(selectInfo);
                i = i2;
            } else {
                String str = this.p1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceBindData return position: ");
                sb.append(i2);
                sb.append("， resultType: ");
                if (searchAggregateCommodityLJFF != null) {
                    resultType2 = searchAggregateCommodityLJFF.getResultType();
                }
                sb.append(resultType2);
                DoubleClickDiggResManagerKt.logI(str, StringBuilderCache.release(sb));
                return;
            }
        }
        Reference reference = (Reference) ((LinkedHashMap) this.H0).get(9999);
        if (reference == null || (viewHolderLJI = (RecyclerView.ViewHolder) reference.get()) == null) {
            this.V0 = true;
            viewHolderLJI = LJI(9999);
            if (viewHolderLJI != null && (recyclerView = this.H) != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
                recycledViewPool.putRecycledView(viewHolderLJI);
            }
        }
        this.P0.put(9999, Boolean.TRUE);
        if (viewHolderLJI != null) {
            bindViewHolder(viewHolderLJI, i);
        }
    }

    public final ItemMobParam LLZLLLL(SearchAggregateCommodity data, int i) {
        int iLJJIJIIJIL;
        String str;
        String str2;
        String ecomSceneId;
        ArrayList arrayList;
        String strLIZ;
        String searchEnterFromSecond;
        List<String> keywordList;
        List<String> keywordList2;
        SearchEnterParam searchEnterParam;
        Intrinsics.checkNotNullParameter(data, "data");
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
        if (SearchTabIndexRollbackSwitchSettings.LIZ().getEnable()) {
            iLJJIJIIJIL = this.G.w;
        } else if (iSearchCommonMobParamProviderLIZ != null) {
            iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        if (!C1168140gOX.LIZJ(this.G.getContext())) {
            iLJJIJIIJIL = C1165780gKj.LIZIZ("goods");
        }
        String str3 = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
            str2 = "";
        } else {
            str2 = iSearchCommonMobParamProviderLIZ.LJII(iLJJIJIIJIL).LIZ;
            str = iSearchCommonMobParamProviderLIZ.LJII(iLJJIJIIJIL).LIZIZ;
        }
        LogPbBean logPbBean = data.getLogPbBean();
        if (logPbBean == null) {
            logPbBean = new LogPbBean();
        }
        String imprId = logPbBean.getImprId();
        if (imprId == null) {
            imprId = "";
        }
        String strLJ = C1972707hK.LIZ.LJ(logPbBean);
        C0Y5X.LIZ.getClass();
        String strLIZ2 = C0YEU.LIZ(7);
        ISearchContext.LIZ.getClass();
        String strLIZ3 = C0YET.LIZ(7);
        SearchResultParam searchResultParam = this.B;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
            ecomSceneId = searchEnterParam.getEcomSceneId();
        } else {
            ecomSceneId = null;
        }
        SearchResultParam searchResultParam2 = this.B;
        if ((searchResultParam2 == null || (keywordList2 = searchResultParam2.getKeywordList()) == null || keywordList2.size() == 0) && !TextUtils.isEmpty(str)) {
            arrayList = new ArrayList();
            arrayList.add(str);
        } else {
            SearchResultParam searchResultParam3 = this.B;
            if (searchResultParam3 != null) {
                keywordList = searchResultParam3.getKeywordList();
            } else {
                keywordList = null;
            }
            arrayList = new ArrayList(keywordList);
        }
        try {
            strLIZ = C1167980gOH.LIZ.LIZ(this.G.o2());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.sea56", "neitmpar", "java/lang/Exception", ProfileManager.VERSION);
            strLIZ = null;
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str2);
        itemMobParam.LJIILJJIL = imprId;
        Intrinsics.checkNotNull(strLJ);
        itemMobParam.LJIILL(strLJ);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str);
        itemMobParam.LJI = arrayList;
        itemMobParam.LIZIZ = 7;
        itemMobParam.LJJ(strLIZ2);
        itemMobParam.LJIJI(strLIZ3);
        String str4 = this.P;
        if (str4 == null) {
            str4 = "";
        }
        itemMobParam.LJJJJIZL = str4;
        String str5 = this.f9353O;
        if (str5 != null) {
            str3 = str5;
        }
        itemMobParam.LJJJJJ = str3;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(129));
        itemMobParam.LJJL = strLIZ;
        itemMobParam.LJJJZ = ecomSceneId;
        SearchResultParam searchResultParam4 = this.B;
        if (searchResultParam4 != null) {
            searchEnterFromSecond = searchResultParam4.getSearchEnterFromSecond();
        } else {
            searchEnterFromSecond = null;
        }
        itemMobParam.LJJLIIIJJI = searchEnterFromSecond;
        return itemMobParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0273: INVOKE (r8 I:int), (r0 I:java.lang.String) STATIC call: X.0Z8G.LJIIL(int, java.lang.String):void A[MD:(int, java.lang.String):void (m)] (LINE:34079347), block:B:105:0x0273 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:5:0x0017, B:7:0x001d, B:12:0x0036, B:15:0x0043, B:17:0x0047, B:19:0x004d, B:20:0x006d, B:23:0x008e, B:25:0x0099, B:27:0x009d, B:29:0x00a3, B:30:0x00b9, B:33:0x00c5, B:44:0x00f2, B:45:0x00f8, B:47:0x00fe, B:49:0x0102, B:51:0x011a, B:52:0x012c, B:53:0x0132, B:55:0x0138, B:56:0x0148, B:58:0x014e, B:60:0x015b, B:67:0x016a, B:69:0x016e, B:70:0x0172, B:72:0x017d, B:77:0x0187, B:80:0x018e, B:82:0x0194, B:83:0x01a6, B:84:0x01c5, B:86:0x01cb, B:88:0x01cf, B:90:0x01e7, B:91:0x01f8, B:92:0x01fd, B:94:0x0203, B:96:0x0207, B:98:0x021f, B:99:0x0230, B:100:0x0235, B:101:0x0252), top: B:107:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0194 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:5:0x0017, B:7:0x001d, B:12:0x0036, B:15:0x0043, B:17:0x0047, B:19:0x004d, B:20:0x006d, B:23:0x008e, B:25:0x0099, B:27:0x009d, B:29:0x00a3, B:30:0x00b9, B:33:0x00c5, B:44:0x00f2, B:45:0x00f8, B:47:0x00fe, B:49:0x0102, B:51:0x011a, B:52:0x012c, B:53:0x0132, B:55:0x0138, B:56:0x0148, B:58:0x014e, B:60:0x015b, B:67:0x016a, B:69:0x016e, B:70:0x0172, B:72:0x017d, B:77:0x0187, B:80:0x018e, B:82:0x0194, B:83:0x01a6, B:84:0x01c5, B:86:0x01cb, B:88:0x01cf, B:90:0x01e7, B:91:0x01f8, B:92:0x01fd, B:94:0x0203, B:96:0x0207, B:98:0x021f, B:99:0x0230, B:100:0x0235, B:101:0x0252), top: B:107:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e7 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:5:0x0017, B:7:0x001d, B:12:0x0036, B:15:0x0043, B:17:0x0047, B:19:0x004d, B:20:0x006d, B:23:0x008e, B:25:0x0099, B:27:0x009d, B:29:0x00a3, B:30:0x00b9, B:33:0x00c5, B:44:0x00f2, B:45:0x00f8, B:47:0x00fe, B:49:0x0102, B:51:0x011a, B:52:0x012c, B:53:0x0132, B:55:0x0138, B:56:0x0148, B:58:0x014e, B:60:0x015b, B:67:0x016a, B:69:0x016e, B:70:0x0172, B:72:0x017d, B:77:0x0187, B:80:0x018e, B:82:0x0194, B:83:0x01a6, B:84:0x01c5, B:86:0x01cb, B:88:0x01cf, B:90:0x01e7, B:91:0x01f8, B:92:0x01fd, B:94:0x0203, B:96:0x0207, B:98:0x021f, B:99:0x0230, B:100:0x0235, B:101:0x0252), top: B:107:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021f A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:5:0x0017, B:7:0x001d, B:12:0x0036, B:15:0x0043, B:17:0x0047, B:19:0x004d, B:20:0x006d, B:23:0x008e, B:25:0x0099, B:27:0x009d, B:29:0x00a3, B:30:0x00b9, B:33:0x00c5, B:44:0x00f2, B:45:0x00f8, B:47:0x00fe, B:49:0x0102, B:51:0x011a, B:52:0x012c, B:53:0x0132, B:55:0x0138, B:56:0x0148, B:58:0x014e, B:60:0x015b, B:67:0x016a, B:69:0x016e, B:70:0x0172, B:72:0x017d, B:77:0x0187, B:80:0x018e, B:82:0x0194, B:83:0x01a6, B:84:0x01c5, B:86:0x01cb, B:88:0x01cf, B:90:0x01e7, B:91:0x01f8, B:92:0x01fd, B:94:0x0203, B:96:0x0207, B:98:0x021f, B:99:0x0230, B:100:0x0235, B:101:0x0252), top: B:107:0x0006 }] */
    @Override // X.InterfaceC2295641Emd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder LJLJLLL(int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter.LJLJLLL(int, boolean):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // X.InterfaceC2295641Emd
    public final /* bridge */ /* synthetic */ void LLIIL(RecyclerView.ViewHolder viewHolder, SearchAggregateCommodity searchAggregateCommodity, boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2295641Emd
    public final void LJJLIIIJJIZ(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        if (viewHolder == null) {
            return;
        }
        try {
            C0Z8G.LJIIIZ(viewHolder.getItemViewType(), i, "goods");
            EcommerceService.LIZ.getClass();
            C0YLT c0yltLIZIZ = C895310Yxa.LIZ().LIZIZ();
            List mItems = this.mItems;
            Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
            SearchGridCommodityFragment searchGridCommodityFragment = this.G;
            ALambdaS958S0100000_21 aLambdaS958S0100000_21 = new ALambdaS958S0100000_21(this, 5);
            SearchResultParam mSearchResultParam = this.B;
            Intrinsics.checkNotNullExpressionValue(mSearchResultParam, "mSearchResultParam");
            c0yltLIZIZ.LIZ(viewHolder, i, mItems, searchGridCommodityFragment, aLambdaS958S0100000_21, mSearchResultParam, new ALambdaS903S0100000_19(this, 442), this.L);
            if (!(viewHolder instanceof C0Y6Y)) {
                if (viewHolder instanceof C893560Yul) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    ((C893560Yul) viewHolder).LJJII(LLZLLLL((SearchAggregateCommodity) obj, getRealPosition(i)));
                    Object obj2 = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    LLLZIIL((C893560Yul) viewHolder, (SearchAggregateCommodity) obj2, getRealPosition(i), false);
                } else if (viewHolder instanceof C889880Yop) {
                    Object obj3 = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    ((C889880Yop) viewHolder).LJJII(LLZLLLL((SearchAggregateCommodity) obj3, getRealPosition(i)));
                    Object obj4 = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    SearchCommodityLynxViewHolder.u2((SearchCommodityLynxViewHolder) viewHolder, (SearchAggregateCommodity) obj4, getRealPosition(i));
                } else if (viewHolder instanceof SearchCommodityLynxViewHolder) {
                    Object obj5 = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    ((SearchCommodityLynxViewHolder) viewHolder).LJJII(LLZLLLL((SearchAggregateCommodity) obj5, getRealPosition(i)));
                    Object obj6 = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    SearchCommodityLynxViewHolder.u2((SearchCommodityLynxViewHolder) viewHolder, (SearchAggregateCommodity) obj6, getRealPosition(i));
                }
            } else {
                Object obj7 = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                ((C0Y6Y) viewHolder).LJJII(LLZLLLL((SearchAggregateCommodity) obj7, getRealPosition(i)));
                ((C0Y6Y) viewHolder).t2(((SearchAggregateCommodity) this.mItems.get(i)).getAweme(), null, null, null);
            }
            C1183500gnJ c1183500gnJ = this.I;
            Object obj8 = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
            c1183500gnJ.LLJJIJIL(i, viewHolder, (SearchAggregateCommodity) obj8);
        } finally {
            C887540Yl3.LIZ(viewHolder, i, (SearchAggregateCommodity) this.mItems.get(i), this.G.M4);
            int itemViewType = viewHolder.getItemViewType();
            RenderType renderType = RenderType.NATIVE;
            boolean z2 = this.E;
            Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
            C0Z8H c0z8h = new C0Z8H("goods", itemViewType, i, renderType, viewHolder, z2 ? 1 : 0, 0L, mapEmptyMap);
            C0Z8G.LJIIJ(c0z8h);
            RecyclerView.LayoutManager layoutManager = this.H.getLayoutManager();
            if (layoutManager instanceof InterfaceC891070Yqk) {
                ((InterfaceC891070Yqk) layoutManager).LJI(c0z8h);
            }
        }
    }

    public final void LLLZIIL(C893560Yul holder, SearchAggregateCommodity commodity, final int i, boolean z) {
        SearchCommodityDynamicPatch dynamicPatch;
        String schema;
        String waterfallLayoutSchema;
        String schema2;
        String rawData;
        int awemeIndex;
        List<Aweme> awemeList;
        Boolean notInjectAwemeList;
        int filteredInVideoDetail;
        Map linkedHashMap;
        String waterfallLayoutSchemaSingle;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        C889920Yot c889920Yot = this.R;
        int iLLLZLL = LLLZLL(commodity);
        c889920Yot.getClass();
        boolean zLJ = C889920Yot.LJ(iLLLZLL);
        SearchCommodityDynamicPatch dynamicPatch2 = commodity.getDynamicPatch();
        List<JsonElement> awemeListElement = null;
        if ((dynamicPatch2 == null || dynamicPatch2.getWaterfallLayoutSchemaSingle() == null) && (dynamicPatch = commodity.getDynamicPatch()) != null) {
            SearchCommodityDynamicPatch dynamicPatch3 = commodity.getDynamicPatch();
            if (dynamicPatch3 != null) {
                schema = dynamicPatch3.getSchema();
            } else {
                schema = null;
            }
            dynamicPatch.setWaterfallLayoutSchemaSingle(schema);
        }
        commodity.setRank(i);
        if (zLJ) {
            SearchCommodityDynamicPatch dynamicPatch4 = commodity.getDynamicPatch();
            if (dynamicPatch4 != null) {
                SearchCommodityDynamicPatch dynamicPatch5 = commodity.getDynamicPatch();
                if (dynamicPatch5 != null) {
                    waterfallLayoutSchemaSingle = dynamicPatch5.getWaterfallLayoutSchemaSingle();
                } else {
                    waterfallLayoutSchemaSingle = null;
                }
                dynamicPatch4.setSchema(waterfallLayoutSchemaSingle);
            }
            SearchCommodityDynamicPatch dynamicPatch6 = commodity.getDynamicPatch();
            if (dynamicPatch6 != null) {
                dynamicPatch6.useSingleRawData();
            }
            holder.itemView.setTag("need_decoration_for_single_lynx_card");
        } else {
            SearchCommodityDynamicPatch dynamicPatch7 = commodity.getDynamicPatch();
            if (dynamicPatch7 != null) {
                SearchCommodityDynamicPatch dynamicPatch8 = commodity.getDynamicPatch();
                if (dynamicPatch8 != null) {
                    waterfallLayoutSchema = dynamicPatch8.getWaterfallLayoutSchema();
                } else {
                    waterfallLayoutSchema = null;
                }
                dynamicPatch7.setSchema(waterfallLayoutSchema);
            }
            SearchCommodityDynamicPatch dynamicPatch9 = commodity.getDynamicPatch();
            if (dynamicPatch9 != null) {
                dynamicPatch9.useWaterfallRawData();
            }
            holder.itemView.setTag("need_decoration");
        }
        DynamicCardData dynamicCardData = new DynamicCardData();
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        SearchCommodityDynamicPatch dynamicPatch10 = commodity.getDynamicPatch();
        if (dynamicPatch10 != null) {
            schema2 = dynamicPatch10.getSchema();
        } else {
            schema2 = null;
        }
        searchDynamicPatch.setSchema(schema2);
        SearchCommodityDynamicPatch dynamicPatch11 = commodity.getDynamicPatch();
        if (dynamicPatch11 != null) {
            rawData = dynamicPatch11.getRawData();
        } else {
            rawData = null;
        }
        searchDynamicPatch.setRawData(rawData);
        SearchCommodityDynamicPatch dynamicPatch12 = commodity.getDynamicPatch();
        if (dynamicPatch12 != null) {
            awemeIndex = dynamicPatch12.getAwemeIndex();
        } else {
            awemeIndex = 0;
        }
        searchDynamicPatch.setAwemeIndex(awemeIndex);
        SearchCommodityDynamicPatch dynamicPatch13 = commodity.getDynamicPatch();
        if (dynamicPatch13 != null) {
            awemeList = dynamicPatch13.getAwemeList();
        } else {
            awemeList = null;
        }
        searchDynamicPatch.setAwemeList(awemeList);
        SearchCommodityDynamicPatch dynamicPatch14 = commodity.getDynamicPatch();
        if (dynamicPatch14 != null) {
            notInjectAwemeList = dynamicPatch14.getNotInjectAwemeList();
        } else {
            notInjectAwemeList = null;
        }
        searchDynamicPatch.setNotInjectAwemeList(notInjectAwemeList);
        SearchCommodityDynamicPatch dynamicPatch15 = commodity.getDynamicPatch();
        if (dynamicPatch15 != null) {
            filteredInVideoDetail = dynamicPatch15.getFilteredInVideoDetail();
        } else {
            filteredInVideoDetail = 0;
        }
        searchDynamicPatch.setFilteredInVideoDetail(filteredInVideoDetail);
        SearchCommodityDynamicPatch dynamicPatch16 = commodity.getDynamicPatch();
        if (dynamicPatch16 != null) {
            awemeListElement = dynamicPatch16.getAwemeListElement();
        }
        searchDynamicPatch.setAwemeListElement(awemeListElement);
        dynamicCardData.setDynamicPatch(searchDynamicPatch);
        commodity.setDynamicCardData(dynamicCardData);
        SearchDynamicPatch dynamicPatch17 = dynamicCardData.getDynamicPatch();
        if (dynamicPatch17 != null) {
            dynamicPatch17.getSchema();
        }
        Context context = this.G.getContext();
        if (context != null) {
            linkedHashMap = SearchCommodityBulletDelegateKt.LIZ(commodity.getLogInfo(), context, commodity, commodity.getLogPbBean(), holder.LJJJIL(), getCommodityLynxParam(), this.T);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("position", Integer.valueOf(i));
        linkedHashMap2.put("itemMobParam", holder.LJJJIL());
        linkedHashMap2.put("logPbBean", commodity.getLogPbBean());
        linkedHashMap2.put("search_result_params", this.B);
        linkedHashMap2.put("search_list_model", this.G.fX());
        linkedHashMap2.put("logData", new JSONObject(linkedHashMap));
        linkedHashMap2.put("commodity", commodity);
        C893960YvP c893960YvP = new C893960YvP(null, dynamicCardData, null, null, linkedHashMap2, null, new InterfaceC893600Yup() { // from class: X.0Yqj
            @Override // X.InterfaceC893600Yup
            public final int getAdapterPosition() {
                return i;
            }
        });
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ecommerceServiceLIZIZ.LJJLIIIJ(itemView);
        }
        holder.h.j.LJIILIIL = z;
        if (ABManager.getInstance().getIntValue(true, "goods_feelgood_card_remove_fix", 31744, 1) == 1) {
            holder.h.LIZJ().registerHolder(ISearchCommodityAdapter.class, this);
        }
        holder.t2(c893960YvP, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGridCommodityAdapter(SearchGridCommodityFragment fragment, RecyclerView recyclerView, SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter keywordReader, C0YWK loadMoreFunction, C1183500gnJ scrollMonitor, Function2 function2) {
        C0YG6 c0yg6LJIILJJIL;
        String tabType;
        FragmentActivity fragmentActivity;
        TabFeedModel tabFeedModelZk1;
        super(searchResultParam, keywordReader, loadMoreFunction, SearchLoadMoreRemainsAB.LIZ("goods"));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(keywordReader, "keywordReader");
        Intrinsics.checkNotNullParameter(loadMoreFunction, "loadMoreFunction");
        Intrinsics.checkNotNullParameter(scrollMonitor, "scrollMonitor");
        this.G = fragment;
        this.H = recyclerView;
        this.I = scrollMonitor;
        this.f9352J = function2;
        this.K = new LinkedHashSet<>();
        this.L = true;
        this.R = new C889920Yot();
        this.S = new SearchCommodityCardParam(fragment);
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = null;
        if (iCommercialFlowFeedServiceLIZ != null) {
            c0yg6LJIILJJIL = iCommercialFlowFeedServiceLIZ.LJIILJJIL();
        } else {
            c0yg6LJIILJJIL = null;
        }
        this.V = c0yg6LJIILJJIL;
        this.H0 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(9999);
        this.L0 = arrayList;
        this.P0 = new LinkedHashMap();
        this.b1 = -1;
        this.p1 = "CommodityAsyncVhManager";
        Context context = fragment.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (tabFeedModelZk1 = C1163990gHq.LIZ(fragmentActivity).Zk1(fragment.w)) != null) {
            tabType = tabFeedModelZk1.getTabType();
        } else {
            tabType = null;
        }
        if (C015L.LIZ() || ABManager.getInstance().getIntValue(true, "ecom_search_list_lynx_pre_render", 31744, 0) == 1 || C333401Az.LIZ()) {
            AsyncVhManager<SearchAggregateCommodity> asyncVhManager2 = new AsyncVhManager<>(recyclerView, this, new CachalotAsyncConfig(new C2295561EmV(new ALambdaS1007S0100000_21(this, 0), ABManager.getInstance().getIntValue(true, "lynx_list_preload_after_refresh", 31744, 0) == 1 ? new C894700Ywb() : null, new C2295541EmT(tabType == null ? "commodity" : tabType), false, false, 50), false, null, false, 0.0f, 0.0f, false, false, false, false, 2044));
            asyncVhManager2.LJFF();
            asyncVhManager = asyncVhManager2;
        }
        this.u1 = asyncVhManager;
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 193));
    }
}
