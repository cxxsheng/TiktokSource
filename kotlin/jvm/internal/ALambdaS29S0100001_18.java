package kotlin.jvm.internal;

import X.AbstractC767230TwU;
import X.C0R93;
import X.C0U20;
import X.C753040TZb;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.bytedance.wave.core.DispatchPath;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS29S0100001_18 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0100001_18 aLambdaS29S0100001_18) {
        ((C0R93) aLambdaS29S0100001_18.l0).LIZ(new C753040TZb(aLambdaS29S0100001_18.f1), DispatchPath.OUTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0100001_18 aLambdaS29S0100001_18) {
        ((C0R93) aLambdaS29S0100001_18.l0).LIZ(new C753040TZb(aLambdaS29S0100001_18.f1), DispatchPath.OUTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0100001_18 aLambdaS29S0100001_18) {
        SurfaceView surfaceViewLIZIZ;
        AbstractC767230TwU activeWindow = ((CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0).z0().FW0().getActiveWindow();
        if (activeWindow != null && (surfaceViewLIZIZ = activeWindow.LIZIZ()) != null) {
            C0U20.LIZJ(surfaceViewLIZIZ, true);
        }
        SurfaceView surfaceView = ((CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0).l;
        if (surfaceView != null) {
            C0U20.LIZJ(surfaceView, false);
        }
        ((CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0).t0().ml0(true);
        Bitmap bitmapLJ = ((CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0).x0().LJ();
        ((CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0).setState(new ALambdaS902S0100000_18(bitmapLJ, 521));
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0;
        float f = aLambdaS29S0100001_18.f1;
        coverSelectorOperateUIComponent.Q0(bitmapLJ, (long) (coverSelectorOperateUIComponent.f13252m * f), false, new ALambdaS22S0100001_18(coverSelectorOperateUIComponent, f, 1));
        ((CoverSelectorOperateUIComponent) aLambdaS29S0100001_18.l0).u0().LJIIL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0100001_18(CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = coverSelectorOperateUIComponent;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0100001_18(C0R93 c0r93, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0r93;
        this.f1 = f;
    }
}
