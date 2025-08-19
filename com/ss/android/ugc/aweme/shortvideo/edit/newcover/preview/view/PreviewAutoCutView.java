package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view;

import X.AbstractC765770Tu8;
import X.C0U14;
import X.C0XNL;
import X.C765780Tu9;
import X.InterfaceC769660U0z;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.Size;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public final class PreviewAutoCutView extends AppCompatImageView implements InterfaceC769660U0z {
    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.v.PreviewAutoCutView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_view_PreviewAutoCutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAutoCutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC769660U0z
    public final void LIZ(AbstractC765770Tu8 config, Size videoSize, AspectRatio aspectRatio, ViewGroup.MarginLayoutParams imageViewPreviewLp, ViewGroup.MarginLayoutParams nleImagePreviewLp) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        Intrinsics.checkNotNullParameter(imageViewPreviewLp, "imageViewPreviewLp");
        Intrinsics.checkNotNullParameter(nleImagePreviewLp, "nleImagePreviewLp");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 83, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (isSelected()) {
            setImageResource(R.drawable.__res_0x7f0829a2);
        } else {
            setImageResource(R.drawable.__res_0x7f0829a3);
        }
        if (Intrinsics.areEqual(config, C765780Tu9.LIZ)) {
            setVisibility(0);
            if (C0U14.LIZ(videoSize)) {
                marginLayoutParams.topMargin = nleImagePreviewLp.topMargin + nleImagePreviewLp.height + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.leftMargin = (nleImagePreviewLp.leftMargin + (nleImagePreviewLp.width / 2)) - (marginLayoutParams.width / 2);
            } else {
                marginLayoutParams.topMargin = nleImagePreviewLp.topMargin + nleImagePreviewLp.height + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.leftMargin = ((nleImagePreviewLp.leftMargin + (nleImagePreviewLp.width / 2)) - marginLayoutParams.width) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            requestLayout();
            return;
        }
        setVisibility(8);
    }
}
