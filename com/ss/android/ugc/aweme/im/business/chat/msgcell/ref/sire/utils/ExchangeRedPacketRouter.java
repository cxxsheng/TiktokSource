package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.utils;

import X.C1740710vI2;
import X.C2250591CwA;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes44.dex */
public final class ExchangeRedPacketRouter implements IRouteAction {
    public static final C2250591CwA Companion = new Object() { // from class: X.1CwA
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        DuxToast.showText(C1740710vI2.LIZJ(), "活动已结束");
        return null;
    }
}
