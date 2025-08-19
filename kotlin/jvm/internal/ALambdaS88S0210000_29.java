package kotlin.jvm.internal;

import X.C1379590lta;
import X.C1380370luq;
import X.InterfaceC1394960mIN;
import com.bytedance.locallife.tempo2.pipeline.task.LayoutTaskKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS88S0210000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S0210000_29 aLambdaS88S0210000_29) {
        ((InterfaceC1394960mIN) aLambdaS88S0210000_29.l0).LIZLLL((AbsToolbarItemConfiguration) aLambdaS88S0210000_29.l1, aLambdaS88S0210000_29.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS88S0210000_29 aLambdaS88S0210000_29) {
        ((ToolbarManager) aLambdaS88S0210000_29.l1).LJIIL((List) aLambdaS88S0210000_29.l0, aLambdaS88S0210000_29.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS88S0210000_29 aLambdaS88S0210000_29) {
        if (aLambdaS88S0210000_29.z2) {
            C1380370luq c1380370luq = (C1380370luq) aLambdaS88S0210000_29.l1;
            c1380370luq.i2(180.0f, 0.0f, c1380370luq.h2());
        } else {
            C1380370luq c1380370luq2 = (C1380370luq) aLambdaS88S0210000_29.l1;
            c1380370luq2.i2(0.0f, 180.0f, c1380370luq2.h2());
        }
        ((Function0) aLambdaS88S0210000_29.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS88S0210000_29 aLambdaS88S0210000_29) {
        if (aLambdaS88S0210000_29.z2) {
            C1379590lta c1379590lta = (C1379590lta) aLambdaS88S0210000_29.l1;
            c1379590lta.i2(180.0f, 0.0f, c1379590lta.h2());
        } else {
            C1379590lta c1379590lta2 = (C1379590lta) aLambdaS88S0210000_29.l1;
            c1379590lta2.i2(0.0f, 180.0f, c1379590lta2.h2());
        }
        ((Function0) aLambdaS88S0210000_29.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S0210000_29 aLambdaS88S0210000_29) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use ");
        if (aLambdaS88S0210000_29.z2) {
            str = "preSet";
        } else {
            str = "view";
        }
        sb.append(str);
        sb.append(" sizeInfo,width:(");
        sb.append(LayoutTaskKt.LIZ(((Integer) aLambdaS88S0210000_29.l1).intValue()));
        sb.append("),height:(");
        sb.append(LayoutTaskKt.LIZ(((Integer) aLambdaS88S0210000_29.l0).intValue()));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0210000_29(boolean z, boolean z2, C1380370luq c1380370luq, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = c1380370luq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0210000_29(boolean z, Integer num, Integer num2, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = num;
        this.l0 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0210000_29(boolean z, boolean z2, C1379590lta c1379590lta, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = c1379590lta;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0210000_29(InterfaceC1394960mIN interfaceC1394960mIN, AbsToolbarItemConfiguration absToolbarItemConfiguration, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1394960mIN;
        this.l1 = absToolbarItemConfiguration;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0210000_29(ToolbarManager toolbarManager, ToolbarManager toolbarManager2, List<AbsToolbarItemConfiguration> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = toolbarManager;
        this.l0 = toolbarManager2;
        this.z2 = list;
    }
}
