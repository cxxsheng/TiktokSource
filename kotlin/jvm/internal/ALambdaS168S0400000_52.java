package kotlin.jvm.internal;

import X.C0FRQ;
import X.C1519230pWo;
import X.C1IOX;
import X.C2334051GHw;
import X.C2355511H2k;
import X.C2386671IOg;
import X.C2386681IOh;
import X.C2386831IOw;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.compose.runtime.ComposerImpl;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes49.dex */
public class ALambdaS168S0400000_52 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        ComposerImpl composerImpl = (ComposerImpl) aLambdaS168S0400000_52.l3;
        C2386671IOg c2386671IOg = composerImpl.LJJIL;
        C1IOX c1iox = (C1IOX) aLambdaS168S0400000_52.l0;
        C2386681IOh c2386681IOh = (C2386681IOh) aLambdaS168S0400000_52.l1;
        C2386831IOw c2386831IOw = (C2386831IOw) aLambdaS168S0400000_52.l2;
        C1IOX c1iox2 = c2386671IOg.LIZIZ;
        try {
            c2386671IOg.LIZIZ = c1iox;
            C2386681IOh c2386681IOh2 = composerImpl.LJJIJ;
            int[] iArr = composerImpl.LJIILJJIL;
            C2355511H2k<C0FRQ> c2355511H2k = composerImpl.LJIJJLI;
            composerImpl.LJIILJJIL = null;
            composerImpl.LJIJJLI = null;
            try {
                composerImpl.LJJIJ = c2386681IOh;
                boolean z = c2386671IOg.LJ;
                try {
                    c2386671IOg.LJ = false;
                    composerImpl.LJJJLZIJ(c2386831IOw.LIZ, c2386831IOw.LJI, c2386831IOw.LIZIZ);
                    c2386671IOg.LIZIZ = c1iox2;
                    return Unit.INSTANCE;
                } finally {
                    c2386671IOg.LJ = z;
                }
            } finally {
                composerImpl.LJJIJ = c2386681IOh2;
                composerImpl.LJIILJJIL = iArr;
                composerImpl.LJIJJLI = c2355511H2k;
            }
        } catch (Throwable th) {
            c2386671IOg.LIZIZ = c1iox2;
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Rect rectLIZIZ = C2334051GHw.LIZIZ((View) aLambdaS168S0400000_52.l0);
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Rect rectLIZIZ2 = C2334051GHw.LIZIZ(view);
            int i = rectLIZIZ.top;
            int i2 = rectLIZIZ2.top;
            int i3 = i - i2;
            int i4 = rectLIZIZ.bottom - i2;
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToTopOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                Integer processedOffsetTop = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetTop();
                if (processedOffsetTop != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetTop.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.topMargin = i3 + iLIZ2;
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                Integer processedOffsetTop2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetTop();
                if (processedOffsetTop2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetTop2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.topMargin = i4 + iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rectOfParent ");
            sb.append(rectLIZIZ2);
            sb.append(", rectOfAnchor ");
            sb.append(rectLIZIZ);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("topToTopOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToTopOf())), TuplesKt.to("topToBottomOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToBottomOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Rect rectLIZIZ = C2334051GHw.LIZIZ((View) aLambdaS168S0400000_52.l0);
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Rect rectLIZIZ2 = C2334051GHw.LIZIZ(view);
            int i = rectLIZIZ.left;
            int i2 = rectLIZIZ2.left;
            int i3 = i - i2;
            int i4 = rectLIZIZ.right - i2;
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToLeftOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                Integer processedOffsetLeft = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetLeft();
                if (processedOffsetLeft != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetLeft.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.leftMargin = i3 + iLIZ2;
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                Integer processedOffsetLeft2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetLeft();
                if (processedOffsetLeft2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetLeft2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.leftMargin = i4 + iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rectOfParent ");
            sb.append(rectLIZIZ2);
            sb.append(", rectOfAnchor ");
            sb.append(rectLIZIZ);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("leftToLeftOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToLeftOf())), TuplesKt.to("leftToRightOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToRightOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Rect rectLIZIZ = C2334051GHw.LIZIZ((View) aLambdaS168S0400000_52.l0);
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (parent != null) {
            Rect rectLIZIZ2 = C2334051GHw.LIZIZ((View) parent);
            int iWidth = rectLIZIZ2.width();
            int i = rectLIZIZ.left;
            int i2 = rectLIZIZ2.left;
            int i3 = i - i2;
            int i4 = rectLIZIZ.right - i2;
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getRightToRightOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i5 = iWidth - i4;
                Integer processedOffsetRight = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetRight();
                if (processedOffsetRight != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetRight.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.rightMargin = i5 - iLIZ2;
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i6 = iWidth - i3;
                Integer processedOffsetRight2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetRight();
                if (processedOffsetRight2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetRight2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.rightMargin = i6 - iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rectOfParent ");
            sb.append(rectLIZIZ2);
            sb.append(", rectOfAnchor ");
            sb.append(rectLIZIZ);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("rightToLeftOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getRightToLeftOf())), TuplesKt.to("rightToRightOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getRightToRightOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Rect rectLIZIZ = C2334051GHw.LIZIZ((View) aLambdaS168S0400000_52.l0);
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Rect rectLIZIZ2 = C2334051GHw.LIZIZ(view);
            int i = rectLIZIZ.top;
            int i2 = rectLIZIZ2.top;
            int i3 = i - i2;
            int i4 = rectLIZIZ.bottom - i2;
            int iHeight = rectLIZIZ2.height();
            if (((View) aLambdaS168S0400000_52.l1).getParent() == null) {
                Lazy lazy = LokiLogger.LIZ;
                LokiLogger.LIZIZ("LokiLpGenerator", "container has not been added to parent", null);
            } else {
                Lazy lazy2 = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parent's height = ");
                sb.append(iHeight);
                sb.append(", anchorView rect is ");
                sb.append(rectLIZIZ);
                LokiLogger.LIZ("LokiLpGenerator", StringBuilderCache.release(sb));
            }
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToTopOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i5 = iHeight - i3;
                Integer processedOffsetBottom = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetBottom();
                if (processedOffsetBottom != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetBottom.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.bottomMargin = i5 - iLIZ2;
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i6 = iHeight - i4;
                Integer processedOffsetBottom2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetBottom();
                if (processedOffsetBottom2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetBottom2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.bottomMargin = i6 - iLIZ;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rectOfParent ");
            sb2.append(rectLIZIZ2);
            sb2.append(", rectOfAnchor ");
            sb2.append(rectLIZIZ);
            sb2.append(", containerParentHeight ");
            sb2.append(iHeight);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("bottomToTopOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToTopOf())), TuplesKt.to("bottomToBottomOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToBottomOf())), TuplesKt.to("msg", StringBuilderCache.release(sb2))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Matrix matrix = new Matrix();
            C2334051GHw.LJFF((View) aLambdaS168S0400000_52.l0, view, matrix);
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            matrix.mapPoints(fArr, new float[]{0.0f, 0.0f});
            matrix.mapPoints(fArr2, new float[]{((View) aLambdaS168S0400000_52.l0).getWidth(), ((View) aLambdaS168S0400000_52.l0).getHeight()});
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToTopOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i = (int) fArr[1];
                Integer processedOffsetTop = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetTop();
                if (processedOffsetTop != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetTop.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.topMargin = i + iLIZ2;
            } else if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToBottomOf() != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i2 = (int) fArr2[1];
                Integer processedOffsetTop2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetTop();
                if (processedOffsetTop2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetTop2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.topMargin = i2 + iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topAnchorMatrix: ");
            sb.append(matrix);
            sb.append(", ");
            sb.append("topAnchorLTPoint: ");
            String string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            sb.append(", ");
            sb.append("topAnchorRBPoint: ");
            String string2 = Arrays.toString(fArr2);
            Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
            sb.append(string2);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiMatrixLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("topToTopOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToTopOf())), TuplesKt.to("topToBottomOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getTopToBottomOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Matrix matrix = new Matrix();
            C2334051GHw.LJFF((View) aLambdaS168S0400000_52.l0, view, matrix);
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            matrix.mapPoints(fArr, new float[]{0.0f, 0.0f});
            matrix.mapPoints(fArr2, new float[]{((View) aLambdaS168S0400000_52.l0).getWidth(), ((View) aLambdaS168S0400000_52.l0).getHeight()});
            int height = view.getHeight();
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToTopOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i = height - ((int) fArr[1]);
                Integer processedOffsetBottom = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetBottom();
                if (processedOffsetBottom != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetBottom.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.bottomMargin = i - iLIZ2;
            } else if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToBottomOf() != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i2 = height - ((int) fArr2[1]);
                Integer processedOffsetBottom2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetBottom();
                if (processedOffsetBottom2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetBottom2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.bottomMargin = i2 - iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bottomAnchorMatrix: ");
            sb.append(matrix);
            sb.append(", ");
            sb.append("bottomAnchorLTPoint: ");
            String string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            sb.append(", ");
            sb.append("bottomAnchorRBPoint: ");
            String string2 = Arrays.toString(fArr2);
            Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
            sb.append(string2);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiMatrixLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("bottomToTopOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToTopOf())), TuplesKt.to("bottomToBottomOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getBottomToBottomOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS168S0400000_52 aLambdaS168S0400000_52) {
        int iLIZ;
        int iLIZ2;
        Object parent = ((View) aLambdaS168S0400000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Matrix matrix = new Matrix();
            C2334051GHw.LJFF((View) aLambdaS168S0400000_52.l0, view, matrix);
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            matrix.mapPoints(fArr, new float[]{0.0f, 0.0f});
            matrix.mapPoints(fArr2, new float[]{((View) aLambdaS168S0400000_52.l0).getWidth(), ((View) aLambdaS168S0400000_52.l0).getHeight()});
            if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToLeftOf() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i = (int) fArr[0];
                Integer processedOffsetLeft = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetLeft();
                if (processedOffsetLeft != null) {
                    iLIZ2 = C2334051GHw.LIZ(processedOffsetLeft.intValue());
                } else {
                    iLIZ2 = 0;
                }
                layoutParams.leftMargin = i + iLIZ2;
            } else if (((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToRightOf() != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) aLambdaS168S0400000_52.l2;
                int i2 = (int) fArr2[0];
                Integer processedOffsetLeft2 = ((LokiLayoutParams) aLambdaS168S0400000_52.l3).getProcessedOffsetLeft();
                if (processedOffsetLeft2 != null) {
                    iLIZ = C2334051GHw.LIZ(processedOffsetLeft2.intValue());
                } else {
                    iLIZ = 0;
                }
                layoutParams2.leftMargin = i2 + iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("leftAnchorMatrix: ");
            sb.append(matrix);
            sb.append(" \n ");
            sb.append("leftAnchorLTPoint: ");
            String string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            sb.append(", ");
            sb.append("leftAnchorRBPoint: ");
            String string2 = Arrays.toString(fArr2);
            Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
            sb.append(string2);
            C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiMatrixLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS168S0400000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("leftToLeftOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToLeftOf())), TuplesKt.to("leftToRightOf", String.valueOf(((LokiLayoutParams) aLambdaS168S0400000_52.l3).getLeftToRightOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S0400000_52(ComposerImpl composerImpl, C1IOX c1iox, C2386681IOh c2386681IOh, C2386831IOw c2386831IOw, int i) {
        super(0);
        this.$t = i;
        this.l3 = composerImpl;
        this.l0 = c1iox;
        this.l1 = c2386681IOh;
        this.l2 = c2386831IOw;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS168S0400000_52(android.view.View r3, android.view.View r4, com.bytedance.ies.android.loki_api.model.LokiLayoutParams r5, android.widget.RelativeLayout.LayoutParams r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 1: goto L13;
                case 2: goto L13;
                case 3: goto L13;
                case 4: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l3 = r5
            r1.l2 = r6
            r0 = 0
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l3 = r5
            r1.l2 = r6
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS168S0400000_52.<init>(android.view.View, android.view.View, com.bytedance.ies.android.loki_api.model.LokiLayoutParams, android.widget.RelativeLayout$LayoutParams, int):void");
    }
}
