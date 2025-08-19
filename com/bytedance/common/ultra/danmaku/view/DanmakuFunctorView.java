package com.bytedance.common.ultra.danmaku.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.render.IRender;
import com.bytedance.common.ultra.danmaku.util.ViewExtKt;
import com.bytedance.common.ultra.danmaku.view.DanmakuFunctorView;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.skity.adapter.FunctorView;
import com.bytedance.skity.adapter.RenderMode;
import com.bytedance.skity.adapter.SwapChainMode;
import com.bytedance.skity.graphics.Canvas;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DanmakuFunctorView extends FunctorView implements IDanmakuView {
    public IRender render;
    public final boolean runOnMainThread;
    public final MutableStateFlow<Boolean> viewVisibleState;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;
    public static final int MAX_FRAME_COUNT = 3;

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getMAX_FRAME_COUNT$annotations() {
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public KClass<?> canvasType() {
        return Reflection.getOrCreateKotlinClass(Canvas.class);
    }

    public boolean com_bytedance_common_ultra_danmaku_view_DanmakuFunctorView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public View getView() {
        return this;
    }

    @Override // com.bytedance.skity.adapter.FunctorView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_common_ultra_danmaku_view_DanmakuFunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void clearContents() {
        discardPendingBuffers();
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public MutableStateFlow<Boolean> getViewVisibleState() {
        return this.viewVisibleState;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void prepareRenderCanvas() {
        IDanmakuView.DefaultImpls.prepareRenderCanvas(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public boolean renderOnUIThread() {
        return this.runOnMainThread;
    }

    private final boolean isViewRealVisible() {
        if (getVisibility() == 0 && ViewExtKt.getContainerVisible(this)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.skity.adapter.FunctorView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
        }
    }

    @Override // com.bytedance.skity.adapter.FunctorView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setDanmakuContext(DanmakuContext danmakuContext) {
        IDanmakuView.DefaultImpls.setDanmakuContext(this, danmakuContext);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setRender(IRender iRender) {
        this.render = iRender;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0XAz
            @Override // java.lang.Runnable
            public final void run() {
                DanmakuFunctorView.setRender$lambda$4(this.a);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmakuFunctorView(Context context) {
        this(context, null, true, SwapChainMode.NoBlock);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void requestNextFrame(int i) {
        if (this.runOnMainThread) {
            invalidate();
        } else {
            postInvalidate();
        }
        Canvas canvasLockCanvas = lockCanvas();
        if (canvasLockCanvas == null) {
            return;
        }
        IRender iRender = this.render;
        if (iRender != null) {
            iRender.render(canvasLockCanvas);
        }
        unLockAndPost(canvasLockCanvas);
    }

    public static final void setRender$lambda$4(DanmakuFunctorView danmakuFunctorView) {
        String str;
        ViewGroup viewGroup;
        if (DanmakuGlobalConfig.Companion.getInstance().isDebugMode()) {
            TextView textView = new TextView(danmakuFunctorView.getContext());
            textView.setTextSize(0, 32.0f);
            textView.setBackgroundColor(-65536);
            textView.setTextColor(-1);
            if (danmakuFunctorView.getMRenderMode() == RenderMode.Vulkan) {
                str = "vulkan";
            } else {
                str = "gl";
            }
            String strConcat = "fs | ".concat(str);
            Intrinsics.checkNotNullExpressionValue(strConcat, "toString(...)");
            textView.setText(strConcat);
            ViewParent parent = danmakuFunctorView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = 100;
                viewGroup.addView(textView, layoutParams);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmakuFunctorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, true, SwapChainMode.NoBlock);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_common_ultra_danmaku_view_DanmakuFunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DanmakuFunctorView danmakuFunctorView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(danmakuFunctorView.com_bytedance_common_ultra_danmaku_view_DanmakuFunctorView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, danmakuFunctorView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.v.DanmakuFunctorView", "com_bytedance_common_ultra_danmaku_view_DanmakuFunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            if (i != 0) {
                getViewVisibleState().setValue(Boolean.FALSE);
            } else {
                getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
            }
        } else {
            MutableStateFlow<Boolean> viewVisibleState = getViewVisibleState();
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            viewVisibleState.setValue(Boolean.valueOf(z));
        }
        if (this.render != null) {
            clearContents();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmakuFunctorView(Context context, AttributeSet attributeSet, boolean z) {
        this(context, attributeSet, z, SwapChainMode.NoBlock);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuFunctorView(Context context, AttributeSet attributeSet, boolean z, SwapChainMode mode) {
        super(context, attributeSet, MAX_FRAME_COUNT, mode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.runOnMainThread = z;
        this.viewVisibleState = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}
