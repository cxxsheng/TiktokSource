package kotlin.jvm.internal;

import X.C1621630sBy;
import X.C2381771I5k;
import X.C941030aUE;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes49.dex */
public class ALambdaS0S0000300_52 extends Lambda implements Function1 {
    public final int $t;
    public long j0;
    public long j1;
    public long j2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0000300_52 aLambdaS0S0000300_52, Object obj) throws JSONException {
        long j = aLambdaS0S0000300_52.j1;
        long j2 = aLambdaS0S0000300_52.j0;
        LinkMonitorData linkMonitorData = LinkMonitorData.ChannelApiLinkApplyCancel;
        long j3 = aLambdaS0S0000300_52.j2;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LIZLLL(j, j2, "when_release", linkMonitorData, j3, logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0000300_52 aLambdaS0S0000300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2381771I5k.LIZJ(aLambdaS0S0000300_52.j1, aLambdaS0S0000300_52.j0, "when_release", LinkMonitorData.ChannelApiLinkApplyCancel, aLambdaS0S0000300_52.j2, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0000300_52 aLambdaS0S0000300_52, Object obj) throws JSONException {
        long j = aLambdaS0S0000300_52.j1;
        long j2 = aLambdaS0S0000300_52.j0;
        long j3 = aLambdaS0S0000300_52.j2;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LIZIZ(j, j2, j3, "when_release", logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0000300_52 aLambdaS0S0000300_52, Object obj) throws JSONException {
        C2381771I5k.LIZ(aLambdaS0S0000300_52.j1, aLambdaS0S0000300_52.j0, "when_release", aLambdaS0S0000300_52.j2, (Throwable) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0000300_52(long j, long j2, long j3, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j0 = j2;
        this.j2 = j3;
    }
}
