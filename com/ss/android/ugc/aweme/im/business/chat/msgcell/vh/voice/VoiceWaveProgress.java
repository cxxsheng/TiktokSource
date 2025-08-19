package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice;

import X.C0XNL;
import X.InterfaceC1076610e0u;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VoiceWaveProgress extends ProgressBar {
    public static final /* synthetic */ int G = 0;
    public int A;
    public int B;
    public int C;
    public final float D;
    public final float E;
    public long F;
    public final int a;
    public final List<Float> b;
    public final List<Float> c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final Float[] f10508m;
    public final LinearGradient n;
    public final LinearGradient o;
    public Long p;
    public Integer q;
    public int r;
    public List<Float> s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f10509t;
    public InterfaceC1076610e0u u;
    public Float v;
    public float w;
    public boolean x;
    public boolean y;
    public int z;

    public final Long getDuration() {
        return this.p;
    }

    public final List<Float> getFakeWaveHeightList() {
        return this.b;
    }

    public final InterfaceC1076610e0u getListener() {
        return this.u;
    }

    public final int getMAX_PROGRESS() {
        return this.a;
    }

    public final int getMaxWaveSize() {
        return this.r;
    }

    public final List<Float> getOptFakeWaveHeightList() {
        return this.c;
    }

    public final Float getPlayProgress() {
        return this.v;
    }

    public final Paint getReachedPaint() {
        return this.i;
    }

    public final Paint getStrengthenLinePaint() {
        return this.k;
    }

    public final Paint getUnReachedPaint() {
        return this.j;
    }

    public final float getWaveInterval() {
        return this.g;
    }

    public final List<Float> getWaveList() {
        return this.s;
    }

    public final float getWaveMaxHeight() {
        return this.e;
    }

    public final float getWaveMinHeight() {
        return this.f;
    }

    public final Float getWaveProgress() {
        return this.v;
    }

    public final float getWaveRadius() {
        return this.h;
    }

    public final Integer getWaveSize() {
        return this.q;
    }

    public final Integer getWaveTotalWidth() {
        return this.f10509t;
    }

    public final float getWaveViewHeight() {
        return this.l;
    }

    public final float getWaveWidth() {
        return this.d;
    }

    /* renamed from: getWaveWidth, reason: collision with other method in class */
    public final int m896getWaveWidth() {
        Integer num = this.q;
        if (num == null) {
            return 0;
        }
        if (this.f10509t == null) {
            Intrinsics.checkNotNull(num);
            float fIntValue = num.intValue();
            float f = this.d;
            float f2 = this.g;
            this.f10509t = Integer.valueOf((int) (((fIntValue * (f + f2)) - f2) + (f / 2)));
        }
        Integer num2 = this.f10509t;
        Intrinsics.checkNotNull(num2);
        return num2.intValue();
    }

    public final void setDuration(Long l) {
        this.p = l;
    }

    public final void setListener(InterfaceC1076610e0u interfaceC1076610e0u) {
        this.u = interfaceC1076610e0u;
    }

    public final void setMaxWaveSize(int i) {
        this.r = i;
    }

    public final void setWaveList(List<Float> list) {
        this.s = list;
    }

    public final void setWaveProgress(Float f) {
        this.v = f;
    }

    public final void setWaveSize(Integer num) {
        this.q = num;
    }

    public final void setWaveTotalWidth(Integer num) {
        this.f10509t = num;
    }

    public final void setPlayProgress(float f) {
        int i;
        this.v = Float.valueOf(f);
        if (f < 0.0f) {
            i = 0;
        } else if (f > 1.0f) {
            i = this.a;
        } else {
            i = (int) (this.a * f);
        }
        setProgress(i);
    }

    public final float LIZLLL(MotionEvent motionEvent) {
        if (motionEvent.getRawX() <= this.z) {
            return 0.0f;
        }
        if (motionEvent.getRawX() >= this.A) {
            return 1.0f;
        }
        return (motionEvent.getRawX() - this.z) / getWidth();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.voi.VoiceWaveProgress", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_voice_VoiceWaveProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<Float> list = this.s;
        if (list != null && !list.isEmpty()) {
            getWidth();
            getPaddingLeft();
            getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            float fM896getWaveWidth = m896getWaveWidth();
            float progress = fM896getWaveWidth - ((1 - ((getProgress() * 1.0f) / getMax())) * fM896getWaveWidth);
            if (progress < fM896getWaveWidth) {
                canvas.drawLine(progress, this.l, progress, 0.0f, this.k);
            }
            List<Float> list2 = this.s;
            if (list2 != null) {
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    float fFloatValue = ((Number) obj).floatValue();
                    Integer num = this.q;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (i >= iIntValue) {
                        return;
                    }
                    float f = i;
                    float f2 = this.d;
                    float f3 = this.g;
                    float f4 = f * (f2 + f3);
                    float f5 = (f * (f3 + f2)) + f2;
                    float f6 = height;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    float fLIZIZ = (f6 - DuxUnitExtensionKt.LIZIZ(context, fFloatValue)) / 2.0f;
                    float f7 = f6 - fLIZIZ;
                    if (f5 <= progress) {
                        LIZIZ(canvas, f4, fLIZIZ, f5, f7, this.i);
                    } else if (f4 > progress) {
                        LIZIZ(canvas, f4, fLIZIZ, f5, f7, this.j);
                    } else {
                        LIZIZ(canvas, f4, fLIZIZ, f5, f7, this.j);
                        double dAcos = Math.acos((((f4 + f5) / 2) - progress) / this.h);
                        double d = (dAcos / 3.141592653589793d) * 180.0f;
                        float fSin = (float) (this.h * Math.sin(dAcos));
                        Path path = new Path();
                        RectF rectF = new RectF(f4, fLIZIZ, f5, (this.h * 2.0f) + fLIZIZ);
                        RectF rectF2 = new RectF(f4, f7 - (this.h * 2.0f), f5, f7);
                        path.moveTo(f4, this.h + fLIZIZ);
                        float f8 = (float) d;
                        path.arcTo(rectF, -180.0f, f8, false);
                        path.lineTo(progress, (this.h + fLIZIZ) - fSin);
                        path.lineTo(progress, (f7 - this.h) + fSin);
                        path.arcTo(rectF2, 180.0f - f8, f8, false);
                        path.lineTo(f4, f7 - this.h);
                        path.lineTo(f4, fLIZIZ + this.h);
                        path.close();
                        canvas.drawPath(path, this.i);
                    }
                    i = i2;
                }
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Integer num = this.q;
        if (num != null) {
            num.intValue();
            setMeasuredDimension(m896getWaveWidth(), i2);
        }
    }

    public static List LIZJ(int i, List list) {
        if (list.size() <= i) {
            return list;
        }
        double dFloatValue = 0.0d;
        while (list.iterator().hasNext()) {
            dFloatValue += ((Number) ((Pair) r2.next()).getSecond()).floatValue();
        }
        double size = dFloatValue / list.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) ((Pair) obj).getSecond()).floatValue() > size) {
                arrayList.add(obj);
            }
        }
        return LIZJ(i, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }

    public final boolean LJ(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1076610e0u interfaceC1076610e0u = this.u;
        boolean z = true;
        if (interfaceC1076610e0u == null || !interfaceC1076610e0u.LJII()) {
            return false;
        }
        if (event.getAction() == 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            int i = iArr[0];
            this.z = i;
            this.B = iArr[1];
            this.A = i + getWidth();
            this.C = this.B + getHeight();
            if (event.getRawX() < this.z || event.getRawX() > this.A || event.getRawY() > this.C || event.getRawY() < this.B) {
                z = false;
            }
            this.y = z;
            if (z) {
                this.w = event.getRawX();
                event.getRawY();
                this.F = System.currentTimeMillis();
                this.x = false;
            } else {
                this.w = 0.0f;
                this.F = 0L;
                this.y = false;
                this.x = false;
            }
            return this.y;
        }
        if (!this.y) {
            return false;
        }
        int action = event.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    InterfaceC1076610e0u interfaceC1076610e0u2 = this.u;
                    if (interfaceC1076610e0u2 != null) {
                        interfaceC1076610e0u2.LIZ();
                    }
                    this.w = 0.0f;
                    this.F = 0L;
                    this.y = false;
                    this.x = false;
                }
            } else if (Math.abs(event.getRawX() - this.w) >= this.D || this.x) {
                this.x = true;
                InterfaceC1076610e0u interfaceC1076610e0u3 = this.u;
                if (interfaceC1076610e0u3 != null) {
                    interfaceC1076610e0u3.LJIIIIZZ(LIZLLL(event));
                    return true;
                }
            }
            return true;
        }
        if (Math.abs(event.getRawX() - this.w) < this.D && !this.x) {
            if (System.currentTimeMillis() - this.F >= this.E) {
                InterfaceC1076610e0u interfaceC1076610e0u4 = this.u;
                if (interfaceC1076610e0u4 != null) {
                    interfaceC1076610e0u4.LIZIZ(true);
                }
            } else {
                InterfaceC1076610e0u interfaceC1076610e0u5 = this.u;
                if (interfaceC1076610e0u5 != null) {
                    interfaceC1076610e0u5.LIZIZ(false);
                }
            }
        } else {
            InterfaceC1076610e0u interfaceC1076610e0u6 = this.u;
            if (interfaceC1076610e0u6 != null) {
                interfaceC1076610e0u6.LJIIJ(LIZLLL(event));
            }
        }
        this.w = 0.0f;
        this.F = 0L;
        this.y = false;
        this.x = false;
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceWaveProgress(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        float f;
        float f2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 100;
        Float fValueOf = Float.valueOf(7.6f);
        Float fValueOf2 = Float.valueOf(9.2f);
        Float fValueOf3 = Float.valueOf(10.8f);
        Float fValueOf4 = Float.valueOf(12.4f);
        Float fValueOf5 = Float.valueOf(14.0f);
        Float fValueOf6 = Float.valueOf(15.6f);
        Float fValueOf7 = Float.valueOf(6.0f);
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6, fValueOf5, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf7, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf7, fValueOf7, fValueOf7, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6});
        Float fValueOf8 = Float.valueOf(8.0f);
        Float fValueOf9 = Float.valueOf(10.0f);
        Float fValueOf10 = Float.valueOf(12.0f);
        Float fValueOf11 = Float.valueOf(16.0f);
        Float fValueOf12 = Float.valueOf(4.0f);
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf7, fValueOf8, fValueOf9, fValueOf10, fValueOf5, fValueOf11, fValueOf5, fValueOf10, fValueOf9, fValueOf8, fValueOf7, fValueOf12, fValueOf10, fValueOf9, fValueOf8, fValueOf7, fValueOf12, fValueOf12, fValueOf12, fValueOf7, fValueOf8, fValueOf9, fValueOf10, fValueOf9, fValueOf8, fValueOf7, fValueOf8, fValueOf9, fValueOf10, fValueOf5, fValueOf11});
        float f3 = 2.5f * context.getResources().getDisplayMetrics().density;
        this.d = f3;
        if (ABIMExperienceOptPart1.LIZ()) {
            f = 26.0f;
        } else {
            f = 32.0f;
        }
        this.e = f;
        if (ABIMExperienceOptPart1.LIZ()) {
            f2 = 4.0f;
        } else {
            f2 = 6.0f;
        }
        this.f = f2;
        this.g = 3.5f * context.getResources().getDisplayMetrics().density;
        this.h = f3 / 2;
        Paint paint = new Paint();
        this.i = paint;
        Paint paint2 = new Paint();
        this.j = paint2;
        Paint paint3 = new Paint();
        this.k = paint3;
        float dimension = getResources().getDimension(R.dimen.__res_0x7f070663);
        this.l = dimension;
        Integer[] numArr = {Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0610fe)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0610fb)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0610fe))};
        Integer[] numArr2 = {Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060106)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060fdb)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060106))};
        Float[] fArr = {Float.valueOf(0.0f), Float.valueOf(0.52f), Float.valueOf(1.0f)};
        this.f10508m = fArr;
        this.n = new LinearGradient(0.0f, 0.0f, 0.0f, dimension, ArraysKt___ArraysKt.toIntArray(numArr), ArraysKt___ArraysKt.toFloatArray(fArr), Shader.TileMode.CLAMP);
        this.o = new LinearGradient(0.0f, 0.0f, 0.0f, dimension, ArraysKt___ArraysKt.toIntArray(numArr2), ArraysKt___ArraysKt.toFloatArray(fArr), Shader.TileMode.CLAMP);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        paint3.setStrokeWidth(DuxUnitExtensionKt.LIZIZ(context, 1.0f));
        this.r = UserPublishActiveness.INVALID_VALUE;
        this.D = 5.0f;
        this.E = 200.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0280, code lost:
    
        if (r24 != false) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0221  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r16v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent r23, boolean r24, java.lang.Integer r25) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.VoiceWaveProgress.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent, boolean, java.lang.Integer):void");
    }

    public final void LIZIZ(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        Path path = new Path();
        RectF rectF = new RectF(f, f2, f3, (this.h * 2.0f) + f2);
        RectF rectF2 = new RectF(f, f4 - (this.h * 2.0f), f3, f4);
        path.moveTo(f, this.h + f2);
        path.arcTo(rectF, -180.0f, 180.0f, true);
        path.lineTo(f3, f4 - this.h);
        path.arcTo(rectF2, 0.0f, 180.0f, true);
        path.lineTo(f, f2 + this.h);
        path.close();
        if (canvas != null) {
            canvas.drawPath(path, paint);
        }
    }
}
