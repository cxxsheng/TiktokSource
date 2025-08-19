package com.ss.android.ugc.aweme.lego.component;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultInterceptor implements LegoInterceptor {
    public final MetricsLogger<LegoResult> logger;
    public ThreadLocal<LegoResult> processLocal = new ThreadLocal<LegoResult>() { // from class: com.ss.android.ugc.aweme.lego.component.DefaultInterceptor$processLocal$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public LegoResult initialValue() {
            LegoResult legoResult = new LegoResult();
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            legoResult.setThreadID(threadCurrentThread.getId());
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            legoResult.setThreadName(name);
            return legoResult;
        }
    };

    @Override // com.ss.android.ugc.aweme.lego.common.LegoInterceptor
    public void error(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final MetricsLogger<LegoResult> getLogger() {
        return this.logger;
    }

    public final ThreadLocal<LegoResult> getProcessLocal() {
        return this.processLocal;
    }

    public final void setProcessLocal(ThreadLocal<LegoResult> threadLocal) {
        Intrinsics.checkNotNullParameter(threadLocal, "<set-?>");
        this.processLocal = threadLocal;
    }

    public DefaultInterceptor(MetricsLogger<LegoResult> metricsLogger) {
        this.logger = metricsLogger;
    }

    @Override // com.ss.android.ugc.aweme.lego.common.LegoInterceptor
    public void end(LegoComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        LegoResult legoResult = this.processLocal.get();
        if (legoResult == null) {
            return;
        }
        legoResult.setEnd(SystemClock.uptimeMillis());
        MetricsLogger<LegoResult> metricsLogger = this.logger;
        if (metricsLogger != null) {
            metricsLogger.end(legoResult);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.common.LegoInterceptor
    public void begin(LegoComponent component) {
        String strRelease;
        Intrinsics.checkNotNullParameter(component, "component");
        LegoResult legoResult = this.processLocal.get();
        if (legoResult == null) {
            return;
        }
        legoResult.setStart(SystemClock.uptimeMillis());
        String strKey = component.key();
        boolean z = component instanceof LegoTask;
        String strRelease2 = "";
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task_");
            sb.append(strKey);
            strRelease = StringBuilderCache.release(sb);
        } else if (component instanceof LegoInflate) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inflate_");
            sb2.append(strKey);
            strRelease = StringBuilderCache.release(sb2);
        } else if (component instanceof LegoRequest) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("request_");
            sb3.append(strKey);
            strRelease = StringBuilderCache.release(sb3);
        } else if (!(component instanceof LegoService)) {
            strRelease = "";
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("service_");
            sb4.append(strKey);
            strRelease = StringBuilderCache.release(sb4);
        }
        legoResult.setComponentName(strRelease);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("main_");
            sb5.append(strRelease);
            legoResult.setComponentName(StringBuilderCache.release(sb5));
        }
        if (Lego.INSTANCE.isDebug()) {
            if (z) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("TASK_");
                sb6.append(((LegoTask) component).type().name());
                strRelease2 = StringBuilderCache.release(sb6);
            } else if (component instanceof LegoInflate) {
                strRelease2 = "INFLATE";
            } else if (component instanceof LegoRequest) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("REQUEST_");
                sb7.append(((LegoRequest) component).type().name());
                strRelease2 = StringBuilderCache.release(sb7);
            } else if (component instanceof LegoService) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("SERVICE_");
                sb8.append(((LegoService) component).type().name());
                strRelease2 = StringBuilderCache.release(sb8);
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("begin{");
            sb9.append(component.getScheduleType().name());
            sb9.append("}: ");
            sb9.append(legoResult.getComponentName());
            sb9.append(", ");
            sb9.append(strRelease2);
            sb9.append(", thread(");
            sb9.append(legoResult.getThreadName());
            sb9.append("), process(");
            sb9.append(legoResult.getProcessName());
            sb9.append("), ");
            sb9.append(component);
            StringBuilderCache.release(sb9);
        } else {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("begin{");
            sb10.append(component.getScheduleType().name());
            sb10.append("}: ");
            sb10.append(legoResult.getComponentName());
            sb10.append(", thread(");
            sb10.append(legoResult.getThreadName());
            sb10.append("), process(");
            sb10.append(legoResult.getProcessName());
            sb10.append("), ");
            sb10.append(component);
            StringBuilderCache.release(sb10);
        }
        MetricsLogger<LegoResult> metricsLogger = this.logger;
        if (metricsLogger != null) {
            metricsLogger.start(legoResult);
        }
    }
}
