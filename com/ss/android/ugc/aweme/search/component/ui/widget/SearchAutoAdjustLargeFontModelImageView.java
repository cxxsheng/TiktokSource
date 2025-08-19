package com.ss.android.ugc.aweme.search.component.ui.widget;

import X.C08WU;
import X.C0XNL;
import X.C21620319cc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchAutoAdjustLargeFontModelImageView extends ImageView {
    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.w.SearchAutoAdjustLargeFontModelImageView", "com_ss_android_ugc_aweme_search_component_ui_widget_SearchAutoAdjustLargeFontModelImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAutoAdjustLargeFontModelImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair pair;
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (SearchLargeFontModelAB.LIZ()) {
            FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
            if (feedFontModeLIZIZ != FeedFontMode.SCALE_115 && feedFontModeLIZIZ != FeedFontMode.SCALE_130) {
                pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            } else {
                Float fValueOf = Float.valueOf(View.MeasureSpec.getSize(i));
                Intrinsics.checkNotNullParameter(fValueOf, "<this>");
                int iLIZ = (int) ViewUtilsKt.LIZ(C08WU.LIZJ(fValueOf.floatValue() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density));
                int mode = View.MeasureSpec.getMode(i);
                Float fValueOf2 = Float.valueOf(View.MeasureSpec.getSize(i2));
                Intrinsics.checkNotNullParameter(fValueOf2, "<this>");
                pair = new Pair(Integer.valueOf(View.MeasureSpec.makeMeasureSpec(iLIZ, mode)), Integer.valueOf(View.MeasureSpec.makeMeasureSpec((int) ViewUtilsKt.LIZ(C08WU.LIZJ(fValueOf2.floatValue() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density)), View.MeasureSpec.getMode(i2))));
            }
        } else {
            pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        }
        super.onMeasure(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
    }
}
