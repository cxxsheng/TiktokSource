package com.ss.android.ugc.campaign.coin.alienation.upward_stroke;

import X.C04CE;
import X.C04CL;
import X.C1024103si;
import X.C1024903sq;
import X.C1027103tC;
import X.InterfaceC1032203u1;
import X.InterfaceC1032303u2;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import Y.ACallableS389S0100000_1;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeBusinessOwner;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UpwardStrokeBusinessOwner implements InterfaceC1032203u1, InterfaceC1033303uC, InterfaceC1032303u2 {
    public volatile String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public volatile CoinPendantConf LIZLLL;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "upward_stroke";
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 100000;
    }

    @Override // X.InterfaceC1032303u2
    public final boolean LIZIZ() {
        return LJI();
    }

    @Override // X.InterfaceC1032203u1
    public final void LIZJ() {
        ((UpwardStrokeUIHandler) this.LIZJ.getValue()).LJFF();
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (C1027103tC) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (UpwardStrokeUIHandler) this.LIZJ.getValue();
    }

    public static String LJII() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            return iAccountUserServiceUserService.getCurUserId();
        }
        return null;
    }

    public UpwardStrokeBusinessOwner() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UpwardStrokeBusinessOwner_<init>");
        transmitHandler.post(new Runnable() { // from class: X.03tF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                    final UpwardStrokeBusinessOwner upwardStrokeBusinessOwner = this.a;
                    iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.03tG
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                        public final /* synthetic */ AccountListenerParam getListenerParam() {
                            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                        }

                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                        public final String getListenerTag() {
                            return "UpwardStrokeBusinessOwner";
                        }

                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                        public final void onAccountResult(int i, boolean z, int i2, User user) {
                            if (i != 1 && i != 2 && i != 3) {
                                return;
                            }
                            UpwardStrokeBusinessOwner upwardStrokeBusinessOwner2 = upwardStrokeBusinessOwner;
                            upwardStrokeBusinessOwner2.getClass();
                            if (Intrinsics.areEqual(UpwardStrokeBusinessOwner.LJII(), upwardStrokeBusinessOwner2.LIZ) || upwardStrokeBusinessOwner2.LIZLLL == null) {
                                return;
                            }
                            upwardStrokeBusinessOwner2.LIZ = null;
                            upwardStrokeBusinessOwner2.LIZLLL = null;
                            C1028103tM.LIZIZ(upwardStrokeBusinessOwner2);
                        }
                    });
                    CampaignLogger.INSTANCE.i("UpwardStrokeBusinessOwner", "add login listener");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.upward_stroke.UpwardStrokeBusinessOwner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger.INSTANCE.e("UpwardStrokeBusinessOwner", "add login listener e:" + th);
                }
            }
        });
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 520));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 521));
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        String nextToken;
        CoinCountVideoTask countVideoTask;
        CoinPendantConf coinPendantConf = this.LIZLLL;
        if (coinPendantConf == null) {
            return false;
        }
        Integer animationType = coinPendantConf.getAnimationType();
        CoinPendantConf coinPendantConf2 = this.LIZLLL;
        if (coinPendantConf2 != null && (countVideoTask = coinPendantConf2.getCountVideoTask()) != null) {
            nextToken = countVideoTask.getNextToken();
        } else {
            nextToken = null;
        }
        if (TextUtils.isEmpty(nextToken)) {
            return false;
        }
        if (!LJIIJJI(animationType) && ((animationType == null || animationType.intValue() != 7) && !LJIIIZ(coinPendantConf))) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(Integer num) {
        if (num != null) {
            if (num.intValue() == 6 || num.intValue() == 10) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ(CoinPendantConf coinPendantConf) {
        boolean z;
        boolean z2;
        Integer nextCycleCnt;
        if (coinPendantConf == null) {
            return false;
        }
        CoinPendantConfBottomArea bottomArea = coinPendantConf.getBottomArea();
        if (bottomArea != null && bottomArea.getBubbleTitle() != null) {
            z = true;
        } else {
            z = false;
        }
        CoinCountVideoTask countVideoTask = coinPendantConf.getCountVideoTask();
        if (countVideoTask != null && (nextCycleCnt = countVideoTask.getNextCycleCnt()) != null && nextCycleCnt.intValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Integer animationType = coinPendantConf.getAnimationType();
        if ((animationType != null && (animationType.intValue() == 6 || animationType.intValue() == 7 || animationType.intValue() == 10)) || !z || !z2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        Integer animationType = coinPendantConf.getAnimationType();
        if (C1024903sq.LIZ(coinPendantConf) && C1024103si.LIZ(coinPendantConf)) {
            IAlienationStateManager iAlienationStateManagerLIZ = BusinessStateManager.LIZ();
            if (iAlienationStateManagerLIZ != null) {
                iAlienationStateManagerLIZ.needSlide();
            }
            this.LIZ = LJII();
            this.LIZLLL = coinPendantConf;
            CoinPendantConf coinPendantConf2 = this.LIZLLL;
            if (coinPendantConf2 != null && ((UpwardStrokeUIHandler) this.LIZJ.getValue()).LJI(coinPendantConf2)) {
                CampaignLogger.INSTANCE.i("UpwardStrokeBusinessOwner", "tryRequestReplace by isOwnerNow");
                Task.callInBackground(new ACallableS389S0100000_1(this, 35));
            }
            if (animationType != null) {
                animationType.intValue();
                C04CE.LIZIZ.eventHelper().LJIIIIZZ();
            }
        }
    }
}
