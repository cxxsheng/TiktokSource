package com.ss.android.ugc.aweme.o.oseekbar.view;

import android.graphics.Paint;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ChapterSeekBarDrawer extends AbsSeekBarDrawer {
    public String mEventType;
    public final Paint paint;
    public OSeekBar seekbar;
    public List<Float> chapterPosition = new ArrayList();
    public final RectF rect = new RectF();

    public final String getMEventType() {
        return this.mEventType;
    }

    public ChapterSeekBarDrawer() {
        Paint paint = new Paint();
        paint.setColor(ExtKt.LIZ(R.color.ConstTextInverse));
        this.paint = paint;
        this.mEventType = "";
    }

    public final void setMEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mEventType = str;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void attach(OSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.seekbar = seekBar;
        seekBar.getDrawers().add(this);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void updateData(OSeekbarBean oSeekbarBean) {
        List<? extends ChapterInfo> list;
        if (oSeekbarBean != null) {
            long j = oSeekbarBean.LIZ;
            if (j > 0) {
                this.chapterPosition.clear();
                if (oSeekbarBean != null && (list = oSeekbarBean.LIZIZ) != null) {
                    List<Float> list2 = this.chapterPosition;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        list2.add(Float.valueOf(((ChapterInfo) it.next()).timestamp / j));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0212  */
    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDraw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.oseekbar.view.ChapterSeekBarDrawer.onDraw(android.graphics.Canvas):void");
    }
}
