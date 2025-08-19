package com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.open;

import X.C1554600qRr;
import X.C1558850qYi;
import X.C1558860qYj;
import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.ALambdaS968S0100000_31;

/* loaded from: classes26.dex */
public final class EcomSubHandler extends AbsAdRouterHandler {
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJJIIZI;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        if (this.LIZIZ.LIZ.LJIILJJIL != 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        Object brandCoupon;
        String strLJIIIIZZ = LJIIIIZZ();
        Uri uri = Uri.parse(strLJIIIIZZ);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ.LIZ.LIZ);
        if (awemeRawAdLIZIZ == null || (brandCoupon = awemeRawAdLIZIZ.getBrandCoupon()) == null) {
            brandCoupon = this.LIZIZ.LIZJ.LJII;
        }
        Context contextLJFF = LJFF();
        C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
        C1558860qYj c1558860qYj = new C1558860qYj(contextLJFF, c1558850qYi.LIZ, strLJIIIIZZ, uri, String.valueOf(c1558850qYi.LIZIZ), this.LIZIZ.LIZ.LIZJ, brandCoupon, LJ(), this.LIZIZ.LIZ.LJIIJJI, new ALambdaS968S0100000_31(this, 16));
        C1554600qRr c1554600qRr = this.LIZIZ.LIZJ;
        String strLJJIJLIJ = AdRouterHandlerDepend.INSTANCE.LJJIJLIJ(c1558860qYj);
        if (strLJJIJLIJ == null) {
            strLJJIJLIJ = "";
        }
        c1554600qRr.getClass();
        c1554600qRr.LIZ = strLJJIJLIJ;
        return false;
    }
}
