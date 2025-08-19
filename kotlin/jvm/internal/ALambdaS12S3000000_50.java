package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS12S3000000_50 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S3000000_50 aLambdaS12S3000000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm: ");
        sb.append(aLambdaS12S3000000_50.s0);
        sb.append(", sourceBtmToken: ");
        sb.append(aLambdaS12S3000000_50.s1);
        sb.append(", view: ");
        sb.append(aLambdaS12S3000000_50.s2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S3000000_50 aLambdaS12S3000000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm: ");
        sb.append(aLambdaS12S3000000_50.s0);
        sb.append(", sourceBtmToken: ");
        sb.append(aLambdaS12S3000000_50.s1);
        sb.append(", view: ");
        sb.append(aLambdaS12S3000000_50.s2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3000000_50(String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
