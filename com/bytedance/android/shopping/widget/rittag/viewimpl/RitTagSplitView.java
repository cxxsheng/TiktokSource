package com.bytedance.android.shopping.widget.rittag.viewimpl;

import X.C0XNL;
import X.C612010Nsi;
import X.InterfaceC611630Ns6;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.rittag.RitTagPart;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class RitTagSplitView extends View implements InterfaceC611630Ns6 {
    public static final /* synthetic */ int f = 0;
    public RitTagUI.RitTagUIItem.SplitItem.SplitStyle a;
    public int b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC611630Ns6
    public final View view() {
        return this;
    }

    private final Paint getDashPaint() {
        return (Paint) this.c.getValue();
    }

    private final Paint getPointPaint() {
        return (Paint) this.d.getValue();
    }

    public final int getDefaultStrokeSize() {
        return ((Number) this.e.getValue()).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RitTagSplitView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = RitTagUI.RitTagUIItem.SplitItem.SplitStyle.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 548));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(450));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(449));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.rittag.viewimpl.RitTagSplitView", "com_bytedance_android_shopping_widget_rittag_viewimpl_RitTagSplitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = C612010Nsi.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        getPointPaint().setColor(this.b);
                        getPointPaint().setStrokeWidth(getWidth() / 2.0f);
                        canvas.drawPoint(getWidth() / 2.0f, getHeight() / 2.0f, getPointPaint());
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                getDashPaint().setColor(this.b);
                float paddingTop = getPaddingTop();
                float height = getHeight() - paddingTop;
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(getHeight() / 4, 2);
                float width = getWidth() / 2.0f;
                float f2 = iCoerceAtLeast;
                int i2 = iCoerceAtLeast / 2;
                canvas.drawLine(width, paddingTop, width, paddingTop + ((int) ((0.7f * f2) / 2.0f)), getDashPaint());
                for (float f3 = paddingTop + r2 + i2; f3 < height; f3 += f2) {
                    canvas.drawLine(width, f3, width, f3 + i2, getDashPaint());
                }
                float defaultStrokeSize = height - getDefaultStrokeSize();
                canvas.drawLine(width, defaultStrokeSize, width, defaultStrokeSize + getDefaultStrokeSize(), getDashPaint());
                return;
            }
            canvas.drawColor(this.b);
            return;
        }
        canvas.drawColor(0);
    }

    @Override // X.InterfaceC611630Ns6
    public final void LJIIIIZZ(RitTagUI.RitTagUIItem item, RitTagPart part) {
        RitTagUI.RitTagUIItem.SplitItem.SplitStyle splitStyle;
        String color;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(part, "part");
        RitTagUI.RitTagUIItem.SplitItem split = item.getSplit();
        if (split == null || (splitStyle = split.getSplitStyle()) == null) {
            splitStyle = RitTagUI.RitTagUIItem.SplitItem.SplitStyle.NONE;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        RitTagUI.RitTagUIItem.SplitItem split2 = item.getSplit();
        if (split2 != null) {
            color = split2.getColor();
        } else {
            color = null;
        }
        eCColorUtils.getClass();
        int iLIZ = ECColorUtils.LIZ(color, 0);
        if (this.a == splitStyle && this.b == iLIZ) {
            return;
        }
        this.a = splitStyle;
        this.b = iLIZ;
        invalidate();
    }
}
