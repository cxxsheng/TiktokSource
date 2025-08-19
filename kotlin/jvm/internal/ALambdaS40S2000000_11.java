package kotlin.jvm.internal;

import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS40S2000000_11 extends Lambda implements Function0 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S2000000_11 aLambdaS40S2000000_11) {
        HostProcessBridge.LIZIZ().logEventV3(aLambdaS40S2000000_11.s0, aLambdaS40S2000000_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S2000000_11 aLambdaS40S2000000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS40S2000000_11.s1);
        sb.append(", ");
        sb.append(aLambdaS40S2000000_11.s0);
        return StringBuilderCache.release(sb);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS40S2000000_11(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S2000000_11.<init>(java.lang.String, java.lang.String, int):void");
    }
}
