package kotlin.jvm.internal;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public class ALambdaS32S2300000_16 extends Lambda implements Function3 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S2300000_16 aLambdaS32S2300000_16, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List grantedList = (List) obj2;
        List deniedList = (List) obj3;
        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        SystemPermissionUtils.LIZ((FragmentActivity) aLambdaS32S2300000_16.l2, aLambdaS32S2300000_16.s1, aLambdaS32S2300000_16.s0, zBooleanValue, (Function0) aLambdaS32S2300000_16.l4, (Function0) aLambdaS32S2300000_16.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S2300000_16 aLambdaS32S2300000_16, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List grantedList = (List) obj2;
        List deniedList = (List) obj3;
        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        SystemPermissionUtils.LIZ((FragmentActivity) aLambdaS32S2300000_16.l2, aLambdaS32S2300000_16.s1, aLambdaS32S2300000_16.s0, zBooleanValue, (Function0) aLambdaS32S2300000_16.l4, (Function0) aLambdaS32S2300000_16.l3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S2300000_16(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, String str, String str2, Function0<Unit> function0, Function0<Unit> function02) {
        super(3);
        this.$t = function02;
        this.l2 = fragmentActivity;
        this.s1 = fragmentActivity2;
        this.s0 = str;
        this.l4 = str2;
        this.l3 = function0;
    }
}
