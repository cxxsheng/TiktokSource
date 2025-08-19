package com.ss.android.ugc.aweme.legoImp.task;

import X.C02V0;
import X.C690902g4;
import X.C692702gM;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.MainSaveInstanceOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.utils.CommonLeakFixer;
import com.ss.android.ugc.aweme.utils.LeakFixConnectManagerAb;
import com.ss.android.ugc.aweme.utils.LeakFixDelayTimeAb;
import com.ss.android.ugc.aweme.utils.LeakFixWindowManagerAb;
import com.ss.android.ugc.aweme.utils.LeakObjectSingleFragmentRemoveAB;
import com.ss.android.ugc.aweme.utils.LeakObjectSingleRemoveAB;
import com.ss.android.ugc.aweme.utils.LeakReplaceDelayTimeAb;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MainActivityLowMmProtectTask implements LegoTask {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.lego.WorkType] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = WorkType.BACKGROUND;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        AtomicBoolean atomicBoolean = CommonLeakFixer.LIZ;
        Application application = ApplicationHolder.getApplication();
        if (application != null && !CommonLeakFixer.LIZ.getAndSet(true)) {
            if (Build.VERSION.SDK_INT >= 28) {
                C690902g4.LIZ();
            }
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0izq
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    final WeakReference weakReference = new WeakReference(activity);
                    CommonLeakFixer.LIZIZ().postDelayed(new Runnable() { // from class: X.02bs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final Activity activity2 = weakReference.get();
                            if (activity2 != null) {
                                if (((Boolean) LeakFixWindowManagerAb.LIZ.getValue()).booleanValue()) {
                                    ArrayList<View> arrayList = C02PZ.LIZ;
                                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.02PY
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ArrayList<View> arrayList2 = C02PZ.LIZ;
                                            ArrayList<View> arrayList3 = C02PZ.LIZ;
                                            if (arrayList3 != null) {
                                                Activity activity3 = activity2;
                                                try {
                                                    Iterator<View> it = arrayList3.iterator();
                                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                                    while (it.hasNext()) {
                                                        View next = it.next();
                                                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                                        View view = next;
                                                        if (Intrinsics.areEqual(view.getContext(), activity3)) {
                                                            ArrayList<View> arrayList4 = C02PZ.LIZ;
                                                            Object obj = C02PZ.LIZIZ;
                                                            Object[] objArr = {view, Boolean.TRUE};
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02PW.LIZIZ(obj.getClass(), "removeView", C02PW.LIZLLL(objArr)), obj, C02PW.LJ(objArr));
                                                            return;
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.CommonLeakFixer$WindowManagerLeakFix$doFix$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                }
                                            }
                                        }
                                    });
                                }
                                if (((Boolean) LeakFixConnectManagerAb.LIZ.getValue()).booleanValue()) {
                                    try {
                                        ConnectivityManager connectivityManager = (ConnectivityManager) C02PW.LIZ("android.net.ConnectivityManager", "getInstanceOrNull", new Object[0]);
                                        if (connectivityManager != null) {
                                            try {
                                                C02PW.LJFF(connectivityManager, ApplicationHolder.getApplication());
                                            } catch (IllegalAccessException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.l.ba.api.jav2", "sefie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            } catch (NoSuchFieldException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.a.l.ba.api.jav2", "sefie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.com324", "dofix", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                if (((Boolean) LeakObjectSingleRemoveAB.LIZ.getValue()).booleanValue()) {
                                    final WeakReference weakReference2 = new WeakReference(activity2);
                                    CommonLeakFixer.LIZIZ().post(new Runnable() { // from class: X.02bt
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            CommonLeakFixer.LJ.add(weakReference2);
                                        }
                                    });
                                    CommonLeakFixer.LIZ(((Number) LeakReplaceDelayTimeAb.LIZ.getValue()).longValue());
                                }
                            }
                        }
                    }, ((Number) LeakFixDelayTimeAb.LIZ.getValue()).longValue());
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        Lazy lazy = LeakObjectSingleFragmentRemoveAB.LIZ;
                        if (((Boolean) LeakObjectSingleFragmentRemoveAB.LIZ.getValue()).booleanValue()) {
                            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            supportFragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0izp
                                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                                public final void onFragmentDestroyed(FragmentManager fm, Fragment fragment) {
                                    Intrinsics.checkNotNullParameter(fm, "fm");
                                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                                    super.onFragmentDestroyed(fm, fragment);
                                    final WeakReference weakReference = new WeakReference(fragment);
                                    CommonLeakFixer.LIZIZ().postDelayed(new Runnable() { // from class: X.02bu
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Fragment fragment2 = weakReference.get();
                                            if (fragment2 != null) {
                                                final WeakReference weakReference2 = new WeakReference(fragment2);
                                                CommonLeakFixer.LIZIZ().post(new Runnable() { // from class: X.02bv
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        CommonLeakFixer.LIZLLL.add(weakReference2);
                                                    }
                                                });
                                                CommonLeakFixer.LIZ(((Number) LeakReplaceDelayTimeAb.LIZ.getValue()).longValue());
                                            }
                                        }
                                    }, ((Number) LeakFixDelayTimeAb.LIZ.getValue()).longValue());
                                }
                            }, true);
                        }
                    }
                }
            });
            AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.02ew
                @Override // com.bytedance.sysoptimizer.anr.AnrListener
                public final void onAnrChange(boolean z3, int i, AnrManager.AnrReason anrReason) {
                    AtomicBoolean atomicBoolean2 = CommonLeakFixer.LIZ;
                    CommonLeakFixer.LJI = z3;
                }
            });
        }
        if (ABManager.getInstance().getBooleanValue(true, "main_activity_recycle_protect_ab", 31744, true) && !((Boolean) MainSaveInstanceOptAB.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "search_activity_recycle_protect_ab", 31744, false) && !NewHubbleHomePageSearchPlan.LIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if ((z || z2) && Build.VERSION.SDK_INT >= 30) {
            if (z) {
                Observable<C692702gM> observableFilter = AppMonitor.INSTANCE.getActivitySaveInstanceObSync().filter(new Predicate<C692702gM>() { // from class: X.02g2
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(C692702gM c692702gM) {
                        C692702gM t2 = c692702gM;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Activity activity = t2.LIZ;
                        if (activity != null) {
                            Intrinsics.checkNotNull(activity);
                            if (Intrinsics.areEqual(activity.getClass().getName(), "com.ss.android.ugc.aweme.main.MainActivity")) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                });
                final AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function1<C692702gM, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.MainActivityLowMmProtectTask.run.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C692702gM c692702gM) {
                        ALog.i("SaveInstanceState", "MainActivity save instance callback");
                        Activity activity = c692702gM.LIZ;
                        if (activity != null) {
                            C02V0.LIZ(activity);
                        }
                        return Unit.INSTANCE;
                    }
                };
                Consumer<? super C692702gM> consumer = new Consumer(anonymousClass1) { // from class: X.02g1
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(anonymousClass1, "function");
                        this.a = anonymousClass1;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                };
                final AnonymousClass2 anonymousClass2 = (AnonymousClass2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.MainActivityLowMmProtectTask.run.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        return Unit.INSTANCE;
                    }
                };
                observableFilter.subscribe(consumer, new Consumer(anonymousClass2) { // from class: X.02g1
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(anonymousClass2, "function");
                        this.a = anonymousClass2;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                });
            }
            if (z2) {
                Observable<C692702gM> observableFilter2 = AppMonitor.INSTANCE.getActivitySaveInstanceObSync().filter(new Predicate<C692702gM>() { // from class: X.02g3
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(C692702gM c692702gM) {
                        C692702gM t2 = c692702gM;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Activity activity = t2.LIZ;
                        if (activity != null) {
                            Intrinsics.checkNotNull(activity);
                            if (!Intrinsics.areEqual(activity.getClass().getName(), "com.ss.android.ugc.aweme.search.activity.SearchResultActivity")) {
                                Activity activity2 = t2.LIZ;
                                Intrinsics.checkNotNull(activity2);
                                if (Intrinsics.areEqual(activity2.getClass().getName(), "com.ss.android.ugc.aweme.newhubble.NewHubbleSearchResultActivity")) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return false;
                    }
                });
                final AnonymousClass3 anonymousClass3 = (AnonymousClass3) new Function1<C692702gM, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.MainActivityLowMmProtectTask.run.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C692702gM c692702gM) {
                        ALog.i("SaveInstanceState", "SearchActivity save instance callback");
                        Activity activity = c692702gM.LIZ;
                        if (activity != null) {
                            C02V0.LIZ(activity);
                        }
                        return Unit.INSTANCE;
                    }
                };
                Consumer<? super C692702gM> consumer2 = new Consumer(anonymousClass3) { // from class: X.02g1
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(anonymousClass3, "function");
                        this.a = anonymousClass3;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                };
                final AnonymousClass4 anonymousClass4 = (AnonymousClass4) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.MainActivityLowMmProtectTask.run.4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        return Unit.INSTANCE;
                    }
                };
                observableFilter2.subscribe(consumer2, new Consumer(anonymousClass4) { // from class: X.02g1
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(anonymousClass4, "function");
                        this.a = anonymousClass4;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                });
            }
        }
    }
}
