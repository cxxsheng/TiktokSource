package com.ss.android.ugc.aweme.search.asr.ui;

import X.C0X39;
import X.C0X3A;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.absettings.AsrVisualizerSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAIVoiceHotZoneIncreaseExperiment;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class AsrVisualizerView extends View {
    public final boolean a;
    public final Paint b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public int i;
    public final int j;
    public List<Double> k;
    public List<Double> l;

    /* renamed from: m, reason: collision with root package name */
    public List<Double> f12032m;
    public List<Double> n;
    public final long o;
    public int p;
    public final int q;
    public boolean r;
    public final Lazy s;

    private final C0X39 getBreakPointChangeListener() {
        return (C0X39) this.s.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.asr.ui.AsrVisualizerView", "com_ss_android_ugc_aweme_search_asr_ui_AsrVisualizerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAudioData(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (!this.a) {
            return;
        }
        int i = this.i;
        double[] dArr = new double[i];
        try {
            C0X3A.LIZIZ(C0X3A.LIZ(bytes), dArr, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.asr.uti.AudioHelper", "getPercentageAmplitudes", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
        }
        this.k = ArraysKt___ArraysKt.toMutableList(dArr);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Object obj;
        Object obj2;
        int i;
        Object objValueOf;
        double d;
        double d2;
        double d3;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.a) {
            return;
        }
        boolean z = this.r;
        Double dValueOf = Double.valueOf(0.0d);
        if (z) {
            this.r = false;
            int i3 = this.i;
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(dValueOf);
            }
            this.l = arrayList;
            this.f12032m = new ArrayList(this.k);
            int i5 = this.i;
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList2.add(dValueOf);
            }
            this.n = arrayList2;
            this.p = 0;
        } else if (this.p == this.q) {
            this.l = new ArrayList(this.f12032m);
            this.f12032m = new ArrayList(this.k);
            this.p = 0;
        } else {
            int i7 = this.i;
            for (int i8 = 0; i8 < i7; i8++) {
                List<Double> list = this.l;
                if (i8 >= 0 && i8 < ((ArrayList) list).size()) {
                    obj = ((ArrayList) list).get(i8);
                } else {
                    obj = dValueOf;
                }
                double dDoubleValue = ((Number) obj).doubleValue();
                List<Double> list2 = this.f12032m;
                if (i8 >= 0 && i8 < ((ArrayList) list2).size()) {
                    obj2 = ((ArrayList) list2).get(i8);
                } else {
                    obj2 = dValueOf;
                }
                double dDoubleValue2 = ((Number) obj2).doubleValue() - dDoubleValue;
                if (((ArrayList) this.n).size() <= i8) {
                    break;
                }
                ((ArrayList) this.n).set(i8, Double.valueOf(dDoubleValue + ((dDoubleValue2 * this.p) / this.q)));
            }
            this.p++;
        }
        int i9 = 2;
        int width = getWidth() - (this.c * 2);
        int i10 = this.i;
        if ((this.f * i10) + (this.h * (i10 - 1)) > width && (i2 = this.j) <= i10) {
            i = i10;
            while (true) {
                int i11 = i - 1;
                if ((this.f * i) + (this.h * i11) <= width) {
                    break;
                } else if (i == i2) {
                    break;
                } else {
                    i = i11;
                }
            }
            i = i10;
        } else {
            i = i10;
        }
        int width2 = (getWidth() - ((this.f * i) + (this.h * (i - 1)))) / 2;
        int i12 = this.d - this.e;
        ArrayList arrayList3 = (ArrayList) this.n;
        if (!arrayList3.isEmpty()) {
            for (int i13 = 0; i13 < i; i13++) {
                int size = ((arrayList3.size() - i) / i9) + i13;
                if (size >= 0 && size < arrayList3.size()) {
                    objValueOf = arrayList3.get(size);
                } else {
                    objValueOf = Double.valueOf(0.0d);
                }
                double dDoubleValue3 = ((Number) objValueOf).doubleValue();
                double d4 = this.e;
                double d5 = i12;
                if (dDoubleValue3 < 0.005d) {
                    d = 0.0d;
                } else if (dDoubleValue3 < 0.01d) {
                    d = dDoubleValue3 * 40;
                } else {
                    if (dDoubleValue3 < 0.02d) {
                        d2 = (dDoubleValue3 - 0.01d) * 20;
                        d3 = 0.4d;
                    } else if (dDoubleValue3 < 0.03d) {
                        d2 = (dDoubleValue3 - 0.02d) * 20;
                        d3 = 0.6d;
                    } else if (dDoubleValue3 < 0.04d) {
                        d2 = (dDoubleValue3 - 0.03d) * 10;
                        d3 = 0.8d;
                    } else if (dDoubleValue3 < 0.05d) {
                        d2 = (dDoubleValue3 - 0.04d) * 10;
                        d3 = 0.9d;
                    } else {
                        d = 1.0d;
                    }
                    d = d2 + d3;
                }
                double d6 = d4 + (d5 * d);
                int i14 = width2 + ((this.f + this.h) * i13);
                float f = i14;
                float f2 = (float) d6;
                i9 = 2;
                float f3 = 2;
                float height = (getHeight() - f2) / f3;
                float f4 = i14 + this.f;
                float height2 = (getHeight() + f2) / f3;
                float f5 = this.g;
                canvas.drawRoundRect(f, height, f4, height2, f5, f5, this.b);
            }
        }
        postInvalidateDelayed(this.o);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsrVisualizerView(Context context, AttributeSet attributeSet) {
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ((Boolean) AsrVisualizerSettings.LIZ.getValue()).booleanValue();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setColor(-1);
        this.b = paint;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Lazy lazy = SearchAIVoiceHotZoneIncreaseExperiment.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            f = 26;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 20;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            f2 = 5;
            displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f2 = 6;
            displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
        float f3 = 3;
        this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.i = 36;
        this.j = 20;
        ArrayList arrayList = new ArrayList(36);
        for (int i = 0; i < 36; i++) {
            arrayList.add(Double.valueOf(0.0d));
        }
        this.k = arrayList;
        int i2 = this.i;
        ArrayList arrayList2 = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList2.add(Double.valueOf(0.0d));
        }
        this.l = arrayList2;
        int i4 = this.i;
        ArrayList arrayList3 = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            arrayList3.add(Double.valueOf(0.0d));
        }
        this.f12032m = arrayList3;
        int i6 = this.i;
        ArrayList arrayList4 = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList4.add(Double.valueOf(0.0d));
        }
        this.n = arrayList4;
        this.o = 10L;
        this.q = (int) 4;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 657));
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig(this);
            C0X39 breakPointChangeListener = getBreakPointChangeListener();
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, breakPointChangeListener);
        }
    }
}
