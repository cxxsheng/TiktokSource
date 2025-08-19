package kotlin.jvm.internal;

import X.C0D9Z;
import X.C0DPJ;
import X.C0DPK;
import X.C330880CrL;
import com.bytedance.android.ec.model.ButtonType;
import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.SingleClickParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS139S0201000_7 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S0201000_7 aLambdaS139S0201000_7, Object obj, Object obj2) {
        C330880CrL view = (C330880CrL) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        float fAbs = Math.abs(((view.getWidth() / 2) + view.getX()) - aLambdaS139S0201000_7.i2);
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS139S0201000_7.l0;
        if (fAbs < intRef.element) {
            intRef.element = (int) fAbs;
            ((Ref.IntRef) aLambdaS139S0201000_7.l1).element = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S0201000_7 aLambdaS139S0201000_7, Object obj, Object obj2) {
        String str = (String) obj2;
        ((C0DPK) aLambdaS139S0201000_7.l1).a.LJIIIIZZ(null, (String) obj);
        SingleClickParam singleClickParam = (SingleClickParam) CollectionsKt___CollectionsKt.getOrNull(((ClickButtonParam) aLambdaS139S0201000_7.l0).getSingleClickParams(), aLambdaS139S0201000_7.i2);
        if (singleClickParam == null) {
            singleClickParam = new SingleClickParam(true, false, false, 0L, null, null, ButtonType.NORMAL, null, false, null);
        }
        SingleClickParam singleClickParamCopy = singleClickParam.copy(singleClickParam.setGrey, singleClickParam.needCheckSku, singleClickParam.applyCoupon, singleClickParam.applyCouponPrice, singleClickParam.links, str, singleClickParam.buttonType, singleClickParam.orderStatus, singleClickParam.isInSecKillActivity, singleClickParam.buttonTipsStruct);
        List<SingleClickParam> singleClickParams = ((ClickButtonParam) aLambdaS139S0201000_7.l0).getSingleClickParams();
        int i = aLambdaS139S0201000_7.i2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(singleClickParams, 10));
        int i2 = 0;
        for (Object obj3 : singleClickParams) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i == i2) {
                obj3 = singleClickParamCopy;
            }
            arrayList.add(obj3);
            i2 = i3;
        }
        ClickButtonParam clickButtonParam = (ClickButtonParam) aLambdaS139S0201000_7.l0;
        ClickButtonParam clickButtonParamCopy = clickButtonParam.copy(clickButtonParam.productId, clickButtonParam.promotionId, clickButtonParam.promotionSource, clickButtonParam.authorId, clickButtonParam.secAuthorId, clickButtonParam.groupId, clickButtonParam.shopId, clickButtonParam.itemId, clickButtonParam.metaParams, clickButtonParam.roomId, clickButtonParam.back2AnchorV3Page, clickButtonParam.schema, clickButtonParam.enterFrom, clickButtonParam.marketingChannel, clickButtonParam.logExtra, clickButtonParam.trackAdditions, clickButtonParam.entranceInfo, clickButtonParam.discountLabels, arrayList);
        C0DPK c0dpk = (C0DPK) aLambdaS139S0201000_7.l1;
        C0DPJ c0dpj = c0dpk.a;
        C0D9Z c0d9z = c0dpk.b;
        int i4 = aLambdaS139S0201000_7.i2;
        c0d9z.getClass();
        c0dpj.LJ(C0D9Z.LIZ(clickButtonParamCopy, i4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0201000_7(C0DPK c0dpk, ClickButtonParam clickButtonParam, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = c0dpk;
        this.l0 = clickButtonParam;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0201000_7(int i, Ref.IntRef intRef, Ref.IntRef intRef2, int i2) {
        super(2);
        this.$t = i2;
        this.i2 = i;
        this.l0 = intRef;
        this.l1 = intRef2;
    }
}
