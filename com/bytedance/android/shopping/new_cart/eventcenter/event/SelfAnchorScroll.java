package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import X.C360930Dyi;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS37S2000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfAnchorScroll extends C0E64 {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;

    public SelfAnchorScroll(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 712));
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        String str3;
        CartBodyComponent cartBodyComponent;
        CartBodyComponent cartBodyComponent2;
        CartBodyComponent cartBodyComponent3;
        Object obj4;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("node_name");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (mapLJJII != null) {
            obj2 = mapLJJII.get("yata_key");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (mapLJJII != null) {
            obj3 = mapLJJII.get("position");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Lazy lazy = CartCommonLog.LIZ;
        CartCommonLog.LIZ("SelfAnchorScroll", new ALambdaS37S2000000_7(str, str2, 2));
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            List<C0E6Y> listLJIILLIIL = this.LIZ.LIZIZ.LIZ.invoke().LJIILLIIL("body");
            if (listLJIILLIIL != null) {
                Iterator<C0E6Y> it = listLJIILLIIL.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        C0E6Y next = it.next();
                        Lazy lazy2 = CartCommonLog.LIZ;
                        CartCommonLog.LIZ("SelfAnchorScroll", new ALambdaS838S0100000_7(next, 713));
                        if (Intrinsics.areEqual(next.LJIJ(), str)) {
                            Map<String, Object> mapLJIILLIIL = next.LJIILLIIL();
                            if (mapLJIILLIIL != null) {
                                obj4 = mapLJIILLIIL.get("yata_key");
                            } else {
                                obj4 = null;
                            }
                            if (Intrinsics.areEqual(String.valueOf(obj4), str2)) {
                                break;
                            }
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (str3 != null) {
                    int iHashCode = str3.hashCode();
                    if (iHashCode != -1383228885) {
                        if (iHashCode != -1364013995) {
                            if (iHashCode == 115029 && str3.equals("top") && (cartBodyComponent3 = (CartBodyComponent) this.LIZIZ.getValue()) != null) {
                                cartBodyComponent3.LJIILLIIL(i, ScrollMode.TOP);
                            }
                        } else if (str3.equals("center") && (cartBodyComponent2 = (CartBodyComponent) this.LIZIZ.getValue()) != null) {
                            cartBodyComponent2.LJIILLIIL(i, ScrollMode.CENTER);
                        }
                    } else if (str3.equals("bottom") && (cartBodyComponent = (CartBodyComponent) this.LIZIZ.getValue()) != null) {
                        cartBodyComponent.LJIILLIIL(i, ScrollMode.BOTTOM);
                    }
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
            return C0E67.LIZ(false, false, "anchor scroll error, no target node", null, null, 57);
        }
        return C0E67.LIZ(false, false, "anchor scroll error, no node name or yata key", null, null, 57);
    }
}
