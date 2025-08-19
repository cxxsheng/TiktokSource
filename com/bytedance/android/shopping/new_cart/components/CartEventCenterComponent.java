package com.bytedance.android.shopping.new_cart.components;

import X.AbstractC360950Dyk;
import X.C0E64;
import X.C358300DuT;
import X.C358310DuU;
import X.C358420Duf;
import X.C358440Duh;
import X.C358510Duo;
import X.C358720Dv9;
import X.C360930Dyi;
import X.InterfaceC352200Dkd;
import android.net.Uri;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.shopping.cart_common.repo.CartCommonRepository;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.eventcenter.event.CartRefresh;
import com.bytedance.android.shopping.new_cart.eventcenter.event.CartSelfRecommendReset;
import com.bytedance.android.shopping.new_cart.eventcenter.event.OpenDiscountPanelFunction;
import com.bytedance.android.shopping.new_cart.eventcenter.event.SelfAnchorScroll;
import com.bytedance.android.shopping.new_cart.eventcenter.event.SelfCartCloseHybridPopupView;
import com.bytedance.android.shopping.new_cart.eventcenter.event.SelfOpenHalfHybridView;
import com.bytedance.android.shopping.new_cart.eventcenter.event.SelfSubscribeBridgeEvent;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.AddToCart;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.FindMore;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.ProductClick;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.RecommendShowTrackerFunction;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CartEventCenterComponent extends AbstractC360950Dyk {
    public final C360930Dyi LIZIZ;
    public final CartViewModel LIZJ;
    public final ConcurrentHashMap<String, String> LIZLLL;
    public final C358420Duf LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final CartEventCenterComponent$applyMarketingCoupon$1 LJII;
    public final C358510Duo LJIIIIZZ;
    public final CartEventCenterComponent$addCartSubscriber$1 LJIIIZ;
    public final C358300DuT LJIIJ;
    public final C358310DuU LJIIJJI;

    @Override // X.AbstractC360950Dyk
    public final void LJIIJ() {
        this.LJFF = true;
    }

    @Override // X.AbstractC360950Dyk
    public final void LJIIJJI() {
        this.LJFF = false;
    }

    @Override // X.AbstractC360950Dyk
    public final void LJII() {
        ECLiveHybridUtil.unregisterJsEventSubscriber("edit_select_cart_ids", this.LJIIIIZZ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("cartListRefresh", this.LJII);
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS838S0100000_7(this, 618));
        ECLiveHybridUtil.unregisterJsEventSubscriber("cart_change_sku", this.LJIIJ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("next_page_event", this.LJIIJJI);
        for (Map.Entry<String, IECJsEventSubscriber> entry : this.LIZIZ.LIZIZ.LJIIIZ.entrySet()) {
            ECLiveHybridUtil.unregisterJsEventSubscriber(entry.getKey(), entry.getValue());
        }
        this.LIZIZ.LIZIZ.LJIIIZ.clear();
    }

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        ECLiveHybridUtil.registerJsEventSubscriber("edit_select_cart_ids", this.LJIIIIZZ);
        ECLiveHybridUtil.registerJsEventSubscriber("cartListRefresh", this.LJII);
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS838S0100000_7(this, 617));
        ECLiveHybridUtil.registerJsEventSubscriber("cart_change_sku", this.LJIIJ);
        ECLiveHybridUtil.registerJsEventSubscriber("next_page_event", this.LJIIJJI);
        this.LIZIZ.LIZIZ.LJIIIZ.put("edit_select_cart_ids", this.LJIIIIZZ);
        this.LIZIZ.LIZIZ.LJIIIZ.put("cartListRefresh", this.LJII);
        this.LIZIZ.LIZIZ.LJIIIZ.put("ecom.sku.add.cart", this.LJIIIZ);
        this.LIZIZ.LIZIZ.LJIIIZ.put("cart_change_sku", this.LJIIJ);
        this.LIZIZ.LIZIZ.LJIIIZ.put("next_page_event", this.LJIIJJI);
        YaTaInstance yaTaInstanceInvoke = this.LIZIZ.LIZIZ.LIZ.invoke();
        yaTaInstanceInvoke.LJJ("selfRecommendShowProduct", new RecommendShowTrackerFunction(this.LIZJ));
        yaTaInstanceInvoke.LJJ("selfRecommendFindMore", new FindMore(this.LIZIZ));
        yaTaInstanceInvoke.LJJ("selfRecommendAddToCart", new AddToCart(this.LIZIZ));
        yaTaInstanceInvoke.LJJ("selfRecommendProductCardClick", new ProductClick(this.LIZIZ));
        final C360930Dyi c360930Dyi = this.LIZIZ;
        yaTaInstanceInvoke.LJJ("selfQuitCart", new C0E64(c360930Dyi) { // from class: X.0Duq
            public final C360930Dyi LIZ;

            {
                Intrinsics.checkNotNullParameter(c360930Dyi, "objectContainer");
                this.LIZ = c360930Dyi;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                DialogFragment dialogFragment;
                Intrinsics.checkNotNullParameter(input, "input");
                Fragment fragment = this.LIZ.LIZJ;
                if ((fragment instanceof CartDialogFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
                NewCartActivity newCartActivity = this.LIZ.LJFF;
                if (newCartActivity != null) {
                    newCartActivity.finish();
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
        });
        yaTaInstanceInvoke.LJJ("selfCartRefresh", new CartRefresh(this.LIZJ));
        final C358420Duf c358420Duf = this.LJ;
        final C360930Dyi c360930Dyi2 = this.LIZIZ;
        yaTaInstanceInvoke.LJJ("selfOpenSkuPanel", new C0E64(c358420Duf, c360930Dyi2) { // from class: X.0Due
            public final C358420Duf LIZ;
            public final C360930Dyi LIZIZ;

            /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00ee  */
            @Override // X.C0E64
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0E66 LIZJ(X.C0E62 r21) {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C358410Due.LIZJ(X.0E62):X.0E66");
            }

            {
                Intrinsics.checkNotNullParameter(c358420Duf, "actions");
                Intrinsics.checkNotNullParameter(c360930Dyi2, "objectContainer");
                this.LIZ = c358420Duf;
                this.LIZIZ = c360930Dyi2;
            }
        });
        final CartViewModel cartViewModel = this.LIZJ;
        final C360930Dyi c360930Dyi3 = this.LIZIZ;
        yaTaInstanceInvoke.LJJ("selfScrollToTop", new C0E64(c360930Dyi3, cartViewModel) { // from class: X.0Dv1
            public final C360930Dyi LIZ;

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                final RecyclerView recyclerView;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("popup_code");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "SEARCH_PANEL")) {
                    CartPageCallBackComponent cartPageCallBackComponent = (CartPageCallBackComponent) this.LIZ.LIZ(Reflection.getOrCreateKotlinClass(CartPageCallBackComponent.class));
                    if (cartPageCallBackComponent != null && (recyclerView = cartPageCallBackComponent.LJIILJJIL) != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Dv2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C337470D4s.LJ(recyclerView);
                            }
                        });
                    }
                } else {
                    CartBackToTopBtnManageComponent cartBackToTopBtnManageComponent = (CartBackToTopBtnManageComponent) this.LIZ.LIZ(Reflection.getOrCreateKotlinClass(CartBackToTopBtnManageComponent.class));
                    if (cartBackToTopBtnManageComponent != null) {
                        cartBackToTopBtnManageComponent.LJIIL(false);
                    }
                    final CartBodyComponent cartBodyComponent = (CartBodyComponent) this.LIZ.LIZ(Reflection.getOrCreateKotlinClass(CartBodyComponent.class));
                    if (cartBodyComponent != null) {
                        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL = cartBodyComponent.LJIILJJIL();
                        cartLinkedScrollViewV2LJIILJJIL.getClass();
                        TimonTransmit.android_view_View_post(cartLinkedScrollViewV2LJIILJJIL, new Runnable() { // from class: X.0Dv3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                cartBodyComponent.LJIIZILJ();
                            }
                        });
                    }
                }
                return C0E67.LIZJ(false, null, null, 7);
            }

            {
                Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
                Intrinsics.checkNotNullParameter(c360930Dyi3, "objectContainer");
                this.LIZ = c360930Dyi3;
            }
        });
        yaTaInstanceInvoke.LJJ("selfOpenCrossShopDiscount", new C358440Duh(this.LIZIZ));
        yaTaInstanceInvoke.LJJ("selfOpenDiscountPanel", new OpenDiscountPanelFunction(this.LIZIZ));
        yaTaInstanceInvoke.LJJ("selfChangeCounterActive", new C358720Dv9(this.LIZJ, yaTaInstanceInvoke));
        yaTaInstanceInvoke.LJIIJJI().LIZJ.put("selfShopSelectedWhenSelectCart", new InterfaceC352200Dkd() { // from class: X.0Dkb
            /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
            @Override // X.InterfaceC352200Dkd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> LIZ(java.util.List<? extends X.C0E6Y> r13, java.util.Map<java.lang.String, ? extends java.lang.Object> r14) {
                /*
                    r12 = this;
                    java.lang.String r0 = "nodeList"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r6 = "store_all_selected"
                    java.lang.Object r5 = r14.get(r6)
                    boolean r0 = r5 instanceof java.lang.Boolean
                    r11 = 0
                    if (r0 == 0) goto Le1
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                L17:
                    java.lang.String r0 = "current_cart_id"
                    java.lang.Object r4 = r14.get(r0)
                    boolean r0 = r4 instanceof java.lang.String
                    if (r0 != 0) goto L22
                    r4 = r11
                L22:
                    java.lang.String r3 = "cart_group_key"
                    java.lang.Object r7 = r14.get(r3)
                    boolean r0 = r7 instanceof java.lang.String
                    if (r0 != 0) goto L2d
                    r7 = r11
                L2d:
                    if (r5 == 0) goto Lee
                    if (r4 == 0) goto Lee
                    if (r7 == 0) goto Lee
                    r5.booleanValue()
                    java.util.Iterator r10 = r13.iterator()
                L3a:
                    boolean r0 = r10.hasNext()
                    if (r0 == 0) goto Le4
                    java.lang.Object r9 = r10.next()
                    X.0E6Y r9 = (X.C0E6Y) r9
                    X.0E6m r0 = r9.getNodeInfo()
                    com.bytedance.android.ec.yata.common.protocol.data.NodeData r2 = r0.getNodeData()
                    if (r2 == 0) goto Ldf
                    java.lang.Class<java.util.Map> r0 = java.util.Map.class
                    kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    java.lang.String r0 = "basic_info"
                    java.lang.Object r1 = r2.LJIIIZ(r0, r1)
                    boolean r0 = r1 instanceof java.util.Map
                    if (r0 != 0) goto L61
                    r1 = r11
                L61:
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 == 0) goto Ldf
                    java.lang.String r0 = "cart_id"
                    java.lang.Object r0 = r1.get(r0)
                L6b:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                    if (r0 != 0) goto L3a
                    X.0E6m r0 = r9.getNodeInfo()
                    com.bytedance.android.ec.yata.common.protocol.data.NodeData r1 = r0.getNodeData()
                    if (r1 == 0) goto Ldd
                    java.lang.Class<java.lang.String> r0 = java.lang.String.class
                    kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    java.lang.Object r1 = r1.LJIIIZ(r3, r0)
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 != 0) goto L8a
                    r1 = r11
                L8a:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
                    if (r0 == 0) goto L3a
                    X.0E6m r0 = r9.getNodeInfo()
                    com.bytedance.android.ec.yata.common.protocol.data.NodeData r2 = r0.getNodeData()
                    if (r2 == 0) goto Ldb
                    java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                    kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    java.lang.String r0 = "selected"
                    java.lang.Object r1 = r2.LJIIIZ(r0, r1)
                    boolean r0 = r1 instanceof java.lang.Boolean
                    if (r0 != 0) goto Lab
                    r1 = r11
                Lab:
                    java.lang.Boolean r8 = java.lang.Boolean.FALSE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
                    if (r0 == 0) goto L3a
                    X.0E6m r0 = r9.getNodeInfo()
                    com.bytedance.android.ec.yata.common.protocol.data.NodeData r2 = r0.getNodeData()
                    if (r2 == 0) goto Ld9
                    java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                    kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    java.lang.String r0 = "can_select"
                    java.lang.Object r1 = r2.LJIIIZ(r0, r1)
                    boolean r0 = r1 instanceof java.lang.Boolean
                    if (r0 != 0) goto Lce
                    r1 = r11
                Lce:
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L3a
                    r5 = r8
                    goto L3a
                Ld9:
                    r1 = r11
                    goto Lce
                Ldb:
                    r1 = r11
                    goto Lab
                Ldd:
                    r1 = r11
                    goto L8a
                Ldf:
                    r0 = r11
                    goto L6b
                Le1:
                    r5 = r11
                    goto L17
                Le4:
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r5)
                    java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
                    if (r0 != 0) goto Lf2
                Lee:
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                Lf2:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C352180Dkb.LIZ(java.util.List, java.util.Map):java.util.Map");
            }
        });
        yaTaInstanceInvoke.LJJ("selfGetStorage", new C0E64() { // from class: X.0Dur
            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                String key;
                Object objFromJson;
                String message;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("key");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    key = (String) obj;
                } else {
                    key = null;
                }
                if (mapLJJII != null) {
                    objFromJson = mapLJJII.get("default_value");
                } else {
                    objFromJson = null;
                }
                if (key != null && key.length() != 0) {
                    if (Intrinsics.areEqual(key, "history_words")) {
                        String[] stringArray = CartCommonRepository.LIZ.getStringArray("search_history", new String[0]);
                        if (stringArray == null || (objFromJson = ArraysKt___ArraysKt.toList(stringArray)) == null) {
                            objFromJson = CollectionsKt__CollectionsKt.emptyList();
                        }
                    } else {
                        Keva keva = CartCommonRepository.LIZ;
                        Intrinsics.checkNotNullParameter(key, "key");
                        try {
                            objFromJson = GsonUtil.LIZ().fromJson(CartCommonRepository.LIZIZ.getString(key, GsonUtil.toJson(objFromJson)), Object.class);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.car26.rep3.car27", "gsto2", "java/lang/Throwable", ProfileManager.VERSION);
                            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(th.getMessage());
                            sb.append('-');
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                message = cause.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            C360400Dxr.LJIIIIZZ("selfGetStorage", StringBuilderCache.release(sb), null, MapsKt__MapsKt.emptyMap());
                            ECExceptionMonitor.ensureNotReachHere(th);
                        }
                    }
                    return C0E67.LIZJ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("value", objFromJson)), null, 5);
                }
                return C0E67.LIZ(false, false, "key is empty", null, null, 57);
            }
        });
        yaTaInstanceInvoke.LJJ("selfDeleteSearchWord", new C0E64() { // from class: X.0Dun
            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                Integer num;
                Object obj2;
                Object obj3;
                List mutableList;
                List listEmptyList;
                List list;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("current_index");
                } else {
                    obj = null;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (mapLJJII != null) {
                    obj2 = mapLJJII.get("current_word");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                if (mapLJJII != null) {
                    obj3 = mapLJJII.get("history_words");
                } else {
                    obj3 = null;
                }
                if ((obj3 instanceof List) && (list = (List) obj3) != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                } else {
                    mutableList = null;
                }
                if (num != null && num.intValue() != -1) {
                    if (mutableList != null) {
                        mutableList.remove(num.intValue());
                    }
                } else if (mutableList != null) {
                    mutableList.clear();
                }
                if (obj2 != null && mutableList != null) {
                    mutableList.remove(obj2);
                }
                if (mutableList == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(mutableList)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return C0E67.LIZJ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("new_history_words", listEmptyList)), null, 5);
            }
        });
        yaTaInstanceInvoke.LJJ("selfSetStorage", new C0E64() { // from class: X.0Dus
            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                String key;
                Object obj2;
                List list;
                String[] strArr;
                List list2;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("key");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    key = (String) obj;
                } else {
                    key = null;
                }
                if (mapLJJII != null) {
                    obj2 = mapLJJII.get("value");
                } else {
                    obj2 = null;
                }
                if (key != null && key.length() != 0) {
                    if (Intrinsics.areEqual(key, "history_words")) {
                        Keva keva = CartCommonRepository.LIZ;
                        if ((obj2 instanceof List) && (list2 = (List) obj2) != null) {
                            list = CollectionsKt___CollectionsKt.toList(list2);
                        } else {
                            list = null;
                        }
                        Keva keva2 = CartCommonRepository.LIZ;
                        if (list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
                            strArr = new String[0];
                        }
                        keva2.storeStringArray("search_history", strArr);
                    } else {
                        Keva keva3 = CartCommonRepository.LIZ;
                        Intrinsics.checkNotNullParameter(key, "key");
                        CartCommonRepository.LIZIZ.storeString(key, GsonUtil.toJson(obj2));
                    }
                    return C0E67.LIZJ(false, null, null, 7);
                }
                return C0E67.LIZ(false, false, "key is empty", null, null, 57);
            }
        });
        yaTaInstanceInvoke.LJIIJJI().LIZJ.put("selfSaveSearchWord", new InterfaceC352200Dkd() { // from class: X.0Dum
            @Override // X.InterfaceC352200Dkd
            public final Map<String, Object> LIZ(List<? extends C0E6Y> nodeList, Map<String, ? extends Object> params) {
                String str;
                Intrinsics.checkNotNullParameter(nodeList, "nodeList");
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params.get("current_word");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("new_history_words", CartCommonRepository.LIZ(str)));
            }
        });
        final C360930Dyi c360930Dyi4 = this.LIZIZ;
        yaTaInstanceInvoke.LJJ("selfAppendParamsToSchema", new C0E64(c360930Dyi4) { // from class: X.0DuV
            public final C360930Dyi LIZ;

            {
                Intrinsics.checkNotNullParameter(c360930Dyi4, "objectContainer");
                this.LIZ = c360930Dyi4;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                String str;
                Uri uriBuild;
                String strLIZ;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("schema");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (C337620D5h.LIZJ(str)) {
                    String params = ECHybridGsonUtilKt.toJSONString(MapsKt__MapsKt.mapOf(TuplesKt.to("session_id", this.LIZ.LIZIZ.LJII), TuplesKt.to("node_id", input.LJIJJ())));
                    if (str != null) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Uri uri = Uri.parse(str);
                        String queryParameter = uri.getQueryParameter("url");
                        if (queryParameter != null) {
                            strLIZ = CJSchemaExtensionKt.LIZ(queryParameter, "session_params", params);
                        } else {
                            strLIZ = null;
                        }
                        Intrinsics.checkNotNull(uri);
                        Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon();
                        builderBuildUpon.appendQueryParameter("session_params", params);
                        builderBuildUpon.appendQueryParameter("url", strLIZ);
                        uriBuild = builderBuildUpon.build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    } else {
                        uriBuild = null;
                    }
                    return C0E67.LIZJ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("final_schema", String.valueOf(uriBuild))), null, 5);
                }
                return C0E67.LIZ(false, false, "schema is null", null, null, 57);
            }
        });
        yaTaInstanceInvoke.LJJ("selfOpenHybridPopupView", new SelfOpenHalfHybridView(this.LIZIZ));
        yaTaInstanceInvoke.LJJ("selfCartCloseHybridPopupView", new SelfCartCloseHybridPopupView(this.LIZIZ));
        final CartViewModel cartViewModel2 = this.LIZJ;
        yaTaInstanceInvoke.LJJ("selfPublishEvent", new AbsASyncHandleFunction(cartViewModel2) { // from class: X.0DuQ
            public final CartViewModel LIZ;

            {
                Intrinsics.checkNotNullParameter(cartViewModel2, "cartViewModel");
                this.LIZ = cartViewModel2;
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0061 -> B:24:0x007b). Please report as a decompilation issue!!! */
            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                JSONObject jSONObject;
                Object obj;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                Object objLJJIFFI = input.LJJIFFI("event_name", Reflection.getOrCreateKotlinClass(String.class));
                if (!(objLJJIFFI instanceof String)) {
                    objLJJIFFI = null;
                }
                String str = (String) objLJJIFFI;
                if (str == null) {
                    str = "";
                }
                if (str.length() == 0) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "schema is null", null, null, 57));
                    return;
                }
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null && (obj = mapLJJII.get("params")) != null) {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.eve.ev.car53", "oexeas", "java/lang/Exception", ProfileManager.VERSION);
                        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                        C360400Dxr.LJI(this.LIZ, "selfPublishEvent", "error transforming fields to json", MapsKt__MapsKt.emptyMap());
                    }
                    if (obj instanceof String) {
                        jSONObject = new JSONObject((String) obj);
                    } else {
                        jSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), obj);
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                ECLiveHybridUtil.enqueueEvent(str, jSONObject);
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        });
        yaTaInstanceInvoke.LJJ("selfRecommendReset", new CartSelfRecommendReset(this.LIZIZ));
        yaTaInstanceInvoke.LJJ("selfSubscribeBridgeEvent", new SelfSubscribeBridgeEvent(this.LIZIZ));
        final C360930Dyi c360930Dyi5 = this.LIZIZ;
        yaTaInstanceInvoke.LJJ("selfUnsubscribeBridgeEvent", new C0E64(c360930Dyi5) { // from class: X.0Duj
            public final C360930Dyi LIZ;

            {
                Intrinsics.checkNotNullParameter(c360930Dyi5, "objectContainer");
                this.LIZ = c360930Dyi5;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                String str;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("bridge_event_name");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    IECJsEventSubscriber iECJsEventSubscriber = this.LIZ.LIZIZ.LJIIIZ.get(str);
                    if (iECJsEventSubscriber != null) {
                        ECLiveHybridUtil.unregisterJsEventSubscriber(str, iECJsEventSubscriber);
                        this.LIZ.LIZIZ.LJIIIZ.remove(str);
                    }
                    return C0E67.LIZJ(false, null, null, 7);
                }
                return C0E67.LIZ(false, false, "Empty bridge_event_name", null, null, 57);
            }
        });
        yaTaInstanceInvoke.LJJ("selfAnchorScroll", new SelfAnchorScroll(this.LIZIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0DuT] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0DuU] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent$applyMarketingCoupon$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Duo] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent$addCartSubscriber$1] */
    public CartEventCenterComponent(C360930Dyi objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = this.LIZ.LIZ;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new C358420Duf(new ALambdaS944S0100000_7(this, 110));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 616));
        this.LJII = new IECJsEventSubscriber() { // from class: com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent$applyMarketingCoupon$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("anchorCartId", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strOptString);
                if (strTakeIfNotEmpty != null) {
                    this.LIZ.LIZIZ.LIZIZ.LIZJ.add(strTakeIfNotEmpty);
                }
                CartEventCenterComponent cartEventCenterComponent = this.LIZ;
                cartEventCenterComponent.LIZJ.bl1("reload", new ALambdaS183S1100000_7(cartEventCenterComponent, strOptString, 16), false);
            }
        };
        this.LJIIIIZZ = new IECJsEventSubscriber() { // from class: X.0Duo
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("cart_ids", null);
                if (strOptString != null && C337620D5h.LIZJ(strOptString)) {
                    this.LIZ.LIZIZ.LIZIZ.LIZJ.add(strOptString);
                }
            }
        };
        this.LJIIIZ = new IECJsEventSubscriber() { // from class: com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent$addCartSubscriber$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Lazy lazy = CartSettingUtils.LIZ;
                CartSettingUtils.LIZ(new ALambdaS532S0200000_7(params, this.LIZ, 115));
            }
        };
        this.LJIIJ = new IECJsEventSubscriber() { // from class: X.0DuT
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                JSONObject jSONObjectOrNull;
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("uri", "");
                String strOptString2 = params.optString("skuInfo", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() != 0) {
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() == 0 || (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strOptString2)) == null) {
                        return;
                    }
                    String str = this.LIZ.LIZLLL.get(strOptString);
                    String strOptString3 = jSONObjectOrNull.optString("sku_id", "");
                    CartEventCenterComponent cartEventCenterComponent = this.LIZ;
                    if (str != null && strOptString3 != null) {
                        final String str2 = str;
                        if (strOptString3.length() == 0) {
                            return;
                        }
                        final Map<String, Object> mapLJIL = C337620D5h.LJIL(params.optString("skuInfo"));
                        if (mapLJIL != null) {
                            mapLJIL.put("combo_id", strOptString3);
                        }
                        final YaTaInstance yaTaInstanceInvoke = cartEventCenterComponent.LIZIZ.LIZIZ.LIZ.invoke();
                        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                        C360400Dxr.LIZJ(cartEventCenterComponent.LIZJ, "cartChangeSkuSubscriber", new Runnable() { // from class: X.0Dtg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Map<String, ? extends Object> map;
                                AbsYataEventCenter absYataEventCenterLJIIJJI = yaTaInstanceInvoke.LJIIJJI();
                                C0E63 c0e63 = C0E62.LIZIZ;
                                YaTaInstance yaTaInstance = yaTaInstanceInvoke;
                                String str3 = str2;
                                Map<String, Object> map2 = mapLJIL;
                                if (map2 != null) {
                                    map = MapsKt__MapsKt.toMap(map2);
                                } else {
                                    map = null;
                                }
                                absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance, null, str3, "cartChangeSku", map, "cartChangeSkuSubscriber"));
                            }
                        }, null);
                    }
                }
            }
        };
        this.LJIIJJI = new IECJsEventSubscriber() { // from class: X.0DuU
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                final Map<String, Object> mapLJFF;
                Intrinsics.checkNotNullParameter(params, "params");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("fields");
                if (jSONObjectOptJSONObject != null) {
                    mapLJFF = StringExtensionsKt.LJFF(jSONObjectOptJSONObject);
                } else {
                    mapLJFF = null;
                }
                JSONObject jSONObject = StringExtensionsKt.toJSONObject(params.optString("session_params"));
                if (!Intrinsics.areEqual(jSONObject.optString("session_id", "none"), this.LIZ.LIZIZ.LIZIZ.LJII)) {
                    return;
                }
                final String strOptString = params.optString("type", "");
                final String strOptString2 = jSONObject.optString("node_id", "");
                String strOptString3 = params.optString("cart_id", "");
                if (C337620D5h.LIZJ(strOptString3) && strOptString3 != null) {
                    this.LIZ.LIZIZ.LIZIZ.LIZJ.add(strOptString3);
                }
                YaTaInstance yaTaInstanceInvoke = this.LIZ.LIZIZ.LIZIZ.LIZ.invoke();
                CartEventCenterComponent cartEventCenterComponent = this.LIZ;
                final YaTaInstance yaTaInstance = yaTaInstanceInvoke;
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                C360400Dxr.LIZJ(cartEventCenterComponent.LIZJ, "nextPageEventSubScribe", new Runnable() { // from class: X.0Dtl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        yaTaInstance.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstance, null, strOptString2, strOptString, mapLJFF, "nextPageEventSubScribe"));
                    }
                }, null);
            }
        };
    }
}
