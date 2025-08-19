package com.bytedance.android.shopping.store.recommend.widget;

import X.C0XNL;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class PriceTagView extends AppCompatTextView {
    public static final AbsoluteSizeSpan a = new AbsoluteSizeSpan(13, true);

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.rec2.w.PriceTagView", "com_bytedance_android_shopping_store_recommend_widget_PriceTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPrice(long j) {
        String strValueOf;
        long j2 = 100;
        if (j % j2 == 0) {
            strValueOf = String.valueOf(j / j2);
        } else if (j % 10 == 0) {
            strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 100.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        } else {
            strValueOf = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j / 100.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        }
        setText(strValueOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceTagView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setTextSize(1, 11.0f);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = size2 * 1.5f;
        if (size < size2) {
            i = View.MeasureSpec.makeMeasureSpec((int) f, View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence == null) {
            super.setText(charSequence, bufferType);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 165);
        sb.append((Object) charSequence);
        String strRelease = StringBuilderCache.release(sb);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = strRelease.length();
        }
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, a, 1, iIndexOf$default, 33);
        super.setText(spannableString, bufferType);
    }
}
