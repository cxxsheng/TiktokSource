package com.ss.android.ugc.aweme.transfer;

import X.C1271860j5p;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.router.IRouterSyncSecuidInvoker;
import java.util.List;

/* loaded from: classes21.dex */
public class RouterSyncSecuidLancet implements IRouterSyncSecuidInvoker {
    public static volatile RouterSyncSecuidLancet LIZ;

    public static RouterSyncSecuidLancet LIZJ() {
        if (LIZ == null) {
            synchronized (RouterSyncSecuidLancet.class) {
                if (LIZ == null) {
                    LIZ = new RouterSyncSecuidLancet();
                }
            }
        }
        return LIZ;
    }

    public static IRouterSyncSecuidInvoker LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRouterSyncSecuidInvoker.class, false);
        if (serviceFromMap != null) {
            return (IRouterSyncSecuidInvoker) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.router.IRouterSyncSecuidInvoker
    public final void LIZ(String str) {
        Uri uri;
        List<String> pathSegments;
        if (!TextUtils.isEmpty(str) && str.startsWith("aweme://user/profile/") && (pathSegments = (uri = Uri.parse(str)).getPathSegments()) != null && pathSegments.size() >= 2) {
            C1271860j5p.LIZLLL(uri, pathSegments.get(1), false);
        }
    }
}
