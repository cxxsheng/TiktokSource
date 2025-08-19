package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C915890Zpg;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RollingCoinNumber extends FrameLayout {
    public final List<RollingDigitView> a;

    public final long getRollingDuration() {
        return 1300L;
    }

    public final View LIZIZ(boolean z) {
        String str;
        TextView textView = new TextView(getContext());
        if (z) {
            str = ",|";
        } else {
            str = " |";
        }
        textView.setText(str);
        textView.setTextSize(C915890Zpg.LIZ(4));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextAlignment(3);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b2ffffff"));
        return textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.RollingCoinNumber", "com_ss_android_ugc_aweme_feed_ui_RollingCoinNumber_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTo(int i) {
        Iterator it = ((ArrayList) this.a).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((RollingDigitView) next).setTo(LIZ(i, i2));
            i2 = i3;
        }
    }

    public static int LIZ(int i, int i2) {
        char cCharAt;
        String strValueOf = String.valueOf(i);
        int length = (strValueOf.length() - 1) - i2;
        if (length >= 0 && length < strValueOf.length()) {
            cCharAt = strValueOf.charAt(length);
        } else {
            cCharAt = '0';
        }
        return Integer.parseInt(String.valueOf(cCharAt));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollingCoinNumber(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList(4);
        int i = 0;
        do {
            arrayList.add(new RollingDigitView(context));
            i++;
        } while (i < 4);
        this.a = arrayList;
        setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f08430c, null));
        setPadding(C915890Zpg.LIZIZ(2), 0, C915890Zpg.LIZIZ(4), 0);
        Object obj = arrayList.get(2);
        int i2 = RollingDigitView.d;
        int i3 = i2 * 2;
        int i4 = i2 * 3;
        for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(arrayList.get(3), 0), TuplesKt.to(obj, Integer.valueOf(i2)), TuplesKt.to(arrayList.get(1), Integer.valueOf(i3)), TuplesKt.to(arrayList.get(0), Integer.valueOf(i4)), TuplesKt.to(LIZIZ(true), Integer.valueOf(i2 - C915890Zpg.LIZIZ(4))), TuplesKt.to(LIZIZ(false), Integer.valueOf(i3 - C915890Zpg.LIZIZ(4))), TuplesKt.to(LIZIZ(false), Integer.valueOf(i4 - C915890Zpg.LIZIZ(4)))})) {
            View view = (View) pair.getFirst();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 16);
            layoutParams.setMarginStart(iIntValue);
            addView(view, layoutParams);
        }
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ResourcesCompat.getDrawable(imageView.getResources(), R.drawable.__res_0x7f084349, null));
        int i5 = (int) RollingDigitView.f;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i5, i5, 16);
        layoutParams2.setMarginStart((RollingDigitView.d * 4) - C915890Zpg.LIZIZ(3));
        addView(imageView, layoutParams2);
    }
}
