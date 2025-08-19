package com.ss.android.ugc.aweme.feed.ui.seekbar.ui;

import X.C1692520u2J;
import X.C23573095k;
import X.C555070Lj4;
import X.InterfaceC1399450mPc;
import X.InterfaceC1665600tKt;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarChapterEnhanceAB;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LVHighlightStoryProgressBarDrawer implements InterfaceC1665600tKt {
    public final InterfaceC1399450mPc LIZ;
    public final List<Float> LIZIZ;
    public final RectF LIZJ;
    public final Paint LIZLLL;
    public final Lazy LJ;
    public Aweme LJFF;

    @Override // X.InterfaceC1665600tKt
    public final Boolean enable() {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        Aweme aweme2 = this.LJFF;
        boolean z = false;
        if (aweme2 != null && aweme2.isCopyRightLongVideo() && (aweme = this.LJFF) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null && (!list.isEmpty()) && !C1692520u2J.LIZIZ.LJ(this.LJFF)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public LVHighlightStoryProgressBarDrawer(InterfaceC1399450mPc progressBar) {
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        this.LIZ = progressBar;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new RectF();
        Paint paint = new Paint();
        paint.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
        this.LIZLLL = paint;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 344));
        progressBar.setProgressDrawer(this);
    }

    @Override // X.InterfaceC1665600tKt
    public final void LIZIZ(Aweme aweme) {
        Video video;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        long j;
        ((ArrayList) this.LIZIZ).clear();
        if (aweme != null && (video = aweme.getVideo()) != null) {
            float duration = video.getDuration();
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null) {
                List<Float> list2 = this.LIZIZ;
                for (EpisodeHighlight episodeHighlight : list) {
                    if (episodeHighlight != null) {
                        j = episodeHighlight.startTimeMillis;
                    } else {
                        j = 0;
                    }
                    list2.add(Float.valueOf(j / duration));
                }
            }
            this.LJFF = aweme;
        }
    }

    @Override // X.InterfaceC1665600tKt
    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (SeekBarChapterEnhanceAB.LIZ()) {
            float fLIZIZ = C23573095k.LIZIZ(2);
            float fLIZIZ2 = C23573095k.LIZIZ(3);
            View view = this.LIZ.getView();
            int measuredWidth = (view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight();
            this.LIZLLL.setAlpha(86);
            float paddingTop = this.LIZ.getView().getPaddingTop() + this.LIZ.getHorizontalMarginTop();
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                float fFloatValue = ((Number) it.next()).floatValue();
                if (fFloatValue >= 0.0f) {
                    float paddingLeft = (this.LIZ.getView().getPaddingLeft() + (fFloatValue * measuredWidth)) - (fLIZIZ / 2);
                    this.LIZJ.set(paddingLeft, paddingTop, paddingLeft + fLIZIZ, paddingTop + fLIZIZ2);
                    canvas.drawRoundRect(this.LIZJ, 0.0f, 0.0f, this.LIZLLL);
                }
            }
            return;
        }
        float fLIZIZ3 = C23573095k.LIZIZ(2);
        float fLIZIZ4 = C23573095k.LIZIZ(3);
        float fLIZIZ5 = C23573095k.LIZIZ(2);
        View view2 = this.LIZ.getView();
        int measuredWidth2 = (view2.getMeasuredWidth() - view2.getPaddingLeft()) - view2.getPaddingRight();
        this.LIZLLL.setAlpha(76);
        float paddingTop2 = this.LIZ.getView().getPaddingTop() + this.LIZ.getHorizontalMarginTop();
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        while (it2.hasNext()) {
            float fFloatValue2 = ((Number) it2.next()).floatValue();
            if (fFloatValue2 >= 0.0f) {
                float paddingLeft2 = (this.LIZ.getView().getPaddingLeft() + (fFloatValue2 * measuredWidth2)) - (fLIZIZ3 / 2);
                this.LIZJ.set(paddingLeft2, paddingTop2, paddingLeft2 + fLIZIZ3, paddingTop2 + fLIZIZ4);
                canvas.drawRoundRect(this.LIZJ, fLIZIZ5, fLIZIZ5, this.LIZLLL);
            }
        }
    }
}
