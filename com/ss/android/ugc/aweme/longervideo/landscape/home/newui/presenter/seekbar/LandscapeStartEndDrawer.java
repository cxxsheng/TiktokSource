package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar;

import X.C23573095k;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeStartEndDrawer extends AbsSeekBarDrawer {
    public int nodePadding;
    public final Paint paint;
    public List<Float> position = new ArrayList();
    public final RectF rect = new RectF();
    public OSeekBar seekbar;

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void updateData(OSeekbarBean oSeekbarBean) {
    }

    public LandscapeStartEndDrawer() {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAlpha(31);
        this.paint = paint;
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
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        OSeekBar oSeekBar = this.seekbar;
        if (oSeekBar == null || oSeekBar.v) {
            return;
        }
        float fLIZIZ = C23573095k.LIZIZ(4) + this.nodePadding;
        float fLIZIZ2 = C23573095k.LIZIZ(4) + this.nodePadding;
        float f = fLIZIZ / 2.0f;
        int measuredWidth = (oSeekBar.getMeasuredWidth() - oSeekBar.getPaddingLeft()) - oSeekBar.getPaddingRight();
        float paddingTop = (oSeekBar.getPaddingTop() + (((oSeekBar.getMeasuredHeight() - oSeekBar.getPaddingTop()) - oSeekBar.getPaddingBottom()) / 2.0f)) - (fLIZIZ2 / 2.0f);
        float progress = oSeekBar.getProgress() / oSeekBar.getMax();
        Iterator<T> it = this.position.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            if (fFloatValue > 0.0f) {
                Paint paint = this.paint;
                if (fFloatValue < progress) {
                    i = 255;
                } else {
                    i = 31;
                }
                paint.setAlpha(i);
                float paddingLeft = oSeekBar.getPaddingLeft() + (fFloatValue * measuredWidth);
                this.rect.set(paddingLeft, paddingTop, paddingLeft + fLIZIZ, paddingTop + fLIZIZ2);
                canvas.drawRoundRect(this.rect, f, f, this.paint);
            }
        }
    }

    public final void markVideoStartEnd(float f, float f2, float f3) {
        this.position.clear();
        if (f3 <= 0.0f) {
            return;
        }
        if (f > 0.0f) {
            this.position.add(Float.valueOf(f / f3));
        }
        if (f2 > 0.0f) {
            this.position.add(Float.valueOf(f2 / f3));
        }
    }
}
