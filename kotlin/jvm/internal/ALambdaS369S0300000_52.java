package kotlin.jvm.internal;

import X.C1I6V;
import X.C1I6W;
import X.C1I6Y;
import X.C1I6Z;
import com.ss.android.ugc.aweme.davinci.bottom.panel.SelectSegmentInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes49.dex */
public class ALambdaS369S0300000_52 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS369S0300000_52(C1I6W c1i6w, C1I6V c1i6v, SelectSegmentInfo selectSegmentInfo, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1i6w;
        this.l2 = c1i6v;
        this.l1 = selectSegmentInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS369S0300000_52(C1I6Z c1i6z, C1I6Y c1i6y, SelectSegmentInfo selectSegmentInfo, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1i6z;
        this.l2 = c1i6y;
        this.l1 = selectSegmentInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS369S0300000_52 aLambdaS369S0300000_52, Object obj, Object obj2, Object obj3) {
        String path = (String) obj;
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(path, "path");
        if (zBooleanValue) {
            ((C1I6W) aLambdaS369S0300000_52.l0).b.setImageBitmap(((C1I6V) aLambdaS369S0300000_52.l2).a.LIZ(((SelectSegmentInfo) aLambdaS369S0300000_52.l1).getDropTime(), path));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS369S0300000_52 aLambdaS369S0300000_52, Object obj, Object obj2, Object obj3) {
        String path = (String) obj;
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(path, "path");
        if (zBooleanValue) {
            ((C1I6Z) aLambdaS369S0300000_52.l0).b.setImageBitmap(((C1I6Y) aLambdaS369S0300000_52.l2).a.LIZ(((SelectSegmentInfo) aLambdaS369S0300000_52.l1).getDropTime(), path));
        }
        return Unit.INSTANCE;
    }
}
