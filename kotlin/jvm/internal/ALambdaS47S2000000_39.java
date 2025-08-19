package kotlin.jvm.internal;

import X.C1627510sLS;
import X.C183P;
import X.C19647211n9;
import X.C19650511ng;
import X.C19699211vX;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS47S2000000_39 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS47S2000000_39 aLambdaS47S2000000_39) {
        C19650511ng c19650511ng = RoomContext.g1;
        String str = aLambdaS47S2000000_39.s0;
        String str2 = aLambdaS47S2000000_39.s1;
        c19650511ng.getClass();
        return C19650511ng.LIZIZ(str, str2, "DEFAULT");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S2000000_39 aLambdaS47S2000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS47S2000000_39.s1);
        sb.append(", page find by DialogFragment: ");
        sb.append(aLambdaS47S2000000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S2000000_39 aLambdaS47S2000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS47S2000000_39.s1);
        sb.append(", page find by DialogFragment: ");
        sb.append(aLambdaS47S2000000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S2000000_39 aLambdaS47S2000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bcm chian String,Result:");
        sb.append(aLambdaS47S2000000_39.s0);
        sb.append(",path:");
        sb.append(aLambdaS47S2000000_39.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S2000000_39 aLambdaS47S2000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add prefetch page,pageBtm:");
        sb.append(aLambdaS47S2000000_39.s0);
        sb.append(",path:");
        sb.append(aLambdaS47S2000000_39.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS47S2000000_39 aLambdaS47S2000000_39) {
        C19647211n9 c19647211n9 = C19699211vX.P0;
        String str = aLambdaS47S2000000_39.s0;
        String str2 = aLambdaS47S2000000_39.s1;
        c19647211n9.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(str, str2));
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        return (C19699211vX) c1627510sLSLJFF;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS47S2000000_39(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS47S2000000_39.<init>(java.lang.String, java.lang.String, int):void");
    }
}
