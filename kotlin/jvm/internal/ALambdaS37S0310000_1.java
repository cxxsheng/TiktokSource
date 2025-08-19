package kotlin.jvm.internal;

import X.C04CE;
import X.C1010503qW;
import X.C1030803tn;
import X.C1034103uK;
import X.InterfaceC1033303uC;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessUIProxy;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceAnimatorHandler;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownAnimationHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS37S0310000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0310000_1 aLambdaS37S0310000_1) {
        View view = (View) aLambdaS37S0310000_1.l0;
        boolean z = aLambdaS37S0310000_1.z3;
        ((FirstCycleVideoExperienceAnimatorHandler) aLambdaS37S0310000_1.l2).LIZJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view, new ALambdaS474S0200000_1(view, (View) aLambdaS37S0310000_1.l1, (Function1<? super Boolean, Unit>) 39), z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0310000_1 aLambdaS37S0310000_1) {
        View view = (View) aLambdaS37S0310000_1.l0;
        boolean z = aLambdaS37S0310000_1.z3;
        ((UnLoginCountDownAnimationHandler) aLambdaS37S0310000_1.l2).LIZJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view, new ALambdaS474S0200000_1(view, (View) aLambdaS37S0310000_1.l1, (Function1<? super Boolean, Unit>) 43), z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0310000_1 aLambdaS37S0310000_1) {
        View view = (View) aLambdaS37S0310000_1.l0;
        boolean z = aLambdaS37S0310000_1.z3;
        ((WatchExperienceAnimationHandler) aLambdaS37S0310000_1.l2).LIZJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view, new ALambdaS474S0200000_1(view, (View) aLambdaS37S0310000_1.l1, (Function1<? super Boolean, Unit>) 44), z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0310000_1 aLambdaS37S0310000_1) {
        BusinessStateManager businessStateManager = ((BusinessStateHandler) aLambdaS37S0310000_1.l2).a;
        InterfaceC1033303uC currentOwner = (InterfaceC1033303uC) aLambdaS37S0310000_1.l1;
        boolean z = aLambdaS37S0310000_1.z3;
        C1030803tn reason = (C1030803tn) aLambdaS37S0310000_1.l0;
        businessStateManager.getClass();
        Intrinsics.checkNotNullParameter(currentOwner, "currentOwner");
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashSet<CoinPendantView> hashSetLIZJ = businessStateManager.LIZJ();
        Iterator<CoinPendantView> it = hashSetLIZJ.iterator();
        while (it.hasNext()) {
            CoinPendantView pendantView = it.next();
            BusinessUIProxy businessUIProxyLIZLLL = businessStateManager.LIZLLL();
            businessUIProxyLIZLLL.getClass();
            Intrinsics.checkNotNullParameter(pendantView, "pendantView");
            View viewLJ = BusinessUIProxy.LJ(pendantView, BusinessUIProxy.LJIIIIZZ(currentOwner));
            View viewLJII = BusinessUIProxy.LJII(pendantView, BusinessUIProxy.LJIIJJI(currentOwner));
            View viewLJI = BusinessUIProxy.LJI(pendantView, BusinessUIProxy.LJIIIZ(currentOwner));
            C1034103uK c1034103uKLJIL = pendantView.LJIL();
            if (z) {
                C1010503qW.LIZIZ(pendantView);
                if (viewLJ == null) {
                    viewLJ = BusinessUIProxy.LIZ(currentOwner, pendantView);
                }
                if (viewLJII == null) {
                    viewLJII = BusinessUIProxy.LIZJ(currentOwner, pendantView);
                }
                if (viewLJI == null) {
                    viewLJI = BusinessUIProxy.LIZIZ(currentOwner, pendantView);
                }
                currentOwner.LJIIIIZZ().LIZ(viewLJ, viewLJII, viewLJI, reason, c1034103uKLJIL);
                if (reason.LIZ == 2) {
                    businessUIProxyLIZLLL.LJIIJ().LIZJ(reason, null, currentOwner, pendantView, true);
                }
                if (businessUIProxyLIZLLL.LIZ == null) {
                    businessUIProxyLIZLLL.LIZ = new WeakReference<>(pendantView);
                }
            } else {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleCurBusinessVisibleChange curOwner:");
                sb.append(currentOwner);
                sb.append(" show:");
                sb.append(z);
                sb.append(" reason:");
                sb.append(reason);
                campaignLogger.i("BusinessUIProxy", StringBuilderCache.release(sb));
                C04CE.LIZIZ.extendAnimationHelper().LJII(pendantView, true);
                currentOwner.LJIIIIZZ().LIZIZ(viewLJ, viewLJII, viewLJI, reason, c1034103uKLJIL);
            }
        }
        if (hashSetLIZJ.size() <= 0) {
            BusinessStateHandler businessStateHandler = businessStateManager.LIZLLL;
            businessStateHandler.getClass();
            CampaignLogger.INSTANCE.e("BusinessStateHandler", "notifyNeedRefresh");
            businessStateHandler.g = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0310000_1(View view, View view2, boolean z, FirstCycleVideoExperienceAnimatorHandler firstCycleVideoExperienceAnimatorHandler, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = view;
        this.z3 = view2;
        this.l2 = z;
        this.l1 = firstCycleVideoExperienceAnimatorHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0310000_1(View view, View view2, boolean z, UnLoginCountDownAnimationHandler unLoginCountDownAnimationHandler, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = view;
        this.z3 = view2;
        this.l2 = z;
        this.l1 = unLoginCountDownAnimationHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0310000_1(BusinessStateHandler businessStateHandler, InterfaceC1033303uC interfaceC1033303uC, boolean z, C1030803tn c1030803tn, int i) {
        super(0);
        this.$t = i;
        this.l2 = businessStateHandler;
        this.l1 = interfaceC1033303uC;
        this.z3 = z;
        this.l0 = c1030803tn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0310000_1(View view, View view2, boolean z, WatchExperienceAnimationHandler watchExperienceAnimationHandler, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = view;
        this.z3 = view2;
        this.l2 = z;
        this.l1 = watchExperienceAnimationHandler;
    }
}
