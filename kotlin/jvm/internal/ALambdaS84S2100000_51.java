package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS84S2100000_51 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S2100000_51 aLambdaS84S2100000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS84S2100000_51.s1, aLambdaS84S2100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S2100000_51 aLambdaS84S2100000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            String str = aLambdaS84S2100000_51.s1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS84S2100000_51.s0);
            sb.append(" \n ");
            sb.append(StackTraceUtils.getStackTraceString((Throwable) aLambdaS84S2100000_51.l2));
            value.e(str, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S2100000_51(String str, String str2, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = th;
    }
}
