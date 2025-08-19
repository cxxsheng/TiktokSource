package com.ss.android.ugc.aweme.longvideonew;

import X.AbstractC1366260lY5;
import X.C1366200lXz;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class VideoSeekBarControlV1$chapterMapper$1$1 extends FunctionReferenceImpl implements Function2<MotionEvent, Float, Integer> {
    public VideoSeekBarControlV1$chapterMapper$1$1(Object obj) {
        super(2, obj, C1366200lXz.class, "mapping", "mapping(Landroid/view/MotionEvent;F)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(MotionEvent motionEvent, Float f) {
        return invoke(motionEvent, f.floatValue());
    }

    public final Integer invoke(MotionEvent p0, float f) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Integer.valueOf(((AbstractC1366260lY5) this.receiver).LIZJ(f, p0));
    }
}
