package kotlin.jvm.internal;

import X.C04CE;
import X.C1028103tM;
import X.InterfaceC1032403u3;
import Y.ACallableS7S0001000_1;
import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$ExtendBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS224S0300000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS224S0300000_1 aLambdaS224S0300000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aLambdaS224S0300000_1.l2;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) aLambdaS224S0300000_1.l1);
        }
        ViewGroup viewGroup2 = (ViewGroup) aLambdaS224S0300000_1.l2;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, (DuxTextView) aLambdaS224S0300000_1.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS224S0300000_1 aLambdaS224S0300000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.extendAnimationHelper().LIZJ((View) aLambdaS224S0300000_1.l0, true);
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper != null) {
            interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS224S0300000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
        }
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper2 != null) {
            interfaceC1032403u3PendantUIHelper2.LIZIZ((View) aLambdaS224S0300000_1.l0, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
        }
        ((CrowdFirstCycleExperienceUIHandler) aLambdaS224S0300000_1.l2).LJFF((View) aLambdaS224S0300000_1.l0, (CoinPendantConf) aLambdaS224S0300000_1.l1, false);
        ((CrowdFirstCycleExperienceUIHandler) aLambdaS224S0300000_1.l2).LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS224S0300000_1 aLambdaS224S0300000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.extendAnimationHelper().LIZJ((View) aLambdaS224S0300000_1.l0, true);
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper != null) {
            interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS224S0300000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
        }
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper2 != null) {
            interfaceC1032403u3PendantUIHelper2.LIZIZ((View) aLambdaS224S0300000_1.l0, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
        }
        ((CrowdIncentiveLotteryUIHandler) aLambdaS224S0300000_1.l2).LJFF((View) aLambdaS224S0300000_1.l0, (CoinPendantConf) aLambdaS224S0300000_1.l1, false);
        ((CrowdIncentiveLotteryUIHandler) aLambdaS224S0300000_1.l2).LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS224S0300000_1 aLambdaS224S0300000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.extendAnimationHelper().LIZJ((View) aLambdaS224S0300000_1.l0, true);
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper != null) {
            interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS224S0300000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
        }
        ((LargeAmountOpenUIHandler) aLambdaS224S0300000_1.l2).LJFF((View) aLambdaS224S0300000_1.l0, (CoinPendantConf) aLambdaS224S0300000_1.l1, false);
        LargeAmountOpenUIHandler largeAmountOpenUIHandler = (LargeAmountOpenUIHandler) aLambdaS224S0300000_1.l2;
        View view = (View) aLambdaS224S0300000_1.l0;
        largeAmountOpenUIHandler.getClass();
        LargeAmountOpenUIHandler.LJII(view);
        ((LargeAmountOpenUIHandler) aLambdaS224S0300000_1.l2).LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS224S0300000_1 aLambdaS224S0300000_1, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ((Boolean) obj).booleanValue();
        ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LJIILL((View) aLambdaS224S0300000_1.l1, true);
        if (((CoinPendantConf) aLambdaS224S0300000_1.l0).getCountVideoTask() == null) {
            View view = ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LJFF;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f081074);
            }
            View view2 = ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LJFF;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d4f)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            NewPendantUIBusinessOwner newPendantUIBusinessOwner = ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LIZ;
            newPendantUIBusinessOwner.LIZ = null;
            C1028103tM.LIZIZ(newPendantUIBusinessOwner);
        } else {
            ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LJII();
        }
        CoinPendantConfBubble bubble = ((CoinPendantConf) aLambdaS224S0300000_1.l0).getBubble();
        if (bubble != null && Intrinsics.areEqual(bubble.getNeedRequestWhenDismiss(), Boolean.TRUE)) {
            CoinPendantConfBubble bubble2 = ((CoinPendantConf) aLambdaS224S0300000_1.l0).getBubble();
            if (bubble2 != null) {
                bubble2.setNeedRequestWhenDismiss(Boolean.FALSE);
            }
            QmiHandler.removeCallbacksAndMessages2(((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LJFF(), null);
            ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LIZ.getClass();
            Task.callInBackground(new ACallableS7S0001000_1(1));
            NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2;
            newPendantStyleUIHandler.LJIIIIZZ(newPendantStyleUIHandler.LIZ.LIZ);
        } else {
            ((NewPendantStyleUIHandler) aLambdaS224S0300000_1.l2).LIZ.getClass();
            Task.callInBackground(new ACallableS7S0001000_1(1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS224S0300000_1(ViewGroup viewGroup, View view, DuxTextView duxTextView, int i) {
        super(1);
        this.$t = i;
        this.l2 = viewGroup;
        this.l1 = view;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS224S0300000_1(NewPendantStyleUIHandler newPendantStyleUIHandler, View view, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l2 = newPendantStyleUIHandler;
        this.l1 = view;
        this.l0 = coinPendantConf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS224S0300000_1(View view, LargeAmountOpenUIHandler largeAmountOpenUIHandler, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l2 = largeAmountOpenUIHandler;
        this.l1 = coinPendantConf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS224S0300000_1(View view, CrowdFirstCycleExperienceUIHandler crowdFirstCycleExperienceUIHandler, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l2 = crowdFirstCycleExperienceUIHandler;
        this.l1 = coinPendantConf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS224S0300000_1(View view, CrowdIncentiveLotteryUIHandler crowdIncentiveLotteryUIHandler, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l2 = crowdIncentiveLotteryUIHandler;
        this.l1 = coinPendantConf;
    }
}
