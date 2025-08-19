package com.ss.android.ugc.aweme.feed.ui.seekbar.ext;

import X.AbstractC1681620tkj;
import X.C0G0D;
import X.C0W41;
import X.C1679780thl;
import X.C1IUN;
import X.C555070Lj4;
import X.C798550VEc;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VideoAbstractSeekBarDrawer extends AbstractC1681620tkj {
    public final CustomizedUISeekBar LIZ;
    public final List<Float> LIZIZ;
    public final RectF LIZJ;
    public final Paint LIZLLL;
    public boolean LJ;
    public String LJFF;
    public final Lazy LJI;

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.VIDEO_ABSTRACT.ordinal();
    }

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        if (this.LJ && C1IUN.LIZJ.d(this.LJFF)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAbstractSeekBarDrawer(CustomizedUISeekBar seekBar) {
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData;
        super(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new RectF();
        Paint paint = new Paint();
        paint.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
        this.LIZLLL = paint;
        this.LJFF = "";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 270));
        this.LJI = lazy;
        C1679780thl c1679780thl = (C1679780thl) lazy.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        this.LJ = C0W41.LIZ(value);
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
        Integer num;
        List<VideoAbstractSections> sections;
        this.LJ = C0W41.LIZ(aweme);
        ((ArrayList) this.LIZIZ).clear();
        if (this.LJ && aweme != null && (num = aweme.duration) != null) {
            float fIntValue = num.intValue();
            if (C798550VEc.LIZ(aweme)) {
                VideoAbstract videoAbstract = aweme.videoAbstract;
                if (videoAbstract != null) {
                    sections = videoAbstract.getSections();
                } else {
                    sections = null;
                }
                Iterator it = C0G0D.LIZ(sections).iterator();
                while (it.hasNext()) {
                    ((ArrayList) this.LIZIZ).add(Float.valueOf(((VideoAbstractSections) it.next()).getJumpTime() / fIntValue));
                }
                return;
            }
            if (aweme.videoAbstract != null) {
                ((ArrayList) this.LIZIZ).add(Float.valueOf(r0.getJumpTime() / fIntValue));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ef  */
    @Override // X.AbstractC1681620tkj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.ext.VideoAbstractSeekBarDrawer.LIZJ(android.graphics.Canvas):void");
    }
}
