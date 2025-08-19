package com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.open;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class SslLocalAwemeSubHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 352));

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJJIJIIJI;
    }

    public final String LJIIJJI() {
        return (String) this.LJJLIIIJJI.getValue();
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        if (TextUtils.isEmpty(LJIIJJI())) {
            return false;
        }
        if (!TextUtils.equals("sslocal", LJIIJJI()) && !TextUtils.equals("localsdk", LJIIJJI()) && !TextUtils.equals("aweme", LJIIJJI())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    @Override // X.InterfaceC1557670qWo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.open.SslLocalAwemeSubHandler.LIZ():boolean");
    }
}
