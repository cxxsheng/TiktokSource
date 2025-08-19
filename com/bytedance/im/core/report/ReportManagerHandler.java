package com.bytedance.im.core.report;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes37.dex */
public class ReportManagerHandler extends MultiInstanceBaseObject {
    public volatile TransmitHandler a;
    public final Handler.Callback b;

    public final Handler g3() {
        Looper looperI3;
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null && (looperI3 = getExecutorFactory().i3()) != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(looperI3, this.b);
                    QmiHandler.setName2(transmitHandler, "ReportManagerHandler_createHandler_mHandler");
                    this.a = transmitHandler;
                }
            }
        }
        return this.a;
    }

    public ReportManagerHandler(IMSdkContext iMSdkContext, Handler.Callback callback) {
        super(iMSdkContext);
        this.b = callback;
    }
}
