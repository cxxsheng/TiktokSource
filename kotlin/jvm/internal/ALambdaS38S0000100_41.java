package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.sdk.core.task2.PreloadTaskHelp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS38S0000100_41 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0000100_41(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0000100_41 aLambdaS38S0000100_41, Object obj) {
        PreloadTaskHelp.LIZLLL(aLambdaS38S0000100_41.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0000100_41 aLambdaS38S0000100_41, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        IMLog2.LIZLLL(IMModuleTag.LAUNCH, "executePreloadWorkV2(): error", error);
        PreloadTaskHelp.LIZLLL(aLambdaS38S0000100_41.j0);
        return Unit.INSTANCE;
    }
}
