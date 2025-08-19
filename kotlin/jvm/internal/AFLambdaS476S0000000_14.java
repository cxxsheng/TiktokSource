package kotlin.jvm.internal;

import X.C0OY9;
import X.InterfaceC624370OUe;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes7.dex */
public class AFLambdaS476S0000000_14 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(5);
    public final int $t;

    public static AFLambdaS476S0000000_14 get$arr$(int i) {
        AFLambdaS476S0000000_14 aFLambdaS476S0000000_14 = (AFLambdaS476S0000000_14) arr$.get(i);
        if (aFLambdaS476S0000000_14 != null) {
            return aFLambdaS476S0000000_14;
        }
        arr$.compareAndSet(i, null, new AFLambdaS476S0000000_14(i));
        return (AFLambdaS476S0000000_14) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS476S0000000_14(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS476S0000000_14 aFLambdaS476S0000000_14, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS476S0000000_14 aFLambdaS476S0000000_14, Object obj, Object obj2, Object obj3) {
        String btmParam = (String) obj;
        String schemaParam = (String) obj2;
        String actionType = (String) obj3;
        Intrinsics.checkNotNullParameter(btmParam, "btmParam");
        Intrinsics.checkNotNullParameter(schemaParam, "schemaParam");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        AFLambdaS311S0000000_14.get$arr$(99);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS476S0000000_14 aFLambdaS476S0000000_14, Object obj, Object obj2, Object obj3) {
        InterfaceC624370OUe roomInfo = (InterfaceC624370OUe) obj;
        String str = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        return C0OY9.LJIIJ(roomInfo.roomId(), roomInfo.LIZ(), roomInfo.broadcastId(), roomInfo.broadcastSecId(), roomInfo.LIZJ(EcomEntranceForm.LivePopupRelated.INSTANCE.getValue()), str, roomInfo.getGroupId(), zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS476S0000000_14 aFLambdaS476S0000000_14, Object obj, Object obj2, Object obj3) {
        InterfaceC624370OUe roomInfo = (InterfaceC624370OUe) obj;
        String str = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        if (str == null) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        Observable observableLJIIJ = C0OY9.LJIIJ(roomInfo.roomId(), roomInfo.LIZ(), roomInfo.broadcastId(), roomInfo.broadcastSecId(), roomInfo.LIZJ(EcomEntranceForm.LivePopupRelated.INSTANCE.getValue()), str, roomInfo.getGroupId(), zBooleanValue);
        Intrinsics.checkNotNullExpressionValue(observableLJIIJ, "getRelatedPopPromotion(...)");
        return observableLJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.AFLambdaS476S0000000_14 r5, java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            X.0Ns6 r6 = (X.InterfaceC611630Ns6) r6
            com.bytedance.android.ec.model.response.RitTagUI$RitTagUIItem r7 = (com.bytedance.android.ec.model.response.RitTagUI.RitTagUIItem) r7
            com.bytedance.android.ec.model.response.RitTagUI r8 = (com.bytedance.android.ec.model.response.RitTagUI) r8
            java.lang.String r0 = "uiElement"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "uiItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "ritTagUI"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.view.View r6 = r6.view()
            boolean r0 = r6 instanceof com.bytedance.android.shopping.widget.rittag.viewimpl.RitTagSplitView
            r1 = 0
            if (r0 == 0) goto L7b
            if (r6 == 0) goto L7b
            com.bytedance.android.ec.model.response.RitTagUI$RitTagUIItem$SplitItem r0 = r7.getSplit()
            if (r0 == 0) goto L2a
            com.bytedance.android.ec.model.response.RitTagUI$RitTagUIItem$SplitItem$SplitStyle r1 = r0.getSplitStyle()
        L2a:
            com.bytedance.android.ec.model.response.RitTagUI$RitTagUIItem$SplitItem$SplitStyle r0 = com.bytedance.android.ec.model.response.RitTagUI.RitTagUIItem.SplitItem.SplitStyle.DOT
            if (r1 != r0) goto L84
            r0 = 1073741824(0x40000000, float:2.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            int r1 = X.C357850Dtk.LIZIZ(r0)
        L38:
            int r7 = X.C357850Dtk.LIZ()
            android.view.ViewGroup$MarginLayoutParams r5 = new android.view.ViewGroup$MarginLayoutParams
            r0 = -1
            r5.<init>(r1, r0)
            com.bytedance.android.ec.model.response.RitTagUI$RitTagUIBackground r4 = r8.getBackground()
            r3 = 0
            if (r4 == 0) goto L75
            com.bytedance.android.ec.core.utils.ECColorUtils r1 = com.bytedance.android.ec.core.utils.ECColorUtils.INSTANCE
            java.lang.String r0 = r4.getBgColor()
            r1.getClass()
            int r1 = com.bytedance.android.ec.core.utils.ECColorUtils.LIZ(r0, r3)
            java.lang.String r0 = r4.getBgColor()
            if (r0 == 0) goto L82
            int r0 = r1 >> 24
            if (r0 == 0) goto L82
            r2 = 0
        L61:
            java.lang.String r0 = r4.getBorderColor()
            int r1 = com.bytedance.android.ec.core.utils.ECColorUtils.LIZ(r0, r3)
            java.lang.String r0 = r4.getBorderColor()
            if (r0 == 0) goto L73
            int r0 = r1 >> 24
            if (r0 != 0) goto L7e
        L73:
            if (r2 == 0) goto L7e
        L75:
            r6.setPadding(r3, r3, r3, r3)
        L78:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r5)
        L7b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7e:
            r6.setPadding(r3, r7, r3, r7)
            goto L78
        L82:
            r2 = 1
            goto L61
        L84:
            int r1 = X.C357850Dtk.LIZ()
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS476S0000000_14.invoke$4(kotlin.jvm.internal.AFLambdaS476S0000000_14, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
