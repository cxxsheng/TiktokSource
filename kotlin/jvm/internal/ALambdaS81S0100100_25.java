package kotlin.jvm.internal;

import X.AbstractC1107270eoM;
import X.InterfaceC1104120ejH;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.MultiVideoTimerViewHelper;
import com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS81S0100100_25 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS81S0100100_25 aLambdaS81S0100100_25) {
        RefreshTaskApi.LIZ("polling");
        ((UGBizTaskManagerHandler) aLambdaS81S0100100_25.l0).startPollingTask(aLambdaS81S0100100_25.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S0100100_25 aLambdaS81S0100100_25) {
        long j = aLambdaS81S0100100_25.j1;
        if (j >= 1000) {
            long j2 = j / 1000;
            MultiVideoTimerViewHelper multiVideoTimerViewHelper = (MultiVideoTimerViewHelper) aLambdaS81S0100100_25.l0;
            multiVideoTimerViewHelper.LJI = j2;
            InterfaceC1104120ejH interfaceC1104120ejHLJIILLIIL = multiVideoTimerViewHelper.LJIILLIIL(AppMonitor.INSTANCE.getCurrentActivity());
            if (interfaceC1104120ejHLJIILLIIL != null) {
                interfaceC1104120ejHLJIILLIIL.LJIIIIZZ(j2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS81S0100100_25 aLambdaS81S0100100_25) {
        AbstractC1107270eoM abstractC1107270eoM = ((CoinTaskManager) aLambdaS81S0100100_25.l0).b;
        if (abstractC1107270eoM != null) {
            abstractC1107270eoM.LJFF(aLambdaS81S0100100_25.j1 * 1000);
        }
        AbstractC1107270eoM abstractC1107270eoM2 = ((CoinTaskManager) aLambdaS81S0100100_25.l0).b;
        if (abstractC1107270eoM2 != null && !abstractC1107270eoM2.LJI()) {
            CampaignLogger.INSTANCE.d("CoinTaskManager", "getTimerGroup()?.onStatusChanged() == false");
            AbstractC1107270eoM abstractC1107270eoM3 = ((CoinTaskManager) aLambdaS81S0100100_25.l0).b;
            if (abstractC1107270eoM3 != null) {
                abstractC1107270eoM3.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS81S0100100_25 r6) {
        /*
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor r0 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor) r0
            com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog r4 = r0.LJI
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r6.j1
            long r2 = r2 - r0
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor r0 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor) r0
            X.0WJ2 r1 = r0.LJII
            java.lang.String r0 = "img"
            r4.mobResourceSuccessEvent(r2, r0, r1)
            java.lang.Object r5 = r6.l0
            com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor r5 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor) r5
            com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup r1 = r5.LIZJ
            r0 = 2131563645(0x7f0d147d, float:1.8752753E38)
            r1.setContentView(r0)
            com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup r1 = r5.LIZJ
            r0 = 2131396240(0x7f0a8690, float:1.8413215E38)
            android.view.View r4 = r1.findViewById(r0)
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupManageInfo r0 = r0.getManageInfo()
            if (r0 == 0) goto L79
            java.util.List r0 = r0.getPopPage()
            if (r0 == 0) goto L79
            java.util.Iterator r6 = r0.iterator()
            r3 = 1
        L42:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r6.next()
            java.lang.String r0 = "feed"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            com.bytedance.ies.ugc.appcontext.AppMonitor r2 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r2.getCurrentActivity()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.service.MainActivityTabService r1 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            android.app.Activity r0 = r2.getCurrentActivity()
            boolean r0 = r1.LIZLLL(r0)
            if (r0 == 0) goto L6f
            r0 = 1
        L6d:
            r3 = r3 | r0
            goto L42
        L6f:
            r0 = 0
            goto L6d
        L71:
            if (r3 != 0) goto L79
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.LJ
            r0.invoke()
            goto Lb3
        L79:
            Y.AOSubscribeS368S0200000_25 r1 = new Y.AOSubscribeS368S0200000_25
            r0 = 0
            r1.<init>(r5, r4, r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r1)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            r0 = 385(0x181, float:5.4E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r1 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r1 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r1
            Y.AConsumerS112S0100000_25 r3 = new Y.AConsumerS112S0100000_25
            r0 = 68
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS909S0100000_25 r2 = new kotlin.jvm.internal.ALambdaS909S0100000_25
            r0 = 114(0x72, float:1.6E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 68
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        Lb3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS81S0100100_25.invoke$0(kotlin.jvm.internal.ALambdaS81S0100100_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0100100_25(PopupV2Processor popupV2Processor, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = popupV2Processor;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0100100_25(UGBizTaskManagerHandler uGBizTaskManagerHandler, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = uGBizTaskManagerHandler;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0100100_25(CoinTaskManager coinTaskManager, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinTaskManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0100100_25(long j, MultiVideoTimerViewHelper multiVideoTimerViewHelper, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.l0 = multiVideoTimerViewHelper;
    }
}
