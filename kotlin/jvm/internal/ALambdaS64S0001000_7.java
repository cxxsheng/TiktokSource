package kotlin.jvm.internal;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS64S0001000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeParent ");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("neverShow ");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("largeStep ");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeParent ");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("neverShow ");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("largeStep ");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "status_code", Integer.valueOf(aLambdaS64S0001000_7.i0));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged   state:");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS64S0001000_7 aLambdaS64S0001000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged   state:");
        sb.append(aLambdaS64S0001000_7.i0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0001000_7(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
