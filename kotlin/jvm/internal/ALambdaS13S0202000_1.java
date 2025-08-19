package kotlin.jvm.internal;

import X.C1101304Ci;
import X.C1225960htn;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.slides.SlidesPhotosLoader;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS13S0202000_1 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0202000_1 aLambdaS13S0202000_1) {
        C1225960htn<String> c1225960htn = SlidesPhotosLoader.LIZ;
        SlidesPhotosLoader.LJ(aLambdaS13S0202000_1.i3, aLambdaS13S0202000_1.i2, (Aweme) aLambdaS13S0202000_1.l0, (Context) aLambdaS13S0202000_1.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0202000_1 aLambdaS13S0202000_1) {
        ((Function0) aLambdaS13S0202000_1.l0).invoke();
        FlipNumberView flipNumberView = ((C1101304Ci) aLambdaS13S0202000_1.l1).f;
        if (flipNumberView != null) {
            float f = aLambdaS13S0202000_1.i3;
            float f2 = aLambdaS13S0202000_1.i2;
            List<String> list = FlipNumberView.j;
            flipNumberView.LJ(f, f2, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0202000_1 aLambdaS13S0202000_1) {
        View view = (View) aLambdaS13S0202000_1.l0;
        int i = aLambdaS13S0202000_1.i3;
        EnhanceViewBlock enhanceViewBlock = (EnhanceViewBlock) aLambdaS13S0202000_1.l1;
        int i2 = aLambdaS13S0202000_1.i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (i != 0) {
            layoutParams.width = (int) UIUtils.dip2Px(enhanceViewBlock.c.getContext(), i);
        }
        if (i2 != 0) {
            layoutParams.height = (int) UIUtils.dip2Px(enhanceViewBlock.c.getContext(), i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S0202000_1(Function0 function0, Function0<Unit> function02, C1101304Ci c1101304Ci, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = function0;
        this.l1 = function02;
        this.i3 = c1101304Ci;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0202000_1(View view, int i, EnhanceViewBlock enhanceViewBlock, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = view;
        this.i3 = i;
        this.l1 = enhanceViewBlock;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0202000_1(int i, int i2, Aweme aweme, Context context, int i3) {
        super(0);
        this.$t = i3;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = aweme;
        this.l1 = context;
    }
}
