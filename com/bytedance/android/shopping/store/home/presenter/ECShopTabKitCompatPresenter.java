package com.bytedance.android.shopping.store.home.presenter;

import X.C0BG7;
import X.C0CVO;
import X.C0NRZ;
import X.C598070NRa;
import X.C598120NRf;
import X.C598350NSc;
import X.C601480Nbj;
import X.C601500Nbl;
import X.C603250Nea;
import X.C603390Neo;
import X.InterfaceC603750NfO;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.hybrid.events.ECOpenShopEvent;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.view.ShopBottomTabItemView;
import com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import defpackage.v2;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopTabKitCompatPresenter extends ECShopBasePresenter implements ITabKitComponentFactory, C0BG7 {
    public final InterfaceC603750NfO r;
    public final Map<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    public final C603250Nea f7233t;
    public final C598350NSc u;
    public final HashSet<Integer> v;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.shop.float_layer_js_event", this.u);
    }

    @Override // X.C0BG7
    public final void LLLLLILLIL(ECTabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
    }

    @Override // com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory
    public final C601500Nbl createTopTabItemView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C601500Nbl(context) { // from class: X.0Nbb
            @Override // X.C601500Nbl, X.AbstractC601490Nbk, X.C601510Nbm
            public final void LIZ(boolean z, boolean z2) {
            }

            @Override // X.C601500Nbl, X.AbstractC601490Nbk
            public int getResourceId() {
                return super.getResourceId();
            }

            @Override // X.C601500Nbl, X.AbstractC601490Nbk, X.C601510Nbm, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopTabKitCompatPresenter$createTopTabItemView$1", "com_bytedance_android_shopping_store_home_presenter_ECShopTabKitCompatPresenter$createTopTabItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                ViewGroup.LayoutParams layoutParams = getTitleTV().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, C357840Dtj.LIZIZ(5));
                ViewGroup.LayoutParams layoutParams2 = getIconView().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, 0, 0, C357840Dtj.LIZIZ(5));
                getTitleTV().setTextSize(17.0f);
                setPadding(C357840Dtj.LIZIZ(10), 0, C357840Dtj.LIZIZ(10), 0);
                getIconView().setAdjustMode(33);
                ViewGroup.LayoutParams layoutParams3 = getIconView().getLayoutParams();
                layoutParams3.width = -2;
                layoutParams3.height = -2;
            }
        };
    }

    @Override // X.C0BG7
    public final void LJJLJ(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        TimonTransmit.android_view_View_post(getView(), new ECShopTabKitCompatPresenter$reportTabShowEvent$1(this, tab));
    }

    @Override // X.C0BG7
    public final void LJLLL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        d0().H2 = true;
        M0(new C598070NRa(tab, "click"));
    }

    @Override // X.C0BG7
    public final void LLLZIL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        TimonTransmit.android_view_View_post(getView(), new ECShopTabKitCompatPresenter$reportTabShowEvent$1(this, tab));
    }

    @Override // com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory
    public final C601480Nbj createBottomTabItemView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ShopBottomTabItemView(context, d0().f.getLifecycleMonitorId(), new ALambdaS845S0100000_14(this, 402), new ALambdaS845S0100000_14(this, 403));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0NSc] */
    public ECShopTabKitCompatPresenter(InterfaceC603750NfO interfaceC603750NfO) {
        Fragment fragment;
        if (interfaceC603750NfO instanceof Fragment) {
            fragment = (Fragment) interfaceC603750NfO;
        } else {
            fragment = null;
        }
        super(fragment);
        this.r = interfaceC603750NfO;
        this.s = MapsKt__MapsKt.mapOf(TuplesKt.to("0", "old_manual"), TuplesKt.to(ProfileManager.VERSION, "auto"), TuplesKt.to("2", "new_manual"));
        this.f7233t = interfaceC603750NfO != 0 ? interfaceC603750NfO.uH() : null;
        this.u = new IECJsEventSubscriber() { // from class: X.0NSc
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("shopId");
                int iOptInt = params.optInt("tabId");
                String strOptString2 = params.optString("product_tab_pass_through_api");
                String strOptString3 = params.optString("product_tab_params");
                if (!StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                    strOptString3 = null;
                }
                String strOptString4 = params.optString("toast_msg");
                String strOptString5 = params.optString("extra_data");
                String strOptString6 = params.optString(Scene.SCENE_SERVICE);
                if (!Intrinsics.areEqual(strOptString, this.LIZ.d0().f.getShopId())) {
                    return;
                }
                this.LIZ.handleOpenShopEvent(new ECOpenShopEvent(iOptInt, strOptString3, strOptString2, true, strOptString4, strOptString6));
                if (Intrinsics.areEqual(strOptString6, "tool_dialog")) {
                    this.LIZ.d0().P3.LIZ(Boolean.TRUE);
                    this.LIZ.d0().V3.setValue(strOptString5);
                }
            }
        };
        this.v = new HashSet<>();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<C598070NRa> mutableLiveData;
        d0().u.LIZIZ(i0(), new AObjectS152S0100000_14(this, 56), false);
        C603250Nea c603250Nea = this.f7233t;
        if (c603250Nea != null && (mutableLiveData = c603250Nea.l) != null) {
            mutableLiveData.observe(i0(), new AObjectS152S0100000_14(this, 57));
        }
        d0().p.LIZIZ(i0(), new AObjectS152S0100000_14(this, 58), false);
        if (d0().i) {
            d0().k4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 59), false);
        }
        C603250Nea c603250Nea2 = this.f7233t;
        if (c603250Nea2 != null) {
            c603250Nea2.G = this;
        }
        C603250Nea c603250Nea3 = this.f7233t;
        if (c603250Nea3 != null) {
            c603250Nea3.Yk1(this);
        }
        EventBusWrapper.register(this);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.shop.float_layer_js_event", this.u);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M0(X.C598070NRa r11) {
        /*
            r10 = this;
            X.0Neo r2 = r11.LIZ
            X.0Nea r0 = r10.f7233t
            if (r0 == 0) goto L99
            X.0Neo r9 = r0.f1875m
            if (r9 == 0) goto Le
            X.0Neo r1 = r9.LJIILLIIL
            if (r1 != 0) goto Lf
        Le:
            r1 = r9
        Lf:
            X.0Neo r0 = r2.LJIILLIIL
            if (r0 != 0) goto L96
            r5 = r2
        L14:
            java.lang.String r7 = "default"
            java.lang.String r4 = "click_type"
            r8 = 0
            r6 = 1
            if (r9 != 0) goto L52
            if (r0 == 0) goto L42
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r10.d0()
            boolean r0 = r0.Dl1()
            if (r0 == 0) goto L2e
            boolean r0 = r10.D0()
            if (r0 != 0) goto L42
        L2e:
            X.0Neo r3 = r2.LJIILLIIL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r7)
            r1[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r10.Q0(r3, r0)
        L42:
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r7)
            r1[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r10.Q0(r2, r0)
        L51:
            return
        L52:
            java.lang.String r0 = r11.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L77
            r3 = r7
        L5b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r0 == 0) goto L7a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
            if (r0 != 0) goto L7a
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
            r1[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r10.Q0(r2, r0)
            return
        L77:
            java.lang.String r3 = "click"
            goto L5b
        L7a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r0 != 0) goto L51
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 == 0) goto L9c
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
            r1[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r10.Q0(r2, r0)
            return
        L96:
            r5 = r0
            goto L14
        L99:
            r9 = 0
            goto Le
        L9c:
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r7)
            r1[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r10.Q0(r2, r0)
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
            r1[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r10.Q0(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopTabKitCompatPresenter.M0(X.0NRa):void");
    }

    @Subscribe
    public final void handleOpenShopEvent(ECOpenShopEvent event) {
        C603250Nea c603250NeaUH;
        C603390Neo c603390NeoIl1;
        Integer numLJIILIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC603750NfO interfaceC603750NfO = this.r;
        if (interfaceC603750NfO != null && (c603250NeaUH = interfaceC603750NfO.uH()) != null && (c603390NeoIl1 = c603250NeaUH.il1(Integer.valueOf(event.getTab()))) != null) {
            ECStoreViewModel eCStoreViewModelD0 = d0();
            if (c603390NeoIl1.LJI() && (c603390NeoIl1 = c603390NeoIl1.LIZLLL()) == null) {
                numLJIILIIL = null;
            } else {
                numLJIILIIL = c603390NeoIl1.LJIILIIL();
            }
            C598120NRf c598120NRfVl1 = eCStoreViewModelD0.vl1(numLJIILIIL);
            if (c598120NRfVl1 == null) {
                return;
            }
            if (d0().f.isPreview() && !c598120NRfVl1.LJFF) {
                ECToast.INSTANCE.showToast(getQContext().context(), ResUtilKt.format(R.string.__res_0x7f118340, CollectionsKt__CollectionsJVMKt.listOf(c598120NRfVl1.LJ)), null);
                return;
            }
            d0().H0 = event.getProductTabParams();
            d0().f.setProductTabPassThroughApi(event.getProductTabPassThroughApi());
            d0().L0 = event.getScene();
            C598120NRf c598120NRf = d0().W;
            if (c598120NRf != null && c598120NRf.LIZLLL == c598120NRfVl1.LIZLLL) {
                EventBusWrapper.post(new C0CVO(Integer.valueOf(c598120NRfVl1.LIZLLL), event.getProductTabParams(), event.getProductTabPassThroughApi()));
            }
            this.r.g5().LJLJL(c598120NRfVl1.LIZLLL);
            String toastMsg = event.getToastMsg();
            if (StringUtilKt.isNotNullOrEmpty(toastMsg) && toastMsg != null) {
                ECToast.INSTANCE.showToast(getQContext().context(), toastMsg, null);
            }
        }
    }

    public final void Q0(C603390Neo c603390Neo, Map map) {
        C598120NRf c598120NRfVl1 = d0().vl1(c603390Neo.LJIILIIL());
        if (c598120NRfVl1 == null) {
            return;
        }
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS84S1300000_14 aLambdaS84S1300000_14 = new ALambdaS84S1300000_14(this, (ECShopTabKitCompatPresenter) "commodity_source_tab_click", (String) c598120NRfVl1, (C598120NRf) map, (Map<String, String>) 10);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS84S1300000_14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x033f  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.fragment.app.Fragment, com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabFragment] */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.fragment.app.Fragment, com.bytedance.android.shopping.store.moments.ECStoreMixFragment] */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.fragment.app.Fragment, com.bytedance.android.shopping.store.product.ECShopHybridTabFragment] */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.fragment.app.Fragment, com.bytedance.android.shopping.store.product.ECStoreProductTabFragment] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.android.shopping.store.tabkit.TabKitTabFragment] */
    /* JADX WARN: Type inference failed for: r5v9, types: [X.0NNa, androidx.fragment.app.Fragment] */
    @Override // com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.store.tabkit.TabKitTabFragment createTab(X.C603390Neo r35, boolean r36, com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig r37) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopTabKitCompatPresenter.createTab(X.0Neo, boolean, com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig):com.bytedance.android.shopping.store.tabkit.TabKitTabFragment");
    }
}
