package kotlin.jvm.internal;

import X.C0OV6;
import X.C2344691GjY;
import X.C2345431Gkk;
import X.C2346411GmK;
import X.InterfaceC1702306eo;
import android.view.View;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ALambdaS20S0410000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0410000_51 aLambdaS20S0410000_51, Object obj) {
        C2346411GmK c2346411GmKLJIILLIIL;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        Throwable th = (Throwable) obj;
        if (!((Ref.BooleanRef) aLambdaS20S0410000_51.l1).element) {
            if (aLambdaS20S0410000_51.z4) {
                LivePromotionListPagingDataSource livePromotionListPagingDataSource = (LivePromotionListPagingDataSource) aLambdaS20S0410000_51.l3;
                livePromotionListPagingDataSource.LJIILLIIL = new ALambdaS324S0300000_51(livePromotionListPagingDataSource, (LivePromotionListPagingDataSource) aLambdaS20S0410000_51.l2, (PositionalDataSource.LoadRangeParams) aLambdaS20S0410000_51.l0, (PositionalDataSource.LoadRangeCallback<C2344691GjY>) 14);
            } else {
                LivePromotionListPagingDataSource livePromotionListPagingDataSource2 = (LivePromotionListPagingDataSource) aLambdaS20S0410000_51.l3;
                livePromotionListPagingDataSource2.LJIILL = new ALambdaS324S0300000_51(livePromotionListPagingDataSource2, (LivePromotionListPagingDataSource) aLambdaS20S0410000_51.l2, (PositionalDataSource.LoadRangeParams) aLambdaS20S0410000_51.l0, (PositionalDataSource.LoadRangeCallback<C2344691GjY>) 15);
            }
        }
        LivePromotionListPagingDataSource livePromotionListPagingDataSource3 = (LivePromotionListPagingDataSource) aLambdaS20S0410000_51.l3;
        livePromotionListPagingDataSource3.LJJ(livePromotionListPagingDataSource3.LJIIJJI, livePromotionListPagingDataSource3.LJIIL, livePromotionListPagingDataSource3.LJIILIIL, aLambdaS20S0410000_51.z4, false, false);
        C2345431Gkk c2345431Gkk = ((LivePromotionListPagingDataSource) aLambdaS20S0410000_51.l3).LIZJ;
        if (c2345431Gkk.LJI && (c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(c2345431Gkk.LIZJ, c2345431Gkk.LJ).LJIILLIIL()) != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
            ECLivePerformanceMonitor.LJIL(value, false, "100", null, 12);
        }
        ECLogService.INSTANCE.tag("live_promotion_list_paging_data_source").e("error occur when loading range", th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS20S0410000_51 r11, java.lang.Object r12) {
        /*
            java.lang.Number r12 = (java.lang.Number) r12
            int r8 = r12.intValue()
            java.lang.Object r1 = r11.l3
            android.view.View r1 = (android.view.View) r1
            r0 = 0
            r1.setAlpha(r0)
            X.1GFI r5 = new X.1GFI
            java.lang.Object r6 = r11.l3
            android.view.View r6 = (android.view.View) r6
            java.lang.Object r7 = r11.l0
            X.0OV6 r7 = (X.C0OV6) r7
            java.lang.Object r9 = r11.l1
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r10 = r11.l2
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r5.<init>(r6, r7, r8, r9, r10)
            boolean r0 = r11.z4
            if (r0 == 0) goto L2d
            r5.onAnimEnd()
        L2a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            boolean r0 = r7.LJIL()
            if (r0 == 0) goto L91
            java.lang.Object r1 = r11.l0
            X.0OV6 r1 = (X.C0OV6) r1
        L37:
            X.1GmK r0 = r1.LJIILLIIL()
            if (r0 == 0) goto Lc6
            X.06eo r0 = r0.nl1()
            if (r0 == 0) goto Lc6
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController r4 = (com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController) r4
            if (r4 == 0) goto Lc6
            java.lang.Object r1 = r11.l3
            android.view.View r1 = (android.view.View) r1
            java.lang.String r0 = "cardView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1Gnk r0 = r4.LJFF
            if (r0 == 0) goto L8d
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L8d
            boolean r0 = r4.LIZJ
            if (r0 != 0) goto L8d
            boolean r0 = r4.LIZ(r1)
            if (r0 == 0) goto L8d
            X.1Gnk r0 = r4.LJFF
            if (r0 == 0) goto L8d
            boolean r1 = r4.LIZ
            int r0 = r4.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.1GmK r0 = X.C2346551GmY.LIZ(r0, r1)
            r3 = 1
            if (r0 == 0) goto L97
            X.04Zt r0 = r0.wl1()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r3) goto L97
        L8d:
            r5.onAnimEnd()
            goto L2a
        L91:
            r0 = 0
            X.0OV6 r1 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r0, r0)
            goto L37
        L97:
            X.1Gnk r2 = r4.LJFF
            if (r2 == 0) goto La6
            X.15FM r1 = com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController.LJI(r3)
            X.15FM r0 = r4.LJ(r3)
            r2.LIZIZ(r3, r1, r0)
        La6:
            X.1GFL r0 = r4.LJ
            if (r0 == 0) goto Lb9
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r0.getENABLE_KMP_POP_CARD()
            if (r0 == 0) goto Lb9
            X.1GFL r0 = r4.LJ
            if (r0 == 0) goto Lb9
            r0.onCanceled()
        Lb9:
            r4.LJ = r5
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZIZ
            X.1GFN r2 = r4.LJII
            r0 = 1000(0x3e8, double:4.94E-321)
            r3.postDelayed(r2, r0)
            goto L2a
        Lc6:
            boolean r2 = r1.LJIL()
            java.lang.Object r1 = r11.l3
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = r11.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            X.C1365450lWm.LIZLLL(r1, r2, r0)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS20S0410000_51.invoke$1(kotlin.jvm.internal.ALambdaS20S0410000_51, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0410000_51(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, boolean z, LivePromotionListPagingDataSource livePromotionListPagingDataSource, PositionalDataSource.LoadRangeParams loadRangeParams, PositionalDataSource.LoadRangeCallback<C2344691GjY> loadRangeCallback) {
        super(1);
        this.$t = loadRangeCallback;
        this.l1 = booleanRef;
        this.z4 = booleanRef2;
        this.l3 = z;
        this.l2 = livePromotionListPagingDataSource;
        this.l0 = loadRangeParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0410000_51(View view, View view2, boolean z, C0OV6 c0ov6, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l3 = view;
        this.z4 = view2;
        this.l0 = z;
        this.l1 = c0ov6;
        this.l2 = function0;
    }
}
