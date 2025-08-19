package com.ss.android.ugc.aweme.legoImp.task;

import X.C1250850iXw;
import X.C776740USf;
import X.C776750USg;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.EventBusMonitorTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.EventBusMonitor;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class EventBusMonitorTask implements LegoTask {
    public final WorkType a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return this.a;
    }

    public final Map<Integer, List<C1250850iXw>> LIZ() {
        return (Map) this.b.getValue();
    }

    public EventBusMonitorTask(WorkType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(745));
    }

    public static void LIZLLL(C1250850iXw c1250850iXw) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("\tat ");
        sb2.append(c1250850iXw.LIZIZ);
        sb.append(StringBuilderCache.release(sb2));
        sb.append("(");
        sb.append("");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
        sb.append(")\n");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        EventBody eventBodyWrapBlock = EventBody.wrapBlock(strRelease);
        eventBodyWrapBlock.addFilter("eventbus_subscriber_slow_invoke", "true");
        eventBodyWrapBlock.put("log_type", "eventbus_subscriber_slow_invoke");
        eventBodyWrapBlock.put("block_duration", Long.valueOf(c1250850iXw.LIZJ));
        EventUploadQueue.enqueue(eventBodyWrapBlock);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final C776740USf c776740USf;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c776740USf = C776750USg.LIZ;
            C776740USf c776740USf2 = (C776740USf) settingsManager.getValueSafely("eventbus_post_monitor", C776740USf.class, c776740USf);
            if (c776740USf2 != null) {
                c776740USf = c776740USf2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.eve19", "gepomo", "java/lang/Exception", ProfileManager.VERSION);
            c776740USf = C776750USg.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(c776740USf.LIZ());
        sb.append(",postCostLimit:");
        sb.append(c776740USf.LIZLLL());
        sb.append(",methodCallCostLimit:");
        sb.append(c776740USf.LIZIZ());
        CrashlyticsWrapper.log("EventBusMonitorTask", StringBuilderCache.release(sb));
        if (!c776740USf.LIZ()) {
            return;
        }
        EventBusMonitor eventBusMonitor = new EventBusMonitor() { // from class: X.0iXv
            @Override // org.greenrobot.eventbus.EventBusMonitor
            public final void onRegisterTimeOut(Class<?> cls, long j) throws JSONException {
                if (cls != null) {
                    EventBusMonitorTask eventBusMonitorTask = this.LIZ;
                    if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        return;
                    }
                    StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                    Intrinsics.checkNotNull(stackTrace);
                    if (stackTrace.length != 0) {
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(cls.getCanonicalName());
                            sb2.append('\n');
                            eventBusMonitorTask.getClass();
                            sb2.append(EventBusMonitorTask.LIZJ(stackTrace));
                            EventBody eventBodyWrapBlock = EventBody.wrapBlock(StringBuilderCache.release(sb2));
                            eventBodyWrapBlock.addFilter("eventbus_slow_register", "true");
                            eventBodyWrapBlock.put("log_type", "eventbus_slow_register");
                            eventBodyWrapBlock.put("block_duration", Long.valueOf(j));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(cls.getClass().getCanonicalName());
                            sb3.append('\n');
                            eventBodyWrapBlock.addCustom("subscriber_class", StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(j);
                            sb4.append('\n');
                            eventBodyWrapBlock.addCustom("register_cost", StringBuilderCache.release(sb4));
                            EventUploadQueue.enqueue(eventBodyWrapBlock);
                        } catch (IllegalArgumentException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.EventBusMonitorTask$run$monitor$1", "onRegisterTimeOut", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("EventBusMonitorTask", "EventBusMonitor report error");
                        }
                    }
                }
            }

            @Override // org.greenrobot.eventbus.EventBusMonitor
            public final void onMethodCallTimeOut(Object obj, Method method, long j) {
                String string;
                String canonicalName;
                Class<?> declaringClass;
                if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                    return;
                }
                EventBusMonitorTask eventBusMonitorTask = this.LIZ;
                Boolean boolValueOf = null;
                String name = null;
                boolValueOf = null;
                if (obj != null) {
                    try {
                        if (!eventBusMonitorTask.LIZ().containsKey(Integer.valueOf(obj.hashCode()))) {
                            eventBusMonitorTask.LIZ().put(Integer.valueOf(obj.hashCode()), new ArrayList());
                        }
                        List<C1250850iXw> list = eventBusMonitorTask.LIZ().get(Integer.valueOf(obj.hashCode()));
                        if (list != null) {
                            if (method == null || (string = method.toString()) == null) {
                                string = "";
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            if (method != null && (declaringClass = method.getDeclaringClass()) != null) {
                                canonicalName = declaringClass.getCanonicalName();
                            } else {
                                canonicalName = null;
                            }
                            sb2.append(canonicalName);
                            sb2.append('.');
                            if (method != null) {
                                name = method.getName();
                            }
                            sb2.append(name);
                            boolValueOf = Boolean.valueOf(list.add(new C1250850iXw(string, StringBuilderCache.release(sb2), j)));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.EventBusMonitorTask$run$monitor$1", "onMethodCallTimeOut", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Result.m1866constructorimpl(boolValueOf);
            }

            @Override // org.greenrobot.eventbus.EventBusMonitor
            public final void onPostTimeOut(Object obj, int i, long j) throws JSONException {
                StackTraceElement[] stackTrace;
                if (obj != null) {
                    EventBusMonitorTask eventBusMonitorTask = this.LIZ;
                    C776740USf c776740USf3 = c776740USf;
                    if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) && (stackTrace = ThreadMethodProxy.currentThread().getStackTrace()) != null && stackTrace.length != 0) {
                        try {
                            eventBusMonitorTask.getClass();
                            EventBody eventBodyWrapBlock = EventBody.wrapBlock(EventBusMonitorTask.LIZJ(stackTrace));
                            eventBodyWrapBlock.addFilter("eventbus_slow_post", "true");
                            eventBodyWrapBlock.put("log_type", "eventbus_slow_post");
                            eventBodyWrapBlock.put("block_duration", Long.valueOf(j));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(obj.getClass().getCanonicalName());
                            sb2.append('\n');
                            eventBodyWrapBlock.addCustom("post_event_type", StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(i);
                            sb3.append('\n');
                            eventBodyWrapBlock.addCustom("subscriber_count", StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(j);
                            sb4.append('\n');
                            eventBodyWrapBlock.addCustom("post_cost", StringBuilderCache.release(sb4));
                            StringBuilder sb5 = new StringBuilder();
                            List<C1250850iXw> list = eventBusMonitorTask.LIZ().get(Integer.valueOf(obj.hashCode()));
                            if (list != null) {
                                for (C1250850iXw c1250850iXw : list) {
                                    sb5.append(c1250850iXw.toString());
                                    sb5.append("\n");
                                    if (c1250850iXw.LIZJ >= c776740USf3.LIZIZ() * 2) {
                                        EventBusMonitorTask.LIZLLL(c1250850iXw);
                                    }
                                }
                            }
                            eventBodyWrapBlock.addCustom("subscriber_msg", sb5.toString());
                            eventBusMonitorTask.LIZ().remove(Integer.valueOf(obj.hashCode()));
                            if (eventBusMonitorTask.LIZ().size() > 10) {
                                eventBusMonitorTask.LIZ().clear();
                            }
                            EventUploadQueue.enqueue(eventBodyWrapBlock);
                        } catch (IllegalArgumentException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.EventBusMonitorTask$run$monitor$1", "onPostTimeOut", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("EventBusMonitorTask", "EventBusMonitor report error");
                        }
                    }
                }
            }
        };
        eventBusMonitor.postOutTime = c776740USf.LIZLLL();
        eventBusMonitor.methodOutTime = 1L;
        EventBus.MONITOR = eventBusMonitor;
    }

    public static String LIZJ(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length == 0) {
            "stackTraceElements must not be null or empty".toString();
            throw new IllegalArgumentException("stackTraceElements must not be null or empty");
        }
        StringBuilder sb = new StringBuilder(stackTraceElementArr.length * 30);
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length && i <= 40; i++) {
            if (i >= 5) {
                String className = stackTraceElementArr[i].getClassName();
                if (!TextUtils.equals("org.greenrobot.eventbus.EventBus", className) && !TextUtils.equals("com.ss.android.ugc.aweme.utils.EventBusWrapper", className)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("\tat ");
                    sb2.append(className);
                    sb.append(StringBuilderCache.release(sb2));
                    sb.append(".");
                    sb.append(stackTraceElementArr[i].getMethodName());
                    sb.append("(");
                    sb.append(stackTraceElementArr[i].getFileName());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(stackTraceElementArr[i].getLineNumber());
                    sb.append(")\n");
                }
            }
        }
        return sb.toString();
    }
}
