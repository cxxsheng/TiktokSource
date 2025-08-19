package kotlin.jvm.internal;

import X.C1139680fed;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS1S3300000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3300000_4 aLambdaS1S3300000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            LottieFileManager lottieFileManager = (LottieFileManager) aLambdaS1S3300000_4.l5;
            String str = aLambdaS1S3300000_4.s2;
            lottieFileManager.LJIIIZ(str, aLambdaS1S3300000_4.l4, aLambdaS1S3300000_4.s1, aLambdaS1S3300000_4.s0, true, new ALambdaS107S1200000_25(str, (String) lottieFileManager, (LottieFileManager) aLambdaS1S3300000_4.l3, (Function1<? super Boolean, Unit>) 3));
        } else {
            ALog.i(((LottieFileManager) aLambdaS1S3300000_4.l5).LIZ, "downloadAndLoadLottie resource not Valid");
            Function1 function1 = (Function1) aLambdaS1S3300000_4.l3;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3300000_4 aLambdaS1S3300000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = ((LottieFileManager) aLambdaS1S3300000_4.l5).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLottieInner: reUnzipLottieFile success=");
        sb.append(zBooleanValue);
        ALog.i(str, StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((LottieFileManager) aLambdaS1S3300000_4.l5).LJIIIZ(aLambdaS1S3300000_4.s2, aLambdaS1S3300000_4.l4, aLambdaS1S3300000_4.s1, aLambdaS1S3300000_4.s0, false, (Function1) aLambdaS1S3300000_4.l3);
        } else {
            C1139680fed.LIZJ(aLambdaS1S3300000_4.s2, C1139680fed.LJIILLIIL, "load fail: reUnzip fail");
            Function1 function1 = (Function1) aLambdaS1S3300000_4.l3;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3300000_4(LottieFileManager lottieFileManager, LottieFileManager lottieFileManager2, String str, Object obj, String str2, String str3, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l5 = lottieFileManager;
        this.s2 = lottieFileManager2;
        this.l4 = str;
        this.s1 = obj;
        this.s0 = str2;
        this.l3 = str3;
    }
}
