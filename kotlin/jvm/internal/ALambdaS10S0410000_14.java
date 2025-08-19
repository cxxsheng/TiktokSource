package kotlin.jvm.internal;

import X.C0OUA;
import android.view.View;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS10S0410000_14 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS10S0410000_14 r6, java.lang.Object r7) {
        /*
            java.lang.Integer r7 = (java.lang.Integer) r7
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "BottomRightKMPCardManager"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in showExplainCard, ecom_disable_explain_card_anim decision is "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.ecLiveExplainAnimFromMsg()
            if (r0 == 0) goto L31
            boolean r0 = r6.z4
            if (r0 != 0) goto L31
            java.lang.Object r0 = r6.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
        L2e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            if (r7 == 0) goto L70
            int r1 = r7.intValue()
            r0 = 1
            if (r1 != r0) goto L51
            java.lang.Object r1 = r6.l2
            android.view.View r1 = (android.view.View) r1
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            r1.setScaleX(r0)
            r1.setScaleY(r0)
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            goto L2e
        L51:
            int r0 = r7.intValue()
            if (r0 != 0) goto L70
            java.lang.Object r5 = r6.l3
            X.0OUA r5 = (X.C0OUA) r5
            X.0OV6 r4 = r5.LIZLLL
            java.lang.Object r3 = r6.l2
            android.view.View r3 = (android.view.View) r3
            java.lang.Object r2 = r6.l0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.jvm.internal.ALambdaS845S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS845S0100000_14
            r0 = 195(0xc3, float:2.73E-43)
            r1.<init>(r5, r0)
            X.C1365450lWm.LIZJ(r3, r4, r2, r1)
            goto L2e
        L70:
            java.lang.Object r0 = r6.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S0410000_14.invoke$0(kotlin.jvm.internal.ALambdaS10S0410000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS10S0410000_14 r6, java.lang.Object r7) {
        /*
            java.lang.Integer r7 = (java.lang.Integer) r7
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "BottomRightCardManager"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in showExplainCard, ecom_disable_explain_card_anim decision is "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.ecLiveExplainAnimFromMsg()
            if (r0 == 0) goto L31
            boolean r0 = r6.z4
            if (r0 != 0) goto L31
            java.lang.Object r0 = r6.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
        L2e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            if (r7 == 0) goto L70
            int r1 = r7.intValue()
            r0 = 1
            if (r1 != r0) goto L51
            java.lang.Object r1 = r6.l2
            android.view.View r1 = (android.view.View) r1
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            r1.setScaleX(r0)
            r1.setScaleY(r0)
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            goto L2e
        L51:
            int r0 = r7.intValue()
            if (r0 != 0) goto L70
            java.lang.Object r5 = r6.l3
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController r5 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController) r5
            X.0OV6 r4 = r5.LJII
            java.lang.Object r3 = r6.l2
            android.view.View r3 = (android.view.View) r3
            java.lang.Object r2 = r6.l0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.jvm.internal.ALambdaS845S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS845S0100000_14
            r0 = 204(0xcc, float:2.86E-43)
            r1.<init>(r5, r0)
            X.C1365450lWm.LIZJ(r3, r4, r2, r1)
            goto L2e
        L70:
            java.lang.Object r0 = r6.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S0410000_14.invoke$1(kotlin.jvm.internal.ALambdaS10S0410000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS10S0410000_14 r4, java.lang.Object r5) {
        /*
            java.lang.Integer r5 = (java.lang.Integer) r5
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "RelatedCardWidgetController"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in showExplainCard, ecom_disable_explain_card_anim decision is "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.ecLiveExplainAnimFromMsg()
            if (r0 == 0) goto L31
            boolean r0 = r4.z4
            if (r0 != 0) goto L31
            java.lang.Object r0 = r4.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
        L2e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            if (r5 == 0) goto L71
            int r1 = r5.intValue()
            r0 = 1
            if (r1 != r0) goto L51
            java.lang.Object r1 = r4.l2
            android.view.View r1 = (android.view.View) r1
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            r1.setScaleX(r0)
            r1.setScaleY(r0)
            java.lang.Object r0 = r4.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            goto L2e
        L51:
            int r0 = r5.intValue()
            if (r0 != 0) goto L71
            java.lang.Object r0 = r4.l3
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController) r0
            X.0OV6 r3 = r0.LJI
            java.lang.Object r2 = r4.l2
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r1 = r4.l0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0 = 194(0xc2, float:2.72E-43)
            kotlin.jvm.internal.AFLambdaS311S0000000_14 r0 = kotlin.jvm.internal.AFLambdaS311S0000000_14.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS311S0000000_14 r0 = (kotlin.jvm.internal.AFLambdaS311S0000000_14) r0
            X.C1365450lWm.LIZJ(r2, r3, r1, r0)
            goto L2e
        L71:
            java.lang.Object r0 = r4.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S0410000_14.invoke$2(kotlin.jvm.internal.ALambdaS10S0410000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0410000_14(boolean z, boolean z2, Runnable runnable, View view, Function0<Unit> function0, ExplainCardWidgetController explainCardWidgetController) {
        super(1);
        this.$t = explainCardWidgetController;
        this.z4 = z;
        this.l1 = z2;
        this.l2 = runnable;
        this.l0 = view;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0410000_14(boolean z, boolean z2, Runnable runnable, View view, Function0<Unit> function0, RelatedCardWidgetController relatedCardWidgetController) {
        super(1);
        this.$t = relatedCardWidgetController;
        this.z4 = z;
        this.l1 = z2;
        this.l2 = runnable;
        this.l0 = view;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0410000_14(boolean z, boolean z2, Runnable runnable, View view, Function0<Unit> function0, C0OUA c0oua) {
        super(1);
        this.$t = c0oua;
        this.z4 = z;
        this.l1 = z2;
        this.l2 = runnable;
        this.l0 = view;
        this.l3 = function0;
    }
}
