package com.ss.android.ugc.aweme.huolongguo.redpacket.router;

import X.C0FRU;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.agilelogger.ALog;

/* loaded from: classes54.dex */
public final class HuolongguoRedPacketRouteAction implements IRouteAction {
    public static final C0FRU Companion = new Object() { // from class: X.0FRU
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open, url=");
        sb.append(str);
        ALog.i("HuolongguoRedPacketRouteAction", StringBuilderCache.release(sb));
        if (context != null) {
            DuxToast.showText(context, "活动已结束");
        }
        return 0;
    }
}
