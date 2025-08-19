package com.bytedance.im.core.metric;

import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class IMEventMonitorBuilder {
    public String LIZ;
    public String LIZIZ;
    public final HashMap<String, Object> LIZJ = new HashMap<>();
    public final HashMap<String, Object> LIZLLL = new HashMap<>();
    public final IMSdkContext LJ;

    public final void LIZ() {
        IMSdkContext imSdkContext = this.LJ;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        HashMap<String, Object> map = this.LIZJ;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        IMMonitor.LIZ.getClass();
        IImMonitor iImMonitor = IMMonitor.LIZIZ;
        if (iImMonitor != null) {
            iImMonitor.LIZLLL(str, str2, map);
        }
    }

    public static IMEventMonitorBuilder LIZIZ(IMSdkContext iMSdkContext) {
        return new IMEventMonitorBuilder(iMSdkContext);
    }

    public IMEventMonitorBuilder(IMSdkContext iMSdkContext) {
        this.LJ = iMSdkContext;
    }
}
