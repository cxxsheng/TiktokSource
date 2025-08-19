package com.ss.android.ugc.aweme.feed.desc.utils;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public final class FeedDescExternalKt {
    public static final <T> Lazy<T> LIZLLL(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) initializer);
    }

    public static final int LJ(double d) {
        if (Double.isNaN(d)) {
            return (int) d;
        }
        return MathKt__MathJVMKt.roundToInt(d);
    }

    public static final int LJFF(float f) {
        if (Float.isNaN(f)) {
            return (int) f;
        }
        return MathKt__MathJVMKt.roundToInt(f);
    }

    public static final int LIZ(Layout layout, int i) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        try {
            return layout.getLineStart(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ut.fee34", "glin1stsaf1", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e, "DescLayout.getLineEndSafely");
            return 0;
        }
    }

    public static final float LIZJ(Layout layout, int i) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        try {
            return layout.getLineWidth(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ut.fee34", "glin1wid1saf1", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e, "DescLayout.getLineWidth");
            return 0.0f;
        }
    }

    public static final SpannableStringBuilder LJII(CharSequence charSequence, boolean z) {
        if (z && (charSequence instanceof SpannableStringBuilder)) {
            return (SpannableStringBuilder) charSequence;
        }
        try {
            if (charSequence == null) {
                charSequence = "";
            }
            return new SpannableStringBuilder(charSequence);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ut.fee34", "spa1strbui", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e, "SpannableStringBuilder.init");
            return new SpannableStringBuilder("");
        }
    }

    public static final float LIZIZ(Layout layout, int i, Function0<Float> fallback) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        float fLIZJ = LIZJ(layout, i);
        if (fLIZJ == 0.0f) {
            return fallback.invoke().floatValue();
        }
        return fLIZJ;
    }

    public static final void LJI(View view, int i, Object obj) {
        if (view != null) {
            try {
                view.setTag(i, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ut.fee34", "setagsaf1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final CharSequence substringSafely(CharSequence charSequence, int i, int i2) {
        int i3;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i >= 0 && i2 >= 0 && (i3 = i2 - i) >= 1 && i2 <= charSequence.length()) {
            if (Character.isHighSurrogate(charSequence.charAt((i3 + i) - 1))) {
                i3--;
            }
            if (i > 0 && Character.isLowSurrogate(charSequence.charAt(i))) {
                i++;
                i3--;
            }
            if (i3 <= 0) {
                i3 = 0;
            }
            try {
                objCreateFailure = charSequence.subSequence(i, i3 + i);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.des2.ut.fee34", "sub7int1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            CharSequence charSequence2 = (CharSequence) objCreateFailure;
            if (charSequence2 == null) {
                return "";
            }
            return charSequence2;
        }
        return charSequence;
    }
}
