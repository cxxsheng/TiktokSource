package com.ss.android.ugc.aweme.discover.commodity.holder.lynx;

import X.AbstractC1023460cdB;
import X.C0YAG;
import X.C0YAL;
import X.C0YT3;
import X.C1074350dxG;
import X.C1074380dxJ;
import X.C1184410gom;
import X.C1EIE;
import X.C889280Ynr;
import X.C889360Ynz;
import X.C889720YoZ;
import X.C889740Yob;
import X.C889760Yod;
import X.C889770Yoe;
import X.C889920Yot;
import X.C895310Yxa;
import X.C896760Yzv;
import X.C901840ZJj;
import X.InterfaceC1178520gfH;
import X.InterfaceC2295661Emf;
import X.InterfaceC2422821JmH;
import X.InterfaceC537170KvI;
import X.InterfaceC861170Xjc;
import X.InterfaceC873680Y9b;
import X.InterfaceC879880YWx;
import X.InterfaceC889340Ynx;
import X.InterfaceC889750Yoc;
import X.InterfaceC892700YtN;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public class SearchCommodityLynxViewHolder extends C0YAG implements InterfaceC892700YtN, InterfaceC2422821JmH, ICommonSearchViewHolder, InterfaceC879880YWx, InterfaceC2295661Emf, IPitayaCommodityCard {
    public static long Q;
    public static final /* synthetic */ int R = 0;
    public final C889920Yot A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final NextLiveData<Integer> E;
    public final AObjectS159S0100000_21 F;
    public final C901840ZJj G;
    public final Lazy H;
    public final C889760Yod I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9370J;
    public boolean K;
    public final C889720YoZ L;
    public final MutableLiveData<Integer> M;
    public final AObjectS159S0100000_21 N;

    /* renamed from: O, reason: collision with root package name */
    public final C889740Yob f9371O;
    public boolean P;
    public final RecyclerView j;
    public final String k;
    public InterfaceC861170Xjc l;

    /* renamed from: m, reason: collision with root package name */
    public SearchBackgroundConfig f9372m;
    public final AbstractC1023460cdB<?, ?> n;
    public final ISearchCommodityAdapter o;
    public final View p;
    public final Fragment q;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9373t;
    public SearchAggregateCommodity u;
    public final IAwemeService v;
    public final IAwemeCollectEventDispatcher w;
    public Function0<Unit> x;
    public SearchCommodityBulletDelegate y;
    public InterfaceC889750Yoc z;

    @Override // X.InterfaceC2422821JmH
    public final boolean LJJJJ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLL() {
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLIL() {
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLJLJLL(boolean z) {
    }

    public boolean LLLLLLZZ(String str) {
        return false;
    }

    @Override // X.InterfaceC2422821JmH
    public final boolean LLLLZLLIL() {
        return false;
    }

    @Override // X.InterfaceC2295661Emf
    public final void z0(Trigger trigger) {
    }

    public RecyclerView A2() {
        return this.j;
    }

    public InterfaceC861170Xjc E0() {
        return this.l;
    }

    public AbstractC1023460cdB<?, ?> getModel() {
        return this.n;
    }

    public SearchBackgroundConfig getSearchBgConfig() {
        return this.f9372m;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    public ISearchCommodityAdapter v2() {
        return this.o;
    }

    public String x2() {
        return this.k;
    }

    public View z2() {
        return this.p;
    }

    public void F2() {
        this.itemView.setTag("need_decoration");
    }

    @Override // X.InterfaceC892700YtN
    public final ItemMobParam a() {
        return LJJJIL();
    }

    @Override // X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
        if (searchCommodityBulletDelegate != null) {
            searchCommodityBulletDelegate.onViewRecycled();
        }
    }

    private final C1074350dxG w2() {
        return (C1074350dxG) this.H.getValue();
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLI() {
        SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
        if (searchCommodityBulletDelegate != null) {
            searchCommodityBulletDelegate.LJLILLLLZI();
        }
        SearchCommodityBulletDelegate searchCommodityBulletDelegate2 = this.y;
        if (searchCommodityBulletDelegate2 != null) {
            searchCommodityBulletDelegate2.LJLJI();
        }
    }

    @Override // X.C0YAG, X.InterfaceC872110Y3a
    public final void onDestroy() {
        SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
        if (searchCommodityBulletDelegate != null) {
            searchCommodityBulletDelegate.onDestroy();
        }
        super.onDestroy();
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    public final void C2() {
        if (this.D) {
            H2(1);
            ((ScrollStateObserver) this.f9370J.getValue()).LJIIIZ();
        }
    }

    public final void G2() {
        SearchResultActivity searchResultActivity;
        a0 a0Var;
        if (this.B && (a0Var = this.e) != null) {
            a0Var.LJIJI((ScrollStateObserver) this.f9370J.getValue());
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.e(this.f9371O);
        }
        this.M.observe(i2(), this.N);
        SearchMediaCenter.LIZ.LJIILJJIL(this.I);
    }

    public final void I2() {
        SearchResultActivity searchResultActivity;
        a0 a0Var = this.e;
        if (a0Var != null) {
            a0Var.LJIJJ((ScrollStateObserver) this.f9370J.getValue());
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.LLLII(this.f9371O);
        }
        this.M.removeObserver(this.N);
        SearchMediaCenter.LIZ.LJIJ(this.I);
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
        View view;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZJ(itemView);
        int i = C889770Yoe.LIZ;
        if (C889770Yoe.LIZ(this.r) && (view = (View) this.s.getValue()) != null) {
            view.setVisibility(8);
        }
    }

    public final void D2() {
        BulletWrapperView bulletWrapperView;
        C896760Yzv c896760YzvLJJLIL;
        BulletWrapperView bulletWrapperView2;
        int i = C889770Yoe.LIZ;
        if (C889770Yoe.LIZ(this.r) && !this.K) {
            this.K = true;
            View view = (View) this.s.getValue();
            if (view != null) {
                ViewExtensionsKt.LJIIIZ(view);
            }
            if (this.C) {
                SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
                if (searchCommodityBulletDelegate != null && (bulletWrapperView2 = searchCommodityBulletDelegate.a) != null) {
                    bulletWrapperView2.addView((View) this.s.getValue());
                }
            } else {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UnitUtils.dp2px(8.0d);
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(8.0d);
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = UnitUtils.dp2px(5.0d);
                SearchCommodityBulletDelegate searchCommodityBulletDelegate2 = this.y;
                if (searchCommodityBulletDelegate2 != null && (bulletWrapperView = searchCommodityBulletDelegate2.a) != null) {
                    bulletWrapperView.addView((View) this.s.getValue(), layoutParams);
                }
            }
            View view2 = (View) this.s.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c896760YzvLJJLIL = ecommerceServiceLIZIZ.LJJLIL(this.q, itemView);
            } else {
                c896760YzvLJJLIL = null;
            }
            this.z = c896760YzvLJJLIL;
            if (c896760YzvLJJLIL != null) {
                c896760YzvLJJLIL.LIZ(this.u, LJJJIL(), this.C);
            }
        }
    }

    public void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        this.l = null;
    }

    @Override // X.InterfaceC879880YWx
    public final void I0(Long l) {
        InterfaceC889750Yoc interfaceC889750Yoc = this.z;
        if (interfaceC889750Yoc != null) {
            interfaceC889750Yoc.LIZIZ(l);
        }
    }

    @Override // X.InterfaceC879880YWx
    public final boolean x1(SearchAggregateCommodity searchAggregateCommodity) {
        SearchShopWindowControlInfo controlInfo;
        if (searchAggregateCommodity == null || (controlInfo = searchAggregateCommodity.getControlInfo()) == null || !controlInfo.getHasLynxLongPressAbility()) {
            return false;
        }
        D2();
        InterfaceC889750Yoc interfaceC889750Yoc = this.z;
        if (interfaceC889750Yoc == null) {
            return false;
        }
        return interfaceC889750Yoc.LIZJ(searchAggregateCommodity);
    }

    public final void H2(int i) {
        SearchCommodityBulletDelegate searchCommodityBulletDelegate;
        if (i != 0) {
            if (i == 1 && (searchCommodityBulletDelegate = this.y) != null) {
                searchCommodityBulletDelegate.LJJZZI("didResignActive", new JSONObject());
                return;
            }
            return;
        }
        SearchCommodityBulletDelegate searchCommodityBulletDelegate2 = this.y;
        if (searchCommodityBulletDelegate2 != null) {
            searchCommodityBulletDelegate2.LJJZZI("didBecomeActive", new JSONObject());
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this.I);
        RecyclerView.Adapter adapter = A2().getAdapter();
        if (!(adapter instanceof SearchGridCommodityAdapter) || adapter == null) {
            return;
        }
        searchMediaCenter.LJIIL();
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
        I2();
        Function0<Unit> function0 = this.x;
        if (function0 != null) {
            function0.invoke();
        }
        w2().unBindView();
        w2().unBindModel();
        C1074350dxG c1074350dxGW2 = w2();
        c1074350dxGW2.getClass();
        EventBusWrapper.unregister(c1074350dxGW2);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard
    public final void showSimilarProductEntrance(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("pitaya_trace_id");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("pitaya_message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONObject2.put("pitaya_trace_id", strOptString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ly.sea89", "ssim2pro5ent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
            if (searchCommodityBulletDelegate != null) {
                searchCommodityBulletDelegate.LJJZZI("ecom_search_event_goods_detail_return_pitaya", jSONObject);
            }
        }
    }

    @Subscribe
    public final void updatePlayObserverPros(C889280Ynr event) {
        Integer numValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
        if (searchCommodityBulletDelegate != null && (numValueOf = Integer.valueOf(searchCommodityBulletDelegate.b)) != null && i == numValueOf.intValue() && !(z = event.LIZIZ)) {
            this.B = z;
            a0 a0Var = this.e;
            if (a0Var != null) {
                a0Var.LJIJJ((ScrollStateObserver) this.f9370J.getValue());
            }
            a0 a0Var2 = this.e;
            if (a0Var2 != null) {
                a0Var2.LJIILL();
            }
        }
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        SearchCommodityDynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
        G2();
        this.E.observe(i2(), this.F);
        SearchAggregateCommodity searchAggregateCommodity = this.u;
        if (searchAggregateCommodity != null && (dynamicPatch = searchAggregateCommodity.getDynamicPatch()) != null && (awemeList = dynamicPatch.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0)) != null) {
            FragmentActivity fragmentActivityI2 = i2();
            String aid = aweme.getAid();
            if (aid != null) {
                this.x = this.w.LIZIZ(aid, new C1EIE() { // from class: X.0YoF
                    @Override // X.C1EIE
                    public final void K(String awemeId, boolean z) throws JSONException {
                        String str;
                        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                        Aweme awemeById = this.a.v.getAwemeById(awemeId);
                        if (awemeById != null) {
                            if (z) {
                                str = "video_collect";
                            } else {
                                str = "video_collect_cancel";
                            }
                            SearchCommodityLynxViewHolder searchCommodityLynxViewHolder = this.a;
                            String aid2 = awemeById.getAid();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("is_collected", z ? 1 : 0);
                            SearchCommodityBulletDelegate searchCommodityBulletDelegate = searchCommodityLynxViewHolder.y;
                            if (searchCommodityBulletDelegate != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("aweme_id", aid2);
                                jSONObject2.put("action", str);
                                jSONObject2.put("source", "general");
                                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                                searchCommodityBulletDelegate.LJJZZI("searchCardStatusChange", jSONObject2);
                            }
                        }
                    }
                }, fragmentActivityI2);
            }
        }
        C1074350dxG c1074350dxGW2 = w2();
        c1074350dxGW2.getClass();
        EventBusWrapper.register(c1074350dxGW2);
        w2().bindModel(new C1074380dxJ());
        w2().LJJ(this.L);
    }

    @Subscribe
    public final void onSearchCardStatusChanged(C889360Ynz event) {
        Aweme aweme;
        SearchCommodityDynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchAggregateCommodity searchAggregateCommodity = this.u;
        SearchCommodityDynamicPatch dynamicPatch2 = null;
        if (searchAggregateCommodity != null && (dynamicPatch = searchAggregateCommodity.getDynamicPatch()) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
            aweme = awemeList.get(event.LIZIZ);
        } else {
            aweme = null;
        }
        String str = "";
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
                if (aweme == null) {
                    return;
                }
            }
            if (Intrinsics.areEqual(aid, event.LIZ)) {
                try {
                    String str2 = event.LIZLLL;
                    if (Intrinsics.areEqual(str2, "video_digg") || Intrinsics.areEqual(str2, "video_digg_cancel")) {
                        C0YAL c0yalK2 = k2();
                        SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.y;
                        SearchAggregateCommodity searchAggregateCommodity2 = this.u;
                        if (searchAggregateCommodity2 != null) {
                            dynamicPatch2 = searchAggregateCommodity2.getDynamicPatch();
                        }
                        c0yalK2.LIZ(searchCommodityBulletDelegate, dynamicPatch2, event);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ly.sea89", "oseacarstacha1", "org/json/JSONException", ProfileManager.VERSION);
                    InterfaceC537170KvI interfaceC537170KvI = event.LJI;
                    if (interfaceC537170KvI != null) {
                        interfaceC537170KvI.onFailed(0, e.getMessage());
                    }
                    CompletionBlock<InterfaceC889340Ynx> completionBlock = event.LJII;
                    if (completionBlock != null) {
                        String message = e.getMessage();
                        if (message != null) {
                            str = message;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str, null, 4, null);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:3:0x0005, B:5:0x000c, B:7:0x0010, B:8:0x0016, B:10:0x001a, B:12:0x001e, B:19:0x002c, B:20:0x0032, B:22:0x0036, B:23:0x0038, B:25:0x0043, B:27:0x0047, B:28:0x004f, B:30:0x0055, B:32:0x0059, B:34:0x005f, B:36:0x0065, B:38:0x0069, B:41:0x0072, B:43:0x0079), top: B:48:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:3:0x0005, B:5:0x000c, B:7:0x0010, B:8:0x0016, B:10:0x001a, B:12:0x001e, B:19:0x002c, B:20:0x0032, B:22:0x0036, B:23:0x0038, B:25:0x0043, B:27:0x0047, B:28:0x004f, B:30:0x0055, B:32:0x0059, B:34:0x005f, B:36:0x0065, B:38:0x0069, B:41:0x0072, B:43:0x0079), top: B:48:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openLongPressPanel(X.C528601uz r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r2 = r7.LIZ     // Catch: java.lang.Exception -> L7f
            boolean r0 = r2 instanceof java.util.Map     // Catch: java.lang.Exception -> L7f
            r5 = 0
            if (r0 == 0) goto L23
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L7f
            if (r2 == 0) goto L24
            java.lang.String r0 = "doc_id"
            java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Exception -> L7f
        L16:
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L26
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7f
            if (r1 == 0) goto L26
            java.lang.Long r4 = kotlin.text.StringsKt.toLongOrNull(r1)     // Catch: java.lang.Exception -> L7f
            goto L27
        L23:
            r2 = r5
        L24:
            r1 = r5
            goto L16
        L26:
            r4 = r5
        L27:
            if (r2 == 0) goto L2a
            goto L2c
        L2a:
            r1 = r5
            goto L32
        L2c:
            java.lang.String r0 = "product_info"
            java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Exception -> L7f
        L32:
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L6e
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7f
        L38:
            java.lang.Class<com.ss.android.ugc.aweme.discover.model.Commodity> r0 = com.ss.android.ugc.aweme.discover.model.Commodity.class
            java.lang.Object r3 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L7f
            com.ss.android.ugc.aweme.discover.model.Commodity r3 = (com.ss.android.ugc.aweme.discover.model.Commodity) r3     // Catch: java.lang.Exception -> L7f
            r2 = 1
            if (r4 == 0) goto L8b
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r6.u     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L4f
            long r0 = r0.getDocId()     // Catch: java.lang.Exception -> L7f
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L7f
        L4f:
            boolean r0 = r4.equals(r5)     // Catch: java.lang.Exception -> L7f
            if (r0 != r2) goto L8b
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r6.u     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo r0 = r0.getControlInfo()     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            boolean r0 = r0.getHasLynxLongPressAbility()     // Catch: java.lang.Exception -> L7f
            if (r0 != r2) goto L8b
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r6.u     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct r0 = r0.getGoodsCardFrameStruct()     // Catch: java.lang.Exception -> L7f
            goto L70
        L6e:
            r1 = r5
            goto L38
        L70:
            if (r0 == 0) goto L8b
            r6.D2()     // Catch: java.lang.Exception -> L7f
            X.0Yoc r1 = r6.z     // Catch: java.lang.Exception -> L7f
            if (r1 == 0) goto L8b
            boolean r0 = r6.C     // Catch: java.lang.Exception -> L7f
            r1.LIZLLL(r0, r4, r3)     // Catch: java.lang.Exception -> L7f
            return
        L7f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.com5.hol.ly.sea89"
            java.lang.String r0 = "oplonpre9pan"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder.openLongPressPanel(X.01uz):void");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String authorId;
        Intrinsics.checkNotNullParameter(param, "param");
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJIIIZ(param.LIZJ);
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(param.LIZLLL);
        itemMobParam.LJIIJ(param.LJ);
        String json = GsonProtectorUtils.toJson(new Gson(), param.LJFF);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIILJJIL(param.LJFF);
        param.getTabIndex();
        itemMobParam.LJIIZILJ = param.LJII;
        itemMobParam.LJIJ(param.LIZ);
        itemMobParam.LIZIZ = param.LJIILJJIL;
        itemMobParam.LJJ(param.getSearchTypeStr());
        itemMobParam.LJIJI(param.getSearchLabel());
        itemMobParam.LJJJJJ = param.LJIILIIL;
        String str = param.LJIIL;
        if (str == null) {
            str = "";
        }
        itemMobParam.LJJJJIZL = str;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(131));
        List<String> keywordList = param.LJIJJLI;
        Intrinsics.checkNotNullParameter(keywordList, "keywordList");
        itemMobParam.LJI = keywordList;
        itemMobParam.LJJL = param.getEcommerceSubTabName();
        itemMobParam.LJJJZ = param.getEcomSceneId();
        itemMobParam.LJJLIL = param.LJIJJ;
        itemMobParam.LJJI(param.LJI);
        itemMobParam.LJJLIIIIJ = param.LJIIJJI;
        String enterFromSecond = null;
        if (eCSearchParam != null) {
            authorId = eCSearchParam.getAuthorId();
        } else {
            authorId = null;
        }
        itemMobParam.LJJLIIIJILLIZJL = authorId;
        if (eCSearchParam != null) {
            enterFromSecond = eCSearchParam.getEnterFromSecond();
        }
        itemMobParam.LJJLIIIJJI = enterFromSecond;
        itemMobParam.LJIIIZ(param.LIZJ);
        LJJII(itemMobParam);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        u2(this, commodity, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void u2(com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder r19, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r20, int r21) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder.u2(com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Yod] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0YoZ] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0Yob] */
    public SearchCommodityLynxViewHolder(RecyclerView recyclerView, BulletWrapperView itemView, String str, InterfaceC861170Xjc interfaceC861170Xjc, SearchBackgroundConfig searchBackgroundConfig, AbstractC1023460cdB abstractC1023460cdB, ISearchCommodityAdapter iSearchCommodityAdapter, View view, Fragment fragment, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = recyclerView;
        this.k = str;
        this.l = interfaceC861170Xjc;
        this.f9372m = searchBackgroundConfig;
        this.n = abstractC1023460cdB;
        this.o = iSearchCommodityAdapter;
        this.p = view;
        this.q = fragment;
        this.r = z;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 27));
        this.f9373t = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 26));
        this.v = AwemeService.LJIJI();
        this.w = AwemeCollectEventDispatcherServiceImp.LIZJ();
        this.A = new C889920Yot();
        this.B = true;
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivityI2 = i2();
        companion.getClass();
        this.E = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivityI2).tl1();
        this.F = new AObjectS159S0100000_21(this, 142);
        this.G = C0YT3.LIZ(fragment, Boolean.FALSE);
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(195));
        this.C = true;
        this.I = new InterfaceC873680Y9b() { // from class: X.0Yod
            @Override // X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
                this.a.H2(1);
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJIIIZ() {
                this.a.C2();
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJJLI() {
                SearchCommodityLynxViewHolder searchCommodityLynxViewHolder = this.a;
                if (searchCommodityLynxViewHolder.D) {
                    searchCommodityLynxViewHolder.H2(0);
                }
            }
        };
        this.f9370J = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 28));
        this.L = new h() { // from class: X.0YoZ
            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final boolean isViewValid() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final void oZ(Exception exc, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final void onItemDiggSuccess(Pair<String, Integer> pair) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final void setPresenter(C1074340dxF c1074340dxF) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final Context getContext() {
                return this.a.getContext();
            }
        };
        this.M = SearchStateViewModel.Yk1(i2()).searchState;
        this.N = new AObjectS159S0100000_21(this, 141);
        this.f9371O = new InterfaceC1178520gfH() { // from class: X.0Yob
            /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
            @Override // X.InterfaceC1178520gfH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onWindowFocusChanged(boolean r3) {
                /*
                    r2 = this;
                    com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder r0 = r2.LIZ
                    androidx.recyclerview.widget.RecyclerView r0 = r0.A2()
                    androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter
                    if (r0 == 0) goto L22
                    com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter r1 = (com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter) r1
                    if (r1 == 0) goto L22
                    if (r3 == 0) goto L25
                    r1.onResume()
                L17:
                    com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder r1 = r2.LIZ
                    boolean r0 = r1.D
                    if (r0 == 0) goto L28
                    r0 = 0
                    r1.H2(r0)
                    return
                L22:
                    if (r3 == 0) goto L28
                    goto L17
                L25:
                    r1.onPause()
                L28:
                    com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder r1 = r2.LIZ
                    r0 = 1
                    r1.H2(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C889740Yob.onWindowFocusChanged(boolean):void");
            }
        };
    }
}
