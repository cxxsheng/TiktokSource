package kotlin.jvm.internal;

import android.view.View;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS113S0110000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS113S0110000_49 aLambdaS113S0110000_49, Object obj) {
        List<View> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordIconsRotateAnimComponent) aLambdaS113S0110000_49.l0).x0(it, aLambdaS113S0110000_49.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S0110000_49 aLambdaS113S0110000_49, Object obj) {
        List<View> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordIconsRotateAnimComponent) aLambdaS113S0110000_49.l0).x0(it, aLambdaS113S0110000_49.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S0110000_49 aLambdaS113S0110000_49, Object obj) {
        List<View> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordIconsRotateAnimComponent) aLambdaS113S0110000_49.l0).x0(it, aLambdaS113S0110000_49.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS113S0110000_49 aLambdaS113S0110000_49, Object obj) {
        List<View> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordIconsRotateAnimComponent) aLambdaS113S0110000_49.l0).x0(it, aLambdaS113S0110000_49.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0110000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordIconsRotateAnimComponent;
        this.z1 = z;
    }
}
