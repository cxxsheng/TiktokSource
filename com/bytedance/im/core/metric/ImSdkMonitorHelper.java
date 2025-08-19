package com.bytedance.im.core.metric;

import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ImSdkMonitorHelper extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImSdkMonitorHelper(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void g3(String event, JSONObject data, boolean z) {
        IImSDKMonitor iImSDKMonitor;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if ((z || new SecureRandom().nextDouble() < getIMClient().getOptions().defaultApplogRate) && (iImSDKMonitor = this.imSdkContext.LJFF) != null) {
            iImSDKMonitor.monitorTeaEvent(event, data);
        }
        IImSDKMonitor iImSDKMonitor2 = this.imSdkContext.LJFF;
        if (iImSDKMonitor2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorTeaEvent() called with: event = ");
            sb.append(event);
            sb.append(", data = ");
            sb.append(data);
            iImSDKMonitor2.alogi("imsdk", StringBuilderCache.release(sb), null);
        }
    }
}
