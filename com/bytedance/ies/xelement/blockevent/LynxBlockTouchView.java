package com.bytedance.ies.xelement.blockevent;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LynxBlockTouchView extends UISimpleView<AndroidView> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBlockTouchView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidView(context) { // from class: X.08Lp
            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(context);
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                if (Boolean.TRUE != null) {
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                            v2.LIZJ(true, motionEvent, this);
                            return true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.blockevent.LynxBlockTouchView$BlockTouchAndroidView", "com_bytedance_ies_xelement_blockevent_LynxBlockTouchView$BlockTouchAndroidView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }
}
