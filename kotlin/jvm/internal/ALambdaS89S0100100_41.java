package kotlin.jvm.internal;

import X.C20332614aP;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS89S0100100_41 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S0100100_41 aLambdaS89S0100100_41) {
        return ((DBServiceImplV4) aLambdaS89S0100100_41.l0).LJJJIL().LIZIZ(aLambdaS89S0100100_41.j1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S0100100_41 aLambdaS89S0100100_41) {
        try {
            ((DBServiceImplV4) aLambdaS89S0100100_41.l0).LJLJLJ().LJFF(aLambdaS89S0100100_41.j1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.DBServiceImplV4$deleteExpireSyncLog$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C20332614aP.LIZIZ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS89S0100100_41.l0).b, Log.getStackTraceString(e)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0100100_41(DBServiceImplV4 dBServiceImplV4, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = dBServiceImplV4;
        this.j1 = j;
    }
}
