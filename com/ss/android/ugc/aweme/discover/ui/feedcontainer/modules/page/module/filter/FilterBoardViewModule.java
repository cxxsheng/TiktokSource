package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter;

import X.C0YSH;
import X.C0Z12;
import X.C0Z14;
import X.C0Z2H;
import X.C0Z4H;
import X.C0Z4L;
import X.C0ZHL;
import X.C1168140gOX;
import X.C1172030gUo;
import X.C1175790gas;
import X.C1176270gbe;
import X.C1182750gm6;
import X.C1186380grx;
import X.C1186860gsj;
import X.C1186910gso;
import X.C1187770guC;
import X.C1188860gvx;
import X.C470450IQe;
import X.C880410YYy;
import X.C880420YYz;
import X.C898510Z6o;
import X.InterfaceC1186710gsU;
import X.InterfaceC1186810gse;
import X.InterfaceC1187200gtH;
import X.InterfaceC1188120gul;
import X.InterfaceC1188230guw;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import X.InterfaceC900300ZDl;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.result.ActivityResultCaller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter.FilterBoardViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterComponentManager;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.FilterBoardView;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.contentfilter.ContentFilterResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FilterBoardViewModule extends BaseModule implements InterfaceC1186810gse, InterfaceC1188230guw, InterfaceC1186710gsU, InterfaceC900300ZDl, C0Z4L {
    public boolean d;
    public FilterViewModel f;
    public C0Z4H<C898510Z6o> h;
    public InterfaceC891850Ys0<?> i;
    public C0Z12 j;
    public RequestLocationModule k;
    public InterfaceC887880Ylb<?, C898510Z6o> l;

    /* renamed from: m, reason: collision with root package name */
    public C1188860gvx f9521m;
    public InterfaceC884120YfX n;
    public boolean q;
    public String r;

    /* renamed from: t, reason: collision with root package name */
    public C470450IQe f9522t;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 182));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 183));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(249));
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 184));

    @Override // X.InterfaceC900300ZDl
    public final void LLLLLL() {
    }

    @Override // X.InterfaceC1186710gsU
    public final void changeShowFormat(C1182750gm6 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1188230guw
    public final Boolean d0() {
        return null;
    }

    @Override // X.InterfaceC1186710gsU
    public final String getCurrentFormat() {
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public final InterfaceC1186710gsU getLayoutFormatSwitch() {
        return this;
    }

    @Override // X.InterfaceC1186810gse
    public final InterfaceC1188230guw getMob() {
        return this;
    }

    @Override // X.InterfaceC1186810gse
    public final InterfaceC1188120gul getTabFilterAbility() {
        return null;
    }

    @Override // X.InterfaceC1188230guw
    public final Boolean l0() {
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public final boolean needStickFilter(float f) {
        return true;
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollToFilterViewHolder(float f) {
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollToSortsViewHolder(float f) {
    }

    @Override // X.InterfaceC1186810gse
    public final boolean onRefreshLoading() {
        return this.d;
    }

    @Override // X.InterfaceC1186810gse
    public final boolean hasRemoveCard() {
        C1188860gvx c1188860gvx = this.f9521m;
        if (c1188860gvx != null) {
            return c1188860gvx.d.LIZIZ;
        }
        return false;
    }

    @Override // X.InterfaceC900300ZDl
    public final void LJJJJI() {
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            C1187770guC.LIZIZ(c0zhlB0.LIZIZ).Zk1(false);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final String fetchLabelName() {
        PageConfig pageConfig;
        C0Z2H c0z2h;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        } else {
            pageConfig = null;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null) {
            return null;
        }
        return c0z2h.LIZLLL;
    }

    @Override // X.InterfaceC1186810gse
    public final View getContainerView() {
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            return fragment.getView();
        }
        return null;
    }

    @Override // X.InterfaceC1188230guw
    public final String getSearchType() {
        C0Z2H c0z2h;
        String str;
        C0ZHL c0zhlB0 = B0();
        PageConfig pageConfig = null;
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZJ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1188230guw
    public final SearchResultParam i0() {
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ == null) {
            return null;
        }
        return c0z14LIZ.a;
    }

    @Override // X.InterfaceC1188230guw
    public final String w0() {
        Fragment fragment;
        String str;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
        if (c880420YYzLIZ == null || (str = c880420YYzLIZ.a) == null) {
            return "";
        }
        return str;
    }

    public final void L0() {
        FilterBoard filterBoard;
        InterfaceC891850Ys0<?> interfaceC891850Ys0;
        View feedView;
        FilterViewModel filterViewModel = this.f;
        if (filterViewModel != null && (filterBoard = filterViewModel.g) != null && filterBoard.getVisibility() == 0 && (interfaceC891850Ys0 = this.i) != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
            TimonTransmit.android_view_View_post(feedView, new Runnable() { // from class: X.0gs2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewParent parent;
                    FilterComponentManager filterComponentManager;
                    List<AbstractViewOnClickListenerC1187620gtx> list;
                    FilterBoard filterBoard2;
                    FilterBoardView filterBoardView;
                    View view;
                    FilterViewModel filterViewModel2;
                    Float fValueOf;
                    FilterBoard filterBoard3;
                    FilterViewModel filterViewModel3;
                    View view2;
                    FilterViewModel filterViewModel4 = this.a.f;
                    if (filterViewModel4 != null && (view2 = filterViewModel4.j) != null) {
                        parent = view2.getParent();
                    } else {
                        parent = null;
                    }
                    if (parent == null && (filterViewModel3 = this.a.f) != null) {
                        filterViewModel3.Zk1(false);
                    }
                    FilterViewModel filterViewModel5 = this.a.f;
                    if (filterViewModel5 != null && (filterComponentManager = filterViewModel5.f12089m) != null && (list = (List) ((LinkedHashMap) filterComponentManager.LIZ).get("c_select_board")) != null) {
                        FilterBoardViewModule filterBoardViewModule = this.a;
                        for (AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx : list) {
                            FilterViewModel filterViewModel6 = filterBoardViewModule.f;
                            if (filterViewModel6 != null && (filterBoard2 = filterViewModel6.g) != null && filterBoard2.getVisibility() == 0 && (abstractViewOnClickListenerC1187620gtx instanceof FilterBoardView) && (view = (filterBoardView = (FilterBoardView) abstractViewOnClickListenerC1187620gtx).z) != null && view.getVisibility() == 0 && (filterViewModel2 = filterBoardViewModule.f) != null) {
                                float fLJJJI = filterBoardView.LJJJI();
                                FilterBoard filterBoard4 = filterViewModel2.g;
                                if (filterBoard4 != null) {
                                    fValueOf = Float.valueOf(filterBoard4.getTranslationY());
                                } else {
                                    fValueOf = null;
                                }
                                if (!Intrinsics.areEqual(fValueOf, fLJJJI) && (filterBoard3 = filterViewModel2.g) != null) {
                                    filterBoard3.setTranslationY(fLJJJI);
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        FilterComponentManager filterComponentManager;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        EventBusWrapper.unregister(this);
        FilterViewModel filterViewModel = this.f;
        if (filterViewModel != null && (filterComponentManager = filterViewModel.f12089m) != null) {
            ((LinkedHashMap) filterComponentManager.LIZ).clear();
            ((LinkedHashMap) filterComponentManager.LIZIZ).clear();
        }
    }

    public FilterBoardViewModule() {
        Map<String, Map<String, InterfaceC1187200gtH>> map = FilterComponentManager.LJFF;
        Map<String, InterfaceC1187200gtH> map2 = C1186910gso.LIZ;
        map.put("poi", C1186910gso.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    @Override // X.InterfaceC1186810gse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getBoardExtraHeight() {
        /*
            r5 = this;
            X.0ZHL r0 = r5.B0()
            r4 = 0
            if (r0 == 0) goto L5c
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L5c
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C882350Ycg
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.C882350Ycg
            if (r0 != 0) goto L26
            r1 = r4
        L26:
            X.0Ycg r1 = (X.C882350Ycg) r1
            if (r1 == 0) goto L5c
            X.0Ych r0 = r1.d
            if (r0 == 0) goto L5c
            X.0gM0 r1 = r0.LJII
        L30:
            X.0zIe r0 = com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper.LIZ
            int r3 = com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper.LJ(r1)
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule r0 = r5.k
            if (r0 == 0) goto L58
            android.view.View r2 = r0.I0()
            if (r2 == 0) goto L47
            r0 = 2131373909(0x7f0a2f55, float:1.8367923E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L47:
            r1 = 0
            if (r4 == 0) goto L56
            int r0 = r4.getVisibility()
            if (r0 != 0) goto L56
            if (r2 == 0) goto L56
            int r1 = r2.getHeight()
        L56:
            int r3 = r3 + r1
            return r3
        L58:
            r2 = r4
            goto L47
        L5a:
            r1 = r4
            goto L21
        L5c:
            r1 = r4
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter.FilterBoardViewModule.getBoardExtraHeight():int");
    }

    @Override // X.InterfaceC1188230guw
    public final String getEnterFrom() {
        FragmentActivity fragmentActivity;
        Context context;
        PageConfig pageConfig;
        String enterSearchFrom;
        C0Z2H c0z2h;
        SearchResultParam searchResultParam;
        SearchEnterParam searchEnterParam;
        String enterSearchFrom2;
        C0ZHL c0zhlB0 = B0();
        String str = null;
        Fragment fragment = null;
        str = null;
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(fragmentActivity).a;
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            context = c0zhlB02.LIZ;
        } else {
            context = null;
        }
        if (C1168140gOX.LJIILIIL(context)) {
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                fragment = c0zhlB03.LIZIZ;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null && (enterSearchFrom2 = searchEnterParam.getEnterSearchFrom()) != null) {
                return enterSearchFrom2;
            }
        } else {
            C0ZHL c0zhlB04 = B0();
            if (c0zhlB04 != null) {
                pageConfig = c0zhlB04.LJ;
            } else {
                pageConfig = null;
            }
            if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
                str = c0z2h.LIZLLL;
            }
            if (Intrinsics.areEqual(str, "poi")) {
                return "search_result";
            }
            if (searchEnterParam2 != null && !TextUtils.isEmpty(searchEnterParam2.getEnterSearchFrom()) && (enterSearchFrom = searchEnterParam2.getEnterSearchFrom()) != null) {
                return enterSearchFrom;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        Fragment fragment2;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        ContentFilterResultParam contentFilterResultParam;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        if (this.f9522t != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null && (searchResultParam2 = c0z14LIZ.a) != null && (contentFilterResultParam = searchResultParam2.getContentFilterResultParam()) != null) {
                contentFilterResultParam.setSortParams(null);
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragment2 = c0zhlB02.LIZIZ;
            } else {
                fragment2 = null;
            }
            C0Z14 c0z14LIZ2 = C0YSH.LIZ(fragment2);
            if (c0z14LIZ2 != null && (searchResultParam = c0z14LIZ2.a) != null) {
                searchResultParam.setSearchFrom("delivery_address_fresh");
            }
            C0Z12 c0z12 = this.j;
            if (c0z12 != null) {
                HashMap<String, Object> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_source", "delivery_address_fresh"));
                C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.POI_ADDRESS_CHANGE);
                c1172030gUo.LJ("delivery_address_fresh");
                c0z12.c(mapHashMapOf, c1172030gUo.LIZIZ());
            }
            this.f9522t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K0() {
        /*
            r5 = this;
            java.util.Map<java.lang.String, java.lang.String> r1 = X.C1176270gbe.LJII
            if (r1 == 0) goto Le
            java.lang.String r0 = "addressPanelSchema"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L10
        Le:
            java.lang.String r2 = ""
        L10:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto La5
            r4 = 0
            X.C1176270gbe.LJII = r4
            X.0Ylb<?, X.0Z6o> r0 = r5.l
            if (r0 == 0) goto La5
            X.0Z6o r0 = r0.h()
            if (r0 == 0) goto La5
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto Laa
            java.util.Iterator r3 = r0.iterator()
        L2d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r0.getBusinessDataItem()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r0.getData()
        L44:
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct
            if (r0 == 0) goto L2d
        L48:
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r1 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r1
            if (r1 == 0) goto Laa
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r1.getBusinessDataItem()
            if (r0 == 0) goto Laa
            java.lang.Object r1 = r0.getData()
        L56:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct r1 = (com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct) r1
            if (r1 == 0) goto La5
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo r1 = r1.LIZIZ()
            if (r1 == 0) goto La5
            java.lang.String r0 = "c_address_edit_board"
            boolean r0 = r1.hasComponentData(r0)
            if (r0 == 0) goto La5
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto L74
            android.content.Context r4 = r0.LIZ
        L74:
            android.net.Uri r3 = android.net.Uri.parse(r2)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r0 = 0
            X.C1186380grx.LIZIZ = r0
            if (r4 == 0) goto La5
            boolean r0 = X.C1186380grx.LIZ
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            boolean r0 = r0.isLocationEnabled(r4)
            if (r0 == 0) goto La5
            com.bytedance.ies.bullet.base.BulletSdk r2 = com.bytedance.ies.bullet.base.BulletSdk.INSTANCE
            com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig r1 = new com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig
            r1.<init>()
            X.0gry r0 = new X.0gry
            r0.<init>()
            r1.setUiLifecycleListener(r0)
            java.lang.String r0 = "default_bid"
            r2.open(r4, r3, r1, r0)
            r0 = 1
            X.C1186380grx.LIZIZ = r0
        La5:
            return
        La6:
            r0 = r4
            goto L44
        La8:
            r1 = r4
            goto L48
        Laa:
            r1 = r4
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter.FilterBoardViewModule.K0():void");
    }

    @Override // X.InterfaceC1186810gse
    public final Integer getFilterOffsetPanY(View feedView) {
        Intrinsics.checkNotNullParameter(feedView, "feedView");
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public final void setFilterInfoToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.r = text;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "business");
        super.onCreate(bundle);
        SceneContextTracker.pop(zPush);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C1175790gas event) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C1187770guC.LIZIZ(fragment).Zk1(false);
        }
    }

    public final void J0(String str) {
        FilterViewModel filterViewModel;
        FilterBoard filterBoard;
        C0ZHL c0zhlB0;
        Context context;
        if (str != null && str.length() != 0 && (filterViewModel = this.f) != null && (filterBoard = filterViewModel.g) != null && filterBoard.getVisibility() == 0 && (c0zhlB0 = B0()) != null && (context = c0zhlB0.LIZ) != null) {
            DuxToast.showText(context, str);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void scrollWithOffset(final float f) {
        C0ZHL c0zhlB0;
        Fragment fragment;
        if (Intrinsics.areEqual(this.p.getValue(), Boolean.TRUE)) {
            I0(f);
        } else {
            if (this.q || (c0zhlB0 = B0()) == null || (fragment = c0zhlB0.LIZIZ) == null) {
                return;
            }
            this.q = true;
            this.p.observe(fragment, new Observer<Boolean>() { // from class: X.0gs3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                        this.a.I0(f);
                        FilterBoardViewModule filterBoardViewModule = this.a;
                        filterBoardViewModule.q = false;
                        filterBoardViewModule.p.removeObserver(this);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        C0ZHL c0zhlB0;
        Fragment fragment;
        View view;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z && (c0zhlB0 = B0()) != null && (fragment = c0zhlB0.LIZIZ) != null && (view = fragment.getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0gs5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0Z4H<C898510Z6o> c0z4h = this.a.h;
                    if (c0z4h != null && !c0z4h.isRefreshing()) {
                        this.a.K0();
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Integer] */
    public final void I0(final float f) {
        View feedView;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb = this.l;
        if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null) {
            int i = 0;
            for (Object obj : flatList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BusinessDataItem businessDataItem = ((FeedStructModel) obj).getBusinessDataItem();
                Object data = null;
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                }
                if ((data instanceof ContentFilterCardStruct) && data != null) {
                    objectRef.element = Integer.valueOf(i);
                }
                i = i2;
            }
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.i;
        if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
            TimonTransmit.android_view_View_post(feedView, new Runnable() { // from class: X.0gs4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0ZHL c0zhlB0;
                    Fragment fragment;
                    Fragment fragment2;
                    View view;
                    RecyclerViewAbstract recyclerViewAbstractE;
                    InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.a.i;
                    if ((interfaceC891850Ys02 != null && (recyclerViewAbstractE = interfaceC891850Ys02.e()) != null && recyclerViewAbstractE.canScrollVertically()) || (c0zhlB0 = this.a.B0()) == null || (fragment = c0zhlB0.LIZIZ) == null || fragment.getActivity() == null) {
                        Integer num = objectRef.element;
                        if (num != null) {
                            FilterBoardViewModule filterBoardViewModule = this.a;
                            float f2 = f;
                            int iIntValue = num.intValue();
                            InterfaceC884120YfX interfaceC884120YfX = filterBoardViewModule.n;
                            if (interfaceC884120YfX != null) {
                                interfaceC884120YfX.scrollToPositionWithOffset(iIntValue, (int) f2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C0ZHL c0zhlB02 = this.a.B0();
                    if (c0zhlB02 != null && (fragment2 = c0zhlB02.LIZIZ) != null && (view = C1187770guC.LIZIZ(fragment2).j) != null) {
                        view.setTranslationY(0.0f);
                    }
                }
            });
        }
    }

    @Subscribe
    public final void onComponentLoaded(C470450IQe event) {
        FilterComponentManager filterComponentManager;
        List list;
        C1186860gsj c1186860gsj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ABManager.getInstance().getIntValue(true, "search_delivery_address_update_refresh", 31744, 0) == 1) {
            FilterViewModel filterViewModel = this.f;
            String strLJJJI = null;
            if (filterViewModel != null && (filterComponentManager = filterViewModel.f12089m) != null && (list = (List) ((LinkedHashMap) filterComponentManager.LIZ).get("c_address_edit_board")) != null && !list.isEmpty()) {
                Object obj = list.get(0);
                if ((obj instanceof C1186860gsj) && (c1186860gsj = (C1186860gsj) obj) != null) {
                    strLJJJI = c1186860gsj.LJJJI();
                }
                if (!TextUtils.equals(strLJJJI, event.LIZ.optString("session_id"))) {
                    this.f9522t = event;
                }
            }
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void setScrollable(boolean z) {
        RecyclerView.LayoutManager layoutManager;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        AppBarLayout.BaseBehavior baseBehavior;
        RecyclerView recyclerView;
        VirtualLayoutManager virtualLayoutManager;
        View feedView;
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.i;
        if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
            feedView.setEnabled(z);
        }
        RecyclerView recyclerView2 = (RecyclerView) this.g.getValue();
        CoordinatorLayout.LayoutParams layoutParams3 = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof CachalotLayoutManager) && (virtualLayoutManager = (VirtualLayoutManager) layoutManager) != null) {
            virtualLayoutManager.setCanScrollVertically(z);
        }
        if (!z && (recyclerView = (RecyclerView) this.g.getValue()) != null) {
            recyclerView.stopScroll();
        }
        View view = (View) this.e.getValue();
        if (view != null) {
            View view2 = (View) this.e.getValue();
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                CoordinatorLayout.Behavior behavior = layoutParams2.getBehavior();
                if ((behavior instanceof AppBarLayout.Behavior) && (baseBehavior = (AppBarLayout.BaseBehavior) behavior) != null) {
                    if (z) {
                        baseBehavior.setDragCallback(null);
                    } else {
                        baseBehavior.setDragCallback(new AppBarLayout.Behavior.DragCallback() { // from class: X.0gs7
                            @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                            public final boolean canDrag(AppBarLayout p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                return false;
                            }
                        });
                    }
                }
                layoutParams3 = layoutParams2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C0Z4H<C898510Z6o> c0z4h;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        this.i = interfaceC891850Ys0;
        if (interfaceC891850Ys0 != null) {
            interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
        } else {
            interfaceC884120YfXLJJLIIIJJIZ = null;
        }
        this.n = interfaceC884120YfXLJJLIIIJJIZ;
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
        } else {
            c0z4h = null;
        }
        this.h = c0z4h;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC887880Ylb)) {
            next2 = null;
        }
        this.l = (InterfaceC887880Ylb) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C0Z12) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0Z12)) {
            next3 = null;
        }
        this.j = (C0Z12) next3;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof RequestLocationModule) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof RequestLocationModule)) {
            next4 = null;
        }
        this.k = (RequestLocationModule) next4;
        C0Z4H<C898510Z6o> c0z4h2 = this.h;
        if (c0z4h2 != null) {
            c0z4h2.LJLJJL(this);
        }
        Iterator<T> it5 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it5.hasNext()) {
                next5 = it5.next();
                if (next5 instanceof C1188860gvx) {
                    break;
                }
            } else {
                next5 = null;
                break;
            }
        }
        if (next5 instanceof C1188860gvx) {
            obj = next5;
        }
        this.f9521m = (C1188860gvx) obj;
    }

    @Override // X.InterfaceC1186810gse
    public final void sendGlobalEvent(String str, JSONObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            EventCenter.enqueueEvent(new Event("hotelSearchResultPageCityChange", System.currentTimeMillis(), new DefaultXReadableMapImpl(param)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.fi.fil21", "sengle", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void refresh(String str, SearchRequestTrigger trigger) {
        Fragment fragment;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        ContentFilterResultParam contentFilterResultParam;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C0ZHL c0zhlB0 = B0();
        Fragment fragment2 = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null && (searchResultParam2 = c0z14LIZ.a) != null && (contentFilterResultParam = searchResultParam2.getContentFilterResultParam()) != null) {
            contentFilterResultParam.setSortParams(null);
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            fragment2 = c0zhlB02.LIZIZ;
        }
        C0Z14 c0z14LIZ2 = C0YSH.LIZ(fragment2);
        if (c0z14LIZ2 != null && (searchResultParam = c0z14LIZ2.a) != null) {
            searchResultParam.setSearchFrom("calendar_filter_search_back");
        }
        C0Z12 c0z12 = this.j;
        if (c0z12 != null) {
            HashMap<String, Object> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_source", "calendar_filter_search_back"));
            C1172030gUo c1172030gUo = new C1172030gUo(trigger);
            c1172030gUo.LJ("calendar_filter_search_back");
            c0z12.c(mapHashMapOf, c1172030gUo.LIZIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Fragment fragment;
        View feedView;
        ViewGroup viewGroup;
        Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.i;
        if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null && (feedView instanceof ViewGroup) && (viewGroup = (ViewGroup) feedView) != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f55, null, false);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0gs6
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    EventBusWrapper.register(this.a);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    EventBusWrapper.unregister(this.a);
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            FilterBoard filterBoard = (FilterBoard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inm);
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                C1187770guC.LIZIZ(c0zhlB02.LIZIZ).g = filterBoard;
                this.f = C1187770guC.LIZIZ(c0zhlB02.LIZIZ);
            }
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.i;
        if (interfaceC891850Ys02 != null) {
            interfaceC891850Ys02.A("IFilterAbility", this);
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null && (fragment = c0zhlB03.LIZIZ) != null) {
            C0Z4H<C898510Z6o> c0z4h = this.h;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(fragment, new AObjectS164S0100000_26(this, 34));
            }
            C0Z4H<C898510Z6o> c0z4h2 = this.h;
            if (c0z4h2 != null) {
                c0z4h2.LJJJJJ(fragment, new AObjectS164S0100000_26(this, 35));
            }
        }
    }

    @Override // X.InterfaceC1186810gse
    public final void searchWithCustomizeSortParam(String sortParams, SearchResultParam searchResultParam) {
        Fragment fragment;
        InterfaceC897950Z4k interfaceC897950Z4k;
        Integer numValueOf;
        SearchResultParam searchResultParam2;
        Fragment fragment2;
        SearchBaseFragment searchBaseFragment;
        Intrinsics.checkNotNullParameter(sortParams, "sortParams");
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        HashMap<String, Object> map = new HashMap<>();
        C0ZHL c0zhlB0 = B0();
        ActivityResultCaller activityResultCaller = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null && (searchResultParam2 = c0z14LIZ.a) != null) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragment2 = c0zhlB02.LIZIZ;
            } else {
                fragment2 = null;
            }
            if ((fragment2 instanceof SearchBaseFragment) && (searchBaseFragment = (SearchBaseFragment) fragment2) != null) {
                searchResultParam2.setNeedCorrect(searchBaseFragment.f9484m);
                if (searchResultParam2.getNeedCorrect() == 0) {
                    map.put("query_correct_type", 1);
                }
            }
            searchResultParam2.setSearchFrom("tab_search");
            searchResultParam2.getContentFilterResultParam().setSortParams(sortParams);
            searchResultParam2.setHidden(searchResultParam.isHidden());
            searchResultParam2.setOffsite(searchResultParam.isOffsite());
            searchResultParam2.setCurrentRenderItemDataId(searchResultParam.getCurrentRenderItemDataId());
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null) {
            activityResultCaller = c0zhlB03.LIZIZ;
        }
        if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null && (numValueOf = Integer.valueOf(interfaceC897950Z4k.getPageIndex())) != null) {
            C1176270gbe.LJIIL = numValueOf.intValue();
        }
        C1176270gbe.LJI(false);
        C0Z12 c0z12 = this.j;
        if (c0z12 != null) {
            c0z12.c(map, new C1172030gUo(SearchRequestTrigger.FILTER_BOARD_SEARCH_WITH_CUSTOMIZE_SORT_PARAM).LIZIZ());
        }
    }

    @Override // X.C0Z4L
    public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
        String str;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> map = C1176270gbe.LJII;
        if (map != null) {
            str = map.get("addressPanelSchema");
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) || C1186380grx.LIZIZ) {
            params.put("reserve_delivery_filter", 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[Catch: Exception -> 0x00c9, TRY_ENTER, TryCatch #0 {Exception -> 0x00c9, blocks: (B:38:0x0094, B:40:0x009f, B:42:0x00a3, B:44:0x00a7, B:45:0x00a9, B:50:0x00b4, B:51:0x00c4, B:39:0x009a), top: B:72:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a A[Catch: Exception -> 0x00c9, TryCatch #0 {Exception -> 0x00c9, blocks: (B:38:0x0094, B:40:0x009f, B:42:0x00a3, B:44:0x00a7, B:45:0x00a9, B:50:0x00b4, B:51:0x00c4, B:39:0x009a), top: B:72:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    @Override // X.InterfaceC1186810gse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void search(boolean r11, boolean r12, com.ss.android.ugc.aweme.search.model.SearchResultParam r13, boolean r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter.FilterBoardViewModule.search(boolean, boolean, com.ss.android.ugc.aweme.search.model.SearchResultParam, boolean):void");
    }
}
