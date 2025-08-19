package kotlin.jvm.internal;

import X.C1822620xQ9;
import X.InterfaceC1819490xL6;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes31.dex */
public class ALambdaS0S1401100_36 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1401100_36 aLambdaS0S1401100_36) {
        C1822620xQ9.LJ(new ALambdaS0S1401100_36(aLambdaS0S1401100_36.j6, (Ref.BooleanRef) aLambdaS0S1401100_36.l1, aLambdaS0S1401100_36.s0, aLambdaS0S1401100_36.i5, (Function1) aLambdaS0S1401100_36.l3, (Bundle) aLambdaS0S1401100_36.l2, (Lazy) aLambdaS0S1401100_36.l4, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1401100_36 aLambdaS0S1401100_36) {
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
        XrHostUtils.LIZ(XrLiveHelper.LIZJ(), new ALambdaS0S1401100_36(aLambdaS0S1401100_36.j6, (Ref.BooleanRef) aLambdaS0S1401100_36.l1, aLambdaS0S1401100_36.s0, aLambdaS0S1401100_36.i5, (Function1) aLambdaS0S1401100_36.l3, (Bundle) aLambdaS0S1401100_36.l2, (Lazy) aLambdaS0S1401100_36.l4, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1401100_36 aLambdaS0S1401100_36) throws JSONException {
        XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
        Lazy lazy = XrLiveHelper.LJFF;
        QmiHandler.removeCallbacks2((Handler) lazy.getValue(), (Runnable) XrLiveHelper.LJI.getValue());
        QmiHandler.removeCallbacks2((Handler) lazy.getValue(), (Runnable) ((Lazy) aLambdaS0S1401100_36.l4).getValue());
        XrLiveHelper.LIZIZ = XrLiveHelper.ExitWatchLiveStats.IDLE;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS0S1401100_36.j6;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitWatchLiveForVoip, async exit, onSuccess, exitLiveTimeout=");
        sb.append(((Ref.BooleanRef) aLambdaS0S1401100_36.l1).element);
        sb.append(", consume=");
        sb.append(jElapsedRealtime);
        xrRtcLogger.LJI("XrLiveHelper", StringBuilderCache.release(sb));
        XrLiveHelper.LIZLLL(aLambdaS0S1401100_36.i5, jElapsedRealtime, aLambdaS0S1401100_36.s0, true);
        if (!((Ref.BooleanRef) aLambdaS0S1401100_36.l1).element) {
            ((Function1) aLambdaS0S1401100_36.l3).invoke((Bundle) aLambdaS0S1401100_36.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS0S1401100_36) (LINE:134414339) kotlin.jvm.internal.ALambdaS0S1401100_36.j6 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1401100_36) (LINE:134414341) kotlin.jvm.internal.ALambdaS0S1401100_36.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS0S1401100_36, kotlin.jvm.internal.Lambda] */
    public ALambdaS0S1401100_36(long j, long j2, Ref.BooleanRef booleanRef, String str, int i, Function1<? super Bundle, Unit> function1, Bundle bundle, Lazy<? extends Runnable> lazy) {
        long j3;
        Object obj;
        lambda.$t = lazy;
        lambda.j6 = j3;
        lambda.l1 = obj;
        lambda.s0 = booleanRef;
        lambda.i5 = str;
        lambda.l3 = i;
        lambda.l2 = function1;
        lambda.l4 = bundle;
        ?? lambda = new Lambda(0);
    }
}
