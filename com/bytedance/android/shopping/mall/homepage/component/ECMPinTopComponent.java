package com.bytedance.android.shopping.mall.homepage.component;

import X.C0CXR;
import X.C583180MnJ;
import X.C615020NxZ;
import X.InterfaceC584220Moz;
import android.os.Bundle;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMPinTopComponent extends C583180MnJ implements InterfaceC584220Moz {
    public ECMPinTopComponent$addGuideBenefitListener$1 b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(305));

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onDestroy() {
        ECMPinTopComponent$addGuideBenefitListener$1 eCMPinTopComponent$addGuideBenefitListener$1 = this.b;
        if (eCMPinTopComponent$addGuideBenefitListener$1 != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.event.mallTriggerPitayaTopGuideBenefit", eCMPinTopComponent$addGuideBenefitListener$1);
        }
        ((List) this.c.getValue()).clear();
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onCreate(Bundle bundle) {
        C615020NxZ.LIZ(InterfaceC584220Moz.class, this, LJIIL());
    }

    @Override // X.InterfaceC584220Moz
    public final void el(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.mallTriggerPitayaTopGuide", LJIILIIL().LJIILLIIL(), params, false, false));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber, com.bytedance.android.shopping.mall.homepage.component.ECMPinTopComponent$addGuideBenefitListener$1] */
    @Override // X.InterfaceC584220Moz
    public final void n4(C0CXR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((List) this.c.getValue()).contains(listener)) {
            ((List) this.c.getValue()).add(listener);
        }
        if (this.b == null) {
            ?? r2 = new ECJsEventSubscriber() { // from class: com.bytedance.android.shopping.mall.homepage.component.ECMPinTopComponent$addGuideBenefitListener$1
                @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
                public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    ECHybridExtensionsKt.LIZIZ(new ALambdaS532S0200000_7(this.LIZ, jsEvent, 114));
                }
            };
            ECEventCenter.registerJsEventSubscriber$default("ec.event.mallTriggerPitayaTopGuideBenefit", r2, LJIILIIL().LJIILLIIL(), 0L, null, 24, null);
            this.b = r2;
        }
    }
}
