package kotlin.jvm.internal;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS74S0100100_12 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0100100_12 aLambdaS74S0100100_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detachImageEditor exportCurrentBitmap costs ");
        sb.append(System.currentTimeMillis() - aLambdaS74S0100100_12.j1);
        sb.append("ms, got ");
        sb.append(((Bitmap) aLambdaS74S0100100_12.l0).getWidth());
        sb.append('x');
        sb.append(((Bitmap) aLambdaS74S0100100_12.l0).getHeight());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0100100_12 aLambdaS74S0100100_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detachImageEditor exportCurrentBitmap costs ");
        sb.append(System.currentTimeMillis() - aLambdaS74S0100100_12.j1);
        sb.append("ms, got ");
        sb.append(((Bitmap) aLambdaS74S0100100_12.l0).getWidth());
        sb.append('x');
        sb.append(((Bitmap) aLambdaS74S0100100_12.l0).getHeight());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0100100_12(long j, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.l0 = bitmap;
    }
}
