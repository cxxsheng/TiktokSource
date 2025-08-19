package kotlin.jvm.internal;

import X.C02Y7;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS33S0300100_14 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    /* JADX WARN: Can't wrap try/catch for region: R(12:203|(9:205|230|231|(1:232)|471|237|(1:238)|476|242)|450|224|225|231|(1:232)|471|237|(1:238)|476|242) */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0539, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0420 A[LOOP:2: B:174:0x041a->B:176:0x0420, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x050a A[Catch: all -> 0x0539, TRY_ENTER, TryCatch #2 {all -> 0x0539, blocks: (B:221:0x0521, B:224:0x0534, B:216:0x050a, B:218:0x0510, B:220:0x051e, B:222:0x0526), top: B:450:0x0534 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0587 A[LOOP:5: B:238:0x0581->B:240:0x0587, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0aa8  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0ad7  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0ad9  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0ae5  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0733 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS33S0300100_14 r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S0300100_14.invoke$1(kotlin.jvm.internal.ALambdaS33S0300100_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0300100_14 aLambdaS33S0300100_14) {
        ((ECMallFeed) aLambdaS33S0300100_14.l2).LJJLIIIIJ((Integer) aLambdaS33S0300100_14.l0, Long.valueOf(aLambdaS33S0300100_14.j3), false, "draw", new ALambdaS832S0100000_1((List) aLambdaS33S0300100_14.l1, 29));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0300100_14(C02Y7 c02y7, Activity activity, Uri uri, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = c02y7;
        this.l0 = activity;
        this.l2 = uri;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS33S0300100_14) (LINE:84082697) kotlin.jvm.internal.ALambdaS33S0300100_14.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS33S0300100_14(ECMallFeed eCMallFeed, ECMallFeed eCMallFeed2, Integer num, long j, List<View> list) {
        Object obj;
        super(0);
        this.$t = list;
        this.l2 = eCMallFeed;
        this.l0 = eCMallFeed2;
        this.j3 = num;
        this.l1 = obj;
    }
}
