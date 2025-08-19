package kotlin.jvm.internal;

import X.C780790UdG;
import X.C936250aMW;
import X.C947890afI;
import X.C947920afL;
import X.C948470agE;
import X.C948900agv;
import X.C948920agx;
import X.C949440ahn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.performance.HotRoomCollectLogService;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.LinearCrossGravity;
import com.relax.relaxframework.LinearOrientation;
import com.relax.relaxframework.ModifierValue_Overflow;
import com.relax.relaxframework.ModifierValue_TextOverflow;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxTextImpl;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class ALambdaS70S2100000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S2100000_22 aLambdaS70S2100000_22) {
        C936250aMW c936250aMW = ((HotRoomCollectLogService) aLambdaS70S2100000_22.l2).currentRoomInfo;
        if (c936250aMW != null) {
            if (Intrinsics.areEqual(c936250aMW.LJII(), aLambdaS70S2100000_22.s1)) {
                String str = aLambdaS70S2100000_22.s0;
                HotRoomCollectLogService hotRoomCollectLogService = (HotRoomCollectLogService) aLambdaS70S2100000_22.l2;
                c936250aMW.LJIIIZ(str);
                c936250aMW.LJIIJ(hotRoomCollectLogService.getTime());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S2100000_22 aLambdaS70S2100000_22) {
        C949440ahn c949440ahnInvoke = RelaxFrameworkKt.LJIJJLI.invoke();
        c949440ahnInvoke.LJIILLIIL(ElementAttribute.DeferSrcInvalidation, true);
        ElementAttribute elementAttribute = ElementAttribute.Src;
        String strLIZ = C780790UdG.LIZ((IImageModel) aLambdaS70S2100000_22.l2);
        if (strLIZ == null) {
            strLIZ = "";
        }
        c949440ahnInvoke.LJIILL(elementAttribute, strLIZ);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(120));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(120));
        c947920afL.LJIIIZ(RelaxFrameworkKt.LJJIII(6));
        c947920afL.LJIIJ(RelaxFrameworkKt.LJJIII(6));
        c949440ahnInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        rxTextImplInvoke.LJIILL(ElementAttribute.TextMaxline, "2");
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIIZI(RelaxFrameworkKt.LJJIII(8));
        c947920afL2.LJJIIJ(RelaxFrameworkKt.LJJIII(8));
        c947920afL2.LJJIIZ(RelaxFrameworkKt.LJJIII(8));
        c947920afL2.LJIJJLI(RelaxFrameworkKt.LJJIII(104));
        c947920afL2.LJJ(ModifierValue_Overflow.Hidden);
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(12));
        c947890afI.LIZIZ(new C948470agE(4279638051L));
        c947890afI.LJIIL(ModifierValue_TextOverflow.Ellipsis);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL2, c947890afI));
        rxTextImplInvoke.LJJ(aLambdaS70S2100000_22.s0);
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.End.getValue());
        C947920afL c947920afL3 = new C947920afL();
        c947920afL3.LJJIIZI(RelaxFrameworkKt.LJJIII(4));
        c947920afL3.LJJIIJ(RelaxFrameworkKt.LJJIII(8));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL3));
        c948900agvInvoke.LJIIIZ(new ALambdaS117S1000000_22(aLambdaS70S2100000_22.s1, 1));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949440ahnInvoke, rxTextImplInvoke, c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S2100000_22(HotRoomCollectLogService hotRoomCollectLogService, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = hotRoomCollectLogService;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S2100000_22(IImageModel iImageModel, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = iImageModel;
        this.s0 = str;
        this.s1 = str2;
    }
}
