package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C337620D5h;
import X.C346300Db7;
import X.C357840Dtj;
import X.C360110DxO;
import X.C360400Dxr;
import X.C360930Dyi;
import X.C361060Dyv;
import X.C361570Dzk;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.yata.biz.popup.PopupLayer;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class SelfOpenHalfHybridView extends AbsASyncHandleFunction {
    public final C360930Dyi LIZ;
    public final AtomicBoolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public SelfOpenHalfHybridView(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = new AtomicBoolean(false);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 715));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 716));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 717));
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        Boolean bool;
        boolean zBooleanValue;
        int iIntValue;
        int iLJIIL;
        String str3;
        PopupLayer popupLayerLJIIL;
        PopupLayer popupLayerLJIIL2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ;
        ViewParent parent;
        ViewGroup viewGroup;
        HashMap<String, String> schemaParams;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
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
        if (TextUtils.isEmpty(str)) {
            chainNextCallback.invoke(C0E67.LIZ(false, false, "schema is null", null, null, 57));
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LJI((CartViewModel) this.LIZLLL.getValue(), "OpenHybridPopupView", "schema is null", MapsKt__MapsKt.emptyMap());
            return;
        }
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LIZJ((CartViewModel) this.LIZLLL.getValue(), "OpenHybridPopupView", new Runnable() { // from class: X.0Dv5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objLJIIIIZZ = this.a.LIZ.LIZIZ.LIZ.invoke().LJIIIIZZ("mix_storage_param");
                if (!(objLJIIIIZZ instanceof String) || objLJIIIIZZ == null) {
                    objLJIIIIZZ = "";
                }
                Context contextLIZJ = this.a.LIZ.LIZJ();
                if (contextLIZJ != null) {
                    NativeProviderFactory.providerNativeStorage(contextLIZJ).setStorageItem("ECOM_CART", objLJIIIIZZ);
                }
            }
        }, null);
        Map mapLIZIZ = C346300Db7.LIZIZ(str);
        if (mapLJJII != null) {
            obj2 = mapLJJII.get("popup_code");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (mapLJJII != null) {
            obj3 = mapLJJII.get("should_below_footer");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Boolean) {
            bool = (Boolean) obj3;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str4 = (String) mapLIZIZ.get("height_percent");
        if (str4 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 73;
        }
        int iLJJIJ = (int) (this.LIZ.LIZIZ.LIZ.invoke().LJJIJ() * iIntValue * 0.01d);
        C360110DxO c360110DxO = (C360110DxO) this.LJ.getValue();
        if (c360110DxO != null) {
            iLJIIL = c360110DxO.LJIIL();
        } else {
            iLJIIL = 0;
        }
        int i = iLJJIJ - iLJIIL;
        CartParams cartParams = this.LIZ.LIZIZ.LJIIL;
        if (cartParams != null && (schemaParams = cartParams.getSchemaParams()) != null) {
            str3 = schemaParams.get("bottom_offset");
        } else {
            str3 = null;
        }
        int iLJIILJJIL = i - C337620D5h.LJIILJJIL(str3, 0);
        if (this.LIZIZ.compareAndSet(false, true)) {
            C361060Dyv c361060Dyv = (C361060Dyv) this.LIZJ.getValue();
            if (c361060Dyv != null) {
                if (!zBooleanValue) {
                    FrameLayout frameLayout = c361060Dyv.LIZIZ;
                    if (frameLayout != null) {
                        parent = frameLayout.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        Integer numValueOf = Integer.valueOf(viewGroup.indexOfChild(c361060Dyv.LIZIZ));
                        if (numValueOf != null) {
                            int iIntValue2 = numValueOf.intValue();
                            if (numValueOf.intValue() != -1) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, iIntValue2);
                            }
                        }
                        if (viewGroup != null) {
                            viewGroup.addView(c361060Dyv.LIZIZ);
                        }
                    }
                }
                FrameLayout frameLayout2 = c361060Dyv.LIZIZ;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        C360110DxO c360110DxO2 = (C360110DxO) c361060Dyv.LIZLLL.getValue();
                        if (c360110DxO2 != null) {
                            iLIZIZ = c360110DxO2.LJIIL();
                        } else {
                            iLIZIZ = C357840Dtj.LIZIZ(64);
                        }
                        marginLayoutParams.bottomMargin = iLIZIZ;
                    }
                }
            }
            Boolean bool2 = Boolean.TRUE;
            Boolean bool3 = Boolean.FALSE;
            C361570Dzk c361570Dzk = new C361570Dzk(str2, str2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", String.valueOf(str)), TuplesKt.to("is_hybrid", bool2), TuplesKt.to("type", "popup"), TuplesKt.to("action_type", "bottom"), TuplesKt.to("enable_pull_up", bool3), TuplesKt.to("height", Integer.valueOf(iLJIILJJIL)), TuplesKt.to("mask_color", 1711276032), TuplesKt.to("has_mask", bool2), TuplesKt.to("allow_close_by_touch_mask", bool2), TuplesKt.to("hide_able", bool2), TuplesKt.to("disable_drag_down", bool2), TuplesKt.to("render_safe_area", bool3)));
            C361060Dyv c361060Dyv2 = (C361060Dyv) this.LIZJ.getValue();
            if (c361060Dyv2 != null && (popupLayerLJIIL2 = c361060Dyv2.LJIIL()) != null) {
                popupLayerLJIIL2.LJI(c361570Dzk, new ALambdaS480S0200000_7(this, input, 137));
            }
            chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            return;
        }
        C361060Dyv c361060Dyv3 = (C361060Dyv) this.LIZJ.getValue();
        if (c361060Dyv3 != null && (popupLayerLJIIL = c361060Dyv3.LJIIL()) != null) {
            popupLayerLJIIL.dismiss(str2);
        }
        C361060Dyv c361060Dyv4 = (C361060Dyv) this.LIZJ.getValue();
        if (c361060Dyv4 != null) {
            c361060Dyv4.LJIILIIL();
        }
        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
    }
}
