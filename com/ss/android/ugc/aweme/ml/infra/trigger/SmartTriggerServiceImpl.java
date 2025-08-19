package com.ss.android.ugc.aweme.ml.infra.trigger;

import X.AnonymousClass1320;
import X.AnonymousClass1322;
import X.AnonymousClass1324;
import X.AnonymousClass1325;
import X.AnonymousClass1326;
import X.C032C;
import X.C19961512wk;
import X.C199866131x;
import X.C199868131z;
import X.C20011913Bq;
import X.C594802Dn;
import X.C595102Dq;
import X.InterfaceC19936012sd;
import X.InterfaceC19961212wh;
import X.InterfaceC594602Dl;
import X.RunnableC199867131y;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.aweme.ml.api.SmartTriggerService;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartTriggerServiceImpl extends SmartTriggerService {
    public static volatile SmartTriggerServiceImpl LIZIZ;
    public final ConcurrentHashMap<TriggerConfig, C199866131x> LIZ = new ConcurrentHashMap<>();

    public static SmartTriggerServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (SmartTriggerServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SmartTriggerServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartTriggerService
    public final void removeTrigger(TriggerConfig triggerConfig) {
        C199866131x c199866131xRemove;
        RunnableC199867131y runnableC199867131yRemove;
        boolean zRemove;
        if (triggerConfig != null && (c199866131xRemove = this.LIZ.remove(triggerConfig)) != null) {
            c199866131xRemove.LIZJ = false;
            for (TriggerEvent triggerEvent : c199866131xRemove.LIZLLL) {
                int i = C19961512wk.LIZ[triggerEvent.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4 && (runnableC199867131yRemove = AnonymousClass1326.LIZ.remove(triggerEvent)) != null) {
                                runnableC199867131yRemove.LIZ();
                            }
                        } else {
                            String str = C032C.LIZ;
                            String event = triggerEvent.getEvent();
                            ConcurrentHashMap<String, SimpleBusinessPTYMessageHandler> concurrentHashMap = C032C.LIZIZ;
                            SimpleBusinessPTYMessageHandler simpleBusinessPTYMessageHandler = concurrentHashMap.get(event);
                            if (simpleBusinessPTYMessageHandler != null) {
                                simpleBusinessPTYMessageHandler.removeMsgHandler(triggerEvent);
                                if (simpleBusinessPTYMessageHandler.isEmpty()) {
                                    concurrentHashMap.remove(event);
                                    PitayaCoreFactory.getCore(C032C.LIZ).removeMessageHandler(event);
                                }
                            }
                        }
                    } else {
                        AnonymousClass1320 anonymousClass1320Remove = AnonymousClass1325.LIZ.remove(triggerEvent);
                        if (anonymousClass1320Remove != null) {
                            SmartServiceManager.Companion.instance().LIZLLL(triggerEvent.getEvent(), anonymousClass1320Remove);
                        }
                    }
                } else {
                    C199868131z c199868131zRemove = AnonymousClass1324.LIZ.remove(triggerEvent);
                    if (c199868131zRemove != null) {
                        C594802Dn c594802DnLIZ = C595102Dq.LIZ();
                        c594802DnLIZ.getClass();
                        synchronized (c594802DnLIZ.d) {
                            zRemove = c594802DnLIZ.d.remove(c199868131zRemove);
                        }
                        if (zRemove) {
                            c594802DnLIZ.LJIILIIL();
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartTriggerService, com.ss.android.ugc.aweme.ml.api.ISmartTriggerService
    public final void addTrigger(TriggerConfig triggerConfig, InterfaceC19961212wh interfaceC19961212wh) {
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        if (triggerConfig != null && interfaceC19961212wh != null && !this.LIZ.containsKey(triggerConfig)) {
            ConcurrentHashMap<TriggerConfig, C199866131x> concurrentHashMap = this.LIZ;
            final C199866131x c199866131x = new C199866131x(triggerConfig, interfaceC19961212wh);
            for (final TriggerEvent triggerEvent : c199866131x.LIZLLL) {
                int i = C19961512wk.LIZ[triggerEvent.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                RunnableC199867131y runnableC199867131y = new RunnableC199867131y(c199866131x, triggerEvent);
                                AnonymousClass1326.LIZ.put(triggerEvent, runnableC199867131y);
                                if (runnableC199867131y.c == null && runnableC199867131y.b.getRunTimes() < runnableC199867131y.b.getRepeatCnt()) {
                                    ScheduledExecutorService scheduledExecutorServiceLIZLLL = C20011913Bq.LIZLLL();
                                    if (scheduledExecutorServiceLIZLLL != null) {
                                        scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceLIZLLL.scheduleWithFixedDelay(runnableC199867131y, runnableC199867131y.b.getDelay(), runnableC199867131y.b.getInterval(), TimeUnit.MILLISECONDS);
                                    } else {
                                        scheduledFutureScheduleWithFixedDelay = null;
                                    }
                                    runnableC199867131y.c = scheduledFutureScheduleWithFixedDelay;
                                    if (runnableC199867131y.b.getOnlyRunInFront()) {
                                        SmartServiceManager.Companion.instance().LIZ("app_background", runnableC199867131y);
                                    }
                                }
                            }
                        } else {
                            String str = C032C.LIZ;
                            AnonymousClass1322 anonymousClass1322 = new AnonymousClass1322(c199866131x, triggerEvent);
                            String event = triggerEvent.getEvent();
                            ConcurrentHashMap<String, SimpleBusinessPTYMessageHandler> concurrentHashMap2 = C032C.LIZIZ;
                            SimpleBusinessPTYMessageHandler simpleBusinessPTYMessageHandler = concurrentHashMap2.get(event);
                            if (simpleBusinessPTYMessageHandler == null) {
                                simpleBusinessPTYMessageHandler = new SimpleBusinessPTYMessageHandler(event);
                                PitayaCoreFactory.getCore(C032C.LIZ).registerMessageHandler(event, simpleBusinessPTYMessageHandler);
                                concurrentHashMap2.put(event, simpleBusinessPTYMessageHandler);
                            }
                            simpleBusinessPTYMessageHandler.addMsgHandler(triggerEvent, anonymousClass1322);
                        }
                    } else {
                        InterfaceC19936012sd interfaceC19936012sd = new InterfaceC19936012sd(c199866131x, triggerEvent) { // from class: X.1320
                            public final C199866131x a;
                            public final TriggerEvent b;

                            {
                                Intrinsics.checkNotNullParameter(c199866131x, "entry");
                                Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
                                this.a = c199866131x;
                                this.b = triggerEvent;
                            }

                            @Override // X.InterfaceC19936012sd
                            public void onSmartCommonEvent(String event2, C19948512ue c19948512ue) {
                                Intrinsics.checkNotNullParameter(event2, "event");
                                C199866131x c199866131x2 = this.a;
                                if (c199866131x2.LIZJ && c199866131x2.LIZIZ(this.b, c19948512ue)) {
                                    this.a.LIZ(this.b, c19948512ue);
                                }
                            }
                        };
                        AnonymousClass1325.LIZ.put(triggerEvent, interfaceC19936012sd);
                        SmartServiceManager.Companion.instance().LIZ(triggerEvent.getEvent(), interfaceC19936012sd);
                    }
                } else {
                    InterfaceC594602Dl interfaceC594602Dl = new InterfaceC594602Dl(c199866131x, triggerEvent) { // from class: X.131z
                        public final C199866131x a;
                        public final TriggerEvent b;

                        @Override // X.InterfaceC594602Dl
                        public final Set<String> LIZ() {
                            return SetsKt__SetsJVMKt.setOf(this.b.getEvent());
                        }

                        {
                            Intrinsics.checkNotNullParameter(c199866131x, "entry");
                            Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
                            this.a = c199866131x;
                            this.b = triggerEvent;
                        }

                        @Override // X.InterfaceC594602Dl
                        public final void LIZIZ(String event2, C19948512ue params) {
                            Intrinsics.checkNotNullParameter(event2, "event");
                            Intrinsics.checkNotNullParameter(params, "params");
                            if (this.a.LIZJ && Intrinsics.areEqual(event2, this.b.getEvent()) && this.a.LIZIZ(this.b, params)) {
                                this.a.LIZ(this.b, params);
                            }
                        }
                    };
                    AnonymousClass1324.LIZ.put(triggerEvent, interfaceC594602Dl);
                    C595102Dq.LIZ().LJIIJ(interfaceC594602Dl);
                }
            }
            c199866131x.LIZJ = true;
            concurrentHashMap.put(triggerConfig, c199866131x);
        }
    }
}
