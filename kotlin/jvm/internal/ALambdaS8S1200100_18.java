package kotlin.jvm.internal;

import X.C0UBD;
import X.C544310LGg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.imgtemplate.ExtraData;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS8S1200100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1200100_18 aLambdaS8S1200100_18, Object obj) {
        String enterFrom;
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS8S1200100_18.j3;
        String str = aLambdaS8S1200100_18.s0;
        ExtraData extraData = ((ImageTemplateParams) aLambdaS8S1200100_18.l2).getExtraData();
        if (extraData != null) {
            enterFrom = extraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        MobHelper.LJIIZILJ(jCurrentTimeMillis, str, enterFrom);
        C544310LGg.LIZJ.LJII(th);
        ((Function1) aLambdaS8S1200100_18.l1).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1200100_18 aLambdaS8S1200100_18, Object obj) {
        String enterFrom;
        C0UBD c0ubd = (C0UBD) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callAdjustAlgorithm:onnext] reach cost: ");
        sb.append(jCurrentTimeMillis - aLambdaS8S1200100_18.j3);
        String strRelease = StringBuilderCache.release(sb);
        imageTemplateUtils.getClass();
        ImageTemplateUtils.LJI(strRelease);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - aLambdaS8S1200100_18.j3;
        String str = aLambdaS8S1200100_18.s0;
        ExtraData extraData = ((ImageTemplateParams) aLambdaS8S1200100_18.l2).getExtraData();
        if (extraData != null) {
            enterFrom = extraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        MobHelper.LJIIZILJ(jCurrentTimeMillis2, str, enterFrom);
        Function1 function1 = (Function1) aLambdaS8S1200100_18.l1;
        Intrinsics.checkNotNull(c0ubd);
        function1.invoke(ImageTemplateUtils.LJIIIZ(c0ubd));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS8S1200100_18) (LINE:84017155) kotlin.jvm.internal.ALambdaS8S1200100_18.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS8S1200100_18) (LINE:84017157) kotlin.jvm.internal.ALambdaS8S1200100_18.s0 java.lang.String, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS8S1200100_18, kotlin.jvm.internal.Lambda] */
    public ALambdaS8S1200100_18(long j, long j2, String str, ImageTemplateParams imageTemplateParams, Function1<? super String, Unit> function1) {
        long j3;
        String str2;
        lambda.$t = function1;
        lambda.j3 = j3;
        lambda.s0 = str2;
        lambda.l2 = str;
        lambda.l1 = imageTemplateParams;
        ?? lambda = new Lambda(1);
    }
}
