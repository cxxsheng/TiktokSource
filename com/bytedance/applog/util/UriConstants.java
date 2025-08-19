package com.bytedance.applog.util;

import X.C0IBU;
import X.C21659119is;
import X.C21659219it;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class UriConstants {
    public static final C21659119is LIZ;

    static {
        C21659219it c21659219it = new C21659219it();
        c21659219it.LJ = C0IBU.g;
        c21659219it.LIZ = new String[]{"https://log.zijieapi.com/service/2/app_log/", "https://applog.zijieapi.com/service/2/app_log/"};
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://log.zijieapi.com");
        sb.append("/service/2/app_log_monitor/");
        c21659219it.LIZLLL = StringBuilderCache.release(sb);
        c21659219it.LIZIZ = new String[]{"https://rtlog.zijieapi.com/service/2/app_log/"};
        c21659219it.LIZJ = "https://log.zijieapi.com/service/2/log_settings/";
        LIZ = new C21659119is(c21659219it);
    }
}
