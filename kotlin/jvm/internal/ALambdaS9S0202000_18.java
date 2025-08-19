package kotlin.jvm.internal;

import X.C762120ToF;
import X.C762140ToH;
import X.C762150ToI;
import X.InterfaceC741680SwN;
import X.InterfaceC760890TmG;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS9S0202000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0202000_18 aLambdaS9S0202000_18, Object obj) {
        C762140ToH setState = (C762140ToH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Bitmap bitmap = (Bitmap) aLambdaS9S0202000_18.l0;
        int i = aLambdaS9S0202000_18.i3;
        int i2 = aLambdaS9S0202000_18.i2;
        return C762140ToH.LIZ(setState, false, false, false, new C762150ToI(bitmap, i2 / ((C762120ToF) aLambdaS9S0202000_18.l1).LIZIZ, i, i2), null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0202000_18 aLambdaS9S0202000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        InterfaceC741680SwN interfaceC741680SwN = ((InfiniNoteThumbnailComponent) aLambdaS9S0202000_18.l1).vd0().LJJIJLIJ().get(aLambdaS9S0202000_18.i2);
        updatePackList.LIZJ(interfaceC741680SwN);
        updatePackList.LJ(aLambdaS9S0202000_18.i3, interfaceC741680SwN);
        return (InterfaceC741680SwN) aLambdaS9S0202000_18.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0202000_18 aLambdaS9S0202000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        InterfaceC741680SwN interfaceC741680SwN = ((InfiniThumbsComponent) aLambdaS9S0202000_18.l1).vd0().LJJIJLIJ().get(aLambdaS9S0202000_18.i2);
        updatePackList.LIZJ(interfaceC741680SwN);
        updatePackList.LJ(aLambdaS9S0202000_18.i3, interfaceC741680SwN);
        return (InterfaceC741680SwN) aLambdaS9S0202000_18.l0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0202000_18(InfiniNoteThumbnailComponent infiniNoteThumbnailComponent, int i, int i2, InterfaceC741680SwN interfaceC741680SwN, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = infiniNoteThumbnailComponent;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0202000_18(InfiniThumbsComponent infiniThumbsComponent, int i, int i2, InterfaceC741680SwN interfaceC741680SwN, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = infiniThumbsComponent;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0202000_18(Bitmap bitmap, int i, int i2, C762120ToF c762120ToF, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = bitmap;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = c762120ToF;
    }
}
