package com.bytedance.minigame.merge.appbase.base.ui.viewwindow;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ViewWindowContainer extends FrameLayout {
    public Function1<? super Context, Unit> onAttachedToWindowListener;

    public boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowContainer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Function1<Context, Unit> getOnAttachedToWindowListener() {
        return this.onAttachedToWindowListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Function1<? super Context, Unit> function1 = this.onAttachedToWindowListener;
        if (function1 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            function1.invoke(context);
        }
    }

    public final void setOnAttachedToWindowListener(Function1<? super Context, Unit> function1) {
        this.onAttachedToWindowListener = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewWindowContainer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewWindowContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewWindowContainer viewWindowContainer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindowContainer.com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowContainer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewWindowContainer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.vie24.ViewWindowContainer", "com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
