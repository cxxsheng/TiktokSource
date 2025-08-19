package kotlin.jvm.internal;

import X.C1IN4;
import X.C1IN5;
import X.C1INE;
import X.C1INF;
import X.C1ING;
import X.C1INH;
import X.C2334051GHw;
import X.InterfaceC1574920qyd;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes49.dex */
public class ALambdaS70S0500000_52 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0500000_52 aLambdaS70S0500000_52) {
        Object parent = ((View) aLambdaS70S0500000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            C1IN4 c1in4 = (C1IN4) aLambdaS70S0500000_52.l4;
            LokiLayoutParams lokiLayoutParams = (LokiLayoutParams) aLambdaS70S0500000_52.l3;
            View view2 = (View) aLambdaS70S0500000_52.l1;
            c1in4.getClass();
            C1ING c1ing = new C1ING(view2, lokiLayoutParams);
            view.addOnLayoutChangeListener(c1ing);
            ((InterfaceC1574920qyd) aLambdaS70S0500000_52.l0).saveLayoutChangeListener(view, c1ing);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height == -2) {
                ((RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2).height = -2;
            } else {
                int height = view.getHeight();
                Integer processedOffsetTop = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetTop();
                Intrinsics.checkNotNull(processedOffsetTop);
                int iLIZ = height - C2334051GHw.LIZ(processedOffsetTop.intValue());
                Integer processedOffsetBottom = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetBottom();
                Intrinsics.checkNotNull(processedOffsetBottom);
                int iLIZ2 = iLIZ + C2334051GHw.LIZ(processedOffsetBottom.intValue());
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("height = ");
                sb.append(iLIZ2);
                sb.append(", parent height = ");
                sb.append(height);
                LokiLogger.LIZ("LokiLpGenerator", StringBuilderCache.release(sb));
                ((RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2).height = iLIZ2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0500000_52 aLambdaS70S0500000_52) {
        Object parent = ((View) aLambdaS70S0500000_52.l1).getParent();
        Integer numValueOf = null;
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            C1IN4 c1in4 = (C1IN4) aLambdaS70S0500000_52.l4;
            LokiLayoutParams lokiLayoutParams = (LokiLayoutParams) aLambdaS70S0500000_52.l3;
            View view2 = (View) aLambdaS70S0500000_52.l1;
            c1in4.getClass();
            C1INE c1ine = new C1INE(view2, lokiLayoutParams);
            view.addOnLayoutChangeListener(c1ine);
            ((InterfaceC1574920qyd) aLambdaS70S0500000_52.l0).saveLayoutChangeListener(view, c1ine);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.width == -2) {
                ((RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2).width = -2;
            } else {
                int width = view.getWidth();
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parentWidth = ");
                sb.append(width);
                sb.append(", ");
                sb.append("parentView lp width = ");
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    numValueOf = Integer.valueOf(layoutParams2.width);
                }
                sb.append(numValueOf);
                LokiLogger.LIZ("LokiLpGenerator", StringBuilderCache.release(sb));
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2;
                Integer processedOffsetLeft = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetLeft();
                Intrinsics.checkNotNull(processedOffsetLeft);
                int iLIZ = width - C2334051GHw.LIZ(processedOffsetLeft.intValue());
                Integer processedOffsetRight = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetRight();
                Intrinsics.checkNotNull(processedOffsetRight);
                layoutParams3.width = iLIZ + C2334051GHw.LIZ(processedOffsetRight.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0500000_52 aLambdaS70S0500000_52) {
        Object parent = ((View) aLambdaS70S0500000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            C1IN5 c1in5 = (C1IN5) aLambdaS70S0500000_52.l4;
            LokiLayoutParams lokiLayoutParams = (LokiLayoutParams) aLambdaS70S0500000_52.l3;
            View view2 = (View) aLambdaS70S0500000_52.l1;
            c1in5.getClass();
            C1INH c1inh = new C1INH(view2, lokiLayoutParams);
            view.addOnLayoutChangeListener(c1inh);
            ((InterfaceC1574920qyd) aLambdaS70S0500000_52.l0).saveLayoutChangeListener(view, c1inh);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height == -2) {
                ((RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2).height = -2;
            } else {
                int height = view.getHeight();
                Integer processedOffsetTop = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetTop();
                Intrinsics.checkNotNull(processedOffsetTop);
                int iLIZ = height - C2334051GHw.LIZ(processedOffsetTop.intValue());
                Integer processedOffsetBottom = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetBottom();
                Intrinsics.checkNotNull(processedOffsetBottom);
                int iLIZ2 = iLIZ + C2334051GHw.LIZ(processedOffsetBottom.intValue());
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("height = ");
                sb.append(iLIZ2);
                sb.append(", parent height = ");
                sb.append(height);
                LokiLogger.LIZ("LokiMatrixLpGenerator", StringBuilderCache.release(sb));
                ((RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2).height = iLIZ2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S0500000_52 aLambdaS70S0500000_52) {
        Object parent = ((View) aLambdaS70S0500000_52.l1).getParent();
        Integer numValueOf = null;
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            C1IN5 c1in5 = (C1IN5) aLambdaS70S0500000_52.l4;
            LokiLayoutParams lokiLayoutParams = (LokiLayoutParams) aLambdaS70S0500000_52.l3;
            View view2 = (View) aLambdaS70S0500000_52.l1;
            c1in5.getClass();
            C1INF c1inf = new C1INF(view2, lokiLayoutParams);
            view.addOnLayoutChangeListener(c1inf);
            ((InterfaceC1574920qyd) aLambdaS70S0500000_52.l0).saveLayoutChangeListener(view, c1inf);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.width == -2) {
                ((RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2).width = -2;
            } else {
                int width = view.getWidth();
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parentWidth = ");
                sb.append(width);
                sb.append(", ");
                sb.append("parentView lp width = ");
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    numValueOf = Integer.valueOf(layoutParams2.width);
                }
                sb.append(numValueOf);
                LokiLogger.LIZ("LokiMatrixLpGenerator", StringBuilderCache.release(sb));
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) aLambdaS70S0500000_52.l2;
                Integer processedOffsetLeft = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetLeft();
                Intrinsics.checkNotNull(processedOffsetLeft);
                int iLIZ = width - C2334051GHw.LIZ(processedOffsetLeft.intValue());
                Integer processedOffsetRight = ((LokiLayoutParams) aLambdaS70S0500000_52.l3).getProcessedOffsetRight();
                Intrinsics.checkNotNull(processedOffsetRight);
                layoutParams3.width = iLIZ + C2334051GHw.LIZ(processedOffsetRight.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0500000_52(C1IN5 c1in5, View view, LokiLayoutParams lokiLayoutParams, InterfaceC1574920qyd interfaceC1574920qyd, RelativeLayout.LayoutParams layoutParams, int i) {
        super(0);
        this.$t = i;
        this.l4 = c1in5;
        this.l1 = view;
        this.l3 = lokiLayoutParams;
        this.l0 = interfaceC1574920qyd;
        this.l2 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0500000_52(C1IN4 c1in4, View view, LokiLayoutParams lokiLayoutParams, InterfaceC1574920qyd interfaceC1574920qyd, RelativeLayout.LayoutParams layoutParams, int i) {
        super(0);
        this.$t = i;
        this.l4 = c1in4;
        this.l1 = view;
        this.l3 = lokiLayoutParams;
        this.l0 = interfaceC1574920qyd;
        this.l2 = layoutParams;
    }
}
