package com.ss.android.ugc.aweme.feed.ui.seekbar.ext;

import X.AbstractC1681620tkj;
import X.C1399510mPi;
import X.C1679780thl;
import X.C23573095k;
import X.C555070Lj4;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeReceiverSwitch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ShareMarkTimeVideoSeekBarDrawer extends AbstractC1681620tkj {
    public final CustomizedUISeekBar LIZ;
    public final RectF LIZIZ;
    public final Paint LIZJ;
    public int LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
    }

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.SHARE_VIDEO_MARK_TIME.ordinal();
    }

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        int shareWithTime;
        String eventType;
        FeedParam feedParam;
        FeedParam feedParam2;
        C1679780thl c1679780thl = (C1679780thl) this.LJ.getValue();
        if (c1679780thl != null && (feedParam2 = c1679780thl.j) != null) {
            shareWithTime = feedParam2.getShareWithTime();
        } else {
            shareWithTime = -1;
        }
        this.LIZLLL = shareWithTime;
        C1679780thl c1679780thl2 = (C1679780thl) this.LJ.getValue();
        if (c1679780thl2 != null && (feedParam = c1679780thl2.j) != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (IMShareVideoSupportMarkTimeReceiverSwitch.LIZ() && this.LIZLLL > 0 && Intrinsics.areEqual(eventType, "chat")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMarkTimeVideoSeekBarDrawer(CustomizedUISeekBar seekBar) {
        super(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZIZ = new RectF();
        Paint paint = new Paint();
        paint.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
        this.LIZJ = paint;
        this.LIZLLL = -1;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 269));
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZJ(Canvas canvas) {
        float fLIZIZ;
        float fLIZIZ2;
        float duration;
        MutableLiveData<Aweme> mutableLiveData;
        Aweme value;
        Video video;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        CustomizedUISeekBar customizedUISeekBar = this.LIZ;
        int measuredWidth = (customizedUISeekBar.getMeasuredWidth() - customizedUISeekBar.getPaddingLeft()) - customizedUISeekBar.getPaddingRight();
        CustomizedUISeekBar customizedUISeekBar2 = this.LIZ;
        int measuredHeight = (customizedUISeekBar2.getMeasuredHeight() - customizedUISeekBar2.getPaddingTop()) - customizedUISeekBar2.getPaddingBottom();
        int i = C1399510mPi.LIZ[this.LIZ.getState().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                fLIZIZ = C23573095k.LIZIZ(6);
                fLIZIZ2 = C23573095k.LIZIZ(6);
            } else {
                fLIZIZ = C23573095k.LIZ(1.5f);
                fLIZIZ2 = C23573095k.LIZIZ(8);
            }
        } else {
            fLIZIZ = C23573095k.LIZIZ(3);
            fLIZIZ2 = C23573095k.LIZIZ(3);
        }
        float f = fLIZIZ2 / 2.0f;
        float paddingTop = (this.LIZ.getPaddingTop() + (measuredHeight / 2.0f)) - f;
        C1679780thl c1679780thl = (C1679780thl) this.LJ.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.a) != null && (value = mutableLiveData.getValue()) != null && (video = value.getVideo()) != null) {
            duration = ((this.LIZLLL * 1000) / video.getDuration()) * 10000;
        } else {
            duration = 0.0f;
        }
        float paddingLeft = (this.LIZ.getPaddingLeft() + ((duration / this.LIZ.getMax()) * measuredWidth)) - (fLIZIZ / 2);
        this.LIZIZ.set(paddingLeft, paddingTop, fLIZIZ + paddingLeft, fLIZIZ2 + paddingTop);
        canvas.drawRoundRect(this.LIZIZ, f, f, this.LIZJ);
    }
}
