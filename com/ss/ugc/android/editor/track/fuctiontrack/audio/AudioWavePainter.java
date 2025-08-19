package com.ss.ugc.android.editor.track.fuctiontrack.audio;

import X.C0OEF;
import X.C0SW1;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AudioWavePainter {
    public final Paint LIZ;
    public final Path LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WaveType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WaveType[] $VALUES;
        public static final WaveType LINE;
        public static final WaveType SURFACE;

        public static EnumEntries<WaveType> getEntries() {
            return $ENTRIES;
        }

        public static WaveType[] values() {
            return (WaveType[]) $VALUES.clone();
        }

        static {
            WaveType waveType = new WaveType("LINE", 0);
            LINE = waveType;
            WaveType waveType2 = new WaveType("SURFACE", 1);
            SURFACE = waveType2;
            WaveType[] waveTypeArr = {waveType, waveType2};
            $VALUES = waveTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(waveTypeArr);
        }

        public static WaveType valueOf(String str) {
            return (WaveType) Enum.valueOf(WaveType.class, str);
        }

        public WaveType(String str, int i) {
        }
    }

    public AudioWavePainter() {
        Paint paint = new Paint();
        paint.setStrokeWidth(C0SW1.LIZ(1.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.LIZ = paint;
        this.LIZIZ = new Path();
        this.LIZJ = C0SW1.LIZ(22.0f);
        this.LIZLLL = C0SW1.LIZ(1.5f);
        this.LJ = C0SW1.LIZ(3.5f);
        this.LJFF = C0SW1.LIZ(4.0f);
    }

    public final Pair<Float, Float> LIZJ(Pair<Long, Float> pair, float f, float f2, float f3) {
        return TuplesKt.to(Float.valueOf(((pair.getFirst().floatValue() * f) + f2) - f3), Float.valueOf(Math.max(pair.getSecond().floatValue() * this.LIZJ, this.LIZLLL)));
    }

    public final List<Pair<Float, Float>> LIZIZ(List<Pair<Long, Float>> list, RectF rectF, Rect rect, float f, float f2) {
        int i;
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        float f3 = 33 * f;
        float f4 = rect.left;
        float f5 = rect.right;
        float f6 = rectF.left - f3;
        float f7 = rectF.right + f3;
        ArrayList arrayList = new ArrayList();
        float fFloatValue = list.get(0).getFirst().floatValue() * f;
        int iLongValue = (int) (((((Number) ((Pair) CollectionsKt___CollectionsKt.last((List) list)).getFirst()).longValue() - ((Number) ((Pair) CollectionsKt___CollectionsKt.first((List) list)).getFirst()).longValue()) * f) / this.LJ);
        if (iLongValue >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = this.LJ;
                float f8 = ((i3 * i2) + fFloatValue) - f2;
                if (f6 <= f8 && f8 <= f7 && f4 <= f8 && f8 <= f5 && (i = (int) ((i3 * i2) / f3)) >= 0 && i < list.size()) {
                    int size = list.size();
                    int i4 = i + 1;
                    if (i4 >= 0 && i4 < size) {
                        Pair<Float, Float> startPoint = LIZJ(list.get(i), f, fFloatValue, f2);
                        Pair<Float, Float> endPoint = LIZJ(list.get(i4), f, fFloatValue, f2);
                        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
                        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
                        float fFloatValue2 = (endPoint.getSecond().floatValue() - startPoint.getSecond().floatValue()) / (endPoint.getFirst().floatValue() - startPoint.getFirst().floatValue());
                        arrayList.add(TuplesKt.to(Float.valueOf(f8), Float.valueOf((fFloatValue2 * f8) + (startPoint.getSecond().floatValue() - (startPoint.getFirst().floatValue() * fFloatValue2)))));
                    }
                }
                if (i2 == iLongValue) {
                    break;
                }
                i2++;
            }
        }
        if (!arrayList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scaleWavePoints: scaledPoints.size=");
            sb.append(arrayList.size());
            sb.append(", first = ");
            sb.append(CollectionsKt___CollectionsKt.first((List) arrayList));
            sb.append(", last = ");
            sb.append(CollectionsKt___CollectionsKt.last((List) arrayList));
            StringBuilderCache.release(sb);
        }
        return arrayList;
    }

    public final void LIZ(List<Pair<Float, Float>> list, RectF rectF, Rect rect, int i, int i2, Canvas canvas, WaveType waveType) {
        int i3 = C0OEF.LIZ[waveType.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                if (!list.isEmpty()) {
                    this.LIZ.setColor(i);
                    this.LIZ.setStyle(Paint.Style.FILL);
                    float fLIZ = rectF.bottom - C0SW1.LIZ(5.0f);
                    this.LIZIZ.reset();
                    this.LIZIZ.moveTo(((Number) ((Pair) CollectionsKt___CollectionsKt.first((List) list)).getFirst()).floatValue(), fLIZ);
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        this.LIZIZ.lineTo(((Number) pair.getFirst()).floatValue(), fLIZ - ((Number) pair.getSecond()).floatValue());
                    }
                    this.LIZIZ.lineTo(((Number) ((Pair) CollectionsKt___CollectionsKt.last((List) list)).getFirst()).floatValue(), fLIZ);
                    this.LIZIZ.close();
                    canvas.drawPath(this.LIZIZ, this.LIZ);
                    this.LIZIZ.reset();
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!list.isEmpty()) {
            this.LIZ.setColor(i);
            this.LIZ.setStyle(Paint.Style.STROKE);
            this.LIZIZ.reset();
            float fLIZ2 = rectF.bottom - C0SW1.LIZ(5.0f);
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                this.LIZIZ.moveTo(((Number) pair2.getFirst()).floatValue(), fLIZ2 - ((Number) pair2.getSecond()).floatValue());
                this.LIZIZ.lineTo(((Number) pair2.getFirst()).floatValue(), fLIZ2);
            }
            canvas.drawPath(this.LIZIZ, this.LIZ);
            this.LIZIZ.reset();
        }
        this.LIZ.setColor(i2);
        this.LIZ.setStyle(Paint.Style.FILL);
        int i4 = rect.left;
        Rect rect2 = new Rect(i4, rect.top, this.LJFF + i4, rect.bottom);
        canvas.drawRect(rect2, this.LIZ);
        int i5 = rect.right;
        rect2.set(i5 - this.LJFF, rect.top, i5, rect.bottom);
        canvas.drawRect(rect2, this.LIZ);
    }
}
