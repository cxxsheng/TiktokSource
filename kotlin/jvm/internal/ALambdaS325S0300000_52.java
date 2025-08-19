package kotlin.jvm.internal;

import X.C03ZF;
import X.C1519230pWo;
import X.C1I10;
import X.C2334051GHw;
import X.C930303da;
import android.content.Context;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.controller.DuxBreakPointController;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.common.securitylock.CJSecurityLock;
import com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockScene;
import com.bytedance.ttcjpaysdk.code.common.securitylock.api.ICJSecurityLockCallback;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailBottomPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class ALambdaS325S0300000_52 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS325S0300000_52 aLambdaS325S0300000_52) {
        final View view = (View) aLambdaS325S0300000_52.l1;
        final DuxBreakPointController duxBreakPointController = (DuxBreakPointController) aLambdaS325S0300000_52.l2;
        final BreakPointConfig breakPointConfig = (BreakPointConfig) aLambdaS325S0300000_52.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1HnJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxBreakPointController duxBreakPointController2 = duxBreakPointController;
                int i = breakPointConfig.LIZJ;
                View view2 = view;
                duxBreakPointController2.LJFF(i, view2.getRight() - view.getLeft(), view.getBottom() - view.getTop(), view2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS325S0300000_52 aLambdaS325S0300000_52) {
        ((NextLiveData) aLambdaS325S0300000_52.l0).removeObserver((DuxBreakPointController) aLambdaS325S0300000_52.l2);
        C1I10.LJIILJJIL(null, (View) aLambdaS325S0300000_52.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS325S0300000_52 aLambdaS325S0300000_52) {
        CJSecurityLock.b.ensureSecurityLockPassed((Context) aLambdaS325S0300000_52.l1, (CJSecurityLockScene) aLambdaS325S0300000_52.l0, (ICJSecurityLockCallback) aLambdaS325S0300000_52.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS325S0300000_52 aLambdaS325S0300000_52) {
        ((NearbyUgcDetailBottomPresenter) aLambdaS325S0300000_52.l2).U((NearbyHotRankPoiStruct) aLambdaS325S0300000_52.l1, (Aweme) aLambdaS325S0300000_52.l0);
        DuxTextView duxTextView = ((NearbyUgcDetailBottomPresenter) aLambdaS325S0300000_52.l2).i;
        if (duxTextView != null) {
            C03ZF.LIZ(duxTextView, false, 350L, false, null, null, 28);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS325S0300000_52 aLambdaS325S0300000_52) {
        View view = (View) aLambdaS325S0300000_52.l1;
        if (view != null) {
            view.setBackground(((BaseCachedShadowProcessor) aLambdaS325S0300000_52.l2).LIZ);
        }
        View view2 = (View) aLambdaS325S0300000_52.l1;
        if (view2 != null) {
            int iLIZLLL = ((BaseCachedShadowProcessor) aLambdaS325S0300000_52.l2).LIZLLL();
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iLIZLLL;
            }
        }
        View view3 = (View) aLambdaS325S0300000_52.l1;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = (View) aLambdaS325S0300000_52.l1;
        if (view4 != null) {
            view4.requestLayout();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[PHI: r1
      0x0028: PHI (r1v1 androidx.lifecycle.LifecycleOwner) = (r1v0 androidx.lifecycle.LifecycleOwner), (r1v3 androidx.lifecycle.LifecycleOwner) binds: [B:3:0x000d, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS325S0300000_52 r3) {
        /*
            com.bytedance.dux.common.live_data.NextLiveData r2 = new com.bytedance.dux.common.live_data.NextLiveData
            r2.<init>()
            java.lang.Object r0 = r3.l1
            android.view.View r0 = (android.view.View) r0
            androidx.lifecycle.LifecycleOwner r1 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r0)
            if (r1 != 0) goto L28
            java.lang.Object r0 = r3.l0
            com.bytedance.dux.window.bean.BreakPointConfig r0 = (com.bytedance.dux.window.bean.BreakPointConfig) r0
            androidx.lifecycle.LifecycleOwner r1 = r0.LIZIZ
            if (r1 != 0) goto L26
            android.view.View r0 = r0.LIZ
            r1 = 0
            if (r0 == 0) goto L20
            android.content.Context r1 = r0.getContext()
        L20:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L39
            androidx.core.app.ComponentActivity r1 = (androidx.core.app.ComponentActivity) r1
        L26:
            if (r1 == 0) goto L39
        L28:
            java.lang.Object r0 = r3.l2
            com.bytedance.dux.window.controller.DuxBreakPointController r0 = (com.bytedance.dux.window.controller.DuxBreakPointController) r0
            r2.observe(r1, r0)
        L2f:
            java.lang.Object r0 = r3.l1
            android.view.View r0 = (android.view.View) r0
            X.C1I10.LJIILJJIL(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            java.lang.Object r0 = r3.l2
            com.bytedance.dux.window.controller.DuxBreakPointController r0 = (com.bytedance.dux.window.controller.DuxBreakPointController) r0
            r2.observeForever(r0)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS325S0300000_52.invoke$1(kotlin.jvm.internal.ALambdaS325S0300000_52):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS325S0300000_52 aLambdaS325S0300000_52) {
        int iLIZ;
        int iLIZ2;
        Object parent = ((View) aLambdaS325S0300000_52.l1).getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            Matrix matrix = new Matrix();
            C2334051GHw.LJFF((View) aLambdaS325S0300000_52.l0, view, matrix);
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            matrix.mapPoints(fArr, new float[]{0.0f, 0.0f});
            matrix.mapPoints(fArr2, new float[]{((View) aLambdaS325S0300000_52.l0).getWidth(), ((View) aLambdaS325S0300000_52.l0).getHeight()});
            int width = view.getWidth();
            ViewGroup.LayoutParams layoutParams = ((View) aLambdaS325S0300000_52.l1).getLayoutParams();
            if (layoutParams != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (((LokiLayoutParams) aLambdaS325S0300000_52.l2).getRightToLeftOf() != null) {
                    int i = width - ((int) fArr[0]);
                    Integer processedOffsetRight = ((LokiLayoutParams) aLambdaS325S0300000_52.l2).getProcessedOffsetRight();
                    if (processedOffsetRight != null) {
                        iLIZ2 = C2334051GHw.LIZ(processedOffsetRight.intValue());
                    } else {
                        iLIZ2 = 0;
                    }
                    layoutParams2.rightMargin = i - iLIZ2;
                } else if (((LokiLayoutParams) aLambdaS325S0300000_52.l2).getRightToRightOf() != null) {
                    int i2 = width - ((int) fArr2[0]);
                    Integer processedOffsetRight2 = ((LokiLayoutParams) aLambdaS325S0300000_52.l2).getProcessedOffsetRight();
                    if (processedOffsetRight2 != null) {
                        iLIZ = C2334051GHw.LIZ(processedOffsetRight2.intValue());
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams2.rightMargin = i2 - iLIZ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rightAnchorMatrix: ");
                sb.append(matrix);
                sb.append(", ");
                sb.append("rightAnchorLTPoint: ");
                String string = Arrays.toString(fArr);
                Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
                sb.append(string);
                sb.append(", ");
                sb.append("rightAnchorRBPoint: ");
                String string2 = Arrays.toString(fArr2);
                Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
                sb.append(string2);
                C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiMatrixLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(((View) aLambdaS325S0300000_52.l0).hashCode())), TuplesKt.to("state", "initial state"), TuplesKt.to("rightToLeftOf", String.valueOf(((LokiLayoutParams) aLambdaS325S0300000_52.l2).getRightToLeftOf())), TuplesKt.to("rightToRightOf", String.valueOf(((LokiLayoutParams) aLambdaS325S0300000_52.l2).getRightToRightOf())), TuplesKt.to("msg", StringBuilderCache.release(sb))));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS325S0300000_52(Context context, CJSecurityLockScene cJSecurityLockScene, ICJSecurityLockCallback iCJSecurityLockCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = cJSecurityLockScene;
        this.l2 = iCJSecurityLockCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS325S0300000_52(View view, View view2, LokiLayoutParams lokiLayoutParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = view2;
        this.l2 = lokiLayoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS325S0300000_52(View view, DuxBreakPointController duxBreakPointController, BreakPointConfig breakPointConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = duxBreakPointController;
        this.l0 = breakPointConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS325S0300000_52(View view, BaseCachedShadowProcessor baseCachedShadowProcessor, C930303da c930303da, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = baseCachedShadowProcessor;
        this.l0 = c930303da;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS325S0300000_52(View view, BreakPointConfig breakPointConfig, DuxBreakPointController duxBreakPointController, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = breakPointConfig;
        this.l2 = duxBreakPointController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS325S0300000_52(NextLiveData nextLiveData, NextLiveData<BreakPointUpdate> nextLiveData2, DuxBreakPointController duxBreakPointController, View view) {
        super(0);
        this.$t = view;
        this.l0 = nextLiveData;
        this.l2 = nextLiveData2;
        this.l1 = duxBreakPointController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS325S0300000_52(NearbyUgcDetailBottomPresenter nearbyUgcDetailBottomPresenter, NearbyHotRankPoiStruct nearbyHotRankPoiStruct, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = nearbyUgcDetailBottomPresenter;
        this.l1 = nearbyHotRankPoiStruct;
        this.l0 = aweme;
    }
}
