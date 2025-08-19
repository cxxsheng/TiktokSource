package com.ss.android.ugc.aweme.closefriends.doublecamera.component;

import X.C0XNL;
import X.C1400930mS0;
import X.C1400980mS5;
import X.C963800b4x;
import X.InterfaceC1400910mRy;
import X.InterfaceC1400940mS1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ComposeImagesView extends FrameLayout implements InterfaceC1400940mS1 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public Map<String, ? extends Uri> g;
    public String h;
    public String i;

    @Override // X.InterfaceC1400940mS1
    public final void LIZIZ() {
    }

    public final InterfaceC1400910mRy getCleanModeListener() {
        return null;
    }

    public final void setCleanModeListener(InterfaceC1400910mRy interfaceC1400910mRy) {
    }

    @Override // X.InterfaceC1400940mS1
    public View getBackgroundView() {
        return getMBackgroundView();
    }

    @Override // X.InterfaceC1400940mS1
    public View getDragView() {
        return getMDragView();
    }

    private final MomentRoundedImageView getMBackgroundBackView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MomentRoundedImageView) value;
    }

    private final MomentRoundedImageView getMBackgroundFrontView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MomentRoundedImageView) value;
    }

    private final View getMBackgroundView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final MomentRoundedImageView getMDragBackView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MomentRoundedImageView) value;
    }

    private final MomentRoundedImageView getMDragFrontView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MomentRoundedImageView) value;
    }

    private final View getMDragView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public View getSharedElement() {
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        if (Intrinsics.areEqual(DoubleCameraController.LIZJ(this.h, this.i).LIZIZ, Boolean.FALSE)) {
            return getMDragBackView();
        }
        return getMBackgroundFrontView();
    }

    public Integer[] getDragViewCoordinate() {
        Rect rect = new Rect();
        getMDragFrontView().getGlobalVisibleRect(rect);
        return new Integer[]{Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.right), Integer.valueOf(rect.bottom)};
    }

    public final void LIZLLL(C1400930mS0 composeViewBindModel) {
        Intrinsics.checkNotNullParameter(composeViewBindModel, "composeViewBindModel");
        this.g = composeViewBindModel.LIZIZ;
        this.h = composeViewBindModel.LIZ;
        this.i = composeViewBindModel.LIZJ;
        DoubleCameraController.LIZ(composeViewBindModel, this);
    }

    private final void setViewAlpha(float f) {
        if (getMBackgroundFrontView().getAlpha() != f) {
            getMBackgroundFrontView().setAlpha(f);
            getMDragFrontView().setAlpha(f);
        }
        float f2 = 1.0f - f;
        if (getMBackgroundBackView().getAlpha() != f2) {
            getMBackgroundBackView().setAlpha(f2);
            getMDragBackView().setAlpha(1 - f);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.dou6.com3.ComposeImagesView", "com_ss_android_ugc_aweme_closefriends_doublecamera_component_ComposeImagesView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1400940mS1
    public final void LIZ(Boolean bool) {
        float f;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        float f2 = 1.0f - f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(getMDragFrontView(), "alpha", f2, f), ObjectAnimator.ofFloat(getMBackgroundFrontView(), "alpha", f2, f), ObjectAnimator.ofFloat(getMDragBackView(), "alpha", f, f2), ObjectAnimator.ofFloat(getMBackgroundBackView(), "alpha", f, f2));
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void LJ(Float f, Float f2) {
        if (f != null) {
            float fFloatValue = f.floatValue();
            getMBackgroundBackView().setRadius(fFloatValue);
            getMBackgroundFrontView().setRadius(fFloatValue);
        }
        if (f2 != null) {
            float fFloatValue2 = f2.floatValue();
            getMDragBackView().setRadius(fFloatValue2);
            getMDragFrontView().setRadius(fFloatValue2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeImagesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 151));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 150));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 149));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 154));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 153));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 152));
        this.i = "_moment_feed";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0ffb, this);
    }

    @Override // X.InterfaceC1400940mS1
    public final void LIZJ(int i, String str, boolean z, String str2, Function2<? super Drawable, ? super ImageInfo, Unit> function2, Function1<? super Throwable, Unit> function1) {
        float f;
        Map<String, ? extends Uri> map = this.g;
        if (map != null) {
            C1400980mS5.LIZJ(getMDragFrontView(), map.get("drag_thumbnail_uri"), map.get("drag_uri"), i, z, str, str2, "dual_front", null, null, null, null, null);
            C1400980mS5.LIZJ(getMBackgroundFrontView(), map.get("background_thumbnail_uri"), map.get("background_uri"), i, z, str, str2, "dual_back", function2, function1, null, null, null);
            C1400980mS5.LIZJ(getMDragBackView(), map.get("background_thumbnail_uri"), map.get("background_uri"), i, z, str, str2, "dual_back", null, null, null, null, null);
            C1400980mS5.LIZJ(getMBackgroundBackView(), map.get("drag_thumbnail_uri"), map.get("drag_uri"), i, z, str, str2, "dual_front", null, null, null, null, null);
        }
        Map<String, C963800b4x> map2 = DoubleCameraController.LIZIZ;
        if (Intrinsics.areEqual(DoubleCameraController.LIZJ(this.h, this.i).LIZIZ, Boolean.FALSE)) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        setViewAlpha(f);
    }
}
