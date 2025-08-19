package kotlin.jvm.internal;

import com.bytedance.android.live.broadcast.viewmodel.PreviewBWProbeContext;
import com.bytedance.android.live.broadcast.viewmodel.VideoBWProbeContext;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS4S1102100_30 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS4S1102100_30 r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S1102100_30.invoke$0(kotlin.jvm.internal.ALambdaS4S1102100_30):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x014b A[EDGE_INSN: B:75:0x014b->B:41:0x014b BREAK  A[LOOP:0: B:32:0x0110->B:77:?]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS4S1102100_30 r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S1102100_30.invoke$1(kotlin.jvm.internal.ALambdaS4S1102100_30):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1102100_30(VideoBWProbeContext videoBWProbeContext, int i, int i2, long j, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = videoBWProbeContext;
        this.i3 = i;
        this.i2 = i2;
        this.j4 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1102100_30(PreviewBWProbeContext previewBWProbeContext, int i, int i2, long j, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = previewBWProbeContext;
        this.i3 = i;
        this.i2 = i2;
        this.j4 = j;
        this.s0 = str;
    }
}
