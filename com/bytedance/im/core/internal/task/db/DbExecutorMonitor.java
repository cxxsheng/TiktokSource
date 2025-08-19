package com.bytedance.im.core.internal.task.db;

import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.exp.ImSdkDbTaskManagerAB;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbExecutorMonitor extends MultiInstanceBaseObject implements Handler.Callback {
    public volatile boolean a;
    public final ConcurrentHashMap<Long, DbMonitorTask<?>> b;
    public long c;
    public final Lazy d;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3() {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.task.db.DbExecutorMonitor.g3():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbExecutorMonitor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ConcurrentHashMap<>();
        this.c = -1L;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 73));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            boolean z = true;
            if (msg.what == 1) {
                try {
                    g3();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.ta.db.DbExecutorMonitor", "com_bytedance_im_core_internal_task_db_DbExecutorMonitor_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    loge("DbTask monitor error", e);
                    Handler handler = (Handler) this.d.getValue();
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 60000L);
                    }
                }
            } else {
                z = false;
            }
            return z;
        } finally {
            StackCarrier.restore();
        }
    }

    public final void h3(DbMonitorTask<?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.LIZIZ() > 500 || task.LIZ() > 500 || this.imSdkContext.getOptions().debuggable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DbTask end ");
            sb.append(task);
            logi(StringBuilderCache.release(sb));
        }
        if (ImSdkDbTaskManagerAB.LIZIZ(this.imSdkContext)) {
            this.b.remove(Long.valueOf(task.f));
        }
    }
}
