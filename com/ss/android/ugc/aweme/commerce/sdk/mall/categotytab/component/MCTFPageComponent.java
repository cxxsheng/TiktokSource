package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import O.O;
import X.C0N68;
import X.C0N6A;
import X.C0N6B;
import X.C0NEA;
import X.C0NEB;
import X.C0NFK;
import X.C0NIQ;
import X.C0O4A;
import X.C0O4K;
import X.C1008700cFN;
import X.C1027220cjF;
import X.C583520Mnr;
import X.C585360Mqp;
import X.C589380MxJ;
import X.C592960N7j;
import X.C594480NDf;
import X.C594570NDo;
import X.C595550NHi;
import X.CountDownTimerC594660NDx;
import X.InterfaceC415770GBw;
import X.InterfaceC583500Mnp;
import X.RunnableC592930N7g;
import X.RunnableC592940N7h;
import Y.AConsumerS101S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.event.ProductDetailHalfPageCloseEvent;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.MallCategoryTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.optimize.MallClassOpt;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes7.dex */
public final class MCTFPageComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements InterfaceC583500Mnp {
    public static final /* synthetic */ Collection s;
    public MallCategoryTabFragment d;
    public FrameLayout g;
    public ViewGroup i;
    public boolean j;
    public CountDownTimerC594660NDx k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9097m;
    public ViewGroup p;
    public final MallClassOpt e = new MallClassOpt();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(538));
    public final C594570NDo h = new C594570NDo();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(172));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(539));
    public final AConsumerS101S0100000_14 q = new AConsumerS101S0100000_14(this, 115);
    public boolean r = true;

    static {
        ArrayList arrayList = new ArrayList(8);
        s = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(204, 0, MallPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(205, 0, MallPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(206, 0, MallPageState.ON_REFRESH, false, "onRefresh"));
        arrayList.add(new C0O4K(207, 0, MallPageState.ENTER_BY_SCHEMA, false, "enterBySchema"));
        arrayList.add(new C0O4K(208, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return s;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFPageComponent";
    }

    public final C0NEB LJI() {
        return (C0NEB) this.f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final boolean LS() {
        return ((MCTFMiddleware) LIZLLL()).LJJ;
    }

    public final MallCategoryTabFragment LJII() {
        MallCategoryTabFragment mallCategoryTabFragment;
        if (this.d == null) {
            Fragment fragmentLIZJ = LIZJ();
            if (fragmentLIZJ instanceof MallCategoryTabFragment) {
                mallCategoryTabFragment = (MallCategoryTabFragment) fragmentLIZJ;
            } else {
                mallCategoryTabFragment = null;
            }
            this.d = mallCategoryTabFragment;
        }
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ() {
        MallCategoryTab mallCategoryTabJe;
        String tabId;
        C0N68 c0n68LIZ;
        C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
        if (c0n6bLIZJ != null && (mallCategoryTabJe = c0n6bLIZJ.je()) != null && (tabId = mallCategoryTabJe.getTabId()) != null && !Intrinsics.areEqual(tabId, CategoryTabId.HOME.getId()) && (c0n68LIZ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZ()) != null) {
            c0n68LIZ.zK("ec.event.mallTriggerRefreshAPI", MapsKt__MapsKt.emptyMap());
        }
    }

    public final void LJIIJJI() {
        C0NEB c0nebLJI;
        if (((Boolean) MallOptUtil.LJ.getValue()).booleanValue() && (c0nebLJI = LJI()) != null) {
            ECAppInfoService.INSTANCE.getApplicationContext();
            c0nebLJI.LJII(new C595550NHi());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final boolean dO() {
        MallCategoryTab mallCategoryTabJe;
        C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
        if (c0n6bLIZJ != null && (mallCategoryTabJe = c0n6bLIZJ.je()) != null) {
            return Intrinsics.areEqual(mallCategoryTabJe.getPageDisableRefresh(), Boolean.TRUE);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final void D6() {
        FrameLayout frameLayout;
        Integer value;
        ViewGroup viewGroup = this.i;
        if (viewGroup == null || (frameLayout = this.g) == null) {
            return;
        }
        int height = viewGroup.getHeight();
        int bottom = frameLayout.getBottom();
        if (height > 0 && ((value = ((C592960N7j) getViewModel()).b.getValue()) == null || value.intValue() != height)) {
            ((C592960N7j) getViewModel()).b.setValue(Integer.valueOf(height));
        }
        if (bottom > 0) {
            Integer value2 = ((C592960N7j) getViewModel()).e.getValue();
            if (value2 == null || value2.intValue() != bottom) {
                ((C592960N7j) getViewModel()).e.setValue(Integer.valueOf(bottom));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        long jLongValue;
        C0NEB c0nebLJI;
        if (((MCTFMiddleware) LIZLLL()).LJ()) {
            ECPrefetchSetting.LIZ.getClass();
            Long lLJI = ECPrefetchSetting.LIZ().LJI();
            if (lLJI != null) {
                jLongValue = lLJI.longValue() * 1000;
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            if (((MCTFMiddleware) LIZLLL()).LIZLLL > -1 && System.currentTimeMillis() - ((MCTFMiddleware) LIZLLL()).LIZLLL > jLongValue && (c0nebLJI = LJI()) != null) {
                c0nebLJI.LJII(new C0NEA());
            }
        }
        ((InterfaceC415770GBw) this.n.getValue()).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final PageFinder wJ() {
        Fragment fragmentL;
        PageFinder pageFinderVia;
        String pageId;
        PageFinder pageFinderVia2 = null;
        try {
            C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
            if (c0n6bLIZJ == null || (fragmentL = c0n6bLIZJ.L()) == null || (pageFinderVia = PageFinder.via(fragmentL)) == null || (pageId = BtmSDK.INSTANCE.getPageId(pageFinderVia)) == null) {
                return null;
            }
            pageFinderVia2 = PageFinder.via(pageId);
            return pageFinderVia2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.com3.mc", "getSelectPageBtmPageFinder", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C589380MxJ.LIZIZ, O.C("getSelectPageBtmPageFinder error: ", e.getMessage()));
            EnsureManager.ensureNotReachHere(e);
            return pageFinderVia2;
        }
    }

    public final void LJIIIZ(boolean z) {
        if (z) {
            CountDownTimerC594660NDx countDownTimerC594660NDx = this.k;
            if (countDownTimerC594660NDx != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC594660NDx);
                countDownTimerC594660NDx.start();
                return;
            }
            return;
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx2 = this.k;
        if (countDownTimerC594660NDx2 != null) {
            countDownTimerC594660NDx2.cancel();
        }
        ((InterfaceC415770GBw) this.n.getValue()).pause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final Boolean Aq(C583520Mnr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) ((MCTFMiddleware) LIZLLL()).LJIJJ;
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
            return Boolean.valueOf(((MCTFMiddleware) LIZLLL()).LJJ);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final Boolean CH(C583520Mnr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) ((MCTFMiddleware) LIZLLL()).LJIJJ;
        if (arrayList.contains(listener)) {
            arrayList.remove(listener);
            return Boolean.valueOf(((MCTFMiddleware) LIZLLL()).LJJ);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(EnterPageType source) {
        Integer numTn;
        C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
        if (c0n6bLIZJ != null && (numTn = c0n6bLIZJ.tn()) != null) {
            int iIntValue = numTn.intValue();
            C0N6A c0n6a = ((MCTFMiddleware) LIZLLL()).LJIILL;
            c0n6a.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            c0n6a.LIZIZ.LJIIIZ.LIZ(new RunnableC592940N7h(c0n6a, iIntValue, iIntValue, source));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL(EnterPageType source) {
        Integer numTn;
        C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
        if (c0n6bLIZJ != null && (numTn = c0n6bLIZJ.tn()) != null) {
            int iIntValue = numTn.intValue();
            C0N6A c0n6a = ((MCTFMiddleware) LIZLLL()).LJIILL;
            c0n6a.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            c0n6a.LIZIZ.LJIIIZ.LIZ(new RunnableC592930N7g(c0n6a, iIntValue, iIntValue, source));
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8m);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8n);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qf3);
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onBottomTabChanged(C1008700cFN event) {
        MallHomeFragment mallHomeFragmentUI;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, "MALL") && Intrinsics.areEqual(event.LIZIZ, "MALL")) {
            ((MallRecommendInfoHelper) ((MCTFMiddleware) LIZLLL()).LJJIFFI.getValue()).LIZLLL = false;
            MallCategoryTabFragment mallCategoryTabFragmentLJII = LJII();
            if (mallCategoryTabFragmentLJII != null) {
                mallCategoryTabFragmentLJII.y = C0O4A.LIZLLL;
            }
            MallCategoryTabFragment mallCategoryTabFragmentLJII2 = LJII();
            if (mallCategoryTabFragmentLJII2 != null) {
                mallCategoryTabFragmentLJII2.f9091t = System.currentTimeMillis();
            }
            MallCategoryTabFragment mallCategoryTabFragmentLJII3 = LJII();
            if (mallCategoryTabFragmentLJII3 != null) {
                mallCategoryTabFragmentLJII3.r = C594480NDf.LIZJ(event.LIZ);
            }
            MallCategoryTabFragment mallCategoryTabFragmentLJII4 = LJII();
            if (mallCategoryTabFragmentLJII4 != null) {
                mallCategoryTabFragmentLJII4.v = "click_button_icon";
            }
            LJFF();
            LJIIIZ(true);
            LJIIIIZZ(true, true);
            C1027220cjF.LIZIZ().tryCloseInnerPage("");
            MCTFMiddleware mCTFMiddleware = (MCTFMiddleware) LIZLLL();
            mCTFMiddleware.LJIILIIL.setValue(Boolean.TRUE);
            mCTFMiddleware.LJFF("bottom_tab", true);
            mCTFMiddleware.LIZIZ(true);
            LJIIJ();
            MallCategoryTabFragment mallCategoryTabFragmentLJII5 = LJII();
            if (mallCategoryTabFragmentLJII5 != null) {
                SuperMallFragment.dW(mallCategoryTabFragmentLJII5);
            }
            if (!this.r) {
                LJIIL(EnterPageType.MALL_BOTTOM_TAB);
            }
            this.r = false;
        }
        if (Intrinsics.areEqual(event.LIZ, "MALL") && !Intrinsics.areEqual(event.LIZIZ, "MALL")) {
            this.h.getClass();
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "MallCrashListener start remove listener ");
            this.e.LIZIZ();
            C0NIQ.LIZ.getClass();
            C0NIQ.LJII();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MallCategoryTabFragment mallCategoryTabFragmentLJII6 = LJII();
            if (mallCategoryTabFragmentLJII6 != null) {
                mallCategoryTabFragmentLJII6.u = System.currentTimeMillis();
            }
            ((MCTFMiddleware) LIZLLL()).LIZLLL = jCurrentTimeMillis;
            MallCategoryTabFragment mallCategoryTabFragmentLJII7 = LJII();
            if (mallCategoryTabFragmentLJII7 != null) {
                mallCategoryTabFragmentLJII7.y = C0O4A.LIZLLL;
            }
            MallCategoryTabFragment mallCategoryTabFragmentLJII8 = LJII();
            if (mallCategoryTabFragmentLJII8 != null) {
                String strLIZJ = C594480NDf.LIZJ(event.LIZIZ);
                Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
                mallCategoryTabFragmentLJII8.z = strLIZJ;
            }
            MallCategoryTabFragment mallCategoryTabFragmentLJII9 = LJII();
            if (mallCategoryTabFragmentLJII9 != null) {
                mallCategoryTabFragmentLJII9.ZV();
            }
            LJIIIZ(false);
            LJIIIIZZ(false, false);
            MCTFMiddleware mCTFMiddleware2 = (MCTFMiddleware) LIZLLL();
            mCTFMiddleware2.LJIILIIL.setValue(Boolean.FALSE);
            mCTFMiddleware2.LJFF("bottom_tab", false);
            EventBusWrapper.post(new ProductDetailHalfPageCloseEvent("bottom_mall"));
            LJIILIIL(EnterPageType.MALL_BOTTOM_TAB);
            MallCategoryTabFragment mallCategoryTabFragmentLJII10 = LJII();
            if (mallCategoryTabFragmentLJII10 != null) {
                mallCategoryTabFragmentLJII10.fW();
            }
            MallCategoryTabFragment mallCategoryTabFragmentLJII11 = LJII();
            if (mallCategoryTabFragmentLJII11 != null) {
                try {
                    mallCategoryTabFragmentLJII11.N.LIZ.B = "";
                    mallCategoryTabFragmentLJII11.l.put("delivery_unique_id", "");
                    C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
                    Unit unit = null;
                    if (c0n68LIZJ != null) {
                        mallHomeFragmentUI = c0n68LIZJ.uI();
                    } else {
                        mallHomeFragmentUI = null;
                    }
                    if ((mallHomeFragmentUI instanceof MallHomeFragment) && mallHomeFragmentUI != null) {
                        BcmSDK bcmSDK = BcmSDK.LIZIZ;
                        PageFinder pageFinderVia = PageFinder.via((Fragment) mallHomeFragmentUI);
                        BcmParams bcmParams = new BcmParams();
                        bcmParams.put("delivery_unique_id", "");
                        bcmSDK.getClass();
                        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.MallCategoryTabFragment", "bottomTabChange", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    Result.m1866constructorimpl(ResultKt.createFailure(e));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(boolean z, boolean z2) {
        if (z) {
            ((MCTFMiddleware) LIZLLL()).LJ = System.currentTimeMillis();
            ((InterfaceC415770GBw) this.n.getValue()).start();
        } else {
            ((MallRecommendInfoHelper) ((MCTFMiddleware) LIZLLL()).LJJIFFI.getValue()).LIZLLL = false;
            M mLIZLLL = LIZLLL();
            System.currentTimeMillis();
            mLIZLLL.getClass();
            ((InterfaceC415770GBw) this.n.getValue()).pause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC583500Mnp
    public final Map<String, Object> k0(Map<String, ? extends Object> params, boolean z) {
        Fragment fragmentL;
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Object> mapLIZJ = null;
        try {
            C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
            if (c0n6bLIZJ == null || (fragmentL = c0n6bLIZJ.L()) == null) {
                return null;
            }
            C0NFK.LIZ.getClass();
            Map<String, Object> mapLIZJ2 = C0NFK.LIZJ(fragmentL, params, z);
            if (mapLIZJ2.isEmpty()) {
                Fragment fragmentLJLLL = c0n6bLIZJ.LJLLL(CategoryTabId.HOME.getId());
                if (fragmentLJLLL == null) {
                    return null;
                }
                mapLIZJ = C0NFK.LIZJ(fragmentLJLLL, params, z);
                return mapLIZJ;
            }
            return mapLIZJ2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.cat1.com3.mc", "gselpagbtmi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return mapLIZJ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0515  */
    /* JADX WARN: Type inference failed for: r0v176, types: [T, java.lang.Float] */
    /* JADX WARN: Type inference failed for: r0v212, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r16, android.os.Bundle r17, X.C039G r18) {
        /*
            Method dump skipped, instructions count: 1462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFPageComponent.LJ(int, android.os.Bundle, X.039G):void");
    }
}
