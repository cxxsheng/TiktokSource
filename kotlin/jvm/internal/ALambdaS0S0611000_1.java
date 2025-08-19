package kotlin.jvm.internal;

import X.C04CE;
import X.C1030803tn;
import X.C1107940epR;
import X.InterfaceC1032403u3;
import android.os.Handler;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS224S0300000_1;
import kotlin.jvm.internal.ALambdaS82S0400000_1;

/* loaded from: classes12.dex */
public class ALambdaS0S0611000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public boolean z6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0611000_1 aLambdaS0S0611000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("123onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0611000_1.l3);
        sb.append(" preCenterUI:");
        sb.append((View) aLambdaS0S0611000_1.l4);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0611000_1.l2);
        campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
        Handler handlerLJFF = ((NewPendantStyleUIHandler) aLambdaS0S0611000_1.l5).LJFF();
        final NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) aLambdaS0S0611000_1.l5;
        final View view = (View) aLambdaS0S0611000_1.l2;
        final boolean z = aLambdaS0S0611000_1.z6;
        final CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS0S0611000_1.l0;
        final Function0 function0 = (Function0) aLambdaS0S0611000_1.l1;
        handlerLJFF.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler$onShowBusinessInner$2$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NewPendantStyleUIHandler newPendantStyleUIHandler2 = newPendantStyleUIHandler;
                newPendantStyleUIHandler2.LJIIIIZZ = false;
                View view2 = view;
                boolean z2 = z;
                CoinPendantConf coinPendantConf2 = coinPendantConf;
                final Function0<Unit> function02 = function0;
                newPendantStyleUIHandler2.LJ = 0;
                C04CE.LIZIZ.extendAnimationHelper().LIZ(view2, new ALambdaS224S0300000_1(newPendantStyleUIHandler2, view2, coinPendantConf2, 4), z2);
                newPendantStyleUIHandler2.LJFF().postDelayed(new Runnable() { // from class: X.03tt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                }, 300L);
            }
        }, aLambdaS0S0611000_1.i7 * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0611000_1 aLambdaS0S0611000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0611000_1.l3);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0611000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0611000_1.l1);
        campaignLogger.i("LargeAmountOpenUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((LargeAmountOpenNormalUIHandler) aLambdaS0S0611000_1.l5).LJIIIIZZ.getValue();
            final View view = (View) aLambdaS0S0611000_1.l1;
            final boolean z = aLambdaS0S0611000_1.z6;
            final LargeAmountOpenNormalUIHandler largeAmountOpenNormalUIHandler = (LargeAmountOpenNormalUIHandler) aLambdaS0S0611000_1.l5;
            final View view2 = (View) aLambdaS0S0611000_1.l2;
            final CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS0S0611000_1.l4;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler$showBubbleAndCenter$1$extendPlayer$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = view;
                    boolean z2 = z;
                    LargeAmountOpenNormalUIHandler largeAmountOpenNormalUIHandler2 = largeAmountOpenNormalUIHandler;
                    largeAmountOpenNormalUIHandler2.LJII = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view3, new ALambdaS82S0400000_1(view3, largeAmountOpenNormalUIHandler2, view2, coinPendantConf, 0), z2));
                }
            }, aLambdaS0S0611000_1.i7 * 1000);
            C1107940epR.LIZIZ.notifyShowGuideConf((CoinPendantConf) aLambdaS0S0611000_1.l4);
        } else {
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LIZJ((View) aLambdaS0S0611000_1.l1, true);
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper != null) {
                interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS0S0611000_1.l1, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
            }
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper2 != null) {
                interfaceC1032403u3PendantUIHelper2.LIZ((View) aLambdaS0S0611000_1.l1, true);
            }
            ((LargeAmountOpenNormalUIHandler) aLambdaS0S0611000_1.l5).LJFF((View) aLambdaS0S0611000_1.l2, (CoinPendantConf) aLambdaS0S0611000_1.l4, false);
            ((LargeAmountOpenNormalUIHandler) aLambdaS0S0611000_1.l5).LIZIZ = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0611000_1(C1030803tn c1030803tn, View view, View view2, LargeAmountOpenNormalUIHandler largeAmountOpenNormalUIHandler, int i, CoinPendantConf coinPendantConf, View view3, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l5 = largeAmountOpenNormalUIHandler;
        this.i7 = i;
        this.l4 = coinPendantConf;
        this.l2 = view3;
        this.z6 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0611000_1(C1030803tn c1030803tn, C1030803tn c1030803tn2, View view, View view2, NewPendantStyleUIHandler newPendantStyleUIHandler, int i, boolean z, CoinPendantConf coinPendantConf, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = c1030803tn;
        this.l4 = c1030803tn2;
        this.l2 = view;
        this.l5 = view2;
        this.i7 = newPendantStyleUIHandler;
        this.z6 = i;
        this.l0 = z;
        this.l1 = coinPendantConf;
    }
}
