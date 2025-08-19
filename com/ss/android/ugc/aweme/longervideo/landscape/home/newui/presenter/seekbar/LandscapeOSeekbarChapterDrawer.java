package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar;

import X.C1682550tmE;
import X.C21590019Up;
import X.C3111012k;
import X.C961150b0g;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.experiment.ChapterReplayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LandscapeOSeekbarChapterDrawer extends AbsSeekBarDrawer {
    public final int adChapterColor;
    public final float adChapterNodeRadius;
    public final float adChapterNodeSize;
    public List<Float> chapterPosition;
    public Aweme currentAweme;
    public OSeekbarBean data;
    public String mEventType;
    public float nodeHeight;
    public float nodeWidth;
    public final Paint paint;
    public final Path path;
    public final Function0<Integer> progressCallback;
    public final RectF rect;
    public OSeekBar seekbar;

    public final String getMEventType() {
        return this.mEventType;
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

    public static boolean LIZ(float f) {
        Integer num;
        Triple<Aweme, Integer, Integer> tripleLIZ = ChapterService.Companion.get().LIZ();
        if (tripleLIZ != null && (num = tripleLIZ.getFirst().duration) != null) {
            if (Math.abs(f - (tripleLIZ.getSecond().intValue() / num.intValue())) > 0.001f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void updateData(OSeekbarBean oSeekbarBean) {
        Aweme aweme;
        List<? extends ChapterInfo> list;
        if (oSeekbarBean != null) {
            long j = oSeekbarBean.LIZ;
            if (j > 0) {
                this.data = oSeekbarBean;
                this.chapterPosition.clear();
                if (oSeekbarBean != null) {
                    aweme = oSeekbarBean.LJ;
                } else {
                    aweme = null;
                }
                this.currentAweme = aweme;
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

    public LandscapeOSeekbarChapterDrawer(Function0<Integer> progressCallback) {
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        this.progressCallback = progressCallback;
        this.chapterPosition = new ArrayList();
        this.rect = new RectF();
        this.path = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.paint = paint;
        this.mEventType = "";
        this.adChapterColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDD99");
        float f = C1682550tmE.LIZLLL;
        this.adChapterNodeSize = f;
        this.adChapterNodeRadius = f / 2.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        Triple<Aweme, Integer, Integer> tripleLIZ;
        OSeekBar oSeekBar;
        OSeekbarBean oSeekbarBean;
        String aid;
        boolean z;
        float f2;
        float f3;
        float f4;
        float f5;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        OSeekBar oSeekBar2 = this.seekbar;
        if (oSeekBar2 != null && getEnable() && !this.chapterPosition.isEmpty()) {
            if (ChapterReplayExp.LIZ() && (tripleLIZ = ChapterService.Companion.get().LIZ()) != null && (oSeekBar = this.seekbar) != null && (oSeekbarBean = this.data) != null) {
                long j = oSeekbarBean.LIZ;
                String aid2 = tripleLIZ.getFirst().getAid();
                OSeekbarBean oSeekbarBean2 = this.data;
                if (oSeekbarBean2 != null && (aweme = oSeekbarBean2.LJ) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    float fIntValue = this.progressCallback.invoke().intValue();
                    if (fIntValue >= 0.0f) {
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
                        float paddingLeft = oSeekBar.getPaddingLeft();
                        float f6 = jIntValue;
                        float f7 = j;
                        float f8 = measuredWidth;
                        float f9 = (f6 / f7) * f8;
                        float f10 = 2;
                        float f11 = (paddingLeft + f9) - (this.nodeWidth / f10);
                        float paddingTop = oSeekBar.getPaddingTop();
                        float paddingLeft2 = oSeekBar.getPaddingLeft();
                        float f12 = jIntValue2;
                        if (fIntValue > f12) {
                            f2 = f12;
                        } else {
                            f2 = fIntValue;
                        }
                        float f13 = paddingLeft2 + ((f2 / f7) * f8);
                        if (fIntValue > f12 && !z) {
                            f3 = this.nodeWidth / f10;
                        } else {
                            f3 = 0.0f;
                        }
                        float f14 = f13 + f3;
                        float f15 = measuredHeight + paddingTop;
                        this.paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
                        if (fIntValue > f6) {
                            f4 = paddingTop;
                            canvas.drawRect(f11, f4, f14, f15, this.paint);
                        } else {
                            f4 = paddingTop;
                        }
                        float paddingLeft3 = f9 + oSeekBar.getPaddingLeft();
                        float paddingLeft4 = oSeekBar.getPaddingLeft() + ((f12 / f7) * f8);
                        if (!z) {
                            f5 = this.nodeWidth / f10;
                        } else {
                            f5 = 0.0f;
                        }
                        float f16 = paddingLeft4 + f5;
                        this.paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
                        if (z) {
                            this.path.reset();
                            this.path.moveTo(paddingLeft3, f4);
                            this.path.lineTo(paddingLeft3, f15);
                            float f17 = measuredHeight / 2;
                            float f18 = f16 - f17;
                            this.path.lineTo(f18, f15);
                            this.path.quadTo(f16, f15, f16, f15 - f17);
                            this.path.quadTo(f16, f4, f18, f4);
                            this.path.lineTo(paddingLeft3, f4);
                            this.path.close();
                            canvas.drawPath(this.path, this.paint);
                        } else {
                            canvas.drawRect(paddingLeft3, f4, f16, f15, this.paint);
                        }
                    }
                }
            }
            if (CommonFeedService.LIZ().LJIILIIL()) {
                int measuredWidth2 = (oSeekBar2.getMeasuredWidth() - oSeekBar2.getPaddingLeft()) - oSeekBar2.getPaddingRight();
                float measuredHeight2 = (oSeekBar2.getMeasuredHeight() - oSeekBar2.getPaddingTop()) - oSeekBar2.getPaddingBottom();
                this.nodeHeight = measuredHeight2;
                if (C3111012k.LIZ) {
                    f = C1682550tmE.LIZIZ;
                } else if (oSeekBar2.getState() == SeekBarState.State.DRAGGING) {
                    f = (measuredHeight2 * 2.0f) / 3.0f;
                } else {
                    f = measuredHeight2;
                }
                this.nodeWidth = f;
                float progress = oSeekBar2.getProgress() / oSeekBar2.getMax();
                for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(this.chapterPosition)) {
                    int index = indexedValue.getIndex();
                    float fFloatValue = ((Number) indexedValue.getValue()).floatValue();
                    if (fFloatValue > 0.0f) {
                        Set<String> set = C21590019Up.LIZ;
                        boolean zLIZLLL = C21590019Up.LIZLLL(this.currentAweme, Integer.valueOf(index));
                        Paint paint = this.paint;
                        if (zLIZLLL) {
                            i3 = this.adChapterColor;
                        } else {
                            i3 = -1;
                        }
                        paint.setColor(i3);
                        Paint paint2 = this.paint;
                        if (fFloatValue < progress && !LIZ(fFloatValue)) {
                            i4 = 255;
                        } else {
                            i4 = 102;
                        }
                        paint2.setAlpha(i4);
                        C961150b0g c961150b0g = new C961150b0g(this.nodeWidth, this.nodeHeight, 0.0f);
                        SeekBarState.State state = oSeekBar2.getState();
                        if (zLIZLLL && state == SeekBarState.State.DEFAULT) {
                            float f19 = this.adChapterNodeSize;
                            c961150b0g = new C961150b0g(f19, f19, this.adChapterNodeRadius);
                        }
                        float paddingLeft5 = (oSeekBar2.getPaddingLeft() + (fFloatValue * measuredWidth2)) - (c961150b0g.LIZ / 2);
                        float f20 = c961150b0g.LIZIZ;
                        float paddingTop2 = (oSeekBar2.getPaddingTop() + (measuredHeight2 / 2.0f)) - (f20 / 2.0f);
                        this.rect.set(paddingLeft5, paddingTop2, c961150b0g.LIZ + paddingLeft5, f20 + paddingTop2);
                        RectF rectF = this.rect;
                        float f21 = c961150b0g.LIZJ;
                        canvas.drawRoundRect(rectF, f21, f21, this.paint);
                    }
                }
                return;
            }
            int measuredWidth3 = (oSeekBar2.getMeasuredWidth() - oSeekBar2.getPaddingLeft()) - oSeekBar2.getPaddingRight();
            float measuredHeight3 = (oSeekBar2.getMeasuredHeight() - oSeekBar2.getPaddingTop()) - oSeekBar2.getPaddingBottom();
            this.nodeWidth = measuredHeight3;
            this.nodeHeight = measuredHeight3;
            float f22 = measuredHeight3 / 2.0f;
            float progress2 = oSeekBar2.getProgress() / oSeekBar2.getMax();
            for (IndexedValue indexedValue2 : CollectionsKt___CollectionsKt.withIndex(this.chapterPosition)) {
                int index2 = indexedValue2.getIndex();
                float fFloatValue2 = ((Number) indexedValue2.getValue()).floatValue();
                if (fFloatValue2 > 0.0f) {
                    Set<String> set2 = C21590019Up.LIZ;
                    boolean zLIZLLL2 = C21590019Up.LIZLLL(this.currentAweme, Integer.valueOf(index2));
                    Paint paint3 = this.paint;
                    if (zLIZLLL2) {
                        i = this.adChapterColor;
                    } else {
                        i = -1;
                    }
                    paint3.setColor(i);
                    Paint paint4 = this.paint;
                    if (fFloatValue2 < progress2 && !LIZ(fFloatValue2)) {
                        i2 = 255;
                    } else {
                        i2 = 31;
                    }
                    paint4.setAlpha(i2);
                    C961150b0g c961150b0g2 = new C961150b0g(this.nodeWidth, this.nodeHeight, f22);
                    SeekBarState.State state2 = oSeekBar2.getState();
                    if (zLIZLLL2 && state2 == SeekBarState.State.DEFAULT) {
                        float f23 = this.adChapterNodeSize;
                        c961150b0g2 = new C961150b0g(f23, f23, this.adChapterNodeRadius);
                    }
                    float paddingLeft6 = (oSeekBar2.getPaddingLeft() + (fFloatValue2 * measuredWidth3)) - (c961150b0g2.LIZ / 2);
                    float f24 = c961150b0g2.LIZIZ;
                    float paddingTop3 = (oSeekBar2.getPaddingTop() + f22) - (f24 / 2.0f);
                    this.rect.set(paddingLeft6, paddingTop3, c961150b0g2.LIZ + paddingLeft6, f24 + paddingTop3);
                    RectF rectF2 = this.rect;
                    float f25 = c961150b0g2.LIZJ;
                    canvas.drawRoundRect(rectF2, f25, f25, this.paint);
                }
            }
        }
    }
}
