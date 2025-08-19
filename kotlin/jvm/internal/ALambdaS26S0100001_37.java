package kotlin.jvm.internal;

import X.C1759110vli;
import X.C2225808h3;
import X.C2226208h7;
import com.bytedance.commerce.base.drawable.model.Corners;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS26S0100001_37 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0100001_37 aLambdaS26S0100001_37, Object obj) {
        C1759110vli corners = (C1759110vli) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.LIZIZ = UIUtils.dip2Px(((C2226208h7) aLambdaS26S0100001_37.l0).getContext(), aLambdaS26S0100001_37.f1);
        corners.LIZJ = UIUtils.dip2Px(((C2226208h7) aLambdaS26S0100001_37.l0).getContext(), aLambdaS26S0100001_37.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0100001_37 aLambdaS26S0100001_37, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setTopLeft(UIUtils.dip2Px(((C2225808h3) aLambdaS26S0100001_37.l0).getContext(), aLambdaS26S0100001_37.f1));
        corners.setTopRight(UIUtils.dip2Px(((C2225808h3) aLambdaS26S0100001_37.l0).getContext(), aLambdaS26S0100001_37.f1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0100001_37 aLambdaS26S0100001_37, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setBottomLeft(UIUtils.dip2Px(((PoiUgcMoreView) aLambdaS26S0100001_37.l0).getContext(), aLambdaS26S0100001_37.f1));
        corners.setBottomRight(UIUtils.dip2Px(((PoiUgcMoreView) aLambdaS26S0100001_37.l0).getContext(), aLambdaS26S0100001_37.f1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0100001_37(C2226208h7 c2226208h7, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2226208h7;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0100001_37(PoiUgcMoreView poiUgcMoreView, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiUgcMoreView;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0100001_37(C2225808h3 c2225808h3, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2225808h3;
        this.f1 = f;
    }
}
