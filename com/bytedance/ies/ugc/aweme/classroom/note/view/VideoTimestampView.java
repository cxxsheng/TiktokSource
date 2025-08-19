package com.bytedance.ies.ugc.aweme.classroom.note.view;

import X.C0LWW;
import X.C0XNL;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class VideoTimestampView extends LinearLayout {
    public final long a;
    public final long b;
    public final Lazy c;
    public final Lazy d;
    public int e;
    public Function1<? super Integer, Unit> f;

    private final Random getRandom() {
        return (Random) this.d.getValue();
    }

    private final TextView getTimestampView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.v.VideoTimestampView", "com_bytedance_ies_ugc_aweme_classroom_note_view_VideoTimestampView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) {
        float f;
        DisplayMetrics displayMetrics;
        CharSequence text = getTimestampView().getText();
        if (text == null) {
            text = "";
        }
        if (str.length() != text.length()) {
            if (str.length() < 6) {
                f = 55;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 71;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.e;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                Function1<? super Integer, Unit> function1 = this.f;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(this.e));
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        getTimestampView().setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTimestampView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 3600000L;
        this.b = 24 * 3600000;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 75));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(67));
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 55, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06cf, this, true);
        setBackgroundResource(R.drawable.__res_0x7f080ff4);
        setOrientation(0);
    }

    public final void LIZ(long j, boolean z) {
        long j2;
        long jNextLong;
        int iIntValue;
        if (z) {
            if (Intrinsics.areEqual(C0LWW.LIZ(j), getTimestampView().getText())) {
                return;
            }
            CharSequence text = getTimestampView().getText();
            if (text == null) {
                text = "00:00";
            }
            String timeStr = text.toString();
            Intrinsics.checkNotNullParameter(timeStr, "timeStr");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) timeStr, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty() && listSplit$default.size() <= 3) {
                int i = 0;
                long j3 = 0;
                for (Object obj : CollectionsKt___CollectionsKt.reversed(listSplit$default)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    for (int i3 = 0; i3 < i; i3++) {
                        iIntValue *= 60;
                    }
                    j3 += iIntValue;
                    i = i2;
                }
                j2 = j3 * 1000;
            } else {
                j2 = 0;
            }
            if (j < this.a) {
                jNextLong = getRandom().nextLong(0L, this.a);
            } else {
                jNextLong = getRandom().nextLong(this.a, this.b);
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) j2, (int) jNextLong, (int) j);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 20));
            valueAnimatorOfInt.start();
            return;
        }
        LIZIZ(C0LWW.LIZ(j));
    }
}
