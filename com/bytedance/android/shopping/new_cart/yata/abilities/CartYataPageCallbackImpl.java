package com.bytedance.android.shopping.new_cart.yata.abilities;

import X.C0E5M;
import X.C0E6E;
import X.C0E6Y;
import X.C337620D5h;
import X.C352290Dkm;
import X.C357800Dtf;
import X.C357840Dtj;
import X.C358600Dux;
import X.C358900DvR;
import X.C359990DxC;
import X.C360000DxD;
import X.C360020DxF;
import X.C360090DxM;
import X.C360110DxO;
import X.C360120DxP;
import X.C360150DxS;
import X.C360320Dxj;
import X.C360400Dxr;
import X.C360930Dyi;
import X.InterfaceC338530D8u;
import X.InterfaceC363520E6x;
import X.RunnableC358690Dv6;
import Y.ASListenerS3S0100000_7;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.monitor.ECCartMonitorReporter;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class CartYataPageCallbackImpl implements InterfaceC363520E6x {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public final HashSet<String> LJFF;

    @Override // X.C0E6N
    public final void LJFF(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E7B
    public final void LJI(C357800Dtf c357800Dtf) {
    }

    @Override // X.C0E7B
    public final void LJIIL(C357800Dtf c357800Dtf, C352290Dkm c352290Dkm) {
    }

    public final CartViewModel LJ() {
        return (CartViewModel) this.LIZLLL.getValue();
    }

    public final CartPageCallBackComponent LJIIJ() {
        return (CartPageCallBackComponent) this.LIZJ.getValue();
    }

    @Override // X.C0E70
    public final void LIZ() {
        String newSourceType;
        C360090DxM c360090DxM = (C360090DxM) this.LIZIZ.getValue();
        boolean z = false;
        if (c360090DxM.LIZIZ.compareAndSet(false, true)) {
            CartParams cartParams = c360090DxM.LIZ.LIZIZ.LJIIL;
            String durationMonitorKey = null;
            if (cartParams != null) {
                durationMonitorKey = cartParams.getDurationMonitorKey();
            }
            C360120DxP c360120DxP = c360090DxM.LIZ.LIZIZ.LJI;
            int i = ECCartMonitorReporter.LIZJ;
            C360320Dxj.LIZ().getClass();
            ECCartMonitorReporter.LIZ(durationMonitorKey, "render_end");
            if (c360120DxP.LIZ || c360120DxP.LIZIZ) {
                z = true;
            }
            ECCartMonitorReporter eCCartMonitorReporterLIZ = C360320Dxj.LIZ();
            Integer numValueOf = Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(z)));
            eCCartMonitorReporterLIZ.getClass();
            ECCartMonitorReporter.LIZIZ(numValueOf, durationMonitorKey, "cache_used");
            ECCartMonitorReporter eCCartMonitorReporterLIZ2 = C360320Dxj.LIZ();
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            eCCartMonitorReporterLIZ2.getClass();
            ECCartMonitorReporter.LIZIZ(lValueOf, durationMonitorKey, "cache_render_end");
            ECCartMonitorReporter eCCartMonitorReporterLIZ3 = C360320Dxj.LIZ();
            Integer numValueOf2 = Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(c360120DxP.LIZJ)));
            eCCartMonitorReporterLIZ3.getClass();
            ECCartMonitorReporter.LIZIZ(numValueOf2, durationMonitorKey, "query_used");
            ECCartMonitorReporter eCCartMonitorReporterLIZ4 = C360320Dxj.LIZ();
            CartParams cartParams2 = c360090DxM.LIZ.LIZIZ.LJIIL;
            if (cartParams2 == null || (newSourceType = cartParams2.getNewSourceType()) == null) {
                newSourceType = "";
            }
            eCCartMonitorReporterLIZ4.getClass();
            ECCartMonitorReporter.LIZIZ(newSourceType, durationMonitorKey, "new_source_type");
            C360320Dxj.LIZ().getClass();
            if (!TextUtils.isEmpty(durationMonitorKey)) {
                C0E5M c0e5m = C0E5M.LIZ;
                Intrinsics.checkNotNull(durationMonitorKey);
                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(durationMonitorKey);
                if (interfaceC338530D8u != null) {
                    int i2 = ECCartMonitorReporter.LIZJ + 1;
                    ECCartMonitorReporter.LIZJ = i2;
                    interfaceC338530D8u.LIZIZ(String.valueOf(i2), "report_times");
                    interfaceC338530D8u.LIZIZ(ECCartMonitorReporter.LJ, "ectag_data_parse_time");
                    interfaceC338530D8u.report();
                }
            }
        }
    }

    @Override // X.C0E70
    public final void LIZLLL(RenderNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS532S0200000_7(node, this, 145));
    }

    @Override // X.C0E7F
    public final void LJII(YataStoreData storeData) {
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        LJ().Zk1("yata_cart_sdk_callback", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("method", "onUpScreenStart")));
    }

    public CartYataPageCallbackImpl(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 758));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 757));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 756));
        this.LJ = -1L;
        this.LJFF = new HashSet<>();
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILIIL(C358600Dux model) {
        C0E6E source = C0E6E.LIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJ = System.currentTimeMillis();
        LJ().Zk1("yata_cart_sdk_callback", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("method", "onTransformStart")));
        CartPageCallBackComponent cartPageCallBackComponentLJIIJ = LJIIJ();
        if (cartPageCallBackComponentLJIIJ != null) {
            C360400Dxr.LJFF(new RunnableC358690Dv6(cartPageCallBackComponentLJIIJ, "yata_update", false, model));
        }
    }

    @Override // X.C0E7F
    public final void LJIIIZ(YataStoreData storeData, Object obj) {
        C359990DxC c359990DxCCl1;
        C360000DxD c360000DxD;
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        LJ().Zk1("yata_cart_sdk_callback", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("method", "onUpScreenFinish")));
        CartPageCallBackComponent cartPageCallBackComponentLJIIJ = LJIIJ();
        if (cartPageCallBackComponentLJIIJ != null) {
            boolean zAreEqual = Intrinsics.areEqual(strategy, Strategy.Adjust.INSTANCE);
            Result.m1873isSuccessimpl(obj);
            cartPageCallBackComponentLJIIJ.LJIJI(zAreEqual);
        }
        if (!Intrinsics.areEqual(strategy, Strategy.Adjust.INSTANCE) && (c359990DxCCl1 = LJ().cl1()) != null && (c360000DxD = c359990DxCCl1.LIZLLL) != null) {
            YataProtocol yataProtocolLJII = this.LIZ.LIZIZ.LIZ.invoke().LJII(2);
            ECLogService.INSTANCE.tag("RollBackImpl").i("saveNewProtocol");
            if (yataProtocolLJII != null) {
                c360000DxD.LIZJ.getAndSet(yataProtocolLJII);
            }
        }
    }

    @Override // X.C0E6N
    public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig config) {
        Object objLJIIIZ;
        int iLIZIZ;
        ViewParent parent;
        ViewGroup viewGroup;
        ViewParent parent2;
        ViewGroup viewGroup2;
        LinearLayout linearLayout;
        int iLIZIZ2;
        String str;
        HashMap<String, String> schemaParams;
        C360110DxO c360110DxOLJIILJJIL;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        int iIntValue = ((Number) config.getParam("height", -1)).intValue();
        LinearLayout linearLayout2 = null;
        if (iIntValue > 0 && !Intrinsics.areEqual(c0e6y.LJIJ(), "price_detail_popup")) {
            CartPageCallBackComponent cartPageCallBackComponentLJIIJ = LJIIJ();
            if (cartPageCallBackComponentLJIIJ != null && (c360110DxOLJIILJJIL = cartPageCallBackComponentLJIIJ.LJIILJJIL()) != null && (numValueOf = Integer.valueOf(c360110DxOLJIILJJIL.LJIIL())) != null) {
                iLIZIZ2 = numValueOf.intValue();
            } else {
                iLIZIZ2 = C357840Dtj.LIZIZ(64);
            }
            int i = iIntValue - iLIZIZ2;
            CartParams cartParams = this.LIZ.LIZIZ.LJIIL;
            if (cartParams != null && (schemaParams = cartParams.getSchemaParams()) != null) {
                str = schemaParams.get("bottom_offset");
            } else {
                str = null;
            }
            config.putParam("height", Integer.valueOf(i - C337620D5h.LJIILJJIL(str, 0)));
        }
        CartPageCallBackComponent cartPageCallBackComponentLJIIJ2 = LJIIJ();
        if (cartPageCallBackComponentLJIIJ2 != null) {
            NodeData nodeData = c0e6y.getNodeInfo().getNodeData();
            if (nodeData != null) {
                objLJIIIZ = nodeData.LJIIIZ("should_below_footer", Reflection.getOrCreateKotlinClass(Boolean.class));
                if (!(objLJIIIZ instanceof Boolean)) {
                    objLJIIIZ = null;
                }
            } else {
                objLJIIIZ = null;
            }
            if (Intrinsics.areEqual(objLJIIIZ, Boolean.TRUE) && cartPageCallBackComponentLJIIJ2.LIZIZ.LIZIZ.LIZ.invoke().LJJIIJ().isEmpty()) {
                C360110DxO c360110DxOLJIILJJIL2 = cartPageCallBackComponentLJIIJ2.LJIILJJIL();
                if (c360110DxOLJIILJJIL2 != null && (linearLayout = c360110DxOLJIILJJIL2.LIZIZ) != null) {
                    parent = linearLayout.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    Integer numValueOf2 = Integer.valueOf(viewGroup.indexOfChild(cartPageCallBackComponentLJIIJ2.LJ));
                    if (numValueOf2 != null) {
                        int iIntValue2 = numValueOf2.intValue();
                        if (numValueOf2.intValue() != -1) {
                            FrameLayout frameLayout = cartPageCallBackComponentLJIIJ2.LJ;
                            if (frameLayout != null) {
                                parent2 = frameLayout.getParent();
                            } else {
                                parent2 = null;
                            }
                            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup2, iIntValue2);
                            }
                        }
                    }
                    if (viewGroup != null) {
                        C360110DxO c360110DxOLJIILJJIL3 = cartPageCallBackComponentLJIIJ2.LJIILJJIL();
                        if (c360110DxOLJIILJJIL3 != null) {
                            linearLayout2 = c360110DxOLJIILJJIL3.LIZIZ;
                        }
                        int iIndexOfChild = viewGroup.indexOfChild(linearLayout2);
                        if (iIndexOfChild != -1) {
                            viewGroup.addView(cartPageCallBackComponentLJIIJ2.LJ, iIndexOfChild);
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(config.LIZLLL(), "DISCOUNT_DETAIL") || Intrinsics.areEqual(config.LIZLLL(), "SEARCH_PANEL")) {
                C360110DxO c360110DxOLJIILJJIL4 = cartPageCallBackComponentLJIIJ2.LJIILJJIL();
                if (c360110DxOLJIILJJIL4 != null) {
                    iLIZIZ = c360110DxOLJIILJJIL4.LJIIL();
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(64);
                }
                config.putParam("bottom_offset", Integer.valueOf(iLIZIZ));
            }
        }
    }

    @Override // X.C0E6N
    public final void LJIIIIZZ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        CartPageCallBackComponent cartPageCallBackComponentLJIIJ = LJIIJ();
        if (cartPageCallBackComponentLJIIJ != null && (frameLayout = cartPageCallBackComponentLJIIJ.LJ) != null) {
            C358900DvR.LIZJ(frameLayout);
        }
    }

    @Override // X.C0E6N
    public final void LIZIZ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Object obj;
        RecyclerView recyclerView;
        ViewParent parent;
        LinearLayout linearLayout;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        ViewGroup viewGroup;
        Integer numValueOf;
        HashMap<String, String> schemaParams;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        CartPageCallBackComponent cartPageCallBackComponentLJIIJ = LJIIJ();
        if (cartPageCallBackComponentLJIIJ != null) {
            Map<String, Object> mapLJIILLIIL = root.LJIILLIIL();
            String str = null;
            if (mapLJIILLIIL != null) {
                obj = mapLJIILLIIL.get("popup_code");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "DISCOUNT_DETAIL")) {
                cartPageCallBackComponentLJIIJ.LJFF.compareAndSet(false, true);
                return;
            }
            if (!Intrinsics.areEqual(obj, "SEARCH_PANEL")) {
                return;
            }
            cartPageCallBackComponentLJIIJ.LJI.compareAndSet(false, true);
            View view = containerMap.get("body");
            if (view instanceof RecyclerView) {
                recyclerView = (RecyclerView) view;
            } else {
                recyclerView = null;
            }
            cartPageCallBackComponentLJIIJ.LJIILJJIL = recyclerView;
            if (recyclerView != null) {
                parent = recyclerView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                SlcRenderContext slcRenderContext = (SlcRenderContext) cartPageCallBackComponentLJIIJ.LIZIZ.LIZIZ.LIZ.invoke().LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class));
                C360110DxO c360110DxOLJIILJJIL = cartPageCallBackComponentLJIIJ.LJIILJJIL();
                if (c360110DxOLJIILJJIL != null) {
                    numValueOf = Integer.valueOf(c360110DxOLJIILJJIL.LJIIL());
                } else {
                    numValueOf = null;
                }
                Function0<Unit> function0 = cartPageCallBackComponentLJIIJ.LJIILLIIL;
                Function0<Unit> function02 = cartPageCallBackComponentLJIIJ.LJIIZILJ;
                CartParams cartParams = cartPageCallBackComponentLJIIJ.LIZLLL;
                if (cartParams != null && (schemaParams = cartParams.getSchemaParams()) != null) {
                    str = schemaParams.get("bottom_offset");
                }
                C360020DxF c360020DxF = new C360020DxF(viewGroup, numValueOf, slcRenderContext, function0, function02, C337620D5h.LJIILJJIL(str, 0));
                c360020DxF.LJIIIIZZ = c360020DxF.LIZ.getViewTreeObserver();
                ViewTreeObserver viewTreeObserver = c360020DxF.LJIIIIZZ;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, c360020DxF.LJI);
                }
                cartPageCallBackComponentLJIIJ.LJIILIIL = c360020DxF;
            }
            RecyclerView recyclerView2 = cartPageCallBackComponentLJIIJ.LJIILJJIL;
            if (recyclerView2 != null) {
                recyclerView2.addOnScrollListener(new ASListenerS3S0100000_7(cartPageCallBackComponentLJIIJ, 31));
            }
            cartPageCallBackComponentLJIIJ.LJIILLIIL(root, "DidShow", "onSearchPopUpShow");
            CartBodyComponent cartBodyComponentLJIILIIL = cartPageCallBackComponentLJIIJ.LJIILIIL();
            if (cartBodyComponentLJIILIIL != null && (cartLinkedScrollViewV2LJIILJJIL = cartBodyComponentLJIILIIL.LJIILJJIL()) != null) {
                AccessibilityUtil.LIZ(cartLinkedScrollViewV2LJIILJJIL, false);
            }
            C360150DxS c360150DxS = (C360150DxS) cartPageCallBackComponentLJIIJ.LJJIFFI.getValue();
            if (c360150DxS == null || (linearLayout = c360150DxS.LIZIZ) == null) {
                return;
            }
            AccessibilityUtil.LIZ(linearLayout, false);
        }
    }

    @Override // X.C0E6N
    public final void LIZJ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Object obj;
        ViewParent parent;
        LinearLayout linearLayout;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        ViewGroup viewGroup;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        CartPageCallBackComponent cartPageCallBackComponentLJIIJ = LJIIJ();
        if (cartPageCallBackComponentLJIIJ != null) {
            Map<String, Object> mapLJIILLIIL = root.LJIILLIIL();
            LinearLayout linearLayout3 = null;
            if (mapLJIILLIIL != null) {
                obj = mapLJIILLIIL.get("popup_code");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "DISCOUNT_DETAIL")) {
                cartPageCallBackComponentLJIIJ.LJFF.compareAndSet(true, false);
                cartPageCallBackComponentLJIIJ.LJIILLIIL(root, "DidDismiss", "onDiscountDetailPopUpDismiss");
            } else if (Intrinsics.areEqual(obj, "SEARCH_PANEL")) {
                cartPageCallBackComponentLJIIJ.LJI.compareAndSet(true, false);
                cartPageCallBackComponentLJIIJ.LJIILJJIL = null;
                C360020DxF c360020DxF = cartPageCallBackComponentLJIIJ.LJIILIIL;
                if (c360020DxF != null) {
                    ViewTreeObserver viewTreeObserver = c360020DxF.LJIIIIZZ;
                    if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, c360020DxF.LJI);
                    }
                    c360020DxF.LJIIIIZZ = null;
                }
                cartPageCallBackComponentLJIIJ.LJIILLIIL(root, "DidDismiss", "onSearchPopUpDismiss");
            }
            C360110DxO c360110DxOLJIILJJIL = cartPageCallBackComponentLJIIJ.LJIILJJIL();
            if (c360110DxOLJIILJJIL != null && (linearLayout2 = c360110DxOLJIILJJIL.LIZIZ) != null) {
                parent = linearLayout2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                C360110DxO c360110DxOLJIILJJIL2 = cartPageCallBackComponentLJIIJ.LJIILJJIL();
                if (c360110DxOLJIILJJIL2 != null) {
                    linearLayout3 = c360110DxOLJIILJJIL2.LIZIZ;
                }
                Integer numValueOf = Integer.valueOf(viewGroup.indexOfChild(linearLayout3));
                Integer numValueOf2 = Integer.valueOf(viewGroup.indexOfChild(cartPageCallBackComponentLJIIJ.LJ));
                if (numValueOf2 != null && numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    if (iIntValue2 != -1 && iIntValue != -1 && iIntValue2 < iIntValue && viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, cartPageCallBackComponentLJIIJ.LJ);
                        viewGroup.addView(cartPageCallBackComponentLJIIJ.LJ, iIntValue);
                    }
                }
            }
            if (cartPageCallBackComponentLJIIJ.LIZIZ.LIZIZ.LIZ.invoke().LJJIIJ().size() == 1) {
                CartBodyComponent cartBodyComponentLJIILIIL = cartPageCallBackComponentLJIIJ.LJIILIIL();
                if (cartBodyComponentLJIILIIL != null && (cartLinkedScrollViewV2LJIILJJIL = cartBodyComponentLJIILIIL.LJIILJJIL()) != null) {
                    AccessibilityUtil.LIZ(cartLinkedScrollViewV2LJIILJJIL, true);
                }
                C360150DxS c360150DxS = (C360150DxS) cartPageCallBackComponentLJIIJ.LJJIFFI.getValue();
                if (c360150DxS != null && (linearLayout = c360150DxS.LIZIZ) != null) {
                    AccessibilityUtil.LIZ(linearLayout, true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3  */
    @Override // X.InterfaceC363150E5m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.ec.yata.common.protocol.Strategy r11, java.lang.Object r12, X.C358600Dux r13, X.C363140E5l r14, X.C352370Dku r15, X.C353200DmF r16) {
        /*
            r10 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "responseInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            long r3 = r10.LJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 1
            r3 = 0
            if (r0 <= 0) goto L47
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r4 = r10.LJ()
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            long r6 = java.lang.System.currentTimeMillis()
            long r0 = r10.LJ
            long r6 = r6 - r0
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.lang.String r0 = "duration"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            java.lang.String r1 = r13.LIZIZ
            java.lang.String r0 = "trigger"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r1 = "yata_cart_uplink_timing"
            r0 = 0
            r4.Zk1(r1, r0, r2)
        L47:
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r4 = r10.LJ()
            java.lang.String r1 = "method"
            java.lang.String r0 = "onTransformFinish"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "yata_cart_sdk_callback"
            r2 = 0
            r4.Zk1(r0, r2, r1)
            r0 = r16
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L64
            return
        L64:
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r4 = r10.LJIIJ()
            if (r4 == 0) goto Lf0
            boolean r1 = kotlin.Result.m1873isSuccessimpl(r12)
            java.lang.Throwable r6 = kotlin.Result.m1869exceptionOrNullimpl(r12)
            boolean r0 = r6 instanceof com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException
            if (r0 == 0) goto Lf6
            com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException r6 = (com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException) r6
        L78:
            java.lang.String r0 = "yata_update"
            r4.LJIJJ(r0, r13)
            X.0Dxr r0 = X.C360400Dxr.LIZ
            X.0DxK r0 = new X.0DxK
            r0.<init>()
            X.C360400Dxr.LJFF(r0)
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r0 = r4.LJII
            X.0DxC r7 = r0.cl1()
            if (r7 == 0) goto Lf3
            com.bytedance.android.ec.sdk.log.ECLogService r8 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "cart MultiUpdateImpl"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r9 = r8.tag(r0)
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onUpdateEnd: success: "
            r8.append(r0)
            r8.append(r1)
            java.lang.String r0 = "，enable: "
            r8.append(r0)
            boolean r0 = r7.LIZJ
            r8.append(r0)
            java.lang.String r0 = ", hitClick: "
            r8.append(r0)
            boolean r0 = r7.LJIIL()
            r8.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            r9.i(r0)
            boolean r0 = r7.LIZJ
            if (r0 == 0) goto Lf3
            boolean r0 = r7.LJIIL()
            if (r0 == 0) goto Lf3
            if (r1 != 0) goto Lf0
            r7.LJIILL()
        Lcf:
            X.0Dce r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_CART_CONFIG()
            java.util.List r1 = r0.LJIILIIL()
            if (r1 == 0) goto Lf0
            if (r6 == 0) goto Lf1
            int r0 = r6.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Le3:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r5) goto Lf0
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r1 = r4.LJII
            java.lang.String r0 = "reload"
            r1.bl1(r0, r2, r3)
        Lf0:
            return
        Lf1:
            r0 = r2
            goto Le3
        Lf3:
            if (r1 != 0) goto Lf0
            goto Lcf
        Lf6:
            r6 = r2
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.yata.abilities.CartYataPageCallbackImpl.LJIILL(com.bytedance.android.ec.yata.common.protocol.Strategy, java.lang.Object, X.0Dux, X.0E5l, X.0Dku, X.0DmF):void");
    }
}
