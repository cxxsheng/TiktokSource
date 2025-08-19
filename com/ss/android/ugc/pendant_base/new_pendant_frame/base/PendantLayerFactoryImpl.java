package com.ss.android.ugc.pendant_base.new_pendant_frame.base;

import X.C1103170ehk;
import X.C1127600fL9;
import X.C1128350fMM;
import X.C1128360fMN;
import X.C1128380fMP;
import X.C1128420fMT;
import X.C1128520fMd;
import X.InterfaceC1102320egN;
import X.InterfaceC1128400fMR;
import X.InterfaceC1128410fMS;
import X.InterfaceC1128470fMY;
import X.InterfaceC1129150fNe;
import X.InterfaceC1129440fO7;
import X.InterfaceC1129480fOB;
import X.InterfaceC1129700fOX;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory;
import com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAnimationPipeline;
import com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAwardPipeline;
import com.ss.android.ugc.pendant_base.presenter.PendantController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class PendantLayerFactoryImpl implements IPendantLayerFactory {
    public static volatile PendantLayerFactoryImpl LIZLLL;
    public final String LIZ = "PendantLayerFactoryImpl";
    public InterfaceC1128400fMR LIZIZ;
    public Function0<Unit> LIZJ;

    public static PendantLayerFactoryImpl LJFF() {
        if (LIZLLL == null) {
            synchronized (PendantLayerFactoryImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PendantLayerFactoryImpl();
                }
            }
        }
        return LIZLLL;
    }

    public static IPendantLayerFactory LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantLayerFactory.class, false);
        if (serviceFromMap != null) {
            return (IPendantLayerFactory) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory
    public final void LIZLLL() {
        ALog.i(this.LIZ, "triggerPendantSchedule ");
        FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
        if (floatLayerServiceLJI != null) {
            floatLayerServiceLJI.LJ();
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.0fMV] */
    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory
    public final void LIZIZ() {
        ICoinAwardExitService coinAwardExitService;
        InterfaceC1129700fOX interfaceC1129700fOX;
        InterfaceC1102320egN interfaceC1102320egN;
        InterfaceC1129150fNe interfaceC1129150fNe;
        FloatLayerService floatLayerServiceLJI;
        Boolean boolValueOf;
        ALog.i(this.LIZ, "registerShoppingAllowancePendant");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        InterfaceC1128400fMR interfaceC1128400fMR = null;
        if (iGoldBoosterServiceLIZ != null) {
            coinAwardExitService = iGoldBoosterServiceLIZ.getCoinAwardExitService();
        } else {
            coinAwardExitService = null;
        }
        PendantController pendantController = PendantController.a;
        if (!pendantController.LIZLLL()) {
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topview pendant disable, enable=");
            sb.append(pendantController.LIZLLL());
            sb.append(", exit=");
            if (coinAwardExitService != null) {
                boolValueOf = Boolean.valueOf(coinAwardExitService.LIZJ());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            ALog.w(str, StringBuilderCache.release(sb));
        } else {
            if (this.LIZIZ == null) {
                C1128420fMT c1128420fMT = new C1128420fMT(C1127600fL9.LIZLLL, new InterfaceC1128470fMY() { // from class: X.0fMV
                    {
                        new QUIManager();
                    }

                    @Override // X.InterfaceC1128470fMY
                    public final C1126500fJN LIZ(InterfaceC1128430fMU pendantConfig, Context context) {
                        Intrinsics.checkNotNullParameter(pendantConfig, "pendantConfig");
                        Intrinsics.checkNotNullParameter(context, "context");
                        int i = C1128450fMW.LIZ[pendantConfig.getPendantType().ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return new ViewOnClickListenerC1126940fK5(context, pendantConfig.getPendantType());
                            }
                            ViewOnClickListenerC1130280fPT viewOnClickListenerC1130280fPT = new ViewOnClickListenerC1130280fPT(context, pendantConfig.getPendantType());
                            viewOnClickListenerC1130280fPT.setTag(pendantConfig.getPendantType().name());
                            return viewOnClickListenerC1130280fPT;
                        }
                        ViewOnClickListenerC1126940fK5 viewOnClickListenerC1126940fK5 = new ViewOnClickListenerC1126940fK5(context, pendantConfig.getPendantType());
                        viewOnClickListenerC1126940fK5.setTag(pendantConfig.getPendantType().name());
                        return viewOnClickListenerC1126940fK5;
                    }
                }, new C1103170ehk(), new ShoppingAllowanceAwardPipeline(), new ShoppingAllowanceAnimationPipeline());
                c1128420fMT.LIZJ.setKey("shopping_allowance");
                InterfaceC1129440fO7 interfaceC1129440fO7 = c1128420fMT.LIZJ;
                if ((interfaceC1129440fO7 instanceof InterfaceC1102320egN) && (interfaceC1102320egN = (InterfaceC1102320egN) interfaceC1129440fO7) != null) {
                    interfaceC1129440fO7.LJIILJJIL(interfaceC1102320egN);
                }
                c1128420fMT.LIZLLL.setKey("shopping_allowance");
                InterfaceC1129480fOB interfaceC1129480fOB = c1128420fMT.LIZLLL;
                if ((interfaceC1129480fOB instanceof InterfaceC1129700fOX) && (interfaceC1129700fOX = (InterfaceC1129700fOX) interfaceC1129480fOB) != null) {
                    interfaceC1129480fOB.LJIJJLI(interfaceC1129700fOX);
                }
                c1128420fMT.LJ.setKey("shopping_allowance");
                InterfaceC1128400fMR interfaceC1128400fMRLIZJ = NewPendantFactoryImpl.LJ().LIZJ(c1128420fMT);
                interfaceC1128400fMRLIZJ.updatePendantState(c1128420fMT.LIZ.getState(), true);
                this.LIZIZ = interfaceC1128400fMRLIZJ;
            }
            interfaceC1128400fMR = this.LIZIZ;
        }
        if ((interfaceC1128400fMR instanceof InterfaceC1129150fNe) && (interfaceC1129150fNe = (InterfaceC1129150fNe) interfaceC1128400fMR) != null && (floatLayerServiceLJI = FloatLayerServiceImpl.LJI()) != null) {
            floatLayerServiceLJI.LJFF(false, C1127600fL9.LIZLLL, new ALambdaS909S0100000_25(interfaceC1129150fNe, 296));
        }
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory
    public final void LIZ(Function0<Unit> function0) {
        ALog.i(this.LIZ, "loadFinishAllowancePendant");
        InterfaceC1128410fMS interfaceC1128410fMS = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
        if (interfaceC1128410fMS != null) {
            interfaceC1128410fMS.LJIIZILJ(new ALambdaS550S0200000_25(this, (PendantLayerFactoryImpl) function0, (Function0<Unit>) 90));
        }
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory
    public final void LIZJ(Function0<Unit> function0) {
        ALog.i(this.LIZ, "preLoadAllowancePendant");
        C1128350fMM c1128350fMM = C1128350fMM.LIZ;
        c1128350fMM.LIZIZ(AFLambdaS383S0000000_25.get$arr$(638));
        LJ().LIZLLL();
        C1128360fMN c1128360fMNLIZ = c1128350fMM.LIZ();
        if (c1128360fMNLIZ != null && c1128360fMNLIZ.LJFF > 0) {
            InterfaceC1128410fMS interfaceC1128410fMS = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
            if (interfaceC1128410fMS != null) {
                interfaceC1128410fMS.LLLLLILLIL();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        this.LIZJ = function0;
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShowEvent(C1128520fMd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i(this.LIZ, "receive PendantShowEvent");
        C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
        if (c1128360fMNLIZ != null && c1128360fMNLIZ.LJ) {
            ALog.i(this.LIZ, "preLoadAllowancePendantFinished");
            InterfaceC1128410fMS interfaceC1128410fMS = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
            if (interfaceC1128410fMS != null) {
                interfaceC1128410fMS.LLLLLILLIL();
            }
            Function0<Unit> function0 = this.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            this.LIZJ = null;
            EventBusWrapper.unregister(this);
        }
    }
}
