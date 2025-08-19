package com.ss.android.ugc.aweme.search.common.list;

import X.C08NC;
import X.C0XNL;
import X.C0Y11;
import X.C0YJ2;
import X.C0YWK;
import X.C0Z84;
import X.C333201Ax;
import X.C590250Myi;
import X.C879680YWd;
import X.C889920Yot;
import X.C890440Ypj;
import X.C891290Yr6;
import X.C891610Yrc;
import X.C891620Yrd;
import X.C891630Yre;
import X.C891660Yrh;
import X.C891780Yrt;
import X.InterfaceC1512505pI;
import X.InterfaceC2295641Emd;
import X.InterfaceC872300Y3t;
import X.InterfaceC881890Ybw;
import X.InterfaceC891700Yrl;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.event.ECSearchSafeEventBusWrapper;
import com.ss.android.ugc.aweme.search.common.helper.ECSearchCommodityCardParam;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import defpackage.v2;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class ESCommonList extends FrameLayout implements C0YJ2 {
    public final ECSearchRecyclerView a;
    public ESCommonListAdapter b;
    public C891610Yrc c;
    public final Map<String, JsEventSubscriber> d;
    public Fragment e;
    public C0YWK f;
    public final Lazy g;

    @Override // X.C0YJ2
    public final /* synthetic */ void onStop() {
    }

    public final InterfaceC2295641Emd<SearchAggregateCommodity> getAsyncLoad() {
        return this.b;
    }

    public final RecyclerView getInnerView() {
        return this.a;
    }

    public final C08NC getVHProducer() {
        return this.b;
    }

    public final void LJII() {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            eSCommonListAdapter.LLLLLLLLLL();
        }
    }

    private final C891660Yrh getUpdateListAdapterHelper() {
        return (C891660Yrh) this.g.getValue();
    }

    public final int getItemCount() {
        List<SearchAggregateCommodity> itemList = getItemList();
        if (itemList != null) {
            return itemList.size();
        }
        return 0;
    }

    public final List<SearchAggregateCommodity> getItemList() {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            return eSCommonListAdapter.mItems;
        }
        return null;
    }

    public final List<SearchAggregateCommodity> getItemListOfTopSection() {
        TopSectionManager topSectionManager;
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter == null || (topSectionManager = eSCommonListAdapter.E) == null) {
            return null;
        }
        return topSectionManager.e;
    }

    public final C889920Yot getLynxViewTypeManager() {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            return eSCommonListAdapter.f12054O;
        }
        return null;
    }

    public final InterfaceC881890Ybw getTopSectionManager() {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            return eSCommonListAdapter.E;
        }
        return null;
    }

    public final C0Z84 getVHManager() {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            return eSCommonListAdapter.N;
        }
        return null;
    }

    public final ECViewHolderParam getViewHolderParam() {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            return eSCommonListAdapter.P;
        }
        return null;
    }

    @Override // X.C0YJ2
    public final void onPause() {
        final ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Yrj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var;
                    C891630Yre c891630Yre = eSCommonListAdapter.K;
                    if (c891630Yre != null && (a0Var = c891630Yre.LIZ) != null) {
                        a0Var.LJIILJJIL();
                    }
                }
            });
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // X.C0YJ2
    public final void onDestroy() {
        a0 a0Var;
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            eSCommonListAdapter.f12053J = true;
            C891630Yre c891630Yre = eSCommonListAdapter.K;
            if (c891630Yre != null && (a0Var = c891630Yre.LIZ) != null) {
                a0Var.LIZ();
            }
            AsyncVhManager<SearchAggregateCommodity> asyncVhManager = eSCommonListAdapter.N;
            if (asyncVhManager != null) {
                asyncVhManager.LJII();
            }
        }
        C891660Yrh updateListAdapterHelper = getUpdateListAdapterHelper();
        if (updateListAdapterHelper != null) {
            ECSearchSafeEventBusWrapper eCSearchSafeEventBusWrapper = ECSearchSafeEventBusWrapper.LIZ;
            Iterator it = ((List) ECSearchSafeEventBusWrapper.LIZIZ.getValue()).iterator();
            while (it.hasNext()) {
                Reference reference = (Reference) it.next();
                if (updateListAdapterHelper == reference.get() || reference.get() == null) {
                    it.remove();
                }
            }
        }
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
    }

    @Override // X.C0YJ2
    public final void onResume() {
        final ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Yrg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var;
                    a0 a0Var2;
                    int i = AnonymousClass0131.LIZ;
                    long j = AnonymousClass0131.LIZ;
                    if (j > 0) {
                        C891630Yre c891630Yre = eSCommonListAdapter.K;
                        if (c891630Yre != null && (a0Var2 = c891630Yre.LIZ) != null) {
                            a0Var2.LJIILLIIL(j);
                            return;
                        }
                        return;
                    }
                    C891630Yre c891630Yre2 = eSCommonListAdapter.K;
                    if (c891630Yre2 == null || (a0Var = c891630Yre2.LIZ) == null) {
                        return;
                    }
                    a0Var.LJIILL();
                }
            });
        }
        C891660Yrh updateListAdapterHelper = getUpdateListAdapterHelper();
        if (updateListAdapterHelper != null) {
            ECSearchSafeEventBusWrapper eCSearchSafeEventBusWrapper = ECSearchSafeEventBusWrapper.LIZ;
            ECSearchSafeEventBusWrapper.LIZ(updateListAdapterHelper);
        }
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
            EventCenter.registerJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
    }

    public final void setShowFooter(boolean z) {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            eSCommonListAdapter.setShowFooter(z);
        }
    }

    public final void setVHLifecycleListener(InterfaceC891700Yrl interfaceC891700Yrl) {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            eSCommonListAdapter.H = interfaceC891700Yrl;
        }
    }

    public final void LJ(int i) {
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null && eSCommonListAdapter.getItemCount() > i && i >= 0) {
            eSCommonListAdapter.mItems.remove(i);
            eSCommonListAdapter.notifyItemRemoved(i);
        }
    }

    public final void setLoadMoreListener(final C0YWK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            eSCommonListAdapter.o = new InterfaceC1512505pI() { // from class: X.0Yr7
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    listener.loadMore();
                }
            };
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.lis.ESCommonList", "com_ss_android_ugc_aweme_search_common_list_ESCommonList_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<SearchAggregateCommodity> list) {
        ESCommonListAdapter eSCommonListAdapter;
        Collection collection;
        String currentSearchId;
        if (list != null && (eSCommonListAdapter = this.b) != null && !CollectionUtils.isEmpty(list) && (collection = eSCommonListAdapter.mItems) != null && !collection.isEmpty()) {
            String currentSearchId2 = ((SearchAggregateCommodity) eSCommonListAdapter.mItems.get(0)).getCurrentSearchId();
            SearchAggregateCommodity searchAggregateCommodity = list.get(0);
            if (searchAggregateCommodity != null) {
                currentSearchId = searchAggregateCommodity.getCurrentSearchId();
            } else {
                currentSearchId = null;
            }
            if (Intrinsics.areEqual(currentSearchId2, currentSearchId)) {
                List<T> list2 = eSCommonListAdapter.mItems;
                Intrinsics.checkNotNull(list);
                list2.addAll(list);
                int size = list.size();
                if (eSCommonListAdapter.isShowFooter()) {
                    eSCommonListAdapter.notifyItemRangeInserted(eSCommonListAdapter.v - 1, size);
                    eSCommonListAdapter.notifyItemChanged(eSCommonListAdapter.getItemCount() - 1);
                } else {
                    eSCommonListAdapter.notifyItemRangeInserted(eSCommonListAdapter.v, size);
                }
            }
        }
    }

    public final void setUpViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        String enterFrom;
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        final ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            C0Y11 c0y11 = null;
            if (eCViewHolderParam != null) {
                eCViewHolderParam.setFragment(eSCommonListAdapter.B);
                ECSearchParam eCSearchParam = eSCommonListAdapter.C;
                if (eCSearchParam != null) {
                    enterFrom = eCSearchParam.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                eCViewHolderParam.setEnterFrom(enterFrom);
                C891630Yre c891630Yre = eSCommonListAdapter.K;
                if (c891630Yre != null) {
                    interfaceC872300Y3t = c891630Yre.LIZIZ;
                } else {
                    interfaceC872300Y3t = null;
                }
                eCViewHolderParam.setContainerStatusProvider(interfaceC872300Y3t);
                C891630Yre c891630Yre2 = eSCommonListAdapter.K;
                if (c891630Yre2 != null) {
                    a0Var = c891630Yre2.LIZ;
                } else {
                    a0Var = null;
                }
                eCViewHolderParam.setScrollManager(a0Var);
                C891630Yre c891630Yre3 = eSCommonListAdapter.K;
                if (c891630Yre3 != null) {
                    c0y11 = c891630Yre3.LIZJ;
                }
                eCViewHolderParam.LJ = c0y11;
                eCViewHolderParam.LJII = new ISearchCommodityAdapter() { // from class: X.0Yqs
                    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
                    public final int getPageType() {
                        ECSearchParam eCSearchParam2 = eSCommonListAdapter.C;
                        if (eCSearchParam2 != null) {
                            return eCSearchParam2.getPageType();
                        }
                        return 1;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
                    public final ISearchCommodityLynxParam getCommodityLynxParam() {
                        Fragment fragment;
                        boolean z = true;
                        if (SettingsManager.getInstance().getIntValue("ec_ecom_search_lynx_goods_bind_opt_switch", 1) != 1) {
                            z = false;
                        }
                        if (!z || (fragment = eSCommonListAdapter.B) == null) {
                            return null;
                        }
                        return new ECSearchCommodityCardParam(fragment);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
                    public final Map<String, Object> getCurrentState() {
                        int i;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C890440Ypj c890440YpjLLLZIL = eSCommonListAdapter.LLLZIL();
                        if (c890440YpjLLLZIL != null) {
                            i = c890440YpjLLLZIL.i;
                        } else {
                            i = 0;
                        }
                        linkedHashMap.put("docs_visited", Integer.valueOf(i));
                        linkedHashMap.put("click_pos", -1);
                        linkedHashMap.put("ecom_search_saas", Boolean.TRUE);
                        return linkedHashMap;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
                    public final void LLLFZ(int i) {
                        eSCommonListAdapter.D.LJ(i);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter
                    public final void LJJIIZ(Uri uri, AnnieXLynxView enterView) {
                        Intrinsics.checkNotNullParameter(enterView, "enterView");
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Lazy lazy = TransitionAnimationHelper.LIZ;
                        TransitionAnimationHelper.LJII(enterView, "product");
                        SmartRouter.buildRoute(enterView.getContext(), uri.toString()).open();
                    }
                };
            } else {
                eCViewHolderParam = null;
            }
            eSCommonListAdapter.P = eCViewHolderParam;
        }
    }

    public final void LIZJ(C891610Yrc c891610Yrc) {
        C891780Yrt c891780Yrt;
        TopSectionManager topSectionManager;
        ECSearchBizScene eCSearchBizScene;
        Context context;
        Lifecycle lifecycle;
        C891620Yrd c891620Yrd;
        CachalotAsyncConfig<SearchAggregateCommodity> cachalotAsyncConfig;
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager;
        RecyclerView innerView;
        this.c = c891610Yrc;
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            eSCommonListAdapter.K = c891610Yrc.LIZ;
        }
        C590250Myi c590250Myi = null;
        if (eSCommonListAdapter != null && (cachalotAsyncConfig = c891610Yrc.LIZJ) != null) {
            if (C333201Ax.LIZ() && (innerView = eSCommonListAdapter.D.getInnerView()) != null) {
                asyncVhManager = new AsyncVhManager<>(innerView, eSCommonListAdapter, cachalotAsyncConfig);
                asyncVhManager.LJFF();
            } else {
                asyncVhManager = null;
            }
            eSCommonListAdapter.N = asyncVhManager;
        }
        ESCommonListAdapter eSCommonListAdapter2 = this.b;
        if (eSCommonListAdapter2 != null) {
            C891610Yrc c891610Yrc2 = this.c;
            if (c891610Yrc2 != null && (c891620Yrd = c891610Yrc2.LIZIZ) != null) {
                eSCommonListAdapter2.L = c891620Yrd;
                eSCommonListAdapter2.I = new C891290Yr6(2, c891620Yrd.LIZ, eSCommonListAdapter2);
            }
            C891610Yrc c891610Yrc3 = this.c;
            if (c891610Yrc3 != null && (c891780Yrt = c891610Yrc3.LIZLLL) != null && c891780Yrt.LIZIZ != null) {
                eSCommonListAdapter2.M = c891780Yrt;
                if (c891780Yrt != null && c891780Yrt.LIZ) {
                    Fragment fragment = eSCommonListAdapter2.B;
                    if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
                        topSectionManager = (TopSectionManager) ViewModelProviders.of(fragment).get(TopSectionManager.class);
                    } else {
                        topSectionManager = null;
                    }
                    eSCommonListAdapter2.E = topSectionManager;
                    if (topSectionManager != null) {
                        Fragment fragment2 = eSCommonListAdapter2.B;
                        ECSearchParam eCSearchParam = eSCommonListAdapter2.C;
                        AppBarLayout appBarLayout = c891780Yrt.LIZIZ;
                        AsyncVhManager<SearchAggregateCommodity> asyncVhManager2 = eSCommonListAdapter2.N;
                        ESCommonListAdapter$configTopSection$1 eSCommonListAdapter$configTopSection$1 = new ESCommonListAdapter$configTopSection$1(eSCommonListAdapter2);
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                        System.currentTimeMillis();
                        topSectionManager.b = fragment2;
                        topSectionManager.c = eCSearchParam;
                        appBarLayout.setTag("new_srp_arch");
                        topSectionManager.h = appBarLayout;
                        topSectionManager.f = asyncVhManager2;
                        topSectionManager.g = eSCommonListAdapter$configTopSection$1;
                        Fragment fragment3 = topSectionManager.b;
                        if (fragment3 != null && (lifecycle = fragment3.getLifecycle()) != null) {
                            lifecycle.addObserver(topSectionManager);
                        }
                        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(fragment2);
                        topSectionManager.d = c890440YpjLIZ;
                        if (c890440YpjLIZ == null || (eCSearchBizScene = c890440YpjLIZ.c) == null) {
                            eCSearchBizScene = ECSearchBizScene.EC_SEARCH;
                        }
                        topSectionManager.n = eCSearchBizScene;
                        topSectionManager.Yk1();
                        Fragment fragment4 = topSectionManager.b;
                        if (fragment4 != null && (context = fragment4.getContext()) != null) {
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setId(R.id.g_0_res_0x7f0a3341);
                            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager.addFilterCardSection()");
                            frameLayout.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                            topSectionManager.j = frameLayout;
                            AppBarLayout appBarLayout2 = topSectionManager.h;
                            if (appBarLayout2 != null) {
                                AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, -2);
                                layoutParams.setScrollFlags(1);
                                appBarLayout2.addView(frameLayout, layoutParams);
                            }
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setId(R.id.g_2_res_0x7f0a3343);
                            SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager.addFilterCardSection()");
                            topSectionManager.k = frameLayout2;
                            AppBarLayout appBarLayout3 = topSectionManager.h;
                            if (appBarLayout3 != null) {
                                AppBarLayout.LayoutParams layoutParams2 = new AppBarLayout.LayoutParams(-1, -2);
                                layoutParams2.setScrollFlags(4);
                                appBarLayout3.addView(frameLayout2, layoutParams2);
                            }
                        }
                    }
                }
            }
        }
        ECSearchRecyclerView eCSearchRecyclerView = this.a;
        if (eCSearchRecyclerView != null) {
            C891610Yrc c891610Yrc4 = this.c;
            if (c891610Yrc4 != null) {
                c590250Myi = c891610Yrc4.LJ;
            }
            eCSearchRecyclerView.b = c590250Myi;
        }
    }

    public final void LIZ(SearchAggregateCommodity item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null && eSCommonListAdapter.getItemCount() > i && i >= 0) {
            List<T> list = eSCommonListAdapter.mItems;
            if (list != 0) {
                list.add(i, item);
            }
            eSCommonListAdapter.notifyItemInserted(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(List<SearchAggregateCommodity> list, boolean z) {
        if (list == 0) {
            return;
        }
        if (z) {
            ESCommonListAdapter eSCommonListAdapter = this.b;
            if (eSCommonListAdapter != null) {
                eSCommonListAdapter.setData(list);
                return;
            }
            return;
        }
        ESCommonListAdapter eSCommonListAdapter2 = this.b;
        if (eSCommonListAdapter2 == null) {
            return;
        }
        eSCommonListAdapter2.mItems = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ESCommonList(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new LinkedHashMap();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e2b, this, true);
        this.a = (ECSearchRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.es4);
    }

    public final void LJI(String format, boolean z) {
        Function1<String, Integer> function1;
        C891290Yr6 c891290Yr6;
        int iIntValue;
        Intrinsics.checkNotNullParameter(format, "format");
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            if (!Intrinsics.areEqual(eSCommonListAdapter.G, format)) {
                eSCommonListAdapter.G = format;
                if (z) {
                    eSCommonListAdapter.notifyDataSetChanged();
                }
            }
            C891620Yrd c891620Yrd = eSCommonListAdapter.L;
            if (c891620Yrd != null && (function1 = c891620Yrd.LIZIZ) != null && (c891290Yr6 = eSCommonListAdapter.I) != null && c891290Yr6.LJ != (iIntValue = function1.invoke(format).intValue())) {
                c891290Yr6.LJ = iIntValue;
                c891290Yr6.LIZLLL = iIntValue * c891290Yr6.LIZ;
            }
        }
    }

    public final void LIZLLL(List list, boolean z) {
        int iIntValue;
        RecyclerView.ViewHolder viewHolderLJI;
        RecyclerView innerView;
        RecyclerView.RecycledViewPool recycledViewPool;
        Integer resultType;
        Boolean boolIsPreBindData;
        SearchAggregateCommodity searchAggregateCommodity;
        SearchAggregateCommodity searchAggregateCommodity2;
        ESCommonListAdapter eSCommonListAdapter = this.b;
        if (eSCommonListAdapter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preBindData viewType = ");
            sb.append(22);
            sb.append(", useCachePosition = ");
            sb.append(z);
            sb.append(" cacheViewPosition = ");
            Integer num = (Integer) ((LinkedHashMap) eSCommonListAdapter.T).get(22);
            int iIntValue2 = -1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            sb.append(iIntValue);
            Logger.d("ESCommonList", StringBuilderCache.release(sb));
            Integer resultType2 = null;
            selectInfo = null;
            SelectInfo selectInfo = null;
            int i = 0;
            if (z) {
                Integer num2 = (Integer) ((LinkedHashMap) eSCommonListAdapter.T).get(22);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                SearchAggregateCommodity searchAggregateCommodityLLLZIIL = eSCommonListAdapter.LJFF(iIntValue2);
                if (iIntValue2 >= 0 && searchAggregateCommodityLLLZIIL != null && (resultType = searchAggregateCommodityLLLZIIL.getResultType()) != null && resultType.intValue() == 22) {
                    if (list != null && (searchAggregateCommodity2 = (SearchAggregateCommodity) list.get(0)) != null) {
                        boolIsPreBindData = searchAggregateCommodity2.isPreBindData();
                    } else {
                        boolIsPreBindData = null;
                    }
                    searchAggregateCommodityLLLZIIL.setPreBindData(boolIsPreBindData);
                    if (list != null && (searchAggregateCommodity = (SearchAggregateCommodity) list.get(0)) != null) {
                        selectInfo = searchAggregateCommodity.getSelectInfo();
                    }
                    searchAggregateCommodityLLLZIIL.setSelectInfo(selectInfo);
                    i = iIntValue2;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("forceBindData return position: ");
                    sb2.append(iIntValue2);
                    sb2.append("， resultType: ");
                    if (searchAggregateCommodityLLLZIIL != null) {
                        resultType2 = searchAggregateCommodityLLLZIIL.getResultType();
                    }
                    sb2.append(resultType2);
                    Logger.e("ESCommonList", StringBuilderCache.release(sb2));
                    return;
                }
            }
            Reference reference = (Reference) ((LinkedHashMap) eSCommonListAdapter.R).get(22);
            if (reference == null || (viewHolderLJI = (RecyclerView.ViewHolder) reference.get()) == null) {
                eSCommonListAdapter.Q = true;
                viewHolderLJI = eSCommonListAdapter.LJI(22);
                if (viewHolderLJI != null && (innerView = eSCommonListAdapter.D.getInnerView()) != null && (recycledViewPool = innerView.getRecycledViewPool()) != null) {
                    recycledViewPool.putRecycledView(viewHolderLJI);
                }
            }
            eSCommonListAdapter.U.put(22, Boolean.TRUE);
            if (viewHolderLJI != null) {
                eSCommonListAdapter.bindViewHolder(viewHolderLJI, i);
            }
        }
    }
}
