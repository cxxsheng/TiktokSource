package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video;

import X.C0XNL;
import X.C337470D4s;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoProgressTextLayout extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public final TextView LIZIZ(int i) {
        TextView textView = new TextView(getContext());
        C337470D4s.LJIIIIZZ(24, textView);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(i);
        textView.setLineSpacing(DimensUtilKt.getDpFloat(8), 1.0f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.vi.VideoProgressTextLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_video_VideoProgressTextLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static String LIZ(int i) {
        String strValueOf;
        String strValueOf2;
        int i2 = i / 60;
        int i3 = i % 60;
        StringBuilder sb = StringBuilderCache.get();
        if (i2 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i2);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(i2);
        }
        sb.append(strValueOf);
        sb.append(':');
        if (i3 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(i3);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(i3);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoProgressTextLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textViewLIZIZ = LIZIZ(-1);
        this.a = textViewLIZIZ;
        TextView textViewLIZIZ2 = LIZIZ(-2130706433);
        this.b = textViewLIZIZ2;
        addView(textViewLIZIZ);
        TextView textViewLIZIZ3 = LIZIZ(-2130706433);
        C337470D4s.LJIIIIZZ(12, textViewLIZIZ3);
        textViewLIZIZ3.setText("/");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C357840Dtj.LIZ(12);
        layoutParams.rightMargin = C357840Dtj.LIZ(12);
        addView(textViewLIZIZ3, layoutParams);
        addView(textViewLIZIZ2);
        setGravity(17);
        setOrientation(0);
    }
}
