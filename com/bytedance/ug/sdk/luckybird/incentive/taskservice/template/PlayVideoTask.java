package com.bytedance.ug.sdk.luckybird.incentive.taskservice.template;

import X.AbstractC1137330faq;
import X.AbstractC1137430fb0;
import X.C1135780fYL;
import X.C1137170faa;
import X.C1137200fad;
import X.C1137210fae;
import X.C1137220faf;
import X.C1137260faj;
import X.C1137290fam;
import X.C1137320fap;
import X.C1137350fas;
import X.C1137440fb1;
import X.C790710UtG;
import X.InterfaceC1106450en2;
import X.InterfaceC1135480fXr;
import X.InterfaceC1136370fZI;
import X.InterfaceC1137180fab;
import X.InterfaceC1137250fai;
import X.InterfaceC1137460fb3;
import X.InterfaceC1137470fb4;
import X.InterfaceC1137570fbE;
import X.InterfaceC1137590fbG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState;
import com.bytedance.ug.sdk.luckybird.commonability.timer.TimerState;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class PlayVideoTask extends AbstractC1137430fb0 implements InterfaceC1137470fb4 {
    public static volatile boolean LJIIIIZZ;
    public static final CopyOnWriteArrayList<InterfaceC1135480fXr> LJIIIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<InterfaceC1106450en2> LJIIJ = new CopyOnWriteArrayList<>();
    public InterfaceC1137590fbG LJ;
    public C1137320fap LJFF;
    public InterfaceC1137570fbE LJI;
    public final Function2<LuckyVideoPlayState, LuckyVideoPlayState, Unit> LJII;

    @Override // X.AbstractC1137330faq, com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public void release() {
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        super.release();
        this.LJ = null;
        this.LJI = null;
        C1137320fap c1137320fap = this.LJFF;
        if (c1137320fap != null) {
            c1137320fap.LIZLLL();
        }
        this.LJFF = null;
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
            interfaceC1136370fZILIZJ.LIZLLL(this.LJII);
        }
    }

    public JsonObject LJIIJJI() {
        Map<String, Object> map;
        Object obj;
        String string;
        InterfaceC1137180fab interfaceC1137180fab;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse swipe data ");
        sb.append(this);
        C1137170faa.LIZ(3, "PlayVideoTask", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        C1137220faf c1137220faf = C1137260faj.LIZ;
        if (c1137220faf != null && (interfaceC1137180fab = c1137220faf.LIZ) != null) {
            interfaceC1137180fab.LIZLLL(jsonObject);
        }
        C1135780fYL c1135780fYL = this.LIZLLL;
        if (c1135780fYL != null && (map = c1135780fYL.LJFF) != null && (obj = map.get("playlet_token")) != null && (string = obj.toString()) != null) {
            jsonObject.addProperty("playlet_token", string);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parse swipe data ");
        sb2.append(jsonObject);
        C1137170faa.LIZ(3, "PlayVideoTask", StringBuilderCache.release(sb2));
        return jsonObject;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask$updateCountDownData$1] */
    public final void LJIIL() {
        int iLIZ;
        String str;
        InterfaceC1137180fab interfaceC1137180fab;
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        String strLIZIZ;
        InterfaceC1136370fZI interfaceC1136370fZILIZJ2;
        InterfaceC1137180fab interfaceC1137180fab2;
        String str2;
        C1137350fas c1137350fas;
        C1137350fas c1137350fas2;
        C1135780fYL c1135780fYL = this.LIZLLL;
        if (c1135780fYL != null) {
            iLIZ = c1135780fYL.LIZ();
        } else {
            iLIZ = 0;
        }
        if (iLIZ == 0) {
            C1137170faa.LIZ(3, "PlayVideoTask", "initCountDownLogic duration == 0");
            return;
        }
        C1137290fam c1137290fam = this.LIZ;
        C1137320fap c1137320fap = null;
        if (c1137290fam != null && (c1137350fas2 = c1137290fam.LIZJ) != null) {
            str = c1137350fas2.LJ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "swipe_up")) {
            C1137290fam c1137290fam2 = this.LIZ;
            if (c1137290fam2 != null && (c1137350fas = c1137290fam2.LIZJ) != null) {
                str2 = c1137350fas.LIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, "SLIDE_UP")) {
                C1137170faa.LIZ(3, "PlayVideoTask", "下滑接口数据，不消费计时逻辑");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1initCountDownLogic ");
        sb.append(iLIZ);
        sb.append(", timer: ");
        sb.append(this.LJFF);
        C1137170faa.LIZ(3, "PlayVideoTask", StringBuilderCache.release(sb));
        C1137320fap c1137320fap2 = this.LJFF;
        long j = 300;
        if (c1137320fap2 == null) {
            ?? r11 = new InterfaceC1137460fb3() { // from class: com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask$updateCountDownData$1
                @Override // X.InterfaceC1137460fb3
                public final void onFinish() {
                    final PlayVideoTask playVideoTask = this.LIZ;
                    FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask$updateCountDownData$1$onFinish$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            C1137170faa.LIZ(3, "PlayVideoTask", "onFinish");
                            PlayVideoTask playVideoTask2 = playVideoTask;
                            InterfaceC1137570fbE interfaceC1137570fbE = playVideoTask2.LJI;
                            if (interfaceC1137570fbE != null) {
                                C1137320fap c1137320fap3 = playVideoTask2.LJFF;
                                if (c1137320fap3 != null) {
                                    i = (int) c1137320fap3.LIZIZ;
                                } else {
                                    i = 0;
                                }
                                interfaceC1137570fbE.onProgressUpdate(0, i);
                            }
                            AbstractC1137330faq.LJIIIZ(playVideoTask.LJIIJJI(), AFLambdaS383S0000000_25.get$arr$(226));
                            Iterator<InterfaceC1135480fXr> it = PlayVideoTask.LJIIIZ.iterator();
                            while (it.hasNext()) {
                                InterfaceC1135480fXr next = it.next();
                                if (next != null) {
                                    next.onPause();
                                }
                            }
                        }
                    });
                }

                @Override // X.InterfaceC1137460fb3
                public final void onPause() {
                    C1137170faa.LIZ(3, "PlayVideoTask", "onPause");
                    Iterator<InterfaceC1135480fXr> it = PlayVideoTask.LJIIIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC1135480fXr next = it.next();
                        if (next != null) {
                            next.onPause();
                        }
                    }
                }

                @Override // X.InterfaceC1137460fb3
                public final void onResume() {
                    C1137170faa.LIZ(3, "PlayVideoTask", "onResume");
                    Iterator<InterfaceC1135480fXr> it = PlayVideoTask.LJIIIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC1135480fXr next = it.next();
                        if (next != null) {
                            next.onStart();
                        }
                    }
                }

                @Override // X.InterfaceC1137460fb3
                public final void onStart() {
                    C1137170faa.LIZ(3, "PlayVideoTask", "onStart");
                    Iterator<InterfaceC1135480fXr> it = PlayVideoTask.LJIIIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC1135480fXr next = it.next();
                        if (next != null) {
                            next.onStart();
                        }
                    }
                }

                @Override // X.InterfaceC1137460fb3
                public final void onStopped() {
                    C1137170faa.LIZ(3, "PlayVideoTask", "onStopped");
                    Iterator<InterfaceC1135480fXr> it = PlayVideoTask.LJIIIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC1135480fXr next = it.next();
                        if (next != null) {
                            next.onPause();
                        }
                    }
                }

                @Override // X.InterfaceC1137460fb3
                public final void onTick(long j2) {
                    long j3;
                    int i;
                    PlayVideoTask playVideoTask = this.LIZ;
                    InterfaceC1137570fbE interfaceC1137570fbE = playVideoTask.LJI;
                    if (interfaceC1137570fbE != null) {
                        C1137320fap c1137320fap3 = playVideoTask.LJFF;
                        if (c1137320fap3 != null) {
                            j3 = c1137320fap3.LIZIZ;
                        } else {
                            j3 = 0;
                        }
                        int i2 = (int) (j3 - j2);
                        if (c1137320fap3 != null) {
                            i = (int) c1137320fap3.LIZIZ;
                        } else {
                            i = 0;
                        }
                        interfaceC1137570fbE.onProgressUpdate(i2, i);
                    }
                }
            };
            long j2 = iLIZ;
            C1137220faf c1137220faf = C1137260faj.LIZ;
            if (c1137220faf != null && (interfaceC1137180fab2 = c1137220faf.LIZ) != null) {
                interfaceC1137180fab2.LIZIZ();
            } else {
                j = 200;
            }
            C1137290fam c1137290fam3 = this.LIZ;
            if (c1137290fam3 == null || (strLIZIZ = C1137440fb1.LIZIZ(c1137290fam3)) == null) {
                strLIZIZ = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Creating countDownTimer,duration: ");
            sb2.append(j2);
            sb2.append(",countDownInterval: ");
            sb2.append(j);
            sb2.append(", from: ");
            sb2.append(strLIZIZ);
            C1137170faa.LIZ(4, "TimerFactory", StringBuilderCache.release(sb2));
            if (j2 <= 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Start interrupted: invalid duration (");
                sb3.append(j2);
                sb3.append(" ms)");
                C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb3));
            } else if (j <= 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Start interrupted: invalid countDownInterval (");
                sb4.append(j);
                sb4.append(" ms)");
                C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb4));
            } else {
                c1137320fap = new C1137320fap(r11, j2, j, strLIZIZ);
            }
            this.LJFF = c1137320fap;
            C1137200fad c1137200fad = C1137210fae.LIZIZ;
            if (c1137200fad != null && (interfaceC1136370fZILIZJ2 = c1137200fad.LIZJ()) != null) {
                this.LJII.invoke(interfaceC1136370fZILIZJ2.getPlayState(), interfaceC1136370fZILIZJ2.getPlayState());
            }
        } else {
            if (c1137320fap2.LIZIZ != iLIZ || c1137320fap2.LJII == TimerState.FINISHED) {
                long j3 = iLIZ;
                C1137220faf c1137220faf2 = C1137260faj.LIZ;
                if (c1137220faf2 != null && (interfaceC1137180fab = c1137220faf2.LIZ) != null) {
                    interfaceC1137180fab.LIZIZ();
                } else {
                    j = 200;
                }
                c1137320fap2.LJ(j3, j);
            }
            C1135780fYL c1135780fYL2 = this.LIZLLL;
            if (c1135780fYL2 != null) {
                Float fValueOf = Float.valueOf(c1135780fYL2.LJII);
                if (fValueOf.floatValue() != 0.0f) {
                    float fFloatValue = fValueOf.floatValue();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("1has progress data need recover progress data:");
                    sb5.append(fFloatValue);
                    C1137170faa.LIZ(4, "PlayVideoTask", StringBuilderCache.release(sb5));
                    C1137320fap c1137320fap3 = this.LJFF;
                    if (c1137320fap3 != null) {
                        c1137320fap3.LJIIIIZZ(fFloatValue);
                    }
                }
            }
        }
        C1137200fad c1137200fad2 = C1137210fae.LIZIZ;
        if (c1137200fad2 != null && (interfaceC1136370fZILIZJ = c1137200fad2.LIZJ()) != null) {
            interfaceC1136370fZILIZJ.LIZLLL(this.LJII);
            interfaceC1136370fZILIZJ.LIZIZ(this.LJII);
        }
    }

    @Override // X.InterfaceC1137470fb4
    public final void LJII(InterfaceC1137590fbG interfaceC1137590fbG) {
        this.LJ = interfaceC1137590fbG;
    }

    @Override // X.InterfaceC1137470fb4
    public final void LJI(InterfaceC1137570fbE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = listener;
    }

    @Override // X.InterfaceC1137480fb5
    public final void LIZIZ(C1137290fam c1137290fam) {
        C1137170faa.LIZ(3, "PlayVideoTask", "onDataChanged");
        LJIIL();
    }

    @Override // X.InterfaceC1137480fb5
    public void LJIIIIZZ(IBaseTask.STATUS status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == IBaseTask.STATUS.INIT) {
            LJIIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayVideoTask(C1137290fam taskData) {
        super(taskData);
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        this.LJII = new ALambdaS601S0200000_25(this, taskData, 4);
    }

    public final void LJIIJ(String str, boolean z) {
        String strLIZ;
        TimerState timerState;
        String str2;
        InterfaceC1137250fai interfaceC1137250faiLIZ;
        C790710UtG currentScene;
        InterfaceC1137180fab interfaceC1137180fab;
        InterfaceC1137180fab interfaceC1137180fab2;
        C1137220faf c1137220faf = C1137260faj.LIZ;
        TimerState timerState2 = null;
        if (c1137220faf != null && (interfaceC1137180fab2 = c1137220faf.LIZ) != null) {
            strLIZ = interfaceC1137180fab2.LIZ();
        } else {
            strLIZ = null;
        }
        boolean z2 = true;
        if (Intrinsics.areEqual(strLIZ, "start")) {
            if (z) {
                Iterator<InterfaceC1106450en2> it = LJIIJ.iterator();
                while (it.hasNext()) {
                    InterfaceC1106450en2 next = it.next();
                    if (next != null) {
                        next.onStart();
                    }
                }
            } else if (!z) {
                Iterator<InterfaceC1106450en2> it2 = LJIIJ.iterator();
                while (it2.hasNext()) {
                    InterfaceC1106450en2 next2 = it2.next();
                    if (next2 != null) {
                        next2.onPause();
                    }
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (this.LJFF == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkTimer timer is null scene:");
            sb.append(str);
            sb.append(", matchPlay:");
            sb.append(z);
            C1137170faa.LIZ(4, "PlayVideoTask", StringBuilderCache.release(sb));
            return;
        }
        LJIIIIZZ = z;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkTimer, ");
        sb2.append(z);
        C1137170faa.LIZ(3, "PlayVideoTask", StringBuilderCache.release(sb2));
        C1137220faf c1137220faf2 = C1137260faj.LIZ;
        if (c1137220faf2 != null && (interfaceC1137180fab = c1137220faf2.LIZ) != null && interfaceC1137180fab.LJ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkTimer isPendantUpdating return scene:");
            sb3.append(str);
            sb3.append(", matchPlay:");
            sb3.append(z);
            C1137170faa.LIZ(4, "PlayVideoTask", StringBuilderCache.release(sb3));
            return;
        }
        InterfaceC1137590fbG interfaceC1137590fbG = this.LJ;
        if (interfaceC1137590fbG != null) {
            if (str == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("video_play_");
                C1137200fad c1137200fad = C1137210fae.LIZIZ;
                if (c1137200fad != null && (interfaceC1137250faiLIZ = c1137200fad.LIZ()) != null && (currentScene = interfaceC1137250faiLIZ.getCurrentScene()) != null) {
                    str2 = currentScene.LIZ;
                } else {
                    str2 = null;
                }
                sb4.append(str2);
                str = StringBuilderCache.release(sb4);
            }
            z = interfaceC1137590fbG.LIZ(str, z);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("afterCheckTimer, ");
        sb5.append(z);
        C1137170faa.LIZ(3, "PlayVideoTask", StringBuilderCache.release(sb5));
        if (z) {
            C1137320fap c1137320fap = this.LJFF;
            if (c1137320fap != null) {
                timerState = c1137320fap.LJII;
            } else {
                timerState = null;
            }
            TimerState timerState3 = TimerState.PAUSED;
            if (timerState == timerState3) {
                if (c1137320fap != null) {
                    if (c1137320fap.LJII == timerState3) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Timer resumed, remaining time: ");
                        sb6.append(c1137320fap.LJFF);
                        sb6.append(" ms");
                        C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb6));
                        c1137320fap.LJII = TimerState.RUNNING;
                        InterfaceC1137460fb3 interfaceC1137460fb3 = c1137320fap.LIZ;
                        if (interfaceC1137460fb3 != null) {
                            interfaceC1137460fb3.onResume();
                        }
                        c1137320fap.LJFF(c1137320fap.LJFF);
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Timer resumed, Resume failed: invalid state (");
                    sb7.append(c1137320fap.LJII);
                    sb7.append(')');
                    C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb7));
                    return;
                }
                return;
            }
            if (c1137320fap != null) {
                timerState2 = c1137320fap.LJII;
            }
            if (timerState2 == TimerState.FINISHED) {
                LJIIL();
                C1137320fap c1137320fap2 = this.LJFF;
                if (c1137320fap2 == null) {
                    return;
                }
                c1137320fap2.LJI();
                return;
            }
            if (c1137320fap == null) {
                return;
            }
            c1137320fap.LJI();
            return;
        }
        C1137320fap c1137320fap3 = this.LJFF;
        if (c1137320fap3 == null) {
            return;
        }
        TimerState timerState4 = c1137320fap3.LJII;
        if (timerState4 == TimerState.RUNNING) {
            C1137170faa.LIZ(4, "CountDownTimer", "Timer paused, remaining time:");
            c1137320fap3.LIZ();
            c1137320fap3.LJII = TimerState.PAUSED;
            InterfaceC1137460fb3 interfaceC1137460fb32 = c1137320fap3.LIZ;
            if (interfaceC1137460fb32 == null) {
                return;
            }
            interfaceC1137460fb32.onPause();
            return;
        }
        if (timerState4 != TimerState.PAUSED) {
            z2 = false;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("Pause failed: invalid state (");
        sb8.append(c1137320fap3.LJII);
        sb8.append(')');
        String strRelease = StringBuilderCache.release(sb8);
        if (z2) {
            return;
        }
        C1137170faa.LIZ(6, "CountDownTimer", strRelease);
    }
}
