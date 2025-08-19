package com.ss.android.ugc.aweme.feed.ui.seekbar.ext;

import X.AbstractC1681620tkj;
import X.C0W41;
import X.C1399470mPe;
import X.C1679780thl;
import X.C1IUN;
import X.C23573095k;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ChapterSeekBarDrawer extends AbstractC1681620tkj {
    public final CustomizedUISeekBar LIZ;
    public final List<Float> LIZIZ;
    public final RectF LIZJ;
    public final Paint LIZLLL;
    public final Path LJ;
    public String LJFF;
    public boolean LJI;
    public int LJII;
    public Aweme LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public final int LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.CHAPTER.ordinal();
    }

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        C1679780thl c1679780thl;
        if ((this.LJI && C1IUN.LIZJ.d(this.LJFF)) || (c1679780thl = (C1679780thl) this.LJIILJJIL.getValue()) == null || !c1679780thl.d) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterSeekBarDrawer(CustomizedUISeekBar seekBar) {
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData;
        super(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new RectF();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.LIZLLL = paint;
        this.LJ = new Path();
        this.LJFF = "";
        this.LJII = -1;
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDD99");
        float fLIZIZ = C23573095k.LIZIZ(4);
        this.LJIIL = fLIZIZ;
        this.LJIILIIL = fLIZIZ / 2.0f;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 267));
        this.LJIILJJIL = lazy;
        C1679780thl c1679780thl = (C1679780thl) lazy.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        this.LJI = C0W41.LIZ(value);
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
        Video video;
        int i;
        ((ArrayList) this.LIZIZ).clear();
        this.LJIIIIZZ = aweme;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            this.LJII = video.getDuration();
            List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
            if (moreChapterList != null) {
                List<Float> list = this.LIZIZ;
                for (ChapterInfo chapterInfo : moreChapterList) {
                    if (chapterInfo != null) {
                        i = chapterInfo.timestamp;
                    } else {
                        i = 0;
                    }
                    ((ArrayList) list).add(Float.valueOf(i / this.LJII));
                }
            }
            this.LJI = C0W41.LIZ(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x04db  */
    @Override // X.AbstractC1681620tkj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.graphics.Canvas r24) {
        /*
            Method dump skipped, instructions count: 1450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.ext.ChapterSeekBarDrawer.LIZJ(android.graphics.Canvas):void");
    }

    public final float LJ(float f, float f2) {
        float fMax;
        float fLIZIZ;
        int i = C1399470mPe.LIZ[this.LIZ.getState().ordinal()];
        if (i != 2) {
            if (i != 3) {
                return f2;
            }
            fMax = C23573095k.LIZIZ(2);
            fLIZIZ = Math.max(f2 - C23573095k.LIZIZ(4), C23573095k.LIZIZ(8));
        } else {
            fMax = Math.max(f2 - C23573095k.LIZIZ(4), C23573095k.LIZIZ(8));
            fLIZIZ = C23573095k.LIZIZ(4);
        }
        return fMax + ((fLIZIZ - fMax) * f);
    }

    public final boolean LJFF(SeekBarState.State state, float f) {
        if (ChapterService.Companion.get().LIZ() == null) {
            return false;
        }
        if ((state != SeekBarState.State.DEFAULT && state != SeekBarState.State.ACTIVE) || Math.abs(f - (r1.getSecond().intValue() / this.LJII)) <= 0.001f) {
            return false;
        }
        return true;
    }
}
