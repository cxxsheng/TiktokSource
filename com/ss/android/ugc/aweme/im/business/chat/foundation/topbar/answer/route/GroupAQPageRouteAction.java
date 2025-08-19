package com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.answer.route;

import X.C1740710vI2;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes54.dex */
public final class GroupAQPageRouteAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f113aea);
        return Boolean.TRUE;
    }
}
