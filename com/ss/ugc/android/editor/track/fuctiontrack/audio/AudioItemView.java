package com.ss.ugc.android.editor.track.fuctiontrack.audio;

import X.AbstractC726050STg;
import X.C0SUI;
import X.C0SW1;
import X.C0XNL;
import X.C358790DvG;
import X.C522840KVr;
import X.C725840SSl;
import X.C726000STb;
import X.C726180STt;
import X.C726190STu;
import X.C726290SUe;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioWavePainter;
import com.ss.ugc.android.editor.track.fuctiontrack.video.DividerPainter;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public class AudioItemView extends AbstractC726050STg {
    public static final float P = C0SW1.LIZ(1.5f);
    public static final int Q;
    public static final int R;
    public static final int S;
    public float A;
    public float B;
    public String C;
    public final C726190STu D;
    public final AudioWavePainter E;
    public List<Pair<Long, Float>> F;
    public NLETrackSlot G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public AudioWavePainter.WaveType f14153J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final float f14154O;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public int k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f14155m;
    public final RectF n;
    public final Paint o;
    public final TextPaint p;
    public final Rect q;
    public final Rect r;
    public final Paint s;

    /* renamed from: t, reason: collision with root package name */
    public final Path f14156t;
    public final Paint u;
    public final float v;
    public final Paint w;
    public final Paint x;
    public AudioItemHolder.Type y;
    public long z;

    public final C726290SUe getFadeState() {
        return null;
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return true;
    }

    public final void setFadeState(C726290SUe c726290SUe) {
    }

    @Override // X.InterfaceC726240STz
    public final boolean LIZIZ() {
        return this.h;
    }

    public final List<Pair<Long, Float>> getAllWavePoints() {
        return this.F;
    }

    public final AudioItemHolder.Type getAudioType() {
        return this.y;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public int getBgColor() {
        return this.k;
    }

    public final Rect getClipCanvasBounds() {
        return this.l;
    }

    @Override // X.AbstractC726050STg
    public float getClipLength() {
        return this.i;
    }

    public final NLETrackSlot getData() {
        return this.G;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public boolean getDrawDivider() {
        return this.g;
    }

    public final RectF getDrawRect() {
        return this.n;
    }

    public final C726190STu getPainter() {
        return this.D;
    }

    public final float getSpeed() {
        return this.A;
    }

    public final String getText() {
        return this.I;
    }

    @Override // X.AbstractC726050STg
    public float getTimelineScale() {
        return this.j;
    }

    public final AudioWavePainter getWavePainter() {
        return this.E;
    }

    public AudioWavePainter.WaveType getWaveType() {
        return this.f14153J;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public int getWaveColor() {
        int i = C726180STt.LIZ[this.y.ordinal()];
        if (i != 1) {
            if (i != 2) {
                int i2 = AudioItemHolder.j;
                return AudioItemHolder.q;
            }
            int i3 = AudioItemHolder.j;
            return AudioItemHolder.s;
        }
        int i4 = AudioItemHolder.j;
        return AudioItemHolder.p;
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#202020");
        Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F3D7A7F");
        R = C0SW1.LIZ(1.0f);
        S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000");
    }

    private final float getBaseLine() {
        return (getMeasuredHeight() / 2) + ((Math.abs(this.p.ascent()) - this.p.descent()) / 2) + C0SW1.LIZ(1.0f);
    }

    private final float getWaveBaseLine() {
        float fHeight = this.l.height() - ((Math.abs(this.p.ascent()) - this.p.descent()) / 2);
        int i = AudioItemHolder.j;
        return fHeight - AudioItemHolder.l;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setBgColor(int i) {
        this.k = i;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setClipLength(float f) {
        this.i = f;
    }

    public final void setData(NLETrackSlot nLETrackSlot) {
        this.G = nLETrackSlot;
    }

    public final void setDrawEndDivider(boolean z) {
        this.L = z;
    }

    public final void setDrawStartDivider(boolean z) {
        this.K = z;
    }

    public final void setSpeed(float f) {
        this.A = f;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setTimelineScale(float f) {
        this.j = f;
    }

    public final void setAllWavePoints(List<Pair<Long, Float>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.F = list;
    }

    public final void setAudioType(AudioItemHolder.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.y = type;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setItemSelected(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.I = str;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        invalidate();
    }

    public void setWaveType(AudioWavePainter.WaveType waveType) {
        Intrinsics.checkNotNullParameter(waveType, "<set-?>");
        this.f14153J = waveType;
    }

    @Override // X.AbstractC726050STg, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.h) {
            LIZJ(canvas);
        }
        getNleTrackSlot();
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setDrawDivider(boolean z) {
        if (this.g != z) {
            this.g = z;
            invalidate();
        }
    }

    @Override // X.AbstractC726050STg
    public final String LJ(NLETrackSlot segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("选中音频轨道：");
        sb.append(this.I);
        return StringBuilderCache.release(sb);
    }

    public void LJIIJ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AudioItemView$updateMusicWave$1(this, slot, System.currentTimeMillis(), null), 2, null);
    }

    @Override // X.AbstractC726050STg, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.au.AudioItemView", "com_ss_ugc_android_editor_track_fuctiontrack_audio_AudioItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static int LJIIIZ(NLETrackSlot slot) {
        long timeClipEnd;
        long timeClipStart;
        Intrinsics.checkNotNullParameter(slot, "slot");
        long duration = 0;
        if (slot.LJJLIIIJILLIZJL() != null && slot.LJJLIIIJILLIZJL().getResource() != null) {
            if (VEUtils.getAudioFileInfo(slot.LJJLIIIJILLIZJL().getResource().LJ()) != null) {
                duration = r0.duration * 1000;
            } else {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null && nLESegmentAudioDynamicCast.getRepeatCount() == NLESegmentAudio.getREPEAT_INFINITE()) {
                    timeClipEnd = slot.LIZLLL();
                    timeClipStart = slot.LJ();
                } else if (slot.LJJLIIIJILLIZJL().getResource().getDuration() == 0) {
                    NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast2 != null) {
                        timeClipEnd = nLESegmentAudioDynamicCast2.getTimeClipEnd();
                        timeClipStart = nLESegmentAudioDynamicCast2.getTimeClipStart();
                    }
                } else {
                    duration = slot.LJJLIIIJILLIZJL().getResource().getDuration();
                }
                duration = timeClipEnd - timeClipStart;
            }
        }
        return ((int) ((((int) (duration / 1000)) / 33) / slot.getAbsSpeed())) + 1;
    }

    public final void LJFF(Canvas canvas) {
        float duration;
        long fadeInLength;
        long fadeOutLength;
        NLETrackSlot nLETrackSlot = this.G;
        if (nLETrackSlot == null) {
            return;
        }
        if (this.c) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast == null) {
                return;
            }
            if (getClipLength() == 0.0f) {
                duration = (nLETrackSlot.getDuration() / 1000) * getTimelineScale();
            } else {
                duration = getClipLength();
            }
            fadeInLength = nLESegmentAudioDynamicCast.getFadeInLength();
            fadeOutLength = nLESegmentAudioDynamicCast.getFadeOutLength();
        } else {
            NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast2 == null) {
                return;
            }
            long j = 1000;
            duration = (nLETrackSlot.getDuration() / j) * getTimelineScale();
            fadeInLength = nLESegmentAudioDynamicCast2.getFadeInLength() / j;
            fadeOutLength = nLESegmentAudioDynamicCast2.getFadeOutLength() / j;
        }
        float timelineScale = fadeInLength * getTimelineScale();
        Paint paint = this.u;
        int i = C358790DvG.LIZ;
        paint.setColor(C358790DvG.LIZ(getAlpha(), S));
        if (timelineScale > 0.0f) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, timelineScale, getMeasuredHeight());
            this.f14156t.reset();
            float f = 2;
            this.f14156t.addOval(0.0f, 0.0f, timelineScale * f, getMeasuredHeight() * f, Path.Direction.CW);
            canvas.drawPath(this.f14156t, this.u);
            canvas.restore();
        }
        float timelineScale2 = fadeOutLength * getTimelineScale();
        float f2 = duration - timelineScale2;
        if (timelineScale2 > 0.0f) {
            canvas.save();
            canvas.clipRect(f2, 0.0f, duration, getMeasuredHeight());
            this.f14156t.reset();
            this.f14156t.addOval(f2 - timelineScale2, 0.0f, duration, getMeasuredHeight() * 2, Path.Direction.CW);
            canvas.drawPath(this.f14156t, this.u);
            canvas.restore();
        }
    }

    public void LJIIIIZZ(Canvas canvas) {
        List<Pair<Long, Float>> wavePoints;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        NLETrackSlot nLETrackSlot = this.G;
        if (nLETrackSlot != null) {
            if (this.F.isEmpty()) {
                wavePoints = C522840KVr.LIZ(LJIIIZ(nLETrackSlot));
            } else {
                wavePoints = this.F;
            }
            if (NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                return;
            }
            float timeClipStart = (((r0.getTimeClipStart() / 1000) / this.A) * getTimelineScale()) + getClipLeft();
            AudioWavePainter audioWavePainter = this.E;
            RectF drawRect = this.n;
            Rect canvasBounds = this.l;
            float timelineScale = getTimelineScale();
            int i = C358790DvG.LIZ;
            int iLIZ = C358790DvG.LIZ(getAlpha(), getWaveColor());
            int bgColor = getBgColor();
            AudioWavePainter.WaveType waveType = getWaveType();
            audioWavePainter.getClass();
            Intrinsics.checkNotNullParameter(drawRect, "drawRect");
            Intrinsics.checkNotNullParameter(canvasBounds, "canvasBounds");
            Intrinsics.checkNotNullParameter(wavePoints, "wavePoints");
            Intrinsics.checkNotNullParameter(waveType, "waveType");
            List<Pair<Float, Float>> listLIZIZ = audioWavePainter.LIZIZ(wavePoints, drawRect, canvasBounds, timelineScale, timeClipStart);
            if (!listLIZIZ.isEmpty()) {
                audioWavePainter.LIZ(listLIZIZ, drawRect, canvasBounds, iLIZ, bgColor, canvas, waveType);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.j = C726000STb.LIZIZ();
        this.k = C725840SSl.LIZ;
        this.l = new Rect();
        this.f14155m = new Path();
        this.n = new RectF();
        Paint paint = new Paint();
        this.o = paint;
        new DividerPainter(this);
        TextPaint textPaint = new TextPaint();
        this.p = textPaint;
        this.q = new Rect();
        this.r = new Rect();
        Paint paint2 = new Paint();
        this.s = paint2;
        Path path = new Path();
        this.f14156t = path;
        Paint paint3 = new Paint();
        Paint paint4 = new Paint();
        this.u = paint4;
        Paint paint5 = new Paint();
        this.w = paint5;
        Paint paint6 = new Paint();
        this.x = paint6;
        this.y = AudioItemHolder.Type.MUSIC;
        this.A = 1.0f;
        this.B = 1.0f;
        this.C = "";
        this.D = new C726190STu();
        this.E = new AudioWavePainter();
        this.F = new ArrayList();
        this.H = "";
        this.I = "";
        this.f14153J = AudioWavePainter.WaveType.LINE;
        this.K = true;
        this.L = true;
        paint.setAntiAlias(true);
        float f = AudioItemHolder.o;
        paint.setTextSize(f);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(f);
        textPaint.setStrokeWidth(C0SW1.LIZ(1.0f));
        textPaint.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        path.setFillType(Path.FillType.INVERSE_EVEN_ODD);
        paint4.setAntiAlias(true);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(C0SW1.LIZ(0.5f));
        paint5.setColor(-1);
        paint5.setAntiAlias(true);
        paint5.setTextSize(C0SW1.LIZ(9.0f));
        Rect rect = new Rect();
        paint5.getTextBounds("0.0", 0, 3, rect);
        rect.height();
        C0SW1.LIZ(16.0f);
        paint6.setColor(-1);
        paint6.setAntiAlias(true);
        paint6.setTextSize(C0SW1.LIZ(8.0f));
        Rect rect2 = new Rect();
        paint6.getTextBounds("0.0", 0, 3, rect2);
        int iHeight = rect2.height();
        this.v = ((C0SW1.LIZ(16.0f) - iHeight) / 2) + iHeight;
        this.f14154O = 42.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0115  */
    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSegment(com.bytedance.ies.nle.editor_jni.NLETrackSlot r10) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView.setSegment(com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public final void LIZJ(Canvas canvas) {
        float clipLength;
        float clipLeft;
        int scrollX;
        float f;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        String extra;
        List listSplit$default;
        View view;
        AudioItemHolder.Type type;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        if (getParent() == null) {
            return;
        }
        canvas2.getClipBounds(this.l);
        if (!this.h) {
            if (this.K) {
                i = this.l.left + R;
            } else {
                i = this.l.left;
            }
            if (this.L) {
                i2 = this.l.right - R;
            } else {
                i2 = this.l.right;
            }
            Rect rect = this.l;
            RectF rectF = new RectF(i, rect.top, i2, rect.bottom);
            this.f14155m.reset();
            this.f14155m.addRoundRect(rectF, getBgRadius(), getBgRadius(), Path.Direction.CCW);
            canvas2.clipPath(this.f14155m);
        }
        Paint paint = this.o;
        int i3 = C358790DvG.LIZ;
        paint.setColor(C358790DvG.LIZ(getAlpha(), getBgColor()));
        if (getBgRadius() > 0 && !this.h) {
            canvas2.drawRoundRect(new RectF(this.l), getBgRadius(), getBgRadius(), this.o);
        } else {
            canvas2.drawRect(this.l, this.o);
        }
        AudioItemHolder.Type type2 = this.y;
        if (type2 != AudioItemHolder.Type.MUSIC && type2 != AudioItemHolder.Type.RECORD && type2 != (type = AudioItemHolder.Type.SOUND_EFFECT)) {
            if (type2 == type) {
                LJFF(canvas2);
                LJII(canvas2, false);
                String str = String.format("%3.1fx", Arrays.copyOf(new Object[]{Float.valueOf(this.A)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                if (!Intrinsics.areEqual(str, "1.0x") && !this.N) {
                    LJI(canvas2, str);
                    return;
                }
                return;
            }
            return;
        }
        if (getClipLeft() == 0.0f && getClipLength() == 0.0f) {
            clipLength = getMeasuredWidth();
            clipLeft = 0.0f;
        } else {
            clipLength = getClipLength() - getClipLeft();
            clipLeft = getClipLeft();
        }
        getTimelineScale();
        float timelineScale = this.z * getTimelineScale();
        float f2 = this.A;
        C726190STu c726190STu = this.D;
        c726190STu.LIZJ = timelineScale + (clipLeft * f2);
        c726190STu.LIZLLL = f2;
        Object parent = getParent();
        if ((parent instanceof TrackGroup) && (view = (View) parent) != null) {
            scrollX = view.getScrollX();
        } else {
            scrollX = 0;
        }
        float f3 = scrollX;
        int i4 = TrackGroup.P;
        float f4 = (TrackGroup.R + f3) - clipLeft;
        float left = getLeft() + clipLeft + getTranslationX();
        if (f3 > left) {
            f = f3 - left;
        } else {
            f = 0.0f;
        }
        if (f4 < clipLength) {
            clipLength = f4;
        }
        RectF rectF2 = this.n;
        float measuredHeight = getMeasuredHeight();
        float f5 = P;
        rectF2.set(f, measuredHeight - (3 * f5), clipLength, getMeasuredHeight() - f5);
        this.n.set(f, 0.0f, clipLength, getMeasuredHeight());
        LJIIIIZZ(canvas2);
        LJFF(canvas2);
        NLETrackSlot nLETrackSlot = this.G;
        if (nLETrackSlot != null) {
            boolValueOf = Boolean.valueOf(nLETrackSlot.hasExtra("audio_stick_points"));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            ArrayList arrayList = new ArrayList();
            NLETrackSlot nLETrackSlot2 = this.G;
            if (nLETrackSlot2 != null && (extra = nLETrackSlot2.getExtra("audio_stick_points")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) extra, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
                }
            }
            C726190STu c726190STu2 = this.D;
            RectF rect2 = this.n;
            float timelineScale2 = getTimelineScale();
            int i5 = C358790DvG.LIZ;
            int iLIZ = C358790DvG.LIZ(getAlpha(), C0SUI.LIZ);
            c726190STu2.getClass();
            Intrinsics.checkNotNullParameter(rect2, "rect");
            c726190STu2.LIZ.setColor(iLIZ);
            c726190STu2.LIZ.setStyle(Paint.Style.FILL);
            c726190STu2.LIZIZ.reset();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Float.valueOf(((Number) it2.next()).longValue() * timelineScale2));
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                float fFloatValue = (((Number) it3.next()).floatValue() - c726190STu2.LIZJ) / c726190STu2.LIZLLL;
                if (fFloatValue >= rect2.left && fFloatValue <= rect2.right) {
                    canvas2.drawCircle(fFloatValue, rect2.top + C0SW1.LIZ(5.0f), c726190STu2.LJ, c726190STu2.LIZ);
                    c726190STu2.LIZIZ.moveTo(fFloatValue, rect2.top + C0SW1.LIZ(5.0f));
                    c726190STu2.LIZIZ.lineTo(fFloatValue, rect2.top + C0SW1.LIZ(24.5f));
                }
            }
            c726190STu2.LIZ.setStyle(Paint.Style.STROKE);
            canvas2.drawPath(c726190STu2.LIZIZ, c726190STu2.LIZ);
            c726190STu2.LIZIZ.reset();
        }
        if (!StringsKt__StringsKt.isBlank(this.I)) {
            LJII(canvas2, true);
        }
        if (this.C.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Drawable drawable = getContext().getDrawable(R.drawable.__res_0x7f08271c);
            if (drawable != null) {
                canvas2 = canvas2;
                canvas2.drawRect(0.0f, 0.0f, C0SW1.LIZ(this.f14154O), C0SW1.LIZ(16.0f), this.s);
                float fLIZ = C0SW1.LIZ(3.0f);
                float fLIZ2 = C0SW1.LIZ(2.0f);
                canvas2.save();
                canvas2.translate(fLIZ, fLIZ2);
                drawable.setBounds(0, (int) fLIZ2, (drawable.getIntrinsicWidth() * 2) / 3, (drawable.getIntrinsicHeight() * 2) / 3);
                drawable.draw(canvas2);
                canvas2.restore();
                canvas2.drawText(this.C, (fLIZ * 2) + ((drawable.getIntrinsicWidth() * 2) / 3), this.v, this.x);
            }
            this.N = true;
        } else {
            this.N = false;
        }
        if (this.B == 0.0f) {
            Drawable drawable2 = getContext().getDrawable(R.drawable.__res_0x7f08313f);
            if (drawable2 != null) {
                float fWidth = this.q.width() + C0SW1.LIZ(28.0f);
                canvas2.drawRoundRect(fWidth, C0SW1.LIZ(4.0f), fWidth + C0SW1.LIZ(18.0f), C0SW1.LIZ(20.0f), C0SW1.LIZ(2.0f), C0SW1.LIZ(2.0f), this.s);
                int i6 = (int) fWidth;
                drawable2.setBounds(C0SW1.LIZ(3.0f) + i6, C0SW1.LIZ(7.0f), i6 + C0SW1.LIZ(15.0f), C0SW1.LIZ(19.0f));
                drawable2.draw(canvas2);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        this.M = z2;
        String str2 = String.format("%3.1fx", Arrays.copyOf(new Object[]{Float.valueOf(this.A)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        if (Intrinsics.areEqual(str2, "1.0x") || this.N) {
            return;
        }
        LJI(canvas2, str2);
    }

    public final void LJI(Canvas canvas, String str) {
        float fWidth;
        int iLIZ;
        if (this.M) {
            fWidth = this.q.width();
            iLIZ = C0SW1.LIZ(50.0f);
        } else {
            fWidth = this.q.width();
            iLIZ = C0SW1.LIZ(28.0f);
        }
        float f = fWidth + iLIZ;
        this.w.getTextBounds(str, 0, str.length(), this.r);
        canvas.drawRoundRect(f, C0SW1.LIZ(4.0f), this.r.width() + f + C0SW1.LIZ(8.0f), C0SW1.LIZ(20.0f), C0SW1.LIZ(2.0f), C0SW1.LIZ(2.0f), this.s);
        canvas.drawText(str, f + C0SW1.LIZ(4.0f), C0SW1.LIZ(15.0f), this.w);
    }

    public final void LJII(Canvas canvas, boolean z) {
        int i;
        Paint paint = this.s;
        int i2 = C358790DvG.LIZ;
        paint.setColor(C358790DvG.LIZ(getAlpha(), Q));
        if (C726180STt.LIZ[this.y.ordinal()] == 2) {
            i = R.drawable.__res_0x7f082795;
        } else {
            i = R.drawable.__res_0x7f082794;
        }
        Drawable drawable = getContext().getDrawable(i);
        if (drawable != null) {
            drawable.setBounds(C0SW1.LIZ(6.0f), C0SW1.LIZ(5.0f), C0SW1.LIZ(17.0f), C0SW1.LIZ(18.0f));
            drawable.draw(canvas);
            this.p.setTextSize(AudioItemHolder.f14151m);
            TextPaint textPaint = this.p;
            String str = this.I;
            textPaint.getTextBounds(str, 0, str.length(), this.q);
            this.p.setColor(C358790DvG.LIZ(getAlpha(), -1));
            if (z) {
                canvas.drawRoundRect(C0SW1.LIZ(4.0f), C0SW1.LIZ(4.0f), C0SW1.LIZ(22.0f) + this.q.width(), C0SW1.LIZ(20.0f), C0SW1.LIZ(2.0f), C0SW1.LIZ(2.0f), this.s);
            }
            canvas.drawText(this.I, C0SW1.LIZ(18.0f), C0SW1.LIZ(15.0f), this.p);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setPadding(C0SW1.LIZ(8.0f), C0SW1.LIZ(6.0f), 0, C0SW1.LIZ(6.0f));
    }
}
