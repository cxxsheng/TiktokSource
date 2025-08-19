package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS8S3000000_7 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S3000000_7 aLambdaS8S3000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("保存数据   eventName:");
        sb.append(aLambdaS8S3000000_7.s0);
        sb.append("  opportunity:");
        sb.append(aLambdaS8S3000000_7.s1);
        sb.append("  renderNodeKey:");
        sb.append(aLambdaS8S3000000_7.s2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S3000000_7 aLambdaS8S3000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("保存数据   eventName:");
        sb.append(aLambdaS8S3000000_7.s0);
        sb.append("  opportunity:");
        sb.append(aLambdaS8S3000000_7.s1);
        sb.append("  renderNodeKey:");
        sb.append(aLambdaS8S3000000_7.s2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3000000_7(String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
