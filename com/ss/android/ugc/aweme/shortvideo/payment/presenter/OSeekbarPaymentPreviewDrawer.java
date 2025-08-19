package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C1399420mPZ;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class OSeekbarPaymentPreviewDrawer extends AbsSeekBarDrawer {
    public final Paint paint;
    public int previewEndTime;
    public final RectF rect = new RectF();
    public OSeekBar seekbar;

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void updateData(OSeekbarBean oSeekbarBean) {
    }

    public final int getPreviewEndTime() {
        return this.previewEndTime;
    }

    public OSeekbarPaymentPreviewDrawer() {
        Paint paint = new Paint();
        paint.setColor(ExtKt.LIZ(R.color.Secondary));
        this.paint = paint;
        this.previewEndTime = -1;
    }

    public final void setPreviewEndTime(int i) {
        this.previewEndTime = i;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void attach(OSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.seekbar = seekBar;
        List<AbsSeekBarDrawer> drawers = seekBar.getDrawers();
        if (drawers != null) {
            drawers.add(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void onDraw(Canvas canvas) {
        OSeekBar oSeekBar;
        int iRoundToInt;
        int iRoundToInt2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!getEnable() || this.previewEndTime < 0 || (oSeekBar = this.seekbar) == null) {
            return;
        }
        int measuredWidth = (oSeekBar.getMeasuredWidth() - oSeekBar.getPaddingLeft()) - oSeekBar.getPaddingRight();
        int measuredHeight = (oSeekBar.getMeasuredHeight() - oSeekBar.getPaddingTop()) - oSeekBar.getPaddingBottom();
        int i = C1399420mPZ.LIZ[oSeekBar.getState().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                float f = 6;
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else {
            float f2 = 4;
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        float f3 = iRoundToInt;
        float f4 = f3 / 2.0f;
        float paddingTop = oSeekBar.getPaddingTop() + (measuredHeight / 2.0f);
        float f5 = iRoundToInt2;
        float f6 = paddingTop - (f5 / 2.0f);
        int i2 = this.previewEndTime;
        if (i2 > 0) {
            float paddingLeft = (oSeekBar.getPaddingLeft() + ((i2 / oSeekBar.getMax()) * measuredWidth)) - (iRoundToInt / 2);
            this.rect.set(paddingLeft, f6, f3 + paddingLeft, f5 + f6);
            canvas.drawRoundRect(this.rect, f4, f4, this.paint);
        }
    }
}
