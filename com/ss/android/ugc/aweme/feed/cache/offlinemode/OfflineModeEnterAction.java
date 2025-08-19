package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.C0WDY;
import X.C20187213s3;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class OfflineModeEnterAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        if (bundle != null) {
            string = bundle.getString("enter_from");
        } else {
            string = null;
        }
        OfflineReportEvent.LJJJZ = string;
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        C20187213s3.LJIIIIZZ(new WeakReference(context));
        C0WDY.LIZ(false);
        return null;
    }
}
