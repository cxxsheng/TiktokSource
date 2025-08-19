package com.bytedance.common.ultra.danmaku.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.render.IRender;
import com.bytedance.common.ultra.danmaku.util.EnsureKt;
import com.bytedance.common.ultra.danmaku.util.ViewExtKt;
import com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DanmakuAsyncRenderParent extends FrameLayout implements IDanmakuView {
    public static final int $stable = 8;
    public AsyncRenderAdapter currentAdapter;
    public TextView debugInfoTextView;
    public IRender mRender;
    public final MutableStateFlow<Boolean> viewVisibleState;

    public interface AsyncRenderAdapter {
        void addAsyncRenderView(FrameLayout frameLayout);

        KClass<?> canvasType();

        boolean ensureRenderView(int i);

        void prepareRenderCanvas();

        void removeAsyncRenderView(FrameLayout frameLayout);

        void requestNextFrame(IRender iRender);

        void setDanmakuContext(DanmakuContext danmakuContext);
    }

    public boolean com_bytedance_common_ultra_danmaku_view_DanmakuAsyncRenderParent__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_common_ultra_danmaku_view_DanmakuAsyncRenderParent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void clearContents() {
        IDanmakuView.DefaultImpls.clearContents(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public MutableStateFlow<Boolean> getViewVisibleState() {
        return this.viewVisibleState;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void prepareRenderCanvas() {
        AsyncRenderAdapter asyncRenderAdapter = this.currentAdapter;
        if (asyncRenderAdapter != null) {
            asyncRenderAdapter.prepareRenderCanvas();
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public boolean renderOnUIThread() {
        if (this.currentAdapter == null) {
            return true;
        }
        return false;
    }

    private final boolean isViewRealVisible() {
        if (getVisibility() == 0 && ViewExtKt.getContainerVisible(this)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public KClass<?> canvasType() {
        KClass<?> kClassCanvasType;
        AsyncRenderAdapter asyncRenderAdapter = this.currentAdapter;
        if (asyncRenderAdapter == null || (kClassCanvasType = asyncRenderAdapter.canvasType()) == null) {
            return Reflection.getOrCreateKotlinClass(Canvas.class);
        }
        return kClassCanvasType;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setRender(IRender iRender) {
        this.mRender = iRender;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setDanmakuContext(final DanmakuContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0XAy
            @Override // java.lang.Runnable
            public final void run() {
                DanmakuAsyncRenderParent.setDanmakuContext$lambda$3(this.a, context);
            }
        });
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void requestNextFrame(int i) {
        AsyncRenderAdapter asyncRenderAdapter;
        AsyncRenderAdapter asyncRenderAdapter2 = this.currentAdapter;
        if (asyncRenderAdapter2 != null) {
            if (asyncRenderAdapter2.ensureRenderView(i) && (asyncRenderAdapter = this.currentAdapter) != null) {
                asyncRenderAdapter.requestNextFrame(this.mRender);
                return;
            }
            return;
        }
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuAsyncRenderParent(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewVisibleState = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        setWillNotDraw(false);
        if (DanmakuGlobalConfig.Companion.getInstance().isDebugMode()) {
            TextView textView = new TextView(context);
            textView.setTextSize(0, 32.0f);
            textView.setBackgroundColor(-65536);
            textView.setTextColor(-1);
            this.debugInfoTextView = textView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = 100;
            addView(textView, layoutParams);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Integer numValueOf;
        IRender iRender;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            if (this.currentAdapter == null && (iRender = this.mRender) != null) {
                iRender.render(canvas);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.ul.dan.v.DanmakuAsyncRenderParent", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("currentAdapter: ");
            AsyncRenderAdapter asyncRenderAdapter = this.currentAdapter;
            if (asyncRenderAdapter != null) {
                numValueOf = Integer.valueOf(asyncRenderAdapter.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append("  canvasType: ");
            sb.append(canvasType().getSimpleName());
            sb.append(' ');
            EnsureKt.getEnsureInstance().ensureNotReachHere(th, sb.toString());
        }
    }

    public final boolean setAsyncRenderAdapter(AsyncRenderAdapter asyncRenderAdapter) {
        KClass<?> kClassCanvasType;
        String str;
        TextView textView;
        char c;
        boolean z = false;
        if (Intrinsics.areEqual(this.currentAdapter, asyncRenderAdapter)) {
            return false;
        }
        AsyncRenderAdapter asyncRenderAdapter2 = this.currentAdapter;
        if (asyncRenderAdapter2 != null) {
            asyncRenderAdapter2.removeAsyncRenderView(this);
        }
        this.currentAdapter = asyncRenderAdapter;
        if (asyncRenderAdapter != null) {
            kClassCanvasType = asyncRenderAdapter.canvasType();
        } else {
            kClassCanvasType = null;
        }
        if (Intrinsics.areEqual(kClassCanvasType, Reflection.getOrCreateKotlinClass(Canvas.class))) {
            str = "c";
        } else {
            str = "s";
        }
        if (DanmakuGlobalConfig.Companion.getInstance().isDebugMode() && (textView = this.debugInfoTextView) != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (asyncRenderAdapter == null) {
                c = 'v';
            } else {
                c = 's';
            }
            sb.append(c);
            sb.append(str);
            textView.setText(StringBuilderCache.release(sb));
        }
        if (asyncRenderAdapter != null) {
            z = true;
        }
        setWillNotDraw(z);
        return true;
    }

    public static final void setDanmakuContext$lambda$3(DanmakuAsyncRenderParent danmakuAsyncRenderParent, DanmakuContext danmakuContext) {
        AsyncRenderAdapter asyncRenderAdapter = danmakuAsyncRenderParent.currentAdapter;
        if (asyncRenderAdapter != null) {
            asyncRenderAdapter.setDanmakuContext(danmakuContext);
        }
        AsyncRenderAdapter asyncRenderAdapter2 = danmakuAsyncRenderParent.currentAdapter;
        if (asyncRenderAdapter2 != null) {
            asyncRenderAdapter2.addAsyncRenderView(danmakuAsyncRenderParent);
        }
    }

    public static boolean com_bytedance_common_ultra_danmaku_view_DanmakuAsyncRenderParent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DanmakuAsyncRenderParent danmakuAsyncRenderParent, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(danmakuAsyncRenderParent.com_bytedance_common_ultra_danmaku_view_DanmakuAsyncRenderParent__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, danmakuAsyncRenderParent);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.v.DanmakuAsyncRenderParent", "com_bytedance_common_ultra_danmaku_view_DanmakuAsyncRenderParent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                return;
            } else {
                getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
                return;
            }
        }
        MutableStateFlow<Boolean> viewVisibleState = getViewVisibleState();
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        viewVisibleState.setValue(Boolean.valueOf(z));
    }
}
