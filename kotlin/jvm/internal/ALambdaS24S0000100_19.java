package kotlin.jvm.internal;

import X.C0V6N;
import X.C21379918ew;
import X.C784920Ujv;
import X.C786830Un0;
import X.C789570UrQ;
import X.C791080Utr;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS24S0000100_19 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        String.valueOf((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        String.valueOf((Throwable) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0000100_19(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        boolean z;
        C789570UrQ it = (C789570UrQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ <= aLambdaS24S0000100_19.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        boolean z;
        C791080Utr it = (C791080Utr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ() < aLambdaS24S0000100_19.j0 - 7) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        boolean z;
        C786830Un0 it = (C786830Un0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ < aLambdaS24S0000100_19.j0 - 259200000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh cost ");
        sb.append(System.currentTimeMillis() - aLambdaS24S0000100_19.j0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh cost ");
        sb.append(System.currentTimeMillis() - aLambdaS24S0000100_19.j0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        C0V6N it = (C0V6N) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0V6N.LIZ(it, NullableExtensionsKt.LIZIZ(Long.valueOf((long) Math.ceil(aLambdaS24S0000100_19.j0 / 1000))), false, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS24S0000100_19 aLambdaS24S0000100_19, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS24S0000100_19.j0;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C21379918ew.LIZLLL(-1, "push", message, jCurrentTimeMillis, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error msg is ");
        sb.append(th.getMessage());
        ALog.i("AssistantPushTask", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS24S0000100_19 r4, java.lang.Object r5) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 == 0) goto L36
            r0 = r5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r0.statis
            if (r0 == 0) goto L36
            long r1 = r0.currentEpisode
        L1a:
            com.ss.android.ugc.aweme.listen.v2.adpter.CoverPlaceHolder r0 = com.ss.android.ugc.aweme.listen.v2.adpter.CoverPlaceHolder.FIRST
            if (r5 == r0) goto L34
            long r3 = r4.j0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto L34
            com.ss.android.ugc.aweme.listen.v2.adpter.CoverPlaceHolder r0 = com.ss.android.ugc.aweme.listen.v2.adpter.CoverPlaceHolder.LAST
            if (r5 == r0) goto L32
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L32
            r0 = 0
        L2d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L32:
            r0 = 1
            goto L2d
        L34:
            r0 = -1
            goto L2d
        L36:
            r1 = -1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S0000100_19.invoke$8(kotlin.jvm.internal.ALambdaS24S0000100_19, java.lang.Object):java.lang.Object");
    }
}
