package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C360930Dyi;
import X.C361060Dyv;
import com.bytedance.android.shopping.yata.biz.popup.PopupLayer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SelfCartCloseHybridPopupView extends C0E64 {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;

    public SelfCartCloseHybridPopupView(C360930Dyi cartObjectContainer) {
        Intrinsics.checkNotNullParameter(cartObjectContainer, "cartObjectContainer");
        this.LIZ = cartObjectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 714));
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Object obj;
        String str;
        Boolean boolValueOf;
        C361060Dyv c361060Dyv;
        PopupLayer popupLayerLJIIL;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("popup_code");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                C361060Dyv c361060Dyv2 = (C361060Dyv) this.LIZIZ.getValue();
                if (c361060Dyv2 != null && (popupLayerLJIIL = c361060Dyv2.LJIIL()) != null) {
                    boolValueOf = Boolean.valueOf(popupLayerLJIIL.dismiss(str2));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (c361060Dyv = (C361060Dyv) this.LIZIZ.getValue()) != null) {
                    c361060Dyv.LJIILIIL();
                }
            }
            return C0E67.LIZJ(false, null, null, 7);
        }
        return C0E67.LIZ(false, false, "popup code is null", null, null, 57);
    }
}
