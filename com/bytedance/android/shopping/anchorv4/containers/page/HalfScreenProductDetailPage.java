package com.bytedance.android.shopping.anchorv4.containers.page;

import X.C0B0T;
import X.C319600CXz;
import X.C326810Ckm;
import X.C327960Cmd;
import X.C331740Csj;
import X.C331790Cso;
import X.C331800Csp;
import X.C333920CwF;
import X.C335980CzZ;
import X.C337620D5h;
import X.C338010D6u;
import X.InterfaceC325790Cj8;
import X.InterfaceC325800Cj9;
import X.InterfaceC327630Cm6;
import X.InterfaceC328160Cmx;
import X.InterfaceC328170Cmy;
import X.InterfaceC328310CnC;
import X.InterfaceC328330CnE;
import X.InterfaceC329780CpZ;
import X.InterfaceC331830Css;
import X.InterfaceC331900Csz;
import X.InterfaceC333710Cvu;
import X.InterfaceC334100CwX;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;
import com.bytedance.android.shopping.api.event.ProductDetailHalfPageCloseEvent;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class HalfScreenProductDetailPage extends BaseProductDetailPage implements InterfaceC334100CwX {
    public final DialogFragment s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7045t;
    public final C331790Cso u;

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C331800Csp LJIILL() {
        return (C331800Csp) this.f7045t.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void LJIIL() {
        HeadGaussRecyclerView headGaussRecyclerView;
        LJIIZILJ();
        C331740Csj c331740Csj = this.k;
        if (c331740Csj != null && (headGaussRecyclerView = c331740Csj.LJ) != null) {
            this.h.LJFF(headGaussRecyclerView);
        }
    }

    public final void LJIIZILJ() {
        HeadGaussRecyclerView headGaussRecyclerView;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(LJIILL().LIZ, 0.0f), 1.0f);
        C331740Csj c331740Csj = this.k;
        if (c331740Csj != null && (headGaussRecyclerView = c331740Csj.LJ) != null) {
            headGaussRecyclerView.setAlpha(fCoerceAtMost);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMLJIIIIZZ);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", "slide"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail", true, "", false, null);
        }
        LJIIIIZZ().pl1().LJII = true;
        HalfPageFloatContainerManager.INSTANCE.removeContainerListener(this.u);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    @Override // X.InterfaceC334100CwX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r3 = this;
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.LJIIIIZZ()
            com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta r0 = r0.bl1()
            r1 = 0
            if (r0 == 0) goto Lf
            java.lang.String r1 = r0.getLastEcomSceneId()
        Lf:
            boolean r0 = X.C335980CzZ.LIZ
            r2 = 1
            if (r1 == 0) goto L47
            int r0 = r1.length()
            if (r0 == 0) goto L47
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getIESEC_PDP_HALF_PANEL_SCENE_CONFIG()
            java.lang.Object r1 = r0.get(r1)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L47
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L47
            java.lang.String r0 = "forbid_close_full_pdp_by_one_step"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L36:
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.LJIIIIZZ()
            com.bytedance.android.shopping.anchorv4.dto.Control r0 = r0.v
            if (r0 == 0) goto L49
            boolean r0 = r0.getShouldOptimizeHalfContainerCloseInteraction()
            if (r0 == 0) goto L49
            if (r1 != 0) goto L49
            return r2
        L47:
            r1 = 0
            goto L36
        L49:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage.LIZIZ():boolean");
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getSearchSuggest();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTopBannerVO();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getHalfStrandVO();
            }
        }, null, new Function4<IdentitySubscriber, C327960Cmd, TopBannerVO, HalfStrandVO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$4
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, C327960Cmd c327960Cmd, TopBannerVO topBannerVO, HalfStrandVO halfStrandVO) {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                C327960Cmd c327960Cmd2 = c327960Cmd;
                TopBannerVO topBannerVO2 = topBannerVO;
                HalfStrandVO halfStrandVO2 = halfStrandVO;
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                if (topBannerVO2 != null) {
                    InterfaceC328160Cmx interfaceC328160CmxLIZLLL = this.this$0.r.LIZLLL();
                    if (interfaceC328160CmxLIZLLL != null) {
                        interfaceC328160CmxLIZLLL.LJJIZ(c327960Cmd2, topBannerVO2);
                    }
                } else {
                    InterfaceC328170Cmy interfaceC328170CmyLIZJ = this.this$0.r.LIZJ();
                    if (interfaceC328170CmyLIZJ != null) {
                        interfaceC328170CmyLIZJ.LJJIL(halfStrandVO2);
                    }
                    if (c327960Cmd2 != null) {
                        InterfaceC328170Cmy interfaceC328170CmyLIZJ2 = this.this$0.r.LIZJ();
                        boolean z = false;
                        if (interfaceC328170CmyLIZJ2 != null && interfaceC328170CmyLIZJ2.LJJJJLI()) {
                            z = true;
                        }
                        InterfaceC328160Cmx interfaceC328160CmxLIZLLL2 = this.this$0.r.LIZLLL();
                        if (interfaceC328160CmxLIZLLL2 != null) {
                            interfaceC328160CmxLIZLLL2.LJJJJ(c327960Cmd2, z);
                        }
                        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.this$0.r.LJFF();
                        if (interfaceC327630Cm6LJFF != null) {
                            interfaceC327630Cm6LJFF.LJJJJI(c327960Cmd2);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 8, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getComponentVOS();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getLastPageState();
            }
        }, null, new ALambdaS995S0100000_7(this, 10), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage$subscribeViewModelAsync$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getTitleSingleLineData();
            }
        }, null, new ALambdaS944S0100000_7(this, 90), 2, null);
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void onCreate() throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        LiveData<Boolean> liveDataLJJJLIIL;
        boolean zBooleanValue;
        super.onCreate();
        int iQl1 = LJIIIIZZ().ql1();
        if (iQl1 > 0) {
            LJIIIIZZ().pl1().LJIIJ = iQl1;
        }
        HalfPageFloatContainerManager.INSTANCE.requireToShow(this.u);
        LJIIIIZZ().V0 = new ALambdaS838S0100000_7(this, 335);
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LJJIFFI();
        }
        InterfaceC328170Cmy interfaceC328170CmyLIZJ = this.r.LIZJ();
        if (interfaceC328170CmyLIZJ != null) {
            interfaceC328170CmyLIZJ.LIZJ(LJIILL());
        }
        InterfaceC328160Cmx interfaceC328160CmxLIZLLL = this.r.LIZLLL();
        if (interfaceC328160CmxLIZLLL != null) {
            interfaceC328160CmxLIZLLL.LIZJ(LJIILL());
        }
        InterfaceC328330CnE interfaceC328330CnELJ = this.r.LJ();
        if (interfaceC328330CnELJ != null) {
            interfaceC328330CnELJ.LIZJ(LJIILL());
        }
        EventBusWrapper.register(this);
        InterfaceC331830Css interfaceC331830CssLJI = this.r.LJI();
        if (interfaceC331830CssLJI != null && (liveDataLJJJLIIL = interfaceC331830CssLJI.LJJJLIIL()) != null) {
            InterfaceC333710Cvu interfaceC333710Cvu = this.h;
            Boolean value = liveDataLJJJLIIL.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = true;
            }
            interfaceC333710Cvu.LJIIIZ(!zBooleanValue);
            liveDataLJJJLIIL.observe(this.c, new C338010D6u(new ALambdaS891S0100000_7(this, 134)));
        }
        View view = this.s.getView();
        if (view != null) {
            if (ViewCompat.isLaidOut(view) && !view.isLayoutRequested()) {
                LJIJ(view.getHeight());
            } else {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Csq
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view2.removeOnLayoutChangeListener(this);
                        this.a.LJIJ(view2.getHeight());
                    }
                });
            }
        }
        boolean z = C335980CzZ.LIZ;
        if (C335980CzZ.LIZ) {
            LJIIIIZZ().rm1(new C319600CXz(true, null));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProductDetailHalfPageCloseEvent(ProductDetailHalfPageCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        closeAnchorV4(false, false);
    }

    public final void LJIILLIIL(float f) {
        ViewGroup viewGroup;
        if (f > 0.0f) {
            f = 0.0f;
        }
        if (LJIILL().LIZIZ != f) {
            LJIILL().LIZIZ = f;
            C331740Csj c331740Csj = this.k;
            if (c331740Csj != null && (viewGroup = c331740Csj.LIZIZ) != null) {
                viewGroup.setTranslationY((-LJIILL().LIZLLL) * LJIILL().LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC334100CwX
    public final void LJII(float f) {
        LJIILL().LIZ = f;
        LJIILLIIL(f);
        Iterator<InterfaceC328310CnC> it = LJIIIIZZ().q.iterator();
        while (it.hasNext()) {
            it.next().onOffset(f);
        }
        InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = this.r.LIZIZ();
        if (interfaceC325800Cj9LIZIZ != null) {
            interfaceC325800Cj9LIZIZ.LJJIJIIJIL(f);
        }
        InterfaceC328170Cmy interfaceC328170CmyLIZJ = this.r.LIZJ();
        if (interfaceC328170CmyLIZJ != null) {
            interfaceC328170CmyLIZJ.LJ(f);
        }
        InterfaceC328160Cmx interfaceC328160CmxLIZLLL = this.r.LIZLLL();
        if (interfaceC328160CmxLIZLLL != null) {
            interfaceC328160CmxLIZLLL.LJ(f);
        }
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LIZIZ(f);
        }
        InterfaceC329780CpZ interfaceC329780CpZ = (InterfaceC329780CpZ) this.r.LIZ.LJI.LIZ(InterfaceC329780CpZ.class);
        if (interfaceC329780CpZ != null) {
            interfaceC329780CpZ.LIZIZ(f);
        }
        InterfaceC328330CnE interfaceC328330CnELJ = this.r.LJ();
        if (interfaceC328330CnELJ != null) {
            interfaceC328330CnELJ.LIZIZ(f);
        }
        LJIIZILJ();
    }

    public final void LJIJ(int i) {
        int statusBarHeight = i - StatusBarUtils.getStatusBarHeight(this.b);
        LJIILLIIL(0.0f);
        LJIILL().LIZLLL = LJIIIIZZ().pl1().LJIIJ;
        LJIILL().LIZJ = statusBarHeight - LJIILL().LIZLLL;
        InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = this.r.LIZIZ();
        if (interfaceC325800Cj9LIZIZ != null) {
            interfaceC325800Cj9LIZIZ.LJJIIJ(statusBarHeight);
        }
        InterfaceC331830Css interfaceC331830CssLJI = this.r.LJI();
        if (interfaceC331830CssLJI != null) {
            interfaceC331830CssLJI.LJIILIIL(LJIILL().LIZLLL, false);
        }
        InterfaceC331900Csz interfaceC331900Csz = (InterfaceC331900Csz) this.r.LIZ.LJI.LIZ(InterfaceC331900Csz.class);
        if (interfaceC331900Csz != null) {
            interfaceC331900Csz.LJJJJL();
        }
    }

    @Override // X.InterfaceC334100CwX
    public final void LIZ(boolean z) {
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        InterfaceC328160Cmx interfaceC328160CmxLIZLLL;
        toggleStatusFont(z);
        InterfaceC325790Cj8 interfaceC325790Cj8 = (InterfaceC325790Cj8) this.r.LIZ.LJI.LIZ(InterfaceC325790Cj8.class);
        if (interfaceC325790Cj8 != null) {
            interfaceC325790Cj8.LJJIJ(this.s, z);
        }
        LJIIIIZZ().lm1(z);
        if (z) {
            GlobalActionHandler globalActionHandler = LJIIIIZZ().H2;
            if (globalActionHandler != null) {
                globalActionHandler.LJFF();
            }
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMLJIIIIZZ);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "a1.b8094.c0.d0"));
                anchorV4TrackerImplLIZIZ.LIZ("draw_product_detail_page", false, "", true, PageFinder.via((Fragment) this.s));
            }
            if (LIZIZ() && (interfaceC328160CmxLIZLLL = this.r.LIZLLL()) != null) {
                interfaceC328160CmxLIZLLL.LIZ();
            }
        }
        CommonMeta commonMetaBl1 = LJIIIIZZ().bl1();
        if (commonMetaBl1 != null && (entranceInfo = commonMetaBl1.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            String strOptString = jSONObjectLJIJI.optString("creative_id");
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            Intrinsics.checkNotNull(strOptString);
            String strOptString2 = jSONObjectLJIJI.optString("log_extra");
            adLogUtils.getClass();
            AdLogUtils.LJ(strOptString, strOptString2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Cso] */
    public HalfScreenProductDetailPage(DialogFragment fragment, FragmentActivity context, C0B0T lifecycleOwner, ViewModelStore viewModelStore, String viewModelKey, AnchorV4Param anchorV4Param, Bundle bundle, C333920CwF containerAbility) {
        super(context, lifecycleOwner, viewModelStore, viewModelKey, anchorV4Param, bundle, containerAbility);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        this.s = fragment;
        this.f7045t = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(303));
        this.u = new IHalfPageFloatContainerListener() { // from class: X.0Cso
            @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
            public final void showResult(boolean z) {
                FrameLayout frameLayout;
                FrameLayout frameLayout2;
                FrameLayout frameLayout3;
                FrameLayout frameLayout4;
                if (z) {
                    C331740Csj c331740Csj = this.LIZ.k;
                    if (c331740Csj != null && (frameLayout4 = c331740Csj.LJFF) != null) {
                        frameLayout4.setVisibility(0);
                    }
                    C331740Csj c331740Csj2 = this.LIZ.k;
                    if (c331740Csj2 != null && (frameLayout3 = c331740Csj2.LIZLLL) != null) {
                        frameLayout3.setVisibility(0);
                        return;
                    }
                    return;
                }
                C331740Csj c331740Csj3 = this.LIZ.k;
                if (c331740Csj3 != null && (frameLayout2 = c331740Csj3.LJFF) != null) {
                    frameLayout2.setVisibility(8);
                }
                C331740Csj c331740Csj4 = this.LIZ.k;
                if (c331740Csj4 == null || (frameLayout = c331740Csj4.LIZLLL) == null) {
                    return;
                }
                frameLayout.setVisibility(8);
            }
        };
    }
}
