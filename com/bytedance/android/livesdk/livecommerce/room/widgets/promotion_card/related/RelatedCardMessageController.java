package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related;

import X.C980220bVR;
import X.InterfaceC2346301Gm9;
import X.InterfaceC624410OUi;
import com.bytedance.android.livesdk.livecommerce.model.ProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RelatedCardMessageController implements InterfaceC624410OUi {
    public final InterfaceC2346301Gm9 LIZ;
    public final C980220bVR LIZIZ;

    public RelatedCardMessageController(InterfaceC2346301Gm9 relatedController) {
        Intrinsics.checkNotNullParameter(relatedController, "relatedController");
        this.LIZ = relatedController;
        this.LIZIZ = new C980220bVR();
    }

    @Override // X.InterfaceC624410OUi
    public final void LIZ(ProductRefreshMessage message) {
        ProductInfo productInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.e;
        if (i != 1) {
            if (i == 2 && (productInfo = message.g) != null) {
                this.LIZ.LIZJ(String.valueOf(message.b), productInfo);
                return;
            }
            return;
        }
        this.LIZIZ.LIZJ(String.valueOf(message.b), true, 0, new ALambdaS576S0200000_51(this, message, 32));
    }
}
