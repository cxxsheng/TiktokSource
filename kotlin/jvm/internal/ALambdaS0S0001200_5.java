package kotlin.jvm.internal;

import X.C0PQD;
import X.C0PRG;
import X.C12M5;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS0S0001200_5 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0001200_5 aLambdaS0S0001200_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiUpdateSingerState, System.currentTimeMillis() - aLambdaS0S0001200_5.j2, c12m5.logId, new JSONObject());
        C0PQD.LJIJ(aLambdaS0S0001200_5.i0, aLambdaS0S0001200_5.j1, c12m5.logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0001200_5 aLambdaS0S0001200_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiUpdateSingerState, System.currentTimeMillis() - aLambdaS0S0001200_5.j2, th, new JSONObject());
        long j = aLambdaS0S0001200_5.j1;
        Intrinsics.checkNotNull(th);
        C0PQD.LJIIZILJ(aLambdaS0S0001200_5.i0, j, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0001200_5 aLambdaS0S0001200_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiUpdateSingerState, System.currentTimeMillis() - aLambdaS0S0001200_5.j2, c12m5.logId, new JSONObject());
        C0PQD.LJIJ(aLambdaS0S0001200_5.i0, aLambdaS0S0001200_5.j1, c12m5.logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0001200_5 aLambdaS0S0001200_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiUpdateSingerState, System.currentTimeMillis() - aLambdaS0S0001200_5.j2, th, new JSONObject());
        long j = aLambdaS0S0001200_5.j1;
        Intrinsics.checkNotNull(th);
        C0PQD.LJIIZILJ(aLambdaS0S0001200_5.i0, j, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0001200_5(long j, long j2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.j1 = j2;
        this.i0 = i;
    }
}
