package kotlin.jvm.internal;

import X.C2273411Drs;
import X.InterfaceC952820anF;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes46.dex */
public class ALambdaS648S0200000_49 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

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
    public ALambdaS648S0200000_49(InterfaceC952820anF interfaceC952820anF, String[] strArr, int i) {
        super(3);
        this.$t = i;
        this.l0 = interfaceC952820anF;
        this.l1 = strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS648S0200000_49 aLambdaS648S0200000_49, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        if (zBooleanValue) {
            InterfaceC952820anF interfaceC952820anF = (InterfaceC952820anF) aLambdaS648S0200000_49.l0;
            if (interfaceC952820anF != null) {
                ALogger.i("PermissionFragment", "requestPermissions use ezpermission; noNeedToRequest called");
                ((C2273411Drs) interfaceC952820anF).LIZ.LIZLLL(false);
            }
        } else {
            InterfaceC952820anF interfaceC952820anF2 = (InterfaceC952820anF) aLambdaS648S0200000_49.l0;
            if (interfaceC952820anF2 != null) {
                ((C2273411Drs) interfaceC952820anF2).LIZ((String[]) aLambdaS648S0200000_49.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS648S0200000_49 aLambdaS648S0200000_49, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        if (zBooleanValue) {
            InterfaceC952820anF interfaceC952820anF = (InterfaceC952820anF) aLambdaS648S0200000_49.l0;
            if (interfaceC952820anF != null) {
                String[] strArr = (String[]) aLambdaS648S0200000_49.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestPermissions use ezpermission; onPermissionGrant called,grantedList=");
                sb.append(Arrays.toString(strArr));
                ALogger.i("PermissionFragment", StringBuilderCache.release(sb));
                ((C2273411Drs) interfaceC952820anF).LIZ.LIZLLL(true);
            }
        } else {
            InterfaceC952820anF interfaceC952820anF2 = (InterfaceC952820anF) aLambdaS648S0200000_49.l0;
            if (interfaceC952820anF2 != null) {
                ((C2273411Drs) interfaceC952820anF2).LIZ((String[]) aLambdaS648S0200000_49.l1);
            }
        }
        return Unit.INSTANCE;
    }
}
