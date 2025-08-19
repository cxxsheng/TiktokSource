package kotlin.jvm.internal;

import X.AbstractC356710Dru;
import android.graphics.Point;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager;
import com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS16S0102000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S0102000_7 aLambdaS16S0102000_7) {
        ((AbstractC356710Dru) aLambdaS16S0102000_7.l0).LJIIL(aLambdaS16S0102000_7.i1, aLambdaS16S0102000_7.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S0102000_7 aLambdaS16S0102000_7) {
        RecyclerView recyclerViewLJII = OrderListGULView.LJII(((OrderListGULView) aLambdaS16S0102000_7.l0).a);
        if (recyclerViewLJII != null) {
            recyclerViewLJII.scrollBy(aLambdaS16S0102000_7.i1, aLambdaS16S0102000_7.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S0102000_7 aLambdaS16S0102000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorViewPoint:");
        sb.append((Point) aLambdaS16S0102000_7.l0);
        sb.append(", trianglePoint:");
        sb.append((Point) aLambdaS16S0102000_7.l0);
        sb.append(", contentWidth:");
        sb.append(aLambdaS16S0102000_7.i1);
        sb.append(", screenWidth:");
        sb.append(aLambdaS16S0102000_7.i2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0102000_7 aLambdaS16S0102000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseSlcGroup.dispatchHoverEventA11y,childVm is null,index:");
        sb.append(aLambdaS16S0102000_7.i2);
        sb.append(",childCount:");
        sb.append(aLambdaS16S0102000_7.i1);
        sb.append(",templateName:");
        sb.append(((BaseSlcViewGroupManager) aLambdaS16S0102000_7.l0).getTemplateContext().getTemplateName());
        sb.append(",biz:");
        sb.append(((BaseSlcViewGroupManager) aLambdaS16S0102000_7.l0).getTemplateContext().getRenderContext().getBiz());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0102000_7 aLambdaS16S0102000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTag.dispatchHoverEventA11y,childVm is null,index:");
        sb.append(aLambdaS16S0102000_7.i2);
        sb.append(",childCount:");
        sb.append(aLambdaS16S0102000_7.i1);
        sb.append(",templateName:");
        sb.append(((SlcECTagElementViewManager) aLambdaS16S0102000_7.l0).getTemplateContext().getTemplateName());
        sb.append(",biz:");
        sb.append(((SlcECTagElementViewManager) aLambdaS16S0102000_7.l0).getTemplateContext().getRenderContext().getBiz());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0102000_7 aLambdaS16S0102000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTagGroup.dispatchHoverEventA11y,childVm is null,index:");
        sb.append(aLambdaS16S0102000_7.i2);
        sb.append(",childCount:");
        sb.append(aLambdaS16S0102000_7.i1);
        sb.append(",templateName:");
        sb.append(((SlcECTagGroupElementViewManager) aLambdaS16S0102000_7.l0).getTemplateContext().getTemplateName());
        sb.append(",biz:");
        sb.append(((SlcECTagGroupElementViewManager) aLambdaS16S0102000_7.l0).getTemplateContext().getRenderContext().getBiz());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0102000_7(SlcECTagElementViewManager slcECTagElementViewManager, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = slcECTagElementViewManager;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0102000_7(OrderListGULView orderListGULView, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = orderListGULView;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0102000_7(BaseSlcViewGroupManager baseSlcViewGroupManager, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = baseSlcViewGroupManager;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0102000_7(SlcECTagGroupElementViewManager slcECTagGroupElementViewManager, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = slcECTagGroupElementViewManager;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0102000_7(Point point, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = point;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S0102000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = abstractC356710Dru;
        this.i1 = abstractC356710Dru2;
        this.i2 = i;
    }
}
