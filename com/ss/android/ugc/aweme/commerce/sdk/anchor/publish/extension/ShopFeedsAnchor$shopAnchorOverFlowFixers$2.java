package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C1027160cj9;
import X.C776770USi;
import android.view.View;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes18.dex */
public /* synthetic */ class ShopFeedsAnchor$shopAnchorOverFlowFixers$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ShopFeedsAnchor$shopAnchorOverFlowFixers$2(Object obj) {
        super(0, obj, ShopFeedsAnchor.class, "fixByMoveToSecondLine", "fixByMoveToSecondLine()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        C776770USi c776770USiLIZJ;
        String strLIZIZ;
        ShopFeedsAnchor shopFeedsAnchor = (ShopFeedsAnchor) this.receiver;
        C1027160cj9 c1027160cj9 = shopFeedsAnchor.G;
        boolean zLJJIIJ = false;
        if (c1027160cj9 != null && (c776770USiLIZJ = c1027160cj9.LIZJ()) != null && c776770USiLIZJ.LIZ() == 1) {
            View view = shopFeedsAnchor.f9049X;
            if (view != null) {
                view.setVisibility(8);
            }
            ShopAnchorInfoExtra shopAnchorInfoExtra = shopFeedsAnchor.F;
            if (shopAnchorInfoExtra != null) {
                C1027160cj9 c1027160cj92 = shopFeedsAnchor.G;
                if (c1027160cj92 != null) {
                    strLIZIZ = c1027160cj92.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                shopAnchorInfoExtra.LJIILL = strLIZIZ;
            }
            zLJJIIJ = shopFeedsAnchor.LJJIIJ();
        }
        return Boolean.valueOf(zLJJIIJ);
    }
}
