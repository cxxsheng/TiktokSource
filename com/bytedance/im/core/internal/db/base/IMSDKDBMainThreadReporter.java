package com.bytedance.im.core.internal.db.base;

import android.util.Log;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSDKDBMainThreadReporter extends MultiInstanceBaseObject {
    public final IMSdkContext a;

    public final void g3() {
        if (ThreadUtils.LIZIZ()) {
            float fUploadMainDBStackRate = getBridge().uploadMainDBStackRate();
            boolean zIsLocalTest = getBridge().isLocalTest();
            if (zIsLocalTest || IMMonitor.LIZIZ(this.a, "im_sdk_wcdb_used_in_main_thread", fUploadMainDBStackRate)) {
                final Error error = new Error("imsdk_db_in_main_thread");
                if (zIsLocalTest) {
                    getBridge().showMainThreadDBDebug(this.a.getContext(), error, "主线程数据库操作");
                }
                execute("report_main_db_stack", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.base.IMSDKDBMainThreadReporter$checkAndReport$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.a.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_sdk_wcdb_used_in_main_thread";
                        teaEventMonitorBuilder.LIZ("imsdk", "db");
                        teaEventMonitorBuilder.LIZ(Log.getStackTraceString(error), "error_stack");
                        teaEventMonitorBuilder.LJFF();
                        this.a.getBridge().reportException(error, "imsdk_db_in_main_thread");
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSDKDBMainThreadReporter(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
