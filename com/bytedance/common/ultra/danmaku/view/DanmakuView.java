package com.bytedance.common.ultra.danmaku.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.IRender;
import com.bytedance.common.ultra.danmaku.util.ViewExtKt;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes14.dex */
public final class DanmakuView extends View implements IDanmakuView {
    public static final int $stable = 8;
    public IRender mRender;
    public final MutableStateFlow<Boolean> viewVisibleState;

    public boolean com_bytedance_common_ultra_danmaku_view_DanmakuView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_common_ultra_danmaku_view_DanmakuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public boolean renderOnUIThread() {
        return true;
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
        IDanmakuView.DefaultImpls.prepareRenderCanvas(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public KClass<?> canvasType() {
        return IDanmakuView.DefaultImpls.canvasType(this);
    }

    private final boolean isViewRealVisible() {
        if (getVisibility() == 0 && ViewExtKt.getContainerVisible(this)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.valueOf(isViewRealVisible()));
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (DanmakuGlobalConfig.Companion.getInstance().getViewVisibilityFix()) {
            getViewVisibleState().setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void requestNextFrame(int i) {
        postInvalidate();
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setDanmakuContext(DanmakuContext danmakuContext) {
        IDanmakuView.DefaultImpls.setDanmakuContext(this, danmakuContext);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.IDanmakuView
    public void setRender(IRender iRender) {
        this.mRender = iRender;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmakuView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return;
        }
        IRender iRender = this.mRender;
        if (iRender != null) {
            iRender.render(canvas);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setActivated:hasWindowFocus=");
            sb.append(z);
            sb.append(",activated=");
            sb.append(isActivated());
            sb.append(",this=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_render", StringBuilderCache.release(sb), false, null, 12, null);
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z) {
        super.setActivated(z);
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setActivated:activated=");
            sb.append(z);
            sb.append(",this=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_render", StringBuilderCache.release(sb), false, null, 12, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmakuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_common_ultra_danmaku_view_DanmakuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DanmakuView danmakuView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(danmakuView.com_bytedance_common_ultra_danmaku_view_DanmakuView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, danmakuView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.v.DanmakuView", "com_bytedance_common_ultra_danmaku_view_DanmakuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
        IDanmakuLog logger = companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVisibilityChanged:visibility=");
            sb.append(i);
            sb.append(",isActive=");
            sb.append(isActivated());
            sb.append(",changedView=");
            sb.append(changedView);
            sb.append(",this=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_render", StringBuilderCache.release(sb), false, null, 12, null);
        }
        if (companion.getInstance().getViewVisibilityFix()) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewVisibleState = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}
