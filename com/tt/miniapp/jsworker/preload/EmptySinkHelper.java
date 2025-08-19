package com.tt.miniapp.jsworker.preload;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmptySinkHelper {
    public final long readEmptySinkALL(BdpHostResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            BdpResponseBody body = response.getBody();
            if (body != null) {
                long jContentLength = 0;
                while (body.read() != -1) {
                    jContentLength = body.contentLength();
                }
                return jContentLength;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.jsw.pre1.emp3", "reaempsin1all", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMarker exception: ");
            sb.append(e.getMessage());
            BdpLogger.e("EmptySinkHelper", StringBuilderCache.release(sb));
        }
        return 0L;
    }
}
