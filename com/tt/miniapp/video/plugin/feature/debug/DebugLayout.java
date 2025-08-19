package com.tt.miniapp.video.plugin.feature.debug;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class DebugLayout extends FrameLayout {
    public final ViewDragHelper dragHelper;

    public boolean com_tt_miniapp_video_plugin_feature_debug_DebugLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_debug_DebugLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DebugLayout(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DebugLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_video_plugin_feature_debug_DebugLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DebugLayout debugLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(debugLayout.com_tt_miniapp_video_plugin_feature_debug_DebugLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, debugLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.deb.DebugLayout", "com_tt_miniapp_video_plugin_feature_debug_DebugLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(this, 1.0f, new ViewDragHelper.Callback() { // from class: com.tt.miniapp.video.plugin.feature.debug.DebugLayout$dragHelper$1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View child, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View child, int i2, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i2, 0), this.this$0.getWidth() - child.getWidth());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(View child, int i2, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i2, 0), this.this$0.getHeight() - child.getHeight());
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewDragHelperCreate, "create(this, 1.0f, objec….height)\n        }\n    })");
        this.dragHelper = viewDragHelperCreate;
    }
}
