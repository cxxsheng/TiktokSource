package com.ss.android.ugc.aweme.music.ui;

import X.C0XNL;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class EllipsizeTextView extends DmtTextView {
    public int a;

    public final void setFinalKeepTextSize(int i) {
        this.a = i;
    }

    public EllipsizeTextView(Context context) {
        super(context);
        this.a = 3;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ui.EllipsizeTextView", "com_ss_android_ugc_aweme_music_ui_EllipsizeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public EllipsizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 3;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getLineCount() == 0 || getLayout() == null || getText() == null || getLayout().getEllipsisCount(0) == 0) {
            return;
        }
        String string = getText().toString();
        if (!StringsKt__StringsKt.isBlank(string) && string.length() >= this.a) {
            String strSubstring = string.substring(string.length() - this.a, string.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            while (true) {
                TextPaint paint = getPaint();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append("...");
                sb.append(strSubstring);
                if (paint.measureText(StringBuilderCache.release(sb)) <= getMeasuredWidth() || string.length() <= 0) {
                    break;
                }
                string = string.substring(0, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append("...");
            sb2.append(strSubstring);
            setText(StringBuilderCache.release(sb2));
        }
    }
}
