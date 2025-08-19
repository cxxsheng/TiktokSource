package com.bytedance.ies.ugc.aweme.evil;

import X.C0UPQ;
import X.C1868210ybg;
import X.C1868610ycK;
import X.C802890VUu;
import X.C802900VUv;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.log.Level;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.AbsScriptMethodModule;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes13.dex */
public final class TempoScriptMethodModule extends AbsScriptMethodModule {
    public final C802890VUu broadCastCenter = new C802890VUu();
    public final Lazy timeMessageQueue$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(317));
    public final Lazy workHandler$delegate;
    public final Lazy<Handler> workHandlerLazy;

    public final ConcurrentHashMap<Long, Runnable> getTimeMessageQueue() {
        return (ConcurrentHashMap) this.timeMessageQueue$delegate.getValue();
    }

    public final Handler getWorkHandler() {
        return (Handler) this.workHandler$delegate.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "Tempo";
    }

    public TempoScriptMethodModule() {
        Lazy<Handler> lazy = LazyKt__LazyJVMKt.lazy((TempoScriptMethodModule$workHandlerLazy$1) new Function0<Handler>() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$workHandlerLazy$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TempoScriptMethodModule");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "TempoScriptMethodModule$workHandlerLazy$1_invoke");
                return transmitHandler;
            }
        });
        this.workHandlerLazy = lazy;
        this.workHandler$delegate = lazy;
    }

    public final void finalize() {
        if (this.workHandlerLazy.isInitialized()) {
            ThreadMethodProxy.quit(getWorkHandler().getLooper());
        }
        getTimeMessageQueue().clear();
        C802890VUu c802890VUu = this.broadCastCenter;
        if (c802890VUu.LIZIZ) {
            EventBus.getDefault().unregister(c802890VUu);
            c802890VUu.LIZ.clear();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerGlobalMethod("setState", new AnonymousClass1());
        registerGlobalMethod("log", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule.loadModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object orNull;
                C1868210ybg c1868210ybg;
                C1868610ycK c1868610ycK;
                if (list != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (c1868210ybg = TempoScriptMethodModule.this.hostInfo) != null && (c1868610ycK = c1868210ybg.LJI) != null) {
                    Level level = Level.Debug;
                    String string = orNull.toString();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                    String name = threadCurrentThread.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                    Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread2, "Thread.currentThread()");
                    c1868610ycK.LIZIZ(jCurrentTimeMillis, level, "tempo_dsl_log", string, name, String.valueOf(threadCurrentThread2.getId()));
                    Unit unit = Unit.INSTANCE;
                    if (unit != null) {
                        return unit;
                    }
                }
                return Boolean.FALSE;
            }
        });
        registerGlobalMethod("unsubscribeEvent", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule.loadModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                int size;
                Object objCreateFailure;
                Object orNull;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (size < 1) {
                    return Boolean.FALSE;
                }
                try {
                    C802890VUu c802890VUu = TempoScriptMethodModule.this.broadCastCenter;
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    } else {
                        orNull = null;
                    }
                    objCreateFailure = Boolean.valueOf(c802890VUu.LIZIZ(String.valueOf(orNull)));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.TempoScriptMethodModule$loadModule$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    return Boolean.FALSE;
                }
                return objCreateFailure;
            }
        });
        registerGlobalMethod("subscribeEvent", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule.loadModule.4
            public final List<FunctionToken> functionTokens = new ArrayList();

            public final void finalize() {
                this.functionTokens.clear();
            }

            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker, com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
            public void onDestroy() {
                this.functionTokens.clear();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object orNull;
                Object obj;
                if (list != null && list.size() >= 2) {
                    Object orNull2 = null;
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    } else {
                        orNull = null;
                    }
                    String eventName = (String) orNull;
                    if (list != null) {
                        orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    }
                    if (eventName != null && eventName.length() != 0 && orNull2 != null) {
                        this.functionTokens.add(orNull2);
                        C802890VUu c802890VUu = TempoScriptMethodModule.this.broadCastCenter;
                        OnReceiver onReceiver = new OnReceiver(new WeakReference(orNull2), new WeakReference(TempoScriptMethodModule.this.hostInfo));
                        C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
                        if (c1868210ybg != null && (obj = c1868210ybg.LJFF) != null) {
                            String strValueOf = String.valueOf(obj.hashCode());
                            c802890VUu.getClass();
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            c802890VUu.LIZ.put(eventName, new C802900VUv(onReceiver, strValueOf));
                            if (!c802890VUu.LIZIZ) {
                                EventBus.getDefault().register(c802890VUu);
                            }
                            c802890VUu.LIZIZ = true;
                            return Boolean.TRUE;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.evil.Card");
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
        registerGlobalMethod("publishEvent", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule.loadModule.5
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object obj;
                int size;
                Object orNull;
                Object orNull2;
                Object objCreateFailure;
                C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
                if (c1868210ybg != null) {
                    obj = c1868210ybg.LIZ;
                } else {
                    obj = null;
                }
                EvilEngine evilEngine = (EvilEngine) obj;
                if (evilEngine != null) {
                    boolean z = false;
                    if (list != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    if (size < 1) {
                        return Boolean.FALSE;
                    }
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    } else {
                        orNull = null;
                    }
                    String str = (String) orNull;
                    if (list == null) {
                        orNull2 = null;
                    } else {
                        try {
                            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.TempoScriptMethodModule$loadModule$5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                    }
                    objCreateFailure = (Map) orNull2;
                    Result.m1866constructorimpl(objCreateFailure);
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Map map = (Map) objCreateFailure;
                    if (str == null || str.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        return Boolean.FALSE;
                    }
                    C0UPQ c0upq = new C0UPQ(str, map);
                    evilEngine.LJFF.getClass();
                    C802890VUu.LIZ(c0upq, null);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        });
        registerGlobalMethod("select", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule.loadModule.6
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                View view;
                Object orNull;
                EvilStretchTree evilStretchTreeLJ;
                Map<String, EvilStretchNode> nodeMap;
                Collection<EvilStretchNode> collectionValues;
                String str;
                C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
                if (c1868210ybg != null) {
                    view = c1868210ybg.LIZIZ;
                } else {
                    view = null;
                }
                EvilView evilView = (EvilView) view;
                if (evilView == null || list == null || list.size() < 1) {
                    return null;
                }
                if (list != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    orNull = null;
                }
                String id = (String) orNull;
                if (id == null || id.length() == 0) {
                    return null;
                }
                Intrinsics.checkNotNullParameter(id, "id");
                Card card = evilView.f;
                if (card != null && (evilStretchTreeLJ = card.LJ()) != null && (nodeMap = evilStretchTreeLJ.getNodeMap()) != null && (collectionValues = nodeMap.values()) != null) {
                    Iterator<T> it = collectionValues.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NodeHolder nodeHolder = evilView.e.get(((EvilStretchNode) it.next()).getId());
                        if (nodeHolder != null) {
                            str = nodeHolder.LIZ;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, id)) {
                            if (nodeHolder != null) {
                                Map<String, Method> mapLIZLLL = nodeHolder.LIZLLL();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (mapLIZLLL != null) {
                                    for (Map.Entry<String, Method> entry : mapLIZLLL.entrySet()) {
                                        linkedHashMap.put(entry.getKey(), new SelectorMethod(nodeHolder, entry.getValue()));
                                    }
                                }
                                return linkedHashMap;
                            }
                        }
                    }
                }
                return null;
            }
        });
        registerGlobalMethod("setTimeout", new AnonymousClass7());
        registerGlobalMethod("clearTimeout", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule.loadModule.8
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object orNull;
                if (list != null && list.size() >= 1) {
                    Object obj = null;
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    } else {
                        orNull = null;
                    }
                    if (orNull instanceof Long) {
                        obj = orNull;
                    }
                    Long l = (Long) obj;
                    if (l != null) {
                        Runnable runnableRemove = TempoScriptMethodModule.this.getTimeMessageQueue().remove(Long.valueOf(l.longValue()));
                        if (runnableRemove != null) {
                            QmiHandler.removeCallbacks2(TempoScriptMethodModule.this.getWorkHandler(), runnableRemove);
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AbsScriptModuleMethodInvoker {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
        public Object invoke(List<?> list) {
            Object orNull;
            Job jobLaunch$default;
            if (list != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
            } else {
                orNull = null;
            }
            if (!(orNull instanceof Map)) {
                orNull = null;
            }
            Map map = (Map) orNull;
            if (map != null && (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1(map, null, this, list), 2, null)) != null) {
                return jobLaunch$default;
            }
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$7, reason: invalid class name */
    public static final class AnonymousClass7 extends AbsScriptModuleMethodInvoker {
        public AnonymousClass7() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Number] */
        @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
        public Object invoke(List<?> args) {
            Object orNull;
            Integer num = 0;
            if (args != null && args.size() >= 1) {
                Object obj = null;
                if (args != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(args, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof FunctionToken)) {
                    orNull = null;
                }
                final FunctionToken functionToken = (FunctionToken) orNull;
                if (functionToken != null) {
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(args, 1);
                    if (orNull2 instanceof Number) {
                        obj = orNull2;
                    }
                    ?? r3 = (Number) obj;
                    if (r3 != 0) {
                        num = r3;
                    }
                    final long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    Runnable runnable = new Runnable() { // from class: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$7$invoke$runnable$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object obj2;
                            TempoScriptMethodModule.this.getTimeMessageQueue().remove(Long.valueOf(jElapsedRealtimeNanos));
                            C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
                            if (c1868210ybg != null) {
                                obj2 = c1868210ybg.LJFF;
                            } else {
                                obj2 = null;
                            }
                            if (!(obj2 instanceof Card)) {
                                obj2 = null;
                            }
                            Card card = (Card) obj2;
                            if (card != null) {
                                card.LJIIIZ(new AnonymousClass1(null));
                            }
                        }

                        @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$7$invoke$runnable$1$1", f = "TempoScriptMethodModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$7$invoke$runnable$1$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
                            public int label;

                            public AnonymousClass1(Continuation continuation) {
                                super(1, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Continuation<?> completion) {
                                Intrinsics.checkNotNullParameter(completion, "completion");
                                return TempoScriptMethodModule$loadModule$7$invoke$runnable$1.this.new AnonymousClass1(completion);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object obj2;
                                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
                                    Object obj3 = null;
                                    if (c1868210ybg != null) {
                                        obj2 = c1868210ybg.LJFF;
                                    } else {
                                        obj2 = null;
                                    }
                                    if (obj2 instanceof Card) {
                                        obj3 = obj2;
                                    }
                                    Card card = (Card) obj3;
                                    if (card != null && card.LJI()) {
                                        functionToken.invoke(new Object[0]);
                                    }
                                    return Unit.INSTANCE;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    };
                    TempoScriptMethodModule.this.getTimeMessageQueue().put(Long.valueOf(jElapsedRealtimeNanos), runnable);
                    TempoScriptMethodModule.this.getWorkHandler().postDelayed(runnable, num.longValue());
                    return Long.valueOf(jElapsedRealtimeNanos);
                }
                return num;
            }
            return num;
        }
    }
}
