package kotlin.jvm.internal;

import X.C0P2M;
import X.C0P2N;
import X.C0P35;
import X.C0P9S;
import com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS10S1101100_15 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1101100_15 aLambdaS10S1101100_15) {
        C0P2N c0p2n;
        C0P35 c0p35LIZJ = ((InteractLogStatics) aLambdaS10S1101100_15.l1).LIZ.LIZJ();
        String str = null;
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null) {
            JsonObject jsonObjectLJIIIZ = ((InteractLogStatics) aLambdaS10S1101100_15.l1).LJIIIZ(Long.valueOf(aLambdaS10S1101100_15.j3), "rtc_occur_error");
            if (jsonObjectLJIIIZ != null) {
                jsonObjectLJIIIZ.addProperty("error_code", Integer.valueOf(aLambdaS10S1101100_15.i2));
                jsonObjectLJIIIZ.addProperty("message", aLambdaS10S1101100_15.s0);
                C0P2M c0p2m = c0p2n.LIZJ;
                if (c0p2m != null) {
                    str = c0p2m.LIZLLL;
                }
                jsonObjectLJIIIZ.addProperty("rtc_token", str);
                ((InteractLogStatics) aLambdaS10S1101100_15.l1).LJIIJJI(jsonObjectLJIIIZ);
            }
        } else {
            C0P9S.LIZIZ("InteractLogStatics", "cannot get LiveRTCExtInfo");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS10S1101100_15 r12) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S1101100_15.invoke$1(kotlin.jvm.internal.ALambdaS10S1101100_15):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1101100_15(InteractLogStatics interactLogStatics, long j, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = interactLogStatics;
        this.j3 = j;
        this.i2 = i;
        this.s0 = str;
    }
}
