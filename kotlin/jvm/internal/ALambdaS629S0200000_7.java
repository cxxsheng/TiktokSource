package kotlin.jvm.internal;

import android.app.Activity;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta;
import com.bytedance.android.shopping.anchorv4.bottom.SkuComponentComponent;
import com.bytedance.android.shopping.anchorv4.bottom.SkuMeta;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ReceiverHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* loaded from: classes53.dex */
public class ALambdaS629S0200000_7 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS629S0200000_7(ReceiverHolder receiverHolder, ReceiverHolder<? extends RECEIVER> receiverHolder2, Function4<? super RECEIVER, ? super A, ? super B, ? super C, Unit> function4) {
        super(3);
        this.$t = function4;
        this.l0 = receiverHolder;
        this.l1 = receiverHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS629S0200000_7(SkuMeta skuMeta, SkuComponentComponent skuComponentComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = skuMeta;
        this.l1 = skuComponentComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS629S0200000_7 aLambdaS629S0200000_7, Object obj, Object obj2, Object obj3) {
        IReceiver receiver = ((ReceiverHolder) aLambdaS629S0200000_7.l0).getReceiver();
        if (receiver != null) {
            ((Function4) aLambdaS629S0200000_7.l1).invoke(receiver, obj, obj2, obj3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS629S0200000_7 aLambdaS629S0200000_7, Object obj, Object obj2, Object obj3) {
        IReceiver receiver = ((ReceiverHolder) aLambdaS629S0200000_7.l0).getReceiver();
        if (receiver != null) {
            ((Function4) aLambdaS629S0200000_7.l1).invoke(receiver, obj, obj2, obj3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS629S0200000_7 aLambdaS629S0200000_7, Object obj, Object obj2, Object obj3) {
        ToastElement addCartToast;
        ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        AddCartMeta addCartMeta = ((SkuMeta) aLambdaS629S0200000_7.l0).getAddCartMeta();
        if (addCartMeta != null && addCartMeta.getAddCartAnimationStyle() == 0) {
            AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
            Activity activity = ((SkuComponentComponent) aLambdaS629S0200000_7.l1).LIZ;
            AddCartMeta addCartMeta2 = ((SkuMeta) aLambdaS629S0200000_7.l0).getAddCartMeta();
            if (addCartMeta2 != null) {
                addCartToast = addCartMeta2.getAddCartToast();
            } else {
                addCartToast = null;
            }
            SkuComponentComponent skuComponentComponent = (SkuComponentComponent) aLambdaS629S0200000_7.l1;
            AnchorV4ToastUtil.LIZ(anchorV4ToastUtil, activity, addCartToast, skuComponentComponent.LJ, new ALambdaS532S0200000_7(skuComponentComponent, (SkuMeta) aLambdaS629S0200000_7.l0, 40), 8);
        }
        return Unit.INSTANCE;
    }
}
