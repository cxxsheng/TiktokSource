package kotlin.jvm.internal;

import android.view.View;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.parser.normal.delegate.DrawLineInvokeProxy;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS81S2100000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S2100000_47 aLambdaS81S2100000_47) {
        return ((DrawLineInvokeProxy) aLambdaS81S2100000_47.l2).getTarget().getBitmap(aLambdaS81S2100000_47.s0, aLambdaS81S2100000_47.s1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S2100000_47 aLambdaS81S2100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--send Event--\n btm:");
        sb.append(aLambdaS81S2100000_47.s0);
        sb.append(" eventType:");
        sb.append(aLambdaS81S2100000_47.s1);
        sb.append(" view:");
        sb.append(ExtKt.LIZIZ((View) aLambdaS81S2100000_47.l2));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S2100000_47(String str, String str2, View view, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S2100000_47(DrawLineInvokeProxy drawLineInvokeProxy, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = drawLineInvokeProxy;
        this.s0 = str;
        this.s1 = str2;
    }
}
