package kotlin.jvm.internal;

import X.C1620030s9O;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS18S1001000_32 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1001000_32 aLambdaS18S1001000_32, Object obj) throws JSONException {
        int errorCode;
        ApiException apiException;
        Throwable th = (Throwable) obj;
        int i = aLambdaS18S1001000_32.i1;
        String str = aLambdaS18S1001000_32.s0;
        String message = th.getMessage();
        String str2 = "api error";
        if (message == null) {
            message = "api error";
        }
        C1620030s9O.LJIIIIZZ(i, str, message, th);
        int i2 = aLambdaS18S1001000_32.i1;
        String str3 = aLambdaS18S1001000_32.s0;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = 999;
        }
        String message2 = th.getMessage();
        if (message2 != null) {
            str2 = message2;
        }
        DynamicStrategyMonitor.LJ(i2, errorCode, str3, str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS18S1001000_32 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            X.0nE7 r11 = (X.C1430760nE7) r11
            T r6 = r11.data
            X.0s8w r6 = (X.C1619750s8w) r6
            R extends com.bytedance.android.live.base.model.Extra r0 = r11.extra
            X.09iO r0 = (X.C2488909iO) r0
            r8 = 0
            if (r0 == 0) goto Ldd
            java.lang.String r7 = r0.b
        Lf:
            if (r6 == 0) goto Lca
            int r0 = r6.LIZ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            if (r7 == 0) goto Lca
            r1 = 3
            r4 = 2
            r9 = 1
            if (r5 == 0) goto L30
            int r0 = r5.intValue()
            if (r0 == r9) goto L61
            int r0 = r5.intValue()
            if (r0 == r4) goto L61
            int r0 = r5.intValue()
            if (r0 == r1) goto L61
        L30:
            int r3 = r10.i1
            java.lang.String r2 = r10.s0
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "unknown update type "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C1620030s9O.LJIIIIZZ(r3, r2, r0, r8)
            int r3 = r10.i1
            java.lang.String r2 = r10.s0
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r0 = 998(0x3e6, float:1.398E-42)
            com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor.LJ(r3, r0, r2, r1)
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L61:
            int r5 = r10.i1
            java.lang.String r3 = r10.s0
            java.lang.String r8 = "version"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r8)
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.lang.String r1 = "action"
            java.lang.String r0 = "success"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "result_type"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r9] = r0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r8, r3)
            r2[r4] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r2)
            java.lang.String r0 = "DynamicStrategy_fetch"
            X.C1620030s9O.LJI(r0, r1)
            int r5 = r10.i1
            java.lang.String r4 = r10.s0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r8)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r2 = "requestScene"
            r3.put(r2, r5)
            java.lang.String r0 = "is_success"
            r3.put(r0, r9)
            com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor$Event r0 = com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor.Event.StrategyFetchAll
            X.0aaB r1 = com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor.LIZ(r0)
            r1.LIZIZ(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.LJIIIIZZ(r0, r2)
            r1.LJIIIIZZ(r4, r8)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
            r0.LIZ()
            com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyFetcher r1 = com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyFetcher.INSTANCE
            int r0 = r10.i1
            r1.updateStrategy(r0, r6, r7)
            goto L5e
        Lca:
            int r1 = r10.i1
            java.lang.String r0 = r10.s0
            java.lang.String r3 = "data or version is null"
            X.C1620030s9O.LJIIIIZZ(r1, r0, r3, r8)
            int r2 = r10.i1
            java.lang.String r1 = r10.s0
            r0 = 997(0x3e5, float:1.397E-42)
            com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor.LJ(r2, r0, r1, r3)
            goto L5e
        Ldd:
            r7 = r8
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS18S1001000_32.invoke$0(kotlin.jvm.internal.ALambdaS18S1001000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1001000_32(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
