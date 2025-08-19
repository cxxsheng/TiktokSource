package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import X.C0XNL;
import X.C1900440zRf;
import X.C2198981Av7;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class LyricTextView extends AppCompatTextView {
    public final TextPaint a;
    public final Path b;
    public C2198981Av7 c;
    public boolean d;
    public float e;
    public int f;

    public final void LJIJJ(C2198981Av7 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c = data;
        String str = data.LIZ.a;
        if (!Intrinsics.areEqual(getText(), str)) {
            setText(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("，双击进入长歌词界面");
            setContentDescription(StringBuilderCache.release(sb));
        }
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lyr6", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_LyricTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C2198981Av7 c2198981Av7 = this.c;
        if (c2198981Av7 == null) {
            return;
        }
        if (this.d) {
            float f = this.e;
            int i2 = this.f;
            CharSequence text = getText();
            if (text != null && text.length() != 0) {
                Paint.Style style = getPaint().getStyle();
                int currentTextColor = getCurrentTextColor();
                getPaint().setStrokeWidth(f);
                getPaint().setStyle(Paint.Style.STROKE);
                getPaint().setStrokeJoin(Paint.Join.ROUND);
                getPaint().setColor(i2);
                canvas.save();
                canvas.translate(getPaddingStart(), getPaddingTop());
                getLayout().draw(canvas);
                canvas.restore();
                getPaint().setStyle(style);
                getPaint().setColor(currentTextColor);
            }
        }
        if (c2198981Av7.LJ && c2198981Av7.LIZ.d == null) {
            i = c2198981Av7.LIZJ;
        } else {
            i = c2198981Av7.LIZIZ;
        }
        setTextColor(i);
        super.onDraw(canvas);
        try {
            LJIJJLI(canvas, c2198981Av7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lyr6", "odra", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "LyricTextView -> onDraw error");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LyricTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJJLI(Canvas canvas, C2198981Av7 c2198981Av7) {
        Integer numValueOf;
        float f;
        if (!c2198981Av7.LJ) {
            return;
        }
        Sentence sentence = c2198981Av7.LIZ;
        long j = c2198981Av7.LIZLLL;
        List<Word> list = sentence.d;
        if (list == null) {
            return;
        }
        if (getLayout() == null) {
            invalidate();
            return;
        }
        this.b.reset();
        int lineCount = getLayout().getLineCount();
        String string = getText().toString();
        int i = 0;
        while (true) {
            if (i >= lineCount) {
                break;
            }
            int lineStart = getLayout().getLineStart(i);
            int lineEnd = getLayout().getLineEnd(i);
            Word word = (Word) CollectionsKt___CollectionsKt.getOrNull(list, lineEnd - 1);
            if (word != null) {
                if (word.c <= j) {
                    this.b.addRect(getLayout().getLineLeft(i), getLayout().getLineTop(i), getLayout().getLineRight(i), getLayout().getLineBottom(i), Path.Direction.CCW);
                } else {
                    int i2 = lineStart;
                    while (true) {
                        if (i2 >= lineEnd) {
                            break;
                        }
                        Word word2 = (Word) CollectionsKt___CollectionsKt.getOrNull(list, i2);
                        if (word2 != null && i2 >= 0) {
                            long j2 = word2.b;
                            long j3 = word2.c;
                            if (j < j2) {
                                numValueOf = Integer.valueOf(i2 - 1);
                            } else if (j < j3) {
                                numValueOf = Integer.valueOf(i2);
                            } else {
                                continue;
                            }
                            if (numValueOf == null) {
                                continue;
                            } else {
                                if (numValueOf.intValue() < 0) {
                                    break;
                                }
                                Word word3 = (Word) CollectionsKt___CollectionsKt.getOrNull(list, numValueOf.intValue());
                                if (word3 != null) {
                                    float fMeasureText = this.a.measureText(word3.a);
                                    long j4 = word3.c;
                                    long j5 = word3.b;
                                    long j6 = j4 - j5;
                                    long j7 = j - j5;
                                    if (j7 >= 0 && j6 != 0) {
                                        f = j7 / j6;
                                    } else {
                                        f = 1.0f;
                                    }
                                    float fCoerceAtMost = (fMeasureText * RangesKt___RangesKt.coerceAtMost(f, 1.0f)) + 0.0f;
                                    if (i2 > lineStart) {
                                        TextPaint textPaint = this.a;
                                        String strSubstring = string.substring(lineStart, numValueOf.intValue());
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        fCoerceAtMost += textPaint.measureText(strSubstring);
                                    }
                                    this.b.addRect(getLayout().getLineLeft(i), getLayout().getLineTop(i), getLayout().getLineLeft(i) + fCoerceAtMost, getLayout().getLineBottom(i), Path.Direction.CCW);
                                }
                            }
                        }
                        i2++;
                    }
                }
            }
            i++;
        }
        canvas.save();
        canvas.translate(getPaddingStart(), getPaddingTop());
        canvas.clipPath(this.b);
        this.a.setColor(c2198981Av7.LIZJ);
        getLayout().draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = getPaint();
        this.b = new Path();
        this.f = C1900440zRf.LIZ(R.color.white, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04051b, R.attr.__res_0x7f0408c4, R.attr.__res_0x7f0408c5});
        if (typedArrayObtainStyledAttributes != null) {
            try {
                this.d = typedArrayObtainStyledAttributes.getBoolean(0, false);
                this.e = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
                this.f = typedArrayObtainStyledAttributes.getColor(1, C1900440zRf.LIZ(R.color.white, null));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
