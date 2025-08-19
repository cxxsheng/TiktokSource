package kotlin.jvm.internal;

import X.C2225808h3;
import X.C2226208h7;
import X.InterfaceC1909320zfz;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS3S0101001_37 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0101001_37 aLambdaS3S0101001_37, Object obj) {
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(new ALambdaS26S0100001_37((C2226208h7) aLambdaS3S0101001_37.l0, aLambdaS3S0101001_37.f2, 0));
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        int i = aLambdaS3S0101001_37.i1;
        shapeDrawable.setColors(new int[]{i, i});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0101001_37 aLambdaS3S0101001_37, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(new ALambdaS26S0100001_37((C2225808h3) aLambdaS3S0101001_37.l0, aLambdaS3S0101001_37.f2, 1));
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        int i = aLambdaS3S0101001_37.i1;
        shapeDrawable.setColors(new int[]{i, i});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0101001_37 aLambdaS3S0101001_37, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(new ALambdaS26S0100001_37((PoiUgcMoreView) aLambdaS3S0101001_37.l0, aLambdaS3S0101001_37.f2, 2));
        shapeDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        int i = aLambdaS3S0101001_37.i1;
        shapeDrawable.setColors(new int[]{i, i});
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0101001_37(int i, C2225808h3 c2225808h3, float f, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c2225808h3;
        this.f2 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0101001_37(int i, PoiUgcMoreView poiUgcMoreView, float f, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = poiUgcMoreView;
        this.f2 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0101001_37(int i, C2226208h7 c2226208h7, float f, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c2226208h7;
        this.f2 = f;
    }
}
