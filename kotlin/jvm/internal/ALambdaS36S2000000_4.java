package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS36S2000000_4 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S2000000_4 aLambdaS36S2000000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btmId=");
        sb.append(aLambdaS36S2000000_4.s0);
        sb.append(", key=");
        sb.append(aLambdaS36S2000000_4.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S2000000_4 aLambdaS36S2000000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStringFeature: name=");
        sb.append(aLambdaS36S2000000_4.s0);
        sb.append(", value=");
        sb.append(aLambdaS36S2000000_4.s1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S2000000_4 aLambdaS36S2000000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePortraitCenterService getPortrait(): name=");
        sb.append(aLambdaS36S2000000_4.s0);
        sb.append(", value=");
        sb.append(aLambdaS36S2000000_4.s1);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S2000000_4(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
