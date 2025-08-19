package kotlin.jvm.internal;

import X.C04C7;
import X.C04C8;
import X.C0CZE;
import X.C1102010efs;
import X.C1102960ehP;
import X.C1104270ejW;
import X.C1107490eoi;
import X.C1107600eot;
import X.C1129000fNP;
import X.C1133690fUy;
import X.C1134270fVu;
import X.C1134350fW2;
import X.C1134720fWd;
import X.C1135690fYC;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107590eos;
import X.InterfaceC1128610fMm;
import X.InterfaceC1129050fNU;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.pendant.atom.impl.task.PendantVideoTypeRule;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS85S0210000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        BaseCoinManager baseCoinManager = (BaseCoinManager) aLambdaS85S0210000_25.l1;
        InterfaceC1107450eoe interfaceC1107450eoe = baseCoinManager.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZIZ(0L, new ALambdaS85S0210000_25(baseCoinManager, aLambdaS85S0210000_25.z2, (C1107600eot) aLambdaS85S0210000_25.l0, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        int i;
        InterfaceC1128610fMm interfaceC1128610fMm = (InterfaceC1128610fMm) aLambdaS85S0210000_25.l1;
        InterfaceC1129050fNU interfaceC1129050fNU = (InterfaceC1129050fNU) aLambdaS85S0210000_25.l0;
        Intrinsics.checkNotNull(interfaceC1129050fNU);
        if (aLambdaS85S0210000_25.z2) {
            i = 2;
        } else {
            i = 1;
        }
        C1129000fNP.LJFF(interfaceC1128610fMm, interfaceC1129050fNU, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        C1134270fVu c1134270fVuLJI;
        C1134350fW2 c1134350fW2LJ;
        C1133690fUy c1133690fUy = ((C1134720fWd) aLambdaS85S0210000_25.l0).LIZ;
        if (c1133690fUy != null && (c1134350fW2LJ = c1133690fUy.LJ()) != null) {
            c1134270fVuLJI = c1134350fW2LJ.LJI();
        } else {
            c1134270fVuLJI = null;
        }
        C1135690fYC.LIZJ(c1134270fVuLJI, ((MainPendantView) aLambdaS85S0210000_25.l1).getCurrentCenterImageView());
        MainPendantView.d3(((MainPendantView) aLambdaS85S0210000_25.l1).getCurrentCenterImageView(), null, true, aLambdaS85S0210000_25.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aLambdaS85S0210000_25.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        View view = (View) aLambdaS85S0210000_25.l1;
        if (view != null) {
            view.setVisibility(8);
        }
        if (aLambdaS85S0210000_25.z2 && (lottieAnimationView = (LottieAnimationView) aLambdaS85S0210000_25.l0) != null) {
            lottieAnimationView.playAnimation();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        boolean zContains;
        C1102010efs c1102010efs = (C1102010efs) aLambdaS85S0210000_25.l1;
        if (((C1104270ejW) aLambdaS85S0210000_25.l0) == null) {
            zContains = c1102010efs.LJFF;
        } else if (c1102010efs.LIZLLL.isEmpty()) {
            zContains = ((C1102010efs) aLambdaS85S0210000_25.l1).LJ;
        } else if (aLambdaS85S0210000_25.z2) {
            if (!((C1102010efs) aLambdaS85S0210000_25.l1).LIZLLL.contains(((C1104270ejW) aLambdaS85S0210000_25.l0).LIZIZ)) {
                zContains = true;
            } else {
                zContains = false;
            }
        } else {
            zContains = ((C1102010efs) aLambdaS85S0210000_25.l1).LIZLLL.contains(((C1104270ejW) aLambdaS85S0210000_25.l0).LIZIZ);
        }
        c1102010efs.LIZIZ(Boolean.valueOf(zContains));
        String str = ((C1102010efs) aLambdaS85S0210000_25.l1).LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video change ");
        sb.append((C1104270ejW) aLambdaS85S0210000_25.l0);
        sb.append(", rule ");
        sb.append(((C1102010efs) aLambdaS85S0210000_25.l1).LIZLLL);
        ALog.d(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        C1134350fW2 c1134350fW2LJ;
        DuxTextView currentCenterTextView = ((MainPendantView) aLambdaS85S0210000_25.l1).getCurrentCenterTextView();
        if (currentCenterTextView != null) {
            currentCenterTextView.setVisibility(8);
        }
        MainPendantView.d3(((MainPendantView) aLambdaS85S0210000_25.l1).getCurrentCenterImageView(), null, true, aLambdaS85S0210000_25.z2);
        C1133690fUy c1133690fUy = ((C1134720fWd) aLambdaS85S0210000_25.l0).LIZ;
        if (c1133690fUy != null && (c1134350fW2LJ = c1133690fUy.LJ()) != null && c1134350fW2LJ.LIZJ() != null) {
            MainPendantView mainPendantView = (MainPendantView) aLambdaS85S0210000_25.l1;
            MainPendantView.d3(mainPendantView.M, new ALambdaS856S0100000_25(mainPendantView, 439), true, aLambdaS85S0210000_25.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        boolean zContains;
        PendantVideoTypeRule pendantVideoTypeRule = (PendantVideoTypeRule) aLambdaS85S0210000_25.l1;
        if (((C1102960ehP) aLambdaS85S0210000_25.l0) == null) {
            zContains = pendantVideoTypeRule.LJFF;
        } else if (pendantVideoTypeRule.LIZLLL.isEmpty()) {
            zContains = ((PendantVideoTypeRule) aLambdaS85S0210000_25.l1).LJ;
        } else if (aLambdaS85S0210000_25.z2) {
            if (!((PendantVideoTypeRule) aLambdaS85S0210000_25.l1).LIZLLL.contains(((C1102960ehP) aLambdaS85S0210000_25.l0).LIZIZ)) {
                zContains = true;
            } else {
                zContains = false;
            }
        } else {
            zContains = ((PendantVideoTypeRule) aLambdaS85S0210000_25.l1).LIZLLL.contains(((C1102960ehP) aLambdaS85S0210000_25.l0).LIZIZ);
        }
        pendantVideoTypeRule.LIZIZ(Boolean.valueOf(zContains));
        String str = ((PendantVideoTypeRule) aLambdaS85S0210000_25.l1).LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video change ");
        sb.append((C1102960ehP) aLambdaS85S0210000_25.l0);
        sb.append(", rule ");
        sb.append(((PendantVideoTypeRule) aLambdaS85S0210000_25.l1).LIZLLL);
        ALog.d(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S0210000_25 aLambdaS85S0210000_25) {
        CoinTaskManager coinTaskManager;
        File file;
        String path;
        BaseCoinManager baseCoinManager;
        C1107490eoi c1107490eoi;
        File file2;
        String path2;
        List<Integer> listArrayListOf;
        C0CZE c0czeLIZJ;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        List<Integer> listArrayListOf2;
        C0CZE c0czeLIZJ2;
        String path3;
        File file3;
        String path4;
        InterfaceC1107590eos interfaceC1107590eosInvoke2;
        CoinChecker coinChecker = ((BaseCoinManager) aLambdaS85S0210000_25.l1).o;
        if (coinChecker != null) {
            coinChecker.LIZLLL();
        }
        IGlobalAcViewModel iGlobalAcViewModelLJIIJJI = GlobalAcViewModelImpl.LJIIJJI();
        if (iGlobalAcViewModelLJIIJJI != null) {
            iGlobalAcViewModelLJIIJJI.LJIIJ(PendantConditionChangeCaller.COIN_LOTTIE_REFRESH);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("CoinManager", "onSuccess: set lottie");
        BaseCoinManager baseCoinManager2 = (BaseCoinManager) aLambdaS85S0210000_25.l1;
        C1107490eoi c1107490eoi2 = baseCoinManager2.y;
        if (c1107490eoi2 != null) {
            C1107600eot c1107600eot = (C1107600eot) aLambdaS85S0210000_25.l0;
            File file4 = c1107490eoi2.LIZ;
            if (file4 != null && (path3 = file4.getPath()) != null && (file3 = c1107490eoi2.LIZIZ) != null && (path4 = file3.getPath()) != null) {
                Function0<? extends InterfaceC1107590eos> function0 = baseCoinManager2.f;
                if (function0 != null && (interfaceC1107590eosInvoke2 = function0.invoke()) != null) {
                    interfaceC1107590eosInvoke2.LJFF(path3, path4, c1107600eot.LJIIIZ());
                }
                String str = C04C7.LIZ;
                C04C7.LIZ = path3;
                C04C7.LIZIZ = path4;
                ArrayList<Integer> arrayListLJIIIZ = c1107600eot.LJIIIZ();
                if (arrayListLJIIIZ == null) {
                    arrayListLJIIIZ = CollectionsKt__CollectionsKt.arrayListOf(1, 33, 66);
                }
                Intrinsics.checkNotNullParameter(arrayListLJIIIZ, "<set-?>");
                C04C7.LIZJ = arrayListLJIIIZ;
            }
        }
        C1107490eoi c1107490eoi3 = ((BaseCoinManager) aLambdaS85S0210000_25.l1).z;
        if (c1107490eoi3 != null && (file = c1107490eoi3.LIZ) != null && (path = file.getPath()) != null && (c1107490eoi = (baseCoinManager = (BaseCoinManager) aLambdaS85S0210000_25.l1).z) != null && (file2 = c1107490eoi.LIZIZ) != null && (path2 = file2.getPath()) != null) {
            Function0<? extends InterfaceC1107590eos> function02 = baseCoinManager.f;
            if (function02 != null && (interfaceC1107590eosInvoke = function02.invoke()) != null) {
                C1107600eot c1107600eot2 = baseCoinManager.e;
                if (c1107600eot2 == null || (c0czeLIZJ2 = c1107600eot2.LIZJ()) == null || (listArrayListOf2 = c0czeLIZJ2.LIZIZ()) == null) {
                    listArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(162, 195, 350);
                }
                interfaceC1107590eosInvoke.LIZ(path, path2, listArrayListOf2);
            }
            String str2 = C04C8.LIZ;
            C04C8.LIZ = path;
            C04C8.LIZIZ = path2;
            C1107600eot c1107600eot3 = baseCoinManager.e;
            if (c1107600eot3 == null || (c0czeLIZJ = c1107600eot3.LIZJ()) == null || (listArrayListOf = c0czeLIZJ.LIZIZ()) == null) {
                listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(162, 195, 350);
            }
            Intrinsics.checkNotNullParameter(listArrayListOf, "<set-?>");
            C04C8.LIZJ = listArrayListOf;
        }
        if (!aLambdaS85S0210000_25.z2 && (coinTaskManager = ((BaseCoinManager) aLambdaS85S0210000_25.l1).h) != null && coinTaskManager.w) {
            campaignLogger.i("CoinManager", "is stop user and from page change");
        } else {
            ((BaseCoinManager) aLambdaS85S0210000_25.l1).LJIIZILJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(InterfaceC1128610fMm interfaceC1128610fMm, InterfaceC1129050fNU interfaceC1129050fNU, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1128610fMm;
        this.l0 = interfaceC1129050fNU;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(MainPendantView mainPendantView, boolean z, C1134720fWd c1134720fWd, int i) {
        super(0);
        this.$t = i;
        this.l1 = mainPendantView;
        this.z2 = z;
        this.l0 = c1134720fWd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(LottieAnimationView lottieAnimationView, View view, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = lottieAnimationView;
        this.l1 = view;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(PendantVideoTypeRule pendantVideoTypeRule, C1102960ehP c1102960ehP, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = pendantVideoTypeRule;
        this.l0 = c1102960ehP;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(C1102010efs c1102010efs, C1104270ejW c1104270ejW, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1102010efs;
        this.l0 = c1104270ejW;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(C1134720fWd c1134720fWd, MainPendantView mainPendantView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1134720fWd;
        this.l1 = mainPendantView;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0210000_25(BaseCoinManager baseCoinManager, boolean z, C1107600eot c1107600eot, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseCoinManager;
        this.z2 = z;
        this.l0 = c1107600eot;
    }
}
