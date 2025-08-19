package kotlin.jvm.internal;

import X.AbstractC1909300zfx;
import X.InterfaceC1909320zfz;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Shape;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS0S0201001_37 extends Lambda implements Function1 {
    public final int $t;
    public float f3;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0201001_37 aLambdaS0S0201001_37, Object obj) {
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.LIZ((AbstractC1909300zfx) aLambdaS0S0201001_37.l0);
        if (aLambdaS0S0201001_37.f3 > 0.0f) {
            shapeDrawable.setCornerRadius(UIUtils.dip2Px(((PoiDetailNavigationBar) aLambdaS0S0201001_37.l1).getContext(), aLambdaS0S0201001_37.f3));
        }
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiDetailNavigationBar) aLambdaS0S0201001_37.l1).getContext(), aLambdaS0S0201001_37.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0201001_37 aLambdaS0S0201001_37, Object obj) {
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.LIZ((AbstractC1909300zfx) aLambdaS0S0201001_37.l0);
        if (aLambdaS0S0201001_37.f3 > 0.0f) {
            shapeDrawable.setCornerRadius(UIUtils.dip2Px(((PoiQuickPageNavigationBar) aLambdaS0S0201001_37.l1).getContext(), aLambdaS0S0201001_37.f3));
        }
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiQuickPageNavigationBar) aLambdaS0S0201001_37.l1).getContext(), aLambdaS0S0201001_37.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0201001_37 aLambdaS0S0201001_37, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setShape((Shape) aLambdaS0S0201001_37.l0);
        if (aLambdaS0S0201001_37.f3 > 0.0f) {
            shapeDrawable.setCornerRadius(UIUtils.dip2Px(((com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar) aLambdaS0S0201001_37.l1).getContext(), aLambdaS0S0201001_37.f3));
        }
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar) aLambdaS0S0201001_37.l1).getContext(), aLambdaS0S0201001_37.i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0201001_37(Shape shape, float f, com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar poiQuickPageNavigationBar, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = shape;
        this.f3 = f;
        this.l1 = poiQuickPageNavigationBar;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0201001_37(AbstractC1909300zfx abstractC1909300zfx, float f, PoiDetailNavigationBar poiDetailNavigationBar, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = abstractC1909300zfx;
        this.f3 = f;
        this.l1 = poiDetailNavigationBar;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0201001_37(AbstractC1909300zfx abstractC1909300zfx, float f, PoiQuickPageNavigationBar poiQuickPageNavigationBar, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = abstractC1909300zfx;
        this.f3 = f;
        this.l1 = poiQuickPageNavigationBar;
        this.i2 = i;
    }
}
