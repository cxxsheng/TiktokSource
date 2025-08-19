package com.bytedance.android.livesdk.widget.schedule;

import X.C1563805xZ;
import X.C1GQ1;
import X.C1GQ4;
import X.C1GQ5;
import X.C1GQ6;
import X.C1GQA;
import X.C1GQC;
import X.C1GQD;
import X.C1GQE;
import X.C1GQI;
import X.C1GQJ;
import X.C1GQK;
import X.C1GQL;
import X.C1GQM;
import X.C1GQR;
import X.C1GQS;
import X.C284470Ayg;
import X.InterfaceC1144304Sw;
import X.InterfaceC1698006e7;
import X.InterfaceC2336181GQb;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.config.LIVE_START_ROOM_OPT_SWITCH;
import com.bytedance.android.livesdk.widget.schedule.WidgetLoadState;
import com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveWidgetLoadTaskScheduler implements ILiveWidgetLoadTaskScheduler {
    public final WidgetLoadState LIZ;
    public final InterfaceC1144304Sw<C1563805xZ> LIZIZ;
    public final boolean LIZJ;
    public C1GQM LIZLLL;
    public DataCenter LJ;
    public final C1GQC LJFF;
    public final C1GQD LJI;
    public final C1GQE LJII;
    public final C1GQK LJIIIIZZ;
    public final C1GQI LJIIIZ;
    public final C1GQJ LJIIJ;
    public final C1GQL LJIIJJI;

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP0WidgetLoaded() {
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onP0WidgetLoaded");
        C1GQM c1gqm = this.LIZLLL;
        if (c1gqm != null) {
            c1gqm.LJ = System.currentTimeMillis();
        }
        this.LJFF.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP1WidgetLoaded() {
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onP1WidgetLoaded");
        C1GQM c1gqm = this.LIZLLL;
        if (c1gqm != null) {
            c1gqm.LJI = System.currentTimeMillis();
        }
        this.LJI.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP2WidgetLoaded() {
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onP2WidgetLoaded");
        C1GQM c1gqm = this.LIZLLL;
        if (c1gqm != null) {
            c1gqm.LJIIIIZZ = System.currentTimeMillis();
        }
        this.LJII.LIZIZ();
        GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIJJI);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onContinueShow() {
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onContinueShow");
        C1GQM c1gqm = this.LIZLLL;
        if (c1gqm != null) {
            c1gqm.LIZJ = System.currentTimeMillis();
        }
        C1563805xZ c1563805xZ = this.LIZIZ.get();
        if (this.LIZJ) {
            C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onContinueShow enableWidgetLoadPriority: true");
            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIIZ);
            return;
        }
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onContinueShow enableWidgetLoadPriority: false");
        C1GQM c1gqm2 = this.LIZLLL;
        if (c1gqm2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gqm2.LJFF = jCurrentTimeMillis;
            c1gqm2.LJII = jCurrentTimeMillis;
            c1gqm2.LJIIIZ = jCurrentTimeMillis;
        }
        this.LIZ.LIZJ(c1563805xZ.LIZ);
        this.LIZ.LIZLLL(c1563805xZ.LIZ);
        this.LIZ.LIZ(c1563805xZ.LIZ);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDestroy() {
        this.LIZLLL = null;
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIIIZZ);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIIZ);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIJ);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIJJI);
        MainThreadPostUtils.LIZLLL(this.LJFF.LIZJ);
        MainThreadPostUtils.LIZLLL(this.LJI.LIZJ);
        MainThreadPostUtils.LIZLLL(this.LJII.LIZJ);
        this.LJ = null;
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDirectCompleteShow() {
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onDirectCompleteShow");
        this.LIZLLL = new C1GQM(false);
        System.currentTimeMillis();
        C1563805xZ c1563805xZ = this.LIZIZ.get();
        C1GQM c1gqm = this.LIZLLL;
        if (c1gqm != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gqm.LIZLLL = jCurrentTimeMillis;
            c1gqm.LJFF = jCurrentTimeMillis;
            c1gqm.LJII = jCurrentTimeMillis;
            c1gqm.LJIIIZ = jCurrentTimeMillis;
        }
        final WidgetLoadState widgetLoadState = this.LIZ;
        final Room room = c1563805xZ.LIZ;
        widgetLoadState.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        if (InterfaceC1698006e7.LIZ.getValue().booleanValue()) {
            String strGenRoomIdentify = CMCIdentifyGen.genRoomIdentify(widgetLoadState.LIZIZ);
            GlobalHandler.post(strGenRoomIdentify, new Runnable() { // from class: X.1GQN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (widgetLoadState.LIZ.checkStageCanLoad()) {
                        widgetLoadState.LIZIZ(room, true);
                    } else {
                        C284470Ayg.LJI("WidgetLoadState prepareAllWidget p0 cant load");
                    }
                }
            });
            GlobalHandler.post(strGenRoomIdentify, new Runnable() { // from class: X.1GQO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (widgetLoadState.LIZ.checkStageCanLoad()) {
                        widgetLoadState.LIZJ(room);
                    } else {
                        C284470Ayg.LJI("WidgetLoadState prepareAllWidget p1 cant load");
                    }
                }
            });
            GlobalHandler.post(strGenRoomIdentify, new Runnable() { // from class: X.1GQP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (widgetLoadState.LIZ.checkStageCanLoad()) {
                        widgetLoadState.LIZLLL(room);
                    } else {
                        C284470Ayg.LJI("WidgetLoadState prepareAllWidget p2 cant load");
                    }
                }
            });
            GlobalHandler.post(strGenRoomIdentify, new Runnable() { // from class: X.1GQQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (widgetLoadState.LIZ.checkStageCanLoad()) {
                        widgetLoadState.LIZ(room);
                    } else {
                        C284470Ayg.LJI("WidgetLoadState prepareAllWidget other cant load");
                    }
                }
            });
            return;
        }
        widgetLoadState.LIZIZ(room, true);
        widgetLoadState.LIZJ(room);
        widgetLoadState.LIZLLL(room);
        widgetLoadState.LIZ(room);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onPartShow() {
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onPartShow");
        C1GQM c1gqm = new C1GQM(true);
        this.LIZLLL = c1gqm;
        c1gqm.LIZIZ = System.currentTimeMillis();
        if (LIVE_START_ROOM_OPT_SWITCH.INSTANCE.getValue().LIZJ()) {
            C1GQM c1gqm2 = this.LIZLLL;
            if (c1gqm2 != null) {
                c1gqm2.LIZLLL = System.currentTimeMillis();
            }
            C1563805xZ c1563805xZ = this.LIZIZ.get();
            this.LIZ.LIZIZ(c1563805xZ.LIZ, c1563805xZ.LIZIZ);
            return;
        }
        GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.LJ), this.LJIIIIZZ);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onAllWidgetLoaded() throws JSONException {
        long j;
        C284470Ayg.LJI("LiveWidgetLoadTaskScheduler.onAllWidgetLoaded");
        C1GQM c1gqm = this.LIZLLL;
        if (c1gqm != null) {
            c1gqm.LJIIJ = System.currentTimeMillis();
        }
        C1GQM c1gqm2 = this.LIZLLL;
        if (c1gqm2 != null) {
            if (c1gqm2.LIZ) {
                j = c1gqm2.LIZJ - c1gqm2.LIZIZ;
            } else {
                j = 0;
            }
            long j2 = c1gqm2.LJ - c1gqm2.LIZLLL;
            long j3 = c1gqm2.LJI - c1gqm2.LJFF;
            long j4 = c1gqm2.LJIIIIZZ - c1gqm2.LJII;
            long j5 = c1gqm2.LJIIJ - c1gqm2.LJIIIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("part_continue interval: ");
            sb.append(j);
            sb.append(", p0WidgetLoadUseTime: ");
            sb.append(j2);
            sb.append(", p1WidgetLoadUseTime: ");
            sb.append(j3);
            sb.append(", p2WidgetLoadUseTime: ");
            sb.append(j4);
            sb.append(", otherWidgetLoadUseTime: ");
            sb.append(j5);
            sb.append(", p0_p1 start load interval: ");
            sb.append(c1gqm2.LJFF - c1gqm2.LIZLLL);
            sb.append(", p1_p2 start load interval: ");
            sb.append(c1gqm2.LJII - c1gqm2.LJFF);
            sb.append(", p2_other start load interval: ");
            sb.append(c1gqm2.LJIIIZ - c1gqm2.LJII);
            C284470Ayg.LJI(StringBuilderCache.release(sb));
            boolean zLIZLLL = C284470Ayg.LIZLLL();
            if (c1gqm2.LIZ) {
                if (zLIZLLL) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("part_continue_interval", j);
                    jSONObject2.put("p0_widget_load_use_time", j2);
                    jSONObject2.put("p1_widget_load_use_time", j3);
                    jSONObject2.put("p2_widget_load_use_time", j4);
                    jSONObject2.put("other_widget_load_use_time", j5);
                    jSONObject2.put("p0_p1_start_load_interval", c1gqm2.LJFF - c1gqm2.LIZLLL);
                    jSONObject2.put("p1_p2_start_load_interval", c1gqm2.LJII - c1gqm2.LJFF);
                    jSONObject2.put("p2_other_start_load_interval", c1gqm2.LJIIIZ - c1gqm2.LJII);
                    jSONObject2.put("total_widget_load_use_time", c1gqm2.LJIIJ - c1gqm2.LIZLLL);
                    LiveTracingMonitor.LJ("ttlive_widget_load_duration_with_priority", LiveTracingMonitor.EventModule.INTERACTION_OPT, jSONObject, jSONObject2, new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("part_continue_interval", j);
                jSONObject4.put("total_widget_load_use_time", c1gqm2.LJIIJ - c1gqm2.LIZLLL);
                LiveTracingMonitor.LJ("ttlive_widget_load_duration_with_only_part_show", LiveTracingMonitor.EventModule.INTERACTION_OPT, jSONObject3, jSONObject4, new JSONObject());
                return;
            }
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("total_widget_load_use_time", c1gqm2.LJIIJ - c1gqm2.LIZLLL);
            LiveTracingMonitor.LJ("ttlive_widget_load_duration_with_normal", LiveTracingMonitor.EventModule.INTERACTION_OPT, jSONObject5, jSONObject6, new JSONObject());
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void setData(DataCenter dataCenter) {
        this.LJ = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP0WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZ(this.LJFF, task, widgetVisibilityControl);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP1WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZ(this.LJI, task, widgetVisibilityControl);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP2WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZ(this.LJII, task, widgetVisibilityControl);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1GQK] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1GQI] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1GQJ] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1GQL] */
    public LiveWidgetLoadTaskScheduler(WidgetLoadState widgetLoadState, InterfaceC1144304Sw<C1563805xZ> interactionRoomSupplier) {
        Intrinsics.checkNotNullParameter(widgetLoadState, "widgetLoadState");
        Intrinsics.checkNotNullParameter(interactionRoomSupplier, "interactionRoomSupplier");
        this.LIZ = widgetLoadState;
        this.LIZIZ = interactionRoomSupplier;
        this.LIZJ = C284470Ayg.LIZLLL();
        this.LJFF = new C1GQC(AFLambdaS349S0000000_51.get$arr$(49));
        this.LJI = new C1GQD(new ALambdaS882S0100000_51(this, 141));
        this.LJII = new C1GQE(AFLambdaS349S0000000_51.get$arr$(50));
        this.LJIIIIZZ = new Runnable() { // from class: X.1GQK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GQM c1gqm = this.a.LIZLLL;
                if (c1gqm != null) {
                    c1gqm.LIZLLL = System.currentTimeMillis();
                }
                C1563805xZ c1563805xZ = this.a.LIZIZ.get();
                this.a.LIZ.LIZIZ(c1563805xZ.LIZ, c1563805xZ.LIZIZ);
            }
        };
        this.LJIIIZ = new Runnable() { // from class: X.1GQI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GQM c1gqm = this.a.LIZLLL;
                if (c1gqm != null) {
                    c1gqm.LJFF = System.currentTimeMillis();
                }
                this.a.LIZ.LIZJ(this.a.LIZIZ.get().LIZ);
                GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.a.LJ), this.a.LJIIJ, 500L);
            }
        };
        this.LJIIJ = new Runnable() { // from class: X.1GQJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WidgetLoadState widgetLoadState2 = this.a.LIZ;
                if (!Intrinsics.areEqual(widgetLoadState2.LIZJ.LIZIZ(), C2336291GQm.LIZIZ) && !Intrinsics.areEqual(widgetLoadState2.LIZJ.LIZIZ(), C2336281GQl.LIZIZ)) {
                    C1GQM c1gqm = this.a.LIZLLL;
                    if (c1gqm != null) {
                        c1gqm.LJII = System.currentTimeMillis();
                    }
                    this.a.LIZ.LIZLLL(this.a.LIZIZ.get().LIZ);
                }
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.1GQL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GQM c1gqm = this.a.LIZLLL;
                if (c1gqm != null) {
                    c1gqm.LJIIIZ = System.currentTimeMillis();
                }
                this.a.LIZ.LIZ(this.a.LIZIZ.get().LIZ);
            }
        };
    }

    public final void LIZ(C1GQ4 c1gq4, C1GQ6 c1gq6, final IWidgetVisibilityControl iWidgetVisibilityControl) {
        if (this.LIZJ) {
            C1GQS c1gqsLIZIZ = c1gq4.LIZLLL.b.LIZLLL.LIZIZ();
            C1GQR c1gqr = C1GQR.LIZ;
            if (Intrinsics.areEqual(c1gqsLIZIZ, c1gqr)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1gq4.LIZ);
                sb.append(" schedule task ");
                sb.append(c1gq6.a);
                sb.append(' ');
                C284470Ayg.LJI(StringBuilderCache.release(sb));
                iWidgetVisibilityControl.setWidgetInVisible();
                final ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(iWidgetVisibilityControl, 142);
                C1GQ1 c1gq1 = new C1GQ1() { // from class: X.1GQ3
                    @Override // X.C1GQ1
                    public final void onDone() {
                        aLambdaS882S0100000_51.invoke();
                    }
                };
                if (Intrinsics.areEqual(c1gq4.LIZLLL.b.LIZLLL.LIZIZ(), c1gqr)) {
                    c1gq4.LJ.put(c1gq6, c1gq1);
                    C1GQ5 c1gq5 = c1gq4.LIZLLL;
                    c1gq5.getClass();
                    if (Intrinsics.areEqual(c1gq5.b.LIZLLL.LIZIZ(), c1gqr)) {
                        c1gq5.c.put(c1gq6.a, c1gq6);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("direct run task ");
        sb2.append(c1gq6.a);
        sb2.append(' ');
        C284470Ayg.LJI(StringBuilderCache.release(sb2));
        c1gq6.LIZ(new InterfaceC2336181GQb<C1GQ6>() { // from class: X.1GQG
            @Override // X.InterfaceC2336181GQb
            public final void LIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZJ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                iWidgetVisibilityControl.setWidgetInVisible();
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZLLL(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                iWidgetVisibilityControl.setWidgetVisible();
            }
        });
        c1gq6.b.LIZLLL.transition(C1GQA.LIZ, null);
        c1gq6.LIZIZ(true);
    }
}
