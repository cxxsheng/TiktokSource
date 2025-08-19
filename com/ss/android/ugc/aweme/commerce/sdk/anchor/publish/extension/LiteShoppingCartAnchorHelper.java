package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C1028840clr;
import X.InterfaceC21598119Xs;
import com.ss.android.ugc.aweme.downgradeimpl.ShoppingAnchorServiceDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public final class LiteShoppingCartAnchorHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiteShoppingCartAnchorHelper$shoppingAnchorService$2) new Function0<IShoppingAnchorService>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.LiteShoppingCartAnchorHelper$shoppingAnchorService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IShoppingAnchorService invoke() {
            return ShoppingAnchorServiceDowngradeImpl.LJIIL();
        }
    });
    public InterfaceC21598119Xs LIZIZ;

    public final IShoppingAnchorService LIZIZ() {
        return (IShoppingAnchorService) this.LIZ.getValue();
    }

    public final C1028840clr LIZ(Aweme aweme, String str) {
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ = LIZIZ();
        if (iShoppingAnchorServiceLIZIZ != null) {
            if (aweme != null) {
                aweme.getAid();
            }
            iShoppingAnchorServiceLIZIZ.getCardInfo();
            return null;
        }
        return null;
    }
}
