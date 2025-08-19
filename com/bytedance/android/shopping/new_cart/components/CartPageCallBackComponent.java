package com.bytedance.android.shopping.new_cart.components;

import X.AbstractC360950Dyk;
import X.C0E6Y;
import X.C1658306Uo;
import X.C337620D5h;
import X.C358600Dux;
import X.C358740DvB;
import X.C359780Dwr;
import X.C359900Dx3;
import X.C359990DxC;
import X.C360010DxE;
import X.C360020DxF;
import X.C360110DxO;
import X.C360120DxP;
import X.C360220DxZ;
import X.C360400Dxr;
import X.C360930Dyi;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadingComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.dto.CartMarketingResourceSchemaResponse;
import com.bytedance.android.shopping.new_cart.monitor.ECCartMonitorReporter;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.repo.CartRepository;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.CartGULView;
import com.bytedance.android.shopping.new_cart.widgets.ECCartErrorView;
import com.bytedance.android.shopping.new_cart.widgets.ECCartLoadingView;
import com.bytedance.android.shopping.new_cart.widgets.LoadMoreFooterView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CartPageCallBackComponent extends AbstractC360950Dyk {
    public final C360930Dyi LIZIZ;
    public final String LIZJ;
    public final CartParams LIZLLL;
    public final FrameLayout LJ;
    public final AtomicBoolean LJFF;
    public final AtomicBoolean LJI;
    public final CartViewModel LJII;
    public final boolean LJIIIIZZ;
    public final AtomicLong LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public C360020DxF LJIILIIL;
    public RecyclerView LJIILJJIL;
    public final long LJIILL;
    public final Function0<Unit> LJIILLIIL;
    public final Function0<Unit> LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;

    public final CartBodyComponent LJIILIIL() {
        return (CartBodyComponent) this.LJIJJLI.getValue();
    }

    public final C360110DxO LJIILJJIL() {
        return (C360110DxO) this.LJJI.getValue();
    }

    public final CartLoadingComponent LJIILL() {
        return (CartLoadingComponent) this.LJIJJ.getValue();
    }

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        this.LJII.d.observe(LJ(), new C1658306Uo(new ALambdaS891S0100000_7(this, 415)));
        this.LJII.f.observe(LJ(), new C1658306Uo(new ALambdaS891S0100000_7(this, 416)));
    }

    public final void LJIIL() {
        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponent = (CartSliceCustomWidgetAdapterComponent) this.LJIJ.getValue();
        if (cartSliceCustomWidgetAdapterComponent != null && cartSliceCustomWidgetAdapterComponent.LJ) {
            C358740DvB c358740DvB = this.LJII.a;
            if (c358740DvB != null) {
                c358740DvB.LIZ(Boolean.FALSE);
            }
            CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponent2 = (CartSliceCustomWidgetAdapterComponent) this.LJIJ.getValue();
            if (cartSliceCustomWidgetAdapterComponent2 != null) {
                cartSliceCustomWidgetAdapterComponent2.LJ = false;
            }
            this.LIZIZ.LIZIZ.LIZ.invoke().LJIJJLI(null, Strategy.Adjust.INSTANCE, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r6 = this;
            X.0Dyi r0 = r6.LIZIZ
            X.0Dwr r1 = r0.LIZIZ
            X.0DxP r0 = r1.LJI
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto Lb2
            java.util.Map r1 = r1.LIZ()
            r5 = 0
            if (r1 == 0) goto L3c
            java.lang.String r0 = "is_anchor_optimize"
            java.lang.Object r1 = r1.get(r0)
        L17:
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L3a
            java.lang.Boolean r1 = (java.lang.Boolean) r1
        L1d:
            r3 = 0
            if (r1 == 0) goto L38
            boolean r2 = r1.booleanValue()
        L24:
            com.bytedance.android.shopping.new_cart.params.CartParams r0 = r6.LIZLLL
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.getAnchorCartId()
            if (r0 == 0) goto La9
            boolean r1 = X.C337620D5h.LIZJ(r0)
            r0 = 1
            if (r1 != r0) goto La9
            if (r2 == 0) goto L3e
            return
        L38:
            r2 = 0
            goto L24
        L3a:
            r1 = r5
            goto L1d
        L3c:
            r1 = r5
            goto L17
        L3e:
            X.0Dyi r0 = r6.LIZIZ
            X.0Dwr r0 = r0.LIZIZ
            kotlin.jvm.functions.Function0<com.bytedance.android.ec.yata.YaTaInstance> r0 = r0.LIZ
            java.lang.Object r1 = r0.invoke()
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r1 = (com.bytedance.android.ec.yata.common.biz.IYaTaInstance) r1
            java.lang.String r0 = "body"
            java.util.List r0 = r1.LJIILLIIL(r0)
            if (r0 == 0) goto Lb2
            java.util.Iterator r4 = r0.iterator()
        L56:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r4.next()
            X.0E6Y r0 = (X.C0E6Y) r0
            X.0E6m r0 = r0.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r2 = r0.getNodeData()
            if (r2 == 0) goto L9a
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = "basic_info"
            java.lang.Object r1 = r2.LJIIIZ(r0, r1)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 != 0) goto L7d
            r1 = r5
        L7d:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L9a
            java.lang.String r0 = "cart_id"
            java.lang.Object r0 = r1.get(r0)
        L87:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.bytedance.android.shopping.new_cart.params.CartParams r0 = r6.LIZLLL
            java.lang.String r0 = r0.getAnchorCartId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
            int r3 = r3 + 1
            goto L56
        L9a:
            r0 = r5
            goto L87
        L9c:
            r3 = -1
        L9d:
            com.bytedance.android.shopping.new_cart.components.CartBodyComponent r1 = r6.LJIILIIL()
            if (r1 == 0) goto Lb2
            com.bytedance.android.shopping.new_cart.eventcenter.event.ScrollMode r0 = com.bytedance.android.shopping.new_cart.eventcenter.event.ScrollMode.CENTER
            r1.LJIILLIIL(r3, r0)
            return
        La9:
            com.bytedance.android.shopping.new_cart.components.CartBodyComponent r0 = r6.LJIILIIL()
            if (r0 == 0) goto Lb2
            r0.LJIIZILJ()
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent.LJIIZILJ():void");
    }

    public final void LJIJI(boolean z) {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL2;
        final CartBodyComponent cartBodyComponentLJIIL;
        if (this.LIZIZ.LIZIZ.LJI.LIZ) {
            return;
        }
        final CartLoadMoreComponent cartLoadMoreComponent = (CartLoadMoreComponent) this.LJIL.getValue();
        if (cartLoadMoreComponent != null) {
            CartBodyComponent cartBodyComponentLJIIL2 = cartLoadMoreComponent.LJIIL();
            if (cartBodyComponentLJIIL2 != null) {
                cartLinkedScrollViewV2LJIILJJIL2 = cartBodyComponentLJIIL2.LJIILJJIL();
            } else {
                cartLinkedScrollViewV2LJIILJJIL2 = null;
            }
            if (!z) {
                if (cartLoadMoreComponent.LJIIIZ && cartLinkedScrollViewV2LJIILJJIL2 != null) {
                    cartLinkedScrollViewV2LJIILJJIL2.p.scrollBy(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(cartLinkedScrollViewV2LJIILJJIL2));
                    cartLinkedScrollViewV2LJIILJJIL2.scrollTo(0, 0);
                }
                if (cartLoadMoreComponent.LIZJ) {
                    cartLoadMoreComponent.LIZLLL.el1(true);
                    cartLoadMoreComponent.LIZJ = false;
                }
                Boolean boolLIZ = C359900Dx3.LIZ(cartLoadMoreComponent.LIZIZ.LIZIZ.LIZ.invoke(), Boolean.FALSE);
                if (boolLIZ != null) {
                    cartLoadMoreComponent.LIZLLL.el1(boolLIZ.booleanValue());
                }
                if (cartLoadMoreComponent.LJI && (cartBodyComponentLJIIL = cartLoadMoreComponent.LJIIL()) != null) {
                    CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL3 = cartBodyComponentLJIIL.LJIILJJIL();
                    cartLinkedScrollViewV2LJIILJJIL3.getClass();
                    TimonTransmit.android_view_View_post(cartLinkedScrollViewV2LJIILJJIL3, new Runnable() { // from class: com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent$autoLoadMoreIfNeed$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LoadMoreFooterView loadMoreFooterViewLJIILIIL;
                            boolean globalVisibleRect;
                            LoadMoreFooterView loadMoreFooterViewLJIILIIL2;
                            LoadMoreFooterView loadMoreFooterViewLJIILIIL3 = cartBodyComponentLJIIL.LJIILIIL();
                            if ((loadMoreFooterViewLJIILIIL3 == null || loadMoreFooterViewLJIILIIL3.getHeight() != 0) && (loadMoreFooterViewLJIILIIL = cartBodyComponentLJIIL.LJIILIIL()) != null && loadMoreFooterViewLJIILIIL.getVisibility() == 0) {
                                Rect rect = new Rect();
                                LoadMoreFooterView loadMoreFooterViewLJIILIIL4 = cartBodyComponentLJIIL.LJIILIIL();
                                if (loadMoreFooterViewLJIILIIL4 != null) {
                                    globalVisibleRect = loadMoreFooterViewLJIILIIL4.getGlobalVisibleRect(rect);
                                    Lazy lazy = CartCommonLog.LIZ;
                                    CartCommonLog.LIZ("VisibilityCheck", new ALambdaS832S0100000_1(rect, 31));
                                } else {
                                    globalVisibleRect = false;
                                }
                                if (cartLoadMoreComponent.LJFF && globalVisibleRect && (loadMoreFooterViewLJIILIIL2 = cartBodyComponentLJIIL.LJIILIIL()) != null) {
                                    cartLoadMoreComponent.LJIILIIL(cartBodyComponentLJIIL.LJIILJJIL(), false, loadMoreFooterViewLJIILIIL2);
                                }
                            }
                        }
                    });
                }
            }
        }
        CartBodyComponent cartBodyComponentLJIILIIL = LJIILIIL();
        if (cartBodyComponentLJIILIIL != null && (cartLinkedScrollViewV2 = cartBodyComponentLJIILIIL.LIZJ) != null) {
            cartLinkedScrollViewV2.LIZLLL();
        }
        CartBodyComponent cartBodyComponentLJIILIIL2 = LJIILIIL();
        if (cartBodyComponentLJIILIIL2 != null && (cartLinkedScrollViewV2LJIILJJIL = cartBodyComponentLJIILIIL2.LJIILJJIL()) != null) {
            TimonTransmit.android_view_View_post(cartLinkedScrollViewV2LJIILJJIL, new Runnable() { // from class: X.0DxH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL4;
                    CartBodyComponent cartBodyComponentLJIILIIL3 = this.a.LJIILIIL();
                    if (cartBodyComponentLJIILIIL3 != null && (cartLinkedScrollViewV2LJIILJJIL4 = cartBodyComponentLJIILIIL3.LJIILJJIL()) != null) {
                        TimonTransmit.android_view_View_post(cartLinkedScrollViewV2LJIILJJIL4, new RunnableC360060DxJ(cartLinkedScrollViewV2LJIILJJIL4));
                    }
                }
            });
        }
        if (z) {
            return;
        }
        LJIJJ("yata_upscreen", null);
    }

    public final void LJIJJ(final String callScene, final C358600Dux c358600Dux) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJFF(new Runnable() { // from class: X.0Duw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String strLJIJ;
                C0E6Y c0e6y;
                CartLoadingComponent cartLoadingComponentLJIILL = this.a.LJIILL();
                if (cartLoadingComponentLJIILL != null) {
                    String scene = callScene;
                    C358600Dux c358600Dux2 = c358600Dux;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    cartLoadingComponentLJIILL.LJIIIZ = false;
                    final ECCartLoadingView eCCartLoadingView = cartLoadingComponentLJIILL.LIZJ;
                    if (eCCartLoadingView != null) {
                        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                        C360400Dxr.LJFF(new Runnable() { // from class: X.0Duv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                eCCartLoadingView.getBallAnimationView().stopAnimate();
                                ExtensionsKt.gone(eCCartLoadingView.getBallAnimationView());
                                eCCartLoadingView.getSloganAnimationView().stopAnimate();
                                ExtensionsKt.gone(eCCartLoadingView.getSloganAnimationView());
                                eCCartLoadingView.setVisibility(8);
                            }
                        });
                    }
                    for (View view : (List) cartLoadingComponentLJIILL.LJI.getValue()) {
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }
                    for (View view2 : (List) cartLoadingComponentLJIILL.LJII.getValue()) {
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                    if (cartLoadingComponentLJIILL.LJIIJ.get() != -1) {
                        Pair[] pairArr = new Pair[7];
                        pairArr[0] = TuplesKt.to("state", "stop");
                        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
                        String str2 = null;
                        if (c358600Dux2 != null) {
                            str = c358600Dux2.LIZIZ;
                        } else {
                            str = null;
                        }
                        pairArr[2] = TuplesKt.to("trigger", str);
                        if (c358600Dux2 != null && (c0e6y = c358600Dux2.LIZ) != null) {
                            strLJIJ = c0e6y.LJIJ();
                        } else {
                            strLJIJ = null;
                        }
                        pairArr[3] = TuplesKt.to("node_name", strLJIJ);
                        if (c358600Dux2 != null) {
                            str2 = c358600Dux2.LIZJ;
                        }
                        pairArr[4] = TuplesKt.to("operator_type", str2);
                        pairArr[5] = TuplesKt.to("actions", cartLoadingComponentLJIILL.LJIIJJI);
                        pairArr[6] = TuplesKt.to("action_size", Integer.valueOf(((ArrayList) cartLoadingComponentLJIILL.LJIIJJI).size()));
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        Long lValueOf = Long.valueOf(cartLoadingComponentLJIILL.LJIIJ.get());
                        if (lValueOf.longValue() != -1) {
                            mapMutableMapOf.put("duration", Long.valueOf(System.currentTimeMillis() - lValueOf.longValue()));
                        }
                        cartLoadingComponentLJIILL.LJIIIIZZ.Zk1("yata_cart_loading_state", null, mapMutableMapOf);
                        cartLoadingComponentLJIILL.LJIIJ.set(-1L);
                        cartLoadingComponentLJIILL.LJIIJJI = new ArrayList();
                    }
                }
                this.a.LJIIIZ.set(-1L);
            }
        });
    }

    public final void LJIILLIIL(final C0E6Y c0e6y, final String str, final String str2) {
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(this.LJII, str2, new Runnable() { // from class: X.0Dv7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                YaTaInstance yaTaInstanceInvoke = this.a.LIZIZ.LIZIZ.LIZ.invoke();
                yaTaInstanceInvoke.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstanceInvoke, null, c0e6y.LJIJJ(), str, null, str2));
            }
        }, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJ(String queryScene, final boolean z, final DownLinkDataResponse downLinkDataResponse) {
        Map map;
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        C360220DxZ.LIZ(this.LIZJ, "StartOnQueryEnd");
        Object obj = null;
        LJIJJ(queryScene, null);
        C359780Dwr c359780Dwr = this.LIZIZ.LIZIZ;
        C360120DxP c360120DxP = c359780Dwr.LJI;
        c360120DxP.LIZ = false;
        c360120DxP.LIZJ = true;
        final boolean z2 = c359780Dwr.LJIIIIZZ;
        if (!z2 || ECSettingKeys.INSTANCE.getCART_REBUILD_PAGE_VIEW()) {
            C360010DxE c360010DxE = (C360010DxE) this.LJIJI.getValue();
            boolean z3 = this.LIZIZ.LIZIZ.LJI.LIZIZ;
            if (!c360010DxE.LJ.get() && c360010DxE.LJ.compareAndSet(false, true)) {
                CartViewModel cartViewModel = c360010DxE.LIZ;
                Integer num = 0;
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_normal", Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(z3)) | C337620D5h.LJIILIIL(Boolean.valueOf(z)))), TuplesKt.to("btm", "c0.d0"), TuplesKt.to("cache_used", Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(z3)))), TuplesKt.to("query_used", Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(z)))));
                try {
                    Map<String, Object> mapLJIIIZ = c360010DxE.LIZIZ.LJIIIZ();
                    if (mapLJIIIZ != null) {
                        obj = mapLJIIIZ.get("tracker");
                    }
                    if ((obj instanceof Map) && (map = (Map) obj) != null) {
                        Object obj2 = map.get("product_num");
                        if (obj2 == null) {
                            obj2 = num;
                        }
                        mapMutableMapOf.put("product_num", obj2);
                        Object obj3 = map.get("store_num");
                        if (obj3 == null) {
                            obj3 = num;
                        }
                        mapMutableMapOf.put("store_num", obj3);
                        Object obj4 = map.get("invalid_num");
                        if (obj4 != 0) {
                            num = obj4;
                        }
                        mapMutableMapOf.put("invalid_num", num);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.abi3.pag8", "dosenpagve", "java/lang/Throwable", ProfileManager.VERSION);
                    C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error_message: ");
                    sb.append(th.getMessage());
                    C360400Dxr.LJIIIIZZ("yata_cart_get_global_tracker_exception", StringBuilderCache.release(sb), c360010DxE.LIZLLL, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sessionId", c360010DxE.LIZJ)));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("page_view: ");
                sb2.append(z ? 1 : 0);
                cartViewModel.Zk1("page_view", StringBuilderCache.release(sb2), mapMutableMapOf);
            }
        }
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LJFF(new Runnable() { // from class: X.0Dxd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String statusMsg;
                final Context contextLIZLLL;
                AbstractC360330Dxk result;
                Long l;
                CartPageCallBackComponent cartPageCallBackComponent = this.a;
                if (cartPageCallBackComponent.LJIIJ && !z2) {
                    boolean z4 = z;
                    if (z4) {
                        result = new AbstractC360330Dxk() { // from class: X.0Dxp
                        };
                    } else {
                        result = new C360350Dxm() { // from class: X.0Dxo
                        };
                    }
                    int i = ECCartMonitorReporter.LIZJ;
                    ECCartMonitorReporter eCCartMonitorReporterLIZ = C360320Dxj.LIZ();
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", null);
                    btmItemBuilder.withBtmPage(cartPageCallBackComponent.LIZLLL());
                    String strObtainEventBtmParams = btmSDK.obtainEventBtmParams(btmItemBuilder.build());
                    eCCartMonitorReporterLIZ.getClass();
                    Intrinsics.checkNotNullParameter(result, "result");
                    CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                    MonitorScenes monitorScenes = MonitorScenes.EC_PERF_PAGE_SHOW_CART;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("status", String.valueOf(result.LIZ));
                    String str = result.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put("error_msg", str);
                    if (strObtainEventBtmParams != null) {
                        linkedHashMap.put("btm_id", strObtainEventBtmParams);
                    }
                    commerceMonitorManager.createAndReportMonitor(monitorScenes, null, linkedHashMap, null);
                    String sessionId = cartPageCallBackComponent.LIZJ;
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) C360220DxZ.LIZ;
                    if (linkedHashMap2.get(sessionId) != null && (l = (Long) ((LinkedHashMap) C360220DxZ.LIZJ).get(sessionId)) != null) {
                        l.longValue();
                        if (((LinkedHashMap) C360220DxZ.LIZIZ).get(sessionId) != null) {
                            C360220DxZ.LIZ(sessionId, "FirstScreenEnd");
                            C346400DbH c346400DbH = C360400Dxr.LIZIZ;
                            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("biz", "yata_cart"));
                            mapMutableMapOf2.put("first_screen_perf", linkedHashMap2.get(sessionId));
                            Map map2 = (Map) linkedHashMap2.get(sessionId);
                            if (map2 != null) {
                                for (Map.Entry entry : map2.entrySet()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("FCP_");
                                    sb3.append((String) entry.getKey());
                                    mapMutableMapOf2.put(StringBuilderCache.release(sb3), entry.getValue());
                                }
                            }
                            Map map3 = (Map) ((LinkedHashMap) C360220DxZ.LIZIZ).get(sessionId);
                            if (map3 != null) {
                                for (Map.Entry entry2 : map3.entrySet()) {
                                    mapMutableMapOf2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            mapMutableMapOf2.put("is_normal", Boolean.valueOf(z4));
                            c346400DbH.LIZ("cart_first_screen_perf_monitor", null, null, mapMutableMapOf2);
                            C360220DxZ.LIZ.remove(sessionId);
                            C360220DxZ.LIZJ.remove(sessionId);
                            C360220DxZ.LIZIZ.remove(sessionId);
                        }
                    }
                }
                CartBodyComponent cartBodyComponentLJIILIIL = this.a.LJIILIIL();
                if (cartBodyComponentLJIILIIL != null) {
                    cartBodyComponentLJIILIIL.LJIIL();
                }
                if (z) {
                    C360270Dxe c360270Dxe = (C360270Dxe) this.a.LJJ.getValue();
                    if (c360270Dxe != null) {
                        c360270Dxe.LIZLLL = false;
                        ECCartErrorView eCCartErrorView = c360270Dxe.LIZJ;
                        if (eCCartErrorView != null) {
                            RunnableC360290Dxg runnableC360290Dxg = new RunnableC360290Dxg(eCCartErrorView);
                            if (ThreadUtils.isMainThread()) {
                                runnableC360290Dxg.run();
                            } else {
                                eCCartErrorView.a.post(runnableC360290Dxg);
                            }
                        }
                    }
                    CartPageCallBackComponent cartPageCallBackComponent2 = this.a;
                    if (!cartPageCallBackComponent2.LJIIJJI && (contextLIZLLL = cartPageCallBackComponent2.LIZLLL()) != null) {
                        final CartViewModel cartViewModel2 = this.a.LJII;
                        cartViewModel2.getClass();
                        C360400Dxr.LIZ.LIZLLL(new Runnable() { // from class: X.0Dx7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C360930Dyi c360930Dyi = cartViewModel2.g;
                                if (c360930Dyi == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                                    c360930Dyi = null;
                                }
                                Object objLJIIIIZZ = c360930Dyi.LIZIZ.LIZ.invoke().LJIIIIZZ("growth_marketing_request");
                                if (objLJIIIIZZ != null) {
                                    final Context context = contextLIZLLL;
                                    CartRepository.INSTANCE.queryForCoupon(objLJIIIIZZ).subscribeOn(Schedulers.io()).subscribe(new Observer<C359960Dx9>() { // from class: X.0Dx8
                                        @Override // io.reactivex.Observer
                                        public final void onComplete() {
                                        }

                                        @Override // io.reactivex.Observer
                                        public final void onSubscribe(Disposable d) {
                                            Intrinsics.checkNotNullParameter(d, "d");
                                        }

                                        @Override // io.reactivex.Observer
                                        public final void onError(final Throwable e) {
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            C360400Dxr.LIZ.LIZLLL(new Runnable() { // from class: X.07lG
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }, "queryForCoupon");
                                        }

                                        @Override // io.reactivex.Observer
                                        public final void onNext(C359960Dx9 c359960Dx9) throws JSONException {
                                            String couponSchema;
                                            C359960Dx9 t2 = c359960Dx9;
                                            Intrinsics.checkNotNullParameter(t2, "t");
                                            CartMarketingResourceSchemaResponse cartMarketingResourceSchemaResponseLIZ = t2.LIZ();
                                            if (cartMarketingResourceSchemaResponseLIZ != null && cartMarketingResourceSchemaResponseLIZ.isShow() && (couponSchema = t2.LIZ().getCouponSchema()) != null && C337620D5h.LIZJ(couponSchema)) {
                                                ECLiveHybridUtil.LIZLLL(context, couponSchema, null, false, false);
                                            }
                                        }
                                    });
                                }
                            }
                        }, "queryForCoupon");
                    }
                    this.a.LJIIJJI = true;
                } else {
                    CartPageCallBackComponent cartPageCallBackComponent3 = this.a;
                    if (cartPageCallBackComponent3.LJIIJ && !cartPageCallBackComponent3.LIZIZ.LIZIZ.LJI.LIZIZ) {
                        CartBackToTopBtnManageComponent cartBackToTopBtnManageComponent = (CartBackToTopBtnManageComponent) cartPageCallBackComponent3.LJJII.getValue();
                        if (cartBackToTopBtnManageComponent != null) {
                            cartBackToTopBtnManageComponent.LJIIL(false);
                        }
                        C360270Dxe c360270Dxe2 = (C360270Dxe) this.a.LJJ.getValue();
                        if (c360270Dxe2 != null) {
                            c360270Dxe2.LIZLLL = true;
                            if (c360270Dxe2.LIZJ == null) {
                                C360400Dxr.LIZ.LIZLLL(new RunnableC360300Dxh(c360270Dxe2), "initErrorView");
                                ECCartErrorView eCCartErrorView2 = c360270Dxe2.LIZJ;
                                if (eCCartErrorView2 != null) {
                                    eCCartErrorView2.setCallback(c360270Dxe2);
                                }
                            }
                            C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                            C360400Dxr.LJI(c360270Dxe2.LIZ.LIZ, "ErrorView-Show", "", MapsKt__MapsKt.emptyMap());
                            final ECCartErrorView eCCartErrorView3 = c360270Dxe2.LIZJ;
                            if (eCCartErrorView3 != null) {
                                Runnable runnable = new Runnable() { // from class: X.0Dxi
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        eCCartErrorView3.setVisibility(0);
                                    }
                                };
                                if (ThreadUtils.isMainThread()) {
                                    runnable.run();
                                } else {
                                    eCCartErrorView3.a.post(runnable);
                                }
                                C360400Dxr.LJ(1000L, new Runnable() { // from class: X.0Dxf
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        CartGULView gul;
                                        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = eCCartErrorView3.d;
                                        if (cartLinkedScrollViewV2 != null) {
                                            cartLinkedScrollViewV2.setOuterHeight(cartLinkedScrollViewV2.getHeight());
                                        }
                                        CartLinkedScrollViewV2 cartLinkedScrollViewV22 = eCCartErrorView3.d;
                                        if (cartLinkedScrollViewV22 != null && (gul = cartLinkedScrollViewV22.getGul()) != null) {
                                            gul.LIZJ();
                                        }
                                    }
                                });
                            }
                        }
                    }
                    CartPageCallBackComponent cartPageCallBackComponent4 = this.a;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("event_type", "error_show");
                        jSONObject.put("is_first_screen", cartPageCallBackComponent4.LJIIJ);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", System.currentTimeMillis() - cartPageCallBackComponent4.LJIILL);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("duration", System.currentTimeMillis() - cartPageCallBackComponent4.LJIILL);
                        ApmAgent.monitorEvent("cart_error_show_android", jSONObject, jSONObject2, jSONObject3);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.new7.com7.CartPageCallBackComponent$onQueryEnd$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (this.a.LJIIIIZZ) {
                        DownLinkDataResponse downLinkDataResponse2 = downLinkDataResponse;
                        if (downLinkDataResponse2 == null || (statusMsg = downLinkDataResponse2.getStatusMsg()) == null) {
                            statusMsg = "网络错误";
                        }
                        Context contextLIZLLL2 = this.a.LIZLLL();
                        if (contextLIZLLL2 != null) {
                            ECToast.INSTANCE.showToast(contextLIZLLL2, statusMsg, null);
                        }
                    }
                    CartLoadMoreComponent cartLoadMoreComponent = (CartLoadMoreComponent) this.a.LJIL.getValue();
                    if (cartLoadMoreComponent != null) {
                        cartLoadMoreComponent.LIZJ = false;
                    }
                }
                this.a.LJIIJ = false;
            }
        });
        C359990DxC c359990DxCCl1 = this.LJII.cl1();
        if (c359990DxCCl1 != null) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("cart MultiUpdateImpl");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onQueryEnd: success: ");
            sb3.append(z);
            sb3.append("，enable: ");
            sb3.append(c359990DxCCl1.LIZJ);
            sb3.append(", hitClick: ");
            sb3.append(c359990DxCCl1.LJIIL());
            eCLoggerTag.i(StringBuilderCache.release(sb3));
            if (c359990DxCCl1.LIZJ && c359990DxCCl1.LJIIL() && !z) {
                c359990DxCCl1.LJIILL();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPageCallBackComponent(C360930Dyi objectContainer, String prefetchSessionId, CartParams cartParams, FrameLayout frameLayout) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(prefetchSessionId, "prefetchSessionId");
        this.LIZIZ = objectContainer;
        this.LIZJ = prefetchSessionId;
        this.LIZLLL = cartParams;
        this.LJ = frameLayout;
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new AtomicBoolean(false);
        this.LJII = this.LIZ.LIZ;
        this.LJIIIIZZ = ECSettingKeys.getEC_CART_QUERY_TOAST();
        this.LJIIIZ = new AtomicLong(-1L);
        this.LJIIJ = true;
        this.LJIIL = "";
        this.LJIILL = System.currentTimeMillis();
        this.LJIILLIIL = new ALambdaS838S0100000_7(this, 631);
        this.LJIIZILJ = new ALambdaS838S0100000_7(this, 630);
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 633));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 632));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 629));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 623));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 625));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 626));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 627));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 628));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 624));
    }
}
