package kotlin.jvm.internal;

import X.C0GOW;
import X.InterfaceC679930Qey;
import android.text.Spannable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS15S0202000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0202000_9 aLambdaS15S0202000_9) {
        ((InterfaceC679930Qey) aLambdaS15S0202000_9.l1).T1(((int) ((aLambdaS15S0202000_9.i2 * 70.0d) / aLambdaS15S0202000_9.i3)) + 30);
        ((C0GOW) aLambdaS15S0202000_9.l0).onProgress(aLambdaS15S0202000_9.i2, aLambdaS15S0202000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0202000_9 aLambdaS15S0202000_9) {
        ((InterfaceC679930Qey) aLambdaS15S0202000_9.l1).T1(((int) ((aLambdaS15S0202000_9.i2 * 70.0d) / aLambdaS15S0202000_9.i3)) + 30);
        ((C0GOW) aLambdaS15S0202000_9.l0).onProgress(aLambdaS15S0202000_9.i2, aLambdaS15S0202000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0202000_9 aLambdaS15S0202000_9) {
        ((InterfaceC679930Qey) aLambdaS15S0202000_9.l1).T1(((int) ((aLambdaS15S0202000_9.i2 * 70.0d) / aLambdaS15S0202000_9.i3)) + 30);
        ((C0GOW) aLambdaS15S0202000_9.l0).onProgress(aLambdaS15S0202000_9.i2, aLambdaS15S0202000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S0202000_9 aLambdaS15S0202000_9) {
        ((InterfaceC679930Qey) aLambdaS15S0202000_9.l1).T1(((int) ((aLambdaS15S0202000_9.i2 * 70.0d) / aLambdaS15S0202000_9.i3)) + 30);
        ((C0GOW) aLambdaS15S0202000_9.l0).onProgress(aLambdaS15S0202000_9.i2, aLambdaS15S0202000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS15S0202000_9 aLambdaS15S0202000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSpanAdded what=");
        sb.append(aLambdaS15S0202000_9.l1);
        sb.append(' ');
        sb.append(aLambdaS15S0202000_9.i3);
        sb.append(' ');
        sb.append(aLambdaS15S0202000_9.i2);
        sb.append(" text:");
        sb.append(aLambdaS15S0202000_9.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS15S0202000_9 aLambdaS15S0202000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSpanRemoved what=");
        sb.append(aLambdaS15S0202000_9.l1);
        sb.append(' ');
        sb.append(aLambdaS15S0202000_9.i3);
        sb.append(' ');
        sb.append(aLambdaS15S0202000_9.i2);
        sb.append(" text:");
        sb.append(aLambdaS15S0202000_9.l0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0202000_9(InterfaceC679930Qey interfaceC679930Qey, InterfaceC679930Qey interfaceC679930Qey2, int i, int i2, C0GOW<List<AICreationLoraImageCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l1 = interfaceC679930Qey;
        this.i2 = interfaceC679930Qey2;
        this.i3 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0202000_9(Object obj, int i, int i2, Spannable spannable, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = obj;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = spannable;
    }
}
