package com.ss.android.ugc.aweme.exit;

import X.C1G8Y;
import X.HandlerC2376601Htv;
import Y.AConsumerS137S0100000_50;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Message;
import android.os.Process;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.exit.Checker;
import com.ss.android.ugc.aweme.exit.Summary;
import com.ss.android.ugc.aweme.exit.service.IExitReasonService;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.power.monitor.PowerMonitorService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes47.dex */
public class ExitReasonServiceImpl implements IExitReasonService {
    public static volatile ExitReasonServiceImpl LIZ;

    public static ExitReasonServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ExitReasonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ExitReasonServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.exit.service.IExitReasonService
    public final void LIZ(Context context, C1G8Y c1g8y) {
        if (Checker.LJI == null) {
            synchronized (Checker.class) {
                if (Checker.LJI == null) {
                    Checker.LJI = new Checker();
                }
            }
        }
        Checker checker = Checker.LJI;
        if (Build.VERSION.SDK_INT < 30) {
            checker.getClass();
            return;
        }
        checker.LIZJ = context;
        checker.LIZIZ = c1g8y;
        TransmitHandler transmitHandler = new TransmitHandler(checker, LegoExecutor.INSTANCE.getLegoHandler().getLooper()) { // from class: X.1Htv
            public final Checker r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                int i;
                float fFloatValue;
                int i2 = message.what;
                int i3 = 0;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 21) {
                            switch (i2) {
                                case 10:
                                    Checker checker2 = this.r;
                                    QmiHandler.removeMessages2(checker2.LIZLLL, 12);
                                    checker2.LIZ(2, checker2.LIZIZ.LIZ, null);
                                    break;
                                case 11:
                                    Checker checker3 = this.r;
                                    QmiHandler.removeMessages2(checker3.LIZLLL, 2);
                                    checker3.LIZ(12, checker3.LIZIZ.LIZIZ, null);
                                    break;
                                case 12:
                                    Checker checker4 = this.r;
                                    Summary summaryLIZ = checker4.LIZ.LIZ();
                                    if (summaryLIZ != null && summaryLIZ.pid != 0) {
                                        summaryLIZ.exitType = 210;
                                        summaryLIZ.exitDes = "BACK-TIMEOUT";
                                        checker4.LIZIZ(summaryLIZ);
                                        checker4.LIZ.LIZIZ();
                                        break;
                                    }
                                    break;
                            }
                            return;
                        }
                        Checker checker5 = this.r;
                        C1263970it6 c1263970it6 = (C1263970it6) message.obj;
                        C2376621Htx c2376621Htx = checker5.LIZ.LIZJ;
                        c2376621Htx.LJIIJJI++;
                        float f = c2376621Htx.LJIIL;
                        float f2 = c1263970it6.LJI;
                        c2376621Htx.LJIIL = f + f2;
                        c2376621Htx.LJIILIIL++;
                        c2376621Htx.LJIILJJIL += f2;
                        return;
                    }
                    Checker checker6 = this.r;
                    checker6.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2376611Htw c2376611Htw = checker6.LIZ;
                    C2376621Htx c2376621Htx2 = c2376611Htw.LIZJ;
                    c2376621Htx2.LIZ++;
                    c2376621Htx2.LIZIZ = jCurrentTimeMillis;
                    int i4 = (c2376611Htw.LJ + 1) % 15;
                    c2376611Htw.LJ = i4;
                    C2376631Hty[] c2376631HtyArr = c2376611Htw.LJFF;
                    C2376631Hty c2376631Hty = c2376631HtyArr[i4];
                    if (c2376631Hty == null) {
                        c2376631Hty = new C2376631Hty();
                        c2376631HtyArr[i4] = c2376631Hty;
                    }
                    c2376631Hty.LIZ = jCurrentTimeMillis;
                    c2376631Hty.LIZIZ = c2376621Htx2.LJIILIIL;
                    c2376631Hty.LIZJ = c2376621Htx2.LJIILJJIL;
                    c2376621Htx2.LJIILIIL = 0;
                    c2376621Htx2.LJIILJJIL = 0.0f;
                    long jMaxMemory = Runtime.getRuntime().maxMemory();
                    long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                    if (jFreeMemory > 0) {
                        fFloatValue = new BigDecimal(jFreeMemory).divide(new BigDecimal(jMaxMemory), 2, 4).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    c2376631Hty.LIZLLL = fFloatValue;
                    c2376631Hty.LJ = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-count"));
                    c2376631Hty.LJFF = TTNetInit.getEffectiveConnectionType();
                    C20156813n9 c20156813n9LIZIZ = PowerMonitorService.LIZJ().LIZIZ();
                    if (c20156813n9LIZIZ != null) {
                        c2376631Hty.LJI = c20156813n9LIZIZ.LJFF;
                        c2376631Hty.LJII = c20156813n9LIZIZ.LIZLLL;
                    }
                    C2376621Htx c2376621Htx3 = checker6.LIZ.LIZJ;
                    c2376621Htx3.LJII = AppMonitor.INSTANCE.getForegroundUseTime(jCurrentTimeMillis) / 1000;
                    c2376621Htx3.LJIIIIZZ = (jCurrentTimeMillis - C997103oM.LIZ.LJIIIIZZ) / 1000;
                    C1261580ipF c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIIL);
                    if (c1261580ipFLIZ != null && (c1261580ipFLIZ.LIZIZ() instanceof C1267680iz5)) {
                        c2376621Htx3.LJIIIZ = ((AbstractC1267670iz4) c1261580ipFLIZ.LIZIZ()).LIZJ;
                    }
                    C1261580ipF c1261580ipFLIZ2 = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL);
                    if (c1261580ipFLIZ2 != null && (c1261580ipFLIZ2.LIZIZ() instanceof C1267690iz6)) {
                        c2376621Htx3.LJIIJ = ((AbstractC1267670iz4) c1261580ipFLIZ2.LIZIZ()).LIZJ;
                    }
                    C2376611Htw c2376611Htw2 = checker6.LIZ;
                    c2376611Htw2.getClass();
                    Summary summary = new Summary();
                    summary.exitType = 0;
                    summary.exitDes = "Timer";
                    C2376621Htx c2376621Htx4 = c2376611Htw2.LIZJ;
                    summary.pid = c2376621Htx4.LIZJ;
                    summary.lastBootTime = c2376621Htx4.LIZLLL;
                    summary.lastUseTime = c2376621Htx4.LJ;
                    summary.lastWallTime = c2376621Htx4.LJFF;
                    summary.bootTime = c2376621Htx4.LJI;
                    summary.useTime = c2376621Htx4.LJII;
                    summary.wallTime = c2376621Htx4.LJIIIIZZ;
                    summary.sampleTime = c2376621Htx4.LIZIZ;
                    long j = c2376621Htx4.LJIIJJI;
                    summary.blockCount = j;
                    if (j <= 0) {
                        summary.blockRatio = 0.0f;
                    } else {
                        summary.blockRatio = c2376621Htx4.LJIIL / j;
                    }
                    summary.act = c2376621Htx4.LJIIIZ;
                    summary.frag = c2376621Htx4.LJIIJ;
                    int length = c2376611Htw2.LIZLLL.length;
                    summary.stages = new Summary.Stage[length];
                    int length2 = c2376611Htw2.LJFF.length;
                    int i5 = c2376611Htw2.LJ;
                    int i6 = i5 + length2;
                    int i7 = 0;
                    while (i6 > i5) {
                        C2376631Hty c2376631Hty2 = c2376611Htw2.LJFF[i6 % length2];
                        if (c2376631Hty2 == null) {
                            break;
                        }
                        i7++;
                        for (int i8 = 0; i8 < length; i8++) {
                            if (i7 <= c2376611Htw2.LIZLLL[i8]) {
                                Summary.Stage[] stageArr = summary.stages;
                                if (stageArr[i8] == null) {
                                    stageArr[i8] = new Summary.Stage();
                                    summary.stages[i8].type = c2376611Htw2.LIZLLL[i8];
                                }
                                Summary.Stage stage = summary.stages[i8];
                                stage.ts = c2376631Hty2.LIZ;
                                stage.blockCount += c2376631Hty2.LIZIZ;
                                stage.blockRatioAvg += c2376631Hty2.LIZJ;
                                stage.javaMemRatio = c2376631Hty2.LIZLLL;
                                stage.blockGcCount = c2376631Hty2.LJ;
                                stage.regulateNet(c2376631Hty2.LJFF);
                                stage.temperature = c2376631Hty2.LJI;
                                stage.battery = c2376631Hty2.LJII;
                            }
                        }
                        i6--;
                        i3 = 0;
                    }
                    while (i3 < c2376611Htw2.LIZLLL.length) {
                        summary.stages[i3].regulateBlock();
                        i3++;
                    }
                    c2376611Htw2.LIZ.storeInt("last_pid", c2376611Htw2.LIZJ.LIZJ);
                    c2376611Htw2.LIZ.storeString("last_data", GsonProtectorUtils.toJson(c2376611Htw2.LIZIZ, summary));
                    checker6.LIZ(2, checker6.LIZIZ.LIZ, null);
                    return;
                }
                final Checker checker7 = this.r;
                checker7.getClass();
                long j2 = C997103oM.LIZ.LJIIIIZZ;
                int iMyPid = Process.myPid();
                Summary summaryLIZ2 = checker7.LIZ.LIZ();
                if (summaryLIZ2 != null && summaryLIZ2.pid != 0) {
                    if (Build.VERSION.SDK_INT < 30) {
                        summaryLIZ2.exitType = 404;
                        summaryLIZ2.exitDes = "API VERSION";
                    } else {
                        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) checker7.LIZJ.getSystemService("activity")).getHistoricalProcessExitReasons(checker7.LIZJ.getPackageName(), summaryLIZ2.pid, 1);
                        if (historicalProcessExitReasons.isEmpty()) {
                            summaryLIZ2.exitType = 404;
                            summaryLIZ2.exitDes = "KILL-EMPTY";
                        } else {
                            ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(0);
                            if (applicationExitInfo == null) {
                                summaryLIZ2.exitType = 404;
                                summaryLIZ2.exitDes = "KILL-NONE";
                            } else {
                                int reason = applicationExitInfo.getReason();
                                int iIntValue = ((Integer) Reflect.on(applicationExitInfo).call("getSubReason").get()).intValue();
                                if (applicationExitInfo.getTimestamp() - summaryLIZ2.sampleTime < checker7.LIZIZ.LIZIZ) {
                                    if (reason != 8) {
                                        if (reason != 10) {
                                            if (reason != 13) {
                                                if (reason != 16) {
                                                    switch (reason) {
                                                        case 1:
                                                            i = 150;
                                                            break;
                                                        case 2:
                                                            i = 110;
                                                            break;
                                                        case 3:
                                                            i = 111;
                                                            break;
                                                        case 4:
                                                            i = BuildConfig.VERSION_CODE;
                                                            break;
                                                        case 5:
                                                            i = 122;
                                                            break;
                                                        case 6:
                                                            i = 120;
                                                            break;
                                                        default:
                                                            i = com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE;
                                                            break;
                                                    }
                                                } else {
                                                    i = 140;
                                                }
                                            } else {
                                                i = 130;
                                            }
                                        } else if (iIntValue != 21) {
                                            if (iIntValue != 22) {
                                                i = BalanceExecutionNormalLow.ID;
                                            } else {
                                                i = 162;
                                            }
                                        } else {
                                            i = 161;
                                        }
                                    } else {
                                        i = 141;
                                    }
                                    summaryLIZ2.exitType = i;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("KILL-");
                                    sb.append(reason);
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                    sb.append(iIntValue);
                                    summaryLIZ2.exitDes = StringBuilderCache.release(sb);
                                } else {
                                    summaryLIZ2.exitType = 210;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("KILL-TIMEOUT-");
                                    sb2.append(reason);
                                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                    sb2.append(iIntValue);
                                    summaryLIZ2.exitDes = StringBuilderCache.release(sb2);
                                }
                            }
                        }
                    }
                    checker7.LIZIZ(summaryLIZ2);
                    checker7.LIZ.LIZIZ();
                }
                C2376621Htx c2376621Htx5 = checker7.LIZ.LIZJ;
                c2376621Htx5.LIZJ = iMyPid;
                c2376621Htx5.LJI = j2;
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS137S0100000_50(checker7, 34));
                BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.1G44
                    @Override // X.InterfaceC1268560j0V
                    public final void LJJIL(C1263970it6 c1263970it62) {
                        checker7.LIZ(21, 0L, c1263970it62);
                    }
                });
                checker7.LIZ(2, checker7.LIZIZ.LIZ, null);
            }

            {
                super(looper);
                this.r = checker;
            }
        };
        QmiHandler.setName2(transmitHandler, "Checker_start_mAsyncHandler");
        checker.LIZLLL = (HandlerC2376601Htv) transmitHandler;
        checker.LIZ(1, 0L, null);
    }
}
