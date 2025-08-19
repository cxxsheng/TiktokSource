package com.ss.android.ugc.pendant_base.impl;

import X.C1101980efp;
import X.C1102220egD;
import X.C1127460fKv;
import X.C1127640fLD;
import X.C1128350fMM;
import X.C1128360fMN;
import X.C1128380fMP;
import X.C1128420fMT;
import X.C1128560fMh;
import X.C1131490fRQ;
import X.C1132990fTq;
import X.InterfaceC1128070fLu;
import X.InterfaceC1128310fMI;
import X.InterfaceC1128400fMR;
import X.InterfaceC1128410fMS;
import X.InterfaceC1129440fO7;
import X.InterfaceC1129490fOC;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePendantReportServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantReportService;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.NewPendantFactoryImpl;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.PendantLayerFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.adapt.FloatServiceAdapterComponent;
import com.ss.android.ugc.pendant_base.presenter.gift.NewGiftPendantPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS127S0101000_25;
import kotlin.jvm.internal.ALambdaS39S0001000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class PendantTypeService implements IPendantTypeService, InterfaceC1128310fMI {
    public static volatile PendantTypeService LJIIIZ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(598));
    public int LIZIZ = LJIIL().getInt("pendant_type", 0);
    public String LIZJ = LJIIL().getString("change_method", "");
    public boolean LIZLLL = LJIIL().getBoolean("pendant_animation_state", false);
    public int LJ = this.LIZIZ;
    public boolean LJIIIIZZ = LJIIL().getBoolean("hit_allowance", false);

    public static PendantTypeService LJIIJJI() {
        if (LJIIIZ == null) {
            synchronized (PendantTypeService.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new PendantTypeService();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final void LJIIIZ() {
        C1127640fLD.LIZ();
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final int getPendantType() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final boolean LIZJ() {
        if (this.LIZIZ >= 2 && this.LIZLLL) {
            return false;
        }
        return true;
    }

    public final Keva LJIIL() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static IPendantTypeService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantTypeService.class, false);
        if (serviceFromMap != null) {
            return (IPendantTypeService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final Integer LIZ() {
        if (!LIZJ() && AccountProxyService.userService().isLogin()) {
            C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
            if (c1128360fMNLIZ != null && c1128360fMNLIZ.LIZJ) {
                if (Intrinsics.areEqual(this.LIZJ, "manual")) {
                    return 2;
                }
                return 3;
            }
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final void LJ() {
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantAnimationState :");
        sb.append(true);
        ALog.i("PendantTypeService", StringBuilderCache.release(sb));
        this.LIZLLL = true;
        LJIIL().storeBoolean("pendant_animation_state", this.LIZLLL);
        if (!LIZJ() && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.hidePendant(false, false);
        }
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final void LIZLLL(boolean z) {
        IGrowthShoppingService iGrowthShoppingServiceLJIL;
        this.LJIIIIZZ = z;
        LJIIL().storeBoolean("hit_allowance", z);
        if (this.LJIIIIZZ && (iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL()) != null) {
            iGrowthShoppingServiceLJIL.LJIILJJIL();
        }
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final void LJII(boolean z) {
        String str;
        IPendantReportService iPendantReportServiceLIZ;
        if (z) {
            str = "manual";
        } else {
            str = "auto";
        }
        this.LIZJ = str;
        LJIIL().storeString("change_method", this.LIZJ);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantReportService.class, false);
        if (serviceFromMap != null) {
            iPendantReportServiceLIZ = (IPendantReportService) serviceFromMap;
        } else {
            iPendantReportServiceLIZ = DowngradePendantReportServiceImpl.LIZ();
        }
        iPendantReportServiceLIZ.setEarnEcomCoinStatus(LIZ());
    }

    @Override // X.InterfaceC1128310fMI
    public final void LJFF(String str, boolean z) {
        C1127460fKv currentScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMatchPendantRules ");
        sb.append(z);
        sb.append(", ");
        sb.append(str);
        ALog.i("PendantTypeService", StringBuilderCache.release(sb));
        if (z) {
            Intrinsics.areEqual(str, "recommend");
            if (this.LJFF) {
                this.LJFF = false;
                if (this.LIZIZ == 2) {
                    ALog.i("PendantTypeService", "rotateSwitch true");
                    if (this.LIZIZ == 2) {
                        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
                        if (iGrowthShoppingServiceLJIL != null) {
                            iGrowthShoppingServiceLJIL.LJIJI();
                        }
                        ALog.i("PendantTypeService", "preLoadAllowancePendant");
                        PendantLayerFactoryImpl.LJ().LIZJ(AFLambdaS323S0000000_25.get$arr$(600));
                    }
                } else {
                    ALog.i("PendantTypeService", "rotateSwitch false");
                    IGrowthShoppingService iGrowthShoppingServiceLJIL2 = GrowthShoppingDowngradeImpl.LJIL();
                    if (iGrowthShoppingServiceLJIL2 != null) {
                        iGrowthShoppingServiceLJIL2.LJIJ();
                    }
                }
            }
        }
        Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        String str2 = null;
        if (!(obj instanceof InterfaceC1128070fLu)) {
            obj = null;
        }
        InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
        if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null) {
            str2 = currentScene.LIZ;
        }
        boolean zAreEqual = Intrinsics.areEqual(str2, "lucky_cat");
        if (this.LJI && !zAreEqual) {
            this.LJI = false;
            this.LJII = true;
        }
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final void LIZIZ(int i, C1132990fTq c1132990fTq, Integer num, String enterFrom, boolean z) {
        boolean z2;
        C1128560fMh c1128560fMh;
        C1128420fMT c1128420fMTLLZLLLL;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        int i2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ALog.i("PendantTypeService", "switchPendantTypeFromTaskPage");
        if (!this.LJFF && (i != (i2 = this.LIZIZ) || !this.LIZLLL)) {
            this.LJ = i2;
        }
        if (i != this.LIZIZ || !this.LIZLLL) {
            boolean z3 = false;
            if (this.LJ == i && this.LIZLLL) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.LJFF = z2;
            if (z2) {
                this.LJII = false;
            }
            if (!z) {
                if (z2 || this.LJII) {
                    z3 = true;
                }
                this.LJI = z3;
            }
            LJII(true);
            LJIIIIZZ(i, c1132990fTq, num, enterFrom, true);
            if (i == 2) {
                LJ();
                INewPendantFactory iNewPendantFactoryLJ = NewPendantFactoryImpl.LJ();
                InterfaceC1128400fMR interfaceC1128400fMRLIZLLL = null;
                if (iNewPendantFactoryLJ != null) {
                    interfaceC1128400fMRLIZLLL = iNewPendantFactoryLJ.LIZLLL();
                }
                if ((interfaceC1128400fMRLIZLLL instanceof C1128560fMh) && (c1128560fMh = (C1128560fMh) interfaceC1128400fMRLIZLLL) != null && (c1128420fMTLLZLLLL = c1128560fMh.LLZLLLL()) != null && (interfaceC1129440fO7 = c1128420fMTLLZLLLL.LIZJ) != null) {
                    interfaceC1129440fO7.LJIIL();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService
    public final void LJIIIIZZ(int i, C1132990fTq c1132990fTq, Integer num, String enterFrom, boolean z) {
        int iIntValue;
        NewGiftPendantPresenter newGiftPendantPresenter;
        FloatLayerService floatLayerServiceLJI;
        NewGiftPendantPresenter newGiftPendantPresenter2;
        FloatServiceAdapterComponent floatServiceAdapterComponent;
        IVideoPendant iVideoPendantLIZIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPendantType :");
        sb.append(this.LIZIZ);
        sb.append(" pendantType :");
        sb.append(i);
        sb.append(" needRegister: ");
        sb.append(z);
        sb.append(" enterFrom :");
        sb.append(enterFrom);
        sb.append(" pendantAnimationFinish :");
        sb.append(this.LIZLLL);
        sb.append(' ');
        ALog.i("PendantTypeService", StringBuilderCache.release(sb));
        this.LIZIZ = i;
        LJIIL().storeInt("pendant_type", i);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = C1131490fRQ.LJII;
        }
        C1131490fRQ.LJII = iIntValue;
        Lazy lazy = PolarisKevaHelper.LIZ;
        PolarisKevaHelper.LIZJ("key_loop_duration", C1131490fRQ.LJII);
        if (i == 2) {
            if (c1132990fTq == null) {
                C1128350fMM.LIZ.LIZIZ(new ALambdaS39S0001000_25(iIntValue, 4));
            } else {
                C1128350fMM.LIZ.LIZIZ(new ALambdaS127S0101000_25(iIntValue, c1132990fTq, 2));
            }
        }
        if (z) {
            PendantLayerFactoryImpl.LJ().LIZIZ();
            InterfaceC1128410fMS interfaceC1128410fMS = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
            if (interfaceC1128410fMS != null) {
                interfaceC1128410fMS.LLJLLIL(this);
            }
        } else {
            InterfaceC1128410fMS interfaceC1128410fMS2 = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
            if (interfaceC1128410fMS2 != null) {
                interfaceC1128410fMS2.LJLL(this);
            }
        }
        InterfaceC1129490fOC interfaceC1129490fOCLJ = null;
        if (!LIZJ()) {
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                iVideoPendantLIZIZ.hidePendant(false, false);
            }
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 != null) {
                interfaceC1129490fOCLJ = iPendantFactoryLJII2.LJ();
            }
            if ((interfaceC1129490fOCLJ instanceof NewGiftPendantPresenter) && (newGiftPendantPresenter2 = (NewGiftPendantPresenter) interfaceC1129490fOCLJ) != null && (floatServiceAdapterComponent = newGiftPendantPresenter2.z) != null) {
                floatServiceAdapterComponent.LLZ();
                return;
            }
            return;
        }
        IPendantFactory iPendantFactoryLJII3 = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII3 != null) {
            interfaceC1129490fOCLJ = iPendantFactoryLJII3.LJ();
        }
        if (!(interfaceC1129490fOCLJ instanceof NewGiftPendantPresenter) || (newGiftPendantPresenter = (NewGiftPendantPresenter) interfaceC1129490fOCLJ) == null || newGiftPendantPresenter.z == null || (floatLayerServiceLJI = FloatLayerServiceImpl.LJI()) == null) {
            return;
        }
        floatLayerServiceLJI.LIZLLL("ShoppingTabPendant");
    }
}
