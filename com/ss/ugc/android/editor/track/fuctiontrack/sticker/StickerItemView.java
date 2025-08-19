package com.ss.ugc.android.editor.track.fuctiontrack.sticker;

import X.AbstractC726050STg;
import X.C0SUG;
import X.C0SW1;
import X.C0XNL;
import X.C726000STb;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.fuctiontrack.video.DividerPainter;
import defpackage.v2;
import java.util.Iterator;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes10.dex */
public class StickerItemView extends AbstractC726050STg implements CoroutineScope {
    public static final int E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5E76EE");
    public static final int F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5E76EE");
    public static final int G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECC66B");
    public static final int H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5674E");
    public boolean A;
    public boolean B;
    public Bitmap C;
    public String D;
    public String g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f14157m;
    public final DividerPainter n;
    public final TextPaint o;
    public final TextPaint p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f14158t;
    public boolean u;
    public final Path v;
    public final float w;
    public final Rect x;
    public Bitmap y;
    public final CoroutineDispatcher z;

    public void LJI(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // X.InterfaceC726240STz
    public final boolean LIZIZ() {
        return this.i;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public int getBgColor() {
        return this.l;
    }

    @Override // X.AbstractC726050STg
    public float getClipLength() {
        return this.j;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.z;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public boolean getDrawDivider() {
        return this.h;
    }

    public final String getPreviewIcon() {
        return this.g;
    }

    public final boolean getShouldDrawTextFlag() {
        return this.B;
    }

    public final String getText() {
        return this.D;
    }

    @Override // X.AbstractC726050STg
    public float getTimelineScale() {
        return this.k;
    }

    private final float getLineHeight() {
        return C0SW1.LIZ(7.0f);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (this.y != null) {
            this.y = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setBgColor(int i) {
        this.l = i;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setClipLength(float f) {
        this.j = f;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setItemSelected(boolean z) {
        this.i = z;
    }

    public final void setPreviewIcon(String str) {
        this.g = str;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setTimelineScale(float f) {
        this.k = f;
    }

    @Override // X.AbstractC726050STg, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.i) {
            LIZJ(canvas);
        }
        getNleTrackSlot();
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setDrawDivider(boolean z) {
        if (this.h != z) {
            this.h = z;
            invalidate();
        }
    }

    public final void setShouldDrawTextFlag(boolean z) {
        if (z != this.B) {
            this.B = z;
            invalidate();
        }
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(value, this.D)) {
            this.D = value;
            invalidate();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.st.sti12", "com_ss_ugc_android_editor_track_fuctiontrack_sticker_StickerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setSegment(NLETrackSlot slot) {
        NLEStyStickerAnim nLEStyStickerAnimLIZIZ;
        String strLIZIZ;
        String strLJ;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(slot, "slot");
        setNleTrackSlot(slot);
        NLESegment nLESegmentLJJLIIIJILLIZJL = slot.LJJLIIIJILLIZJL();
        String strRelease = "";
        if (NLESegmentInfoSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL) != null) {
            Integer num = ThemeStore.LJIIJ().LJIIL;
            if (num != null) {
                Intrinsics.checkNotNull(num);
                Context context = getContext();
                Integer num2 = ThemeStore.LJIIJ().LJIIL;
                if (num2 != null) {
                    Intrinsics.checkNotNull(num2);
                } else {
                    num2 = null;
                }
                Intrinsics.checkNotNull(num2);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, num2.intValue());
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = E;
            }
            setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            setText("");
        }
        NLESegmentImageSticker nLESegmentImageStickerLJIIIZ = NLESegmentImageSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentImageStickerLJIIIZ != null) {
            setBgColor(F);
            setText("");
            NLEResourceNode nLEResourceNodeLJIIJ = nLESegmentImageStickerLJIIIZ.LJIIJ();
            if (nLEResourceNodeLJIIJ != null) {
                strLJ = nLEResourceNodeLJIIJ.LJ();
            } else {
                strLJ = null;
            }
            this.g = strLJ;
        } else {
            NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentTextStickerLJIIIZ != null) {
                String strLJIIJ = nLESegmentTextStickerLJIIIZ.LJIIJ();
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getContent(...)");
                setText(strLJIIJ);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = G;
                Integer num3 = ThemeStore.LJIIJ().LJIILIIL;
                if (num3 != null) {
                    Intrinsics.checkNotNull(num3);
                    Context context2 = getContext();
                    Integer num4 = ThemeStore.LJIIJ().LJIILIIL;
                    if (num4 != null) {
                        Intrinsics.checkNotNull(num4);
                    } else {
                        num4 = null;
                    }
                    Intrinsics.checkNotNull(num4);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, num4.intValue());
                }
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = H;
                if (ThemeStore.LIZJ() != null) {
                    Context context3 = getContext();
                    Integer numLIZJ = ThemeStore.LIZJ();
                    Intrinsics.checkNotNull(numLIZJ);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, numLIZJ.intValue());
                }
                if (Intrinsics.areEqual(nLESegmentTextStickerLJIIIZ.getExtra("type"), "subtitle")) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
                }
                setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
        }
        NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentTextTemplateLIZJ != null) {
            for (int i = 0; i < nLESegmentTextTemplateLIZJ.LJFF().size(); i++) {
                if (i != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append('\\');
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                Iterator<NLETextTemplateClip> it = nLESegmentTextTemplateLIZJ.LJFF().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        NLETextTemplateClip next = it.next();
                        if (next.LIZLLL() == i) {
                            strLIZIZ = next.LIZIZ();
                            break;
                        }
                    } else {
                        strLIZIZ = null;
                        break;
                    }
                }
                sb2.append(strLIZIZ);
                strRelease = StringBuilderCache.release(sb2);
            }
            setText(strRelease);
            setBgColor(G);
        }
        NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentStickerLIZ != null && (nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ()) != null) {
            if (nLEStyStickerAnimLIZIZ.LIZLLL()) {
                long jLIZJ = nLEStyStickerAnimLIZIZ.LIZJ();
                long duration = slot.getDuration();
                this.f14158t = jLIZJ;
                this.q = duration;
                this.u = true;
                invalidate();
                return;
            }
            long jLIZJ2 = nLEStyStickerAnimLIZIZ.LIZJ();
            long jLJFF = nLEStyStickerAnimLIZIZ.LJFF();
            long duration2 = slot.getDuration();
            this.r = jLIZJ2;
            this.s = jLJFF;
            this.q = duration2;
            this.u = false;
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x024d  */
    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView.LIZJ(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = true;
        this.k = C726000STb.LIZIZ();
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#51c7b1");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f14157m = paint;
        this.n = new DividerPainter(this);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(C0SUG.LIZ);
        textPaint.setStrokeWidth(C0SW1.LIZ(1.0f));
        textPaint.setStyle(Paint.Style.FILL);
        this.o = textPaint;
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setColor(-1);
        textPaint2.setAntiAlias(true);
        textPaint2.setTextSize(C0SW1.LIZ(11.0f));
        textPaint2.setStrokeWidth(C0SW1.LIZ(1.0f));
        textPaint2.setStyle(Paint.Style.FILL);
        this.p = textPaint2;
        this.v = new Path();
        this.w = C0SW1.LIZ(2.0f);
        this.x = new Rect();
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        this.D = "";
    }

    public final void LJFF(Canvas canvas, float f, boolean z) {
        float measuredWidth;
        float f2;
        int iLIZ = C0SW1.LIZ(4.0f);
        float fMax = Math.max(f * (getMeasuredWidth() - (getPaddingStart() + getPaddingEnd())), 0.0f);
        if (z) {
            measuredWidth = getPaddingStart();
            f2 = fMax + measuredWidth;
        } else {
            measuredWidth = getMeasuredWidth() - getPaddingStart();
            f2 = measuredWidth - fMax;
        }
        float lineHeight = getLineHeight();
        int color = this.o.getColor();
        Paint.Style style = this.o.getStyle();
        this.o.getStrokeWidth();
        this.o.setColor(-1);
        TextPaint textPaint = this.o;
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setStrokeJoin(Paint.Join.MITER);
        int iSave = canvas.save();
        int iLIZ2 = C0SW1.LIZ(3.0f);
        this.v.reset();
        this.v.moveTo(measuredWidth, lineHeight);
        this.v.lineTo(f2, lineHeight);
        if (z) {
            this.v.lineTo(f2 - iLIZ, lineHeight - iLIZ2);
        } else {
            this.v.lineTo(f2 + iLIZ, lineHeight - iLIZ2);
        }
        canvas.drawPath(this.v, textPaint);
        canvas.restoreToCount(iSave);
        this.o.setColor(color);
        this.o.setStyle(style);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.o.setTextSize(C0SW1.LIZ(10.0f));
        int iLIZ = C0SW1.LIZ(8.0f);
        setPadding(iLIZ, 0, iLIZ, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(android.content.Context r8, java.lang.String r9, int r10, int r11, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView$loadBitmap$1
            if (r0 == 0) goto L21
            r6 = r12
            com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView$loadBitmap$1 r6 = (com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView$loadBitmap$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L2f
            if (r0 != r3) goto L27
            goto L59
        L21:
            com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView$loadBitmap$1 r6 = new com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView$loadBitmap$1
            r6.<init>(r7, r12)
            goto L12
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy<com.ss.ugc.android.editor.base.EditorSDK> r0 = com.ss.ugc.android.editor.base.EditorSDK.LIZLLL     // Catch: java.lang.Throwable -> L62
            com.ss.ugc.android.editor.base.EditorSDK r0 = X.C723210SIi.LIZ()     // Catch: java.lang.Throwable -> L62
            X.0SV7 r2 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L62
            if (r2 == 0) goto L57
            X.0LW1 r1 = new X.0LW1     // Catch: java.lang.Throwable -> L62
            r1.<init>()     // Catch: java.lang.Throwable -> L62
            r1.LIZIZ(r10)     // Catch: java.lang.Throwable -> L62
            r1.LIZ(r11)     // Catch: java.lang.Throwable -> L62
            X.0LW2 r0 = new X.0LW2     // Catch: java.lang.Throwable -> L62
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L62
            r6.label = r3     // Catch: java.lang.Throwable -> L62
            java.lang.Object r1 = r2.LIZJ(r8, r9, r0, r6)     // Catch: java.lang.Throwable -> L62
            if (r1 != r4) goto L5c
            return r4
        L57:
            r1 = r5
            goto L5e
        L59:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L62
        L5c:
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1     // Catch: java.lang.Throwable -> L62
        L5e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L62
            goto L75
        L62:
            r4 = move-exception
            java.lang.String r3 = "c.s.u.a.ed.tr.fuc.st.sti12"
            java.lang.String r2 = "lobit"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L75:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L7c
            return r1
        L7c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView.LJII(android.content.Context, java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
