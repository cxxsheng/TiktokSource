package kotlin.jvm.internal;

import X.InterfaceC757120TgB;
import X.InterfaceC757740ThB;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS34S1101000_18 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S1101000_18 aLambdaS34S1101000_18) {
        InterfaceC757740ThB interfaceC757740ThB = (InterfaceC757740ThB) aLambdaS34S1101000_18.l1;
        if (interfaceC757740ThB != null) {
            interfaceC757740ThB.onError(aLambdaS34S1101000_18.i2, aLambdaS34S1101000_18.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S1101000_18 aLambdaS34S1101000_18) {
        InterfaceC757120TgB interfaceC757120TgB = (InterfaceC757120TgB) aLambdaS34S1101000_18.l1;
        if (interfaceC757120TgB != null) {
            int i = aLambdaS34S1101000_18.i2;
            String str = aLambdaS34S1101000_18.s0;
            if (str == null) {
                str = "";
            }
            interfaceC757120TgB.onError(i, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS34S1101000_18 r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS34S1101000_18.invoke$0(kotlin.jvm.internal.ALambdaS34S1101000_18):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1101000_18(InfiniQuickSaveComponent infiniQuickSaveComponent, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = infiniQuickSaveComponent;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1101000_18(InterfaceC757120TgB interfaceC757120TgB, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = interfaceC757120TgB;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1101000_18(InterfaceC757740ThB interfaceC757740ThB, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = interfaceC757740ThB;
        this.i2 = i;
        this.s0 = str;
    }
}
