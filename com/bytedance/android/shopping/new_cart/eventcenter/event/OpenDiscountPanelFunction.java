package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C360150DxS;
import X.C360930Dyi;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OpenDiscountPanelFunction extends AbsASyncHandleFunction {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public OpenDiscountPanelFunction(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 710));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 709));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 711));
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Object obj;
        Boolean bool;
        String str;
        LinearLayout linearLayout;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        AtomicBoolean atomicBoolean;
        LinearLayout linearLayout2;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("use_new_panel");
        } else {
            obj = null;
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
            CartPageCallBackComponent cartPageCallBackComponent = (CartPageCallBackComponent) this.LIZIZ.getValue();
            if (cartPageCallBackComponent != null && (atomicBoolean = cartPageCallBackComponent.LJFF) != null && atomicBoolean.get()) {
                CartBodyComponent cartBodyComponent = (CartBodyComponent) this.LIZJ.getValue();
                if (cartBodyComponent != null && (cartLinkedScrollViewV2LJIILJJIL2 = cartBodyComponent.LJIILJJIL()) != null) {
                    AccessibilityUtil.LIZ(cartLinkedScrollViewV2LJIILJJIL2, true);
                }
                C360150DxS c360150DxS = (C360150DxS) this.LIZLLL.getValue();
                if (c360150DxS != null && (linearLayout2 = c360150DxS.LIZIZ) != null) {
                    AccessibilityUtil.LIZ(linearLayout2, true);
                }
                str = "popDiscountPopup";
            } else {
                CartBodyComponent cartBodyComponent2 = (CartBodyComponent) this.LIZJ.getValue();
                if (cartBodyComponent2 != null && (cartLinkedScrollViewV2LJIILJJIL = cartBodyComponent2.LJIILJJIL()) != null) {
                    AccessibilityUtil.LIZ(cartLinkedScrollViewV2LJIILJJIL, false);
                }
                C360150DxS c360150DxS2 = (C360150DxS) this.LIZLLL.getValue();
                if (c360150DxS2 != null && (linearLayout = c360150DxS2.LIZIZ) != null) {
                    AccessibilityUtil.LIZ(linearLayout, false);
                }
                str = "pushDiscountPopup";
            }
            YaTaInstance yaTaInstanceInvoke = this.LIZ.LIZIZ.LIZ.invoke();
            yaTaInstanceInvoke.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstanceInvoke, null, input.LJIJJ(), str, null, "OpenDiscountPanelFunction"));
            chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            return;
        }
        chainNextCallback.invoke(C0E67.LIZ(false, false, "use_old_panel", null, null, 57));
    }
}
