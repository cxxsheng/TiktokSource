package kotlin.jvm.internal;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS37S2000000_7 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS37S2000000_7.s1);
        sb.append(", page find by Fragment: ");
        sb.append(aLambdaS37S2000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        HashMap<String, ActionRateListener> map = ECProcessMonitor.LIZJ;
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str = aLambdaS37S2000000_7.s1;
        String str2 = aLambdaS37S2000000_7.s0;
        eCProcessMonitor.getClass();
        map.remove(ECProcessMonitor.LJFF(str, str2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("node name = ");
        sb.append(aLambdaS37S2000000_7.s0);
        sb.append(", yata key = ");
        sb.append(aLambdaS37S2000000_7.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS37S2000000_7.s0);
        sb.append("-onReceiveJsEvent type:");
        sb.append(aLambdaS37S2000000_7.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfJudgeFrequency, server_store: ");
        sb.append(aLambdaS37S2000000_7.s1);
        sb.append(", freq_limit_id: ");
        sb.append(aLambdaS37S2000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfJudgeFrequency, clearData: ");
        sb.append(aLambdaS37S2000000_7.s0);
        sb.append(aLambdaS37S2000000_7.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfJudgeFrequency, server_store: ");
        sb.append(aLambdaS37S2000000_7.s1);
        sb.append(", freq_limit_id: ");
        sb.append(aLambdaS37S2000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logForException ");
        sb.append(aLambdaS37S2000000_7.s1);
        sb.append(' ');
        sb.append(aLambdaS37S2000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleScrollPages  bodyWidget:");
        sb.append(aLambdaS37S2000000_7.s0);
        sb.append("  stickyWidget:");
        sb.append(aLambdaS37S2000000_7.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS37S2000000_7 aLambdaS37S2000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid pay params {offerId=");
        sb.append(aLambdaS37S2000000_7.s0);
        sb.append(", offerType=");
        sb.append(aLambdaS37S2000000_7.s1);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS37S2000000_7(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto Lf;
                case 5: goto L5;
                case 6: goto Lf;
                case 7: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS37S2000000_7.<init>(java.lang.String, java.lang.String, int):void");
    }
}
