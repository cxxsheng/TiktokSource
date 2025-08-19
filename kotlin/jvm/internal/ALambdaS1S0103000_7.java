package kotlin.jvm.internal;

import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView;
import com.bytedance.android.shopping.slice.elements.scrollx.SlcPDPScrollListViewManager;
import com.bytedance.android.shopping.slice.elements.scrollx.SlcPDPScrollScrollElementViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS1S0103000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public int i3;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0103000_7 aLambdaS1S0103000_7) {
        ((SlcPDPScrollListViewManager) aLambdaS1S0103000_7.l0).LJIJI(aLambdaS1S0103000_7.i2, aLambdaS1S0103000_7.i3, aLambdaS1S0103000_7.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0103000_7 aLambdaS1S0103000_7) {
        ((SlcPDPScrollScrollElementViewManager) aLambdaS1S0103000_7.l0).LJIL(aLambdaS1S0103000_7.i2, aLambdaS1S0103000_7.i3, aLambdaS1S0103000_7.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0103000_7 aLambdaS1S0103000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayout height(yata:");
        sb.append(aLambdaS1S0103000_7.i3);
        sb.append(",foot:");
        sb.append(aLambdaS1S0103000_7.i1);
        sb.append(",gul:");
        sb.append(aLambdaS1S0103000_7.i2);
        sb.append(", this.height:");
        sb.append(((BaseLinkedScrollView) aLambdaS1S0103000_7.l0).getHeight());
        sb.append(")  maxScrollY:");
        sb.append(((BaseLinkedScrollView) aLambdaS1S0103000_7.l0).h);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0103000_7(SlcPDPScrollScrollElementViewManager slcPDPScrollScrollElementViewManager, int i, int i2, int i3, int i4) {
        super(0);
        this.$t = i4;
        this.l0 = slcPDPScrollScrollElementViewManager;
        this.i2 = i;
        this.i3 = i2;
        this.i1 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0103000_7(SlcPDPScrollListViewManager slcPDPScrollListViewManager, int i, int i2, int i3, int i4) {
        super(0);
        this.$t = i4;
        this.l0 = slcPDPScrollListViewManager;
        this.i2 = i;
        this.i3 = i2;
        this.i1 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0103000_7(int i, int i2, int i3, BaseLinkedScrollView baseLinkedScrollView, int i4) {
        super(0);
        this.$t = i4;
        this.i3 = i;
        this.i1 = i2;
        this.i2 = i3;
        this.l0 = baseLinkedScrollView;
    }
}
