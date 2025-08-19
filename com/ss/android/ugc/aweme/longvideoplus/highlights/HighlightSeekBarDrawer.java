package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.AbstractC1681620tkj;
import X.C1172904bc;
import X.C1679780thl;
import X.C1692520u2J;
import X.C555070Lj4;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarDrawerPriority;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class HighlightSeekBarDrawer extends AbstractC1681620tkj {
    public final CustomizedUISeekBar LIZ;
    public final List<Float> LIZIZ;
    public final RectF LIZJ;
    public final Paint LIZLLL;
    public final Lazy LJ;
    public Aweme LJFF;
    public long LJI;

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.LONG_VIDEO_HIGHLIGHT.ordinal();
    }

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        Aweme aweme2 = this.LJFF;
        if (aweme2 == null || !aweme2.isCopyRightLongVideo() || (aweme = this.LJFF) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (list = episodeInfoStructNew.highlights) == null || !(!list.isEmpty()) || C1692520u2J.LIZIZ.LJ(this.LJFF)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighlightSeekBarDrawer(CustomizedUISeekBar seekBar) {
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        super(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new RectF();
        Paint paint = new Paint();
        paint.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
        this.LIZLLL = paint;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 601));
        this.LJ = lazy;
        C1679780thl c1679780thl = (C1679780thl) lazy.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.v) != null) {
            mutableLiveData.observeForever(new C1172904bc(new ALambdaS888S0100000_4(this, 543)));
        }
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
        Video video;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        long j;
        ((ArrayList) this.LIZIZ).clear();
        if (aweme != null && (video = aweme.getVideo()) != null) {
            int duration = video.getDuration();
            float f = duration;
            this.LJI = duration;
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null) {
                List<Float> list2 = this.LIZIZ;
                for (EpisodeHighlight episodeHighlight : list) {
                    if (episodeHighlight != null) {
                        j = episodeHighlight.startTimeMillis;
                    } else {
                        j = 0;
                    }
                    ((ArrayList) list2).add(Float.valueOf(j / f));
                }
            }
            this.LJFF = aweme;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x021b  */
    @Override // X.AbstractC1681620tkj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightSeekBarDrawer.LIZJ(android.graphics.Canvas):void");
    }
}
