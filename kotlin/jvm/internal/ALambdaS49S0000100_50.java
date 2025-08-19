package kotlin.jvm.internal;

import com.bytedance.bmf_mods_lite.helper.JniDownloadHelperWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes47.dex */
public class ALambdaS49S0000100_50 extends Lambda implements Function2 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0000100_50(long j, int i) {
        super(2);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0000100_50 aLambdaS49S0000100_50, Object obj, Object obj2) {
        JniDownloadHelperWrapper.INSTANCE.nCallbackResult(aLambdaS49S0000100_50.j0, ((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0000100_50 aLambdaS49S0000100_50, Object obj, Object obj2) {
        JniDownloadHelperWrapper.INSTANCE.nCallbackResult(aLambdaS49S0000100_50.j0, ((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }
}
