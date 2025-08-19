package kotlin.jvm.internal;

import X.C07GT;
import com.bytedance.android.livesdkapi.room.handler.enterroom.PreviewReportBuilder;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS45S0001000_32 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0001000_32(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0001000_32 aLambdaS45S0001000_32, Object obj) {
        Object second;
        PreviewReportBuilder sendLogger = (PreviewReportBuilder) obj;
        Intrinsics.checkNotNullParameter(sendLogger, "$this$sendLogger");
        C07GT c07gtLIZLLL = C07GT.LIZLLL();
        int i = aLambdaS45S0001000_32.i0;
        c07gtLIZLLL.getClass();
        int i2 = 0;
        Pair[] pairArr = {TuplesKt.to("icon_type", C07GT.LIZJ(i)), TuplesKt.to("event_page", "live_window_interact_area"), TuplesKt.to("component_type", Integer.valueOf(aLambdaS45S0001000_32.i0))};
        do {
            Pair pair = pairArr[i2];
            if (pair != null && (second = pair.getSecond()) != null) {
                sendLogger.put((String) pair.getFirst(), second);
            }
            i2++;
        } while (i2 < 3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0001000_32 aLambdaS45S0001000_32, Object obj) {
        Object second;
        PreviewReportBuilder sendLogger = (PreviewReportBuilder) obj;
        Intrinsics.checkNotNullParameter(sendLogger, "$this$sendLogger");
        C07GT c07gtLIZLLL = C07GT.LIZLLL();
        int i = aLambdaS45S0001000_32.i0;
        c07gtLIZLLL.getClass();
        int i2 = 0;
        Pair[] pairArr = {TuplesKt.to("icon_type", C07GT.LIZJ(i)), TuplesKt.to("event_page", "live_window_interact_area"), TuplesKt.to("component_type", Integer.valueOf(aLambdaS45S0001000_32.i0))};
        do {
            Pair pair = pairArr[i2];
            if (pair != null && (second = pair.getSecond()) != null) {
                sendLogger.put((String) pair.getFirst(), second);
            }
            i2++;
        } while (i2 < 3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0298  */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.bytedance.android.livesdk.gift.model.IGift] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.bytedance.android.livesdk.gift.model.IGift] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS45S0001000_32 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS45S0001000_32.invoke$2(kotlin.jvm.internal.ALambdaS45S0001000_32, java.lang.Object):java.lang.Object");
    }
}
