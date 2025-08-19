package com.ss.android.ugc.aweme.legoImp.task;

import X.AbstractC1254960ieZ;
import X.C1882170yyC;
import X.C1882180yyD;
import X.C1882270yyM;
import X.InterfaceC1882340yyT;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.powerpreload.PreloadProxy;
import com.bytedance.ies.powerpreload.outer.PreloadInitConfig;
import com.bytedance.ies.powerpreload.task.TaskTraceMetric;
import com.bytedance.ies.powerpreload.trigger.Trigger;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InitPreloadTask implements LegoTask {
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
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.IDLE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        PreloadInitConfig.Builder builder = new PreloadInitConfig.Builder(application);
        builder.LIZJ = AFLambdaS306S0000000_10.get$arr$(225);
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin, "getService(...)");
        builder.LIZIZ.LIZ = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin;
        builder.LIZ = false;
        builder.LIZLLL.put(Single.class, new InterfaceC1882340yyT<Single<?>>() { // from class: X.0yyX
            @Override // X.InterfaceC1882340yyT
            public final void LIZ(Single<?> single) {
                Single<?> trigger = single;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                trigger.observeOn(Schedulers.from(ThreadPoolHelper.getIOExecutor())).subscribe();
            }
        });
        builder.LIZLLL.put(Future.class, new InterfaceC1882340yyT<Future<?>>() { // from class: X.0yyW
            @Override // X.InterfaceC1882340yyT
            public final void LIZ(Future<?> future) throws ExecutionException, InterruptedException {
                Future<?> trigger = future;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                trigger.get();
            }
        });
        C1882180yyD c1882180yyD = C1882170yyC.LIZJ;
        PreloadInitConfig preloadInitConfigLIZ = builder.LIZ();
        c1882180yyD.getClass();
        C1882180yyD.LIZ(preloadInitConfigLIZ);
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        C1882270yyM c1882270yyM = new AbstractC1254960ieZ() { // from class: X.0yyM
            @Override // X.AbstractC1254960ieZ
            public final String LIZ() {
                return "startActivity";
            }

            @Override // X.AbstractC1254960ieZ
            public final void LIZIZ(Object target, Method method, Object[] objArr, Object obj) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // X.AbstractC1254960ieZ
            public final void LIZJ(Object obj, Method method, Object[] objArr) throws Exception {
                Intent intent;
                if (objArr == null) {
                    return;
                }
                Iterator it = ArrayIteratorKt.iterator(objArr);
                while (it.hasNext()) {
                    Object next = it.next();
                    String className = null;
                    if ((next instanceof Intent) && (intent = (Intent) next) != null) {
                        C1882180yyD c1882180yyD2 = C1882170yyC.LIZJ;
                        c1882180yyD2.getClass();
                        C1882170yyC c1882170yyC = C1882170yyC.LIZIZ;
                        if (c1882170yyC == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("instance");
                        }
                        C1882320yyR c1882320yyR = ((Trigger) c1882170yyC.LIZ.getValue()).LIZ;
                        c1882320yyR.getClass();
                        c1882180yyD2.getClass();
                        if (C1882170yyC.LIZIZ != null) {
                            Uri data = intent.getData();
                            ComponentName component = intent.getComponent();
                            if (component != null) {
                                className = component.getClassName();
                            }
                            if (data != null && className != null && !data.isOpaque()) {
                                String string = data.toString();
                                Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
                                Uri uri = Uri.parse(string);
                                String strStringPlus = Intrinsics.stringPlus(uri.getAuthority(), uri.getPath());
                                Iterator<C1882240yyJ> it2 = C2405111Iyo.LIZ.iterator();
                                while (it2.hasNext()) {
                                    C1882240yyJ next2 = it2.next();
                                    Iterator<T> it3 = next2.LJ.iterator();
                                    while (it3.hasNext()) {
                                        Uri uri2 = Uri.parse((String) it3.next());
                                        if (Intrinsics.areEqual(strStringPlus, Intrinsics.stringPlus(uri2.getAuthority(), uri2.getPath()))) {
                                            C1882240yyJ c1882240yyJ = new C1882240yyJ(next2.LIZLLL, next2.LJ, next2.LJFF, next2.LJI);
                                            if (Intrinsics.areEqual(c1882240yyJ.LJFF, className)) {
                                                try {
                                                    LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
                                                    String stringExtra = intent.getStringExtra("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
                                                    if (stringExtra == null) {
                                                        stringExtra = UUID.randomUUID().toString();
                                                        intent.putExtra("PRELOAD_TRACE_INFO_LIFECYCLE_KEY", stringExtra);
                                                        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "UUID.randomUUID().toStri…YCLE_KEY, this)\n        }");
                                                    }
                                                    LruCache<String, TaskTraceMetric> lruCache2 = C1882310yyQ.LIZ;
                                                    if (lruCache2.get(stringExtra) == null) {
                                                        lruCache2.put(stringExtra, new TaskTraceMetric());
                                                    }
                                                    PreloadProxy preloadProxy = c1882320yyR.LIZ;
                                                    if (preloadProxy == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("preloadProxy");
                                                    }
                                                    PreloadProxy.LIZ(preloadProxy, c1882240yyJ, intent.getExtras());
                                                    return;
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.ie.powerpreload.tri5.Triggered", "shot", "java/lang/Exception", ProfileManager.VERSION);
                                                    C1882170yyC.LIZJ.getClass();
                                                    if (C1882170yyC.LIZIZ != null) {
                                                        PreloadInitConfig preloadInitConfig = C1882130yy8.LIZ;
                                                        if (preloadInitConfig == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("config");
                                                        }
                                                        if (preloadInitConfig.LIZIZ) {
                                                            throw e;
                                                        }
                                                    }
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                    return;
                                                }
                                            }
                                            return;
                                        }
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        };
        c1882270yyM.getClass();
        iRouteMonitorApiLJJJJLL.LJIIIIZZ("startActivity", c1882270yyM);
    }
}
