package com.ss.android.ugc.aweme.dpf.scenario;

import X.AbstractC1268410j0G;
import X.AbstractC1268480j0N;
import X.C1268460j0L;
import X.C1276440jDD;
import X.C1276490jDI;
import X.C1276530jDM;
import X.C1277430jEo;
import X.C1893790zGw;
import X.C1991707kO;
import X.C1IB5;
import X.C1IB6;
import X.C457180HpZ;
import X.InterfaceC1303040ju7;
import X.InterfaceC1632220sT3;
import Y.AConsumerS139S0100000_52;
import Y.AFunctionS462S0100000_29;
import Y.AFunctionS483S0100000_52;
import android.app.Activity;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveScenario;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveStorageCleanAB;
import com.ss.android.ugc.aweme.experiment.AppLogPullSettingsDelay;
import com.ss.android.ugc.aweme.legoImp.service.AOTOptimizeService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS466S0000000_52;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LowInteractiveScenario extends AbstractC1268480j0N implements InterfaceC1303040ju7 {
    public final C1IB5 a;
    public final String b;
    public boolean c;
    public int d;
    public final BehaviorSubject<Integer> e;
    public final CompositeDisposable f;
    public final PublishSubject<Integer> g;
    public final BehaviorSubject<Boolean> h;
    public Disposable i;
    public Disposable j;
    public final List<AbstractC1268410j0G> k;
    public boolean l;

    public final void LJJJJI() {
        LJJJIL().LIZIZ().post(new Runnable() { // from class: X.1IB3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LowInteractiveScenario lowInteractiveScenario = this.a;
                if (!lowInteractiveScenario.c) {
                    C1303060ju9.LIZ = true;
                    C1303060ju9.LIZ(lowInteractiveScenario);
                    lowInteractiveScenario.c = true;
                    lowInteractiveScenario.d = 0;
                    lowInteractiveScenario.e.onNext(0);
                    CompositeDisposable compositeDisposable = lowInteractiveScenario.f;
                    long jLJFF = lowInteractiveScenario.a.LJFF();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    compositeDisposable.add(Observable.interval(jLJFF, timeUnit).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(lowInteractiveScenario, 129), 17)));
                    lowInteractiveScenario.f.add(lowInteractiveScenario.g.sample(lowInteractiveScenario.a.LJII(), timeUnit).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(lowInteractiveScenario, 130), 17)));
                    lowInteractiveScenario.f.add(lowInteractiveScenario.e.map(new AFunctionS483S0100000_52(new ALambdaS936S0100000_52(lowInteractiveScenario, 131), 0)).sample(lowInteractiveScenario.a.LIZ(), timeUnit).filter(new Predicate<Boolean>() { // from class: X.0sWU
                        public boolean a;

                        @Override // io.reactivex.functions.Predicate
                        public final boolean test(Boolean bool) {
                            boolean zBooleanValue = bool.booleanValue();
                            if (this.a == zBooleanValue) {
                                this.a = zBooleanValue;
                                return false;
                            }
                            this.a = zBooleanValue;
                            return true;
                        }
                    }).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(lowInteractiveScenario, 132), 17)));
                    lowInteractiveScenario.f.add(lowInteractiveScenario.h.filter(new C1IB7(AFLambdaS397S0000000_39.get$arr$(CameraPositionSearchWaitTime.DEFAULT))).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(lowInteractiveScenario, 134), 17)));
                    lowInteractiveScenario.f.add(lowInteractiveScenario.h.timestamp().map(new AFunctionS462S0100000_29(6)).filter(new C1IB7(AFLambdaS387S0000000_29.get$arr$(71))).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(lowInteractiveScenario, NitaOptAB.OPEN_ALL), 17)));
                    lowInteractiveScenario.f.add(lowInteractiveScenario.h.timestamp().map(new AFunctionS462S0100000_29(5)).filter(new C1IB7(AFLambdaS387S0000000_29.get$arr$(70))).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(lowInteractiveScenario, 128), 17)));
                }
            }
        });
    }

    public LowInteractiveScenario(C1IB5 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = "LowInteractiveScenario";
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Integer.valueOf(this.d));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.e = behaviorSubjectCreateDefault;
        this.f = new CompositeDisposable();
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.g = publishSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.h = behaviorSubjectCreate;
        this.k = new ArrayList();
    }

    @Override // X.InterfaceC1303040ju7
    public void onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        this.g.onNext(1);
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                LJJJIL().LJ("on_touch_down", null);
                return;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() == 1) {
            LJJJIL().LJ("on_touch_up", null);
        } else {
            if (numValueOf.intValue() != 3) {
                return;
            }
            LJJJIL().LJ("on_touch_up", null);
        }
    }

    public final void LJJJJ(boolean z) {
        if (z) {
            this.f.add(Observable.combineLatest(this.h.take(1L).timestamp(), this.g.take(1L).timestamp(), new C1IB6(AFLambdaS466S0000000_52.get$arr$(0))).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 126), 17)));
        }
        this.h.onNext(Boolean.valueOf(z));
        if (!this.l) {
            if (((Boolean) LowInteractiveNitaClearAction.LIZ.getValue()).booleanValue()) {
                ((ArrayList) this.k).add(new C1276440jDD(new C1277430jEo(), (C1276530jDM) LowInteractiveMemoryPerfAB.LIZIZ.getValue()));
            }
            if (((Boolean) LowInteractiveBitmapCacheClearAB.LIZ.getValue()).booleanValue()) {
                ((ArrayList) this.k).add(new C1276440jDD(new C1893790zGw(), (C1276530jDM) LowInteractiveMemoryPerfAB.LIZIZ.getValue()));
            }
            if (((Boolean) LowInteractiveLiveCacheCleanAB.LIZ.getValue()).booleanValue()) {
                ((ArrayList) this.k).add(new C1276440jDD(new AbstractC1268410j0G() { // from class: X.0j0E
                    @Override // X.AbstractC1268410j0G
                    public final int LIZ(ScenarioAndActionContext actionContext) {
                        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                        actionContext.LIZLLL().execute(new Runnable() { // from class: X.02PQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws NoSuchMethodException, SecurityException {
                                try {
                                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.core.tetris.widgets.LiveWidgetProvider");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("clear", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]), new Object[0]);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.act1.LiveCacheCleanAction$run$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                        return 0;
                    }
                }, (C1276530jDM) LowInteractiveMemoryPerfAB.LIZIZ.getValue()));
            }
            if (((Boolean) LowInteractiveAsyncInflaterClearAB.LIZ.getValue()).booleanValue()) {
                ((ArrayList) this.k).add(new C1276440jDD(new C1276490jDI(), (C1276530jDM) LowInteractiveMemoryPerfAB.LIZIZ.getValue()));
            }
            Lazy lazy = LowInteractiveClassPreloadAB.LIZIZ;
            if (((C457180HpZ) lazy.getValue()).LIZ()) {
                for (final String str : ((C457180HpZ) lazy.getValue()).LIZIZ()) {
                    ((ArrayList) this.k).add(new AbstractC1268410j0G(str) { // from class: X.0vDU
                        public final String LIZ;

                        @Override // X.AbstractC1268410j0G
                        public final int LIZ(ScenarioAndActionContext actionContext) {
                            Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                            SnapBoost.findClassList(this.LIZ).tryPreloadClasses();
                            return 0;
                        }

                        {
                            Intrinsics.checkNotNullParameter(str, "fileName");
                            this.LIZ = str;
                            if (!SnapBoost.hasInited()) {
                                SnapBoost.init(ApplicationHolder.getApplication(), false);
                            }
                        }
                    });
                }
            }
            List<AbstractC1268410j0G> list = this.k;
            C1268460j0L c1268460j0L = new C1268460j0L();
            c1268460j0L.LIZIZ(new Runnable() { // from class: X.1034
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppLogPullSettingsDelay appLogPullSettingsDelay = AppLogPullSettingsDelay.a;
                    if (((Boolean) C01EM.LJFF.LIZIZ.getValue()).booleanValue()) {
                        AppLogPullSettingsDelay.LIZIZ();
                    }
                    if (((Boolean) C01EL.LJFF.LIZIZ.getValue()).booleanValue()) {
                        AppLogPullSettingsDelay.LIZ();
                    }
                }
            });
            ((ArrayList) list).add(c1268460j0L);
            if (((Boolean) LowInteractiveAppLogFlushAB.LIZ.getValue()).booleanValue()) {
                List<AbstractC1268410j0G> list2 = this.k;
                C1268460j0L c1268460j0L2 = new C1268460j0L();
                c1268460j0L2.LIZIZ(new Runnable() { // from class: X.12dP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (AppLog.getSwitchToBdtracker()) {
                            com.bytedance.applog.AppLog.flushAsync();
                        } else {
                            AppLog.flush();
                        }
                    }
                });
                ((ArrayList) list2).add(c1268460j0L2);
            }
            if (((Boolean) LowInteractiveStorageCleanAB.LIZIZ.getValue()).booleanValue()) {
                List<AbstractC1268410j0G> list3 = this.k;
                C1268460j0L c1268460j0L3 = new C1268460j0L();
                c1268460j0L3.LIZIZ(new Runnable() { // from class: X.14QM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IFileCacheManagerService iFileCacheManagerServiceLJIIJ;
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null && (iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ()) != null) {
                            boolean z2 = true;
                            if (((Number) LowInteractiveStorageCleanAB.LIZ.getValue()).intValue() != 1) {
                                z2 = false;
                            }
                            iFileCacheManagerServiceLJIIJ.LJIIIIZZ(currentActivity, z2);
                        }
                    }
                });
                ((ArrayList) list3).add(c1268460j0L3);
            }
            if (((Boolean) LowInteractiveDex2OatAB.LIZ.getValue()).booleanValue()) {
                ((ArrayList) this.k).add(new C1276440jDD(new AbstractC1268410j0G() { // from class: X.0j0D
                    @Override // X.AbstractC1268410j0G
                    public final int LIZ(ScenarioAndActionContext actionContext) {
                        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                        ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0igt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if (currentActivity != null && AOTOptimizeService.c) {
                                    AOTOptimizeService.LIZ(currentActivity);
                                }
                            }
                        });
                        return 0;
                    }
                }, (C1276530jDM) LowInteractiveDex2OatPythiaAB.LIZIZ.getValue()));
            }
            this.l = true;
        }
        if (z) {
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            if (!((ArrayList) this.k).isEmpty()) {
                this.j = Observable.interval(((C1991707kO) LowInteractiveActionsAB.LIZIZ.getValue()).LIZ(), TimeUnit.MILLISECONDS).repeatUntil(new InterfaceC1632220sT3() { // from class: X.1IB8
                    @Override // X.InterfaceC1632220sT3
                    public final boolean getAsBoolean() {
                        return ((ArrayList) this.a.k).isEmpty();
                    }
                }).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS911S0100000_27(this, 31), 17));
                if (((Number) LowInteractiveActionsTimeoutResetAB.LIZ.getValue()).intValue() > 0) {
                    this.f.add(Observable.just(1).delay(((Number) r1.getValue()).intValue(), TimeUnit.SECONDS).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 125), 17)));
                }
            }
            LJJJIL().LJ("on_low_interactive_on", null);
            return;
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.j = null;
        LJJJIL().LJ("on_low_interactive_off", null);
    }
}
