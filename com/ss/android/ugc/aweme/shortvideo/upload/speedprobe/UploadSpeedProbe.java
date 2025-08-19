package com.ss.android.ugc.aweme.shortvideo.upload.speedprobe;

import X.C1G59;
import X.C21444718pO;
import X.C21450118qG;
import X.C21450218qH;
import X.C21450418qJ;
import X.C21450518qK;
import X.C21450618qL;
import X.C21450718qM;
import X.C2268001Dj9;
import X.C2268221DjV;
import X.C530450KkS;
import X.C754240TbX;
import X.C765500Tth;
import X.RunnableC21450818qN;
import com.benchmark.strategy.nativePort.ByteBenchFeatureCenterPort;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.bduploader.BDNetworkRouter;
import com.ss.bduploader.BDNetworkSpeedTest;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class UploadSpeedProbe {
    public static final StateMachine LIZ = new StateMachine();
    public static final int LIZIZ = SettingsManager.getInstance().getIntValue("creative_upload_speed_probe_mode", 0);

    public static final class UploadSpeedProbeFailException extends RuntimeException {
    }

    public static final class StateMachine {
        public Disposable LIZIZ;
        public BDNetworkSpeedTest LIZJ;
        public BDNetworkRouter LIZLLL;
        public State LIZ = new State(this) { // from class: X.18qL
            public final String toString() {
                return "New";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
            public final void LJII() {
                if (UploadSpeedProbe.LIZIZ == 0) {
                    this.LIZ.LJFF();
                } else {
                    this.LIZ.LJ();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateMachine");
            }
        };
        public final C754240TbX LJ = new C754240TbX(ABManager.getInstance().getIntValue(true, "upload_speed_probe_min_gap", 31744, 300000), false);

        public static abstract class State {
            public final StateMachine LIZ;

            public void LIZ() {
                LIZLLL("cancel");
            }

            public String LIZIZ() {
                return toString();
            }

            public void LJFF() {
                UploadSpeedProbe.LJ("failed on not running");
            }

            public void LJII() {
                LIZLLL("start");
            }

            public static final class Complete extends State {
                public final C21444718pO LIZIZ;

                @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
                public final String LIZIZ() {
                    return "Complete";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
                public final void LJII() {
                    C754240TbX.LIZ(this.LIZ.LJ, new ALambdaS875S0100000_44(this, 540));
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Complete:");
                    sb.append(this.LIZIZ);
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Complete(StateMachine stateMachine, C21444718pO result) {
                    super(stateMachine);
                    Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.LIZIZ = result;
                }
            }

            public void LIZJ() {
                final StateMachine stateMachine = this.LIZ;
                stateMachine.LIZ(new State(stateMachine) { // from class: X.18qK
                    public final String toString() {
                        return "Invalid";
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
                    public final void LJII() {
                        if (UploadSpeedProbe.LIZIZ == 0) {
                            this.LIZ.LJFF();
                        } else {
                            this.LIZ.LJ();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(stateMachine);
                        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
                    }
                });
            }

            public State(StateMachine stateMachine) {
                this.LIZ = stateMachine;
            }

            public void LJ(Complete result) {
                Intrinsics.checkNotNullParameter(result, "result");
                UploadSpeedProbe.LJ("complete on not running or fast result");
            }

            public void LJI(C21450118qG result) {
                Intrinsics.checkNotNullParameter(result, "result");
                UploadSpeedProbe.LJ("fastResult on not running");
            }

            public final void LIZLLL(String str) {
                StateMachine stateMachine = UploadSpeedProbe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("State:");
                sb.append(LIZIZ());
                sb.append(" has not implement method:");
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }

        public final void LJ() {
            LIZLLL(new C21450218qH(this));
            ThreadPoolHelper.getSerialExecutor().execute(new RunnableC21450818qN(new ALambdaS875S0100000_44(this, 542)));
        }

        public final void LJFF() {
            LIZLLL(new C21450218qH(this));
            ThreadPoolHelper.getSerialExecutor().execute(new RunnableC21450818qN(new ALambdaS875S0100000_44(this, 543)));
        }

        public final synchronized void LIZJ(State.Complete complete) {
            this.LIZ.LJ(complete);
        }

        public final void LIZ(State state) {
            LIZLLL(state);
            if (state instanceof C21450118qG) {
                double d = ((C21450118qG) state).LIZIZ.LIZ;
                if (C2268001Dj9.LJIJI.LIZIZ()) {
                    ByteBenchFeatureCenterPort.LIZJ(d);
                }
                StateMachine stateMachine = UploadSpeedProbe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update ByteBench feature, FastResult, upload_speed_probe: ");
                sb.append(r6.LIZIZ.LIZ);
                StringBuilderCache.release(sb);
            }
        }

        public final void LIZIZ(State.Complete complete) {
            C754240TbX c754240TbX = this.LJ;
            c754240TbX.getClass();
            c754240TbX.LIZJ = System.currentTimeMillis();
            LIZLLL(complete);
            double d = complete.LIZIZ.LIZ;
            if (C2268001Dj9.LJIJI.LIZIZ()) {
                ByteBenchFeatureCenterPort.LIZJ(d);
            }
            StateMachine stateMachine = UploadSpeedProbe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update ByteBench feature, CompleteResult, upload_speed_probe: ");
            sb.append(complete.LIZIZ.LIZ);
            StringBuilderCache.release(sb);
        }

        public final void LIZLLL(State state) {
            StateMachine stateMachine = UploadSpeedProbe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZIZ());
            sb.append(" change to ");
            sb.append(state);
            UploadSpeedProbe.LIZLLL(StringBuilderCache.release(sb), true);
            this.LIZ = state;
        }
    }

    @JvmStatic
    public static final void LIZ() {
        StateMachine stateMachine = LIZ;
        synchronized (stateMachine) {
            stateMachine.LIZ.LIZ();
        }
    }

    @JvmStatic
    public static final void LIZJ() {
        if (C2268221DjV.LIZ().getAccountService().isChildrenMode()) {
            return;
        }
        if (!NetUtils.LIZLLL(C765500Tth.LIZIZ())) {
            if (NetUtils.LIZIZ(C765500Tth.LIZIZ())) {
                C2268221DjV.LIZ().LJJJJIZL().getClass();
                if (!FreeFlowStrategy.LIZJ().shouldPlay(false)) {
                    return;
                }
            } else {
                return;
            }
        }
        StateMachine stateMachine = LIZ;
        synchronized (stateMachine) {
            stateMachine.LIZ.LJII();
        }
    }

    @JvmStatic
    public static final UploadSpeedInfo LIZIZ() {
        StateMachine.State state;
        UploadSpeedInfo uploadSpeedInfo;
        LIZ();
        StateMachine stateMachine = LIZ;
        synchronized (stateMachine) {
            state = stateMachine.LIZ;
        }
        if (state instanceof StateMachine.State.Complete) {
            C21444718pO c21444718pO = ((StateMachine.State.Complete) state).LIZIZ;
            uploadSpeedInfo = new UploadSpeedInfo(c21444718pO.LIZ, c21444718pO.LIZIZ, c21444718pO.LIZLLL, c21444718pO.LJ, -1);
        } else if (state instanceof C21450618qL) {
            uploadSpeedInfo = new UploadSpeedInfo(-6L, "", -6L, -6L, -1);
        } else if (state instanceof C21450518qK) {
            uploadSpeedInfo = new UploadSpeedInfo(-7L, "", -6L, -6L, -1);
        } else if (state instanceof C21450418qJ) {
            C21444718pO c21444718pO2 = ((C21450418qJ) state).LIZIZ;
            if (c21444718pO2 == null) {
                uploadSpeedInfo = new UploadSpeedInfo(-5L, "", -6L, -6L, -1);
            } else {
                uploadSpeedInfo = new UploadSpeedInfo(c21444718pO2.LIZ, c21444718pO2.LIZIZ, c21444718pO2.LIZLLL, c21444718pO2.LJ, -1);
            }
        } else if (state instanceof C21450718qM) {
            uploadSpeedInfo = new UploadSpeedInfo(-4L, "", -6L, -6L, -1);
        } else {
            if (!(state instanceof C21450218qH) && !(state instanceof C21450118qG)) {
                throw new NoWhenBranchMatchedException();
            }
            LJ("get speed when running and fast result");
            uploadSpeedInfo = new UploadSpeedInfo(-8L, "", -6L, -6L, -1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSpeed:");
        sb.append(uploadSpeedInfo);
        StringBuilderCache.release(sb);
        return uploadSpeedInfo;
    }

    /* loaded from: classes24.dex */
    public static final class FetchAuthKeyConfigFailException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FetchAuthKeyConfigFailException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FetchAuthKeyConfigFailException(String message, Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    public static void LJ(String str) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadSpeedProbe : ");
        sb.append(str);
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        Throwable th = new Throwable();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UploadSpeedProbe : ");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strRelease);
    }

    public static void LIZLLL(String str, boolean z) {
        if (z) {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadSpeedProbe : ");
            sb.append(str);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        }
    }
}
