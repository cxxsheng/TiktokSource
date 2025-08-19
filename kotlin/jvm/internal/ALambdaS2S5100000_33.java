package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS2S5100000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S5100000_33 aLambdaS2S5100000_33) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        return DPlayerLogger.LIZIZ(aLambdaS2S5100000_33.s1, aLambdaS2S5100000_33.s3, aLambdaS2S5100000_33.s4, aLambdaS2S5100000_33.s0, aLambdaS2S5100000_33.s2, null, (Map) aLambdaS2S5100000_33.l5, 32);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S5100000_33 aLambdaS2S5100000_33) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        return DPlayerLogger.LIZIZ(aLambdaS2S5100000_33.s1, aLambdaS2S5100000_33.s3, aLambdaS2S5100000_33.s4, aLambdaS2S5100000_33.s0, aLambdaS2S5100000_33.s2, null, (Map) aLambdaS2S5100000_33.l5, 32);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S5100000_33(String str, String str2, String str3, String str4, String str5, String str6, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.s1 = str;
        this.s3 = str2;
        this.s4 = str3;
        this.s0 = str4;
        this.s2 = str5;
        this.l5 = str6;
    }
}
