package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS1S1020000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1020000_12 aLambdaS1S1020000_12, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BizStickTopCommonAbility_setPinStatus, update error", MapsKt__MapsKt.mapOf(TuplesKt.to("cellTag", aLambdaS1S1020000_12.s0), TuplesKt.to("isPin", Boolean.valueOf(aLambdaS1S1020000_12.z2)), TuplesKt.to("byUser", Boolean.valueOf(aLambdaS1S1020000_12.z1))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1020000_12 aLambdaS1S1020000_12, Object obj) {
        boolean z;
        Integer numValueOf;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BizStickTopCommonAbility_setPinStatus, update success", MapsKt__MapsKt.mapOf(TuplesKt.to("cellTag", aLambdaS1S1020000_12.s0), TuplesKt.to("isPin", Boolean.valueOf(aLambdaS1S1020000_12.z2)), TuplesKt.to("byUser", Boolean.valueOf(aLambdaS1S1020000_12.z1))));
            boolean z2 = BizStickTopCommonAbility.a;
            BizStickTopCommonAbility.LJ(aLambdaS1S1020000_12.s0, aLambdaS1S1020000_12.z2);
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("cellTag", aLambdaS1S1020000_12.s0);
            pairArr[1] = TuplesKt.to("isPin", Boolean.valueOf(aLambdaS1S1020000_12.z2));
            pairArr[2] = TuplesKt.to("byUser", Boolean.valueOf(aLambdaS1S1020000_12.z1));
            if (baseResponse != null) {
                numValueOf = Integer.valueOf(baseResponse.status_code);
            } else {
                numValueOf = null;
            }
            pairArr[3] = TuplesKt.to("statusCode", numValueOf);
            IMLog2.LJIIJ(iMModuleTag, "BizStickTopCommonAbility_setPinStatus, update status error", MapsKt__MapsKt.mapOf(pairArr));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1020000_12(String str, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.z1 = z2;
    }
}
