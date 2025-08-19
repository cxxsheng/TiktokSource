package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.AnonymousClass1454;
import X.C2337208z1;
import X.C869503Le;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class OSeekBarHighlightSeekBarDrawer extends AbsSeekBarDrawer {
    public Aweme mAweme;
    public String mEventType;
    public long mVideoDuration;
    public final Paint paint;
    public OSeekBar seekbar;
    public final C2337208z1 vm;
    public List<Float> highlightPosition = new ArrayList();
    public final RectF rect = new RectF();

    public final String getMEventType() {
        return this.mEventType;
    }

    public final C2337208z1 getVm() {
        return this.vm;
    }

    public final void setMEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mEventType = str;
    }

    public OSeekBarHighlightSeekBarDrawer(C2337208z1 c2337208z1) {
        this.vm = c2337208z1;
        Paint paint = new Paint();
        paint.setColor(ExtKt.LIZ(R.color.ConstTextInverse));
        this.paint = paint;
        this.mEventType = "";
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void attach(OSeekBar seekBar) {
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.seekbar = seekBar;
        seekBar.getDrawers().add(this);
        C2337208z1 c2337208z1 = this.vm;
        if (c2337208z1 != null && (mutableLiveData = c2337208z1.n) != null) {
            mutableLiveData.observeForever(new C869503Le(new ALambdaS885S0100000_1(this, 198)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateData(com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean r11) {
        /*
            r10 = this;
            if (r11 == 0) goto L64
            long r4 = r11.LIZ
            r2 = 0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L64
            java.util.List<java.lang.Float> r0 = r10.highlightPosition
            r0.clear()
            if (r11 == 0) goto L34
            java.util.List<com.ss.ugc.aweme.EpisodeHighlight> r0 = r11.LIZJ
            if (r0 == 0) goto L34
            java.util.List<java.lang.Float> r9 = r10.highlightPosition
            java.util.Iterator r8 = r0.iterator()
        L1b:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r8.next()
            com.ss.ugc.aweme.EpisodeHighlight r0 = (com.ss.ugc.aweme.EpisodeHighlight) r0
            long r6 = r0.startTimeMillis
            float r1 = (float) r6
            float r0 = (float) r4
            float r1 = r1 / r0
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            r9.add(r0)
            goto L1b
        L34:
            java.util.List<java.lang.Float> r0 = r10.highlightPosition
            boolean r0 = r0.isEmpty()
            r5 = 1
            r0 = r0 ^ 1
            r4 = 0
            if (r0 == 0) goto L62
            X.0u2J r1 = X.C1692520u2J.LIZIZ
            if (r11 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.LJ
        L46:
            boolean r0 = r1.LJ(r0)
            if (r0 != 0) goto L62
        L4c:
            r10.setEnable(r5)
            if (r11 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r11.LJFF
        L53:
            r10.mAweme = r4
            if (r11 == 0) goto L5d
            long r0 = r11.LIZ
            long r2 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
        L5d:
            r10.mVideoDuration = r2
            return
        L60:
            r0 = r4
            goto L46
        L62:
            r5 = 0
            goto L4c
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.highlights.OSeekBarHighlightSeekBarDrawer.updateData(com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean):void");
    }

    public final void videoDurationChange(long j) {
        Pair<List<EpisodeHighlight>, Long> pairLIZIZ = AnonymousClass1454.LIZIZ.LIZIZ(this.mAweme, this.mVideoDuration, j);
        if (pairLIZIZ != null) {
            this.highlightPosition.clear();
            List<EpisodeHighlight> first = pairLIZIZ.getFirst();
            List<Float> list = this.highlightPosition;
            Iterator<T> it = first.iterator();
            while (it.hasNext()) {
                list.add(Float.valueOf((((EpisodeHighlight) it.next()).startTimeMillis * 1.0f) / pairLIZIZ.getSecond().floatValue()));
            }
            this.mVideoDuration = pairLIZIZ.getSecond().longValue();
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.highlights.OSeekBarHighlightSeekBarDrawer.onDraw(android.graphics.Canvas):void");
    }
}
