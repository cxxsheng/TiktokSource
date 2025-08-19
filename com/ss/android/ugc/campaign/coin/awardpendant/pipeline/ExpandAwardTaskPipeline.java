package com.ss.android.ugc.campaign.coin.awardpendant.pipeline;

import X.C03UM;
import X.C0JYU;
import X.C1020003s3;
import X.C1125560fHr;
import X.C1125800fIF;
import X.C1125810fIG;
import X.C1125830fII;
import X.C1125840fIJ;
import X.C1125860fIL;
import X.C1126580fJV;
import X.C1126590fJW;
import X.C1126600fJX;
import X.C471290ITk;
import X.InterfaceC1125690fI4;
import X.InterfaceC1126730fJk;
import Y.ACallableS412S0100000_25;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.awardpendant.pipeline.ExpandAwardTaskPipeline;
import com.ss.android.ugc.campaign.coin.awardpendant.rule.BigAwardRuleManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ExpandAwardTaskPipeline implements InterfaceC1125690fI4 {
    public final InterfaceC1126730fJk LIZ;
    public final C0JYU LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;
    public C1126590fJW LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;

    @Override // X.InterfaceC1125690fI4
    public final int LJFF() {
        return this.LIZLLL;
    }

    public final Handler LJIIL() {
        return (Handler) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1125690fI4
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
        this.LJFF = false;
    }

    @Override // X.InterfaceC1125680fI3
    public final void LIZ() {
        C1126590fJW c1126590fJW;
        if (this.LJI) {
            int i = this.LIZLLL - 1;
            this.LIZLLL = i;
            if (i >= 0 && (c1126590fJW = this.LJ) != null) {
                LJIIJJI(c1126590fJW);
            }
        }
    }

    @Override // X.InterfaceC1125690fI4
    public final void LIZJ() {
        String strLJ;
        if (this.LIZLLL <= 0 && this.LJFF) {
            C0JYU c0jyu = this.LIZIZ;
            C1126590fJW c1126590fJW = this.LJ;
            if (c1126590fJW == null || (strLJ = c1126590fJW.LJ()) == null) {
                strLJ = "";
            }
            c0jyu.LIZ(strLJ, new ALambdaS909S0100000_25(this, 227));
        }
    }

    public final void LJI() {
        C1126580fJV c1126580fJVLIZIZ;
        final C1125860fIL c1125860fILLIZ;
        int iLIZJ;
        final C1125800fIF c1125800fIFLIZLLL;
        long jLIZIZ;
        C1126600fJX c1126600fJXLIZ;
        C1126580fJV c1126580fJVLIZIZ2;
        C1126580fJV c1126580fJVLIZIZ3;
        C1126590fJW c1126590fJW = this.LJ;
        if (c1126590fJW != null && (c1126580fJVLIZIZ = c1126590fJW.LIZIZ()) != null && (c1125860fILLIZ = c1126580fJVLIZIZ.LIZ()) != null) {
            C1126590fJW c1126590fJW2 = this.LJ;
            if (c1126590fJW2 != null && (c1126580fJVLIZIZ3 = c1126590fJW2.LIZIZ()) != null) {
                iLIZJ = c1126580fJVLIZIZ3.LIZJ();
            } else {
                iLIZJ = 1;
            }
            if (!C03UM.LIZ(iLIZJ, "key_big_award_broadcast")) {
                LJIIJ();
                return;
            }
            C1126590fJW c1126590fJW3 = this.LJ;
            if (c1126590fJW3 == null || (c1125800fIFLIZLLL = c1126590fJW3.LIZLLL()) == null) {
                return;
            }
            QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
            Handler handlerLJIIL = LJIIL();
            Runnable runnable = new Runnable() { // from class: X.0fJa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExpandAwardTaskPipeline expandAwardTaskPipeline = this.a;
                    if (expandAwardTaskPipeline.LJII) {
                        expandAwardTaskPipeline.LJIIIIZZ = "";
                        expandAwardTaskPipeline.LIZ.LIZ(new C1125810fIG(2, c1125800fIFLIZLLL, "", c1125860fILLIZ, "guide", 8));
                        Handler handlerLJIIL2 = this.a.LJIIL();
                        final ExpandAwardTaskPipeline expandAwardTaskPipeline2 = this.a;
                        final C1125800fIF c1125800fIF = c1125800fIFLIZLLL;
                        handlerLJIIL2.postDelayed(new Runnable() { // from class: X.0fJf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                expandAwardTaskPipeline2.LJIIIIZZ(c1125800fIF, false);
                                Task.callInBackground(new ACallableS412S0100000_25(expandAwardTaskPipeline2, 21));
                            }
                        }, c1125860fILLIZ.LIZJ() * 1000);
                        return;
                    }
                    expandAwardTaskPipeline.LJIIIIZZ = "to_show_broadcast";
                }
            };
            C1126590fJW c1126590fJW4 = this.LJ;
            if (c1126590fJW4 != null && (c1126600fJXLIZ = c1126590fJW4.LIZ()) != null && (c1126580fJVLIZIZ2 = c1126600fJXLIZ.LIZIZ()) != null) {
                jLIZIZ = c1126580fJVLIZIZ2.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            handlerLJIIL.postDelayed(runnable, jLIZIZ * 1000);
            return;
        }
        LJIIJ();
    }

    public final void LJIIIZ() {
        C1126600fJX c1126600fJXLIZ;
        C1126580fJV c1126580fJVLIZ;
        final C1125860fIL c1125860fILLIZ;
        C1126590fJW c1126590fJW;
        final C1125800fIF c1125800fIFLIZLLL;
        int iLIZJ;
        long jLIZIZ;
        C1126600fJX c1126600fJXLIZ2;
        C1126580fJV c1126580fJVLIZ2;
        C1126600fJX c1126600fJXLIZ3;
        C1126580fJV c1126580fJVLIZ3;
        C1126590fJW c1126590fJW2 = this.LJ;
        if (c1126590fJW2 != null && (c1126600fJXLIZ = c1126590fJW2.LIZ()) != null && (c1126580fJVLIZ = c1126600fJXLIZ.LIZ()) != null && (c1125860fILLIZ = c1126580fJVLIZ.LIZ()) != null && (c1126590fJW = this.LJ) != null && (c1125800fIFLIZLLL = c1126590fJW.LIZLLL()) != null) {
            C1126590fJW c1126590fJW3 = this.LJ;
            if (c1126590fJW3 != null && (c1126600fJXLIZ3 = c1126590fJW3.LIZ()) != null && (c1126580fJVLIZ3 = c1126600fJXLIZ3.LIZ()) != null) {
                iLIZJ = c1126580fJVLIZ3.LIZJ();
            } else {
                iLIZJ = 1;
            }
            if (!C03UM.LIZ(iLIZJ, "key_big_award_lottery_draw")) {
                return;
            }
            QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
            Handler handlerLJIIL = LJIIL();
            Runnable runnable = new Runnable() { // from class: X.0fJb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExpandAwardTaskPipeline expandAwardTaskPipeline = this.a;
                    if (expandAwardTaskPipeline.LJII) {
                        expandAwardTaskPipeline.LJIIIIZZ = "";
                        expandAwardTaskPipeline.LIZ.LIZ(new C1125810fIG(2, c1125800fIFLIZLLL, "", c1125860fILLIZ, "guide", 8));
                        Handler handlerLJIIL2 = this.a.LJIIL();
                        final ExpandAwardTaskPipeline expandAwardTaskPipeline2 = this.a;
                        final C1125800fIF c1125800fIF = c1125800fIFLIZLLL;
                        handlerLJIIL2.postDelayed(new Runnable() { // from class: X.0fJj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                expandAwardTaskPipeline2.LJIIIIZZ(c1125800fIF, false);
                            }
                        }, c1125860fILLIZ.LIZJ() * 1000);
                        return;
                    }
                    expandAwardTaskPipeline.LJIIIIZZ = "to_show_lottery_draw";
                }
            };
            C1126590fJW c1126590fJW4 = this.LJ;
            if (c1126590fJW4 != null && (c1126600fJXLIZ2 = c1126590fJW4.LIZ()) != null && (c1126580fJVLIZ2 = c1126600fJXLIZ2.LIZ()) != null) {
                jLIZIZ = c1126580fJVLIZ2.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            handlerLJIIL.postDelayed(runnable, jLIZIZ * 1000);
        }
    }

    public final void LJIIJ() {
        C1126600fJX c1126600fJXLIZ;
        C1126580fJV c1126580fJVLIZIZ;
        final C1125860fIL c1125860fILLIZ;
        int iLIZJ;
        final C1125800fIF c1125800fIFLIZLLL;
        long jLIZIZ;
        C1126600fJX c1126600fJXLIZ2;
        C1126580fJV c1126580fJVLIZIZ2;
        C1126600fJX c1126600fJXLIZ3;
        C1126580fJV c1126580fJVLIZIZ3;
        C1126590fJW c1126590fJW = this.LJ;
        if (c1126590fJW != null && (c1126600fJXLIZ = c1126590fJW.LIZ()) != null && (c1126580fJVLIZIZ = c1126600fJXLIZ.LIZIZ()) != null && (c1125860fILLIZ = c1126580fJVLIZIZ.LIZ()) != null) {
            C1126590fJW c1126590fJW2 = this.LJ;
            if (c1126590fJW2 != null && (c1126600fJXLIZ3 = c1126590fJW2.LIZ()) != null && (c1126580fJVLIZIZ3 = c1126600fJXLIZ3.LIZIZ()) != null) {
                iLIZJ = c1126580fJVLIZIZ3.LIZJ();
            } else {
                iLIZJ = 1;
            }
            if (!C03UM.LIZ(iLIZJ, "key_big_award_side_quest")) {
                LJIIIZ();
                return;
            }
            C1126590fJW c1126590fJW3 = this.LJ;
            if (c1126590fJW3 == null || (c1125800fIFLIZLLL = c1126590fJW3.LIZLLL()) == null) {
                return;
            }
            QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
            Handler handlerLJIIL = LJIIL();
            Runnable runnable = new Runnable() { // from class: X.0fJc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExpandAwardTaskPipeline expandAwardTaskPipeline = this.a;
                    if (expandAwardTaskPipeline.LJII) {
                        expandAwardTaskPipeline.LJIIIIZZ = "";
                        expandAwardTaskPipeline.LIZ.LIZ(new C1125810fIG(2, c1125800fIFLIZLLL, "", c1125860fILLIZ, "guide", 8));
                        Handler handlerLJIIL2 = this.a.LJIIL();
                        final ExpandAwardTaskPipeline expandAwardTaskPipeline2 = this.a;
                        final C1125800fIF c1125800fIF = c1125800fIFLIZLLL;
                        handlerLJIIL2.postDelayed(new Runnable() { // from class: X.0fJg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                expandAwardTaskPipeline2.LJIIIIZZ(c1125800fIF, false);
                                Task.callInBackground(new ACallableS412S0100000_25(expandAwardTaskPipeline2, 23));
                            }
                        }, c1125860fILLIZ.LIZJ() * 1000);
                        return;
                    }
                    expandAwardTaskPipeline.LJIIIIZZ = "to_show_side_quest";
                }
            };
            C1126590fJW c1126590fJW4 = this.LJ;
            if (c1126590fJW4 != null && (c1126600fJXLIZ2 = c1126590fJW4.LIZ()) != null && (c1126580fJVLIZIZ2 = c1126600fJXLIZ2.LIZIZ()) != null) {
                jLIZIZ = c1126580fJVLIZIZ2.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            handlerLJIIL.postDelayed(runnable, jLIZIZ * 1000);
            return;
        }
        LJIIIZ();
    }

    @Override // X.InterfaceC1125690fI4
    public final void LJ(boolean z) {
        if (this.LJII != z) {
            this.LJII = z;
        }
        if (!z) {
            return;
        }
        Task.callInBackground(new ACallableS412S0100000_25(this, 25));
    }

    @Override // X.InterfaceC1125690fI4
    public final boolean LIZIZ(C1126590fJW bigAwardTaskInfo) {
        String strLJ;
        Integer numValueOf;
        Integer numValueOf2;
        C1126590fJW c1126590fJW;
        C1125800fIF c1125800fIFLIZLLL;
        Intrinsics.checkNotNullParameter(bigAwardTaskInfo, "bigAwardTaskInfo");
        if (C1020003s3.LIZIZ(bigAwardTaskInfo.LJ())) {
            return false;
        }
        C1126590fJW c1126590fJW2 = this.LJ;
        String strLJFF = null;
        if (c1126590fJW2 != null) {
            strLJ = c1126590fJW2.LJ();
        } else {
            strLJ = null;
        }
        if (!Intrinsics.areEqual(strLJ, bigAwardTaskInfo.LJ())) {
            return false;
        }
        C1126590fJW c1126590fJW3 = this.LJ;
        if (c1126590fJW3 != null && (c1125800fIFLIZLLL = c1126590fJW3.LIZLLL()) != null) {
            numValueOf = Integer.valueOf(c1125800fIFLIZLLL.LJIIIZ());
        } else {
            numValueOf = null;
        }
        C1125800fIF c1125800fIFLIZLLL2 = bigAwardTaskInfo.LIZLLL();
        if (c1125800fIFLIZLLL2 != null) {
            numValueOf2 = Integer.valueOf(c1125800fIFLIZLLL2.LJIIIZ());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return false;
        }
        C1126590fJW c1126590fJW4 = this.LJ;
        if (c1126590fJW4 != null) {
            strLJFF = c1126590fJW4.LJFF();
        }
        if (!Intrinsics.areEqual(strLJFF, bigAwardTaskInfo.LJFF()) || (c1126590fJW = this.LJ) == null || c1126590fJW.LIZJ() != bigAwardTaskInfo.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1125690fI4
    public final void LIZLLL(final C1126590fJW bigAwardTaskInfo) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(bigAwardTaskInfo, "bigAwardTaskInfo");
        this.LJ = bigAwardTaskInfo;
        this.LIZLLL = bigAwardTaskInfo.LIZJ();
        C1125800fIF c1125800fIFLIZLLL = bigAwardTaskInfo.LIZLLL();
        if (c1125800fIFLIZLLL == null) {
            CampaignLogger.INSTANCE.e("ExpandAwardTaskPipeline", "changeToStartBubble pendant null, return");
        } else {
            C1125860fIL c1125860fILLIZLLL = c1125800fIFLIZLLL.LIZLLL();
            if (c1125860fILLIZLLL != null && (iLIZJ = c1125860fILLIZLLL.LIZJ()) > 0) {
                this.LIZ.LIZ(new C1125810fIG(2, c1125800fIFLIZLLL, "", c1125860fILLIZLLL, "get_task", 8));
                LJIIL().postDelayed(new Runnable() { // from class: X.0fJh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIJJI(bigAwardTaskInfo);
                        this.a.LJI = true;
                    }
                }, iLIZJ * 1000);
            } else {
                LJIIJJI(bigAwardTaskInfo);
                this.LJI = true;
            }
        }
        Task.callInBackground(new ACallableS412S0100000_25(bigAwardTaskInfo, 24));
    }

    public final void LJIIJJI(C1126590fJW c1126590fJW) {
        C1125800fIF c1125800fIFLIZLLL;
        String strLJ;
        C1125840fIJ c1125840fIJLJFF;
        String strLIZIZ;
        C1125800fIF c1125800fIFLIZLLL2 = c1126590fJW.LIZLLL();
        if (c1125800fIFLIZLLL2 == null) {
            CampaignLogger.INSTANCE.e("ExpandAwardTaskPipeline", "changeToTimer pendant null, return");
            return;
        }
        BigAwardRuleManager.LIZ.getClass();
        BigAwardRuleManager.LJIIL = true;
        String str = "";
        if (this.LIZLLL > 0) {
            InterfaceC1126730fJk interfaceC1126730fJk = this.LIZ;
            int i = this.LIZLLL;
            C1125830fII c1125830fIILJI = c1125800fIFLIZLLL2.LJI();
            if (c1125830fIILJI != null && (c1125840fIJLJFF = c1125830fIILJI.LJFF()) != null && (strLIZIZ = c1125840fIJLJFF.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            interfaceC1126730fJk.LIZ(new C1125810fIG(3, c1125800fIFLIZLLL2, C471290ITk.LIZ(i, str), (C1125860fIL) null, (String) null, 8));
            return;
        }
        C1126590fJW c1126590fJW2 = this.LJ;
        if (c1126590fJW2 != null && c1126590fJW2.LIZJ() > 0) {
            C0JYU c0jyu = this.LIZIZ;
            C1126590fJW c1126590fJW3 = this.LJ;
            if (c1126590fJW3 != null && (strLJ = c1126590fJW3.LJ()) != null) {
                str = strLJ;
            }
            c0jyu.LIZ(str, new ALambdaS909S0100000_25(this, 228));
            return;
        }
        C1126590fJW c1126590fJW4 = this.LJ;
        if (c1126590fJW4 == null || (c1125800fIFLIZLLL = c1126590fJW4.LIZLLL()) == null) {
            return;
        }
        LJIIIIZZ(c1125800fIFLIZLLL, false);
    }

    public final void LJIIIIZZ(C1125800fIF c1125800fIF, boolean z) {
        this.LIZ.LIZ(new C1125810fIG(5, c1125800fIF, "", (C1125860fIL) null, (String) null, 56));
        if (!z) {
            return;
        }
        Task.callInBackground(new ACallableS412S0100000_25(this, 22));
    }

    public ExpandAwardTaskPipeline(C1125560fHr taskViewManager, C0JYU taskManager) {
        Intrinsics.checkNotNullParameter(taskViewManager, "taskViewManager");
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        this.LIZ = taskViewManager;
        this.LIZIZ = taskManager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.awardpendant.pipeline.ExpandAwardTaskPipeline$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ExpandAwardTaskPipeline$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJII = true;
        this.LJIIIIZZ = "";
    }

    public final void LJII(C1126590fJW c1126590fJW, boolean z) {
        C1125860fIL c1125860fILLIZJ;
        String str;
        final C1125800fIF c1125800fIFLIZLLL = c1126590fJW.LIZLLL();
        if (c1125800fIFLIZLLL == null) {
            CampaignLogger.INSTANCE.e("ExpandAwardTaskPipeline", "changeToIconLottie pendant null, return");
            return;
        }
        InterfaceC1126730fJk interfaceC1126730fJk = this.LIZ;
        if (z) {
            c1125860fILLIZJ = c1125800fIFLIZLLL.LIZJ();
            str = "finish_task";
        } else {
            c1125860fILLIZJ = null;
            str = null;
        }
        interfaceC1126730fJk.LIZ(new C1125810fIG(2, c1125800fIFLIZLLL, "", true, c1125860fILLIZJ, str));
        QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
        if (z) {
            LJIIL().postDelayed(new Runnable() { // from class: X.0fJZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZIZ;
                    int iLIZJ;
                    C1125840fIJ c1125840fIJLJFF;
                    InterfaceC1126730fJk interfaceC1126730fJk2 = this.a.LIZ;
                    C1125800fIF c1125800fIF = c1125800fIFLIZLLL;
                    int i = this.a.LIZLLL;
                    C1125830fII c1125830fIILJI = c1125800fIF.LJI();
                    if (c1125830fIILJI == null || (c1125840fIJLJFF = c1125830fIILJI.LJFF()) == null || (strLIZIZ = c1125840fIJLJFF.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    interfaceC1126730fJk2.LIZ(new C1125810fIG(4, c1125800fIF, C471290ITk.LIZ(i, strLIZIZ), c1125800fIFLIZLLL.LIZJ(), "finish_task", 8));
                    Handler handlerLJIIL = this.a.LJIIL();
                    final ExpandAwardTaskPipeline expandAwardTaskPipeline = this.a;
                    final C1125800fIF c1125800fIF2 = c1125800fIFLIZLLL;
                    Runnable runnable = new Runnable() { // from class: X.0fJi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            expandAwardTaskPipeline.LJIIIIZZ(c1125800fIF2, true);
                        }
                    };
                    C1125860fIL c1125860fILLIZJ2 = c1125800fIF2.LIZJ();
                    if (c1125860fILLIZJ2 != null) {
                        iLIZJ = c1125860fILLIZJ2.LIZJ();
                    } else {
                        iLIZJ = 0;
                    }
                    handlerLJIIL.postDelayed(runnable, iLIZJ * 1000);
                }
            }, c1125800fIFLIZLLL.LJ() * 1000);
        }
    }
}
