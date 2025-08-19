package com.ss.android.ugc.aweme.poi;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiTagChangeMarginRight;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RemoveBlankEllipsizeTextView extends DmtTextView {
    public boolean a;

    public final void setSuffixEnable(boolean z) {
        this.a = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveBlankEllipsizeTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.RemoveBlankEllipsizeTextView", "com_ss_android_ugc_aweme_poi_RemoveBlankEllipsizeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveBlankEllipsizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Lazy lazy = PoiTagChangeMarginRight.LIZ;
        if (!PoiTagChangeMarginRight.LIZIZ || getLayout() == null || getText() == null || getLayout().getEllipsisCount(0) == 0 || !this.a) {
            return;
        }
        int ellipsisStart = getLayout().getEllipsisStart(0);
        String string = getText().toString();
        if (ellipsisStart < string.length() && ellipsisStart >= 0) {
            String strSubstring = string.substring(0, ellipsisStart);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() < string.length()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append("...");
                strSubstring = StringBuilderCache.release(sb);
            }
            setText(strSubstring);
        }
    }
}
