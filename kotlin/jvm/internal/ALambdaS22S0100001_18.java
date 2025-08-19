package kotlin.jvm.internal;

import X.AbstractC767230TwU;
import X.C0U20;
import android.view.SurfaceView;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUpdateType;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS22S0100001_18 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0100001_18 aLambdaS22S0100001_18, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        ((CoverSelectorOperateUIComponent) aLambdaS22S0100001_18.l0).E0(aLambdaS22S0100001_18.f1, CoverSelectorUpdateType.SCROLL, path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0100001_18 aLambdaS22S0100001_18, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        ((CoverSelectorOperateUIComponent) aLambdaS22S0100001_18.l0).E0(aLambdaS22S0100001_18.f1, CoverSelectorUpdateType.SCROLL, path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0100001_18 aLambdaS22S0100001_18, Object obj) {
        final String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        final CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) aLambdaS22S0100001_18.l0;
        final float f = aLambdaS22S0100001_18.f1;
        ThreadExtensionKt.postOnUIThread(20L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent$handleTouchScrollUpAction$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                SurfaceView surfaceViewLIZIZ;
                AbstractC767230TwU activeWindow = coverSelectorOperateUIComponent.z0().FW0().getActiveWindow();
                if (activeWindow != null && (surfaceViewLIZIZ = activeWindow.LIZIZ()) != null) {
                    C0U20.LIZJ(surfaceViewLIZIZ, true);
                }
                SurfaceView surfaceView = coverSelectorOperateUIComponent.l;
                if (surfaceView != null) {
                    C0U20.LIZJ(surfaceView, false);
                }
                coverSelectorOperateUIComponent.t0().ml0(true);
                coverSelectorOperateUIComponent.E0(f, CoverSelectorUpdateType.SCROLL, path);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0100001_18(CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = coverSelectorOperateUIComponent;
        this.f1 = f;
    }
}
