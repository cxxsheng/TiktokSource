package com.ss.android.ugc.campaign.coin.awardpendant.service;

import X.C0JYU;
import X.C1107650eoy;
import X.C1125560fHr;
import X.C1125700fI5;
import X.C1125720fI7;
import X.C1125790fIE;
import X.C1126590fJW;
import X.C1126660fJd;
import X.C537801wT;
import X.InterfaceC1125690fI4;
import X.RunnableC1125630fHy;
import Y.AConsumerS112S0100000_25;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.campaign.coin.awardpendant.rule.BigAwardRuleManager;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import com.ss.android.ugc.campaign.coin.awardpendant.service.TaskRemoteService;
import com.ss.android.ugc.campaign.coin.awardpendant.timer.BigAwardTimerSecondTick;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BigAwardTaskManger implements C0JYU {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static InterfaceC1125690fI4 LJIIJ;
    public static Disposable LJIIJJI;
    public static final BigAwardTaskManger LIZ = new BigAwardTaskManger();
    public static volatile boolean LIZLLL = true;

    public static BigAwardTimerSecondTick LJ() {
        return (BigAwardTimerSecondTick) LJ.getValue();
    }

    public static BehaviorSubject LJFF() {
        return (BehaviorSubject) LJI.getValue();
    }

    public static C1125560fHr LJI() {
        return (C1125560fHr) LJFF.getValue();
    }

    public static void LIZJ() {
        Disposable disposable;
        try {
            Disposable disposable2 = LJIIJJI;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = LJIIJJI) != null) {
                disposable.dispose();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.se.big12", "cletaidis11", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("TaskManger", "taskInfoDispose dispose :" + th);
        }
        LJIIJJI = null;
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(542));
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(545));
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(544));
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(476));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(477));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(543));
    }

    public final void LIZIZ() {
        C1126590fJW c1126590fJW;
        Pair pair = (Pair) LJFF().getValue();
        Object second = null;
        if (pair != null) {
            c1126590fJW = (C1126590fJW) pair.getFirst();
        } else {
            c1126590fJW = null;
        }
        Pair pair2 = (Pair) LJFF().getValue();
        if (pair2 != null) {
            second = pair2.getSecond();
        }
        if (Intrinsics.areEqual(second, "from_init") && c1126590fJW != null) {
            InterfaceC1125690fI4 interfaceC1125690fI4 = LJIIJ;
            if (interfaceC1125690fI4 != null) {
                LIZ.getClass();
                LJ().LIZIZ(interfaceC1125690fI4);
                interfaceC1125690fI4.onDestroy();
            }
            InterfaceC1125690fI4 interfaceC1125690fI4LIZ = C1126660fJd.LIZ(c1126590fJW, LJI(), this);
            interfaceC1125690fI4LIZ.LIZLLL(c1126590fJW);
            LIZ.getClass();
            LJ().LIZ(interfaceC1125690fI4LIZ);
            LJIIJ = interfaceC1125690fI4LIZ;
            LJFF().onNext(new Pair(c1126590fJW, "from_init_actual"));
        }
        if (Intrinsics.areEqual(second, "from_fe_lottery") && c1126590fJW != null) {
            InterfaceC1125690fI4 interfaceC1125690fI42 = LJIIJ;
            if (interfaceC1125690fI42 == null || !interfaceC1125690fI42.LIZIZ(c1126590fJW)) {
                InterfaceC1125690fI4 interfaceC1125690fI43 = LJIIJ;
                if (interfaceC1125690fI43 != null) {
                    LIZ.getClass();
                    LJ().LIZIZ(interfaceC1125690fI43);
                    interfaceC1125690fI43.onDestroy();
                }
                InterfaceC1125690fI4 interfaceC1125690fI4LIZ2 = C1126660fJd.LIZ(c1126590fJW, LJI(), this);
                interfaceC1125690fI4LIZ2.LIZLLL(c1126590fJW);
                LIZ.getClass();
                LJ().LIZ(interfaceC1125690fI4LIZ2);
                LJIIJ = interfaceC1125690fI4LIZ2;
            }
            LJFF().onNext(new Pair(c1126590fJW, "from_fe_lottery_actual"));
        }
    }

    public static void LJIIIIZZ(final C1125720fI7 c1125720fI7) {
        synchronized (BigAwardTaskManger.class) {
            if (!LIZJ) {
                LIZJ = true;
                C537801wT.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger$initTask$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BigAwardTaskManger.LIZ.getClass();
                        BigAwardTaskManger.LJ().LIZJ();
                        BigAwardRuleManager bigAwardRuleManager = BigAwardRuleManager.LIZ;
                        List<String> listLIZLLL = c1125720fI7.LIZLLL();
                        List<String> listLIZJ = c1125720fI7.LIZJ();
                        List<String> listLIZIZ = c1125720fI7.LIZIZ();
                        boolean zLJFF = c1125720fI7.LJFF();
                        boolean zLJII = c1125720fI7.LJII();
                        bigAwardRuleManager.getClass();
                        BigAwardRuleManager.LIZIZ(listLIZLLL, zLJFF, zLJII, listLIZJ, listLIZIZ);
                        BigAwardTaskManger.LIZJ();
                        BigAwardTaskManger.LJIIJJI = BigAwardTaskManger.LJFF().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(596), 131), new AConsumerS112S0100000_25((Function1) AFLambdaS365S0000000_12.get$arr$(915), 131));
                    }
                });
                TaskRequestManager.LIZ("from_init", AFLambdaS383S0000000_25.get$arr$(597));
                CampaignLogger.INSTANCE.i("TaskManger", "initTask end");
            }
        }
    }

    public static void LIZLLL(int i) {
        if (!LIZJ) {
            CampaignLogger.INSTANCE.i("TaskManger", "feLottery but not init, return");
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feLottery lottery:");
        sb.append(i);
        campaignLogger.i("TaskManger", StringBuilderCache.release(sb));
        if (i != 0) {
            if (i != 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("feLottery but not right, lottery:");
                sb2.append(i);
                campaignLogger.i("TaskManger", StringBuilderCache.release(sb2));
                return;
            }
            TaskRequestManager.LIZ("from_fe_lottery", AFLambdaS383S0000000_25.get$arr$(595));
            return;
        }
        C1125700fI5 c1125700fI5 = (C1125700fI5) LJIIIZ.getValue();
        c1125700fI5.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - ((28800000 + jCurrentTimeMillis) % 86400000)) / 86400000 > c1125700fI5.LIZ) {
            TaskRequestManager.LIZ("from_fe_lottery", AFLambdaS383S0000000_25.get$arr$(593));
            return;
        }
        InterfaceC1125690fI4 interfaceC1125690fI4 = LJIIJ;
        if (interfaceC1125690fI4 != null) {
            interfaceC1125690fI4.LIZJ();
        } else {
            TaskRequestManager.LIZ("from_fe_lottery", AFLambdaS383S0000000_25.get$arr$(594));
        }
    }

    public static void LJII(final C1125720fI7 c1125720fI7, boolean z) {
        final C1126590fJW c1126590fJW;
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hitBigAward afterFirstFrame:");
        sb.append(z);
        sb.append(" :");
        sb.append(c1125720fI7);
        sb.append("  isTeenMode:");
        sb.append(zIsTeenModeON);
        sb.append(" isBasicMode:");
        sb.append(zIsGuestMode);
        sb.append(' ');
        campaignLogger.i("TaskManger", StringBuilderCache.release(sb));
        if (c1125720fI7 != null && c1125720fI7.LJIIIZ() && !zIsTeenModeON && !zIsGuestMode) {
            synchronized (BigAwardTaskManger.class) {
                if (!LIZIZ) {
                    LIZIZ = true;
                    try {
                        c1126590fJW = (C1126590fJW) GsonUtil.fromJson(BigAwardTaskRepo.LIZ().getString("key_latest_video_info", ""), C1126590fJW.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.rep3.big9", "glatvi", "java/lang/Throwable", ProfileManager.VERSION);
                        c1126590fJW = null;
                    }
                    C537801wT.LIZIZ(new Runnable() { // from class: X.0fI8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iLJFF;
                            int iLIZIZ;
                            int iLIZJ;
                            int iLIZLLL;
                            String strLJ;
                            int iLJFF2;
                            int iLIZIZ2;
                            int iLIZJ2;
                            int iLIZLLL2;
                            String strLJ2;
                            int iLJFF3;
                            int iLIZIZ3;
                            int iLIZJ3;
                            C1125750fIA c1125750fIALIZ;
                            C1125750fIA c1125750fIALIZ2;
                            C1125750fIA c1125750fIALIZ3;
                            C1125750fIA c1125750fIALIZ4;
                            C1125750fIA c1125750fIALIZ5;
                            BigAwardTaskManger.LIZ.getClass();
                            BigAwardTaskManger.LJI().LIZLLL = c1125720fI7.LJIIIIZZ();
                            BigAwardTaskManger.LJI().LIZ = c1125720fI7.LIZ();
                            final C1125560fHr c1125560fHrLJI = BigAwardTaskManger.LJI();
                            int iLIZLLL3 = 0;
                            if (c1125560fHrLJI.LIZIZ == null) {
                                C537801wT.LIZIZ(new Runnable() { // from class: X.0fHv
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1125560fHr c1125560fHr = c1125560fHrLJI;
                                        if (c1125560fHr.LJ && c1125560fHr.LJFF) {
                                            c1125560fHr.LIZIZ();
                                        }
                                    }
                                });
                            }
                            C1125560fHr c1125560fHrLJI2 = BigAwardTaskManger.LJI();
                            C1125720fI7 bigWardConf = c1125720fI7;
                            C1126590fJW c1126590fJW2 = c1126590fJW;
                            c1125560fHrLJI2.getClass();
                            Intrinsics.checkNotNullParameter(bigWardConf, "bigWardConf");
                            if (bigWardConf.LJI()) {
                                String strLIZ = null;
                                if (c1126590fJW2 != null && c1126590fJW2.LIZLLL() != null) {
                                    c1125560fHrLJI2.LIZ(new C1125810fIG(1, c1126590fJW2.LIZLLL(), "", (C1125860fIL) null, (String) null, 56));
                                } else {
                                    C1125740fI9 c1125740fI9LJ = bigWardConf.LJ();
                                    if (c1125740fI9LJ != null) {
                                        int iLJ = c1125740fI9LJ.LJ();
                                        String strLIZ2 = c1125740fI9LJ.LIZ();
                                        C1125750fIA c1125750fIALIZJ = c1125740fI9LJ.LIZJ();
                                        if (c1125750fIALIZJ != null) {
                                            iLJFF = c1125750fIALIZJ.LJFF();
                                        } else {
                                            iLJFF = 0;
                                        }
                                        C1125750fIA c1125750fIALIZJ2 = c1125740fI9LJ.LIZJ();
                                        if (c1125750fIALIZJ2 != null) {
                                            iLIZIZ = c1125750fIALIZJ2.LIZIZ();
                                        } else {
                                            iLIZIZ = 0;
                                        }
                                        C1125750fIA c1125750fIALIZJ3 = c1125740fI9LJ.LIZJ();
                                        if (c1125750fIALIZJ3 != null) {
                                            iLIZJ = c1125750fIALIZJ3.LIZJ();
                                        } else {
                                            iLIZJ = 0;
                                        }
                                        C1125750fIA c1125750fIALIZJ4 = c1125740fI9LJ.LIZJ();
                                        if (c1125750fIALIZJ4 != null) {
                                            iLIZLLL = c1125750fIALIZJ4.LIZLLL();
                                        } else {
                                            iLIZLLL = 0;
                                        }
                                        C1125750fIA c1125750fIALIZJ5 = c1125740fI9LJ.LIZJ();
                                        if (c1125750fIALIZJ5 != null) {
                                            strLJ = c1125750fIALIZJ5.LJ();
                                        } else {
                                            strLJ = null;
                                        }
                                        C1125770fIC c1125770fIC = new C1125770fIC(strLJ, iLJFF, iLIZIZ, iLIZLLL, iLIZJ);
                                        String strLJ3 = null;
                                        C1125780fID c1125780fIDLIZIZ = c1125740fI9LJ.LIZIZ();
                                        if (c1125780fIDLIZIZ != null && (c1125750fIALIZ5 = c1125780fIDLIZIZ.LIZ()) != null) {
                                            iLJFF2 = c1125750fIALIZ5.LJFF();
                                        } else {
                                            iLJFF2 = 0;
                                        }
                                        C1125780fID c1125780fIDLIZIZ2 = c1125740fI9LJ.LIZIZ();
                                        if (c1125780fIDLIZIZ2 != null && (c1125750fIALIZ4 = c1125780fIDLIZIZ2.LIZ()) != null) {
                                            iLIZIZ2 = c1125750fIALIZ4.LIZIZ();
                                        } else {
                                            iLIZIZ2 = 0;
                                        }
                                        C1125780fID c1125780fIDLIZIZ3 = c1125740fI9LJ.LIZIZ();
                                        if (c1125780fIDLIZIZ3 != null && (c1125750fIALIZ3 = c1125780fIDLIZIZ3.LIZ()) != null) {
                                            iLIZJ2 = c1125750fIALIZ3.LIZJ();
                                        } else {
                                            iLIZJ2 = 0;
                                        }
                                        C1125780fID c1125780fIDLIZIZ4 = c1125740fI9LJ.LIZIZ();
                                        if (c1125780fIDLIZIZ4 != null && (c1125750fIALIZ2 = c1125780fIDLIZIZ4.LIZ()) != null) {
                                            iLIZLLL2 = c1125750fIALIZ2.LIZLLL();
                                        } else {
                                            iLIZLLL2 = 0;
                                        }
                                        C1125780fID c1125780fIDLIZIZ5 = c1125740fI9LJ.LIZIZ();
                                        if (c1125780fIDLIZIZ5 != null && (c1125750fIALIZ = c1125780fIDLIZIZ5.LIZ()) != null) {
                                            strLJ2 = c1125750fIALIZ.LJ();
                                        } else {
                                            strLJ2 = null;
                                        }
                                        C1125830fII c1125830fII = new C1125830fII(null, null, null, null, new C1125770fIC(strLJ2, iLJFF2, iLIZIZ2, iLIZLLL2, iLIZJ2), null);
                                        C1125750fIA c1125750fIALIZLLL = c1125740fI9LJ.LIZLLL();
                                        if (c1125750fIALIZLLL != null) {
                                            iLJFF3 = c1125750fIALIZLLL.LJFF();
                                        } else {
                                            iLJFF3 = 0;
                                        }
                                        C1125750fIA c1125750fIALIZLLL2 = c1125740fI9LJ.LIZLLL();
                                        if (c1125750fIALIZLLL2 != null) {
                                            iLIZIZ3 = c1125750fIALIZLLL2.LIZIZ();
                                        } else {
                                            iLIZIZ3 = 0;
                                        }
                                        C1125750fIA c1125750fIALIZLLL3 = c1125740fI9LJ.LIZLLL();
                                        if (c1125750fIALIZLLL3 != null) {
                                            iLIZJ3 = c1125750fIALIZLLL3.LIZJ();
                                        } else {
                                            iLIZJ3 = 0;
                                        }
                                        C1125750fIA c1125750fIALIZLLL4 = c1125740fI9LJ.LIZLLL();
                                        if (c1125750fIALIZLLL4 != null) {
                                            iLIZLLL3 = c1125750fIALIZLLL4.LIZLLL();
                                        }
                                        C1125750fIA c1125750fIALIZLLL5 = c1125740fI9LJ.LIZLLL();
                                        if (c1125750fIALIZLLL5 != null) {
                                            strLJ3 = c1125750fIALIZLLL5.LJ();
                                        }
                                        C1125750fIA c1125750fIALIZLLL6 = c1125740fI9LJ.LIZLLL();
                                        if (c1125750fIALIZLLL6 != null) {
                                            strLIZ = c1125750fIALIZLLL6.LIZ();
                                        }
                                        c1125560fHrLJI2.LIZ(new C1125810fIG(1, new C1125800fIF(0, iLJ, 0, 0, strLIZ2, c1125770fIC, new C1125760fIB(strLJ3, strLIZ, iLJFF3, iLIZIZ3, iLIZLLL3, iLIZJ3), null, null, null, c1125830fII, null, null), "", (C1125860fIL) null, (String) null, 56));
                                    }
                                }
                            }
                            CampaignLogger.INSTANCE.i("TaskManger", "initViews end");
                        }
                    });
                }
            }
            if (z) {
                LJIIIIZZ(c1125720fI7);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hitBigAward_afterFirstFrame_");
            sb2.append(z);
            C1107650eoy.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (LIZIZ) {
            C537801wT.LIZIZ(RunnableC1125630fHy.a);
        }
        if (c1125720fI7 != null) {
            if (!c1125720fI7.LJIIIZ()) {
                C1107650eoy.LIZ("isHitFalse");
            } else if (zIsTeenModeON) {
                C1107650eoy.LIZ("isTeenMode");
            } else {
                if (!zIsGuestMode) {
                    return;
                }
                C1107650eoy.LIZ("isBasicMode");
            }
        }
    }

    @Override // X.C0JYU
    public final void LIZ(String taskId, Function1<? super Boolean, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        C1125700fI5 c1125700fI5 = (C1125700fI5) LJIIIZ.getValue();
        c1125700fI5.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - ((28800000 + jCurrentTimeMillis) % 86400000)) / 86400000 > c1125700fI5.LIZ) {
            TaskRequestManager.LIZ("from_init", AFLambdaS383S0000000_25.get$arr$(598));
            return;
        }
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(onEnd, (Function1<? super RemoteViews, Unit>) 229);
        ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 525);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jCurrentTimeMillis2 - TaskRequestManager.LIZIZ < 1000) {
            CampaignLogger.INSTANCE.i("TaskRequestManager", "done task not safe interval");
            return;
        }
        TaskRequestManager.LIZIZ = jCurrentTimeMillis2;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        TaskRemoteService.ITaskApi iTaskApi = TaskRemoteService.LIZ;
        TaskRemoteService.ITaskApi iTaskApi2 = TaskRemoteService.LIZ;
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new TaskRemoteService$getRequestTag$buildBDNetworkTag$1(false)).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        String string = BigAwardTaskRepo.LIZ().getString("key_latest_title_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Observable<C1125790fIE> observableObserveOn = iTaskApi2.doneTask((String) second, taskId, string, "others").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(aLambdaS909S0100000_25, (Function1<? super C1126590fJW, Unit>) aLambdaS832S0100000_1, (Function0<Unit>) jCurrentTimeMillis3, 4), 132), new AConsumerS112S0100000_25((Function1) new ALambdaS30S0100100_1(aLambdaS832S0100000_1, (Function0<Unit>) jCurrentTimeMillis3, 7), 132));
    }
}
