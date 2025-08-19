package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0SFQ;
import X.C1368860lcH;
import X.C1776250wDM;
import X.C1G59;
import android.graphics.Matrix;
import android.os.SystemClock;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS2S0311000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0311000_17 aLambdaS2S0311000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1368860lcH c1368860lcH = new C1368860lcH(aLambdaS2S0311000_17.i4, it, (AbstractC2274651Dts) aLambdaS2S0311000_17.l1, aLambdaS2S0311000_17.z3);
        ((AlsComponentBuilder) aLambdaS2S0311000_17.l2).getClass();
        c1368860lcH.afterInit$als_release(jUptimeMillis);
        return c1368860lcH;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0311000_17 aLambdaS2S0311000_17, Object obj) {
        boolean z;
        ImageAdjustState setState = (ImageAdjustState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (setState.getEditParams() != null) {
            int iIntValue = ((Number) setState.getEditParams().peekContent().getFirst()).intValue();
            ImageAdjustInfo imageAdjustInfo = (ImageAdjustInfo) setState.getEditParams().peekContent().getThird();
            C0SFQ c0sfq = (C0SFQ) aLambdaS2S0311000_17.l0;
            int i = c0sfq.LIZ;
            int i2 = c0sfq.LIZIZ;
            if (i != 0 && i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageAdjust: isScale:");
            sb.append(aLambdaS2S0311000_17.z3);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
            ((Function1) aLambdaS2S0311000_17.l1).invoke(Boolean.valueOf(z));
            if (z) {
                return setState.copy(setState.ui, new JediTripeEvent<>(new Triple(Integer.valueOf(iIntValue), ((C0SFQ) aLambdaS2S0311000_17.l0).LIZJ, imageAdjustInfo.copyFromMatrix((Matrix) aLambdaS2S0311000_17.l2, Integer.valueOf(aLambdaS2S0311000_17.i4), Boolean.valueOf(aLambdaS2S0311000_17.z3), Float.valueOf(i), Float.valueOf(i2)))), setState.editParams, setState.showPanelEvent, setState.clearAllStickersEvent, setState.creationId, setState.dispatchContainerLayoutParamsEvent, setState.containerLayoutParams);
            }
            return setState;
        }
        return setState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0311000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.i4 = i;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0311000_17(C0SFQ c0sfq, C0SFQ c0sfq2, boolean z, Function1<? super Boolean, Unit> function1, Matrix matrix, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0sfq;
        this.z3 = c0sfq2;
        this.l1 = z;
        this.l2 = function1;
        this.i4 = matrix;
    }
}
