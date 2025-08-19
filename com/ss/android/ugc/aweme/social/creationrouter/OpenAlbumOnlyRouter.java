package com.ss.android.ugc.aweme.social.creationrouter;

import X.C0LBV;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C434060GtN;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.ugc.aweme.creation.BizData;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class OpenAlbumOnlyRouter implements C0LBV {
    @Override // X.C0LBV
    public final boolean LIZ(Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        return true;
    }

    @Override // X.C0LBV
    public final boolean LIZIZ(Creation creation) {
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        Boolean onlyOpenAlbum;
        Intrinsics.checkNotNullParameter(creation, "creation");
        BizData bizData = creation.getBizData();
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null && (onlyOpenAlbum = mainShootBizData.getOnlyOpenAlbum()) != null) {
            return onlyOpenAlbum.booleanValue();
        }
        return false;
    }

    @Override // X.C0LBV
    public final void LIZJ(Activity activity, Creation creation) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, "", "record", 8)), new ALambdaS283S0300000_9(this, activity, creation, 16));
            c420420GTt.LIZ();
            return;
        }
        C434060GtN.LIZ(activity, new OpenAlbumOnlyRouter$startChooseMedia$1(creation, activity));
    }
}
