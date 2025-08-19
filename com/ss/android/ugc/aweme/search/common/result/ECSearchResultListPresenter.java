package com.ss.android.ugc.aweme.search.common.result;

import X.C014H;
import X.C0JYC;
import X.C0OBJ;
import X.C0YWK;
import X.C0Z02;
import X.C0Z05;
import X.C0Z07;
import X.C0Z6C;
import X.C0ZB9;
import X.C0ZJZ;
import X.C0ZKG;
import X.C1017030cSo;
import X.C1019440cWh;
import X.C1175530gaS;
import X.C1180010ghg;
import X.C1180110ghq;
import X.C1180830gj0;
import X.C1182040gkx;
import X.C1182090gl2;
import X.C1182100gl3;
import X.C1182450glc;
import X.C1182510gli;
import X.C1182520glj;
import X.C1182570glo;
import X.C1182590glq;
import X.C1182600glr;
import X.C1182610gls;
import X.C1182890gmK;
import X.C1185050gpo;
import X.C120C;
import X.C1222910hos;
import X.C1IUN;
import X.C2201991Azy;
import X.C878750YSo;
import X.C881690Ybc;
import X.C882160YcN;
import X.C890440Ypj;
import X.C901830ZJi;
import X.C901860ZJl;
import X.C967060bAD;
import X.InterfaceC1174800gZH;
import X.InterfaceC1175140gZp;
import X.InterfaceC1175240gZz;
import X.InterfaceC1181990gks;
import X.InterfaceC1182010gku;
import X.InterfaceC1182210glE;
import X.InterfaceC879880YWx;
import X.InterfaceC961080b0Z;
import X.RunnableC879870YWw;
import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.absettings.ECAdapterEnableDestroySettings;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ECSearchTaskOptStrategy;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABSkeletonDiagramView;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchContext;
import com.ss.android.ugc.aweme.search.common.utils.CommonSearchHelper;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.GoodFilterLeftView;
import com.ss.android.ugc.aweme.search.filter.good.SkeletonCroppedImageView;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ECSearchResultListPresenter extends C0OBJ {
    public static boolean T2;
    public SkeletonCroppedImageView A;
    public FrameLayout B;
    public FrameLayout C;
    public C1017030cSo C1;
    public ESCommonList C2;
    public FrameLayout D;
    public FrameLayout E;
    public AppBarLayout F;
    public FrameLayout G;
    public C890440Ypj G2;
    public ECSearchABSkeletonDiagramView H;
    public boolean H0;
    public final C1182610gls H1;
    public boolean H2;
    public ECScrollViewController I;

    /* renamed from: J, reason: collision with root package name */
    public ViewStub f12055J;
    public ViewStub K;
    public ViewStub L;
    public boolean L0;
    public final C901860ZJl L1;
    public DmtDefaultView M;
    public FrameLayout N;

    /* renamed from: O, reason: collision with root package name */
    public View f12056O;
    public View P;
    public C1182450glc P0;
    public final Lazy P1;
    public final ASListenerS16S0100000_26 P2;
    public C1185050gpo Q;
    public IHittingArea R;
    public boolean S;
    public final RunnableC879870YWw T;
    public final Lazy T1;
    public InterfaceC1181990gks U;
    public final String V;
    public boolean V0;
    public final Lazy V1;
    public final String W;

    /* renamed from: X, reason: collision with root package name */
    public final String f12057X;

    /* renamed from: Y, reason: collision with root package name */
    public final Integer f12058Y;
    public final int Z;
    public final ECSearchResultFragment a;
    public RecyclerView b;
    public ICommodityTabScrollListener b1;
    public InterfaceC1182010gku b2;
    public C881690Ybc c;
    public C1182040gkx d;
    public C1175530gaS e;
    public DmtTextLoadingLayout f;
    public ViewStub g;
    public InterfaceC1174800gZH g1;
    public boolean g2;
    public FilterBoard h;
    public GoodFilterLeftView i;
    public FrameLayout j;
    public FrameLayout k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f12059m;
    public ECSearchResultListPresenter$initLayoutManager$1 n;
    public C0Z6C o;
    public FrameLayout p;
    public InterfaceC1182210glE p1;
    public boolean p2;
    public C0ZB9 q;
    public final Lazy r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public int f12060t;
    public ICommodityGuideSearchHeadViewV2 u;
    public boolean u1;
    public String u2;
    public final Lazy v;
    public boolean v1;
    public final C1182100gl3 v2;
    public final Lazy w;
    public FrameLayout x;
    public boolean x1;
    public boolean x2;
    public CoordinatorLayout y;
    public final C1182890gmK y1;
    public final C1182590glq y2;
    public DoubleBallSwipeRefreshLayout z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:390:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0a23  */
    /* JADX WARN: Type inference failed for: r1v156, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v68, types: [X.0glt] */
    /* JADX WARN: Type inference failed for: r3v91, types: [X.0ZCa] */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter$initLayoutManager$1, com.ss.android.ugc.aweme.search.common.result.WrapContentStaggeredGridLayoutManager] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r25) {
        /*
            Method dump skipped, instructions count: 2617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.S = true;
        LLLIIII();
        C1185050gpo c1185050gpo = this.Q;
        if (c1185050gpo != null) {
            c1185050gpo.LIZIZ(true);
        }
    }

    public final InterfaceC1181990gks LLJLILLLLZIIL() {
        if (ECSearchContext.LIZIZ() && this.U == null) {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return this.U;
    }

    public final void LLLIIII() {
        if (this.S && this.H0 && this.L0) {
            ESCommonList eSCommonList = this.C2;
            if (eSCommonList != null) {
                eSCommonList.onResume();
                return;
            }
            return;
        }
        ESCommonList eSCommonList2 = this.C2;
        if (eSCommonList2 == null) {
            return;
        }
        eSCommonList2.onPause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.S = false;
        LLLIIII();
        EventBusWrapper.post(new C0Z07(null));
        C1185050gpo c1185050gpo = this.Q;
        if (c1185050gpo != null) {
            c1185050gpo.LIZIZ(false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ESCommonList eSCommonList;
        if (this.g2) {
            C0ZKG.LIZ.LIZIZ(this.v2);
        }
        if (((Number) ECAdapterEnableDestroySettings.LIZ.getValue()).intValue() == 1 && (eSCommonList = this.C2) != null) {
            eSCommonList.onDestroy();
        }
    }

    public static boolean LLJJL() {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        if (T2) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null && iAccountUserServiceUserService.isLogin()) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = "FAKE_USER";
        }
        sb.append(curUserId);
        sb.append("_BEGINNER_GUIDE");
        Boolean bool = (Boolean) C2201991Azy.LJ().LJFF(Boolean.TYPE, StringBuilderCache.release(sb));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int LLJL() {
        Integer resultType;
        SearchAggregateCommodity searchAggregateCommodity;
        Integer resultType2;
        C1182040gkx c1182040gkx = this.d;
        C1182040gkx c1182040gkx2 = null;
        if (c1182040gkx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx = null;
        }
        int i = -1;
        if (c1182040gkx.bl1()) {
            return -1;
        }
        C1182040gkx c1182040gkx3 = this.d;
        if (c1182040gkx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c1182040gkx2 = c1182040gkx3;
        }
        List<SearchAggregateCommodity> items = c1182040gkx2.getItems();
        if (items != null) {
            int size = items.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items, i2);
                if (searchAggregateCommodity2 != null && (resultType = searchAggregateCommodity2.getResultType()) != null && resultType.intValue() == 22) {
                    i = i2 + 1;
                    if (i >= items.size() || (searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items, i)) == null || (resultType2 = searchAggregateCommodity.getResultType()) == null || resultType2.intValue() != 48) {
                        return i2;
                    }
                } else {
                    i2++;
                }
            }
        }
        return i;
    }

    public final int LLJLIL() {
        Integer resultType;
        C1182040gkx c1182040gkx = this.d;
        C1182040gkx c1182040gkx2 = null;
        if (c1182040gkx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx = null;
        }
        if (c1182040gkx.bl1()) {
            return -1;
        }
        C1182040gkx c1182040gkx3 = this.d;
        if (c1182040gkx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c1182040gkx2 = c1182040gkx3;
        }
        List<SearchAggregateCommodity> items = c1182040gkx2.getItems();
        if (items != null) {
            int size = items.size();
            for (int i = 0; i < size; i++) {
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items, i);
                if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 22) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void LLL() {
        Context context;
        Unit unit;
        InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (interfaceC1181990gksLLJLILLLLZIIL == null || !interfaceC1181990gksLLJLILLLLZIIL.LJIILIIL() || this.v1 || (context = getFragment().getContext()) == null) {
            return;
        }
        try {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), this.a.xV());
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
            Bitmap bitmapLIZJ = C1180830gj0.LIZJ(context, bitmapDecodeResource);
            SkeletonCroppedImageView skeletonCroppedImageView = this.A;
            if (skeletonCroppedImageView != null) {
                skeletonCroppedImageView.setImageBitmap(bitmapLIZJ);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ecs7", "initSkeletonScreen", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.v1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFFI() {
        /*
            r9 = this;
            X.0gkx r0 = r9.d
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r0.d
            boolean r0 = com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings.LIZIZ(r0)
            if (r0 == 0) goto L7d
            androidx.fragment.app.Fragment r0 = r9.getFragment()
            android.content.Context r2 = r0.getContext()
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            r1 = 0
            if (r0 == 0) goto L7e
            boolean r0 = r0.LJJIIZ(r2)
            r4 = 1
            if (r0 == 0) goto L7e
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r2 = "search_commodity_saas_tab_hide"
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r0 = r3.getIntValue(r4, r2, r0, r1)
            if (r0 != r4) goto L7e
            java.util.List<java.lang.String> r0 = X.C3177014y.LIZ
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r5 = "search_commodity_saas_alien_scene"
            r6 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<java.util.List> r7 = java.util.List.class
            java.util.List<java.lang.String> r8 = X.C3177014y.LIZ
            java.lang.Object r0 = r3.getValueSafely(r4, r5, r6, r7, r8)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4c
            r8 = r0
        L4c:
            X.0gkx r0 = r9.d
            if (r0 != 0) goto L56
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L56:
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r0.d
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getEnterFromSecond()
            if (r0 != 0) goto L62
        L60:
            java.lang.String r0 = ""
        L62:
            boolean r0 = r8.contains(r0)
            if (r0 == 0) goto L7e
            boolean r0 = r9.V0
            if (r0 == 0) goto L7e
        L6c:
            boolean r0 = r9.V0
            if (r0 == 0) goto L72
            r9.V0 = r1
        L72:
            com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener r1 = r9.b1
            if (r1 == 0) goto L7d
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r1.resetTabLayout(r0)
        L7d:
            return
        L7e:
            r4 = 0
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter.LLLFFI():void");
    }

    public final void LLLII() {
        ECSearchNetErrorView eCSearchNetErrorView;
        try {
            ViewStub viewStub = this.g;
            View viewInflate = null;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            }
            if ((viewInflate instanceof ECSearchNetErrorView) && (eCSearchNetErrorView = (ECSearchNetErrorView) viewInflate) != null) {
                eCSearchNetErrorView.D1(this.Z, this.a.HV());
            }
            ViewStub viewStub2 = this.g;
            if (viewStub2 != null) {
                viewStub2.setVisibility(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ecs7", "showNetworkError", "java/lang/Exception", ProfileManager.VERSION);
            try {
                ViewStub viewStub3 = this.g;
                if (viewStub3 != null) {
                    viewStub3.setVisibility(0);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ecs7", "showNetworkError", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LLLFZ() {
        String enterFrom;
        Context context;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        C1182040gkx c1182040gkx = this.d;
        ViewGroup.LayoutParams layoutParams = null;
        if (c1182040gkx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx = null;
        }
        ECSearchParam eCSearchParam = c1182040gkx.d;
        if (eCSearchParam != null) {
            enterFrom = eCSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!C967060bAD.LIZ(enterFrom, this.V)) {
            if ((Intrinsics.areEqual(this.V, "goods") && !C882160YcN.LIZ()) || (context = getFragment().getContext()) == null) {
                return;
            }
            if (this.Z == 1) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061a71);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061a70);
            }
            if (this.Z == 1) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061a6f);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061a6e);
            }
            FrameLayout frameLayout = this.x;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            View view = this.f12056O;
            if (view != null) {
                view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                view.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.height = DimensUtilKt.getDp(110);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            }
            View view2 = this.P;
            if (view2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22});
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                view2.setBackground(gradientDrawable);
                view2.setVisibility(0);
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = DimensUtilKt.getDp(80);
                    layoutParams = layoutParams3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        RecyclerView recyclerView;
        super.onUnBind();
        EventBusWrapper.unregister(this);
        getFragment().getLifecycle().removeObserver(this);
        if (this.x1) {
            EventCenter.unregisterJsEventSubscriber("updateAddress", this.y1);
            this.x1 = false;
        }
        EventCenter.unregisterJsEventSubscriber("ecom.search.display_overlay", this.L1);
        EventCenter.unregisterJsEventSubscriber("ecom.search.close_ai_panel", this.H1);
        C1017030cSo c1017030cSo = this.C1;
        if (c1017030cSo != null) {
            c1017030cSo.LIZ(false);
        }
        this.C1 = null;
        ECSearchResultFragment fragment = this.a;
        Object listener = this.V1.getValue();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = ((LinkedHashMap) C1019440cWh.LIZIZ).get(Integer.valueOf(fragment.hashCode()));
        if (obj != null) {
            Map<InterfaceC1175140gZp, List<InterfaceC961080b0Z>> map = C1019440cWh.LIZJ;
            List list = (List) ((LinkedHashMap) map).get(obj);
            if (list != null) {
                list.remove(listener);
                map.put(obj, list);
            }
        }
        if (ABManager.getInstance().getIntValue(true, "ec_live_search_promotion_card_adapter_release", 31744, 1) == 1 && (recyclerView = this.b) != null) {
            recyclerView.setAdapter(null);
        }
        C1185050gpo c1185050gpo = this.Q;
        if (c1185050gpo != null) {
            EventCenter.enqueueEvent(new Event("freshPromotionList", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject())));
            c1185050gpo.LIZ();
        }
        this.Q = null;
    }

    public final void LLJZIJLIL(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        C1222910hos c1222910hosLIZIZ;
        if (Intrinsics.areEqual(this.V, "goods") && C0ZJZ.LIZ() && (c1222910hosLIZIZ = C1182090gl2.LIZIZ()) != null) {
            c1222910hosLIZIZ.LIZLLL(searchCommodityAggregateResponse.LJJLJLI());
        }
    }

    public static boolean LLJLLL(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        DynamicPatch dynamicPatch;
        boolean z;
        KiwiStruct kiwiStructLJLIL = searchCommodityAggregateResponse.LJLIL();
        if (kiwiStructLJLIL != null) {
            kiwiStructLJLIL.getDynamicPatch();
        }
        KiwiStruct kiwiStructLJLIL2 = searchCommodityAggregateResponse.LJLIL();
        if (kiwiStructLJLIL2 != null && (dynamicPatch = kiwiStructLJLIL2.getDynamicPatch()) != null) {
            int iLJ = C1IUN.LIZJ.LJ(dynamicPatch);
            try {
                z = !TextUtils.isEmpty(Uri.parse(dynamicPatch.getSchema()).getQueryParameter("surl"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ecs7", "hakiwfru", "java/lang/Throwable", ProfileManager.VERSION);
                z = false;
            }
            if (iLJ != 2 || !z) {
                return true;
            }
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseLongPressLayoutEvent(C0Z07 closeLongPressLayoutEvent) {
        int iLIZJ;
        InterfaceC879880YWx interfaceC879880YWx;
        Intrinsics.checkNotNullParameter(closeLongPressLayoutEvent, "closeLongPressLayoutEvent");
        ESCommonList eSCommonList = this.C2;
        int iLIZLLL = 0;
        if (eSCommonList != null && eSCommonList.getItemCount() > 0) {
            Long l = closeLongPressLayoutEvent.LIZ;
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                iLIZJ = CommonSearchHelper.LIZJ(recyclerView);
            } else {
                iLIZJ = 0;
            }
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                iLIZLLL = CommonSearchHelper.LIZLLL(recyclerView2);
            }
            int i = iLIZLLL + 1;
            while (iLIZJ < i) {
                RecyclerView recyclerView3 = this.b;
                Object objFindViewHolderForAdapterPosition = null;
                if (recyclerView3 != null) {
                    objFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(iLIZJ);
                }
                if ((objFindViewHolderForAdapterPosition instanceof InterfaceC879880YWx) && (interfaceC879880YWx = (InterfaceC879880YWx) objFindViewHolderForAdapterPosition) != null) {
                    interfaceC879880YWx.I0(l);
                }
                ICommodityAnniexService.LIZ.getClass();
                ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
                if (iCommodityAnniexServiceLIZ != null) {
                    iCommodityAnniexServiceLIZ.LJJIJ(this.b, iLIZJ, l);
                }
                iLIZJ++;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0gmK] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0gls] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0ZJl] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0gl3] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0glq] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0YWw] */
    public ECSearchResultListPresenter(ECSearchResultFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        this.a = baseFragment;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 816));
        this.f12060t = 1;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 818));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 819));
        this.T = new Runnable() { // from class: X.0YWw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                int iLIZJ;
                int iLIZLLL;
                Object objFindViewHolderForAdapterPosition;
                InterfaceC879880YWx interfaceC879880YWx;
                boolean zLJJIII;
                ECSearchResultListPresenter eCSearchResultListPresenter = this.a;
                ESCommonList eSCommonList = eCSearchResultListPresenter.C2;
                if (eSCommonList != null && eSCommonList.getItemCount() > 0 && !ECSearchResultListPresenter.LLJJL()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isRealResume ");
                    if (eCSearchResultListPresenter.S && eCSearchResultListPresenter.H0 && eCSearchResultListPresenter.L0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    C1181120gjT.LIZ("SearchCommodityLongPressContent", StringBuilderCache.release(sb));
                    if (eCSearchResultListPresenter.S && eCSearchResultListPresenter.H0 && eCSearchResultListPresenter.L0) {
                        RecyclerView recyclerView = eCSearchResultListPresenter.b;
                        if (recyclerView != null) {
                            iLIZJ = CommonSearchHelper.LIZJ(recyclerView);
                        } else {
                            iLIZJ = 0;
                        }
                        RecyclerView recyclerView2 = eCSearchResultListPresenter.b;
                        if (recyclerView2 != null) {
                            iLIZLLL = CommonSearchHelper.LIZLLL(recyclerView2);
                        } else {
                            iLIZLLL = 0;
                        }
                        int i = iLIZLLL + 1;
                        while (iLIZJ < i) {
                            RecyclerView recyclerView3 = eCSearchResultListPresenter.b;
                            SearchAggregateCommodity searchAggregateCommodity = null;
                            if (recyclerView3 != null) {
                                objFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(iLIZJ);
                            } else {
                                objFindViewHolderForAdapterPosition = null;
                            }
                            if (objFindViewHolderForAdapterPosition instanceof InterfaceC879880YWx) {
                                interfaceC879880YWx = (InterfaceC879880YWx) objFindViewHolderForAdapterPosition;
                            } else {
                                interfaceC879880YWx = null;
                            }
                            if (interfaceC879880YWx != null) {
                                C1182040gkx c1182040gkx = eCSearchResultListPresenter.d;
                                if (c1182040gkx == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                } else {
                                    List<SearchAggregateCommodity> items = c1182040gkx.getItems();
                                    if (items != null) {
                                        searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items, iLIZJ);
                                    }
                                }
                                zLJJIII = interfaceC879880YWx.x1(searchAggregateCommodity);
                            } else {
                                ICommodityAnniexService.LIZ.getClass();
                                ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
                                if (iCommodityAnniexServiceLIZ != null) {
                                    RecyclerView recyclerView4 = eCSearchResultListPresenter.b;
                                    C1182040gkx c1182040gkx2 = eCSearchResultListPresenter.d;
                                    if (c1182040gkx2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        c1182040gkx2 = null;
                                    }
                                    List<SearchAggregateCommodity> items2 = c1182040gkx2.getItems();
                                    if (items2 != null) {
                                        searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items2, iLIZJ);
                                    }
                                    zLJJIII = iCommodityAnniexServiceLIZ.LJJIII(recyclerView4, iLIZJ, searchAggregateCommodity);
                                } else {
                                    continue;
                                    iLIZJ++;
                                }
                            }
                            if (zLJJIII) {
                                return;
                            } else {
                                iLIZJ++;
                            }
                        }
                    }
                }
            }
        };
        this.V = baseFragment.getTabType();
        this.W = baseFragment.o2();
        this.f12057X = baseFragment.BV();
        this.f12058Y = baseFragment.CV();
        this.Z = baseFragment.getTheme();
        this.L0 = true;
        this.V0 = true;
        this.y1 = new JsEventSubscriber() { // from class: X.0gmK
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    ECSearchResultListPresenter eCSearchResultListPresenter = this.a;
                    String string2 = params.getString("action");
                    XReadableMap map = params.getMap("data");
                    C1182040gkx c1182040gkx = null;
                    if (map != null) {
                        string = map.getString("id");
                        numValueOf = Integer.valueOf(map.getInt("address_type"));
                    } else {
                        string = null;
                        numValueOf = null;
                    }
                    if (params.getInt("source_type") == 1) {
                        return;
                    }
                    if (TextUtils.equals(string2, "select") || TextUtils.equals(string2, "update")) {
                        C1182040gkx c1182040gkx2 = eCSearchResultListPresenter.d;
                        if (c1182040gkx2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c1182040gkx2 = null;
                        }
                        c1182040gkx2.nl1(numValueOf, string, false);
                        C1182040gkx c1182040gkx3 = eCSearchResultListPresenter.d;
                        if (c1182040gkx3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            c1182040gkx = c1182040gkx3;
                        }
                        c1182040gkx.fl1();
                    }
                }
            }
        };
        this.H1 = new JsEventSubscriber() { // from class: X.0gls
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                boolean z;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (this.a.getFragment().getContext() != null && (params = jsEvent.getParams()) != null) {
                    ECSearchResultListPresenter eCSearchResultListPresenter = this.a;
                    int i = params.getInt("with_anim");
                    C1017030cSo c1017030cSo = eCSearchResultListPresenter.C1;
                    if (c1017030cSo != null) {
                        if (i > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1017030cSo.LIZ(z);
                    }
                }
            }
        };
        this.L1 = new JsEventSubscriber() { // from class: X.0ZJl
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                String enterFrom;
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (this.a.getFragment().getContext() != null && (params = jsEvent.getParams()) != null) {
                    ECSearchResultListPresenter eCSearchResultListPresenter = this.a;
                    XReadableMap map2 = params.getMap("rect_data");
                    if (map2 == null) {
                        return;
                    }
                    C1013530cNA c1013530cNA = new C1013530cNA(map2.getString("id"), DimensUtilKt.getDp(Double.valueOf(map2.getDouble("width"))), DimensUtilKt.getDp(Double.valueOf(map2.getDouble("height"))), DimensUtilKt.getDp(Double.valueOf(map2.getDouble("left"))), DimensUtilKt.getDp(Double.valueOf(map2.getDouble("top"))), DimensUtilKt.getDp(Double.valueOf(map2.getDouble("right"))), DimensUtilKt.getDp(Double.valueOf(map2.getDouble("bottom"))));
                    int i = params.getInt("height");
                    String string = params.getString("raw_data");
                    int i2 = params.getInt("pass_through_top");
                    params.getInt("pass_through_bottom");
                    String string2 = params.getString("schema");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1182040gkx c1182040gkx = eCSearchResultListPresenter.d;
                    if (c1182040gkx == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1182040gkx = null;
                    }
                    linkedHashMap.put("search_keyword", c1182040gkx.ll1());
                    C1182040gkx c1182040gkx2 = eCSearchResultListPresenter.d;
                    if (c1182040gkx2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1182040gkx2 = null;
                    }
                    ECSearchParam eCSearchParam = c1182040gkx2.d;
                    if (eCSearchParam != null) {
                        enterFrom = eCSearchParam.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    linkedHashMap.put("enter_from", enterFrom);
                    C1182040gkx c1182040gkx3 = eCSearchResultListPresenter.d;
                    if (c1182040gkx3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1182040gkx3 = null;
                    }
                    linkedHashMap.put("show_format", c1182040gkx3.al1());
                    C1182040gkx c1182040gkx4 = eCSearchResultListPresenter.d;
                    if (c1182040gkx4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1182040gkx4 = null;
                    }
                    linkedHashMap.put("origin_format", c1182040gkx4.f3010t);
                    XReadableMap map3 = params.getMap("log_data");
                    if (map3 != null && (map = map3.toMap()) != null) {
                        linkedHashMap.putAll(map);
                    }
                    C1017030cSo c1017030cSo = new C1017030cSo(eCSearchResultListPresenter.getFragment());
                    eCSearchResultListPresenter.C1 = c1017030cSo;
                    c1017030cSo.LIZJ(eCSearchResultListPresenter.b, c1013530cNA, i, i2, i2, string2, string, linkedHashMap);
                }
            }
        };
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(675));
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 885));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 817));
        this.v2 = new C0JYC() { // from class: X.0gl3
            @Override // X.C0JYC
            public void onReceiveJsEvent(Map<String, ? extends Object> map) {
                FragmentActivity activity;
                if (map != null) {
                    ECSearchResultListPresenter eCSearchResultListPresenter = this.LIZ;
                    Object obj = map.get("containerID");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(eCSearchResultListPresenter.u2, obj) && (activity = eCSearchResultListPresenter.getFragment().getActivity()) != null) {
                        activity.finish();
                    }
                }
            }
        };
        this.y2 = new C0YWK() { // from class: X.0glq
            @Override // X.C0YWK
            public final void loadMore() {
                if (!this.a.x2) {
                    ECSearchTaskOptStrategy.LIZ.getClass();
                    Integer numLIZ = ((C962500b2r) ECSearchTaskOptStrategy.LIZIZ.getValue()).LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 1) {
                        Handler handlerLJII = SearchTool.LJII();
                        final ECSearchResultListPresenter eCSearchResultListPresenter = this.a;
                        handlerLJII.postDelayed(new Runnable() { // from class: X.0gm0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                eCSearchResultListPresenter.LLLFF(null);
                            }
                        }, 400L);
                        return;
                    }
                }
                this.a.LLLFF(null);
            }
        };
        this.P2 = new ASListenerS16S0100000_26(this, 9);
    }

    public final void LLLFF(Integer num) {
        Integer numLJJIJIIJIL;
        SearchResultParam searchResultParam;
        int iIntValue;
        int pageType;
        int iIntValue2;
        InterfaceC1175240gZz interfaceC1175240gZzLJII;
        InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL = LLJLILLLLZIIL();
        C1182040gkx c1182040gkx = null;
        if (interfaceC1181990gksLLJLILLLLZIIL != null && (interfaceC1175240gZzLJII = interfaceC1181990gksLLJLILLLLZIIL.LJII()) != null) {
            numLJJIJIIJIL = interfaceC1175240gZzLJII.LJJIJIIJIL();
        } else {
            numLJJIJIIJIL = null;
        }
        C1182520glj c1182520glj = C1182520glj.LIZ;
        C1182040gkx c1182040gkx2 = this.d;
        if (c1182040gkx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx2 = null;
        }
        ECSearchParam eCSearchParam = c1182040gkx2.d;
        if (eCSearchParam != null) {
            searchResultParam = eCSearchParam.getSearchResultParam();
        } else {
            searchResultParam = null;
        }
        boolean z = false;
        if (numLJJIJIIJIL != null) {
            iIntValue = numLJJIJIIJIL.intValue();
        } else {
            iIntValue = 0;
        }
        String str = this.V;
        if (str == null) {
            str = "goods";
        }
        C1182040gkx c1182040gkx3 = this.d;
        if (c1182040gkx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx3 = null;
        }
        ECSearchParam eCSearchParam2 = c1182040gkx3.d;
        if (eCSearchParam2 != null) {
            pageType = eCSearchParam2.getPageType();
        } else {
            pageType = -1;
        }
        if (num != null) {
            z = true;
        }
        if (searchResultParam != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - C1182520glj.LIZIZ;
            C1182520glj.LIZIZ = jCurrentTimeMillis;
            if (j >= 1000) {
                SearchResultParam searchResultParamCopy = searchResultParam.copy();
                Intrinsics.checkNotNullExpressionValue(searchResultParamCopy, "copy(...)");
                C1182510gli c1182510gli = new C1182510gli(searchResultParamCopy);
                c1182510gli.LIZIZ = jCurrentTimeMillis;
                c1182510gli.LJIIZILJ = pageType;
                c1182510gli.LJIJ = z;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 10;
                }
                c1182510gli.LJIIJ = iIntValue2;
                c1182510gli.LIZ.setIndex(iIntValue);
                c1182510gli.LJIILLIIL = str;
                c1182510gli.LJIILJJIL = NetworkStateManager.getInstance().getNetworkType();
                c1182510gli.LJIILL = C120C.LIZ.LIZIZ();
                C1182570glo c1182570glo = C1182520glj.LIZJ;
                c1182570glo.getClass();
                if (C1182600glr.LIZ(searchResultParamCopy)) {
                    String strLIZIZ = C1182600glr.LIZIZ(searchResultParamCopy);
                    Map<String, C1182510gli> linkedHashMap = (Map) ((LinkedHashMap) c1182570glo.LIZIZ).get(strLIZIZ);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                        c1182570glo.LIZIZ.put(strLIZIZ, linkedHashMap);
                    }
                    String keyword = searchResultParamCopy.getKeyword();
                    if (keyword == null) {
                        keyword = "";
                    }
                    linkedHashMap.put(keyword, c1182510gli);
                    if (!C1182600glr.LIZ(c1182510gli.LIZ)) {
                        SearchResultParam searchResultParam2 = c1182510gli.LIZ;
                        Intrinsics.checkNotNullParameter(searchResultParam2, "<this>");
                        searchResultParam2.activityCode = searchResultParamCopy.activityCode;
                        searchResultParam2.tabName = searchResultParamCopy.tabName;
                    }
                    c1182570glo.LIZ = c1182510gli;
                }
            }
        }
        C1182040gkx c1182040gkx4 = this.d;
        if (c1182040gkx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c1182040gkx = c1182040gkx4;
        }
        ECSearchRequestViewModel eCSearchRequestViewModel = c1182040gkx.n;
        if (eCSearchRequestViewModel != null) {
            eCSearchRequestViewModel.fl1(2, num);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClickLongPressFeedBackItemEvent(C0Z02 clickLongPressFeedBackItemEvent) {
        Long l;
        List<SearchAggregateCommodity> itemList;
        Intrinsics.checkNotNullParameter(clickLongPressFeedBackItemEvent, "clickLongPressFeedBackItemEvent");
        Context context = getFragment().getContext();
        if (context != null && C0Z05.LIZ().LIZIZ() && (l = clickLongPressFeedBackItemEvent.LIZ) != null) {
            long jLongValue = l.longValue();
            ESCommonList eSCommonList = this.C2;
            String strValueOf = String.valueOf(jLongValue);
            if (strValueOf != null && strValueOf.length() != 0 && eSCommonList != null && (itemList = eSCommonList.getItemList()) != null) {
                Iterator<SearchAggregateCommodity> it = itemList.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(String.valueOf(it.next().getDocId()), strValueOf)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null && numValueOf.intValue() >= 0) {
                    ICommodityAnniexService.LIZ.getClass();
                    ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
                    if (iCommodityAnniexServiceLIZ != null) {
                        iCommodityAnniexServiceLIZ.LJJIJIIJI(this.b, numValueOf.intValue());
                    }
                    ESCommonList eSCommonList2 = this.C2;
                    final int iIntValue = numValueOf.intValue();
                    if (eSCommonList2 != null && iIntValue >= 0) {
                        ESCommonListAdapter eSCommonListAdapter = eSCommonList2.b;
                        if (eSCommonListAdapter != null) {
                            eSCommonListAdapter.notifyItemChanged(iIntValue);
                        }
                        eSCommonList2.LJ(iIntValue);
                        ESCommonListAdapter eSCommonListAdapter2 = eSCommonList2.b;
                        if (eSCommonListAdapter2 != null) {
                            eSCommonListAdapter2.notifyItemChanged(iIntValue);
                        }
                        List<SearchAggregateCommodity> itemList2 = eSCommonList2.getItemList();
                        if (itemList2 != null) {
                            int size = itemList2.size();
                            while (iIntValue < size) {
                                InsertStatus insertStatus = C901830ZJi.LIZ;
                                final RecyclerView innerView = eSCommonList2.getInnerView();
                                if (innerView != null) {
                                    TimonTransmit.android_view_View_post(innerView, new Runnable() { // from class: X.0Ug0
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            InterfaceC877010YLw interfaceC877010YLw;
                                            RecyclerView recyclerView = innerView;
                                            int i2 = iIntValue;
                                            try {
                                                InsertStatus insertStatus2 = C901830ZJi.LIZ;
                                                InsertStatus status = InsertStatus.INSERTING;
                                                Intrinsics.checkNotNullParameter(status, "status");
                                                C901830ZJi.LIZ = status;
                                                Object objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                                                if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof InterfaceC877010YLw) && (interfaceC877010YLw = (InterfaceC877010YLw) objFindViewHolderForAdapterPosition) != null) {
                                                    interfaceC877010YLw.LJJIL();
                                                }
                                                InsertStatus status2 = InsertStatus.INSERTED;
                                                Intrinsics.checkNotNullParameter(status2, "status");
                                                C901830ZJi.LIZ = status2;
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.pit.com5.CommodityPitayaHelper$cardReMobShow$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    });
                                }
                                iIntValue++;
                            }
                        }
                    }
                    IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "反馈成功，将为你优化搜索结果", null, null, 0, false, null, false, 252, null);
                    if (iDuxToastOperationMakeShowSystemToast$default != null) {
                        iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLJZ(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter.LLJZ(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0112  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C21629419e5 r10) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter.onEvent(X.19e5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIIIL(java.lang.String r10, com.ss.android.ugc.aweme.flowfeed.utils.a0 r11) {
        /*
            r9 = this;
            androidx.recyclerview.widget.RecyclerView r6 = r9.b
            r2 = 0
            if (r6 == 0) goto L31
            X.0YOu r0 = com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService r3 = X.C877770YOu.LIZ()
            if (r3 == 0) goto L31
            androidx.fragment.app.Fragment r0 = r9.getFragment()
            androidx.fragment.app.FragmentActivity r5 = r0.getActivity()
            kotlin.jvm.internal.ALambdaS910S0100000_26 r8 = new kotlin.jvm.internal.ALambdaS910S0100000_26
            r0 = 409(0x199, float:5.73E-43)
            r8.<init>(r9, r0)
            r7 = r11
            X.0Ybc r7 = (X.C881690Ybc) r7
            r4 = r10
            X.0Ybb r1 = r3.LJIIIZ(r4, r5, r6, r7, r8)
        L27:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
            if (r0 == 0) goto L2c
            r2 = r1
        L2c:
            r9.R = r2
            r11.LJII = r2
            return
        L31:
            r1 = r2
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter.LLLIIIIL(java.lang.String, com.ss.android.ugc.aweme.flowfeed.utils.a0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LLLI(SearchCommodityAggregateResponse searchCommodityAggregateResponse, boolean z) {
        SearchResultParam searchResultParam;
        int iIntValue;
        View view;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        String keyword;
        String imprId;
        String keyword2;
        int screenWidth;
        Integer numValueOf;
        View view2;
        View view3;
        View view4;
        String imprId2;
        C1180010ghg c1180010ghg;
        C1180110ghq c1180110ghq;
        ICommodityGuideSearchHeadViewV2 iCommodityGuideSearchHeadViewV2;
        View view5;
        FrameLayout frameLayout2;
        ViewGroup viewGroup2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        if (!getFragment().isAdded() || this.f12060t == 3) {
            return false;
        }
        System.currentTimeMillis();
        C1182040gkx c1182040gkx = this.d;
        Integer numValueOf2 = null;
        if (c1182040gkx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx = null;
        }
        ECSearchParam eCSearchParam = c1182040gkx.d;
        C1182040gkx c1182040gkx2 = this.d;
        if (c1182040gkx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1182040gkx2 = null;
        }
        ECSearchParam eCSearchParam2 = c1182040gkx2.d;
        if (eCSearchParam2 != null) {
            searchResultParam = eCSearchParam2.getSearchResultParam();
        } else {
            searchResultParam = null;
        }
        GuideSearchWordsV2 guideSearchWordsV2 = searchCommodityAggregateResponse.getGuideSearchWordsV2();
        if (guideSearchWordsV2 == null) {
            if (!z) {
                this.f12060t = 3;
            }
            ICommodityGuideSearchHeadViewV2 iCommodityGuideSearchHeadViewV22 = this.u;
            if (iCommodityGuideSearchHeadViewV22 != null) {
                iCommodityGuideSearchHeadViewV22.setViewVisibility(8);
            }
            return false;
        }
        Integer cardStyle = guideSearchWordsV2.getCardStyle();
        if (cardStyle != null) {
            iIntValue = cardStyle.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 1) {
            this.u = (ICommodityGuideSearchHeadViewV2) this.w.getValue();
        } else {
            this.u = (ICommodityGuideSearchHeadViewV2) this.v.getValue();
        }
        if (C014H.LIZLLL()) {
            if (z && (frameLayout3 = this.s) != null && frameLayout3.getChildCount() > 0 && (frameLayout4 = this.s) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
            }
        } else {
            Object obj = this.u;
            if ((obj instanceof View) && (view = (View) obj) != null) {
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                FrameLayout frameLayout5 = this.s;
                if (frameLayout5 != null && frameLayout5.getChildCount() > 0 && (frameLayout = this.s) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                FrameLayout frameLayout6 = this.s;
                if (frameLayout6 != null) {
                    frameLayout6.addView(view);
                }
            }
        }
        if (this.f12060t == 2) {
            this.f12060t = 3;
            if (C014H.LIZLLL()) {
                Object obj2 = this.u;
                if ((obj2 instanceof View) && (view5 = (View) obj2) != null) {
                    ViewParent parent2 = view5.getParent();
                    if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view5);
                    }
                    FrameLayout frameLayout7 = this.s;
                    if (frameLayout7 != null && frameLayout7.getChildCount() > 0 && (frameLayout2 = this.s) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                    }
                    FrameLayout frameLayout8 = this.s;
                    if (frameLayout8 != null) {
                        frameLayout8.addView(view5);
                    }
                }
            }
            ICommodityGuideSearchHeadViewV2 iCommodityGuideSearchHeadViewV23 = this.u;
            if (iCommodityGuideSearchHeadViewV23 != null) {
                iCommodityGuideSearchHeadViewV23.setViewPagerVisibility(0);
            }
            return true;
        }
        ICommodityGuideSearchHeadViewV2 iCommodityGuideSearchHeadViewV24 = this.u;
        if (iCommodityGuideSearchHeadViewV24 != null) {
            iCommodityGuideSearchHeadViewV24.setIsPreChunkData(Boolean.valueOf(z));
        }
        if (z) {
            int i = this.f12060t;
            if (i != 3 && i != 4 && !C014H.LIZLLL() && (iCommodityGuideSearchHeadViewV2 = this.u) != null) {
                iCommodityGuideSearchHeadViewV2.setViewPagerVisibility(4);
            }
            this.f12060t = 2;
        } else if (ABManager.getInstance().getIntValue(true, "ec_search_gs_seq_fix", 31744, 1) == 1) {
            this.f12060t = 3;
        }
        ICommodityGuideSearchHeadViewV2 iCommodityGuideSearchHeadViewV25 = this.u;
        if (iCommodityGuideSearchHeadViewV25 != 0) {
            iCommodityGuideSearchHeadViewV25.setSearchResultParam(searchResultParam);
            if ((iCommodityGuideSearchHeadViewV25 instanceof C1180110ghq) && (c1180110ghq = (C1180110ghq) iCommodityGuideSearchHeadViewV25) != null) {
                c1180110ghq.setECSearchParams(eCSearchParam);
            }
            if ((iCommodityGuideSearchHeadViewV25 instanceof C1180010ghg) && (c1180010ghg = (C1180010ghg) iCommodityGuideSearchHeadViewV25) != null) {
                c1180010ghg.setECSearchParams(eCSearchParam);
            }
            StringBuilder sb = new StringBuilder("setGuideSearchWordList: bindData: keyword = ");
            String str = "";
            if (eCSearchParam == null || (keyword = eCSearchParam.getKeyword()) == null) {
                keyword = "";
            }
            sb.append(keyword);
            sb.append(" searchId = ");
            LogPbBean logPb = searchCommodityAggregateResponse.getLogPb();
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            sb.append(imprId);
            Logger.d("GuideSearchOpt", sb.toString());
            if (eCSearchParam == null || (keyword2 = eCSearchParam.getKeyword()) == null) {
                keyword2 = "";
            }
            LogPbBean logPb2 = searchCommodityAggregateResponse.getLogPb();
            if (logPb2 != null && (imprId2 = logPb2.getImprId()) != null) {
                str = imprId2;
            }
            iCommodityGuideSearchHeadViewV25.bindData(guideSearchWordsV2, keyword2, str, this.W, null);
            if (C014H.LIZLLL()) {
                FrameLayout frameLayout9 = this.s;
                if (frameLayout9 != null) {
                    screenWidth = frameLayout9.getMeasuredWidth();
                } else {
                    screenWidth = ScreenUtils.getScreenWidth(getFragment().getContext());
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                boolean z2 = iCommodityGuideSearchHeadViewV25 instanceof View;
                if (z2 && (view4 = (View) iCommodityGuideSearchHeadViewV25) != null) {
                    view4.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                StringBuilder sb2 = new StringBuilder("gs view measureWidth = ");
                if (z2 && (view3 = (View) iCommodityGuideSearchHeadViewV25) != null) {
                    numValueOf = Integer.valueOf(view3.getMeasuredWidth());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(", measuredHeight = ");
                if (z2 && (view2 = (View) iCommodityGuideSearchHeadViewV25) != null) {
                    numValueOf2 = Integer.valueOf(view2.getMeasuredHeight());
                }
                sb2.append(numValueOf2);
                Logger.d("KeepListDebug", sb2.toString());
            }
        }
        return true;
    }
}
