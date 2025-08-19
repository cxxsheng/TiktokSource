package kotlin.jvm.internal;

import com.dragon.reader.lib.drawlevel.span.ImageSpan;
import com.dragon.reader.parser.normal.delegate.DrawLineInvokeProxy;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS4S1202000_47 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1202000_47 aLambdaS4S1202000_47) {
        return ((DrawLineInvokeProxy) aLambdaS4S1202000_47.l2).getTarget().getDisplaySize(aLambdaS4S1202000_47.s0, (ImageSpan) aLambdaS4S1202000_47.l1, aLambdaS4S1202000_47.i4, aLambdaS4S1202000_47.i3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1202000_47 aLambdaS4S1202000_47) {
        return ((DrawLineInvokeProxy) aLambdaS4S1202000_47.l2).getTarget().getView(aLambdaS4S1202000_47.s0, (ImageSpan) aLambdaS4S1202000_47.l1, aLambdaS4S1202000_47.i4, aLambdaS4S1202000_47.i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1202000_47(DrawLineInvokeProxy drawLineInvokeProxy, String str, ImageSpan imageSpan, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = drawLineInvokeProxy;
        this.s0 = str;
        this.l1 = imageSpan;
        this.i4 = i;
        this.i3 = i2;
    }
}
