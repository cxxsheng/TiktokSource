package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConvExtCheckReportUtils extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvExtCheckReportUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(int i, String convId, String type) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(type, "type");
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "conv_ext_check_error";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "CODE");
        teaEventMonitorBuilder.LIZ(type, "type");
        teaEventMonitorBuilder.LIZ(convId, "conv_id");
        teaEventMonitorBuilder.LJFF();
    }
}
