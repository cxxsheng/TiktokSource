package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushZoomCircleView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BrushZoomView extends ConstraintLayout {
    public TextureView a;
    public BrushZoomCircleView b;

    public final TextureView getZoomSurface() {
        return this.a;
    }

    public final void setRadius(float f) {
        BrushZoomCircleView brushZoomCircleView = this.b;
        if (brushZoomCircleView != null) {
            brushZoomCircleView.setRadius(f);
        }
    }

    public final void setShowCircle(boolean z) {
        BrushZoomCircleView brushZoomCircleView = this.b;
        if (brushZoomCircleView != null) {
            brushZoomCircleView.setShowCircle(z);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.ui.BrushZoomView", "com_ss_android_ugc_aweme_tools_infini_brush_ui_BrushZoomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BrushZoomView(Context context, AttributeSet attributeSet) {
        TextureView textureView;
        super(context, attributeSet);
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d05b9, this);
        if (viewInflate != null) {
            textureView = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0fk_res_0x7f0aac44);
        } else {
            textureView = null;
        }
        this.a = textureView;
        this.b = viewInflate != null ? (BrushZoomCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dmc) : null;
        TextureView textureView2 = this.a;
        if (textureView2 != null) {
            textureView2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.04HI
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C0SOF.LIZ(8));
                }
            });
        }
        TextureView textureView3 = this.a;
        if (textureView3 != null) {
            textureView3.setClipToOutline(true);
        }
        TextureView textureView4 = this.a;
        if (textureView4 != null) {
            textureView4.setOpaque(false);
        }
    }
}
