package kotlin.jvm.internal;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS0S2001200_30 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public long j4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2001200_30 aLambdaS0S2001200_30, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report success:roomId=");
        sb.append(aLambdaS0S2001200_30.j4);
        sb.append(",userId=");
        sb.append(aLambdaS0S2001200_30.s1);
        sb.append(",stream=");
        sb.append(aLambdaS0S2001200_30.s0);
        sb.append(",eventTime=");
        sb.append(aLambdaS0S2001200_30.j3);
        sb.append(",event_type=");
        sb.append(aLambdaS0S2001200_30.i2);
        ALogger.i("AudioAndVideoPrivacy", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2001200_30 aLambdaS0S2001200_30, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report failed:roomId=");
        sb.append(aLambdaS0S2001200_30.j4);
        sb.append(",userId=");
        sb.append(aLambdaS0S2001200_30.s1);
        sb.append(",stream=");
        sb.append(aLambdaS0S2001200_30.s0);
        sb.append(",eventTime=");
        sb.append(aLambdaS0S2001200_30.j3);
        sb.append(",event_type=");
        sb.append(aLambdaS0S2001200_30.i2);
        ALogger.i("AudioAndVideoPrivacy", StringBuilderCache.release(sb));
        ALogger.e("AudioAndVideoPrivacy", (Throwable) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2001200_30(long j, String str, String str2, long j2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j4 = j;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j2;
        this.i2 = i;
    }
}
