package com.ss.android.ugc.aweme.ml.video.chapter.drawer;

import X.C1366190lXy;
import X.C2337208z1;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ChapterRepeatSeekBarDrawer extends AbsSeekBarDrawer {
    public OSeekbarBean data;
    public final float nodeWidth;
    public final Paint paint;
    public final Path path;
    public OSeekBar seekBar;
    public final C2337208z1 vm;

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void updateData(OSeekbarBean oSeekbarBean) {
        this.data = oSeekbarBean;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void attach(OSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.seekBar = seekBar;
        seekBar.getDrawers().add(0, this);
    }

    public ChapterRepeatSeekBarDrawer(C2337208z1 c2337208z1) {
        this.vm = c2337208z1;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.paint = paint;
        this.path = new Path();
        this.nodeWidth = ExtKt.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void onDraw(Canvas canvas) {
        OSeekBar oSeekBar;
        OSeekbarBean oSeekbarBean;
        String aid;
        C1366190lXy value;
        int i;
        boolean z;
        float f;
        float f2;
        Aweme aweme;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Triple<Aweme, Integer, Integer> tripleLIZ = ChapterService.Companion.get().LIZ();
        if (tripleLIZ != null && (oSeekBar = this.seekBar) != null && (oSeekbarBean = this.data) != null) {
            long j = oSeekbarBean.LIZ;
            C2337208z1 c2337208z1 = this.vm;
            if (c2337208z1 == null) {
                return;
            }
            String aid2 = tripleLIZ.getFirst().getAid();
            OSeekbarBean oSeekbarBean2 = this.data;
            if (oSeekbarBean2 != null && (aweme = oSeekbarBean2.LJ) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid) && (value = c2337208z1.d.getValue()) != null && (i = value.LIZ) >= 0) {
                long jIntValue = tripleLIZ.getSecond().intValue();
                long jIntValue2 = tripleLIZ.getThird().intValue();
                if (jIntValue2 < 0) {
                    z = true;
                    jIntValue2 = j;
                } else {
                    z = false;
                }
                int measuredWidth = (oSeekBar.getMeasuredWidth() - oSeekBar.getPaddingLeft()) - oSeekBar.getPaddingRight();
                int measuredHeight = (oSeekBar.getMeasuredHeight() - oSeekBar.getPaddingTop()) - oSeekBar.getPaddingBottom();
                float f3 = j;
                float f4 = measuredWidth;
                float f5 = (jIntValue / f3) * f4;
                float f6 = 2;
                float paddingLeft = (oSeekBar.getPaddingLeft() + f5) - (this.nodeWidth / f6);
                float paddingTop = oSeekBar.getPaddingTop();
                float paddingLeft2 = oSeekBar.getPaddingLeft();
                long j2 = i;
                if (j2 > jIntValue2) {
                    f = jIntValue2;
                } else {
                    f = i;
                }
                float f7 = paddingLeft2 + ((f / f3) * f4);
                float f8 = 0.0f;
                if (j2 > jIntValue2 && !z) {
                    f2 = this.nodeWidth / f6;
                } else {
                    f2 = 0.0f;
                }
                float f9 = f2 + f7;
                float f10 = measuredHeight + paddingTop;
                this.paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
                if (j2 > jIntValue) {
                    canvas2 = canvas2;
                    canvas2.drawRect(paddingLeft, paddingTop, f9, f10, this.paint);
                }
                float paddingLeft3 = oSeekBar.getPaddingLeft() + f5;
                float paddingLeft4 = oSeekBar.getPaddingLeft() + ((jIntValue2 / f3) * f4);
                if (!z) {
                    f8 = this.nodeWidth / f6;
                }
                float f11 = paddingLeft4 + f8;
                this.paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                if (z) {
                    this.path.reset();
                    this.path.moveTo(paddingLeft3, paddingTop);
                    this.path.lineTo(paddingLeft3, f10);
                    float f12 = measuredHeight / 2;
                    float f13 = f11 - f12;
                    this.path.lineTo(f13, f10);
                    this.path.quadTo(f11, f10, f11, f10 - f12);
                    this.path.quadTo(f11, paddingTop, f13, paddingTop);
                    this.path.lineTo(paddingLeft3, paddingTop);
                    this.path.close();
                    canvas2.drawPath(this.path, this.paint);
                    return;
                }
                canvas2.drawRect(paddingLeft3, paddingTop, f11, f10, this.paint);
            }
        }
    }
}
