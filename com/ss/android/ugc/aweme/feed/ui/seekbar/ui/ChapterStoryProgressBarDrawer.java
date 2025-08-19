package com.ss.android.ugc.aweme.feed.ui.seekbar.ui;

import X.C0W41;
import X.C1679780thl;
import X.C21590019Up;
import X.C23573095k;
import X.C555070Lj4;
import X.InterfaceC1399450mPc;
import X.InterfaceC1665600tKt;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryProgressBar;
import com.ss.android.ugc.aweme.feed.experiment.ChapterReplayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarChapterEnhanceAB;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ChapterStoryProgressBarDrawer implements InterfaceC1665600tKt {
    public final InterfaceC1399450mPc LIZ;
    public final List<Float> LIZIZ;
    public final RectF LIZJ;
    public final Path LIZLLL;
    public final Paint LJ;
    public boolean LJFF;
    public int LJI;
    public Aweme LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final int LJIIJ;
    public final Lazy LJIIJJI;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    @Override // X.InterfaceC1665600tKt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean enable() {
        /*
            r2 = this;
            boolean r0 = r2.LJFF
            if (r0 == 0) goto L1d
            X.1IUN r1 = X.C1IUN.LIZJ
            kotlin.Lazy r0 = r2.LJIIJJI
            java.lang.Object r0 = r0.getValue()
            X.0thl r0 = (X.C1679780thl) r0
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.g
        L12:
            boolean r0 = r1.d(r0)
            if (r0 == 0) goto L1d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L1b:
            r0 = 0
            goto L12
        L1d:
            kotlin.Lazy r0 = r2.LJIIJJI
            java.lang.Object r0 = r0.getValue()
            X.0thl r0 = (X.C1679780thl) r0
            if (r0 == 0) goto L31
            boolean r1 = r0.d
            r0 = 1
            if (r1 != r0) goto L31
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L31:
            r0 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.ui.ChapterStoryProgressBarDrawer.enable():java.lang.Boolean");
    }

    public ChapterStoryProgressBarDrawer(InterfaceC1399450mPc progressBar) {
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData;
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        this.LIZ = progressBar;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new RectF();
        this.LIZLLL = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.LJ = paint;
        this.LJI = -1;
        this.LJIIIIZZ = C23573095k.LIZIZ(2);
        this.LJIIIZ = C23573095k.LIZIZ(3);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDD99");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 343));
        this.LJIIJJI = lazy;
        progressBar.setProgressDrawer(this);
        C1679780thl c1679780thl = (C1679780thl) lazy.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        this.LJFF = C0W41.LIZ(value);
    }

    @Override // X.InterfaceC1665600tKt
    public final void LIZIZ(Aweme aweme) {
        Integer num;
        int i;
        this.LJII = aweme;
        ((ArrayList) this.LIZIZ).clear();
        if (aweme != null && (num = aweme.duration) != null) {
            this.LJI = num.intValue();
            List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
            if (moreChapterList != null) {
                List<Float> list = this.LIZIZ;
                for (ChapterInfo chapterInfo : moreChapterList) {
                    if (chapterInfo != null) {
                        i = chapterInfo.timestamp;
                    } else {
                        i = 0;
                    }
                    list.add(Float.valueOf(i / this.LJI));
                }
            }
            this.LJFF = C0W41.LIZ(aweme);
        }
    }

    @Override // X.InterfaceC1665600tKt
    public final void LIZ(Canvas canvas) {
        int iLIZ;
        int iLIZ2;
        StoryProgressBar storyProgressBar;
        boolean z;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (ChapterReplayExp.LIZ()) {
            ChapterService.Companion companion = ChapterService.Companion;
            Triple<Aweme, Integer, Integer> tripleLIZ = companion.get().LIZ();
            if (tripleLIZ != null && this.LJII != null && this.LJI >= 0) {
                String aid = tripleLIZ.getFirst().getAid();
                Aweme aweme = this.LJII;
                String aid2 = null;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    View view = this.LIZ.getView();
                    if ((view instanceof StoryProgressBar) && (storyProgressBar = (StoryProgressBar) view) != null) {
                        long jLJIIIZ = companion.get().LJIIIZ();
                        if (jLJIIIZ > 0) {
                            int iIntValue = tripleLIZ.getSecond().intValue();
                            int iIntValue2 = tripleLIZ.getThird().intValue();
                            if (iIntValue2 < 0) {
                                iIntValue2 = this.LJI;
                                z = true;
                            } else {
                                z = false;
                            }
                            int measuredWidth = (storyProgressBar.getMeasuredWidth() - storyProgressBar.getPaddingLeft()) - storyProgressBar.getPaddingRight();
                            float mHorizontalDefaultHeight = storyProgressBar.getMHorizontalDefaultHeight();
                            float f3 = iIntValue;
                            float f4 = measuredWidth;
                            float f5 = 2;
                            float paddingLeft = (storyProgressBar.getPaddingLeft() + ((f3 / this.LJI) * f4)) - (this.LJIIIIZZ / f5);
                            float paddingTop = storyProgressBar.getPaddingTop() + storyProgressBar.getMHorizontalMarginTop();
                            float paddingLeft2 = storyProgressBar.getPaddingLeft() + (((jLJIIIZ > iIntValue2 ? iIntValue2 : jLJIIIZ) / this.LJI) * f4);
                            float f6 = paddingTop + mHorizontalDefaultHeight;
                            this.LJ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                            if (jLJIIIZ > iIntValue) {
                                f = paddingTop;
                                canvas.drawRect(paddingLeft, paddingTop, paddingLeft2, f6, this.LJ);
                            } else {
                                f = paddingTop;
                            }
                            float paddingLeft3 = storyProgressBar.getPaddingLeft() + ((f3 / this.LJI) * f4);
                            float paddingLeft4 = storyProgressBar.getPaddingLeft() + ((iIntValue2 / this.LJI) * f4);
                            if (!z) {
                                f2 = this.LJIIIIZZ / f5;
                            } else {
                                f2 = 0.0f;
                            }
                            float f7 = f2 + paddingLeft4;
                            this.LJ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
                            if (z) {
                                this.LIZLLL.reset();
                                this.LIZLLL.moveTo(paddingLeft3, f);
                                this.LIZLLL.lineTo(paddingLeft3, f6);
                                float f8 = mHorizontalDefaultHeight / f5;
                                float f9 = f7 - f8;
                                this.LIZLLL.lineTo(f9, f6);
                                this.LIZLLL.quadTo(f7, f6, f7, f6 - f8);
                                this.LIZLLL.quadTo(f7, f, f9, f);
                                this.LIZLLL.lineTo(paddingLeft3, f);
                                this.LIZLLL.close();
                                canvas.drawPath(this.LIZLLL, this.LJ);
                            } else {
                                canvas.drawRect(paddingLeft3, f, f7, f6, this.LJ);
                            }
                        }
                    }
                }
            }
        }
        if (SeekBarChapterEnhanceAB.LIZ()) {
            View view2 = this.LIZ.getView();
            int measuredWidth2 = (view2.getMeasuredWidth() - view2.getPaddingLeft()) - view2.getPaddingRight();
            this.LJ.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
            this.LJ.setAlpha(86);
            float paddingTop2 = this.LIZ.getView().getPaddingTop() + this.LIZ.getHorizontalMarginTop();
            for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(this.LIZIZ)) {
                int index = indexedValue.getIndex();
                float fFloatValue = ((Number) indexedValue.getValue()).floatValue();
                if (fFloatValue > 0.0f) {
                    Set<String> set = C21590019Up.LIZ;
                    boolean zLIZLLL = C21590019Up.LIZLLL(this.LJII, Integer.valueOf(index));
                    Paint paint = this.LJ;
                    if (zLIZLLL) {
                        iLIZ2 = this.LJIIJ;
                    } else {
                        iLIZ2 = C555070Lj4.LIZ(R.color.ConstTextInverse);
                    }
                    paint.setColor(iLIZ2);
                    float paddingLeft5 = this.LIZ.getView().getPaddingLeft() + (fFloatValue * measuredWidth2);
                    float f10 = this.LJIIIIZZ;
                    float f11 = paddingLeft5 - (f10 / 2);
                    this.LIZJ.set(f11, paddingTop2, f10 + f11, this.LJIIIZ + paddingTop2);
                    canvas.drawRoundRect(this.LIZJ, 0.0f, 0.0f, this.LJ);
                }
            }
            return;
        }
        float fLIZIZ = C23573095k.LIZIZ(2);
        View view3 = this.LIZ.getView();
        int measuredWidth3 = (view3.getMeasuredWidth() - view3.getPaddingLeft()) - view3.getPaddingRight();
        this.LJ.setColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
        this.LJ.setAlpha(76);
        float paddingTop3 = this.LIZ.getView().getPaddingTop() + this.LIZ.getHorizontalMarginTop();
        for (IndexedValue indexedValue2 : CollectionsKt___CollectionsKt.withIndex(this.LIZIZ)) {
            int index2 = indexedValue2.getIndex();
            float fFloatValue2 = ((Number) indexedValue2.getValue()).floatValue();
            if (fFloatValue2 > 0.0f) {
                Set<String> set2 = C21590019Up.LIZ;
                boolean zLIZLLL2 = C21590019Up.LIZLLL(this.LJII, Integer.valueOf(index2));
                Paint paint2 = this.LJ;
                if (zLIZLLL2) {
                    iLIZ = this.LJIIJ;
                } else {
                    iLIZ = C555070Lj4.LIZ(R.color.ConstTextInverse);
                }
                paint2.setColor(iLIZ);
                float paddingLeft6 = this.LIZ.getView().getPaddingLeft() + (fFloatValue2 * measuredWidth3);
                float f12 = this.LJIIIIZZ;
                float f13 = paddingLeft6 - (f12 / 2);
                this.LIZJ.set(f13, paddingTop3, f12 + f13, this.LJIIIZ + paddingTop3);
                canvas.drawRoundRect(this.LIZJ, fLIZIZ, fLIZIZ, this.LJ);
            }
        }
    }
}
