package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C1027160cj9;
import X.C776770USi;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes18.dex */
public /* synthetic */ class ShopFeedsAnchor$shopAnchorOverFlowFixers$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ShopFeedsAnchor$shopAnchorOverFlowFixers$1(Object obj) {
        super(0, obj, ShopFeedsAnchor.class, "fixByTitleReplace", "fixByTitleReplace()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        C776770USi c776770USiLIZJ;
        ShopFeedsAnchor shopFeedsAnchor = (ShopFeedsAnchor) this.receiver;
        C1027160cj9 c1027160cj9 = shopFeedsAnchor.G;
        boolean zLJJIIJ = false;
        if (c1027160cj9 != null && (c776770USiLIZJ = c1027160cj9.LIZJ()) != null && c776770USiLIZJ.LIZJ() == 1) {
            TextView textView = (TextView) shopFeedsAnchor.f9050Y.getValue();
            if (textView != null) {
                textView.setText("视频同款");
            }
            zLJJIIJ = shopFeedsAnchor.LJJIIJ();
        }
        return Boolean.valueOf(zLJJIIJ);
    }
}
