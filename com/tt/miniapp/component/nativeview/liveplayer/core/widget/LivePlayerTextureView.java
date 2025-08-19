package com.tt.miniapp.component.nativeview.liveplayer.core.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LivePlayerTextureView extends TextureView {
    public ITTLivePlayer.DisplayMode mPendingDisplayMode;
    public Matrix mTransform;
    public int mVideoHeight;
    public int mVideoWidth;

    public boolean com_tt_miniapp_component_nativeview_liveplayer_core_widget_LivePlayerTextureView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_liveplayer_core_widget_LivePlayerTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void updateDisplayMode(ITTLivePlayer.DisplayMode displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        this.mPendingDisplayMode = displayMode;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerTextureView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTransform = new Matrix();
    }

    public final void onVideoSizeChanged(int i, int i2) {
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTransform = new Matrix();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        resolveDisplayMode(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    public static boolean com_tt_miniapp_component_nativeview_liveplayer_core_widget_LivePlayerTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LivePlayerTextureView livePlayerTextureView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(livePlayerTextureView.com_tt_miniapp_component_nativeview_liveplayer_core_widget_LivePlayerTextureView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, livePlayerTextureView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.co.w.LivePlayerTextureView", "com_tt_miniapp_component_nativeview_liveplayer_core_widget_LivePlayerTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void resolveDisplayMode(float f, float f2) {
        int i;
        ITTLivePlayer.Orientation displayOrientation;
        int i2 = this.mVideoWidth;
        if (i2 != 0 && (i = this.mVideoHeight) != 0) {
            this.mTransform.reset();
            float f3 = i2;
            float f4 = 2;
            float f5 = i;
            this.mTransform.preTranslate((f - f3) / f4, (f2 - f5) / f4);
            this.mTransform.preScale(f3 / f, f5 / f2);
            ITTLivePlayer.DisplayMode displayMode = this.mPendingDisplayMode;
            ITTLivePlayer.ObjectFit objectFit = null;
            if (displayMode != null) {
                displayOrientation = displayMode.getDisplayOrientation();
            } else {
                displayOrientation = null;
            }
            if (displayOrientation == ITTLivePlayer.Orientation.HORIZONTAL) {
                this.mTransform.postRotate(90.0f, f / f4, f2 / f4);
                i = i2;
                i2 = i;
            }
            float f6 = f / i2;
            float f7 = f2 / i;
            ITTLivePlayer.DisplayMode displayMode2 = this.mPendingDisplayMode;
            if (displayMode2 != null) {
                objectFit = displayMode2.getObjectFit();
            }
            if (objectFit == ITTLivePlayer.ObjectFit.FILLCROP) {
                float fMax = Math.max(f6, f7);
                this.mTransform.postScale(fMax, fMax, f / f4, f2 / f4);
            } else {
                float fMin = Math.min(f6, f7);
                this.mTransform.postScale(fMin, fMin, f / f4, f2 / f4);
            }
            setTransform(this.mTransform);
            postInvalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTransform = new Matrix();
    }
}
